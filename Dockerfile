# ---- build ----
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# ---- runtime ----
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --create-home appuser \
    && mkdir -p /app/logs && chown -R appuser /app
COPY --from=build /build/target/*.jar app.jar
USER appuser
ENV SPRING_PROFILES_ACTIVE=docker \
    LOG_PATH=/app/logs
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
