package yetanothercandidate.superpupercrowler.analysisreport.configuration;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.gag.annotation.disclaimer.HandsOff;
import com.google.gag.enumeration.Consequence;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;

@Configuration
public class AnalysisReportServiceConfiguration {

    @HandsOff(
            byOrderOf = "interface backward compatibility and consistency",
            onPainOf = Consequence.ICE_COLD_STARE
    )
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer analysisReportJsonCustomizer() {
        return builder -> builder
                .modules(new JavaTimeModule())
                // we like date time to be provided in a specific format we can parse !!!
                .featuresToDisable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                // we like backward compatibility!!!
                .featuresToDisable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
    }
}
