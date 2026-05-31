package day37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		WebDriver driver=new ChromeDriver();
		ChromeDriver driver=new ChromeDriver();  //another approach
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement inputbox=driver.findElement(By.xpath("//input[@id='name']"));
//		JavascriptExecutor js=(JavascriptExecutor)driver;//it's havae another approch please chcek screenshot in your mobile
		
		JavascriptExecutor js=driver;
//		Passing the text into inoutbox - alternate of sendkeys()
		js.executeScript("arguments[0].setAttribute('value', 'Samadhan')", inputbox);
		
//		clicking on element - alternate of click()
		WebElement radiobtn=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", radiobtn);

	}

}
