package day26;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		
//		get(url) - opens the url on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		/*
		getTittle() - returns tittle of the page
		System.out.println(driver.getTitle());
		
		getCurrentUrl() - returns URL of the Page
		System.out.println(driver.getCurrentUrl());
		
		getPageSource() - returns source code of the page
		System.out.println(driver.getPageSource());
		
		getwindowhandle()- returen a Id's of window
		System.out.println("Single window Id: "+driver.getWindowHandle());

		*/
//		getwindowhandles() - return multiple window id for that
		
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Set <String> id=driver.getWindowHandles();
		System.out.println(id);
		  
	}

}
