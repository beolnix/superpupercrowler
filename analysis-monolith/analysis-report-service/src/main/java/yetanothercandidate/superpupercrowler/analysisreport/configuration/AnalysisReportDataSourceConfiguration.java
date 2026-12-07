package yetanothercandidate.superpupercrowler.analysisreport.configuration;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories("yetanothercandidate.superpupercrowler.analysisreport.domain.dao")
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisReportDataSourceConfiguration extends AbstractMongoClientConfiguration {

    @Value("${analysis-report.mongo.host:localhost}")
    private String mongoHost;

    @Value("${analysis-report.mongo.port:27017}")
    private Integer port;

    @Value("${analysis-report.mongo.database:analysis-report}")
    private String mongoDatabase;

    @Override
    protected String getDatabaseName() {
        return mongoDatabase;
    }

    @Override
    public MongoClient mongoClient() {
        return MongoClients.create("mongodb://" + mongoHost + ":" + port);
    }
}
