FROM eclipse-temurin:21-jre

LABEL maintainer="Timur"

WORKDIR /app
COPY target/*.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]