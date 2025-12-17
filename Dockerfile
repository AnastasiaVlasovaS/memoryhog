FROM openjdk:17-jdk-slim
VOLUME /tmp
EXPOSE 8080
COPY target/memory-hog.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]