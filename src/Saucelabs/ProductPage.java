package Saucelabs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage extends TestBase{
	
	@FindBy(className="product_sort_container")
	WebElement productDropdown;
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	WebElement cartBtn;	


	public ProductPage(){
		PageFactory.initElements(driver, this);
	}

	public void selectDropdown(String dropdownvalue) {
		Select sortDropdown = new Select(productDropdown);
		sortDropdown.selectByVisibleText(dropdownvalue);
	}

	public void addToCart() {
		driver.findElement(By.name("add-to-cart-sauce-labs-fleece-jacket")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-onesie")).click();
	}
	
	public void removeFromCart() {
		driver.findElement(By.name("remove-sauce-labs-bike-light")).click();
		driver.findElement(By.id("remove-sauce-labs-bolt-t-shirt")).click();
	}
	
	public String getShoppingCartValue() {
		return cartBtn.getText();
		
	}

	public CartPage clickShoppingCart() {
		cartBtn.click();
		return new CartPage();
	}

	
}
