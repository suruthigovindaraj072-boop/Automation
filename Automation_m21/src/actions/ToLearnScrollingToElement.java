package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnScrollingToElement {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cricbuzz.com/");
		JavascriptExecutor js =(JavascriptExecutor)driver;
		WebElement ele = driver.findElement(By.xpath("//button[@title='More Photos']"));
		js.executeScript("argument[0].scrollToElement",ele );
		 
		
			

		
			
	}	
}