package PracticeGroup.PracticeGroup;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

public class Practicelogin {
	WebDriver driver;
	Actions act;
	WebDriverWait wait;
	
  @Test  (groups="Smoke")
  public void Launch() {
	  driver.get("https://www.autoitscript.com/site/autoit/");
	  driver.manage().window().maximize();
	  System.out.println("Launched");
  }
  
  @Test (groups="Smoke")
  public void event1() {
	  act = new Actions(driver);
	  WebElement Autolt = driver.findElement(By.xpath("//button[@aria-label='AutoIt submenu']//*[name()='svg']"));
	  act.moveToElement(Autolt).perform();
	  System.out.println("Clicked");
  }
  
  @Test (groups= {"Smoke","Sanity"})
  public void event2() throws Exception {
	  act = new Actions(driver);
	  Thread.sleep(1000);
		WebElement Over = driver.findElement(By.xpath("//a[@href='https://www.autoitscript.com/site/autoit/']//span[@class='wp-block-navigation-item__label'][normalize-space()='Overview']"));
		act.moveToElement(Over).click().perform(); 
		System.out.println("OverClicked");
  }
  
  @BeforeClass
  public void beforeClass() {
	  WebDriverManager.chromedriver().setup();
	  driver = new ChromeDriver();
	  
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}
