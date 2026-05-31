package testngday43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {
	
	@Test
	void testtittle() {
	String exp_tittle="OpenCart";
	String act_tittle="OpenCart";
	
	
	/*
	if(exp_tittle.equals(act_tittle)) {
		System.out.println("Test Passed");
	}
	else {
		System.out.println("Test Failed");
	}
	*/
	
//	Assert.assertEquals(exp_tittle, act_tittle);
	
	if(exp_tittle.equals(act_tittle)) {
		System.out.println("Test Passed");
		Assert.assertTrue(true);
	}
	else {
		System.out.println("Test Failed");
		Assert.assertTrue(false);
	}

}
}
