package com.practice;

import org.testng.annotations.Test;

public class LearingThreadPoolSize {
	@Test(priority=1,invocationCount = 5,threadPoolSize =3)
	public void addNewMember() {
		System.out.println("New member added");
	}
	@Test(priority=2,invocationCount = 3,threadPoolSize =2)
	public void editAddeNewMember() {
		System.out.println("The details of the added member is changed");
	}
	@Test(priority=3,invocationCount = 2)
	public void deleteAddeNewMember() {
		System.out.println("The added member has been succesfully deleted");
	}

}
