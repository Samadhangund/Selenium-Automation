package day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
		//by using name locator
//		driver.findElement(By.name("user-name")).sendKeys("Samadhan Gund");
		
//		Logo is displayed or not
		boolean status=driver.findElement(By.className("login_logo")).isDisplayed();
		System.out.println(status);
		
//		by using a id Locator
		driver.findElement(By.id("user-name")).sendKeys("Tushar");

	}

}
