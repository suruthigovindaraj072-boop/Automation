package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assigment17 {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
		WebElement Submit = driver.findElement(By.xpath("//button[@id='CIT-chart-submit']"));
		js.executeScript("argument[0].scrollIntoView(false)", Submit);
		
		driver.findElement(By.xpath("(//button[@aria-label='Close'])[1]")).click();
		driver.findElement(By.xpath("//input[@formcontrolname='cdAmount']"));
	
	   
	   
	
		//driver.findElement(By.id("mat-input-0")).sendKeys("20000");
	}

}
