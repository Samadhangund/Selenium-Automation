package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		//Xpath with single attribute
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Samadhan");
		
		//Xpath with multiple attributes
		driver.findElement(By.xpath("//input[@name='password'][@placeholder='Password']")).sendKeys("Sam2002");
		
	//Xpath with 'and' 'or' operator	
		
		
		
		driver.findElement(By.xpath("//input[@id='login-button' or name='login-button']")).click();
		
		driver.findElement(By.xpath("//input[@id='login-button' and @name='login-button']")).click();
		
		
		WebElement ele=driver.findElement(By.xpath("//h3[@data-test='error']"));
		String text=ele.getText();
		
		// Print message
		System.out.println(text);
		

	}

}
