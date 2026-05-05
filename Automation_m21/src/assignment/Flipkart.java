package assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	Thread.sleep(3000);
	
	 driver.findElement(By.xpath("//span[text()='✕']")).click();  
	driver.findElement(By.xpath("(//input[contains(@title,'Search for')])[1]")).sendKeys("iphone 17");
	 driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
	 Thread.sleep(3000);
	
	 driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']")).click();
	  Set<String> Winid = driver.getWindowHandles();
	  for (String id : Winid)
		  
		  driver.switchTo().window(id);
		  
		
		  
		  

	 

	 
	}

}
