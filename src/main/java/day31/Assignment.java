package day31;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();
	
//		1) Select Only One Option
		WebElement list=driver.findElement(By.id("country-list"));
		Select countrylist=new Select(list);
		
//		countrylist.selectByVisibleText("India");
		
//		2)Count total number of options
		
		List<WebElement> options=countrylist.getOptions();
		System.out.println("No. of Option are present in a dropdown: "+options.size());
		
//		3) Print all the options
		for(WebElement op:options) {
			System.out.println(op.getText());
			
		}

	}

}
