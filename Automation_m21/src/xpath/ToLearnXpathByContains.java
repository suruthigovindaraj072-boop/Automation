package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXpathByContains {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
       
		driver.findElement(By.xpath("(//input[contains(@title,'Search for ')])[1]")).sendKeys("laptop");
		 driver.findElement(By.xpath("//span[text()='✕']")).click(); 
		 driver.navigate();
		 driver.findElement(By.xpath("//div[contains (text(),'Demo Web Shop. All rights reserved')")).click();
		 
	}

}
