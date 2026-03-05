package sunflower_PageAction;

import org.testng.Assert;

import sunflower_PageLocator.sunflower_ProfilePageLocator;
import sunflower_Util.sunflower_BaseClass;

public class sunflower_ProfilePageAction extends sunflower_BaseClass {

	sunflower_ProfilePageLocator Sunflower_ProfilePageLocator=new sunflower_ProfilePageLocator();
	
	public void VerifyUsercanclicklogoutforsunflower() throws InterruptedException {
		Thread.sleep(5000);
		
		boolean logoutVerification = Sunflower_ProfilePageLocator.sunflowerVerify.isDisplayed();
	   Assert.assertTrue(logoutVerification);
	
	}
	
	
	
}
