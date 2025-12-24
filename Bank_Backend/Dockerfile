FROM eclipse-temurin:17-jdk-alpine
EXPOSE 9999
ADD target/Bank_Backend-0.0.1-SNAPSHOT.jar bankbackend.jar
ENTRYPOINT [ "java","-jar","/bankbackend.jar" ]