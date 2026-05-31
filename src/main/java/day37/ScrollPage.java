package day37;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollPage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		/*
//		1) scroll down page by pixel number
		js.executeScript("window.scrollBy(0,1100)", "");
		System.out.println(js.executeScript("return window.pageOfYOffset;"));
		
//		2) Scroll page till element is visible
		WebElement ele=driver.findElement(By.xpath("//a[@class='home-link']"));
		js.executeScript("arguments[0].scrollIntoView();", ele);
		System.out.println(js.executeScript("return window.pageOfYOffset;"));
		*/
		
//		3)Scroll Page till end of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageOfYOffset;"));
		
		Thread.sleep(5000);
		
//		Scrolling to initial position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)"); 
		
		

	}

}
