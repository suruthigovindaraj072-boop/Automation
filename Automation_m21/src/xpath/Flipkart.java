package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("(//input[@type=\"text\"])[1]")).sendKeys("mobiles"); 
		driver.findElement(By.xpath("//button[@type='button']")).click();
		
		//driver.findElement(By.xpath(null))
		
		
	}


}
