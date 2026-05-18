package com.demowebshop.generic_utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptExecuterUtility {
 
	public JavascriptExecutor js;
	public JavaScriptExecuterUtility(WebDriver driver)
	{
		this.js=(JavascriptExecutor) driver;
	}
	//scrolling
	public void scrollFromTheOriginUsingCoordinates(int x,int y) {
		js.executeScript("window.scrollTo("+x+","+y+")");
	}
	public void scrollFromTheCurrentPositionUsingCoordinates(int x,int y) {
		js.executeScript("window.scrollBy("+x+","+y+")");
	}
	public void scrollToElement(boolean upOrDown,WebElement target) {
		js.executeScript("arguments[0].scrollIntoView("+upOrDown+")",target);
	}
	//clicking
	public void clickOnElement(WebElement target) {
		js.executeScript("arguments[0].click()",target);
	}
	//typing
	public void enterTextInTheElement(String text,WebElement target) {
		js.executeScript("arguments[0].value="+text+"",target);
	}
}