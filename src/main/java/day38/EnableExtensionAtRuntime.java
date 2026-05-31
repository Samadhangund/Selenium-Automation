package day38;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionAtRuntime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Doesn't work please check after sometime
		
		ChromeOptions options=new ChromeOptions();
		File file=new File("C:\\Samadhan\\Automation\\SelectorHub.crx");
		options.addExtensions(file);
		
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();

	}

}
