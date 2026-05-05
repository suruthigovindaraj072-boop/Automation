package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ToLearnSoftAssert {
	@Test
	public  void login() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
	
		SoftAssert soft = new SoftAssert();
	    soft.assertNotEquals(driver.getTitle(), "Demo Web Shop", "login page is displayed");
	    
	    
	    boolean status = driver.findElement(By.xpath("//input[@value='Log in']")).isDisplayed();
	    Assert.assertEquals(status, true);
	    driver.findElement(By.id("Email")).sendKeys("suruthigovindaraj072@gmail.com");
	    driver.findElement(By.id("Password")).sendKeys("Suruthi@08");
	    driver.findElement(By.xpath("//input[@value='Log in']")).click();
	    
	    soft.assertNotEquals(driver.getTitle(), "Demo Web Shop", "Homepage is displayed");
	    soft.assertAll();
}
}