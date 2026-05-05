package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetSize {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		
		Dimension size = driver.findElement(By.id("newsletter-subscribe-button")).getSize();
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		
		Point coordinate = driver.findElement(By.id("newsletter-subscribe-button")).getLocation();
		System.out.println(coordinate.getX());
		System.out.println(coordinate.getY());
		
	}

}
