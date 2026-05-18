package com.practice;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LearingSoftAssert {
	@Test
	public void SampleSoftAssert() {
		String expectedTitle="Home Page";
		String actualTitle="Dashboard";
		SoftAssert sa= new SoftAssert();
		sa.assertEquals(actualTitle, expectedTitle);
		Reporter.log("Pass",true);
		sa.assertAll();
	}
	@Test
	public void SampleSoftAssert1() {
		String expectedTitle="Home Page";
		String actualTitle="Dashboard";
		SoftAssert sa= new SoftAssert();
		sa.assertTrue(actualTitle.equals(expectedTitle));
		Reporter.log("Pass",true);
		sa.assertAll();
	}
}
