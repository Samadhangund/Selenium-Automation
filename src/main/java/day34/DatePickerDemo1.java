package day34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo1 {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
//		Switch to frame
		driver.switchTo().frame(0);
		
//		Method1 using sendkeys()
//		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("04/05/2025");   //mm/dd/yyyy
		
//		Method2: using date picker
		String year="2026";
		String month="May";
		String date="20";
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
//		Select Month & Year
		while(true) {
	
			String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(currentMonth.equals(month) && currentyear.equals(year)) {
				break;
			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		
//		Select the date
		List <WebElement> alldates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		
		for(WebElement dt:alldates) {
			if(dt.getText().equals(date)) {
			dt.click();
			break;
			}
			}
		
		
		
		

	}

}
