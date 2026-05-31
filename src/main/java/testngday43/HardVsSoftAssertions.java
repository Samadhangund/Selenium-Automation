package testngday43;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	
	@Test
	void test_hardassertion(){
		System.out.println("testng.......");
		System.out.println("testng.......");
		
		Assert.assertEquals(1, 2); //Hard Assertion
		
		System.out.println("testng....");
		System.out.println("testng....");
		
	}
	
	@Test
	void test_softassertion() {
		System.out.println("testng.......");
		System.out.println("testng.......");
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(1, 2);   //Soft Assertion
		
		System.out.println("testng....");
		System.out.println("testng....");
		
		sa.assertAll();  //Mandatory
	}

}
