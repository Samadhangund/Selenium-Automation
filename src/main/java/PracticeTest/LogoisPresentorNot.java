package PracticeTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoisPresentorNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver=new ChromeDriver();
     	driver.navigate().to("https://www.flipkart.com/");
     	driver.manage().window().maximize();
     	
     	//To check logo is present or not
	    boolean status=driver.findElement(By.xpath("//img[@title='Flipkart']")).isDisplayed();
	    System.out.println(status);
	}

}
