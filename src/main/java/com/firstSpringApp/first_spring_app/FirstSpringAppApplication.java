package com.firstSpringApp.first_spring_app;

import com.firstSpringApp.first_spring_app.model.Address;
import com.firstSpringApp.first_spring_app.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import javax.xml.transform.Source;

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

		// example of tight Coupling - where one obj depends on the other one
		Employee emp1 = new Employee();
		emp1.id = 1084;
		emp1.name = "Sanket";
		emp1.email = "sanketpehere234@gmail.com";
		emp1.designation = "SDE-1";

		Address adrs1 = new Address();
		adrs1.doorNo = 100;
		adrs1.streetName = "New York";
		adrs1.city = "Mumbai";

		emp1.address = adrs1;

		System.out.println("Emp1 is: " + emp1);
		System.out.println("Addrs1 is: " + adrs1);
	}

}
