package com.tn.gov;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.tn.gov")
@EnableJpaRepositories(basePackages = "com.tn.gov.repository")
public class CmurMicroserviceApplication extends SpringBootServletInitializer {
	// the extend and the override to deploy as WAR inside JBoss

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(CmurMicroserviceApplication.class);
	}

	public static void main(String[] args) {
		SpringApplication.run(CmurMicroserviceApplication.class, args);
	}

}
