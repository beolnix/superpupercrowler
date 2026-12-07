Project is written in java with a couple of embedded things.
To build and run this project you only need:
 - jdk 8
 - maven
 - internet

Every service is represented with 3 modules:
 - api
    includes api of the service shared with other services: REST interface, messaging models
 - service
    the service implementation itself
 - build
    deployment unit of a service which can be executed with simple java -jar. Needed for docker image which is used in distributed system.

Such modules are presented for: lead, report and worker services. 
Other modules you may see in this project:
- analysis-app
    monolithic app build which includes all services, serves static content, has embedded mongodb and dummy messaging. just java -jar it and everything is up and running.
    To run monolitic app simply:
     - cd analysis-app
     - mvn clean install
     - java -jar target/application-app-0.1.0-SNAPSHOT
     And then open http://localhost:8080/ in browser
- analysis-web
    dummy application which only serves static context. Needed for distributed system setup. Used in one of the docker images.
- analysis-web-static
    static content only. This is where web interface prepared by analysis-webinterface project lives.