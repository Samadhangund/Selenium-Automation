package PracticeTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleURLforDifferentTAB {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();

		driver.get("https://www.google.com");
		Thread.sleep(2000);

		driver.switchTo().newWindow(WindowType.TAB).get("https://www.saucedemo.com");
		Thread.sleep(2000);

		driver.switchTo().newWindow(WindowType.TAB).get("https://www.amazon.in");
		Thread.sleep(2000);

	}

}
