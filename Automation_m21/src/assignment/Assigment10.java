package assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assigment10 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		WebElement S = driver.findElement(By.id("select5"));
		Select s = new Select(S);
		s.selectByVisibleText("Tamil Nadu");
		      List<WebElement> alloptionss = s.getOptions();
		       for(WebElement SS: alloptionss) {
		    	   System.out.println(SS.getText());
		       }	
	}

}
