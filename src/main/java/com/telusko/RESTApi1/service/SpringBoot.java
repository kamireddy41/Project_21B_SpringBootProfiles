package com.telusko.RESTApi1.service;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Primary
@Profile({"sb","jen", "doc"})
public class SpringBoot implements Courses {

	@Override
	public Boolean buyTheCourse(Double cost) {
		System.out.println("Spring course is purchased and cost is "+ cost);
		return true;
	}

}
