package FlipkartProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginCreateanAccount {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[text()='Login']")).click();
		driver.findElement(By.linkText("New to Flipkart? Create an account")).click();
		
		/*
//		1. provide valid data and print the informative message
		
		driver.findElement(By.xpath("//*[@class='XizdcU Zl53fz']/input")).sendKeys("9370486749");
		driver.findElement(By.xpath("//*[@class='i_PP8v']/button")).click();
		Thread.sleep(5000);
		WebElement ele=driver.findElement(By.xpath("//div[@class='LERBMj']"));
		String txt=ele.getText();
		System.out.println(txt);
		*/
		
		
//		2. provide a invalid data and print the informative message
		driver.findElement(By.xpath("//input[contains(@class,'c3Bd2c')]")).sendKeys("1234567890");
		driver.findElement(By.xpath("//div[@class='oXEOOA lMNSgn']/parent::button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement ele=driver.findElement(By.xpath("//*[text()='Please enter a valid Mobile number']"));
		String text=ele.getText();
		System.out.println(text);
		
		
		/*
//	    3. Click on the Existing User and put the data in it.	
		driver.findElement(By.xpath("//span[text()='Existing User? Log in']")).click();
		driver.findElement(By.className("c3Bd2c")).sendKeys("9370486749");
		driver.findElement(By.xpath("//*[@class='q2U9_I']/button")).click();
		*/

	}

}
