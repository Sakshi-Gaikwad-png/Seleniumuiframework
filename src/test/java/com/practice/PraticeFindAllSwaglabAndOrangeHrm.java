package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.FindAll;
public class PraticeFindAllSwaglabAndOrangeHrm {
    static String OrangUrl="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    static String swaglabUrl="https://accounts.saucelabs.com/am/XUI/#login/";
    static String orangUn="Admin";
    static String orangPwd="admin123";
    static String swagUn="standard-user";
    static String swagPwd="secret_sauce";
	WebDriver driver;
	public PraticeFindAllSwaglabAndOrangeHrm(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
			
	}
	@FindAll({@FindBy(id="user-name"),@FindBy(name="username")})
	private WebElement userName;
	
	@FindAll({@FindBy(id="password"),@FindBy(name="password")})
	private WebElement password;
	
	@FindAll({@FindBy(id="login-button"),@FindBy(css="[type='submit']")})
	private WebElement loginbutton;
	
	public WebElement getUserName() {
		return userName;
	}

	public WebElement getPassword() {
		return password;
	}
	public WebElement getLoginbutton() {
		return loginbutton;
	}

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(swaglabUrl);
		//write selenium in search field
		PraticeFindAllSwaglabAndOrangeHrm pfa=new PraticeFindAllSwaglabAndOrangeHrm(driver);
		pfa.getUserName().sendKeys(swagUn);
		pfa.getPassword().sendKeys(swagPwd);
		pfa.getLoginbutton().click();
		


	}

}
