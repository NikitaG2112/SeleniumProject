package listeners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;


	public class TestListener implements ITestListener {

	    @Override
	    public void onTestStart(ITestResult result) {
	        System.out.println("Test Started: " + result.getName());
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        System.out.println("Test Passed: " + result.getName());
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        System.out.println("Test Skipped: " + result.getName());
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {

	        System.out.println("Test Failed: " + result.getName());

	        WebDriver driver = ((BaseTest) result.getInstance()).driver;

	        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

	        try {
	            FileUtils.copyFile(src, new File("screenshots/" + result.getName() + ".png"));
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	

}
