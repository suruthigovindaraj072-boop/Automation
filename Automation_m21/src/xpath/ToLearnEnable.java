package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnEnable {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/products_page/52");
		Thread.sleep(2000);
		
		boolean status = driver.findElement(By.id("Check")).isEnabled();
		System.out.println(status);
		
	}

}
