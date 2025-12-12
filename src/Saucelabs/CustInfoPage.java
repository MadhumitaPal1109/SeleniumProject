package Saucelabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CustInfoPage extends TestBase{
	
	@FindBy(id="first-name")
	WebElement firstname;
	@FindBy(id="last-name")
	WebElement lastname;
	@FindBy(id="postal-code")
	WebElement postalcode;
	@FindBy(id="continue")
	WebElement continueBtn;	
	
	OrderFinishPage op;
	
	public CustInfoPage(){
		PageFactory.initElements(driver, this);
	}
	
	public void enterCustInfo() {
		firstname.sendKeys("A1");
		lastname.sendKeys("B1");
		postalcode.sendKeys("111");
	}

	public OrderFinishPage clickContinue(){
		driver.findElement(By.id("continue")).click();
		return  op;

	}

	
}
