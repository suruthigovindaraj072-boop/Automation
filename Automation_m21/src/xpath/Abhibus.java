package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Abhibus {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.abhibus.com/");
		driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@placeholder='Leaving From']")).click();
        driver.findElement(By.xpath("//input[@placeholder='Going To'])")).sendKeys("chennai");
		
	}

}
