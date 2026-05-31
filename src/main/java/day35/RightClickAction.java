package day35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
			
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
		
		WebElement button=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		
		
		Actions act=new Actions(driver);
		
//		Right Click
		act.contextClick(button).perform();
		
//		Click on Copy		
		driver.findElement(By.xpath("//span[normalize-space()='Copy']")).click();
		
//		Close alert
		driver.switchTo().alert().accept();
		
		
		
	}

}
