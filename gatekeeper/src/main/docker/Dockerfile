FROM eclipse-temurin:21-jre
VOLUME /application.yml
VOLUME /logs
ADD gatekeeper-service-0.1.1.jar app.jar
ADD run.sh run.sh
ENTRYPOINT ["bash", "/run.sh"]
