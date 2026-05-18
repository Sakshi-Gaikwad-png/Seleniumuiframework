package com.practice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class SampleBaseClass {
	@BeforeSuite
	public void confiBeforeSuite() {
		System.out.println("---Executing BeforeSuite-----");
		
	}
	@BeforeTest
	public void confiBeforeTest() {
		System.out.println("---Executing BeforeTest-----");
		
	}
	@BeforeClass
	public void confiBeforeclass() {
		System.out.println("---Executing BeforeClass-----");
		
	}
	
	@BeforeMethod
	public void confiBeforeMethod() {
		System.out.println("---Executing BeforeMethod-----");
		
	}
	@AfterMethod
	public void confiAfterMethod() {
		System.out.println("---Executing AfterMethod-----");
		
	}
	@AfterClass
	public void confiAfterClass() {
		System.out.println("---Executing AfterClass-----");
		
	}
	@AfterTest
	public void confiAfterTest() {
		System.out.println("---Executing AfterTest-----");
		
	}
	@AfterSuite
	public void confiAfterSuite() {
		System.out.println("---Executing AfterSuite-----");
		
	}
	
	

}
	
  
