FROM openjdk:11

MAINTAINER "Ashok & Raj"

COPY target/70-sb-docker-app-main.jar  /rest/user/

WORKDIR /rest/user/

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "70-sb-docker-app-main.jar"]
