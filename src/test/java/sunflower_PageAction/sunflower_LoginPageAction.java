package sunflower_PageAction;

import sunflower_PageLocator.sunflower_LoginPageLocator;
import sunflower_Util.sunflower_BaseClass;

public class sunflower_LoginPageAction extends sunflower_BaseClass {

	sunflower_LoginPageLocator Sunflower_LoginPageLocator= new sunflower_LoginPageLocator();
	
	public void EnterUsernamepasswordandLoginforsunflower (String u, String v) throws InterruptedException {
	
		Thread.sleep(3000);
	Sunflower_LoginPageLocator.sunflowerUserName.sendKeys(u);
	Sunflower_LoginPageLocator.sunflowerPassword.sendKeys(v);
	
	Thread.sleep(4000);
	Sunflower_LoginPageLocator.sunflowerLogin.click();
	
	}
}
