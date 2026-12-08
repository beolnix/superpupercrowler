Solution description:
In the given timeframe I was not able to finish Optional part, but prepared a demonstration of a distributed system of how I see it. Proposed solution design should let application be horizontal scaled so question about performance should not be a problem.

The same code can be built as a monolith (in-memory messaging, no broker) or as a distributed system
(independent services talking through RabbitMQ). Messaging is implemented with Spring Cloud Stream.

Main description of a project is on the about page of the web interface. Please read details below to get an idea of how get there

Components:
1. analysis-monolith
   Java application (Spring Boot 3.x, Spring Cloud). Pre-requirements:
    - jdk 21 or newer
    - maven 3.x
    - internet (embedded MongoDB binaries are downloaded on first start)
   Embedded MongoDB uses port 27028 (tests and monolith), make sure it is free.
   If embedded MongoDB does not support your OS automatically, pass
   -Dde.flapdoodle.os.override="Linux|X86_64|Ubuntu_24_04" (adjust to your OS) to maven / java.

   To run as a monolith:
    - cd analysis-monolith
    - mvn clean install
    - java -jar analysis-app/target/analysis-app-0.1.0-SNAPSHOT.jar
   after it is up and running, open http://localhost:8080/ in browser
   See analysis-monolith/README.txt for modules and messaging details.

2. analysis-webinterface
  Client-side application. Pre-requirements:
  - npm
  - bower
  This component provided only to demonstrate source code of a client side. The static content generated in this project already copied to the analysis-monolith/analysis-web-static module. But if you would like to see it running do the following:
  - npm install && bower install
  - gulp serve
  Gulp will create a web-server on 3000 port so you can open it in browser.
  Assuming you have up and running analysis-monolith application as it is described above, gulp should proxy all requests to backend to the http://localhost:8080/ .

3. gatekeeper
   Gatekeeper app is the API gateway of the distributed system based on the *-build* modules from analysis-monolith. It routes requests to the web, lead and report services. It is java app (jdk 21+, maven). To run it standalone:
   - cd gatekeeper
   - mvn clean install
   - java -jar target/gatekeeper-0.1.0-SNAPSHOT.jar

4. distributed-system
   It is a distributed system built for demonstration purposes of how the application above could be open for the horizontal scaling.
   Services: gatekeeper, analysis-web, analysis-lead, analysis-report, analysis-worker, plus MongoDB (mongo:8.0) and RabbitMQ (rabbitmq:4-management).
   Pre-requirements:
    - docker with compose plugin (docker compose)
    - jdk 21+ and maven to build the jars
   The jars and images are NOT prebuilt, follow these steps from the repository root:

   a) Build the monolith modules (produces the *-build jars and analysis-web):
        cd analysis-monolith
        mvn clean install -DskipTests
        cd ..
   b) Build gatekeeper:
        cd gatekeeper
        mvn clean package -DskipTests
        cd ..
   c) Copy the jars into the docker contexts:
        M=analysis-monolith
        D=distributed-system
        cp $M/analysis-lead-build/target/analysis-lead-build-0.1.0-SNAPSHOT.jar $D/analysis-lead/
        cp $M/analysis-report-build/target/analysis-report-build-0.1.0-SNAPSHOT.jar $D/analysis-report/
        cp $M/analysis-worker-build/target/analysis-worker-build-0.1.0-SNAPSHOT.jar $D/analysis-worker/
        cp $M/analysis-web/target/analysis-web-0.1.0-SNAPSHOT.jar $D/analysis-web/
        cp gatekeeper/target/gatekeeper-0.1.0-SNAPSHOT.jar $D/gatekeeper/
   d) Build the images and tag them (docker-compose.yml refers to docker.io/yetanothercandidate/<name>:0.1.0):
        cd distributed-system
        for s in analysis-lead analysis-report analysis-worker analysis-web gatekeeper; do
          docker build -t docker.io/yetanothercandidate/$s:0.1.0 ./$s
        done
      (equivalent: docker compose build, it builds and tags the same images)
   e) Start everything:
        docker compose up -d
      Compose waits for MongoDB and RabbitMQ healthchecks before starting the java services.
      Check with: docker compose ps ; docker compose logs -f
      RabbitMQ management UI: http://localhost:15672 (guest/guest), every queue should have 1 consumer.
      Open http://localhost:8080/ . Make sure the monolith is down, otherwise there will be a port collision on 8080.
   f) Stop: docker compose down

   Note: the services read their config from the jar (application.yml with Spring Cloud Stream bindings) plus the
   application.yml next to run.sh (spring.config.additional-location), which points to the "message-broker" and "mongo" hosts.

Please find futher description of a system on About page of web interface, both monolithic app and distributed system have it: http://localhost:8080/#/about
