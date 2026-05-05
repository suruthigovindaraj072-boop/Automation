package testNG;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLaunchBMWBike {
	@Test(groups = "smoke")
	public void bmw() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.bmw-motorrad.in/en/home.html");
		Reporter.log("bmw bike is launched", true);
		
	}

}
