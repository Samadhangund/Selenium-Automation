package day35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://practice.expandtesting.com/drag-and-drop-circles?utm_source=chatgpt.com");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		
//		drag and drop1
		WebElement target=driver.findElement(By.xpath("//div[@id='target']"));
		WebElement red=driver.findElement(By.xpath("//div[@class='red']"));
		
		act.dragAndDrop(red, target).perform();
		
//		drag and drop2
		WebElement green=driver.findElement(By.xpath("//div[@class='green']"));
		
		act.dragAndDrop(green, target).perform();
		
//		drag and drop3
        WebElement blue=driver.findElement(By.xpath("//div[@class='blue']"));
		
		act.dragAndDrop(blue, target).perform();
		
		

	}

}
