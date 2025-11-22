package orangehrm;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotCapture implements ITestListener
{	
	public String filePath = ".//Screenshots/";
	String fileSuffix =null;	
	public void onTestStart(ITestResult result) {
		
	}
	
	public void onTestSuccess(ITestResult result) {
	    
	    String method = result.getMethod().getMethodName();
	    String fileSuffix = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

	    try {
	        File src = ((TakesScreenshot) BaseTest.driver).getScreenshotAs(OutputType.FILE);
	        FileUtils.copyFile(src, new File(filePath + method + "_Passed_" + fileSuffix + ".png"));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	

	public void onTestFailure(ITestResult result) {

	    String method = result.getMethod().getMethodName();
	    String fileSuffix = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

	    try {
	        File src = ((TakesScreenshot) BaseTest.driver).getScreenshotAs(OutputType.FILE);
	        FileUtils.copyFile(src, new File(filePath + method + "_failure_" + fileSuffix + ".png"));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	
	public void onTestSkipped(ITestResult result) {
	
		
	}

	
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	
		
	}

	
	public void onStart(ITestContext context) {
	
		
	}

	
	public void onFinish(ITestContext context) {
	
		
	}
	

}
