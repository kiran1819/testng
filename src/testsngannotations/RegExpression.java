package testsngannotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RegExpression {
	
	@BeforeClass
	public static void beforeClass() {
		System.out.println("Runs once before the first test method in the current class");
	}
	
	@AfterClass
	public static void afterClass() {
		System.out.println("Runs once after the first test method in the current class");
	}
	
	
	@Test
	public static void webLogin1() {
		System.out.println("RegExpression - Web login1");
	}
	
	@Test
	public static void webLogin2() {
		System.out.println("RegExpression - Web login2");
	}
	
	@Test
	public static void webLogin3() {
		System.out.println("RegExpression - Web login3");
	}
	
	@Test
	public static void webLogin4() {
		System.out.println("RegExpression - Web login4");
	}
	
	@Test
	public static void webLogin5() {
		System.out.println("RegExpression - Web login5");
	}
	
	
	
	@Test
	public static void mobileLogin1() {
		System.out.println("RegExpression - Mobile login1");
	}
	
	@Test
	public static void mobileLogin2() {
		System.out.println("RegExpression - Mobile login2");
	}
	
	@Test
	public static void mobileLogin3() {
		System.out.println("RegExpression - Mobile login3");
	}
	
	@Test
	public static void mobileLogin4() {
		System.out.println("RegExpression - Mobile login4");
	}
	
	@Test
	public static void mobileLogin5() {
		System.out.println("RegExpression - Mobile login5");
	}
	
	
	
	@Test
	public static void apiLogin1() {
		System.out.println("RegExpression - API login1");
	}
	
	@Test
	public static void apiLogin2() {
		System.out.println("RegExpression - API login2");
	}
	
	@Test
	public static void apiLogin3() {
		System.out.println("RegExpression - API login3");
	}
	
	@Test
	public static void apiLogin4() {
		System.out.println("RegExpression - API login4");
	}
	
	@Test
	public static void apiLogin5() {
		System.out.println("RegExpression - API login5");
	}
	
	
}
