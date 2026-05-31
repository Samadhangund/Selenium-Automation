package testngday42;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class day1 {
	
	    WebDriver driver;

	    @BeforeClass
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get("https://www.saucedemo.com/");
	    }

	    @Test
	    public void loginTest() {

	        driver.findElement(By.id("user-name")).sendKeys("standard_user");
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	        driver.findElement(By.id("login-button")).click();

	        boolean display = driver.findElement(By.id("inventory_container")).isDisplayed();

	        System.out.println("Login Successful – Products Page Displayed: " + display);

	        Assert.assertTrue(display); // validation
	    }

	    @AfterClass
	    public void closeBrowser() {
	        driver.quit();
	    }
	}


