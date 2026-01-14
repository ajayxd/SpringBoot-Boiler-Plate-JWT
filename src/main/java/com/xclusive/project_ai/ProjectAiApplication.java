package com.xclusive.project_ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class ProjectAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectAiApplication.class, args);
	}

}
