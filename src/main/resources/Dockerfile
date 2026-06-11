FROM eclipse-temurin:21-jre

COPY target/eazyschool-aws-deployment.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app.jar"]