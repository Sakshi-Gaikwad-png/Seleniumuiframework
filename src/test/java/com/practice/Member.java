package com.practice;

import org.testng.annotations.Test;

public class Member {
	@Test
	
	public void addNewMember() {
		System.out.println("New member added");
	}
	@Test
	
	public void editAddeNewMember() {
		System.out.println("The details of the added member is changed");
	}
	@Test
	public void deleteAddeNewMember() {
		System.out.println("The added member has been succesfully deleted");
	}
}
