package synchronizatiion;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHanadleChildWindowPopups {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.shoppersstack.com/products_page/70");
		Thread.sleep(1000);
		driver.findElement(By.id("compare")).click();
		Set<String> allwinids = driver.getWindowHandles();
		Thread.sleep(2000);
		for(String s : allwinids)
		{
		driver.switchTo().window(s);
		driver.close();
		 
	}

}
}