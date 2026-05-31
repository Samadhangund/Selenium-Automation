package testngday45;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class DataProviderDemo {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(dataProvider="dp")
	void testlogin(String email, String pwd) throws InterruptedException {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(3000);
		boolean status=driver.findElement(By.xpath("//h2[normalise-space()='My Account']")).isDisplayed();
		if(status==true) {
		Assert.assertTrue(true);
		}
		else {
			Assert.fail();			
		}
	}
	
	@AfterClass
	void close() {
		driver.quit();
	}
	
	@DataProvider(name="dp", indices= {0,1})  //you only provide 2 user data for test method then use indices attribute
	Object[][] loginData(){
		
		Object data[][]= {
				{"samadhan.com", "123"},
				{"abc@gmail.com", "password"},
				{"samadhan@.com", "abc123"},
				{"samadhangund2020@gmail.com","Test@123"},
				{"samadhan@gmail", "samadhan@123"},
				};
		return data;
		
	}

}
