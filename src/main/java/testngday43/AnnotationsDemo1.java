package testngday43;

import org.testng.annotations.*;

public class AnnotationsDemo1 {
	
	@BeforeMethod
	void login() {
		System.out.println("This is Login...");
	}
	
	@AfterMethod
	void logout() {
		System.out.println("This is logout...");
	}
	
	@Test(priority=1)
	void search() {
		System.out.println("This is Search");
	}
	
	@Test(priority=2)
	void advanceSearch() {
		System.out.println("This is AdvanceSearch");
	}


}
