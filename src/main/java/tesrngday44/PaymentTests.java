package tesrngday44;

import org.testng.annotations.Test;

public class PaymentTests {
	
	@Test(priority=1, groups= {"sanity","regression"})
	void paymentRupees() {
		System.out.println("Payment in Ruppes");
	}
	
	@Test(priority=2, groups= {"sanity","regression"})
	void paymentDollars() {
		System.out.println("Payment in Dollars");
	}

}
