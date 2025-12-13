FROM openjdk:17.0.2-jdk-slim

WORKDIR /app

COPY src ./src

RUN javac src/com/example/*.java

ENTRYPOINT ["java", "-cp", "src", "com.example.App"]
