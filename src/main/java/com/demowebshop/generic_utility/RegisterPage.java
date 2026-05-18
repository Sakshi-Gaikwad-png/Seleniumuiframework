package com.demowebshop.generic_utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);		
	}
	@FindBy(id="gender-male")
	private WebElement genderRedioButton;
	
	@FindBy(id="FirstName")
	private WebElement firstNameTextField;
	
	@FindBy(id="LastName")
	private WebElement lastNameTextField;
	
	@FindBy(id="Email")
	private WebElement emailTextField;
	
	@FindBy(id="Password")
	private WebElement passwordTextField;
	
	@FindBy(id="ConfirmPassword")
	private WebElement confpasswordTextField;
	
	@FindBy(id="register-button")
	private WebElement registerButtonTextField;
	
	
	public WebElement getGenderRedioButton() {
		return genderRedioButton;
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getConfpasswordTextField() {
		return confpasswordTextField;
	}

	public WebElement getRegisterButtonTextField() {
		return registerButtonTextField;
	}
  //JavaUtility ju=new JavaUtility();
	//Buisness Logic
	//public void registerNewUser(String firstName,String lastName,)
	

}
