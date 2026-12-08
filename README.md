# Spring Cloud Stream Showcase: Distributed System or Monolith

A web-page analysis application that demonstrates how to build services around
[Spring Cloud Stream](https://spring.io/projects/spring-cloud-stream) so that **the same code** can be delivered as:

- **a distributed system**: independent services (lead, report, worker) talking through a RabbitMQ message broker, or
- **a monolith**: a single jar where the same messages are delivered in-memory, synchronously, with no broker.

It is meant as a reference for real projects: the broker is an infrastructure choice, not something the business code knows about.

## Key ideas

- **Messaging contract = DTOs and destination names.** Each `*-api` module contains only REST interfaces, message DTOs and a `Constants` class with the destination (queue) names. There is no messaging infrastructure code in the API modules.
- **Publishing:** services call `StreamBridge.send(Constants.XXX_QUEUE, dto)`.
- **Consuming:** handlers are plain `Consumer<DTO>` beans (`xxxConsumer`). Their binding is configured in `application.yml`:
  `spring.cloud.function.definition` and `spring.cloud.stream.bindings.<bean>-in-0.destination` / `group`.
  The `destination` must equal the matching constant in `Constants`.
- **The binder decides the transport:**
  - distributed builds (`*-build`) have the RabbitMQ binder on the classpath;
  - the monolith (`analysis-app`) excludes the RabbitMQ binder and imports the in-memory `TestChannelBinderConfiguration`.
- **Tests need no broker.** Integration tests use the same in-memory binder, so messages are propagated immediately on the sender's thread, without extra threads.

> **Monolith semantics differ from the distributed build.** The in-memory binder runs handlers on the sender's thread. A REST call returns only when the whole analysis chain has completed, and a handler error is propagated to the caller. With RabbitMQ the processing is asynchronous and the sender is not blocked.

## Architecture

```
REST ──> analysis-lead ──reportTriggerQueue──> analysis-report ──basicAnalysisQueue / loginFormAnalysisQueue──> analysis-worker
                                                     ^                                                              │
                                                     └────── basicAnalysisReportQueue / loginFormAnalysisReportQueue ┘
```

| Service | Responsibility |
|---|---|
| `analysis-lead` | Accepts an URL, stores the lead in MongoDB, triggers report generation |
| `analysis-report` | Orchestrates analysis requests, stores and serves reports |
| `analysis-worker` | Downloads the page and performs the basic and login-form analyses |
| `analysis-web` | Serves the static web interface |
| `gatekeeper` | API gateway of the distributed system |

## Repository layout

| Directory | Description |
|---|---|
| `analysis-monolith` | Maven multi-module project with all services (see below) |
| `analysis-webinterface` | Client-side application sources (TypeScript, Vite, Bootstrap 5). Built output is copied to `analysis-monolith/analysis-web-static` |
| `gatekeeper` | Spring Cloud Gateway application used by the distributed system |
| `distributed-system` | Dockerfiles and `docker-compose.yml` for the distributed setup |

### `analysis-monolith` modules

Each service (lead, report, worker) has three modules:

- `*-api`: REST interfaces, message DTOs, `Constants` with queue names. Shared with other services.
- `*-service`: implementation: REST controllers, listeners, `Consumer<DTO>` beans, persistence.
- `*-build`: deployment unit, executable with `java -jar`, RabbitMQ binder. Used for the docker images.

Other modules:

- `analysis-app`: the monolith. Includes all services, static content, embedded MongoDB and the in-memory binder.
- `analysis-web`: serves static content only (distributed system).
- `analysis-web-static`: the static content.

## Requirements

- JDK 21 or newer
- Maven 3.x
- Internet access (Maven dependencies; embedded MongoDB binaries are downloaded on first start)
- Docker with the Compose plugin (distributed system only)

Embedded MongoDB listens on port `27028` (tests and monolith), make sure it is free. If it has no binary for your OS, pass for example
`-Dde.flapdoodle.os.override="Linux|X86_64|Ubuntu_24_04"` (adjust to your OS) to Maven or `java`.

## Build

```bash
cd analysis-monolith
mvn clean install          # add -DskipTests to skip tests
```

## Run as a monolith

```bash
cd analysis-monolith
mvn clean install
java -jar analysis-app/target/analysis-app-0.1.0-SNAPSHOT.jar
```

Open <http://localhost:8080/> (about page: <http://localhost:8080/#/about>).

## Run as a distributed system

The jars and images are not prebuilt. From the repository root:

1. Build the monolith modules (produces the `*-build` jars and `analysis-web`):

   ```bash
   cd analysis-monolith && mvn clean install -DskipTests && cd ..
   ```

2. Build gatekeeper:

   ```bash
   cd gatekeeper && mvn clean package -DskipTests && cd ..
   ```

3. Copy the jars into the docker contexts:

   ```bash
   M=analysis-monolith
   D=distributed-system
   cp $M/analysis-lead-build/target/analysis-lead-build-0.1.0-SNAPSHOT.jar $D/analysis-lead/
   cp $M/analysis-report-build/target/analysis-report-build-0.1.0-SNAPSHOT.jar $D/analysis-report/
   cp $M/analysis-worker-build/target/analysis-worker-build-0.1.0-SNAPSHOT.jar $D/analysis-worker/
   cp $M/analysis-web/target/analysis-web-0.1.0-SNAPSHOT.jar $D/analysis-web/
   cp gatekeeper/target/gatekeeper-0.1.0-SNAPSHOT.jar $D/gatekeeper/
   ```

4. Build and tag the images (`docker-compose.yml` refers to `docker.io/yetanothercandidate/<name>:0.1.0`):

   ```bash
   cd distributed-system
   for s in analysis-lead analysis-report analysis-worker analysis-web gatekeeper; do
     docker build -t docker.io/yetanothercandidate/$s:0.1.0 ./$s
   done
   ```

   `docker compose build` builds and tags the same images.

5. Start everything:

   ```bash
   docker compose up -d
   ```

   Compose waits for the MongoDB (`mongo:8.0`) and RabbitMQ (`rabbitmq:4-management`) healthchecks before starting the Java services.
   Check with `docker compose ps` and `docker compose logs -f`.
   Open <http://localhost:8080/>. Stop the monolith first, otherwise port 8080 collides.
   RabbitMQ management UI: <http://localhost:15672> (`guest`/`guest`); every queue should have one consumer.

6. Stop: `docker compose down`

The services read the configuration from the jar (`application.yml` with the Spring Cloud Stream bindings) plus the `application.yml` next to `run.sh`
(`spring.config.additional-location`), which points to the `message-broker` and `mongo` hosts.

## Web interface development

The web interface is a small TypeScript application built with [Vite](https://vite.dev) (Node.js 22+; developed on Node 24). It has no UI framework: Bootstrap 5 for styling and a tiny hash router.

```bash
cd analysis-webinterface
npm install
npm run dev        # dev server on http://localhost:3000, proxies /api to http://localhost:8080
npm test           # unit tests (Vitest)
npm run build      # type-check and build into analysis-webinterface/dist
```

The dev server proxies backend requests to <http://localhost:8080/>, so start the monolith first.

To publish a new build so that Java serves it, replace the static content and rebuild the Java modules:

```bash
rm -rf analysis-monolith/analysis-web-static/src/main/resources/public/*
cp -R analysis-webinterface/dist/* analysis-monolith/analysis-web-static/src/main/resources/public/
cd analysis-monolith && mvn clean install -DskipTests
```

## Scaling

Consumers bind with a `group`, so with RabbitMQ several instances of a service share the queue as competing consumers. This lets the services scale horizontally.
