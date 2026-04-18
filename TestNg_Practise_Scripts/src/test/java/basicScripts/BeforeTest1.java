package basicScripts;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeTest1 {
	@BeforeSuite
	public void launchDB() {
		System.out.println("Database is launched -----@Beforesuite");
	}
	@AfterSuite
	public void terminateDB() {
		System.out.println("Database is Terminated -----@Aftertestsuite");
	}
	@BeforeTest
		public void CresteTestdata() {
			System.out.println("TestData  is launched -----@Beforesuite");
		}
	@AfterTest
	
			public void TerminateTeatData() {
				System.out.println("TestData is Terminated -----@Aftersuite");
			}
	
	@AfterTest
	public void TerminatetestData() {
		System.out.println("TestData is Terminated -----@Aftersuite");
	}
	@BeforeClass
	public void  ConfigurationBrowserOptions() {
		System.out.println("TestData is Terminated -----@Beforeclass");
	}
	@AfterClass
			public void TerminateBrowserOptions() {
				System.out.println("TerminateBrowserOptions-@AfterClass");
			}
	@BeforeMethod
			public void m1() {
				System.out.println("Excution before------@BAftermethod");
			}
	@AfterMethod
			public void m2() {
				System.out.println("Excution after _@After method");
			}

		
			 



	
		
	}


