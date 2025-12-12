package Saucelabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends TestBase{
	
	@FindBy(id="user-name")
	WebElement username;
	@FindBy(id="password")
	WebElement password;
	@FindBy(id="login-button")
	WebElement loginbtn;
	
	

	public LoginPage(){
		PageFactory.initElements(driver, this);
	}
	
	public ProductPage enterUserDetailsAndLogin(String name, String pswrd) {
		username.sendKeys(name);
		password.sendKeys(pswrd);
		loginbtn.click();		
		return new ProductPage();
		
	}

	public String validateLoginPageTitle(){
		return driver.getTitle();
	}

}
