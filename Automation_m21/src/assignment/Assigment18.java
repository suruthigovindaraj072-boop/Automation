package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assigment18 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.abhibus.com/");
		
		WebElement route = driver.findElement(By.xpath("(//div[text()='Bangalore '])[1]"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(false)", route);
		
		//clicking on route bus
		driver.findElement(By.xpath("(//div[text()='Bangalore '])[1]/..//a[text()='View Buses']")).click();
		WebElement bus = driver.findElement(By.xpath("//span[text()='Bus Partner']"));
		JavascriptExecutor js1=(JavascriptExecutor)driver;
		js1.executeScript("arguments[0].scrollIntoView(true)", bus);
		driver.findElement(By.xpath("//label[text()='Go Tour Travels and Holidays']/../input[@type='checkbox']")).click();
		
	    driver.findElement(By.xpath("//h5[@class='title']/../..//div[@class='operator-info col']"));
		//driver.findElement(By.xpath(""));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	

		
		
		
		
		
	}

}
