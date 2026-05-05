package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Baseclass {
	public static WebDriver driver;
	@BeforeClass
	public void openBrowser (){
		
	driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://demowebshop.tricentis.com/");

	}
@Test
public void login() {
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys("suruthi072@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("suruthi08");
	driver.findElement(By.xpath(""));
	
	
	




	}
	
}
