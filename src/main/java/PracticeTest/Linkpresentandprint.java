package PracticeTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkpresentandprint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		
//      By using tagname
//		List <WebElement> headerLinks=driver.findElements(By.className("nav-link"));
//		System.out.println("Total number of headerLinks: "+headerLinks.size());
		
//	    1.By using  a tagName (Total number of Link & print them)
		List <WebElement> link=driver.findElements(By.tagName("a"));
		System.out.println("Total number of Links Present into the Webpage: "+link.size());
		
		for(int i=0;i<link.size();i++) {
			System.out.println(link.get(i).getText());
		}
		
//		2.Total number of images
		List <WebElement> images=driver.findElements(By.tagName("img"));
		System.out.println("total number of images: "+images.size());
		
//		3.Click on any Product link using linkText and partialLinktext
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.findElement(By.linkText("Contact")).click();
		driver.findElement(By.partialLinkText("About")).click();
//	driver.close();
		

	}

}
