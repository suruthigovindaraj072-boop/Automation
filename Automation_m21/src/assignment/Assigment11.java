package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assigment11 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//p[text() ='UI Testing Concepts']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(1000);
		WebElement ele =driver.findElement(By.xpath("//select-multiple-native']"));
		
	Select s = new Select(ele);
	s.selectByVisibleText("MBJ Women's Solid Sh...");
	s.selectByVisibleText("Opna Women's Short S...");
	s.selectByVisibleText("Mens Cotton Jacket...");
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//button[ text()='Add']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a [text() ='Search With Select']")).click();

	}

}
