package testNG;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("before suite is executed", true);
		
	}
	@AfterSuite
	public void aftersuite() {
		Reporter.log("after suite is executed", true);
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("before testis executed", true);
	}
	@AfterTest
	public void aftertest() {
		Reporter.log("after test is executed", true);
	}
	@BeforeClass
	public void beforeclass() {
		Reporter.log("before class is executed", true);
	}
	@AfterClass
	public void afterclass() {
		Reporter.log("after class is executed", true);
	}
		@Test
		public void test() {
			Reporter.log("test is executed", true);
}
}
