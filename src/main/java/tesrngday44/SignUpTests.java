package tesrngday44;

import org.testng.annotations.Test;

public class SignUpTests {
	
	@Test(priority=1, groups= {"regression"})
	void loginByEmail() {
		System.out.println("This is login By email...");
	}
	
	@Test(priority=2, groups= {"regression"})
	void loginByFacebook() {
		System.out.println("This is login By Facebook...");
	}
	
	@Test(priority=3,groups= {"regression"})
	void loginBytwitter() {
		System.out.println("This is login By Twitter...");
	}

}
