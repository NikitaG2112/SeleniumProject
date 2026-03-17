package pages;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProductsPage {
	

	WebDriver driver;
	


    @FindBy(xpath = "//div[@class='inventory_list']")
    WebElement productlist;

    @FindBy(xpath = "//div[@class='inventory_item']")
    List<WebElement> productList;
    
    @FindBy(xpath = "//div[@class='inventory_item']/div[2]/div[2]/div[@class='inventory_item_price']")
    WebElement itemprice;
    
    
    @FindBy(xpath = "//div[@class='inventory_item']/div[2]/div[2]/button")
    WebElement addtocart; 
    


    // Constructor
    public ProductsPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    
    
    
    public void verify_all_products_displayed()
    
    {
    	System.out.println("Inside product details page");
   
    	Assert.assertEquals(productList.size(), 6,"The number of loaded product is incorrect");
    	for(int i=1;i<= productList.size();i++)
    		
    	{
    		String price = driver.findElement(By.xpath("(//div[@class='inventory_item']/div[2]/div[2]/div[@class='inventory_item_price'])["+ i +"]")).getText();
    		
    		Boolean val = driver.findElement(By.xpath("(//div[@class='inventory_item']/div[2]/div[2]/button)["+ i +"]")).isDisplayed();
    		String articlname = driver.findElement(By.xpath("(//div[@class='inventory_item']/div[2]/div/a/div)["+ i +"]")).getText();
    		
    		HashMap<String, String> hm= new HashMap<String, String>();
    		hm.put(articlname,price);
    		
    		System.out.println(hm);
    		
    	}
    }
    
    public String add_item_from_cart(int i) throws InterruptedException {
    	
    	driver.findElement(By.xpath("(//div[@class='pricebar']/button)["+i+"]")).click();
    	Thread.sleep(2000);
    	String cartval = driver.findElement(By.xpath("//a[@class='shopping_cart_link']/span")).getText();
    	return cartval;
    	}
    

    public String remove_item_from_cart() throws InterruptedException {
    	
    	driver.findElement(By.id("remove-sauce-labs-backpack")).click();
    	Thread.sleep(2000);
    	String cartval = driver.findElement(By.xpath("//a[@class='shopping_cart_link']/span")).getText();
    	System.out.println("cartval post removal is" + cartval);
    
		return cartval;
    	
    	
    
    }

}
