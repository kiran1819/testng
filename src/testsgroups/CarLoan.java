package testsgroups;

import org.testng.annotations.Test;

public class CarLoan {
	
	@Test(groups="smoke")
	public static void webLogin() {
		System.out.println("CarLoan - Web login");
	}
	
	@Test
	public static void mobileLogin() {
		System.out.println("CarLoan - Mobile login");
	}
	
	@Test
	public static void apiLogin() {
		System.out.println("CarLoan - API login");
	}
}
