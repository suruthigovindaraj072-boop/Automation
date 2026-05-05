package assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Assigment12 {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		Thread.sleep(1000);
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		Set<String> allWindids = driver.getWindowHandles();
		for(String l : allWindids) {
			driver.switchTo().window(l);
		}
		
		
		driver.findElement(By.xpath("//span[text()='Create account']")).click();
		driver.findElement(By.name("name")).sendKeys("suruthi");
		driver.findElement(By.name("email")).sendKeys("suruthigr@gmail.com");
		WebElement month = driver.findElement(By.id("SELECTOR_1"));
		Select s1 = new Select(month);
		
		s1.selectByIndex(6);
		WebElement day = driver.findElement(By.id("SELECTOR_2"));
		 Select s2 = new Select(day);
		 s2.selectByIndex(8);
		WebElement year = driver.findElement(By.id("SELECTOR_3"));
		Select s3 = new Select(year);
		s3.selectByVisibleText("2004");
	
		TakesScreenshot ts=(TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		
		File perm = new File("./Screenshot/img.png");
		FileHandler.copy(temp, perm);
		
		
	
		
		
		
	}

}
