package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXpathByAxies {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://blazedemo.com/reserve.php");
		driver.manage().window().maximize();
	String price=driver.findElement(By.xpath("//td[text()='Lufthansa']/following-sibling::td[3]")).getText();
		System.out.println(price);
		
		driver.findElement(By.xpath("//td[text()='Lufthansa']/preceding-sibling::td[2]")).click();
	    
	    
	}

}
