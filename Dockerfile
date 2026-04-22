FROM eclipse-temurin:21-jre-alpine
 
WORKDIR /app
 
COPY busmanagementsystem.jar app.jar
 
ENTRYPOINT ["java", "-jar", "app.jar"]