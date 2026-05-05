package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnIsSelected {
	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement radiobutton = driver.findElement(By.xpath("//label[text()='Excellent']/preceding-sibling::input"));
		
		boolean status = radiobutton.isSelected();
		System.out.println(status);
		
		radiobutton.click();
		
		boolean status1 = radiobutton.isSelected();
		System.out.println(status1);
		
	}

}
