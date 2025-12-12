package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Saucelabs.LoginPage;
import Saucelabs.ProductPage;
import Saucelabs.TestBase;

public class LoginPageTest extends TestBase{

	LoginPage lp;
	ProductPage pp;

	public LoginPageTest() {
		super();
	}

	@BeforeMethod
	public void setUp(){
		TestBase.initialization();
		lp = new LoginPage();
	}

	@Test
	public void checkValidLogin() {

		pp = lp.enterUserDetailsAndLogin("standard_user", "secret_sauce");
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
		//System.out.println("Testng running");
	}

	@Test	
	public void checkInvalidLogin() {

		lp.enterUserDetailsAndLogin("standard", "secret_sauce");
		Assert.assertFalse(driver.getCurrentUrl().contains("inventory"),
				"Login is unsuccessful"); 
		
	}


	
	  @AfterMethod public void tearDown(){ driver.quit(); }
	 

}
