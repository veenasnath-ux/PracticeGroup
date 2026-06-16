package PracticeGroup.PracticeGroup;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class Assertionntequal {
	WebDriver driver;
	
	  @Test
	  public void Assert() {
		  
		  driver.get("https://www.google.com/");
		  driver.manage().window().maximize();
		  
		  String exp = "Facebook";
		  String act = driver.getTitle();
		  
		  Assert.assertNotEquals(exp,act);
		  
		  System.out.println("Assertion Completed");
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