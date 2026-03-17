package pages;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	WebDriver driver;
	


    @FindBy(xpath = "//input[@id='user-name']")
    WebElement usernamelocator;

    @FindBy(id = "password")
    WebElement password_locator;

    @FindBy(id = "login-button")
    WebElement loginButton;


    @FindBy(xpath = "//div[@class='app_logo']")
    WebElement applogo;
    

    @FindBy(xpath = "//h3[@data-test='error']")
    WebElement errormessage;
  
  

    // Constructor
    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    
    public void login(String username,String password) {
    	System.out.println("inside login");
    	usernamelocator.sendKeys(username);
    	password_locator.sendKeys(password);
    	loginButton.click();
    }
    
    public String applog() {
    	String applogoval = applogo.getText();
		return applogoval;
    	
    }
    
    public String errormessagetext1() {
    	String errormessagetext = errormessage.getText();
		return errormessagetext;
    	
    }
   
  
  

    
    
    
    
    
    
    

/*    // Locators
    @FindBy(xpath = "//a[@href='/login']")
    WebElement Signuptab;

    @FindBy(xpath="//input[@data-qa='signup-name']")
    WebElement name;

    @FindBy(xpath="//input[@data-qa='signup-email']")
    WebElement email;
    
    @FindBy(xpath="//button[@data-qa='signup-button']")
    WebElement signupbutton;
    

    @FindBy(xpath="//input[@value='Mr']")
    WebElement title;
  
    
    @FindBy(xpath="//input[@id='password']")
    WebElement password;
    
    
    @FindBy(xpath="//input[@id='first_name']")
    WebElement first_name;
    
    @FindBy(xpath="//input[@id='last_name']")
    WebElement last_name;
    
    @FindBy(xpath="//input[@id='address1']")
    WebElement address;
    
    @FindBy(xpath="//input[@id='state']")
    WebElement state;
    
    @FindBy(xpath="//input[@id='city']")
    WebElement city;
  
    
    @FindBy(xpath="//input[@id='zipcode']")
    WebElement zipcode;
    
    @FindBy(xpath="//input[@id='mobile_number']")
    WebElement mobile_number;
    
    @FindBy(xpath="//button[@data-qa='create-account']")
    WebElement create_account;
    
    
    @FindBy(xpath="//a[@data-qa='continue-button']")
    WebElement continue_button;
    
    
    @FindBy(xpath="//a[contains(text(),'Delete Account')")
    WebElement deleteAccount;
  
  
  
    
    
    
  
    // Actions
    public void signup_with_newUser(String username,String useremail) throws InterruptedException{
    	Thread.sleep(5000);
    	
    	try {
    		//Signuptab.click();
    		System.out.println(username +"email is = " + useremail);
        	name.sendKeys(username);
        	email.sendKeys(useremail);
        	signupbutton.click();
			
		} catch (Exception e) {
			System.out.println(e);
		}
    	//driver.get("https://automationexercise.com/login");
    	
    	
    }
    public void createNewUser(String passwordval,String firstname,String lastname,String addressval,String stateval,String cityval,String zipcodeval,String mobileno) throws InterruptedException{
    	Thread.sleep(5000);
    	
    	try {
    		//Signuptab.click();
    	Thread.sleep(5000);
    	
    	    title.click();
        	password.sendKeys(passwordval);
        	first_name.sendKeys(firstname);
        	last_name.sendKeys(lastname);
        	address.sendKeys(addressval);
        	state.sendKeys(stateval);
        	city.sendKeys(cityval);
        	zipcode.sendKeys(zipcodeval);
        	mobile_number.sendKeys(mobileno);
        	//JavascriptExecutor js = (JavascriptExecutor) driver;

        	try {
        		driver.switchTo().frame(driver.findElement(By.id("aswift_2")));

        		driver.findElement(By.xpath("//div[@id='dismiss-button']/div//*[name()='svg']//*[name()='path'][1]")).click();

        		driver.switchTo().defaultContent();
        		
			} catch (Exception e) {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

				WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
				        By.cssSelector("button[data-qa='create-account']")));

				btn.click();
				System.out.println("Alert not present");
			}

        	//create_account.click();
        	
        	try {
        		Alert alert = driver.switchTo().alert();
            	alert.accept();
			} catch (Exception e) {
			System.out.println("alert not found");
			}
        	
        	
        //	WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(10));
        //	WebElement element = wt.until(ExpectedConditions.visibilityOf(continue_button));
        	continue_button.click();

        	
			
		} catch (Exception e) {
			System.out.println("exception is "+e);
		}
    }
    
    public void deleteUser() {
    	WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement element = wt.until(ExpectedConditions.visibilityOf(deleteAccount));
    	element.click();
    	continue_button.click();
    	System.out.println("Account deleted successfully");
    	
    }
  */  

}
