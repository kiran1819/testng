package listeners;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class CarLoan {
	
	@Test
	public static void webLogin() {
		System.out.println("CarLoan - Web login");
	}
	
	@Test(enabled=false)
	public static void mobileLogin() {
		System.out.println("CarLoan - Mobile login");
	}
	
	@Test
	public static void apiLogin() throws Throwable {

		System.out.println("CarLoan - API login");
		Assert.assertTrue(false);
	}
	
	@Test
    public void apiLoginSkip() {
        System.out.println("Checking preconditions...");
        
        // This instantly halts the test, marks it as SKIPPED, 
        // and triggers your listener's onTestSkipped method!
        throw new SkipException("Skipping this test case intentionally.");
    }
}
