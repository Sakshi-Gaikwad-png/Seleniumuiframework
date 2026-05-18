package com.demowebshope.object_Repository;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class BuildYourOwnComputerPage {
		WebDriver driver;
		public BuildYourOwnComputerPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		@FindBy(id="product_attribute_16_3_6_19")
		private WebElement RadioButton400gbHDD;
		
		@FindBy(id="add-to-cart-button-16")
		private WebElement AddToCartButton;
		
		
		public WebElement getRadioButton400gbHDD() {
			return RadioButton400gbHDD;
		}


		public WebElement getAddToCartButton() {
			return AddToCartButton;
		}


			//business logic
			public void click400gbHDD() {
				RadioButton400gbHDD.click();
			}
		
			public void clickAddToCartButton() {
				AddToCartButton.click();
			}
			public void chooseHddAndAddToCart() {
				RadioButton400gbHDD.click();
				AddToCartButton.click();
			}
	}


