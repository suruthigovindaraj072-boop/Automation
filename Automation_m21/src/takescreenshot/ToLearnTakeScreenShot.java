package takescreenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToLearnTakeScreenShot {

	public static void main(String[] args) throws InterruptedException, IOException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.shoppersstack.com/");
	Thread.sleep(15000);
	
	TakesScreenshot ts =(TakesScreenshot)driver;
	
	File temp = ts.getScreenshotAs(OutputType.FILE);
	
	File prem = new File ("./Screenshot/image.png");
	
	FileHandler.copy(temp, prem);

	
	
	
	}

}
