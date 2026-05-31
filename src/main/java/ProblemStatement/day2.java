package ProblemStatement;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class day2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.inmotionhosting.com/");
		driver.manage().window().maximize();
		
		List<WebElement> count=driver.findElements(By.tagName("a"));
		int sc=count.size();
		System.out.println("Total number of links: "+sc);
		
		for(WebElement ct:count) {
			String str=ct.getText();
			if(!str.isEmpty()) {
			System.out.println(str);
		}

	}

}
}
