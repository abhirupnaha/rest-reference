package com.abhirup.account;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@SpringBootApplication
// @ComponentScans({@ComponentScan("com.abhirup.account")})
// @EnableJpaRepositories("com.abhirup.account.dao")
// @EntityScan("com.abhirup.account.model")
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
	info = @Info(
		title = "Accounts microservice REST API documentation",
		description = "Demo project to implement microservice",
		version = "v1",
		contact = @Contact(
			name = "Abhirup Naha",
			email = "abhirupnahapro@gmail.com",
			url = "coming soon"
		),
		license = @License(
			name = "Apache 2.0"
		)
	),
	externalDocs = @ExternalDocumentation(
		description = "Personal website",
		url = "coming soon"
	)
) // for spring doc
public class AccountApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountApplication.class, args);
	}

}
