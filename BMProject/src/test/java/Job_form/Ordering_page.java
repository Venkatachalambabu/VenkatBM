//
package Job_form;

import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.json.JsonException;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
//import com.mongodb.gridfs.CLI;

import Add_customer_scenario.Contact_comparison_info_pageobject;
import Initilaizer.ConfigReader;
import Initilaizer.login_pageobject;
import Initilaizer.login_the_page;
import Steps_Execution.Executions;


public class Ordering_page extends Add_Job {
	
	/**
     * Loops over all products defined in Login.properties for the current environment,
     * calls fetch_product_details() and Blind_fabric() for each one.
     * Logs pass/fail per product and continues to next product on failure.
     *
     * @param context      - TestNG ITestContext
     * @param testInstance - the calling test class instance (gives access to driver, extents, etc.)
	 * @throws Exception 
     */

    public static void runAllProducts(ITestContext context) throws Exception {

        List<String> productList = ConfigReader.getProductList();

        if (productList.isEmpty()) {
            Ordering_page2_new.extents.createTest("Product Run")
                    .log(Status.FAIL, "No products found in Login.properties for environment: "
                            + ConfigReader.get("environment"));
            return;
        }

        for (String productName : productList) {

            // Create a separate Extent Report node per product
            Ordering_page2_new.testcase = Ordering_page2_new.extents.createTest(
                    "Blind fabric product ordering — " + productName
            ).assignCategory("Order Module");

//            try {
                // Inject product name into context
                context.setAttribute("productname", productName);

                // Reload all DB data fresh for this product
                login_the_page.fetch_product_details(context);

                
                // Run the full order test for this product
                Ordering_page2_new.Blind_fabric(context);
            	Ordering_page2_new.captureModalFieldsToProperties("src\\main\\resources\\Captured_CreateJob_Fields.properties");
        		Ordering_page2_new.saveproductdetails();

                Ordering_page2_new.testcase.log(Status.PASS,
                        "Product completed successfully: " + productName);

//            } catch (Exception e) {
//
//                // Log failure with message
//                Ordering_page2_new.testcase.log(Status.FAIL,
//                        "Product FAILED: " + productName + " → " + e.getMessage());
//
//                // Log full stack trace
//                StringWriter sw = new StringWriter();
//                e.printStackTrace(new PrintWriter(sw));
//                Ordering_page2_new.testcase.log(Status.FAIL, "Stack trace:\n" + sw.toString());
//
//                // Screenshot on failure
//                try {
//                    String screenshotPath = Ordering_page2_new.captureScreenshot(
//                            Ordering_page2_new.driver, "FAIL_" + productName);
//                    Ordering_page2_new.testcase.fail("Failure Screenshot",
//                            MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
//                } catch (Exception screenshotEx) {
//                    Ordering_page2_new.testcase.log(Status.WARNING,
//                            "Could not capture screenshot: " + screenshotEx.getMessage());
//                }
//
//                // DO NOT rethrow — continue to next product
//            }
        }
    }
}


