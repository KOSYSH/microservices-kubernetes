# Lab 17 — Déploiement de microservices sur Kubernetes

## Préparer les images et déployer les services

![Images des trois microservices et nœud Kubernetes prêt](captures/l17-01-images.png)

Les images Spring Boot sont construites avec Podman et chargées dans kind. Le nœud Kubernetes est prêt.

![Publication des trois microservices sur GHCR](captures/l17-registry.png)

Les trois jobs GitHub Actions publient les images sur GitHub Container Registry.

![Déploiements et services ClusterIP](captures/l17-02-manifests.png)

Les trois Deployments démarrent dans le namespace `microservices-lab`. Chaque microservice possède un Service interne.

## Tester le réseau et adapter les répliques

![Appels aux trois services depuis un Pod](captures/l17-03-dns.png)

Un Pod de test atteint les API des utilisateurs, des produits et des commandes par les noms DNS des Services.

![Mise à l’échelle du service des produits](captures/l17-04-scale.png)

Le service des produits passe de deux à quatre répliques, puis à une. Les répliques des autres services restent indépendantes.

![Remplacement automatique d’un Pod supprimé](captures/l17-05-heal.png)

Après la suppression d’un Pod de `user-service`, le Deployment crée un nouveau Pod pour rétablir le nombre de répliques.

## Mettre à jour, revenir en arrière et vérifier la santé

![Déploiement progressif de la version 1.1](captures/l17-06-version.png)

Kubernetes remplace les Pods de `user-service` par ceux de la version 1.1.

![Erreur HTTP avant le rollback puis réponse valide](captures/l17-07-rollback.png)

La version défectueuse répond avec HTTP 500. Après le retour à la version 1.1, `/users` répond avec HTTP 200.

![Sondes liveness et readiness de user-service](captures/l17-08-probes.png)

Les deux sondes utilisent Spring Boot Actuator pour contrôler la santé du conteneur et sa disponibilité.

## Accéder au service depuis Chrome

![Point d’entrée NodePort et journaux](captures/l17-09-gateway.png)

Le Service NodePort sélectionne les Pods de `user-service` et les journaux confirment le démarrage de l’application.

![Réponse de user-service dans Chrome](captures/l17-10-browser.png)

Chrome affiche les utilisateurs via le Service NodePort et une redirection locale de port.
