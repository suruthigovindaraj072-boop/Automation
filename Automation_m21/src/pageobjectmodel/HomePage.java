package pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	//DECLARATION
	@FindBy(linkText = "Register")
	private WebElement  Registerlink;
	
	@FindBy(linkText ="Log in")
	private WebElement  LoginLink;
	
	@FindBy(name = "q")
	private WebElement name;
	//
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getregisterlink() {
		return Registerlink;
		
	}
	
	public WebElement getLoginLink() {
		return LoginLink;	
		
	}

	
	public WebElement getsearchname() {
		return name;
	}
}
