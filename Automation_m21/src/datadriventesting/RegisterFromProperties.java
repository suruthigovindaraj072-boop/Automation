package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterFromProperties {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		FileInputStream fis = new FileInputStream("./Testdata/Register.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String url = prop.getProperty("ur");
		System.out.println(url);
		String first = prop.getProperty("firstname");
		String last = prop.getProperty("lastname");
		String email = prop.getProperty("email");
		String pass = prop.getProperty("password");
		String conpass = prop.getProperty("confirmpassword");
		
		driver.get(url);
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-female")).click();
		
		driver.findElement(By.id("FirstName")).sendKeys(first);
		driver.findElement(By.id("LastName")).sendKeys(last);
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(pass);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(conpass);
		driver.findElement(By.id("register-button")).click();
		
		
		
		
		
	}

}
