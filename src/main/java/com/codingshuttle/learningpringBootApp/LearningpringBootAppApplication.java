package com.codingshuttle.learningpringBootApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class  LearningpringBootAppApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LearningpringBootAppApplication.class, args);

	}
}
