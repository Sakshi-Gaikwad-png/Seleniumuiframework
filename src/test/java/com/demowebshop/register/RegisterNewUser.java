package com.demowebshop.register;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.JavaUtility;
import com.demowebshop.generic_utility.WebDriverUtility;

public class RegisterNewUser {
@Test
	 public void registerAsNewUser() throws EncryptedDocumentException, IOException{
		//reading the test data for excel file
		File file=new File("./src/test/resources/DWS_TestData/RegisterNewUser.xlsx");
		FileInputStream fis=new FileInputStream(file);
	    Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet("RegisterNewUser");
	     Row row = sheet.getRow(2);
	     String fn=row.getCell(0).getStringCellValue();
	     String ln=row.getCell(1).getStringCellValue();
	     String email=row.getCell(2).getStringCellValue();
	     String pwd=row.getCell(3).getStringCellValue();
	     wb.close();
			
	     File pfile=new File("./src/test/resources/CommonDataLogin.properties");
			FileInputStream pfis=new FileInputStream(pfile);
			Properties prop=new Properties();
			prop.load(pfis);
            String url = prop.getProperty("URL");
			String browser=prop.getProperty("Browser");
		
		WebDriver driver=null;
		if(browser.contains("chrome"))
		{
			driver=new ChromeDriver();
			
		}
		else if(browser.contains("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browser.contains("edge"))
		{
			driver=new EdgeDriver();
		}
		  JavaUtility ju=new JavaUtility();
		    WebDriverUtility wdu=new WebDriverUtility();
		    wdu.maximizeBrowser(driver);
		    wdu.addGlobalWaitToPage(driver, 10);
		    wdu.openThePage(driver, url);
		//click on register link
		driver.findElement(By.linkText("Register")).click();
		//entering details
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(fn);
		driver.findElement(By.id("LastName")).sendKeys(ln);
		driver.findElement(By.id("Email")).sendKeys(email);
		//driver.findElement(By.id("Email")).sendKeys(FirstPartOfEmail+ju.getRandomNumber(99999)+SecondPartOfEmail);
		driver.findElement(By.id("Password")).sendKeys(pwd);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(pwd);

		//click on register button
		driver.findElement(By.id("register-button")).click();
	}

}
