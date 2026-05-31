package day31;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selectdropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpCountryEle=driver.findElement(By.xpath("//select[@id='country']"));
		Select drpCountry=new Select(drpCountryEle);
		
//		Select Option from the drop down
		
//		drpCountry.selectByVisibleText("France");
//		drpCountry.selectByValue("usa");
//		drpCountry.selectByIndex(1);
		
//		Capture the options from the dropdown
		
		List<WebElement> options=drpCountry.getOptions();
		System.out.println("No. of Option are present in a dropdown: "+options.size());
		
//		Printing the options
		
		/*for(int i=0;i<options.size();i++) {
			System.out.println(options.get(i).getText());
		}
		*/
//		enhanced for Loop
		for(WebElement op:options) {
			System.out.println(op.getText());
		}
		

	}

}
