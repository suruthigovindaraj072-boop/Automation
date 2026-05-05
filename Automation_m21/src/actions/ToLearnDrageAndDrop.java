package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnDrageAndDrop {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		
		
		
		
		
	WebElement frame = driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"])[1]"));
	driver.switchTo().frame(frame);
	
	//driver.findElement(By.xpath(""))
	
	
	
	
		
	}

}
