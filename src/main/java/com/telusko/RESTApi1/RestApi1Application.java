package com.telusko.RESTApi1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import com.telusko.RESTApi1.service.Courses;
import com.telusko.RESTApi1.service.Mockito;

@SpringBootApplication
public class RestApi1Application implements CommandLineRunner
{
	@Autowired
	private Courses course;

	public static void main(String[] args) {
		SpringApplication.run(RestApi1Application.class, args);
	
	}

	@Override
	public void run(String... args) throws Exception 
	{
		Boolean status=course.buyTheCourse(56565.5);
		if(status)
			System.out.println("Enrolled successfully");
		else
			System.out.println("Failed to Enroll");
		
	}
	
	@Bean
	@Profile("mock")
	public Mockito createMockitobean()
	{
		return new Mockito();
	}

}
