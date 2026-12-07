Solution description:
In the given timeframe I was not able to finish Optional part, but prepared a demonstration of a distributed system of how I see it. Proposed solution design should let application be horizontal scaled so question about performance should not be a problem.

Main description of a project is on the about page of the web interface. Please read details below to get an idea of how get there

build: "-Dde.flapdoodle.os.override=Linux|X86_64|Ubuntu|Ubuntu_24_04"
run: java -jar target/analysis-app-0.1.0-SNAPSHOT.jar -Dde.flapdoodle.os.override="Linux|X86_64|Ubuntu_24_04"

Components:
1. analysis-monolith
   Java application. Pre-requirements:
    - jdk 8
    - maven 3.x
   to launch do the following steps:
    - cd analysis-monolith
    - mvn clean install
    - java -jar analysis-app/target/analysis-app-0.1.0-SNAPSHOT.jar
   after it is up and running, open http://localhost:8080/ in browser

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
   Gatekeeper app is needed for demonstration purposes of distributed system based on the *-build* modules from the analysis-monolith app. It is java app. There is no need to keep it running, but if you would like to:
   - cd gatekeeper
   - mvn clean install
   - java -jar target/gatekeeper-0.1.0-SNAPSHOT.jar

4. distributed-system
   It is a distributed system built for demonstration purposes of how the application above could be open for the horizontal scaling.
   Pre-requirements:
    - docker
    - docker-compose
   To run distributed system:
    - cd distributed-system
    - docker-compose up
   Wait until everything is up and running, and when you don't see any errors (order of launch is not defined and if database is not yet running java applications will print error and automatically restart), so and when you don't see any errors, open http://localhost:8080/ . Make sure monolithic app is down otherwise there will be port collision.
   Please find docker files of all images in the distributed-system. You don't need to build them as I published everything on docker.io public registry using anonymous account. But just in case you will be interested.

Please find futher description of a system on About page of web interface, both monolithic app and distributed system have it: http://localhost:8080/#/about  
