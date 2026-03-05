package sunflower_PageLocator;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sunflower_Util.sunflower_BaseClass;

public class sunflower_LoginPageLocator extends sunflower_BaseClass{

public sunflower_LoginPageLocator() {
		
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="loginusername")
	public WebElement sunflowerUserName;

	@FindBy(id="loginpassword")
	public WebElement sunflowerPassword;
	
	@FindBy(xpath = "//button[@onclick='logIn()']")
	public WebElement sunflowerLogin;
	
	
	
	
	
}
	

