package com.demowebshop.generic_utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
		
		//to switch the driver control to the child or tab
		public void switchToChildWindowOrTab(WebDriver driver,String childWindow)
		{
			Set<String> allIDS = driver.getWindowHandles();
			for(String windwId:allIDS)
			{
				driver.switchTo().window(windwId);
				if(driver.getCurrentUrl().contains(childWindow))
				{
					break;
				}
			}
		}
		public void switchToChildWindowOrTab(String pageTitle,WebDriver driver)
		{
			Set<String> allIDS = driver.getWindowHandles();
			for(String windwId:allIDS)
			{
				driver.switchTo().window(windwId);
				if(driver.getTitle().contains(pageTitle))
				{
					break;
				}
			}
		}

	//to launch and switch the control to new window
		public void launchNewWindow(WebDriver driver) {
			driver.switchTo().newWindow(WindowType.WINDOW);
			
		}
		//to launch and switch the control to new tab
		public void launchNewTab(WebDriver driver)
		{
			driver.switchTo().newWindow(WindowType.TAB);
		}
		//manage the browser window
		//maximize
		public void  maximizeBrowser(WebDriver driver)
		{
			driver.manage().window().maximize();
		}
		//minimize
		public void minimizeBrowser(WebDriver driver)
		{
			driver.manage().window().minimize();
		}
		//full screen
		public void LaunchBrowserInFullScreen(WebDriver driver)
		{
			driver.manage().window().fullscreen();
		}
		//getSize
		public Dimension fetchBrowserDimention(WebDriver driver)
		{
		  return driver.manage().window().getSize();
		}
		//setSize
		public void setBrowserDimension(WebDriver driver,int width,int hight)
		{
			driver.manage().window().setSize(new Dimension(width,hight));
		}
		//grtPosition
		public Point fetchBrowserCoordinates(WebDriver driver)
		{
		  return driver.manage().window().getPosition();
		}
		public void setBrowserCoordinates(WebDriver driver,int x,int y)
		{
		   driver.manage().window().setPosition(new Point(x,y));
		}
		//implicit wait
		public void addGlobalWaitToPage(WebDriver driver,long seconds)
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		}
		//explicit wait
		public void waitForTheElementToBeVisible(WebDriver driver,long seconds,WebElement element)
		{
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.visibilityOf(element));
		}
		public void waitForTheElementToBeClickablr(WebDriver driver,long seconds,WebElement element)
		{
			WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		//alert
		public void acceptJavascriptPopup(WebDriver driver)
		{
		   driver.switchTo().alert().accept();
		}
		public void dismissJavascriptPopup(WebDriver driver)
		{
		   driver.switchTo().alert().dismiss();
		}
         
		public void addTextAndAcceptJavascriptPopup(WebDriver driver,String inputText)
		{
		   Alert alert=driver.switchTo().alert();
		   alert.sendKeys(inputText);
		   alert.accept();
		}
		public void addTextAndDismissJavascriptPopup(WebDriver driver,String inputText)
		{
		   Alert alert=driver.switchTo().alert();
		   alert.sendKeys(inputText);
		   alert.dismiss();
		}
		public String fetchJavascriptPopupMessage(WebDriver driver,String inputText)
		{
		  return driver.switchTo().alert().getText();
		   
		}
		
         //frames
		public void switchTheControlFrameByIndex(WebDriver driver,int frameIndex)
		{
		  driver.switchTo().frame(frameIndex);  
		}
		public void switchTheControlFrameByAttributeName(WebDriver driver,String nameOrId)
		{
		  driver.switchTo().frame(nameOrId);  
		}
		public void switchTheControlFrameByLocatedWebElement(WebDriver driver,WebElement elemet)
		{
		  driver.switchTo().frame(elemet);  
		}
		public void switchTheControlToParnetFrame(WebDriver driver)
		{
		  driver.switchTo().parentFrame();  
		}
		public void switchTheControlToMainFrame(WebDriver driver)
		{
		  driver.switchTo().defaultContent();  
		}
		//navigation
		public void navigateToWebpage(WebDriver driver,String url)
		{
		  driver.navigate().to(url);  
		}
		public void navigateForwordToWebPage(WebDriver driver)
		{
		  driver.navigate().forward();  
		}
		public void navigateBackToWebPage(WebDriver driver)
		{
		  driver.navigate().back();  
		}
		public void refreshTheWebPage(WebDriver driver)
		{
		  driver.navigate().refresh();
		}
		//get
		public void openThePage(WebDriver driver,String url)
		{
		  driver.get(url);
		}
		//getTitle
		public String fetchOfTheTitleOfCurrentPage(WebDriver driver)
		{
		  return driver.getTitle();
		}
		//getCurrentUrl
		public String fetchOfTheUrlofCurrentPage(WebDriver driver)
		{
		  return driver.getCurrentUrl();
		}
		//close
		public void closeTheCurrentBrowserSWindow(WebDriver driver)
		{
		  driver.close();
		}
		//quit
		public void quitFromTheCurrentBrowser(WebDriver driver)
		{
		  driver.quit();
		}
		
}
