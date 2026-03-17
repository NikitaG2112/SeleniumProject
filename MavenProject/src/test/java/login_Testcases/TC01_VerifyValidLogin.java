package login_Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class TC01_VerifyValidLogin extends BaseTest{
	
	
	@Test
 public void verifyvalidlogin() throws InterruptedException {
		try {
			
		
		System.out.println("aaaaaaaaaaaaaaa");
		LoginPage lp = new LoginPage(driver);
	 Thread.sleep(5000);
	 System.out.println("bcahsj");
	lp.login("standard_user", "secret_sauce");
	Thread.sleep(5000);
	String logovalue = lp.applog();
	Assert.assertEquals(logovalue, "Swag Labs","Testcase Passed");
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exception is" + e);
		}
	
 }

}
