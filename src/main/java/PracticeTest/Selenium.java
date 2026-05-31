package PracticeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		//This Script for Login button module with Valid or Invalid data
		
		driver.findElement(By.xpath("//span[normalize-space()='Login']")).click();
		
		driver.findElement(By.xpath("//input[@class='c3Bd2c yXUQVt']")).sendKeys("9370486749");
		
		
		driver.findElement(By.xpath("//button[@class='dSM5Ub Kv3ekh KcXDCU']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		//WebElement msg=driver.findElement(By.xpath("//span[contains(text(),'Please enter valid Email ID/Mobile number')]"));
		
		WebElement msg=driver.findElement(By.xpath("//div[@class='LERBMj']"));
//		Thread.sleep(5000);
		String text=msg.getText();
		
		
		System.out.println(text);
		
		
		
//		close method only close one window or driver present or main page window
	//	driver.close();  
		
		
//		quit method close all window suppose your driver open multiple tab/window if are you used a quit method then this method closes the all window 
//		driver.quit();
		

	}

}
