FROM docker.io/library/eclipse-temurin:17-jdk-alpine
LABEL org.opencontainers.image.source="https://github.com/KOSYSH/microservices-kubernetes"
ARG RELEASE=1.0
ENV LAB_RELEASE=$RELEASE
WORKDIR /app
COPY target/product-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
