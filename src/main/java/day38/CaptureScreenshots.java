package day38;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenshots {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/");
		driver.manage().window().maximize();
		
//		1) full page Screenshot
		/*TakesScreenshot ts=(TakesScreenshot)driver;
		
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		
		File target=new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png");
		
		sourcefile.renameTo(target);  //copy sourcefile to target file
		
		
//		2) Capture the Screenshot of specific section
		WebElement specificelement=driver.findElement(By.xpath("//div[@class='w3-code htmlHigh notranslate green-border']"));
		File sourcefile=specificelement.getScreenshotAs(OutputType.FILE);
		
		File target=new File(System.getProperty("user.dir")+"\\Screenshots\\Specific1.png");
		
		sourcefile.renameTo(target);  //copy sourcefile to target file
		
		*/
		
		WebElement logo=driver.findElement(By.xpath("//i[@class='fa fa-logo ws-hover-text-green']"));
		File sourcefile=logo.getScreenshotAs(OutputType.FILE);
		
		File target=new File(System.getProperty("user.dir")+"\\Screenshots\\logo.png");
		
		sourcefile.renameTo(target);  //copy sourcefile to target file
		
		
		
	
	}

}
