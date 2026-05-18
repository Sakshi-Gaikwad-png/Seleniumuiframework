package com.practice;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class LearingHardAssert {
	@Test
	public void sampleHardAssert() {
		String expectedCondition="Title";
		String actualCondition="Title";
		Assert.assertEquals(actualCondition, expectedCondition);
		Reporter.log("pass",true);
	}
	@Test
	public void sampleHardAssert1() {
		String expectedCondition="Title";
		String actualCondition="Title";
		Assert.assertTrue(expectedCondition.equals(actualCondition));
		Reporter.log("pass",true);
	}
}
