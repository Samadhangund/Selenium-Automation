package ProblemStatement;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Statement7 {
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		driver.manage().window().maximize();
		
		List<WebElement> row=driver.findElements(By.xpath("//table[@id='customers']//tr"));
		System.out.println("Count the total number of rows :"+row.size());
		
		List<WebElement> column=driver.findElements(By.xpath("//table[@id='customers']//th"));
		System.out.println("Count the total number of Columns: "+column.size());
		
//		Print all data
		List<WebElement> data=driver.findElements(By.xpath("//table[@id='customers']//td"));
		for(WebElement dt:data) {
			System.out.println(dt.getText());
		}
		
		WebElement com=driver.findElement(By.xpath("//td[normalize-space()='Island Trading']"));
		String name="Island Trading";
		if(com.equals(name)) {
			driver.findElement(By.xpath(""));
			
		}
	}

}
