package testsparameterising;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CarLoan {
	
	@Parameters({"loanNo"})
	@Test
	public static void webLogin(String loanNo) {
		System.out.println("CarLoan - Web login & LoanNo is : " + loanNo);
	}
	
	@Test
	public static void mobileLogin() {
		System.out.println("CarLoan - Mobile login");
	}
	
	@Parameters({"key","value"})
	@Test
	public static void apiLogin(String key, String value) {
		System.out.println("CarLoan - API login and Credentials are : " + key + " " + value);
	}
}
