package FlipkartProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginModule {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//div[@class='pStjB2 lr29Nk']")).click();
		
		/*
//		1. Access them input field and then send valid data
		driver.findElement(By.cssSelector("input.c3Bd2c[type='text']")).sendKeys("9370486749");
		driver.findElement(By.xpath("//button[@class='dSM5Ub Kv3ekh KcXDCU']")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
    	
		
		WebElement txt=driver.findElement(By.xpath("//div[@class='LERBMj']"));
		String msg=txt.getText();
		System.out.println(msg);
		driver.close();
		*/
		
//		2. Access them input field and then put or send the invalid data
		driver.findElement(By.xpath("//input[@class='c3Bd2c yXUQVt']")).sendKeys("1234567890");
		driver.findElement(By.cssSelector("button.dSM5Ub")).click();
		
		WebElement txt=driver.findElement(By.xpath("//span[contains(text(),'Please enter valid Email ID/Mobile number')]"));
		String msg=txt.getText();
		System.out.println(msg);
		
//		driver.findElement(By.linkText("Terms of Use")).click();
//		3.Click on the terms of use link and back to the main page
		
		// Store main window ID
		String mainWindow = driver.getWindowHandle();

		// Click on Terms & Conditions
		driver.findElement(By.linkText("Terms of Use")).click();
		
		Thread.sleep(5000);

		// Switch back to main window
		driver.switchTo().window(mainWindow);
		
//		4.click on the Privacy policy 
		driver.findElement(By.xpath("//a[text()='Privacy Policy']")).click();
		
//		5.Closes the all tabs/windows
		driver.quit();

	
		
		
		

	}

}
