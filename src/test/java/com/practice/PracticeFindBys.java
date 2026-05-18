package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class PracticeFindBys {
	WebDriver driver;
	public PracticeFindBys(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
			
	}
	@FindBys({@FindBy(id="APjFqb"),@FindBy(xpath="//textarea[@aria-label='Search']")})
	private WebElement searchTextField;
	
	public WebElement getSearchTextField() {
		return searchTextField;
	}
	public static void main(String[] args){
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		//write selenium in search field
		PracticeFindBys pfd=new PracticeFindBys(driver);
		pfd.getSearchTextField().sendKeys("selenium");
		
	}
	
	
}
