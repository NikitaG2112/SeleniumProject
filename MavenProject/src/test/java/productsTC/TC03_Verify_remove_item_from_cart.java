package productsTC;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class TC03_Verify_remove_item_from_cart extends BaseTest{
	
	

@Test
public void verify_remove_item_from_cart() throws InterruptedException {
	try {
		
	
	LoginPage lp = new LoginPage(driver);
	ProductsPage pp = new ProductsPage(driver);
 Thread.sleep(5000);

lp.login("standard_user", "secret_sauce");
 System.out.println("login successful");
Thread.sleep(5000);
String logovalue = lp.applog();
Assert.assertEquals(logovalue, "Swag Labs","Testcase Passed");
pp.verify_all_products_displayed();
String cartvalue = null;
for(int i=1;i<=2;i++) {
	cartvalue = pp.add_item_from_cart(i);
}

 String cartval_removal = pp.remove_item_from_cart();
 
if(cartval_removal== cartvalue) {
	System.out.println("Testcase pass");
}

	} catch (Exception e) {
		// TODO: handle exception
		System.out.println("Exception is" + e);
	}

}

}
