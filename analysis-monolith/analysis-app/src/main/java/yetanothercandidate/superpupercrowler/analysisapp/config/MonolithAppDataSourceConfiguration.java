package yetanothercandidate.superpupercrowler.analysisapp.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories({
        "yetanothercandidate.superpupercrowler.analysislead.domain.dao",
        "yetanothercandidate.superpupercrowler.analysisreport.domain.dao"
})
public class MonolithAppDataSourceConfiguration extends AbstractMongoClientConfiguration {

    @Value("${analysis-app.mongo.host:localhost}")
    private String mongoHost;

    @Value("${analysis-app.mongo.port:27028}")
    private Integer port;

    @Value("${analysis-app.mongo.database:analysis-app}")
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
