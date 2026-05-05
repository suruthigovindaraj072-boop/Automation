package testNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToClickOnBook  extends Baseclass{
	@Test
	public void clickonbooks() {
		driver.findElement(By.partialLinkText("books")).click();
		Reporter.log("book page is displayed", true);
		

}
}