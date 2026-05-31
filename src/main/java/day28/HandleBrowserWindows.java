package day28;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String> windowIDs=driver.getWindowHandles();
		
		/*
//		Approach 1
		List<String> windowList=new ArrayList(windowIDs);
		
		String parentID=windowList.get(0);
		String childID=windowList.get(1);
		
//		Switch to child window
		driver.switchTo().window(childID);
		System.out.println(driver.getTitle());
		
//		Switch to parent window
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		*/
		
//		Approach 2
		
		for(String winId:windowIDs) {
			String tittle=driver.switchTo().window(winId).getTitle();
			
			if(tittle.equals("OrangeHRM")) {
				System.out.println(driver.getCurrentUrl());
//				Some validation on the parent window
			}
		}

	}

}
