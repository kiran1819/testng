package testsngannotations;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeLoan {
	
	@BeforeMethod
	public static void beforeMethod() {
		System.out.println("Will Execute before Each test methods @Test");
	}
	
	@AfterMethod
	public static void afterMethod() {
		System.out.println("Will Execute after Each test methods @Test");
	}
	
	@Test
	public static void webLogin() {
		System.out.println("HomeLoan - Web login");
	}
	
	@Test
	public static void mobileLogin() {
		System.out.println("HomeLoan - Mobile login");
	}
	
	@Test
	public static void apiLogin() {
		System.out.println("HomeLoan - API login");
	}
}
