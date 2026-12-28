package com.example.candidaturas;

import org.springframework.boot.SpringApplication;

public class TestCandidaturasApplication {

	public static void main(String[] args) {
		SpringApplication.from(CandidaturasApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
