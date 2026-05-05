package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test2 {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.globalsqa.com/");

      driver.findElement(By.xpath("//a[@href='https://www.globalsqa.com/testers-hub/']")).click();
      driver.findElement(By.xpath("//a[@href='https://www.globalsqa.com/demo-site/']")).click();
    // driver. 
	
}
}
