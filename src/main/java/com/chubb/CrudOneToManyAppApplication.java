package com.chubb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = { org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class })
public class CrudOneToManyAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudOneToManyAppApplication.class, args);
	}

}
