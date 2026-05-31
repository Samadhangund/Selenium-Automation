package day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));  //implicit wait
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("SAMADHAN");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Sam123@");
		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		WebElement txt=driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']"));
//		String ele=txt.getText();
//		System.out.println(ele);   It's two way to print the text message
		System.out.println(txt.getText());
		

	}

}
