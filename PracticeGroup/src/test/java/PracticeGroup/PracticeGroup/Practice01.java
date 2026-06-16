package PracticeGroup.PracticeGroup;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;

public class Practice01 {
	WebDriver driver;
	Actions act;
		
  @Test (priority=1)
  public void Launch() throws Exception {
	  driver.get("https://stthomas.ac.in/");
	  driver.manage().window().maximize();
	  Thread.sleep(2000);
	  System.out.println("Launched");
	  
  }
 
@Test (priority=2)
  public void Department() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();
		 System.out.println("Department Hover");
  }
  
@Test (priority=3)
public void Arts() {
	
		act = new Actions(driver);
		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
		  System.out.println("Arts Hover");
}

@Test (priority=4)
public void ArtsEnglish() throws Exception {
	
		act = new Actions(driver);
		WebElement Eng = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(Eng).click().perform();
		 Thread.sleep(2000);
		  System.out.println("English Clicked");
}

@Test (priority=5)
public void EngAbout() throws InterruptedException {
	 
		act = new Actions(driver);
		WebElement EngAbout = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(EngAbout).click().perform();
		Thread.sleep(2000);
	    System.out.println("AboutEnglish Clicked");
}


@Test (priority=6)
public void Dep() {
	   
	    act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=7)
public void Economic() throws Exception {
	 
		act = new Actions(driver);
		WebElement Economic = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(Economic).click().perform();
		Thread.sleep(1000);
		  System.out.println("Economic Clicked");
}


@Test (priority=8)
public void EcoFac() throws Exception {
	 
		act = new Actions(driver);
		WebElement EcoFac = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[3]/a[1]/span[1]"));
		act.moveToElement(EcoFac).click().perform();
		Thread.sleep(1000);
		  System.out.println("Economic Faculty Clicked");
}

@Test (priority=9)
public void Dep1() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=10)
public void EngSF() throws Exception {
	 
		act = new Actions(driver);
		WebElement EngSF = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[3]/a[1]/span[1]"));
		act.moveToElement(EngSF).click().perform();
		Thread.sleep(1000);
		  System.out.println("English SF Clicked");
}

@Test (priority=11)
public void EngDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement EngDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[10]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(EngDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("EnglishSF Dept Clicked");
}

@Test (priority=13)
public void Dep2() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=14)
public void Language() throws Exception {
	 
		act = new Actions(driver);
		WebElement Language = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[4]/a[1]/span[1]"));
		act.moveToElement(Language).click().perform();
		Thread.sleep(1000);
		  System.out.println("Language Clicked");
}

@Test (priority=15)
public void LangDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement LangDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(LangDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Language Dept Clicked");
}


@Test (priority=16)
public void Dep3() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=17)
public void Hindi() throws Exception {
	 
		act = new Actions(driver);
		WebElement Hindi = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[5]/a[1]/span[1]"));
		act.moveToElement(Hindi).click().perform();
		Thread.sleep(1000);
		  System.out.println("Hindi Clicked");
}

@Test (priority=18)
public void HindiDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement HindiDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(HindiDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Language Dept Clicked");
}


@Test (priority=19)
public void Dep4() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=20)
public void History() throws Exception {
	 
		act = new Actions(driver);
		WebElement History = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[6]/a[1]/span[1]"));
		act.moveToElement(History).click().perform();
		Thread.sleep(1000);
		  System.out.println("History Clicked");
}

@Test (priority=21)
public void HistoryDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement HistoryDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(HistoryDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("History Dept Clicked");
}

@Test (priority=22)
public void Dep5() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=23)
public void Mal() throws Exception {
	 
		act = new Actions(driver);
		WebElement Mal = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[7]/a[1]/span[1]"));
		act.moveToElement(Mal).click().perform();
		Thread.sleep(1000);
		  System.out.println("Mal Clicked");
}

@Test (priority=24)
public void MalDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement MalDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(MalDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Malayalam Dept Clicked");
}


@Test (priority=25)
public void Dep6() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=26)
public void Political() throws Exception {
	 
		act = new Actions(driver);
		WebElement Political = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[8]/a[1]/span[1]"));
		act.moveToElement(Political).click().perform();
		Thread.sleep(1000);
		  System.out.println("Political Clicked");
}

@Test (priority=27)
public void PolDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement PolDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(PolDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Political Dept Clicked");
}


@Test (priority=28)
public void Dep7() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=29)
public void Sanskrt() throws Exception {
	 
		act = new Actions(driver);
		WebElement Sanskrt = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[9]/a[1]/span[1]"));
		act.moveToElement(Sanskrt).click().perform();
		Thread.sleep(1000);
		  System.out.println("Sanskrt Clicked");
}

@Test (priority=30)
public void SanDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement SanDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(SanDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Sanskrit Dept Clicked");
}


@Test (priority=31)
public void Dep8() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement arts = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(arts).perform();
}

@Test (priority=32)
public void Crime() throws Exception {
	 
		act = new Actions(driver);
		WebElement Crime = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[1]/ul[1]/li[10]/a[1]/span[1]"));
		act.moveToElement(Crime).click().perform();
		Thread.sleep(1000);
		  System.out.println("Crime Clicked");
}

@Test (priority=33)
public void CrimeDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement CrimeDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(CrimeDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Crime Dept Clicked");
}


@Test (priority=34)
public void Dep9() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		System.out.println("Science Hover");
}

@Test (priority=35)
public void Botany() throws Exception {
	 
		act = new Actions(driver);
		WebElement Botany = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(Botany).click().perform();
		Thread.sleep(1000);
		  System.out.println("Botany Clicked");
}

@Test (priority=36)
public void BotDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement BotDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(BotDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Botany Dept Clicked");
}

@Test (priority=37)
public void Dep10() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		System.out.println("Science Hover");
}

@Test (priority=38)
public void Chemistry() throws Exception {
	 
		act = new Actions(driver);
		WebElement Chemistry = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(Chemistry).click().perform();
		Thread.sleep(1000);
		  System.out.println("Chemistry Clicked");
}

@Test (priority=39)
public void ChemDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement ChemDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(ChemDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Chemistry Dept Clicked");
}


@Test (priority=40)
public void Dep11() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=41)
public void ComApp() throws Exception {
	 
		act = new Actions(driver);
		WebElement ComApp = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[3]/a[1]/span[1]"));
		act.moveToElement(ComApp).click().perform();
		Thread.sleep(1000);
		  System.out.println("ComApp Clicked");
}

@Test (priority=42)
public void CompsDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement ComDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(ComDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Computer Dept Clicked");
}


@Test (priority=43)
public void Dep12() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=44)
public void ComSC() throws Exception {
	 
		act = new Actions(driver);
		WebElement ComSC = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[4]/a[1]/span[1]"));
		act.moveToElement(ComSC).click().perform();
		Thread.sleep(1000);
		  System.out.println("ComSC Clicked");
}

@Test (priority=45)
public void ComSDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement ComSDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(ComSDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Computer Science Dept Clicked");
}


@Test (priority=46)
public void Dep13() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=47)
public void Elec() throws Exception {
	 
		act = new Actions(driver);
		WebElement Elec = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[5]/a[1]/span[1]"));
		act.moveToElement(Elec).click().perform();
		Thread.sleep(1000);
		  System.out.println("Elec Clicked");
}

@Test (priority=48)
public void EleDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement EleDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(EleDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Electronics Dept Clicked");
}

@Test (priority=49)
public void Dep14() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=50)
public void Phys() throws Exception {
	 
		act = new Actions(driver);
		WebElement Phys = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[6]/a[1]/span[1]"));
		act.moveToElement(Phys).click().perform();
		Thread.sleep(1000);
		  System.out.println("Phys Clicked");
}

@Test (priority=51)
public void PhysDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement PhyDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(PhyDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Physics Dept Clicked");
}

@Test (priority=52)
public void Dep15() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=53)
public void Stat() throws Exception {
	 
		act = new Actions(driver);
		WebElement Stat = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[7]/a[1]/span[1]"));
		act.moveToElement(Stat).click().perform();
		Thread.sleep(1000);
		  System.out.println("Stat Clicked");
}

@Test (priority=54)
public void StatDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement StatDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(StatDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Stat Dept Clicked");
}


@Test (priority=55)
public void Dep17() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=56)
public void Maths() throws Exception {
	 
		act = new Actions(driver);
		WebElement Maths = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[8]/a[1]/span[1]"));
		act.moveToElement(Maths).click().perform();
		Thread.sleep(1000);
		  System.out.println("Maths Clicked");
}

@Test (priority=57)
public void MathsDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement MathsDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(MathsDep).click().perform();
		Thread.sleep(1000);
		  System.out.println("Maths Dept Clicked");
}


@Test (priority=58)
public void Dep18() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=59)
public void Zoo() throws Exception {
	 
		act = new Actions(driver);
		WebElement Zoo = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[9]/a[1]/span[1]"));
		act.moveToElement(Zoo).click().perform();
		Thread.sleep(1000);
		  System.out.println("Zoo Clicked");
}

@Test (priority=60)
public void ZooDEp() throws Exception {
	 
		act = new Actions(driver);
		WebElement ZooDEp = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(ZooDEp).click().perform();
		Thread.sleep(1000);
		  System.out.println("Zoo Dept Clicked");
}


@Test (priority=61)
public void Dep19() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=62)
public void Physco() throws Exception {
	 
		act = new Actions(driver);
		WebElement Physco = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[10]/a[1]/span[1]"));
		act.moveToElement(Physco).click().perform();
		Thread.sleep(1000);
		  System.out.println("Physco Clicked");
}

@Test (priority=63)
public void PhyscoDEp() throws Exception {
	 
		act = new Actions(driver);
		WebElement PhyscoDEp = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(PhyscoDEp).click().perform();
		Thread.sleep(1000);
		  System.out.println("Physco Dept Clicked");
}


@Test (priority=64)
public void Dep20() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=65)
public void DataSce() throws Exception {
	 
		act = new Actions(driver);
		WebElement DataSce = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[11]/a[1]/span[1]"));
		act.moveToElement(DataSce).click().perform();
		Thread.sleep(1000);
		  System.out.println("Data Science Clicked");
}

@Test (priority=66)
public void DataSceDEp() throws Exception {
	 
		act = new Actions(driver);
		WebElement DataSceDEp = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(DataSceDEp).click().perform();
		Thread.sleep(1000);
		  System.out.println("Data Sc Dept Clicked");
}


@Test (priority=67)
public void Dep21() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement science = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(science).perform();
		
}

@Test (priority=68)
public void ForSC() throws Exception {
	 
		act = new Actions(driver);
		WebElement ForSC = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[2]/ul[1]/li[12]/a[1]/span[1]"));
		act.moveToElement(ForSC).click().perform();
		Thread.sleep(1000);
		  System.out.println("Forensic Clicked");
}

@Test (priority=69)
public void ForSCDEp() throws Exception {
	 
		act = new Actions(driver);
		WebElement ForSCDEp = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(ForSCDEp).click().perform();
		Thread.sleep(1000);
		  System.out.println("Forensic Sc Dept Clicked");
}


@Test (priority=70)
public void Dep22() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement Commerce = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[3]/a[1]/span[1]"));
		act.moveToElement(Commerce).perform();
		
		
}

@Test (priority=71)
public void Comrc() throws Exception {
	 
		act = new Actions(driver);
		WebElement Comrc = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[3]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(Comrc).click().perform();
		Thread.sleep(1000);
		  System.out.println("Comrc Clicked");
}

@Test (priority=72)
public void CDEp() throws Exception {
	 
		act = new Actions(driver);
		WebElement CDEp = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(CDEp).click().perform();
		Thread.sleep(1000);
		  System.out.println("CDEp Dept Clicked");
}


@Test (priority=73)
public void Dep23() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement Commerce = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[3]/a[1]/span[1]"));
		act.moveToElement(Commerce).perform();
		
		
}

@Test (priority=74)
public void Comrcsf() throws Exception {
	 
		act = new Actions(driver);
		WebElement Comrcsf = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[3]/ul[1]/li[2]/a[1]/span[1]"));
		act.moveToElement(Comrcsf).click().perform();
		Thread.sleep(1000);
		  System.out.println("Comrcsf Clicked");
}

@Test (priority=75)
public void CmDEp() throws Exception {
	 
		act = new Actions(driver);
		WebElement CmDEp = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(CmDEp).click().perform();
		Thread.sleep(1000);
		  System.out.println("CmDEp Dept Clicked");
}

@Test (priority=76)
public void Dep24() {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement Commerce = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[3]/a[1]/span[1]"));
		act.moveToElement(Commerce).perform();
		
		
}

@Test (priority=77)
public void Mas() throws Exception {
	 
		act = new Actions(driver);
		WebElement Mas = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[3]/ul[1]/li[3]/a[1]/span[1]"));
		act.moveToElement(Mas).click().perform();
		Thread.sleep(1000);
		  System.out.println("Mas Clicked");
}

@Test (priority=78)
public void MsDEp() throws Exception {
	 
		act = new Actions(driver);
		WebElement MsDEp = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(MsDEp).click().perform();
		Thread.sleep(1000);
		  System.out.println("MsDEp Dept Clicked");
}


@Test (priority=79)
public void Medica() throws Exception {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement Medical = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[5]/a[1]/span[1]"));
		act.moveToElement(Medical).click().perform();
		Thread.sleep(1000);
		System.out.println("Medical Studies Clicked");
		
}

@Test (priority=80)
public void MedicalDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement MedicalDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(MedicalDep).click().perform();
		Thread.sleep(1000);
		 System.out.println("Medical Dept Clicked");
}


@Test (priority=81)
public void Physical() throws Exception {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement Physical = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[5]/a[1]/span[1]"));
		act.moveToElement(Physical).click().perform();
		Thread.sleep(1000);
		System.out.println(" Physical Education Clicked");
		
}

@Test (priority=82)
public void PhyDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement PhyDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(PhyDep).click().perform();
		Thread.sleep(1000);
		 System.out.println("Physical Dept Clicked");
}


@Test (priority=83)
public void Social() throws Exception {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement Social = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[7]/a[1]/span[1]"));
		act.moveToElement(Social).click().perform();
		Thread.sleep(1000);
		System.out.println(" Social Work Clicked");
		
}

@Test (priority=84)
public void SocDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement SocDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[3]/a[1]/span[1]"));
		act.moveToElement(SocDep).click().perform();
		Thread.sleep(1000);
		 System.out.println("Social Dept Clicked");
}


@Test (priority=83)
public void Community() throws Exception {
	
		act = new Actions(driver);
		WebElement dep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/a[1]/span[2]"));
		act.moveToElement(dep).perform();

		WebElement Community = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/section[1]/div[3]/div[1]/div[1]/div[1]/nav[1]/ul[1]/li[4]/ul[1]/li[8]/a[1]/span[1]"));
		act.moveToElement(Community).click().perform();
		Thread.sleep(1000);
		System.out.println(" Community Clicked");
		
}

@Test (priority=84)
public void ComDep() throws Exception {
	 
		act = new Actions(driver);
		WebElement ComDep = driver.findElement(By.xpath("/html[1]/body[1]/div[7]/div[2]/main[1]/div[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/nav[1]/ul[1]/li[1]/a[1]/span[1]"));
		act.moveToElement(ComDep).click().perform();
		Thread.sleep(1000);
		 System.out.println("Community Dept Clicked");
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
