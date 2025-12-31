package Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

public class Baseclass {
	
	public WebDriver driver;
	public WebDriverWait wait;
	
@BeforeClass
  public void setup() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}



@AfterClass
public void quit()
{
	//driver.quit();
}

}
