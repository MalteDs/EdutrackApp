package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.demo.configs.ApplicationConfig;
import java.util.logging.Logger;
@SpringBootApplication
public class EdutrackApplication {
	
	private static final Logger log = Logger.getLogger(EdutrackApplication.class.getName());
	
	public static void main(String[] args) {
		SpringApplication.run(EdutrackApplication.class, args);
	}
	
	public void run(String... args) throws Exception {
		@SuppressWarnings("resource")
		ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
	}
	

}
