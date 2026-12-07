FROM eclipse-temurin:21-jre
ADD analysis-report-build-0.1.0-SNAPSHOT.jar app.jar
ADD application.yml application.yml
ADD run.sh run.sh
ENTRYPOINT ["bash", "/run.sh"]
