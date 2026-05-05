package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://demowebshop.tricentis.com/");
	    driver.findElement(By.linkText("Register")).click();
	    driver.findElement(By.id( "gender-female")).click();
	    driver.findElement(By.id("FirstName")).sendKeys("Suruthi");
	    driver.findElement(By.id("LastName")).sendKeys("G.R");
	    driver.findElement(By.name("Email")).sendKeys("suruthigovindaraj072@gmail.com");
	    driver.findElement(By.name("Password")).sendKeys("Suruthi08");
	    driver.findElement(By.name("ConfirmPassword")).sendKeys("Suruthi08");
	    driver.findElement(By.id("register-button")).click();
		
	}

}
