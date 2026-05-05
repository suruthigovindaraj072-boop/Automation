package assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver .get("https://www.redbus.in/?gad_source=1&gad_campaignid=22479772058&gclid=CjwKCAjwspPOBhB9EiwATFbi5ILxlyMyFQgn043NHCcZfjO6I7vc_wxRMMx5mrm2b4rD_0ZfK_918RoCObEQAvD_BwEhttps://www.redbus.in/?gad_source=1&gad_campaignid=22479772058&gclid=CjwKCAjwspPOBhB9EiwATFbi5ILxlyMyFQgn043NHCcZfjO6I7vc_wxRMMx5mrm2b4rD_0ZfK_918RoCObEQAvD_Bw");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		String sourcecode =driver.getPageSource();
		System.out.println(sourcecode);
		 String Title= driver.getTitle();
		 if (Title.equals("Bus Booking Online and Train Tickets at Lowest Price - redBus"))
			 System.out.println("window page is displayed");
		 else
			 System.out.println("window page is not displayed ");
		 
		 driver.quit();
	}
	
	

}
