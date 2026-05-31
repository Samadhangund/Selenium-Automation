package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathText {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.toolsqa.com/");
		driver.manage().window().maximize();
		
		/*
//		Xpath with text()- inner text
		driver.findElement(By.xpath("//*[text()='Selenium Training']")).click();
		
		boolean status=driver.findElement(By.xpath("//*[text()='Instructor-Led Online Selenium Certification Training']")).isDisplayed();
		System.out.println(status);
		
		String text=driver.findElement(By.xpath("//*[text()='Instructor-Led Online Selenium Certification Training']")).getText();
		System.out.println(text);
		
		
		driver.findElement(By.xpath("//*[@id='accept-cookie-policy']")).click();
		
//		Xpath with contains()
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[contains(@placeholder,'User')]")).sendKeys("Samadhan");
		
		driver.findElement(By.xpath("//input[starts-with(@placeholder,'Pass')]")).sendKeys("Automation");
		*/
		
//		Chained Xpath
		boolean value=driver.findElement(By.xpath("//div[@class='row align-items-center']/a/img")).isDisplayed();
		System.out.println(value);
		

	}

}
