package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import Saucelabs.CartPage;
import Saucelabs.CustInfoPage;
import Saucelabs.LoginPage;
import Saucelabs.OrderConfirmationPage;
import Saucelabs.OrderFinishPage;
import Saucelabs.ProductPage;
import Saucelabs.TestBase;

public class CartPageTest extends TestBase{
	

		WebDriver driver = new ChromeDriver();
		ProductPage pp = new ProductPage();
		CartPage cp = new CartPage();
		CustInfoPage ci = new CustInfoPage();
		OrderFinishPage of = new OrderFinishPage();
		OrderConfirmationPage oc = new OrderConfirmationPage();
		

		public void checkOutFlow() {

			pp.addToCart();
			pp.clickShoppingCart();
			cp.clickCheckout();
			ci.enterCustInfo();
			ci.clickContinue();
			of.clickFinish();
			Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete"));

		}

		
}