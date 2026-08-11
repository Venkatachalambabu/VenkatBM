package Appointment_Module;

import org.openqa.selenium.WebDriver;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import Initilaizer.login_pageobject;
import Initilaizer.login_the_page;

public class RetryAnalyzer extends login_the_page implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int maxRetryCount = 1;

    @Override
    public boolean retry(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        // Retry only for specific test methods
        if (!testName.equals("Add_Customer_info")) {
            return false;
        }

        if (retryCount < maxRetryCount) {
            retryCount++;

            try {
                System.out.println("Test failed: " + testName);
                System.out.println("Retry attempt: " + retryCount + " / " + maxRetryCount);

//                WebDriver driver = login_pageobject.driver;

                
                if (driver != null) {
                    System.out.println("Refreshing the page before retry...");
                    driver.navigate().refresh();
                    Thread.sleep(5000);
                } else {
                    System.out.println("Driver is null. Unable to refresh page.");
                }

            } catch (Exception e) {
                System.out.println("Exception while retrying test: " + testName);
                e.printStackTrace();
            }

            return true;
        }

        System.out.println("Retry limit reached for test: " + testName);
        return false;
    }
}