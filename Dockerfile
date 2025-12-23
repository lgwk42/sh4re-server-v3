FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY app.jar app.jar

ENTRYPOINT ["java", "-Xms256m", "-Xmx768m", "-jar", "/app/app.jar"]
