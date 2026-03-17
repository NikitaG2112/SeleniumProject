package login_Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class TC02_VerifyInvalidlogin extends BaseTest {


	@Test
	public void verifyvalidlogin() throws InterruptedException {
		try {	System.out.println("aaaaaaaaaaaaaaa");
		LoginPage lp = new LoginPage(driver);
		Thread.sleep(5000);
		lp.login("standard_user1", "secret_sauce1");
		String errorval = lp.errormessagetext1();
		Assert.assertEquals(errorval, "Epic sadface: Username and password do not match any user in this service","The actual Expected value doesnoy mach");
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exception is" + e);

		}
	}
}


