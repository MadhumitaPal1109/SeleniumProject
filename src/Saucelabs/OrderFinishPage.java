package Saucelabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderFinishPage extends TestBase {
	
	OrderConfirmationPage confirmpage;
	
	@FindBy(id="finish")
	WebElement finishBtn;	
	
	public OrderFinishPage(){
		PageFactory.initElements(driver, this);
	}

	public OrderConfirmationPage clickFinish(){
		finishBtn.click();
		return confirmpage;
		
		
	}

}
