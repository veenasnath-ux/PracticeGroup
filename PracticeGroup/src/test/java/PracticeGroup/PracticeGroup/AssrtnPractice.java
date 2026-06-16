package PracticeGroup.PracticeGroup;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class AssrtnPractice {
	 WebDriver driver;
	
	  @Test (priority=1)
	  public void Launch() throws Exception {
		  driver.get("https://stthomas.ac.in/");
		  driver.manage().window().maximize();
		  System.out.println("Launched");
		  
	  }
	  @Test (priority=2)
	  public void Title() {
		  String exp = "St. Thomas College (Autonomous) | Thrissur";
		  String act = driver.getTitle();
		  
		  Assert.assertEquals(act, exp);
		  System.out.println("Assertion Completed");
		  
	  }  
	  
	  @Test (priority=3)
	  public void Logo() {
		  WebElement logo = driver.findElement(By.xpath("//img[@alt='St Thomas College (Autonomous) Logo']"));
		  
		  
		  Assert.assertEquals(logo.isDisplayed(), true);
		  System.out.println("Logo is Displayed");
		  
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
