# Schritt 1: Build-Umgebung
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .

# Wir gehen in den Unterordner und bauen dort die .jar Datei
RUN cd untitled_feature && mvn clean package -DskipTests

# Schritt 2: Laufzeit-Umgebung
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# WICHTIG: --from=build sagt Docker, dass er die Datei aus dem ersten Schritt holen soll
# Wir kopieren die jar aus dem Unterordner der Build-Stage
COPY --from=build /app/untitled_feature/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=demo"]