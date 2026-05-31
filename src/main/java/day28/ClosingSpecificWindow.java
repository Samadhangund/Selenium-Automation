package day28;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String> windowIDs=driver.getWindowHandles();
		
//		Approach 2
		
		for(String winId:windowIDs) {
			String tittle=driver.switchTo().window(winId).getTitle();
			System.out.println(tittle);
			/*
			if(tittle.equals("Human Resources Management Software | HRMS | OrangeHRM")) {
				driver.close();
				*/
			if(tittle.equals("Human Resources Management Software | HRMS | OrangeHRM") || tittle.equals("Some other tittle")) {
				driver.close();
			}
		}

	}

}
