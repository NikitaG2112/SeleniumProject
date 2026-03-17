package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

public class BaseTest {
	public WebDriver driver;

	/*@BeforeMethod
	public void setUp() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}*/
	
	@Parameters("browser")
	@BeforeMethod
	public void setUp(String browser) throws IOException {
		 
	            String url = prop.getProperty("url");

		
	    if(browser.equalsIgnoreCase(prop.getProperty("browser"))){
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	       
	        
	        driver.get(url);
	      //  driver.get("https://automationexercise.com/login");
	        System.out.println("url is" + url);
	    }
	    else if(browser.equalsIgnoreCase(prop.getProperty("browser"))){
	        driver = new FirefoxDriver();
	    }

	    driver.manage().window().maximize();
	}
	
	Properties prop;

	@BeforeSuite
	public void loadConfig() throws IOException {
	    prop = new Properties();
	    FileInputStream fis = new FileInputStream("config.properties");
	    prop.load(fis);
	}
	
	 @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }

}
