#!/usr/bin/env bash
java -Djava.security.egd=file:/dev/./urandom -Dspring.profiles.active=prototype -Dcom.sun.management.jmxremote -Dcom.sun.management.jmxremote.port=21800 -Dcom.sun.management.jmxremote.authenticate=false -Dwait.config=true -Dspring.config.additional-location="file:/application.yml" -jar /app.jar
