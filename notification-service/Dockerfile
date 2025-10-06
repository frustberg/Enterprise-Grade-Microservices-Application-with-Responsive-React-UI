# Multi-stage Dockerfile for notification-service
FROM gradle:7.6-jdk17 as builder
WORKDIR /home/gradle/project
COPY . /home/gradle/project
RUN gradle bootJar --no-daemon || true

FROM eclipse-temurin:17-jre
WORKDIR /app
# Copy built jar (pattern) - in CI ensure bootJar produced jar
COPY --from=builder /home/gradle/project/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
