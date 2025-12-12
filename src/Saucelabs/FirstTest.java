package Saucelabs;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class FirstTest {
    public static void main(String[] args) {
        //System.setProperty("webdriver.chrome.driver", "C:\\Users\\GM693SN\\Downloads\\exe files\\chromedriver-win64\\chromedriver.exe");
    	ChromeOptions options = new ChromeOptions();
    	options.addArguments("--disable-features=PasswordLeakDetection");
        options.addArguments("--disable-password-manager-leak-detection");        
        options.setExperimentalOption("prefs", java.util.Collections.singletonMap("credentials_enable_service", false));
        options.setExperimentalOption("prefs", java.util.Collections.singletonMap("profile.password_manager_leak_detection", false));
    	WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com");
        driver.manage().window().maximize();
        System.out.println("Title: " + driver.getTitle());
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        
       Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        System.out.println("Login Successful!");
        Select sortDropdown = new Select(driver.findElement(By.className("product_sort_container")));
        sortDropdown.selectByVisibleText("Price (low to high)");
        
        driver.findElement(By.name("add-to-cart-sauce-labs-fleece-jacket")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-onesie")).click();
        String cartvalue = driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).getText();
        System.out.println("shopping cart value "+ cartvalue);
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
        checkoutBtn.click();

        driver.findElement(By.id("first-name")).sendKeys("A1");
        driver.findElement(By.id("last-name")).sendKeys("B1");
        driver.findElement(By.id("postal-code")).sendKeys("111");
        driver.findElement(By.id("continue")).click();
        driver.findElement(By.id("finish")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete"));
        System.out.println("Checkout Successful!");

        driver.quit();
    }
}
