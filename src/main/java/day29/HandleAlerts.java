package day29;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		/*
//		1) Normal Alert with Ok button
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Thread.sleep(5000);
		
//		driver.switchTo().alert().accept();    (Simple Way)
		
		Alert myalert=driver.switchTo().alert();
		myalert.getText();
		myalert.accept();
		*/
		
		/*
//		2) Confirmation alert with Ok & Cancel button
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Thread.sleep(5000);
		
//		driver.switchTo().alert().accept();    // close alert using ok button
		driver.switchTo().alert().dismiss();   //close alert using cancel button
		*/
		
//		3) Prompt alert- Input box
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Thread.sleep(5000);
		
		Alert myalert=driver.switchTo().alert();
		
		myalert.sendKeys("Hi Samadhan");
		myalert.accept();
		

	}

}
