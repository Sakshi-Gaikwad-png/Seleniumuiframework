package com.practice;

import org.testng.annotations.Test;

public class StudentInfo extends SampleBaseClass{

	@Test
	 public void addUserFName() {
		System.out.println("Adding an Student Fname");
	}
	@Test
	
	 public void addUserLName() {
			System.out.println("Adding an Student Lname");
		}
	 
	 public class StudentEduInfo  extends SampleBaseClass{
		@Test
		
		 public void AddStudentStd() {
			System.out.println("Adding an Student Standard");
		 }
		@Test
		 public void AddStudentMarks() {
			System.out.println("Adding an Student Marks");
		 }
	 }
}
