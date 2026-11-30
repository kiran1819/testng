package testsparameterising;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class HomeLoan {
	
	
	@Test(dataProvider="dataProvider")
	public static void webLogin(String username, String password) {
		System.out.println("HomeLoan - Web login : " + username + " " + password);
	}
	
	@Parameters({"loanNo"})
	@Test
	public static void mobileLogin(String loanNo) {
		System.out.println("HomeLoan - Mobile login & LoanNo is : " + loanNo);
	}
	
	@Test
	public static void apiLogin() { 
		System.out.println("HomeLoan - API login");
	}
	
	@DataProvider
	public static Object[][] dataProvider() {
		// 1st username/password - Good credit history
		//2nd un/pw - no history
		//2nd un/pw - fraud
		
		Object[][] data = new Object[3][2];
		data[0][0]= "firstUsername";
		data[0][1]= "firstPassword";
		
		data[1][0]= "secondUsername";
		data[1][1]= "secondPassword";
		
		data[2][0]= "thirdUsername";
		data[2][1]= "thirdPassword";
		
		return data;
		
	}
}
