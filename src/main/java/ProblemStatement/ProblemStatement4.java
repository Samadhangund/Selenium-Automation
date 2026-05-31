package ProblemStatement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProblemStatement4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		List<WebElement> count = driver.findElements(By.className("inventory_item"));
				
		/*
		//div[@class='inventory_list']//div[@class=\"inventory_item\"]"
		
		
		*/
		int it=count.size();
		System.out.println("Total product count in the Page :"+it);
		
		List<WebElement> print=driver.findElements(By.xpath("//div[@class='inventory_list']//div//a//div"));
		for(WebElement pr:print) {
			System.out.println("Print the name of Each product: "+pr.getText());
		}
		if(it>=0) {
			System.out.println("Product count is greater than 0.");
		}
		
		

	}

}
