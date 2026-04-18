package basicScripts;

import org.testng.annotations.Test;

public class Application {
	@Test(priority = 0)
	
	public void Signup() {
		System.out.println("Signup testcase");
	}
	@Test(priority = 1)
	public void login() {
		System.out.println("login testcase");
		
	}
	@Test(priority = 2)
	public void homepage() {
		System.out.println("homepage testcase");
	}
	

}
