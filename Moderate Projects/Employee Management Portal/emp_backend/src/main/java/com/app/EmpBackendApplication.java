package com.app;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EmpBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmpBackendApplication.class, args);
	}

	// Configure ModelMapper as a spring bean  ---> gets calls exactly once when application strats
	@Bean
	public ModelMapper mapper() {
		return new ModelMapper();
	}
}
 