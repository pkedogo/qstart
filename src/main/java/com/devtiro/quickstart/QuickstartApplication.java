package com.devtiro.quickstart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//Identifies the springboot application
@SpringBootApplication
public class QuickstartApplication {


//runs the spring application, the main method
	public static void main(String[] args) {
		SpringApplication.run(QuickstartApplication.class, args);
	}

}
