package day32;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		WebElement ele=driver.findElement(By.xpath("//select[@name='fromPort']"));
		Select sl=new Select(ele);
		sl.selectByVisibleText("Boston");
		
		WebElement eleto=driver.findElement(By.xpath("//select[@name='toPort']"));
		Select sllist=new Select(eleto);
		sllist.selectByVisibleText("London");
		
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();

	}

}
