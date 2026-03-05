package sunflower_Util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class sunflower_BaseClass {
 
	public static WebDriver driver;
	public static Properties pro;
	
	
	//create constructor
	public sunflower_BaseClass() {
		
		try {
			FileInputStream dallas = new FileInputStream(System.getProperty("user.dir")+ "//src//test//java//sunflower_Config//sunflower_Config.properties");  
			pro = new Properties();
			pro.load(dallas);
		} catch (FileNotFoundException e) {
			System.out.println("Please check your code");
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println("Please check your code");
			e.printStackTrace();
		}
		
	}
	//create method for browser
		public void sunflower_Browser() {
		String sunflowerAllBrowserName = pro.getProperty("sunflowerBrowser1");
			
		if(sunflowerAllBrowserName.equalsIgnoreCase("Chrome")) {
	 System.setProperty("WebDriver.Chrome.driver", System.getProperty("user.dir")+ "\\sunflower_demo\\sunflower_ChromeDriver\\chromedriver.exe");
		
			// Security allow setup code
			ChromeOptions chrome = new ChromeOptions();
			chrome.addArguments("--remote-allow-origins=*");
			
			// Create Object of the WebDriver
			driver = new ChromeDriver();
			
			// Apply waits
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(sunflower_Utility.pageLoadTimeout));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sunflower_Utility.implicitlyWait));
			driver.manage().window().maximize();

		}
		else {
			System.out.println("Browser not found");
		}
		}
		//Method for URL
		public static void sunflowerLaunchURL(String URL) {
			driver.get(pro.getProperty("sunflowerURL"));
		}




}
