package yetanothercandidate.superpupercrowler.analysislead.configuration;

import com.mongodb.MongoClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.convert.Jsr310Converters;
import org.springframework.data.mongodb.config.AbstractMongoConfiguration;
import org.springframework.data.mongodb.core.convert.CustomConversions;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import java.util.ArrayList;

@Configuration
@EnableMongoRepositories("yetanothercandidate.superpupercrowler.analysislead.domain.dao")
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisLeadDataSourceConfiguration extends AbstractMongoConfiguration {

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
    public MongoClient mongo() throws Exception {
        return new MongoClient(mongoHost, port);
    }

    // mongo and java are friends forever .. or until you next time touch system timezone
    @Override
    public CustomConversions customConversions() {
        return new CustomConversions(
                new ArrayList<>(
                    Jsr310Converters.getConvertersToRegister()
                )
            );
    }
}
