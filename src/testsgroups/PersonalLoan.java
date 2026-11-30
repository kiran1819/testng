package testsgroups;

import org.testng.annotations.Test;

public class PersonalLoan {
	
	@Test
	public static void webLogin() {
		System.out.println("PersonalLoan - Web login");
	}
	
	@Test
	public static void mobileLogin() {
		System.out.println("PersonalLoan - Mobile login");
	}
	
	@Test(groups="smoke")
	public static void apiLogin() {
		System.out.println("PersonalLoan - API login");
	}
}
