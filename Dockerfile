# Image de base Java
FROM eclipse-temurin:17-jdk-alpine

# Copier le jar
COPY target/contracts-management-0.0.1-SNAPSHOT.jar app.jar

# Exposer le port
EXPOSE 8080

# Lancer l'application
ENTRYPOINT ["java","-jar","/app.jar"]
