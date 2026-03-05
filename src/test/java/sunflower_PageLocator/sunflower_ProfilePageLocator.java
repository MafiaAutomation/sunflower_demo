package sunflower_PageLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sunflower_Util.sunflower_BaseClass;

public class sunflower_ProfilePageLocator extends sunflower_BaseClass{

public sunflower_ProfilePageLocator() {
		
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="logout2")
	public WebElement sunflowerVerify;

	@FindBy(id = "")
	public WebElement xyz1;
	
	@FindBy(id = "")
	public WebElement xyz2;
	
	
	
	
	
	
	
	
	
}
