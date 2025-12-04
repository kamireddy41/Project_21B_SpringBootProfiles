package com.telusko.RESTApi1.service;

public class Mockito implements Courses 
{

	@Override
	public Boolean buyTheCourse(Double cost)
	{
		System.out.println("Mockito course is purchased and cost is "+ cost);
		return true;
	}

}
