package testngday43;

import org.testng.annotations.*;

public class AllAnnotations {
	
	@BeforeSuite
	void bs() {
		System.out.println("This before suite....");
	}
	
	@AfterSuite
	void as() {
		System.out.println("This after suite....");
	}
	
	@BeforeTest
	void bt() {
		System.out.println("This before Test....");
	}
	
	@AfterTest
	void at() {
		System.out.println("This after Test....");
	}
	
	@BeforeClass
	void bc() {
		System.out.println("This Before Class....");
	}
	
	@AfterClass
	void ac() {
		System.out.println("This is afterclass");
	}
	
	@BeforeMethod
	void bm() {
		System.out.println("This is before Method");
	}
	
	@AfterMethod
	void am() {
		System.out.println("This is after Method");
	}
	
	@Test(priority=1)
	void tm1() {
		System.out.println("This is Test Method1...");
	}
	
	@Test(priority=2)
	void tm2() {
		System.out.println("This is Test Method2...");
	}

}
