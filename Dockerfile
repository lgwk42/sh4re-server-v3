FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

# Gradle 빌드 결과물 복사
COPY build/libs/*.jar app.jar

ENTRYPOINT ["java", "-Xms256m", "-Xmx768m", "-jar", "/app/app.jar"]
