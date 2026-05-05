package windowmethod;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetSize {
		public static void main(String[] args) {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com/");
			  Dimension Size = driver.manage().window().getSize();
			 
			  System.out.println(Size);
			  System.out.println(Size.getHeight());
			 System.out.println(Size.getWidth());
	}

}
