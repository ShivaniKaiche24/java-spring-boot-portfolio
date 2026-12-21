package com.app;

import java.io.File;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class EvsBackendApplication implements CommandLineRunner {
	//@Value --> anno to inject value of spring expression language (SpEl) into a field
 @Value("${file.upload.location}")
 private String folderName;

	public static void main(String[] args) {
		SpringApplication.run(EvsBackendApplication.class, args);
	}
	
	@Bean
	public ModelMapper modelMapper() {
	
		return new ModelMapper();
	}

	@Override
	public void run(String... args) throws Exception {
		// create images folder if it does not exists
		System.out.println("in Folder"+folderName);
		 File dir=new File(folderName);
		 if(!dir.exists()) {
			 System.out.println("Create Folder/s "+ dir.mkdirs());
	   }
		 else 
			 System.out.println("Folder already exists");
	}
}
