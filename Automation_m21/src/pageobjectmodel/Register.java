package pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Register {
	@FindBy(id ="gender-female")
	private WebElement genderbutton;
	@FindBy(id = "FirstName")
	private WebElement firstname;
	@FindBy(id ="LastName" )
	private WebElement lastname;
	@FindBy(id = "Email")
	private WebElement email;
	@FindBy(id = "Password")
	private WebElement password;
	@FindBy(id = "ConfirmPassword")
	private WebElement confirmpassword;
	@FindBy(xpath = "//input[@value='Register']")
	private WebElement register;
	
	public Register(WebDriver driver) {
	PageFactory.initElements(driver, this);	
	}
	public WebElement getGenderbutton() {
		return genderbutton;
		
	}
	public WebElement getFirstname() {
		return firstname;
	}
	public WebElement getLastname() {
		return lastname;
	}
	public WebElement getEmail() {
		return email;
	}
	public WebElement getpassword() {
		return password;
	}
	public WebElement getconformpassword() {
		return confirmpassword;
	}
	public WebElement getRegister() {
		return register;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
