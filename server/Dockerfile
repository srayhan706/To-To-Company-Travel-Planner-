FROM maven:3.9-eclipse-temurin-17 AS build
COPY . .
RUN mvn -B -s settings.xml clean package -DskipTests

FROM eclipse-temurin:17-jre
COPY --from=build /target/travelApp-0.0.1-SNAPSHOT.jar travelApp-0.0.1-SNAPSHOT.jar
EXPOSE 8080
ENTRYPOINT ["java","-XX:MaxRAMPercentage=75","-jar","travelApp-0.0.1-SNAPSHOT.jar"]
