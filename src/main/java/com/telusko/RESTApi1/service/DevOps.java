package com.telusko.RESTApi1.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("devops")
public class DevOps implements Courses {

	@Override
	public Boolean buyTheCourse(Double cost) 
	{
		System.out.println("DevOps course is purchased and cost is "+ cost);
		return true;
	}

}
