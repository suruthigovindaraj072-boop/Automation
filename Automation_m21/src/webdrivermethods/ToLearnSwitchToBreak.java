package webdrivermethods;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSwitchToBreak {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.shoppersstack.com/products_page/56");
	 Set<String> allWinIds = driver.getWindowHandles();
	 for(String id :allWinIds) {
		 driver.switchTo().window(id);
		 String url= driver.getCurrentUrl();
		 if(url.equals("https://www.amazon.in/"))
			 break;
		  }
		 driver.manage().window().maximize();
		 Thread.sleep(2000);
		 driver.manage().window().minimize();
		 Thread.sleep(2000);
		 driver.close();
}
}
