package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
//		tag id      tag#id
//		driver.findElement(By.cssSelector("input#user-name")).sendKeys("Tushar");
//		without using tagname only use id
//		driver.findElement(By.cssSelector("#user-name")).sendKeys("Tushar");
		
//		tag class     tag.classname
//		driver.findElement(By.cssSelector("input.input_error")).sendKeys("Tushar Dada");
		driver.findElement(By.cssSelector(".input_error")).sendKeys("Tushar Dada");
		
//		tag attribute tag[attribute='value']
//		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("Sam123");
		driver.findElement(By.cssSelector("[placeholder='Password']")).sendKeys("Sam123");
		
//		tag class attribute
//		driver.findElement(By.cssSelector("input.submit-button[name='login-button']")).click();
		driver.findElement(By.cssSelector(".submit-button[name='login-button']")).click();

	}

}
