package day35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://jqueryui.com/menu/");
		
		driver.manage().window().maximize();
		
		WebElement con=driver.findElement(By.xpath("//a[normalize-space()='Contribute']"));
		WebElement cla=driver.findElement(By.xpath("//a[normalize-space()='CLA']"));
		
		Actions act=new Actions(driver);
		
//		Mouse hover
		act.moveToElement(con).moveToElement(cla).perform();

	}

}
