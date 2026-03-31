FROM eclipse-temurin:17-jdk-alpine
ARG JAR_FILE=target/shazamtrk-0.0.1.jar
COPY ${JAR_FILE} shazamtrk.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","shazamtrk.jar"]