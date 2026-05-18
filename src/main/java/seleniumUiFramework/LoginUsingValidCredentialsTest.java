package seleniumUiFramework;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginUsingValidCredentialsTest {

	public static void main(String[] args) throws IOException {
		File file=new File("./src/test/resources/CommonDataLogin.properties");
		FileInputStream fis=new FileInputStream(file);
		Properties prop=new Properties();
		prop.load(fis);
		String browser = prop.getProperty("Browser");
		String url = prop.getProperty("URL");
		String email = prop.getProperty("Email");
		String password = prop.getProperty("ValidPassword");
		String title = prop.getProperty("ExpectedTitel");
		fis.close();
		
		// 1.launch browser(chrome)
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//2.navigate to demowebshop
		driver.get(url);
		
		//3.click on login link
		driver.findElement(By.linkText("Log in")).click();
		
		//4.enter valid email and password
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		
		//5.click on login button
		driver.findElement(By.cssSelector("[value='Log in']")).click();
		
		//6.click on account link(email name link)
		driver.findElement(By.xpath("//div[@class='header-links']/..//a[@class='account']")).click();
		
		//7.verify if user is navigated to "my account" page
		WebElement myAccountFile = driver.findElement(By.xpath("//h1"));
		if(myAccountFile.isDisplayed())
		{
			System.out.println("The my account page is dispaly: pass");
		}
		else
		{
			System.out.println("The my account page is dispaly :Fail");
		}
		
		//8.click on logout link  
		driver.findElement(By.linkText("Log out")).click();
		
		//9.Verify if user is navigated to home page.  	
		String expectedTitle=title;
		@Nullable
		String actualTitle = driver.getTitle();
		if(actualTitle.equals(expectedTitle))
		{
			System.out.println("The Test Case status: pass");
		}
		else
		{
			System.out.println("The Test Case status: Fail");
		}
	}

}
