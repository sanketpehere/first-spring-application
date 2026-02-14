package com.firstSpringApp.first_spring_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//@SpringBootApplication
// above annotation is made up of following 3 annotations, so we can write them
// instead of @SpringBootApplication
// as follows
@Configuration
@EnableAutoConfiguration
@ComponentScan
public class FirstSpringAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringAppApplication.class, args);
		// This is the entry point for the whole application
		// here tomcat server has default port no 8080
		// changing port
		//server.port = 7788; go to application properties and change there
		System.out.println("Hi");
	}

}
