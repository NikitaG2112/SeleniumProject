package login_Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class TC03_Verifykeeping_username_password_blank extends BaseTest {


	@Test
	public void verifykeeping_username_password_blank() throws InterruptedException {
		try {	
		LoginPage lp = new LoginPage(driver);
		Thread.sleep(5000);
		lp.login("standard_user", "");
		String errorval = lp.errormessagetext1();
		Assert.assertEquals(errorval, "Epic sadface: Password is required","The actual Expected value doesnoy mach");
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exception is" + e);

		}
	}
}
