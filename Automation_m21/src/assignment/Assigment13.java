package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assigment13 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://blazedemo.com/");
		
		driver.findElement(By.name("fromPort")).sendKeys("Boston");
		
		driver.findElement(By.name("toPort")).sendKeys("London");
		//driver.findElement(By.xpath(""))
		
		
	}

}
