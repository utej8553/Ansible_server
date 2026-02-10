FROM ubuntu:latest
LABEL authors="AVULLA UTEJ"
WORKDIR /demo
COPY target/app.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]