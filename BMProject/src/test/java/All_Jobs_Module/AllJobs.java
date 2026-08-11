package All_Jobs_Module;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.Status;

import Appointment_Module.New_Appointment_Page;
import Initilaizer.login_the_page;
import Job_form.Add_job_pageobject;
import Job_form.Ordering_page2_new;
import Task_module.Add_task;

public class AllJobs extends login_the_page {

	// Global page/actions/waits (created globally as requested)
	private static AllJobsPage alljobspage = PageFactory.initElements(driver, AllJobsPage.class);
	private static Actions actions = new Actions(driver);
	public static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static List<String> selectedColNames = new ArrayList<>();

	public static void waitOverlayGone() {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(20));
		try {
			w.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
		} catch (Exception ignored) {
		}
		try {
			w.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.cdk-overlay-backdrop")));
		} catch (Exception ignored) {
		}
		try {
			w.until(ExpectedConditions
					.invisibilityOfElementLocated(By.cssSelector("modal-container.modaloverwrite.show")));
		} catch (Exception ignored) {
		}
	}

	public static void getDetails_after_jobcreation() throws IOException, InterruptedException {

		testcase = extents.createTest("Verify job form details and store them after job creation");

		Thread.sleep(2000);

		// --------------------------------------------------
		// Read Job Status (dropdown visible text)
		// --------------------------------------------------
		wait.until(ExpectedConditions.visibilityOf(alljobspage.jobStatusDropdown));

		Select jobStatusSelect = new Select(alljobspage.jobStatusDropdown);
		String jobStatus = jobStatusSelect.getFirstSelectedOption().getText().trim();
		testcase.log(Status.INFO, "Job Status selected → " + jobStatus);

		Thread.sleep(1000);
		// --------------------------------------------------
		// Read Job Ref No
		// --------------------------------------------------
		wait.until(ExpectedConditions.visibilityOf(alljobspage.jobRefNoField));

		String jobRefNo = alljobspage.jobRefNoField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Job Ref No captured → " + jobRefNo);

		Thread.sleep(1000);
		// --------------------------------------------------
		// Read Account Ref
		// --------------------------------------------------
		wait.until(ExpectedConditions.visibilityOf(alljobspage.accountRefField));

		String accountRef = alljobspage.accountRefField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Account Ref captured → " + accountRef);

		Thread.sleep(1000);
		// --------------------------------------------------
		// Read Order Status (dropdown visible text)
		// --------------------------------------------------
		wait.until(ExpectedConditions.visibilityOf(alljobspage.orderStatusDropdown));

		Select orderStatusSelect = new Select(alljobspage.orderStatusDropdown);
		String orderStatus = orderStatusSelect.getFirstSelectedOption().getText().trim();

		testcase.log(Status.INFO, "Order Status selected → " + orderStatus);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.showMore));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.showMore)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.showMore)).click();
		}
		testcase.log(Status.INFO, "Clicked Show More under Price Details");

		wait.until(ExpectedConditions.visibilityOf(alljobspage.listNetPriceEle));
		String listNetPrice = alljobspage.listNetPriceEle.getAttribute("value").trim();

		wait.until(ExpectedConditions.visibilityOf(alljobspage.grossPriceEle));
		String grossPrice = alljobspage.grossPriceEle.getAttribute("value").trim();

		testcase.log(Status.INFO, "List Net Price → " + listNetPrice);
		testcase.log(Status.INFO, "Gross Price → " + grossPrice);

		// --------------------------------------------------
		// Store ALL values in AllJobs.properties (WRITE ONCE)
		// --------------------------------------------------
		File allJobsFile = new File("src/main/resources/AllJobs.properties");
		Properties allJobsProps = new Properties();

		if (allJobsFile.exists()) {
			FileInputStream fis = new FileInputStream(allJobsFile);
			allJobsProps.load(fis);
			fis.close();
		}

		allJobsProps.setProperty("jobstatus", jobStatus);
		allJobsProps.setProperty("jobRefNo", jobRefNo);
		allJobsProps.setProperty("accountRef", accountRef);
		allJobsProps.setProperty("orderstatus", orderStatus);
		allJobsProps.setProperty("listnetprice", listNetPrice);
		allJobsProps.setProperty("grossprice", grossPrice);

		FileOutputStream fos = new FileOutputStream(allJobsFile);
		allJobsProps.store(fos, "Stored Job & Price Details after Job Creation");
		fos.close();

		testcase.log(Status.PASS,
				"All job & price details stored successfully → " + "JobStatus=" + jobStatus + ", JobRefNo=" + jobRefNo
						+ ", AccountRef=" + accountRef + ", OrderStatus=" + orderStatus + ", ListNetPrice="
						+ listNetPrice + ", GrossPrice=" + grossPrice);

	}

	public static void contact_Info_Section() throws InterruptedException, IOException {

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.contactInfoField));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.contactInfoField)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.contactInfoField).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// ========= LOAD PROPERTIES FILE =========
		Properties prop = new Properties();
		File file = new File("src/main/resources/AllJobs.properties");

		if (file.exists()) {
			FileInputStream fis = new FileInputStream(file);
			prop.load(fis);
			fis.close();
		}

		// ========= READ VALUES FROM UI =========

		String firstNameSalutationValue = alljobspage.firstnamesalutation.getText();
		String firstNameValue = alljobspage.firstnameValue.getAttribute("value");

		String lastnameval = alljobspage.lastnameValue.getAttribute("value");
		Select accountTypeSelect = new Select(alljobspage.accountType);
		String accountTypeValue = accountTypeSelect.getFirstSelectedOption().getText();

		String mobileNoValue = alljobspage.mobileno.getAttribute("value");
		String companyNameValue = alljobspage.companyName.getAttribute("value");

		Select organizationSelect = new Select(alljobspage.organizationName);
		String organizationValue = organizationSelect.getFirstSelectedOption().getText();

		String address1Value = alljobspage.address1.getAttribute("value");
		String address2Value = alljobspage.address2.getAttribute("value");
		String emailValue = alljobspage.email.getAttribute("value");

		Select accountManagerSelect = new Select(alljobspage.accountManager);
		String accountManagerValue = accountManagerSelect.getFirstSelectedOption().getText();

		// ========= STORE VALUES =========

		prop.setProperty("firstNameSalutation", firstNameSalutationValue);
		prop.setProperty("lastName", lastnameval);
		prop.setProperty("firstName", firstNameValue);
		prop.setProperty("accountType", accountTypeValue);
		prop.setProperty("mobileNo", mobileNoValue);
		prop.setProperty("companyName", companyNameValue);
		prop.setProperty("organizationName", organizationValue);
		prop.setProperty("address1", address1Value);
		prop.setProperty("address2", address2Value);
		prop.setProperty("email", emailValue);
		prop.setProperty("accountManager", accountManagerValue);

		FileOutputStream fos = new FileOutputStream(file);
		prop.store(fos, "Stored Contact Info Section Details");
		fos.close();

		Thread.sleep(2000);

		try {
			alljobspage.contactInfoField.click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.contactInfoField)).click();
		}

	}

	public static void alljobspage() throws InterruptedException {
		testcase = extents.createTest("Navigate to All Jobs Page and Perform Job Actions");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.alljobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.alljobs)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.alljobs).pause(Duration.ofMillis(500)).click().build().perform();

		}

		testcase.log(Status.PASS, "Clicked on All Jobs successfully");

		Thread.sleep(2000);

		// Store tab names without duplicates
		Set<String> allTabNames = new LinkedHashSet<>();

		// Number of forward moves (adjust if needed)
		for (int i = 0; i < 10; i++) {

			// Get visible tab names
			List<WebElement> tabLabels = driver
					.findElements(By.xpath("//div[@role='tab']//div[contains(@class,'mat-tab-label-content')]"));

			for (WebElement tabLabel : tabLabels) {
				String tabName = tabLabel.getText().trim();
				if (!tabName.isEmpty()) {
					allTabNames.add(tabName);
				}
			}

			// ✅ Handle optional forward arrow (NO WAIT, NO EXCEPTION)
			List<WebElement> arrows = driver
					.findElements(By.xpath("(//div[contains(@class,'mat-tab-header-pagination-after')])[1]"));

			if (!arrows.isEmpty() && arrows.get(0).isDisplayed()) {
				try {
					arrows.get(0).click();
					Thread.sleep(800);
				} catch (Exception ignored) {

				}
			} else {
				break;
			}

//			try {
//			wait.until(ExpectedConditions.visibilityOf(alljobspage.forwardarrow));
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.forwardarrow)).click();
//			Thread.sleep(800);
//			} catch (Exception e) {
//				testcase.log(Status.INFO, "Forward arrow not available, skipping...");
//			}

		}

		// Print all tab names
		testcase.log(Status.INFO, "---- Available Tabs ----");
		for (String tab : allTabNames) {
			System.out.println(tab);
			testcase.log(Status.INFO, "Tabs available are:" + tab);
		}

		Thread.sleep(2000);
		driver.navigate().refresh();

	}

	public static void copyCustomerandProduct() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "----Perform three dot functions from all jobs page----");
		testcase.log(Status.INFO, "----Copy customer and product is in progress----");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.alljobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.alljobs)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.alljobs)).click();
		}

		testcase.log(Status.PASS, "Clicked on All Jobs successfully");

		Thread.sleep(2000);
		// Wait until Default View becomes visible
		wait.until(ExpectedConditions.visibilityOf(alljobspage.dbname));

		try {
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String jobRefNo = props.getProperty("jobRefNo");
		String propListNetPrice = props.getProperty("listnetprice").trim();
		String propGrossPrice = props.getProperty("grossprice").trim();

		testcase.log(Status.INFO, "Job Ref No from properties → " + jobRefNo);
		testcase.log(Status.INFO, "Property List Net Price → " + propListNetPrice);
		testcase.log(Status.INFO, "Property Gross Price → " + propGrossPrice);
		
		
		By jobRefFilterBy = By.xpath("(//input[@aria-label='Job Ref No Filter Input'])[2]");

		By horizontalScrollerBy = By.xpath(
		        "//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		Thread.sleep(2000);

		
		List<WebElement> list = driver.findElements(jobRefFilterBy);

		WebElement jobRefFilter;

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

		    jobRefFilter = list.get(0);
		    testcase.log(Status.INFO, "Job Ref filter visible without scrolling");

		} else {

		    testcase.log(Status.INFO, "Job Ref filter not visible — performing horizontal scroll");

		    WebElement horizontalScroller = wait
		            .until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		    boolean found = false;

		   
		    for (int i = 0; i < 12; i++) {

		        List<WebElement> elements = driver.findElements(jobRefFilterBy);

		        if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

		            jobRefFilter = elements.get(0);
		            testcase.log(Status.PASS, "Job Ref filter found after scrolling");
		            found = true;
		            break;
		        }
		        ((JavascriptExecutor) driver)
		                .executeScript("arguments[0].scrollLeft += 250;", horizontalScroller);
		        Thread.sleep(400);
		    }

		    if (!found) {
		        testcase.log(Status.FAIL, "❌ Job Ref filter not found even after scrolling");
		    }

		    jobRefFilter = wait.until(ExpectedConditions.visibilityOfElementLocated(jobRefFilterBy));
		}

		Thread.sleep(2000);
			
		try {
		    wait.until(ExpectedConditions.elementToBeClickable(jobRefFilter)).click();
		} catch (Exception e) {
		    Thread.sleep(800);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", jobRefFilter);
		}

		jobRefFilter.clear();
		jobRefFilter.sendKeys(jobRefNo);

		testcase.log(Status.INFO, "Filtered grid using Job Ref No → " + jobRefNo);
		
//		wait.until(ExpectedConditions.visibilityOf(alljobspage.jobRefFilter));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.jobRefFilter)).click();
//		} catch (Exception e) {
//			Thread.sleep(1500);
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.jobRefFilter)).click();
//		}
//		alljobspage.jobRefFilter.clear();
//		alljobspage.jobRefFilter.sendKeys(jobRefNo);
//
//		testcase.log(Status.INFO, "Filtered grid using Job Ref No → " + jobRefNo);

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickThreeDot));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		}

		testcase.log(Status.INFO, "Clicked three dot button successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickCopyjobbtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCopyjobbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCopyjobbtn)).click();
		}

		testcase.log(Status.INFO, "Clicked copy job button from three dot");

		wait.until(ExpectedConditions.visibilityOf(alljobspage.copyPopup));

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickOkbtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOkbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOkbtn)).click();
		}

		testcase.log(Status.INFO, "Clicked ok button for copy customer and product");

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.save));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.save)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.save)).click();
		}
		testcase.log(Status.PASS, "Save button clicked successfully");

		Thread.sleep(2000);

		Properties loginProps = new Properties();
		FileInputStream lp = new FileInputStream("src/main/resources/Login.properties");
		loginProps.load(lp);
		lp.close();

		// -------------------------------------------------
		// Get both product names from properties
		// -------------------------------------------------
		String liveProduct = loginProps.getProperty("LIVE_PRODUCTNAME").trim();
		String testProduct = loginProps.getProperty("TEST_PRODUCTNAME").trim();

		testcase.log(Status.INFO, "Expected LIVE Product → " + liveProduct);
		testcase.log(Status.INFO, "Expected TEST Product → " + testProduct);

		// -------------------------------------------------
		// Get UI product name
		// -------------------------------------------------
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.productElement));

		String actualProduct = alljobspage.productElement.getText().trim();

		testcase.log(Status.INFO, "Product Name from UI → " + actualProduct);

		// -------------------------------------------------
		// Validate against both environments
		// -------------------------------------------------
		if (actualProduct.equalsIgnoreCase(liveProduct) || actualProduct.equalsIgnoreCase(testProduct)) {

			testcase.log(Status.PASS, "Product name matched → UI: " + actualProduct + " | Expected: " + liveProduct
					+ " or " + testProduct);

		} else {

			testcase.log(Status.FAIL, "Product name mismatch → UI: " + actualProduct + " | Expected: " + liveProduct
					+ " or " + testProduct);
		}

//
//		String expectedProduct = loginProps.getProperty("LIVE_PRODUCTNAME").trim();
//
//		testcase.log(Status.INFO, "Expected Product from Login.properties → " + expectedProduct);
//
//		Thread.sleep(2000);
//
//		WebElement productElement = wait.until(
//				ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@col-id='productname']//span/a)[1]")));
//
//		String actualProduct = productElement.getText().trim();
//		testcase.log(Status.INFO, "Product Name from UI → " + actualProduct);
//
//		if (actualProduct.equalsIgnoreCase(expectedProduct)) {
//			testcase.log(Status.PASS,
//					"Product name matched → UI: " + actualProduct + " | Expected: " + expectedProduct);
//
//		} else {
//			testcase.log(Status.FAIL,
//					"Product name mismatch → UI: " + actualProduct + " | Expected: " + expectedProduct);
//		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.showMore));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.showMore)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.showMore)).click();
		}
		testcase.log(Status.INFO, "Clicked Show More under Price Details");

		Thread.sleep(2000);
		// --------------------------------------------------
		// Price Validation (UI vs Properties)
		// --------------------------------------------------
		wait.until(ExpectedConditions.visibilityOf(alljobspage.listNetPriceEle));
		String uiListNetPrice = alljobspage.listNetPriceEle.getAttribute("value").trim();

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.grossPriceEle));
		String uiGrossPrice = alljobspage.grossPriceEle.getAttribute("value").trim();

		testcase.log(Status.INFO, "UI List Net Price → " + uiListNetPrice);
		testcase.log(Status.INFO, "UI Gross Price → " + uiGrossPrice);

		if (uiListNetPrice.equals(propListNetPrice)) {
			testcase.log(Status.PASS,
					"List Net Price matched → UI: " + uiListNetPrice + " | Property: " + propListNetPrice);
		} else {
			testcase.log(Status.FAIL,
					"List Net Price mismatch → UI: " + uiListNetPrice + " | Property: " + propListNetPrice);
		}

		if (uiGrossPrice.equals(propGrossPrice)) {
			testcase.log(Status.PASS, "Gross Price matched → UI: " + uiGrossPrice + " | Property: " + propGrossPrice);
		} else {
			testcase.log(Status.FAIL, "Gross Price mismatch → UI: " + uiGrossPrice + " | Property: " + propGrossPrice);
		}

	}

	public static void copyProduct() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "-------Performed copy product from All Jobs page-----");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickThreeDot));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		}
		testcase.log(Status.INFO, "Clicked three dot button successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickCopyjobbtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCopyjobbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCopyjobbtn)).click();
		}

		testcase.log(Status.INFO, "Clicked copy job button from three dot");

		wait.until(ExpectedConditions.visibilityOf(alljobspage.copyPopup));

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.copyradiobtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.copyradiobtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.copyradiobtn)).click();
		}
		testcase.log(Status.INFO, "Clicked copy product only radio button");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickOkbtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOkbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOkbtn)).click();
		}
		testcase.log(Status.INFO, "Confirmed the 'Copy Product Only' popup by clicking OK");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.contactInfoField));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.contactInfoField)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.contactInfoField)).click();
		}

		Thread.sleep(2000);

		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String lastName = props.getProperty("lastName") + "new";
		String firstName = props.getProperty("firstName") + "new";
		String companyName = props.getProperty("companyName") + "new";
		String accountMgr = props.getProperty("accountManager");

		testcase.log(Status.INFO, "Entering updated values with 'new' suffix");

		WebElement lastNameField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='Last Name']")));
		lastNameField.clear();
		lastNameField.sendKeys(lastName);

		WebElement firstNameField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='First Name']")));
		firstNameField.clear();
		firstNameField.sendKeys(firstName);

		WebElement companyField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='Company Name']")));
		companyField.clear();
		companyField.sendKeys(companyName);

		Thread.sleep(2000);
		WebElement accMgrSelect = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='account_manager']")));

		Select select = new Select(accMgrSelect);
		try {
			select.selectByVisibleText(accountMgr);
		} catch (Exception e) {
			testcase.log(Status.WARNING, "Account Manager option not found: " + accountMgr);
		}

		props.setProperty("copyLastname", lastName);
		props.setProperty("copyFirstname", firstName);
		props.setProperty("copyCompanyname", companyName);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.contactInfoField));
		try {
			alljobspage.contactInfoField.click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.contactInfoField)).click();
		}

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.save));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.save)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.save)).click();
		}
		testcase.log(Status.PASS, "Save button clicked successfully");

		Thread.sleep(2000);

		Properties loginProps = new Properties();
		FileInputStream lp = new FileInputStream("src/main/resources/Login.properties");
		loginProps.load(lp);
		lp.close();

		// -------------------------------------------------
		// Get both product names from properties
		// -------------------------------------------------
		String liveProduct = loginProps.getProperty("LIVE_PRODUCTNAME").trim();
		String testProduct = loginProps.getProperty("TEST_PRODUCTNAME").trim();

		testcase.log(Status.INFO, "Expected LIVE Product → " + liveProduct);
		testcase.log(Status.INFO, "Expected TEST Product → " + testProduct);

		// -------------------------------------------------
		// Get UI product name
		// -------------------------------------------------
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.productElement));

		String actualProduct = alljobspage.productElement.getText().trim();

		testcase.log(Status.INFO, "Product Name from UI → " + actualProduct);

		// -------------------------------------------------
		// Validate against both environments
		// -------------------------------------------------
		if (actualProduct.equalsIgnoreCase(liveProduct) || actualProduct.equalsIgnoreCase(testProduct)) {

			testcase.log(Status.PASS, "Product name matched → UI: " + actualProduct + " | Expected: " + liveProduct
					+ " or " + testProduct);

		} else {

			testcase.log(Status.FAIL, "Product name mismatch → UI: " + actualProduct + " | Expected: " + liveProduct
					+ " or " + testProduct);
		}

		Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.showMore));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.showMore)).click();
		}
		catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.showMore)).click();
		}

		testcase.log(Status.INFO, "Clicked Show More under Price Details");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.listNetPriceEle));

		double listNetPrice = Double.parseDouble(alljobspage.listNetPriceEle.getAttribute("value").trim());

		// -------------------------------------------------
		// Capture Delivery Charge
		// -------------------------------------------------
		wait.until(ExpectedConditions.visibilityOf(alljobspage.deliveryChargeElement));

		double deliveryCharge = Double.parseDouble(alljobspage.deliveryChargeElement.getAttribute("value").trim());

		// -------------------------------------------------
		// Calculate Expected Net Price
		// -------------------------------------------------
		double expectedNetPrice = listNetPrice + deliveryCharge;

		// round to 2 decimal places
		expectedNetPrice = Math.round(expectedNetPrice * 100.0) / 100.0;

		// -------------------------------------------------
		// Capture UI Net Price
		// -------------------------------------------------
		wait.until(ExpectedConditions.visibilityOf(alljobspage.netPriceElement));

		double uiNetPrice = Double.parseDouble(alljobspage.netPriceElement.getAttribute("value").trim());

		testcase.log(Status.INFO, "List Net Price → " + listNetPrice);
		testcase.log(Status.INFO, "Delivery Charge → " + deliveryCharge);
		testcase.log(Status.INFO, "Expected Net Price → " + expectedNetPrice);
		testcase.log(Status.INFO, "UI Net Price → " + uiNetPrice);

		Thread.sleep(2000);
		Properties priceProps = new Properties();
		FileInputStream pfis = new FileInputStream("src/main/resources/Price_calcualtion/Orderitemprice.properties");
		priceProps.load(pfis);
		pfis.close();

		String gstPercentStr = priceProps.getProperty("GSTpercentage").trim();
		gstPercentStr = gstPercentStr.replace("%", ""); // "20.000"
		double gstPercentage = Double.parseDouble(gstPercentStr); // 20.0

		double calculatedGrossPrice = uiNetPrice + (uiNetPrice * gstPercentage / 100);

		double roundedCalculatedGross = Math.round(calculatedGrossPrice * 100.0) / 100.0;

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.grossPriceEle));
		double uiGrossPrice = Double.parseDouble(alljobspage.grossPriceEle.getAttribute("value").trim());

		testcase.log(Status.INFO, "UI Net Price → " + uiNetPrice);
		testcase.log(Status.INFO, "GST Percentage → " + gstPercentage + "%");
		testcase.log(Status.INFO, "Expected Gross Price after GST → " + roundedCalculatedGross);
		testcase.log(Status.INFO, "UI Gross Price → " + uiGrossPrice);
//
//		if (uiGrossPrice == roundedCalculatedGross) {
//			testcase.log(Status.PASS, "Gross Price matched after GST calculation → UI: " + uiGrossPrice
//					+ " | Expected: " + roundedCalculatedGross);
//		} else {
//			testcase.log(Status.FAIL, "Gross Price mismatch after GST calculation → UI: " + uiGrossPrice
//					+ " | Expected: " + roundedCalculatedGross);
//		}
		
		
		double difference = Math.abs(uiGrossPrice - roundedCalculatedGross);

		if (difference < 0.05) {   // tolerance of 5 paisa
		    testcase.log(Status.PASS,
		        "Gross Price matched after GST calculation → UI: " + uiGrossPrice +
		        " | Expected: " + roundedCalculatedGross);
		} else {
		    testcase.log(Status.FAIL,
		        "Gross Price mismatch after GST calculation → UI: " + uiGrossPrice +
		        " | Expected: " + roundedCalculatedGross);
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.accountRefField));
		wait.until(driver -> !alljobspage.accountRefField.getAttribute("value").trim().isEmpty());
		String accountRef = alljobspage.accountRefField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Captured Account Ref from UI → " + accountRef);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.jobRefNoField));

		wait.until(driver -> !alljobspage.jobRefNoField.getAttribute("value").trim().isEmpty());

		String jobRefNo = alljobspage.jobRefNoField.getAttribute("value").trim();

		testcase.log(Status.INFO, "Captured Job Ref No from UI → " + jobRefNo);

		props.setProperty("accountRef", accountRef);
		props.setProperty("jobRefNo", jobRefNo);

		FileOutputStream out = new FileOutputStream("src/main/resources/AllJobs.properties");
		props.store(out, "Stored copy job details with 'new' suffix");
		out.close();

		testcase.log(Status.PASS, "Stored copy values → Lastname: " + lastName + ", Firstname: " + firstName
				+ ", Company: " + companyName + ", AccountManager: " + accountMgr);

	}

	public static String captureAndStoreJobRefNo() throws IOException, InterruptedException {

		testcase.log(Status.INFO, "----Capture job reference number-----");
		Thread.sleep(2000);
		// 1️⃣ Locate Job Ref No field
		wait.until(ExpectedConditions.visibilityOf(alljobspage.jobRefNoField));

		// 2️⃣ Wait until value is populated
		wait.until(driver -> !alljobspage.jobRefNoField.getAttribute("value").trim().isEmpty());

		// 3️⃣ Read Job Ref No
		String jobRefNo = alljobspage.jobRefNoField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Captured Job Ref No from UI → " + jobRefNo);

		// 4️⃣ Load existing AllJobs.properties
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		// 5️⃣ Update jobRefNo
		props.setProperty("jobRefNo", jobRefNo);

		// 6️⃣ Store back safely (NO try-with-resources)
		FileOutputStream fos = new FileOutputStream("src/main/resources/AllJobs.properties");
		props.store(fos, "Updated Job Ref No");
		fos.flush();
		fos.close();

		testcase.log(Status.PASS, "Job Ref No stored in AllJobs.properties → " + jobRefNo);

		return jobRefNo;
	}

	public static void deletejob() throws InterruptedException {

		Thread.sleep(2000);
		testcase.log(Status.INFO, "-----Initiated delete job flow from All Jobs page-----");

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickThreeDot));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		}

		testcase.log(Status.INFO, "Clicked three-dot menu to delete the job");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.deletebutton));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickdeletebtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickdeletebtn)).click();
		}

		testcase.log(Status.INFO, "Clicked the Delete button on the All Jobs page");

		wait.until(ExpectedConditions.visibilityOf(alljobspage.deletepopup));

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.deleteokbtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.deleteokbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.deleteokbtn)).click();
		}

		testcase.log(Status.INFO, "Clicked the OK button to delete the job");

	}

	public static void viewJobs() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "------View jobs from AllJobs page-----");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.alljobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.alljobs)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.alljobs).pause(Duration.ofMillis(500)).click().build().perform();

		}

		testcase.log(Status.PASS, "Clicked on All Jobs successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.dbname));

		try {
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.PASS, "Clicked 'Default View'");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//mat-tab-header")));

		// -------------------------------------------------
		// 1️⃣ Read Account Ref from AllJobs.properties
		// -------------------------------------------------
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String accountRef = props.getProperty("accountRef");
		testcase.log(Status.INFO, "Account Ref from properties → " + accountRef);

		// XPaths
		By accountRefFilterInputBy = By.xpath("//*[@aria-label='Account Ref Filter Input']");

		By horizontalScrollerBy = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		// -------------------------------------------------
		// 2️⃣ Try to locate filter input directly
		// -------------------------------------------------
		List<WebElement> list = driver.findElements(accountRefFilterInputBy);

		WebElement accountRefFilterInput;

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

			accountRefFilterInput = list.get(0);
			testcase.log(Status.INFO, "Account Ref filter input is visible without scrolling");

		} else {

			testcase.log(Status.INFO, "Account Ref filter not visible — performing horizontal scroll");

			// -------------------------------------------------
			// 3️⃣ Scroll horizontally using JS
			// -------------------------------------------------
			WebElement horizontalScroller = wait
					.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;",
					horizontalScroller);

			// -------------------------------------------------
			// 4️⃣ Find filter again after scroll
			// -------------------------------------------------
			accountRefFilterInput = wait.until(ExpectedConditions.visibilityOfElementLocated(accountRefFilterInputBy));
		}

	
		accountRefFilterInput.click();
		accountRefFilterInput.clear();
		accountRefFilterInput.sendKeys(accountRef);

		testcase.log(Status.INFO, "Filtered jobs using Account Ref → " + accountRef);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickThreeDot));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		}

		testcase.log(Status.INFO, "Clicked three dot button successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.viewjobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.viewjobs)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.viewjobs)).click();
		}

		testcase.log(Status.INFO, "Clicked view jobs from three dot menu");

	}

	public static void addCustomer() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "-----Clicked Add Customer option from the three-dot menu on the All Jobs page-----");

		Thread.sleep(2000);

		// --------------------------------------------------
		// 1️⃣ Read accountRef from AllJobs.properties
		// --------------------------------------------------
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String accountRef = props.getProperty("accountRef");
		testcase.log(Status.INFO, "Account Ref from properties → " + accountRef);

		// Locators
		By accountRefFilterInputBy = By.xpath("//*[@aria-label='Account Ref Filter Input']");

		By horizontalScrollerBy = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		Thread.sleep(2000);
		// --------------------------------------------------
		// 2️⃣ Try to find Account Ref field normally
		// --------------------------------------------------
		List<WebElement> list = driver.findElements(accountRefFilterInputBy);

		WebElement accountRefFilterInput;

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

			accountRefFilterInput = list.get(0);
			testcase.log(Status.INFO, "Account Ref filter input visible without scrolling");

		} else {

			testcase.log(Status.INFO, "Account Ref filter not visible — performing horizontal scroll");

			WebElement horizontalScroller = wait
					.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;",
					horizontalScroller);

			// Find again after scroll
			accountRefFilterInput = wait.until(ExpectedConditions.visibilityOfElementLocated(accountRefFilterInputBy));
		}

		try {
			wait.until(ExpectedConditions.elementToBeClickable(accountRefFilterInput)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(accountRefFilterInput)).click();
		}
		Thread.sleep(1000);
		accountRefFilterInput.clear();
		accountRefFilterInput.sendKeys(accountRef);

		testcase.log(Status.PASS, "Filtered grid using Account Ref → " + accountRef);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickThreeDot));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		}

		testcase.log(Status.INFO, "Clicked three dot button successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickCustomer));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCustomer)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCustomer)).click();
		}

		testcase.log(Status.INFO, "Clicked customer from three dot menu");

		
		Thread.sleep(2000);
		
		WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@title='Account']//p[text()='Account']")));
		
		try {
			wait.until(ExpectedConditions.elementToBeClickable(account)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(account)).click();
		}

		Thread.sleep(2000);
		testcase.log(Status.INFO, "Validating customer fields with AllJobs.properties");

		// Read property values
		String propAccountType = props.getProperty("accountType");
		String propAccountRef = props.getProperty("accountRef");
		String propOrgName = props.getProperty("organizationName");
		String propCompanyName = props.getProperty("companyName");

		// Get UI values
		String uiAccountType = new Select(wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//select[@id='account_type'])[1]"))))
				.getFirstSelectedOption().getText().trim();

		String uiAccountRef = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@placeholder='Account Ref'])[1]")))
				.getAttribute("value").trim();

		String uiOrgName = new Select(wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='organisation_name'])[1]"))))
				.getFirstSelectedOption().getText().trim();

		String uiCompanyName = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@id='Company Name'])[1]")))
				.getAttribute("value").trim();

		// ----------- Compare & Log -----------

		if (uiAccountType.equals(propAccountType))
			testcase.log(Status.PASS, "Account Type matched → " + uiAccountType);
		else
			testcase.log(Status.FAIL, "Account Type mismatch → UI: " + uiAccountType + " | Prop: " + propAccountType);

		if (uiAccountRef.equals(propAccountRef))
			testcase.log(Status.PASS, "Account Ref matched → " + uiAccountRef);
		else
			testcase.log(Status.FAIL, "Account Ref mismatch → UI: " + uiAccountRef + " | Prop: " + propAccountRef);

		if (uiOrgName.equals(propOrgName))
			testcase.log(Status.PASS, "Organization Name matched → " + uiOrgName);
		else
			testcase.log(Status.FAIL, "Organization Name mismatch → UI: " + uiOrgName + " | Prop: " + propOrgName);

		if (uiCompanyName.equals(propCompanyName))
			testcase.log(Status.PASS, "Company Name matched → " + uiCompanyName);
		else
			testcase.log(Status.FAIL, "Company Name mismatch → UI: " + uiCompanyName + " | Prop: " + propCompanyName);

		testcase.log(Status.INFO, "Customer field validation completed");

		Thread.sleep(2000);

		WebElement accountrel = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Accounts related to']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(accountrel)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(accountrel).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Clicked account related tab from the accounts section");
	}

	public static void addTask() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Performing 'Add Task' option from the three-dot menu on the All Jobs page");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.alljobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.alljobs)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.alljobs).pause(Duration.ofMillis(500)).click().build().perform();

		}

		testcase.log(Status.PASS, "Clicked on All Jobs successfully");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.dbname));

		try {
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked default view successfully");

		Thread.sleep(2000);

		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String jobRefNo = props.getProperty("jobRefNo");
		testcase.log(Status.INFO, "Job Ref No from properties → " + jobRefNo);

		By jobRefFilterBy = By.xpath("(//*[@aria-label='Job Ref No Filter Input'])[2]");

		By horizontalScrollerBy = By.xpath(
		        "//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		// --------------------------------------------------
		// 🔥 Find Job Ref filter with scroll
		// --------------------------------------------------
		WebElement jobRefFilter = null;

		List<WebElement> list = driver.findElements(jobRefFilterBy);

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

		    jobRefFilter = list.get(0);
		    testcase.log(Status.INFO, "Job Ref filter visible without scrolling");

		} else {

		    testcase.log(Status.INFO, "Job Ref filter not visible — performing horizontal scroll");

		    WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		    boolean found = false;

		    for (int i = 0; i < 12; i++) {

		        List<WebElement> elements = driver.findElements(jobRefFilterBy);

		        if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

		            jobRefFilter = elements.get(0);
		            testcase.log(Status.PASS, "Job Ref filter found after scrolling");
		            found = true;
		            break;
		        }

		        ((JavascriptExecutor) driver)
		                .executeScript("arguments[0].scrollLeft += 250;", scroller);

		        Thread.sleep(400);
		    }

		    if (!found) {
		       testcase.log(Status.FAIL, "❌ Job Ref filter not found even after scrolling");
		    }
		}

	
		try {
		    wait.until(ExpectedConditions.elementToBeClickable(jobRefFilter)).click();
		} catch (Exception e) {
		    Thread.sleep(800);
		    wait.until(ExpectedConditions.elementToBeClickable(jobRefFilter)).click();
		}

		jobRefFilter.clear();
		jobRefFilter.sendKeys(jobRefNo);

		testcase.log(Status.PASS, "Filtered grid using Job Ref No → " + jobRefNo);
		
//		wait.until(ExpectedConditions.visibilityOf(alljobspage.jobRefFilter));
//
//		Thread.sleep(2000);
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.jobRefFilter)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.jobRefFilter)).click();
//		}
//
//		alljobspage.jobRefFilter.clear();
//		alljobspage.jobRefFilter.sendKeys(jobRefNo);

		testcase.log(Status.PASS, "Filtered grid using Job Ref No → " + jobRefNo);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickThreeDot));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		}

		testcase.log(Status.INFO, "Clicked three dot button successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.addTaskOption));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addTaskOption)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addTaskOption)).click();
		}

		testcase.log(Status.INFO, "Clicked add task option from three dot menu");

		Thread.sleep(2000);
		Add_task.add_task();

		Thread.sleep(2000);
		List<WebElement> jobRefSpans = driver
				.findElements(By.xpath("//div[@role='gridcell' and @col-id='Job Ref No']//span"));
		boolean clicked = false;

		for (WebElement span : jobRefSpans) {
			String text = span.getText().trim();
			if (text.equalsIgnoreCase(jobRefNo)) {
				js.executeScript("arguments[0].scrollIntoView({block: 'center'});", span);
				wait.until(ExpectedConditions.elementToBeClickable(span));
				actions.moveToElement(span).click().build().perform();
				testcase.log(Status.PASS, "Clicked job reference span: " + jobRefNo);
				System.out.println("✅ Clicked job reference span: " + jobRefNo);
				clicked = true;
				break;
			}
		}

		if (!clicked) {
			testcase.log(Status.FAIL, "Job reference '" + jobRefNo + "' not found in visible spans");
			System.out.println("❌ Job reference '" + jobRefNo + "' not found");
		}

		Thread.sleep(3000);
		// switched to new tab
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));

		testcase.log(Status.PASS, "switched to the new tab from all jobs");

		Thread.sleep(2000);
		PageFactory.initElements(driver, Add_job_pageobject.class);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.task));
			Add_job_pageobject.task.click();
		} catch (Exception e) {
			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.task));
			Add_job_pageobject.task.click();
		}
		testcase.log(Status.INFO, "Clicked the Tasks tab");

		Thread.sleep(4000);
		try {
			if (Add_job_pageobject.tasklist1.isDisplayed()) {
				testcase.log(Status.PASS, "Created task is displayed correctly");
			} else {
				testcase.log(Status.FAIL, "Created task is not displayed correctly");
			}
		} catch (Exception e) {
			Thread.sleep(2000);
			if (Add_job_pageobject.tasklist1.isDisplayed()) {
				testcase.log(Status.PASS, "Created task is displayed correctly");
			} else {
				testcase.log(Status.FAIL, "Created task is not displayed correctly");
			}
		}

	}

	public static void addEvent() throws Throwable {

		testcase.log(Status.INFO, "Adding event from all jobs page");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.alljobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.alljobs)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.alljobs).pause(Duration.ofMillis(500)).click().build().perform();

		}
		testcase.log(Status.PASS, "Clicked on All Jobs successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.dbname));

		try {
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.PASS, "Clicked 'Default View'");

		Thread.sleep(2000);
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String jobRefNo = props.getProperty("jobRefNo");
		
		By jobRefFilterBy = By.xpath("(//*[@aria-label='Job Ref No Filter Input'])[2]");

		By horizontalScrollerBy = By.xpath(
		        "//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		// --------------------------------------------------
		// 🔥 Find Job Ref filter with scroll
		// --------------------------------------------------
		WebElement jobRefFilter = null;

		List<WebElement> list = driver.findElements(jobRefFilterBy);

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

		    jobRefFilter = list.get(0);
		    testcase.log(Status.INFO, "Job Ref filter visible without scrolling");

		} else {

		    testcase.log(Status.INFO, "Job Ref filter not visible — performing horizontal scroll");

		    WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		    boolean found = false;

		    for (int i = 0; i < 12; i++) {

		        List<WebElement> elements = driver.findElements(jobRefFilterBy);

		        if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

		            jobRefFilter = elements.get(0);
		            testcase.log(Status.PASS, "Job Ref filter found after scrolling");
		            found = true;
		            break;
		        }

		        ((JavascriptExecutor) driver)
		                .executeScript("arguments[0].scrollLeft += 250;", scroller);

		        Thread.sleep(400);
		    }

		    if (!found) {
		        testcase.log(Status.FAIL, "❌ Job Ref filter not found even after scrolling");
		    }
		}

		// --------------------------------------------------
		// 🔥 Click + Enter value
		// --------------------------------------------------
		try {
		    wait.until(ExpectedConditions.elementToBeClickable(jobRefFilter)).click();
		} catch (Exception e) {
		    Thread.sleep(800);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", jobRefFilter);
		}

		jobRefFilter.clear();
		jobRefFilter.sendKeys(jobRefNo);

		testcase.log(Status.PASS, "Filtered grid using Job Ref No → " + jobRefNo);

//		wait.until(ExpectedConditions.visibilityOf(alljobspage.jobRefFilter));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.jobRefFilter)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.jobRefFilter)).click();
//		}
//
//		alljobspage.jobRefFilter.clear();
//		alljobspage.jobRefFilter.sendKeys(jobRefNo);

		testcase.log(Status.PASS, "Filtered grid using Job Ref No → " + jobRefNo);

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickThreeDot));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		}

		testcase.log(Status.INFO, "Clicked three dot button successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.addEvent));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addEvent)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addEvent)).click();
		}
		testcase.log(Status.INFO, "Clicked add even button from all jobs page successfully");

		New_Appointment_Page.Appintment_allocations();
		New_Appointment_Page.Date_picker_method();
		New_Appointment_Page.Alert_Popup();

		Thread.sleep(2000);
		List<WebElement> jobRefSpans = driver
				.findElements(By.xpath("//div[@role='gridcell' and @col-id='Job Ref No']//span"));
		boolean clicked = false;

		for (WebElement span : jobRefSpans) {
			String text = span.getText().trim();
			if (text.equalsIgnoreCase(jobRefNo)) {
				js.executeScript("arguments[0].scrollIntoView({block: 'center'});", span);
				wait.until(ExpectedConditions.elementToBeClickable(span));
				actions.moveToElement(span).click().build().perform();
				testcase.log(Status.PASS, "Clicked job reference : " + jobRefNo);
				clicked = true;
				break;
			}
		}

		if (!clicked) {
			testcase.log(Status.FAIL, "Job reference '" + jobRefNo + "' not found in visible spans");
			System.out.println("❌ Job reference '" + jobRefNo + "' not found");
		}

		Thread.sleep(3000);
		// switched to new tab
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));
		testcase.log(Status.PASS, "switched to the new tab from all jobs");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.appointmentTab));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.appointmentTab)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.appointmentTab)).click();
		}
		testcase.log(Status.INFO, "Clicked the 'Appointments' tab on the Job Form page");

		Thread.sleep(2000);

		try {
			if (alljobspage.appointmentList.isDisplayed()) {
				testcase.log(Status.PASS, "Added events are displayed successfully on the Job Form page");
			} else {
				testcase.log(Status.FAIL, "Added events are NOT displayed on the Job Form page");
			}

		} catch (Exception e) {

			Thread.sleep(2000);

			if (alljobspage.appointmentList.isDisplayed()) {
				testcase.log(Status.PASS, "Added events are displayed successfully on the Job Form page");
			} else {
				testcase.log(Status.FAIL, "Added events are NOT displayed on the Job Form page");
			}
		}

	}

	public static void createJob(ITestContext context) throws Exception {
		testcase.log(Status.INFO, "----Initiated Create Job from the All Jobs page----");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.alljobs));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.alljobs)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.alljobs).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.PASS, "Clicked on All Jobs successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.dbname));
		try {
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		}
		// --------------------------------------------------
		// Read Job Ref No from property file
		// --------------------------------------------------
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String jobRefNo = props.getProperty("jobRefNo").trim();
		testcase.log(Status.INFO, "Job Ref No from properties → " + jobRefNo);

		By jobRefFilterBy = By.xpath("(//*[@aria-label='Job Ref No Filter Input'])[2]");

		By horizontalScrollerBy = By.xpath(
		        "//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement jobRefFilter = null;

		List<WebElement> list = driver.findElements(jobRefFilterBy);

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

		    jobRefFilter = list.get(0);
		    testcase.log(Status.INFO, "Job Ref filter visible without scrolling");

		} else {

		    testcase.log(Status.INFO, "Job Ref filter not visible — performing horizontal scroll");

		    WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		    boolean found = false;

		    for (int i = 0; i < 12; i++) {

		        List<WebElement> elements = driver.findElements(jobRefFilterBy);

		        if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

		            jobRefFilter = elements.get(0);
		            testcase.log(Status.PASS, "Job Ref filter found after scrolling");
		            found = true;
		            break;
		        }

		        ((JavascriptExecutor) driver)
		                .executeScript("arguments[0].scrollLeft += 250;", scroller);

		        Thread.sleep(400);
		    }

		    if (!found) {
		        testcase.log(Status.FAIL, "❌ Job Ref filter not found even after scrolling");
		    }
		}


		try {
		    wait.until(ExpectedConditions.elementToBeClickable(jobRefFilter)).click();
		} catch (Exception e) {
		    Thread.sleep(800);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", jobRefFilter);
		}

		jobRefFilter.clear();
		jobRefFilter.sendKeys(jobRefNo);

		testcase.log(Status.PASS, "Filtered grid using Job Ref No → " + jobRefNo);
		
		
//		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.jobRefFilter));
//
//		alljobspage.jobRefFilter.clear();
//		alljobspage.jobRefFilter.sendKeys(jobRefNo);

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickThreeDot));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickThreeDot)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(alljobspage.clickThreeDot).pause(Duration.ofMillis(500))
					.click(alljobspage.clickThreeDot).build().perform();
		}
		testcase.log(Status.INFO, "Clicked three dot button successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.createjob));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createjob)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createjob)).click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.contactInfoField));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.contactInfoField)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.contactInfoField).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Ordering_page2_new.Blind_fabric(context);

		Ordering_page2_new.saveproductdetails();

	}

	public static void resetColumnSize() throws InterruptedException {

		testcase = extents.createTest("Validating column resize, reset size and manage columns");

		Thread.sleep(2000);

		WebElement firstNameHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"(//div[contains(@class,'ag-header-cell') and @role='columnheader' and @aria-colindex='6'])[1]")));
		WebElement resizeHandle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"(//div[contains(@class,'ag-header-cell') and @role='columnheader' and @aria-colindex='6'])[1]//div[@ref='eResize']")));

		// --------------------------------------------------
		// 1️ Capture initial width dynamically
		// --------------------------------------------------
//		String initialStyle = firstNameHeader.getAttribute("style");
//		int initialWidth = Integer.parseInt(initialStyle.replaceAll(".*width:\\s*(\\d+)px.*", "$1"));
		
		
		String initialStyle = firstNameHeader.getAttribute("style");

		double initialWidth = Double.parseDouble(
		        initialStyle.replaceAll(".*width:\\s*([\\d.]+)px.*", "$1")
		);

		testcase.log(Status.INFO, "Initial First Name column width → " + initialWidth + "px");

		// --------------------------------------------------
		// 2️ Dynamic drag calculation (resize by 50%)
		// --------------------------------------------------
//		int targetWidth = (int) Math.round(initialWidth * 1.50);
//		int dragPixels = targetWidth - initialWidth;
		
		int targetWidth = (int) Math.round(initialWidth * 1.50);

		int dragPixels = (int) Math.round(targetWidth - initialWidth);

		testcase.log(Status.INFO, "Resizing First Name column by → " + dragPixels + "px");

		// --------------------------------------------------
		// 3️ Drag resize handle
		// --------------------------------------------------
		Thread.sleep(3000);
		try {
			actions.moveToElement(resizeHandle).clickAndHold().moveByOffset(dragPixels, 0).release().build().perform();
			testcase.log(Status.INFO, "Dragged the First Name column to resize it");
		} catch (Exception e) {
			Thread.sleep(2500);
			actions.moveToElement(resizeHandle).clickAndHold().moveByOffset(dragPixels, 0).release().build().perform();
			testcase.log(Status.INFO, "Dragged the First Name column to resize it");
		}

		Thread.sleep(1500);

		WebElement firstNameHeaderAfterResize = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"(//div[contains(@class,'ag-header-cell') and @role='columnheader' and @aria-colindex='6'])[1]")));

//		String resizedStyle = firstNameHeaderAfterResize.getAttribute("style");
//		int resizedWidth = Integer.parseInt(resizedStyle.replaceAll(".*width:\\s*(\\d+)px.*", "$1"));
		
		String resizedStyle = firstNameHeaderAfterResize.getAttribute("style");
		int resizedWidth = Integer.parseInt(resizedStyle.replaceAll(".*width:\\s*(\\d+)px.*", "$1"));

		testcase.log(Status.INFO, "First Name column width after resize → " + resizedWidth + "px");

		Thread.sleep(3000);
		WebElement sidemenu = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'customcolumnicongrp')]")));

		testcase.log(Status.INFO, "Attempting to click Side Menu (slider icon)");
		try {
			wait.until(ExpectedConditions.elementToBeClickable(sidemenu)).click();
			testcase.log(Status.PASS, "Side Menu clicked successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			sidemenu.click();
			testcase.log(Status.PASS, "Side Menu clicked successfully using Actions");
		}

		Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.Resetcolumn));

		try {
			actions.moveToElement(alljobspage.Resetcolumn).pause(Duration.ofMillis(500)).click(alljobspage.Resetcolumn)
					.build().perform();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(alljobspage.Resetcolumn).pause(Duration.ofMillis(500)).click(alljobspage.Resetcolumn)
					.build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickSidemenu));
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickSidemenu));
		try {
			alljobspage.clickSidemenu.click();
		} catch (Exception e) {

		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.Resetcolumn));
		actions.moveToElement(alljobspage.Resetcolumn).pause(Duration.ofMillis(500)).click(alljobspage.Resetcolumn)
				.build().perform();

		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.searchInput));

		alljobspage.searchInput.click();
		alljobspage.searchInput.clear();

		Thread.sleep(3000);
		driver.navigate().refresh();

		Thread.sleep(2000);

		Set<String> allTabs = driver.getWindowHandles();

		// If only one tab exists → do nothing
		if (allTabs.size() > 1) {

			String currentTab = driver.getWindowHandle();

			testcase.log(Status.INFO, "Multiple tabs detected → closing previous tabs");

			for (String tab : allTabs) {

				if (!tab.equals(currentTab)) {
					driver.switchTo().window(tab);
					driver.close();
				}
			}

			// Switch back to current tab
			driver.switchTo().window(currentTab);

			testcase.log(Status.PASS, "Previous tabs closed successfully");

		} else {

			testcase.log(Status.INFO, "No extra tabs found → continuing with current tab");
		}

	}

	public static void manageColumns() throws InterruptedException {

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickSidemenu));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickSidemenu)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clickSidemenu).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the side menu to perform Manage Columns");

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.manageColumns));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.manageColumns)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.manageColumns).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Selected 'Manage Columns' from the side menu");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.viewNameInput));

		String viewNameValue = alljobspage.viewNameInput.getAttribute("value").trim();

		testcase.log(Status.INFO, "Fetched View Name from input field → " + viewNameValue);

		if (!viewNameValue.isEmpty()) {
			testcase.log(Status.PASS, "View Name is displayed correctly");
		} else {
			testcase.log(Status.FAIL, "View Name field is empty");
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveAsNewdropdown));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveAsNewdropdown)).click();
		} catch (Exception e) {
			Thread.sleep(600);
			actions.moveToElement(alljobspage.saveAsNewdropdown).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}
		testcase.log(Status.INFO, "Clicked 'save as new'  dropdown");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveAsNew));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveAsNew)).click();
		} catch (Exception e) {
			Thread.sleep(600);
			actions.moveToElement(alljobspage.saveAsNew).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked 'save as new' option from the dropdown");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.savenewLayout));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.savenewLayout)).click();
		} catch (Exception e) {
			Thread.sleep(600);
			actions.moveToElement(alljobspage.savenewLayout).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked 'Save' button for validation");

		Thread.sleep(3000);

		alljobspage.viewNameInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.viewNameInput.sendKeys(Keys.BACK_SPACE);
		alljobspage.viewNameInput.clear();
		alljobspage.viewNameInput.sendKeys("newview");

		testcase.log(Status.PASS, "Entered new view name → newview");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.savenewLayout));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.savenewLayout)).click();
		} catch (Exception e) {
			Thread.sleep(600);
			actions.moveToElement(alljobspage.savenewLayout).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked 'Save' button for validation");

		Thread.sleep(2000);

		// ✅ Open View Dropdown
		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
			testcase.log(Status.PASS, "Clicked dropdown view");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dropdownView).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked dropdown view using Actions");
		}

		String viewName = "newview";

		WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='accordionExample']//ul[contains(@class,'e-list-parent')]/li[1]")));

		String firstItemValue = firstItem.getAttribute("data-value").trim();

		if (firstItemValue.equalsIgnoreCase(viewName)) {
			testcase.log(Status.PASS, "New view is present as the first item in dropdown → " + viewName);
		} else {
			testcase.log(Status.FAIL,
					"First dropdown item does not match. Expected → " + viewName + " | Found → " + firstItemValue);
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.deletebutton));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.deletebutton)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.deletebutton).pause(Duration.ofMillis(500))
					.click(alljobspage.deletebutton).build().perform();
		}

		wait.until(ExpectedConditions.visibilityOf(alljobspage.deletepopup));

		Thread.sleep(1500);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickdelOKbutton));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickdelOKbutton)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.clickdelOKbutton).click().build().perform();
		}

		Thread.sleep(3000);
		driver.navigate().refresh();

	}

	public static void runAllActivities(ITestContext context) throws Throwable {

		
		Thread.sleep(3000);
		login_the_page.fetch_product_details(context);
		Ordering_page2_new.Blind_fabric(context);
		Ordering_page2_new.captureModalFieldsToProperties("src\\main\\resources\\Captured_CreateJob_Fields.properties");
		Ordering_page2_new.saveproductdetails();
		clickProduct();
		Ordering_page2_new
				.verifyModalFieldsFromProperties("src\\main\\resources\\Captured_CreateJob_Fields.properties");
		Ordering_page2_new.saveproductdetails();
		getDetails_after_jobcreation();
		contact_Info_Section();	
		alljobspage();
	}

	public static void clickProduct() throws Exception {

		Thread.sleep(2000);
		By productLocator = By.xpath("(//*[@col-id='productname']//span/a)[1]");

		int maxAttempts = 3;

		for (int attempt = 1; attempt <= maxAttempts; attempt++) {

			try {

				WebElement clickProduct = wait.until(ExpectedConditions.elementToBeClickable(productLocator));

				clickProduct.click();

				testcase.log(Status.PASS, "Product clicked successfully (Attempt " + attempt + ")");

				break; // success → exit loop

			} catch (StaleElementReferenceException e) {

				testcase.log(Status.WARNING, "Stale element detected — retrying click (Attempt " + attempt + ")");

			} catch (Exception e) {

				testcase.log(Status.FAIL, "Failed to click product: " + e.getMessage());

				throw e;
			}
		}
	}

	public static void searchFor() throws InterruptedException, IOException {

		testcase = extents
				.createTest("-----Searching for the specific value and retrieving the total record count----");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.alljobs));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.alljobs)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.alljobs).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.PASS, "Clicked on All Jobs successfully");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.dbname));
		try {
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dbname).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String jobRefNo = props.getProperty("jobRefNo").trim();
		testcase.log(Status.INFO, "Job Ref No from properties → " + jobRefNo);

		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.searchInput));

		alljobspage.searchInput.clear();
		alljobspage.searchInput.sendKeys(jobRefNo);

		testcase.log(Status.INFO, "Entered Job Ref No in search field");

		Thread.sleep(2000);
		List<WebElement> subjectRows = driver.findElements(By.xpath("//*[@col-id='Subject']"));

		int totalSubjectRows = subjectRows.size();

		testcase.log(Status.INFO, "Total Subject rows found → " + totalSubjectRows);

		if (totalSubjectRows <= 1) {
			testcase.log(Status.SKIP, "Not enough rows to exclude first record. Rows found → " + totalSubjectRows);
			return;
		}

		int expectedRecordCount = totalSubjectRows - 1;
		testcase.log(Status.INFO, "Expected record count after excluding first row → " + expectedRecordCount);

		Thread.sleep(3000);

		// Click Total Records icon
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
		testcase.log(Status.INFO, "Clicked Total Records");

		// Locate the UI element containing record count
		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalValue));

		// Wait until the text contains a numeric value
		wait.until(driver -> alljobspage.totalValue.getText().matches(".*\\d+.*"));

		// Extract text and digits only
		String totalRecordText = alljobspage.totalValue.getText().trim();
		String totalRecordCount = totalRecordText.replaceAll("[^0-9]", "");

		testcase.log(Status.INFO, "Updated total record count: " + totalRecordCount);

		// --------------------------------------------------
		// Convert UI total record value to int
		// --------------------------------------------------
		int actualTotalRecord = Integer.parseInt(totalRecordCount);

		testcase.log(Status.INFO, "Comparing counts → Expected (rows excluding first): " + expectedRecordCount
				+ " | UI Total Record: " + actualTotalRecord);

		// --------------------------------------------------
		// Compare row size vs UI total record count
		// --------------------------------------------------
		if (actualTotalRecord == expectedRecordCount) {
			testcase.log(Status.PASS, "Total Record count matched successfully → Expected: " + expectedRecordCount
					+ " | Actual: " + actualTotalRecord);

		} else {
			testcase.log(Status.FAIL, "Total Record count mismatch → Expected: " + expectedRecordCount + " | Actual: "
					+ actualTotalRecord);
		}

		Thread.sleep(2000);
//		List<WebElement> jobStatusElements = driver.findElements(By.xpath("//*[@col-id='Job Status']"));
//
//		int totalJobStatusRows = jobStatusElements.size();
//		testcase.log(Status.INFO, "Total Job Status rows found → " + totalJobStatusRows);
//
//		if (totalJobStatusRows <= 1) {
//			testcase.log(Status.FAIL, "Not enough Job Status rows to extract second value");
//			return;
//		}
//
//		String secondJobStatus = jobStatusElements.get(1).getText().trim();
//		testcase.log(Status.INFO, "Second Job Status value extracted from grid → " + secondJobStatus);
//
//		Thread.sleep(2000);
//		 wait.until(ExpectedConditions.visibilityOf(alljobspage.searchInput));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.searchInput)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.searchInput)).click();
//		}
//		testcase.log(Status.INFO, "Search Input field is clicked again");
//
//		alljobspage.searchInput.clear();
//		alljobspage.searchInput.sendKeys(secondJobStatus);
//		testcase.log(Status.INFO, "Entered Job Status '" + secondJobStatus + "' in search field");
//
//		// --------------------------------------------------
//		Thread.sleep(2000);
//
//		List<WebElement> subjectRowsAfterStatusSearch = driver.findElements(By.xpath("//*[@col-id='Subject']"));
//
//		int visibleRowCount = subjectRowsAfterStatusSearch.size();
//
//		testcase.log(Status.INFO, "Visible Subject rows after Job Status search → " + visibleRowCount);
//
//		if (visibleRowCount <= 1) {
//			testcase.log(Status.FAIL, "No visible rows found after Job Status search");
//			return;
//		}
//
//		// Excluding first row (as per your grid logic)
//		int visibleDataRows = visibleRowCount - 1;
//
//		testcase.log(Status.INFO, "Visible data rows after excluding first row → " + visibleDataRows);
//
//		Thread.sleep(2000);
//		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalrecord));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
//		}
//		testcase.log(Status.INFO, "Clicked Total Records");
//
//		Thread.sleep(1000);
//		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalValue));
//
//		// Wait until number is populated
//		wait.until(driver -> alljobspage.totalValue.getText().matches(".*\\d+.*"));
//
//		String totalRecordText1 = alljobspage.totalValue.getText().trim();
//		String totalRecordDigits = totalRecordText1.replaceAll("[^0-9]", "");
//
//		int actualTotalRecordAfterStatusSearch = Integer.parseInt(totalRecordDigits);
//
//		testcase.log(Status.INFO, "UI Total Record after Job Status search → " + actualTotalRecordAfterStatusSearch);
//
//		// 1️⃣ Validate Total Record is greater than visible rows
//		if (actualTotalRecordAfterStatusSearch >= visibleDataRows) {
//			testcase.log(Status.PASS, "Total Record count is valid → UI: " + actualTotalRecordAfterStatusSearch
//					+ ", Visible rows: " + visibleDataRows);
//		} else {
//			testcase.log(Status.FAIL, "Total Record count is invalid → UI: " + actualTotalRecordAfterStatusSearch
//					+ ", Visible rows: " + visibleDataRows);
//		}
//
//		// 2️⃣ Validate Job Status correctness for visible rows
//		List<WebElement> jobStatusRows = driver.findElements(By.xpath("//*[@col-id='Job Status']"));
//
//		for (int i = 1; i < jobStatusRows.size(); i++) { // skip first row
//			String status = jobStatusRows.get(i).getText().trim();
//
//			if (!status.equalsIgnoreCase(secondJobStatus)) {
//				testcase.log(Status.FAIL, "Mismatch Job Status found → " + status);
//				return;
//			}
//		}
//
//		testcase.log(Status.PASS, "All visible rows match Job Status → " + secondJobStatus);
//
//		Thread.sleep(1000);
//		alljobspage.searchInput.clear();
//
//		Thread.sleep(1500);
//		String accountRefNo = props.getProperty("accountRef").trim();
//		testcase.log(Status.INFO, "Account Ref No from properties → " + accountRefNo);
//
//		alljobspage.searchInput.sendKeys(accountRefNo);
//		testcase.log(Status.INFO, "Entered Account Ref No '" + accountRefNo + "' in search field");
//
//		Thread.sleep(2000);
//		List<WebElement> subjectRows1 = driver.findElements(By.xpath("//*[@col-id='Subject']"));
//
//		int totalSubjectRows1 = subjectRows1.size();
//
//		testcase.log(Status.INFO, "Total Subject rows found → " + totalSubjectRows1);
//
//		if (totalSubjectRows1 <= 1) {
//			testcase.log(Status.FAIL, "Not enough rows to exclude first record. Rows found → " + totalSubjectRows1);
//			return;
//		}
//
//		int expectedRecordCount1 = totalSubjectRows1 - 1;
//		testcase.log(Status.INFO, "Expected record count after excluding first row → " + expectedRecordCount1);
//
//		Thread.sleep(3000);
//
//		// Click Total Records icon
//		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
//		testcase.log(Status.INFO, "Clicked Total Records");
//
//		// Locate the UI element containing record count
//		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalValue));
//
//		// Wait until the text contains a numeric value
//		wait.until(driver -> alljobspage.totalValue.getText().matches(".*\\d+.*"));
//
//		// Extract text and digits only
//		String totalRecordText11 = alljobspage.totalValue.getText().trim();
//		String totalRecordCount1 = totalRecordText11.replaceAll("[^0-9]", "");
//
//		testcase.log(Status.INFO, "Updated total record count: " + totalRecordCount1);
//
//		int actualTotalRecord1 = Integer.parseInt(totalRecordCount1);
//		testcase.log(Status.INFO, "Comparing counts → Expected (rows excluding first): " + expectedRecordCount1
//				+ " | UI Total Record: " + actualTotalRecord1);
//
//		if (actualTotalRecord1 == expectedRecordCount1) {
//			testcase.log(Status.PASS, "Total Record count matched successfully → Expected: " + expectedRecordCount1
//					+ " | Actual: " + actualTotalRecord1);
//
//		} else {
//			testcase.log(Status.FAIL, "Total Record count mismatch → Expected: " + expectedRecordCount1 + " | Actual: "
//					+ actualTotalRecord1);
//		}


		By jobStatusHeaderBy = By.xpath("//div[@col-id='Job Status']");
		By horizontalScrollerBy = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		boolean isFound = false;

		for (int i = 0; i < 15; i++) { // max scroll attempts

			try {
				List<WebElement> headers = driver.findElements(jobStatusHeaderBy);

				if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

					WebElement header = headers.get(0);

					// 🔥 Important: bring exact column into view
					js.executeScript("arguments[0].scrollIntoView({inline:'center'});", header);

					testcase.log(Status.PASS, "Job Status column found and aligned");
					isFound = true;
					break;
				}

			} catch (Exception ignored) {
			}

			// 👉 scroll step by step
			js.executeScript("arguments[0].scrollLeft += 250;", scroller);
			Thread.sleep(400);
		}

		if (!isFound) {
			throw new RuntimeException("❌ Job Status column not found after scrolling");
		}

		// -------------------------------------------------
		// ✅ 2️⃣ Get Job Status values (AFTER SCROLL)
		// -------------------------------------------------
		List<WebElement> jobStatusElements = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@col-id='Job Status']")));

		int totalJobStatusRows = jobStatusElements.size();
		testcase.log(Status.INFO, "Total Job Status rows found → " + totalJobStatusRows);

		if (totalJobStatusRows <= 1) {
			testcase.log(Status.FAIL, "Not enough Job Status rows");
			return;
		}

		String secondJobStatus = jobStatusElements.get(1).getText().trim();
		testcase.log(Status.INFO, "Second Job Status → " + secondJobStatus);

		
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.searchInput)).click();

		alljobspage.searchInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.searchInput.sendKeys(Keys.DELETE);
		alljobspage.searchInput.sendKeys(secondJobStatus);

		testcase.log(Status.INFO, "Entered Job Status → " + secondJobStatus);

		// Wait for grid refresh
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//*[@col-id='Subject']"), 1));

		// -------------------------------------------------
		// ✅ 4️⃣ Validate visible rows
		// -------------------------------------------------
		List<WebElement> subjectRowsAfterStatusSearch = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@col-id='Subject']")));

		int visibleRowCount = subjectRowsAfterStatusSearch.size();
		testcase.log(Status.INFO, "Visible Subject rows → " + visibleRowCount);

		if (visibleRowCount <= 1) {
			testcase.log(Status.FAIL, "No rows after Job Status search");
			return;
		}

		int visibleDataRows = visibleRowCount - 1;
		testcase.log(Status.INFO, "Visible data rows → " + visibleDataRows);

		// -------------------------------------------------
		// ✅ 5️⃣ Get total record count
		// -------------------------------------------------
//		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
		
		
		By totalRecordBy = By.xpath("(//*[contains(@class,'totalclass')]//label)[2]");

		WebElement totalRecord = null;
		boolean clicked = false;

		for (int i = 0; i < 3; i++) {

		    try {
		        totalRecord = wait.until(ExpectedConditions.presenceOfElementLocated(totalRecordBy));

		        // Scroll into view
		        ((JavascriptExecutor) driver).executeScript(
		                "arguments[0].scrollIntoView({block:'center'});", totalRecord);

		        wait.until(ExpectedConditions.elementToBeClickable(totalRecord));

		        try {
		            totalRecord.click();
		        } catch (Exception e) {
		            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", totalRecord);
		        }

		        testcase.log(Status.PASS, "Clicked Total Record");
		        clicked = true;
		        break;

		    } catch (Exception e) {
		        System.out.println("Retry Total Record click attempt: " + (i + 1));
		        Thread.sleep(800);
		    }
		}

		if (!clicked) {
		    throw new RuntimeException("Unable to click Total Record");
		}
		
		
		

		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalValue));
		wait.until(d -> alljobspage.totalValue.getText().matches(".*\\d+.*"));

		String totalRecordDigits = alljobspage.totalValue.getText().replaceAll("[^0-9]", "");
		int actualTotalRecordAfterStatusSearch = Integer.parseInt(totalRecordDigits);

		testcase.log(Status.INFO, "UI Total Record → " + actualTotalRecordAfterStatusSearch);

		// Validation
		if (actualTotalRecordAfterStatusSearch >= visibleDataRows) {
			testcase.log(Status.PASS,
					"Total Record valid → UI: " + actualTotalRecordAfterStatusSearch + ", Visible: " + visibleDataRows);
		} else {
			testcase.log(Status.FAIL, "Total Record invalid → UI: " + actualTotalRecordAfterStatusSearch + ", Visible: "
					+ visibleDataRows);
		}

		List<WebElement> jobStatusRows = driver.findElements(By.xpath("//div[contains(@class,'ag-center-cols-container')]//div[@role='row']//div[@col-id='Job Status']"));

		for (int i = 1; i < jobStatusRows.size(); i++) {

			String status = jobStatusRows.get(i).getText().trim();

			if (!status.equalsIgnoreCase(secondJobStatus)) {
				testcase.log(Status.FAIL, "Mismatch Job Status → " + status);
				return;
			}
		}

		testcase.log(Status.PASS, "All rows match Job Status → " + secondJobStatus);

		// -------------------------------------------------
		// ✅ 7️⃣ Next search → Account Ref
		// -------------------------------------------------
		alljobspage.searchInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.searchInput.sendKeys(Keys.DELETE);

		String accountRefNo = props.getProperty("accountRef").trim();
		alljobspage.searchInput.sendKeys(accountRefNo);

		testcase.log(Status.INFO, "Entered Account Ref → " + accountRefNo);

		// Wait for refresh
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//*[@col-id='Subject']"), 1));

		// -------------------------------------------------
		// ✅ 8️⃣ Validate Account Ref results
		// -------------------------------------------------
		List<WebElement> subjectRows1 = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@col-id='Subject']")));

		int totalSubjectRows1 = subjectRows1.size();

		if (totalSubjectRows1 <= 1) {
			testcase.log(Status.FAIL, "Not enough rows after Account Ref search");
			return;
		}

		int expectedRecordCount1 = totalSubjectRows1 - 1;

		// Get UI total
//		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
		
		
		By totalRecordBy1 = By.xpath("(//*[contains(@class,'totalclass')]//label)[2]");

		WebElement totalRecord1 = null;
		boolean clicked1 = false;

		for (int i = 0; i < 3; i++) {

		    try {
		        totalRecord1 = wait.until(ExpectedConditions.presenceOfElementLocated(totalRecordBy1));

		        // Scroll into view
		        ((JavascriptExecutor) driver).executeScript(
		                "arguments[0].scrollIntoView({block:'center'});", totalRecord1);

		        wait.until(ExpectedConditions.elementToBeClickable(totalRecord1));

		        try {
		            totalRecord1.click();
		        } catch (Exception e) {
		            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", totalRecord1);
		        }

		        testcase.log(Status.PASS, "Clicked Total Record");
		        clicked1 = true;
		        break;

		    } catch (Exception e) {
		        System.out.println("Retry Total Record click attempt: " + (i + 1));
		        Thread.sleep(800);
		    }
		}

		if (!clicked1) {
		    throw new RuntimeException("Unable to click Total Record");
		}

		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalValue));
		wait.until(d -> alljobspage.totalValue.getText().matches(".*\\d+.*"));

		String totalRecordDigits1 = alljobspage.totalValue.getText().replaceAll("[^0-9]", "");
		int actualTotalRecord1 = Integer.parseInt(totalRecordDigits1);

		// Validation
		if (actualTotalRecord1 == expectedRecordCount1) {
			testcase.log(Status.PASS,
					"Total Record matched → Expected: " + expectedRecordCount1 + " | Actual: " + actualTotalRecord1);
		} else {
			testcase.log(Status.FAIL,
					"Mismatch → Expected: " + expectedRecordCount1 + " | Actual: " + actualTotalRecord1);
		}

	}

	public static void searchFields() throws InterruptedException, IOException {

		Thread.sleep(2000);

		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String companyName = props.getProperty("companyName").trim();
		testcase.log(Status.INFO, "Company Name from properties → " + companyName);

		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.searchInput));

		alljobspage.searchInput.clear();
		alljobspage.searchInput.sendKeys(companyName);

		testcase.log(Status.INFO, "Entered Company Name '" + companyName + "' in search field");

		Thread.sleep(2000);

		List<WebElement> subjectRowsCompany = driver.findElements(By.xpath("//*[@col-id='Subject']"));

		int totalSubjectRowsCompany = subjectRowsCompany.size();

		testcase.log(Status.INFO, "Total Subject rows found after Company Name search → " + totalSubjectRowsCompany);

		if (totalSubjectRowsCompany <= 1) {
			testcase.log(Status.SKIP,
					"Not enough rows to exclude first record. Rows found → " + totalSubjectRowsCompany);
			return;
		}

		// Exclude first row
		int expectedRecordCountCompany = totalSubjectRowsCompany - 1;
		testcase.log(Status.INFO, "Expected record count after excluding first row → " + expectedRecordCountCompany);

		Thread.sleep(3000);

		// --------------------------------------------------
		// Click Total Records icon
		// --------------------------------------------------
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
		testcase.log(Status.INFO, "Clicked Total Records");

		// --------------------------------------------------
		// Read Total Record value from UI
		// --------------------------------------------------
		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalValue));

		// Wait until numeric value appears
		wait.until(driver -> alljobspage.totalValue.getText().matches(".*\\d+.*"));

		String totalRecordTextCompany = alljobspage.totalValue.getText().trim();
		String totalRecordCountCompany = totalRecordTextCompany.replaceAll("[^0-9]", "");

		testcase.log(Status.INFO, "Updated total record count → " + totalRecordCountCompany);

		int actualTotalRecordCompany = Integer.parseInt(totalRecordCountCompany);

		testcase.log(Status.INFO, "Comparing counts → Expected (rows excluding first): " + expectedRecordCountCompany
				+ " | UI Total Record: " + actualTotalRecordCompany);

		if (actualTotalRecordCompany == expectedRecordCountCompany) {

			testcase.log(Status.PASS, "Total Record count matched successfully for Company Name search → "
					+ "Expected: " + expectedRecordCountCompany + " | Actual: " + actualTotalRecordCompany);

		} else {
			testcase.log(Status.FAIL, "Total Record count mismatch for Company Name search → " + "Expected: "
					+ expectedRecordCountCompany + " | Actual: " + actualTotalRecordCompany);
		}

		Thread.sleep(2000);

		// --------------------------------------------------
		// Read First Name & Last Name from property file
		// --------------------------------------------------
		String firstName = props.getProperty("firstName").trim();
		String lastName = props.getProperty("lastName").trim();

		// --------------------------------------------------
		// Take partial values from the END
		// (you can change 5 if needed later)
		// --------------------------------------------------
		String partialFirstName = firstName.length() > 5 ? firstName.substring(firstName.length() - 5) : firstName;

		String partialLastName = lastName.length() > 5 ? lastName.substring(lastName.length() - 5) : lastName;

		testcase.log(Status.INFO, "Partial First Name used → " + partialFirstName);
		testcase.log(Status.INFO, "Partial Last Name used → " + partialLastName);

		// --------------------------------------------------
		// Locate Search field
		// --------------------------------------------------
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.searchInput));

		alljobspage.searchInput.clear();
		alljobspage.searchInput.sendKeys(partialFirstName);
		testcase.log(Status.INFO, "Entered partial First Name in search field → " + partialFirstName);

		Thread.sleep(2000);
		List<WebElement> subjectRows = driver.findElements(By.xpath("//*[@col-id='Subject']"));

		int totalSubjectRows = subjectRows.size();
		testcase.log(Status.INFO, "Total Subject rows found → " + totalSubjectRows);

		if (totalSubjectRows <= 1) {
			testcase.log(Status.SKIP, "Not enough rows to exclude first record. Rows found → " + totalSubjectRows);
			return;
		}

		int expectedRecordCount = totalSubjectRows - 1;
		testcase.log(Status.INFO, "Expected record count after excluding first row → " + expectedRecordCount);

		Thread.sleep(3000);

		// Click Total Records icon
		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalrecord));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
		}
		testcase.log(Status.INFO, "Clicked Total Records");

		// Locate the UI element containing record count
		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalValue));

		// Wait until the text contains a numeric value
		wait.until(driver -> alljobspage.totalValue.getText().matches(".*\\d+.*"));

		// Extract text and digits only
		String totalRecordText = alljobspage.totalValue.getText().trim();
		String totalRecordCount = totalRecordText.replaceAll("[^0-9]", "");

		testcase.log(Status.INFO, "Updated total record count: " + totalRecordCount);

		// --------------------------------------------------
		// Convert UI total record value to int
		// --------------------------------------------------
		int actualTotalRecord = Integer.parseInt(totalRecordCount);

		testcase.log(Status.INFO, "Comparing counts → Expected (rows excluding first): " + expectedRecordCount
				+ " | UI Total Record: " + actualTotalRecord);

		// --------------------------------------------------
		// Compare row size vs UI total record count
		// --------------------------------------------------
		if (actualTotalRecord == expectedRecordCount) {
			testcase.log(Status.PASS, "Total Record count matched successfully → Expected: " + expectedRecordCount
					+ " | Actual: " + actualTotalRecord);

		} else {
			testcase.log(Status.FAIL, "Total Record count mismatch → Expected: " + expectedRecordCount + " | Actual: "
					+ actualTotalRecord);
		}

		Thread.sleep(2000);
		alljobspage.searchInput.click();
		alljobspage.searchInput.clear();
		alljobspage.searchInput.sendKeys(partialLastName);
		testcase.log(Status.INFO, "Entered partial Last Name in search field → " + partialLastName);

		Thread.sleep(2000);
		List<WebElement> subjectRows1 = driver.findElements(By.xpath("//*[@col-id='Subject']"));

		int totalSubjectRows1 = subjectRows1.size();
		testcase.log(Status.INFO, "Total Subject rows found → " + totalSubjectRows1);

		if (totalSubjectRows1 <= 1) {
			testcase.log(Status.SKIP, "Not enough rows to exclude first record. Rows found → " + totalSubjectRows1);
			return;
		}

		int expectedRecordCount1 = totalSubjectRows1 - 1;
		testcase.log(Status.INFO, "Expected record count after excluding first row → " + expectedRecordCount1);

		Thread.sleep(3000);

		// Click Total Records icon
		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalrecord));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.totalrecord)).click();
		}
		testcase.log(Status.INFO, "Clicked Total Records");

		// Locate the UI element containing record count
		wait.until(ExpectedConditions.visibilityOf(alljobspage.totalValue));

		// Wait until the text contains a numeric value
		wait.until(driver -> alljobspage.totalValue.getText().matches(".*\\d+.*"));

		// Extract text and digits only
		String totalRecordText1 = alljobspage.totalValue.getText().trim();
		String totalRecordCount1 = totalRecordText1.replaceAll("[^0-9]", "");
		testcase.log(Status.INFO, "Updated total record count: " + totalRecordCount1);

		int actualTotalRecord1 = Integer.parseInt(totalRecordCount1);
		testcase.log(Status.INFO, "Comparing counts → Expected (rows excluding first): " + expectedRecordCount1
				+ " | UI Total Record: " + actualTotalRecord1);

		if (actualTotalRecord1 == expectedRecordCount1) {
			testcase.log(Status.PASS, "Total Record count matched successfully → Expected: " + expectedRecordCount1
					+ " | Actual: " + actualTotalRecord1);

		} else {
			testcase.log(Status.FAIL, "Total Record count mismatch → Expected: " + expectedRecordCount1 + " | Actual: "
					+ actualTotalRecord1);
		}
		
		
		Thread.sleep(2000);
		driver.navigate().refresh();

	}

}
