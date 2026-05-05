package assignment;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Assigment19 {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		FileInputStream fis = new FileInputStream("./Testdata/Fresher.properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		
		String url = prop.getProperty("url");
		String name = prop.getProperty("name");
		String email = prop.getProperty("email");
		String mobile = prop.getProperty("mobile");
		String age = prop.getProperty("age");
		
		driver.get(url);
		driver.findElement(By.id("reg_new_btn")).click();
		driver.findElement(By.name("firstname")).sendKeys(name);
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("mobile")).sendKeys(mobile);
		driver.findElement(By.id("datepicker")).sendKeys(age);
		
		
		WebElement c = driver.findElement(By.id("course"));
		 Select S = new Select(c);
		 S.selectByVisibleText("B.Com");
		 
		 
		 driver.findElement(By.xpath("//label[text()='I am a Fresher']")).click();
		 
		 File f = new File("E:\\Suruthi G.RResume.pdf");
		 String abs = f.getAbsolutePath();
		 driver.findElement(By.id("file-upload")).sendKeys(abs);
		 driver.findElement(By.xpath("//div[text()=' Allow Freshersworld to send notifications ']/..//input[@type='checkbox']")).click();
		 //driver.findElement(By.id("submitRegister")).click();
		 driver.findElement(By.xpath("(//div[@class='text-left'])[3]")).click();
		 
		 TakesScreenshot ts =(TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
	    File per = new File("./screenshots/fresher.png");
	    FileHandler.copy(temp, per);
	   
	    
	}

}
