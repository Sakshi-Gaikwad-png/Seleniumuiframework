package com.demowebshope.object_Repository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class Homepage {
		public WebDriver driver;
		public Homepage(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		@FindBy(linkText = "Log in") 
		private WebElement loginLink;
		
		@FindBy(xpath = "//div[@class='header-links']//a[@class='account']")
		private WebElement myAccountLink;
		
		@FindBy(linkText = "Log out")
		private WebElement logOutLink;
		
		@FindBy(linkText = "Register")
		private WebElement registerLink;
		
		@FindBy(partialLinkText="Computers")
		private WebElement computersLink;
		
		@FindBy(linkText="Shopping cart")
		private WebElement shoppingCartLink;
		
		public WebElement getLoginLink() {
			return loginLink;
		}

		public WebElement getMyAccountLink() {
			return myAccountLink;
		}
		
		public WebElement getLogOutLink() {
			return logOutLink;
		} 
		
		
		public void clickOnLoginLink() {
			loginLink.click();
		}
		
		public void clickOnMyAccountLink() {
			myAccountLink.click();
		}
		
		public void clickOnLogOutLink() {
			logOutLink.click();
		}

		
		public WebElement getRegisterLink() {
			return registerLink;
		}

		public WebElement getComputersLink() {
			return computersLink;
		}
		
		
		//business logic
		
	   public WebElement getShoppingCartLink() {
			return shoppingCartLink;
		}

	   public void clickOnCopmutersLink() {
		   computersLink.click();
	   }
	   
	   public void clickOnshoppingCartLink() {
			shoppingCartLink.click();
		}
	}


