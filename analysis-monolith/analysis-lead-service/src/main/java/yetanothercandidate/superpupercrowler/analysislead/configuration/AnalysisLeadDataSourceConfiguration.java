package yetanothercandidate.superpupercrowler.analysislead.configuration;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories("yetanothercandidate.superpupercrowler.analysislead.domain.dao")
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisLeadDataSourceConfiguration extends AbstractMongoClientConfiguration {

    @Value("${analysis-lead.mongo.host:localhost}")
    private String mongoHost;

    @Value("${analysis-lead.mongo.port:27017}")
    private Integer port;

    @Value("${analysis-lead.mongo.database:analysis-lead}")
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
