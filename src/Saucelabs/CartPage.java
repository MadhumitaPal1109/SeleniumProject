package Saucelabs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage extends TestBase{

	@FindBy(id="checkout")
	WebElement checkoutBtn;	
		
	CustInfoPage ci;
	
	public CartPage(){
		PageFactory.initElements(driver, this);
	}

	public CustInfoPage clickCheckout() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement checkoutBtnclickable = wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn));
		checkoutBtnclickable.click();
		return ci;
	}

	

}
