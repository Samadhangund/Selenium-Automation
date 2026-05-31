package day22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LinkTextandpartialLinktext {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		//linktext and partialLinktext
//		driver.findElement(By.linkText("Bestsellers")).click();
//		driver.findElement(By.partialLinkText("Bestsell")).click();
		
//		by using a classname to find how link or any data present into Webpage because it's same class
//		List <WebElement> nav=driver.findElements(By.className("nav-line-1-container"));
//		System.out.println("total number of data/link are present in Webpage by using a classname: "+nav.size());
		
//		by using a tagname find a how many link are present into the webpage
		List <WebElement> link=driver.findElements(By.tagName("a"));
		System.out.println("Total number of Links: "+link.size());

	}

}
