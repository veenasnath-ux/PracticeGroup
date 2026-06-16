package PracticeGroup.PracticeGroup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class group {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://stthomas.ac.in");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();
		
	//	driver.quit();

	}

}
