package PracticeGroup.PracticeGroup;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

public class PracticeGroup {
	WebDriver driver;
	
	  @Test(groups="Smoke")
	  public void Login() {
		  System.out.println("Logged In");
	  }
		  @Test (groups={"Smoke","Sanity"})
		  public void Print() {
			  System.out.println("Printing Progress");
	  }
		  
		  @Test (groups="Smoke")
		  public void Out() {
			  System.out.println("Printing Completed");
	  }
	  @BeforeClass
	  public void beforeClass() {
		  WebDriverManager.chromedriver().setup();
		  driver = new ChromeDriver();
		  
	  }

	  @AfterTest
	  public void afterTest() {
		  driver.close();
	  }

	}
