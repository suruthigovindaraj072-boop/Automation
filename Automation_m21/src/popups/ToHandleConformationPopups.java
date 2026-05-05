package popups;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleConformationPopups {
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
	List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
	for(WebElement l:checkbox)
	{
		l.click(); 
	}
	driver.findElement(By.id("deleteButton"));
	driver.switchTo().alert().dismiss();
	
	
	
	
	
	}

}
