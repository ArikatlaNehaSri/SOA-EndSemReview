FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml ./pom.xml
COPY attendance-service/pom.xml attendance-service/pom.xml
COPY gateway/pom.xml gateway/pom.xml
COPY student-service/pom.xml student-service/pom.xml
COPY attendance-service/pom.xml attendance-service/pom.xml
COPY records-service/pom.xml records-service/pom.xml
COPY auth-service/pom.xml auth-service/pom.xml
COPY gateway/src gateway/src
COPY student-service/src student-service/src
COPY attendance-service/src attendance-service/src
COPY records-service/src records-service/src
COPY auth-service/src auth-service/src
RUN mvn -q -pl attendance-service -am -DskipTests package
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /workspace/attendance-service/target/attendance-service-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
