package handlingdropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnSingleSelect {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		WebElement  S= driver.findElement(By.id("select3"));
		Select s = new Select(S);
		
	   // s.selectByValue("India");
	    
	    
	    s.selectByVisibleText("India");
	   
	    List<WebElement> alloptions = s.getOptions();
	    for(WebElement ele:alloptions) {
	    	System.out.println(ele.getText());
	    	
	    	Thread.sleep(2000);
	    	
	    	
	    	WebElement ST = driver.findElement(By.id("select5"));
			Select st = new Select(ST);
			s.selectByVisibleText("Tamil Nadu");
			      List<WebElement> alloptionss = st.getOptions();
			       for(WebElement SS: alloptionss) {
			    	   System.out.println(SS.getText());
			       }	
	    	
	    	
	    	
	    }
	}

}
