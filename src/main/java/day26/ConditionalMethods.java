package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
//		isDisplayed()
		boolean logo=driver.findElement(By.xpath("//img[@class='logoClass']")).isDisplayed();
		System.out.println("Logo for :"+logo);
		
//		isEnaled()
		boolean status=driver.findElement(By.xpath("//input[@placeholder='Type to Select Countries']")).isEnabled();
		System.out.println("Status of Droplist:" +status);
		
//		isSelected()
		WebElement radio1=driver.findElement(By.xpath("//input[@value='radio1']"));
		WebElement radio2=driver.findElement(By.xpath("//input[@value='radio2']"));
		
		System.out.println("Before Selection................");
		System.out.println(radio1.isSelected());
		System.out.println(radio2.isSelected());
		
		System.out.println("After Selection radio1 button");
		radio1.click();   //Select the radio1 button
		
		System.out.println(radio1.isSelected());
		System.out.println(radio2.isSelected());
		
		System.out.println("After Selecting radio2 button");
		radio2.click();
		
		System.out.println(radio1.isSelected());
		System.out.println(radio2.isSelected());
		

	}

}
