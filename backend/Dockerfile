FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre-alpine
RUN addgroup -S investorhub && adduser -S investorhub -G investorhub
WORKDIR /app
COPY --from=build --chown=investorhub:investorhub /workspace/target/investorhub-backend-0.1.0-SNAPSHOT.jar app.jar
USER investorhub
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
