package Appointment_Module;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Log;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Initilaizer.login_the_page;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestListener extends login_the_page implements ITestListener {
//	ExtentSparkReporter sparkreport;
//	ExtentReports reports;
//	ExtentTest test;

	public void onStart(ITestContext context) {
		
//         sparkreport= new ExtentSparkReporter("D:\\testing_team_automation_code-santhoshtest\\TestingReport\\reports.html");
//          sparkreport.config().setDocumentTitle("AutomationTesting");
//          sparkreport.config().setReportName("BlindMatrix Testing Report");
//          
//          reports = new ExtentReports();
//          reports.attachReporter(sparkreport);
//          reports.setSystemInfo("QA", "VENKAT");

	}

	public void onTestStart(ITestResult result) {
		System.out.println("Test is Started");
	//	testcase = extents.createTest(" "+ result.getName()+" ");

		
	}

	ArrayList< String > Valuee=new ArrayList<String>();
	
	public void onTestSuccess(ITestResult result) {
	//	testcase = htmlReporter.createTest(result.getName());
		//testcase.log(Status.PASS, result.getName());
	    String sucessname =result.getName();
        Valuee.add(sucessname);
        
	}

	public void onTestFailure(ITestResult result) {
		
		//testcase = htmlReporter.createTest(result.getName());
	// 	testcase.log(Status.FAIL, result.getName());
		System.out.println(" FAILED TEST: " + result.getName());
        System.out.println("Status: " + getResultStatusName(result.getStatus()));
        String currentURL = driver.getCurrentUrl();
        
        if (currentURL.contains("testingsource")) { 
        	try {
				Thread.sleep(12000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
        	 driver.navigate().to("https://blindmatrix.in/testingsource/dashboard");
        	
        } else if(currentURL.contains("finaltesting")){
        	
        		 driver.navigate().to("https://blindmatrix.in/finaltesting/dashboard");
		}
        else {
        	try {
				Thread.sleep(12000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
        	 driver.navigate().to("https://blindmatrix.software/dashboard");
        }
	}

	public void onFinish(ITestContext context) {
	 	testcase = extents.createTest("SUCCESS TEST CASES ");
	 	testcase.log(Status.PASS, "SUCCESS TEST CASES "+ Valuee +" ");
	 	testcase.log(Status.PASS, "Start Time :"+login_the_page.formattedDateTime +"");
		 LocalDateTime now = LocalDateTime.now();
		 DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy h:mm a", Locale.ENGLISH);
		 String formattedDateTime = now.format(formatter);
	    testcase.log(Status.PASS, "End Time :"+formattedDateTime +"");
		extents.flush();
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}
	  private String getResultStatusName(int status) {
	        switch (status) {
	            case ITestResult.SUCCESS:
	                return "SUCCESS";
	            case ITestResult.FAILURE:
	                return "FAILURE";
	            case ITestResult.SKIP:
	                return "SKIPPED";
	            default:
	                return "UNKNOWN";
	        }}
	  
	  
	  
	  
//	  public static void captureScreenshot(WebDriver driver) {
//	         // Create timestamp
//	         String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//	         String fullFileName =timestamp + ".png";
//
//	         // Create destination folder if not exists
//	         File destFolder = new File("D:\\BMCODE\\VENKATTESTNG\\testing_team_automation_code\\Screen");
//	         if (!destFolder.exists()) {
//	             destFolder.mkdirs();
//	         }
//
//	         File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//	         File dest = new File(destFolder, fullFileName);
//
//	         try {
//	             FileUtils.copyFile(src, dest);
//	             System.out.println("Screenshot saved: " + dest.getAbsolutePath());
//	         } catch (IOException e) {
//	             System.out.println("Failed to save screenshot: " + e.getMessage());
//	         }
//	     }

	  
	  
	  
	  
	  
	
}
