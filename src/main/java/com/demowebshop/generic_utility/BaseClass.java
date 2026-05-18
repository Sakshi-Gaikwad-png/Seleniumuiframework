package com.demowebshop.generic_utility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	
	@BeforeSuite
	public void configBeforeSuite() {	
	}
	@BeforeTest
	public void configBeforeTest() {
	}
	@BeforeClass
	public void configBeforeClass() {
	}
	@BeforeMethod
	public void configBeforeMethod() {
		
	}
	@AfterMethod
	public void configAfterMethod() {
	}
	@AfterClass
	public void configAfterClass() {
		System.out.println("Terminating the class Execution");
	}
	@AfterTest
	public void configAfterTest() {
		
	}
	@AfterSuite
	public void configAfterSuite() {	
	}
	
	
}
