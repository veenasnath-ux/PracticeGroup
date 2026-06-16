package PracticeGroup.PracticeGroup;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class dataprovider {
	WebDriver driver = new ChromeDriver();
	
	  @Test (dataProvider = "datas")
	  public void f(String s) throws Exception {
		  driver.get("https://www.amazon.in/");
		  driver.manage().window().maximize();
		Thread.sleep(1000);
		 WebElement search =  driver.findElement(By.id("twotabsearchtextbox"));
		 search.sendKeys(s);
		 search.sendKeys(Keys.ENTER);
		 System.out.println("Search Result for" +s);
	  }
	  @BeforeTest
	  public void beforeTest() {
		  WebDriverManager.chromedriver().setup();
	  }

	  @DataProvider (name="datas")
	  
	  public Object[] data() {
		  Object[] input = new Object[4];
		  input[0] = "mobiles";
		  input[1] = "books";
		  input[2] = "pens";
		  input[3] = "dress";
		  return input;
	  }
	  
	  @AfterTest
	  public void afterTest() {
		  driver.quit();
	  }

	}