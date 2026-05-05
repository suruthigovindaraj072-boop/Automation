package pageobjectmodel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tologin {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		FileInputStream fis = new FileInputStream("./Testdata/Register.properties");
		Properties prop =new Properties();
		prop.load(fis);
		String ur = prop.getProperty("ur");
		String firstname = prop.getProperty("firstname");
		String lastname = prop.getProperty("lastname");
		String email = prop.getProperty("email");
		String password = prop.getProperty("password");
		String conpass = prop.getProperty("confirm password");
		
		driver.get(ur);
		
		HomePage hp =new HomePage(driver);
		hp.getLoginLink();
		
		Register rg = new Register(driver);
		rg.getFirstname().sendKeys(firstname);
		rg.getLastname().sendKeys(lastname);
		rg.getEmail().sendKeys(email);
		rg.getpassword().sendKeys(password);
		rg.getconformpassword().sendKeys(conpass);
		
		
		
		
	
		
		
		
		
		
	}

}
