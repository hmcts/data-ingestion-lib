package uk.gov.hmcts.reform.data.ingestion.configuration;

import jakarta.validation.ConstraintValidatorFactory;
import org.apache.camel.component.bean.validator.HibernateValidationProviderResolver;
import org.hibernate.validator.constraintvalidation.spi.DefaultConstraintValidatorFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ValidatorConfig {

    @Bean("myValidationProviderResolver")
    HibernateValidationProviderResolver hibernateValidationProviderResolver() {
        return new HibernateValidationProviderResolver();
    }

    @Bean("myConstraintValidatorFactory")
    ConstraintValidatorFactory constraintValidatorFactory() {
        return new DefaultConstraintValidatorFactory();
    }

}
