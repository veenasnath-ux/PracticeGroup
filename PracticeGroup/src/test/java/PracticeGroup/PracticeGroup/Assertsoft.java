package PracticeGroup.PracticeGroup;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class Assertsoft {
	WebDriver driver;
	
	  @Test
	  public void Assert() {
		  
		  driver.get("https://www.google.com/");
		  driver.manage().window().maximize();
		  
		  SoftAssert  soft = new SoftAssert();
		  
		  String exp = "Gogle";
		  String act = driver.getTitle();
		  
		  soft.assertEquals(act, exp);
		 
		  System.out.println("Assertion Completed");
		  
		  WebElement Search = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		  Search.sendKeys("Login");
		  Search.sendKeys(Keys.ENTER);
		  
		  System.out.println("Search Performed");
	  }
		  
	  
	  @BeforeTest
	  public void beforeTest() {
		  
		  WebDriverManager.chromedriver().setup();
		  driver = new ChromeDriver();
	  }

	  @AfterTest
	  public void afterTest() {
		  driver.quit();
	  }

	}
