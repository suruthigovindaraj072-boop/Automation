package assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.hdfc.bank.in/");
		
		driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(text(),'NetBanking')]")).click();
		Thread.sleep(1000);
		for (String tab : driver.getWindowHandles()) {
            driver.switchTo().window(tab);
		}
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		driver.findElement(By.xpath("//a[contains(text(),'Know More')]")).click();
		WebElement lan = driver.findElement(By.xpath("//span[contains(text(),'Languages')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", lan);
		List<WebElement> language = driver.findElements(By.xpath("//span[contains(text(),'Languages')]/following::a"));
		System.out.println(language);
		
		List<WebElement> languageList = driver.findElements(By.tagName("a"));

		System.out.println("Languages:");

		for (WebElement lang : languageList) {
		    String name = lang.getText();

		    if (name.length() > 0) {
		        System.out.println(name);
		    }
		}
	            
	}      
		
		
	}

