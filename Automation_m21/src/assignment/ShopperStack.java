package assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShopperStack {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.shoppersstack.com/products_page/62");
		Thread.sleep(1500);
		driver.findElement(By.id("compare"));
		Set<String> allWindIds = driver.getWindowHandles();
		for(String id :allWindIds) {
			driver.switchTo().window(id);
	  String url=driver.getCurrentUrl();
	  if(url.equals("https://www.flipkart.com/"))
	  driver.manage().window().maximize();
	  
	  else if(url.equals("https://www.amazon.in/")) {
	 Dimension Size= driver.manage().window().getSize();
	 System.out.println(Size);
	 System.out.println(Size.getHeight());
	 System.out.println(Size.getWidth());
	  }
	 else if (url.equals("https://www.ebay.com/")) {
	  driver.manage().window().setSize(new Dimension(600, 800));
	 }
		 driver.quit();
	  
	 
	 
	  
		  
			
			
			
		}
	}

}
