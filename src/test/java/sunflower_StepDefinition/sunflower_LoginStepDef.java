package sunflower_StepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import sunflower_PageAction.sunflower_HomePageAction;
import sunflower_PageAction.sunflower_LoginPageAction;
import sunflower_PageAction.sunflower_ProfilePageAction;
import sunflower_PageLocator.sunflower_HomePageLocator;
import sunflower_Util.sunflower_BaseClass;


public class sunflower_LoginStepDef extends sunflower_BaseClass{

sunflower_HomePageAction Sunflower_HomePageAction=new sunflower_HomePageAction();
sunflower_LoginPageAction Sunflower_LoginPageAction = new sunflower_LoginPageAction();	
sunflower_ProfilePageAction	Sunflower_ProfilePageAction =new sunflower_ProfilePageAction();

	
	
	
	@Given("Launch <{string}>  for sunflower")
	public void launch_for_sunflower(String URL ) {
		sunflowerLaunchURL(URL);
	}

	@When("Click LogIn for sunflower")
	public void click_log_in_for_sunflower() {
		Sunflower_HomePageAction.ClickLogInforsunflower();
	}
	@Then("Enter Username password and Login for sunflower")
	public void enter_username_password_and_login_for_sunflower() throws Throwable  {
		Sunflower_LoginPageAction.EnterUsernamepasswordandLoginforsunflower(pro.getProperty("sunflowerUSERNAME"),pro.getProperty("sunflowerPASSWORD"));
	}
	
	@Then("Verify User can login for sunflower")
	public void verify_user_can_login_for_sunflower() {
	    
	}
		//Sunflower_ProfilePageAction.VerifyUsercanclicklogoutforsunflower();
	}
	
	


