package testsngannotations;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CarLoan {
	
	@BeforeSuite
	public static void beforeSuite() {
		System.out.println("Runs once before all tests in the entire suite have run");
	}
	
	
	@AfterSuite
	public static void afterSuite() {
		System.out.println("Runs once after all tests in the entire suite have run");
	}
	
	
	@BeforeTest
	public static void beforeTest() {
		System.out.println("Runs before any test run (all testcases)");
	}
	
	@Test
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
	
	@AfterTest
	public static void afterTest() {
		System.out.println("Runs after any test run (all testcases)");
	}
}
