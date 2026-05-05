package javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TolearnHandlingTextField {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		 WebElement nameTF = driver.findElement(By.id("name"));
		 JavascriptExecutor js = (JavascriptExecutor)driver;
		 js.executeScript("arguments[0].removeAttribute('Disabled')",nameTF);//using disabled textfields
		 nameTF.sendKeys("suruthi");
		 
		 Thread.sleep(2000);
		 
	    WebElement emailTF = driver.findElement(By.id("email"));

		 js.executeScript("aruguments[0].value='suruthigr@gmail.com'",emailTF);//using values'data'
		 
		 
		 
		 
		 
		 
		 
		 
		 
	}

}
