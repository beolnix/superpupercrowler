package yetanothercandidate.superpupercrowler;

import de.flapdoodle.embed.mongo.config.Net;
import de.flapdoodle.embed.mongo.distribution.Version;
import de.flapdoodle.embed.mongo.transitions.Mongod;
import de.flapdoodle.embed.mongo.transitions.RunningMongodProcess;
import de.flapdoodle.reverse.StateID;
import de.flapdoodle.reverse.TransitionWalker;
import de.flapdoodle.reverse.transitions.Start;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.stream.binder.test.TestChannelBinderConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

@Slf4j
@EnableAutoConfiguration
@SpringBootApplication
@Import(TestChannelBinderConfiguration.class)
@ComponentScan({
        "yetanothercandidate.superpupercrowler.analysisapp",
        "yetanothercandidate.superpupercrowler.analysislead",
        "yetanothercandidate.superpupercrowler.analysisreport",
        "yetanothercandidate.superpupercrowler.analysisworker"

})
public class AnalysisApp {

    private static String mongoHost = "localhost";
    private static Integer mongoPort = 27028;

    private static TransitionWalker.ReachedState<RunningMongodProcess> mongoProcess;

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

    private static void initializeDB() throws Exception {
        Mongod mongod = Mongod.builder()
                .net(Start.to(Net.class).initializedWith(Net.of(mongoHost, mongoPort, de.flapdoodle.net.Net.localhostIsIPv6())))
                .build();
        mongoProcess = mongod.transitions(Version.Main.V8_0)
                .walker()
                .initState(StateID.of(RunningMongodProcess.class));
    }

    private static void shutdownDB() {
        if (mongoProcess != null) {
            mongoProcess.close();
        }
    }
}
