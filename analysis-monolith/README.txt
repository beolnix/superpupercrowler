Analysis monolith: a showcase of Spring Cloud Stream. The same code is built either as a monolith
(in-memory messaging) or as a distributed system (RabbitMQ).

Requirements to build and run:
 - JDK 21 or newer
 - Maven 3.x
 - internet (maven dependencies, embedded MongoDB binaries are downloaded on first start)
 - docker (only for the distributed system, see ../distributed-system)

Modules
Every service (lead, report, worker) is represented with 3 modules:
 - *-api
    what is shared with other services: REST interfaces, messaging DTOs (payloads only) and Constants
    with the queue (destination) names. No messaging infrastructure code lives here.
 - *-service
    the service implementation: REST controllers, listeners (Consumer<DTO> beans), persistence.
 - *-build
    deployment unit of a service, executable with java -jar. Uses the RabbitMQ binder.
    Needed for the docker images of the distributed system.

Other modules:
 - analysis-app
    monolith: includes all services, serves static content, has embedded MongoDB. Messaging goes through the
    spring-cloud-stream in-memory test binder (TestChannelBinderConfiguration imported in AnalysisApp),
    no broker is needed. Messages are delivered synchronously on the sender's thread, so a REST call returns
    only when the whole analysis chain is completed and a handler error is propagated to the caller.
 - analysis-web
    only serves the static content. Used by the distributed system (one of the docker images).
 - analysis-web-static
    static content. This is where the web interface prepared by the analysis-webinterface project lives.

Messaging
 - Services publish with StreamBridge.send(Constants.XXX_QUEUE, dto).
 - Consumers are Consumer<DTO> beans (xxxConsumer). Their binding is configured in application.yml:
   spring.cloud.function.definition and spring.cloud.stream.bindings.<bean>-in-0.destination / group.
 - The destination in application.yml must equal the corresponding constant in Constants of the api module.
 - Integration tests use the same in-memory binder, so they need no external message broker.

Build
   mvn clean install
 Add -DskipTests to skip tests. Integration tests use embedded MongoDB on port 27028, make sure it is free.
 If the embedded MongoDB has no binary for your OS, add -Dde.flapdoodle.os.override="Linux|X86_64|Ubuntu_24_04"
 (adjust it to the distribution you need).

Run as a monolith
   mvn clean install
   java -jar analysis-app/target/analysis-app-0.1.0-SNAPSHOT.jar
 Then open http://localhost:8080/ in a browser (about page: http://localhost:8080/#/about).

Run as a distributed system
 The build modules are packaged into docker images by ../distributed-system. Steps:
  1. Build the monolith modules (this produces the *-build jars and analysis-web):
       cd analysis-monolith && mvn clean install -DskipTests
  2. Build gatekeeper:
       cd ../gatekeeper && mvn clean package -DskipTests
  3. Copy the jars into the distributed-system folders:
       cd ../distributed-system
       M=../analysis-monolith
       cp $M/analysis-lead-build/target/analysis-lead-build-0.1.0-SNAPSHOT.jar analysis-lead/
       cp $M/analysis-report-build/target/analysis-report-build-0.1.0-SNAPSHOT.jar analysis-report/
       cp $M/analysis-worker-build/target/analysis-worker-build-0.1.0-SNAPSHOT.jar analysis-worker/
       cp $M/analysis-web/target/analysis-web-0.1.0-SNAPSHOT.jar analysis-web/
       cp ../gatekeeper/target/gatekeeper-0.1.0-SNAPSHOT.jar gatekeeper/
  4. Build and tag images, then start, see ../README.txt and ../distributed-system.
