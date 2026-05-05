package takescreenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToLearnScreenshotOfWebelement {
public static void main(String[] args) throws IOException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	String timestamp = LocalDateTime.now().toString().replace(":", "-");
	
	
	WebElement ele = driver.findElement(By.className("header-logo"));
	
	File temp = ele.getScreenshotAs(OutputType.FILE);
	
	File perm = new File("./Screenshot/"+timestamp+".png");
	
	FileHandler.copy(temp, perm);
	
}
}
