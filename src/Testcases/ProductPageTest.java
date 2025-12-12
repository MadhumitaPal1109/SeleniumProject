package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Saucelabs.CartPage;
import Saucelabs.LoginPage;
import Saucelabs.ProductPage;
import Saucelabs.TestBase;

public class ProductPageTest extends TestBase {
	
		LoginPage lp;
		ProductPage pp ;
		CartPage cp;
				
		public ProductPageTest() {
			super();
		}
		
		@BeforeMethod
		public void setUp(){
			TestBase.initialization();
			lp = new LoginPage();
			pp = lp.enterUserDetailsAndLogin("standard_user", "secret_sauce");
			cp = new CartPage();
		}

		@Test
		public void validateShoppingCartValue() {
			pp.selectDropdown("Price (low to high)");
			pp.addToCart();			
			Assert.assertEquals(pp.getShoppingCartValue(), "2", "Cart value is correct");		}
		
		 @AfterMethod public void tearDown(){ driver.quit(); }
	

	}


