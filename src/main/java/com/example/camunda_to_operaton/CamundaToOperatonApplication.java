package com.example.camunda_to_operaton;

import org.camunda.bpm.spring.boot.starter.annotation.EnableProcessApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@EnableProcessApplication
public class CamundaToOperatonApplication {

	public static void main(String[] args) {
		SpringApplication.run(CamundaToOperatonApplication.class, args);
	}

}
