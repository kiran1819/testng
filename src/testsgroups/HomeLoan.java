package testsgroups;

import org.testng.annotations.Test;

public class HomeLoan {
	
	@Test
	public static void webLogin() {
		System.out.println("HomeLoan - Web login");
	}
	
	@Test(groups="smoke")
	public static void mobileLogin() {
		System.out.println("HomeLoan - Mobile login");
	}
	
	@Test
	public static void apiLogin() {
		System.out.println("HomeLoan - API login");
	}
}
