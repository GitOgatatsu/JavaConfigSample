package com.example.demo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.service.BusinessLogic;

@SpringBootApplication
public class JavaConfigSampleApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(JavaConfigSampleApplication.class, args);
	}
	
	
	
	private final BusinessLogic business1;
	private final BusinessLogic business2;
	
	public JavaConfigSampleApplication(
	  @Qualifier( "test" ) BusinessLogic business1,
	  @Qualifier( "sample" ) BusinessLogic business2 ) {
	  
	  this.business1 = business1;
	  this.business2 = business2;
	    
	  }
	
	
	
	@Override
	public void run( String... args ) {
	  business1.doLogic();
	  business2.doLogic();
	  return;
	}
	
	

}
