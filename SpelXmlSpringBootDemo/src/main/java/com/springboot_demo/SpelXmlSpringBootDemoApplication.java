package com.springboot_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:beans.xml")
public class SpelXmlSpringBootDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpelXmlSpringBootDemoApplication.class, args);
	}

}
