package testngday42;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTestCase {
	
	@Test (priority=2)
	void m1() {
		System.out.println("First TestCase..");
	}
	
	@Test (priority=1)
	void m2() {
		System.out.println("Second TestCase..");
	}
	

}
