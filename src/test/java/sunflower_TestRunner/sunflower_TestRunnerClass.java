package sunflower_TestRunner;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import sunflower_Util.sunflower_BaseClass;


@CucumberOptions(
features = {"src/test/resources/sunflower_Feature"} , 
plugin = {"json:target/cucumber.json"}, // Responsible for generate HTML reports
glue = "sunflower_StepDefinition")
//tags= "@Mafi4 or @Mafi5")

public class sunflower_TestRunnerClass extends AbstractTestNGCucumberTests {

	@BeforeTest
	public void sunflowerStartURL() {
		sunflower_BaseClass sun = new sunflower_BaseClass();
		sun.sunflower_Browser();
	
	}
	@AfterTest
	 public void sunflowerCloseURL() {
		 sunflower_BaseClass sun1=new sunflower_BaseClass(); 
	  //sun1.driver.quit();
	 }
}
