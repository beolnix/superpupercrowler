package yetanothercandidate.superpupercrowler;

import de.flapdoodle.embed.mongo.MongodExecutable;
import de.flapdoodle.embed.mongo.MongodProcess;
import de.flapdoodle.embed.mongo.MongodStarter;
import de.flapdoodle.embed.mongo.config.IMongodConfig;
import de.flapdoodle.embed.mongo.config.MongodConfigBuilder;
import de.flapdoodle.embed.mongo.config.Net;
import de.flapdoodle.embed.mongo.distribution.Version;
import de.flapdoodle.embed.process.runtime.Network;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.io.IOException;

@Slf4j
@EnableAutoConfiguration
@SpringBootApplication
@ComponentScan({
        "yetanothercandidate.superpupercrowler.analysisapp",
        "yetanothercandidate.superpupercrowler.analysislead",
        "yetanothercandidate.superpupercrowler.analysisreport",
        "yetanothercandidate.superpupercrowler.analysisworker"

})
@EnableSwagger2
public class AnalysisApp {

    private static String mongoHost = "localhost";
    private static Integer mongoPort = 27028;

    private static MongodProcess mongoProcess;
    private static MongodExecutable mongodExecutable;

    public static void main(String[] args) throws Exception {
        initializeDB();
        registerShutdownHookForMongoDB();
        SpringApplication.run(AnalysisApp.class, args);
    }

    private static void registerShutdownHookForMongoDB() {
        final Thread mainThread = Thread.currentThread();
        Runtime.getRuntime().addShutdownHook(new Thread() {
            public void run() {
                try {
                    shutdownDB();
                    mainThread.join();
                } catch (Exception e) {
                    log.error("Error during shutdown: {}", e.getMessage(), e);
                }
            }
        });
    }

    private static void initializeDB() throws IOException {
        MongodStarter starter = MongodStarter.getDefaultInstance();
        IMongodConfig mongodConfig = new MongodConfigBuilder()
                .version(Version.Main.PRODUCTION)
                .net(new Net(mongoHost, mongoPort, Network.localhostIsIPv6()))
                .build();

        mongodExecutable = starter.prepare(mongodConfig);
        mongoProcess = mongodExecutable.start();
    }

    private static void shutdownDB() throws InterruptedException {
        if (mongodExecutable != null)
            mongodExecutable.stop();
        mongoProcess.stop();
    }
}
