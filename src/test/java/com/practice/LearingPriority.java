package com.practice;

import org.testng.annotations.Test;

public class LearingPriority {
	@Test(priority=0)
	
	public void addNewMember() {
		System.out.println("New member added");
	}
	@Test(priority=1)
	
	public void editAddeNewMember() {
		System.out.println("The details of the added member is changed");
	}
	@Test(priority=2)
	public void deleteAddeNewMember() {
		System.out.println("The added member has been succesfully deleted");
	}
}
