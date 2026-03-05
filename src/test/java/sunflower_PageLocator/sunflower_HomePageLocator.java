package sunflower_PageLocator;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sunflower_Util.sunflower_BaseClass;

public class sunflower_HomePageLocator extends sunflower_BaseClass {

	public sunflower_HomePageLocator() {
		
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="login2")
	public WebElement sunflowerloginButton;

	@FindBy(id = "")
	public WebElement abc1;
	
	@FindBy(id = "")
	public WebElement abc2;
	
	
	
	
}
