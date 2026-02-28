package com.ad.loans_ms;

import com.ad.loans_ms.dto.LoansContactInfoDto;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
/*@ComponentScans({ @ComponentScan("com.mwzera.loans.controller") })
@EnableJpaRepositories("com.mwzera.loans.repository")
@EntityScan("com.mwzera.loans.model")*/
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableConfigurationProperties(value = {LoansContactInfoDto.class})
@OpenAPIDefinition(
        info = @Info(
                title = "Loans microservice REST API Documentation",
                description = "MS-Bank Loans microservice REST API Documentation",
                version = "v1",
                contact = @Contact(
                        name = "Madan Reddy",
                        email = "tutor@mwzera.com",
                        url = "https://www.mwzera.com"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.mwzera.com"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "MS-Bank Loans microservice REST API Documentation",
                url = "https://www.mwzera.com/swagger-ui.html"
        )
)
public class LoansMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoansMsApplication.class, args);
	}

}
