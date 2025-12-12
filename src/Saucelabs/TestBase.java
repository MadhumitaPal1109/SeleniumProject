package Saucelabs;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestBase {

	public static WebDriver driver;
	public static Properties prop;

	public TestBase() {// Baseclass constructor

	//	try {
		//	prop = new Properties();
		//	FileInputStream ip = new FileInputStream("");
		//	prop.load(ip);
	//	}catch(FileNotFoundException e) {
			//e.printStackTrace();
	//	} catch (IOException e) {
			// TODO Auto-generated catch block
		//	e.printStackTrace();
	//	}
		
	}
		public static void initialization() {
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--disable-features=PasswordLeakDetection");
			options.addArguments("--disable-password-manager-leak-detection");        
			options.setExperimentalOption("prefs", java.util.Collections.singletonMap("credentials_enable_service", false));
			options.setExperimentalOption("prefs", java.util.Collections.singletonMap("profile.password_manager_leak_detection", false));
			driver = new ChromeDriver(options);
			driver.get("https://www.saucedemo.com");
			driver.manage().window().maximize();
		
	}
}