package OnlineOrderingPortal;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Initilaizer.ConfigReader;
import Initilaizer.login_the_page;
import Job_form.Order_page_pageobject;

public class Dashboard_AllJobs extends login_the_page {
	public static String productname() throws IOException {

		File f = new File("src//main//resources//Existingdataes.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);

		String productname = prop2.getProperty("Jobproductname");

		return productname;

	}

	// Global page/actions/waits (created globally as requested)
	private static Online_Ordering_Page page = PageFactory.initElements(driver, Online_Ordering_Page.class);
	private static Actions actions = new Actions(driver);
	private static WebDriverWait waitShort = new WebDriverWait(driver, Duration.ofSeconds(10));
	private static WebDriverWait waitMed = new WebDriverWait(driver, Duration.ofSeconds(15));
	private static WebDriverWait waitLong = new WebDriverWait(driver, Duration.ofSeconds(20));
	public static JavascriptExecutor js = (JavascriptExecutor) driver;

	private static void waitOverlayGone() {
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

	public static void switchToDashboardTab() throws InterruptedException {

		String expectedTitle = "Dashboard";
		boolean found = false;

		for (String handle : driver.getWindowHandles()) {
			driver.switchTo().window(handle);

			// Explicit wait for title to load
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			try {
				wait.until(ExpectedConditions.titleContains(expectedTitle));
				String title = driver.getTitle();

				if (title != null && title.contains(expectedTitle)) {
					testcase.log(Status.PASS, "Switched to Dashboard tab with title: " + title);
					System.out.println("Switched to Dashboard tab with title: " + title);
					found = true;
					break;
				}
			} catch (TimeoutException e) {
				// Continue to next tab
			}
		}

		if (!found) {
			testcase.log(Status.FAIL, "Dashboard tab not found!");
			throw new RuntimeException("Dashboard tab not found!");
		}

	}

	public static void allJobsMenu() throws InterruptedException, IOException {

		testcase = extents.createTest("Switch to blindmatrix application, Jobs and Price ");

		Thread.sleep(1500);
		// Step 1: Hover over "All Jobs" menu
		WebElement allJobsMenu = waitLong.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space(text())='All jobs']")));
		actions.moveToElement(allJobsMenu).perform();
		// actions.moveToElement(allJobsMenu).click().build().perform();
		testcase.log(Status.PASS, "Hovered over 'All Jobs' menu");

		Thread.sleep(2000);

		// Step 2: Click "Default View" with robust handling

		By defaultViewLocator = By.xpath("(//*[normalize-space(text())='Default View'])[1]");

		WebElement defaultView = waitLong.until(ExpectedConditions.presenceOfElementLocated(defaultViewLocator));
		waitLong.until(ExpectedConditions.elementToBeClickable(defaultView));
		actions.moveToElement(defaultView).click().build().perform();
		testcase.log(Status.PASS, "Clicked 'Default View' using Actions");

		Thread.sleep(5000);

		// Step 4: Filter and click job reference number

		// Load jobrefno from the property file
		String jobRefNo = "";
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties");
		props.load(fis);
		fis.close();
		jobRefNo = props.getProperty("jobrefno").trim();
		testcase.log(Status.INFO, "Retrieved jobrefno from properties: " + jobRefNo);
		// System.out.println("✅ Retrieved jobrefno: " + jobRefNo);

		// Click the job reference number input field
		By jobRefInputLocator = By.xpath("(//input[@aria-label='Job Ref No Filter Input'])[2]");
		safeClick(jobRefInputLocator);

		testcase.log(Status.PASS, "Clicked on Job Ref No input field");
		// ✅ Enter the job reference number
		WebElement jobInputField = waitLong.until(ExpectedConditions.elementToBeClickable(jobRefInputLocator));
		jobInputField.clear();
		jobInputField.sendKeys(jobRefNo);
		testcase.log(Status.PASS, "Entered jobrefno into filter: " + jobRefNo);
		System.out.println("Entered jobrefno into filter: " + jobRefNo);

		List<WebElement> jobRefSpans = driver
				.findElements(By.xpath("//div[@role='gridcell' and @col-id='Job Ref No']//span"));
		boolean clicked = false;

		for (WebElement span : jobRefSpans) {
			String text = span.getText().trim();
			if (text.equalsIgnoreCase(jobRefNo)) {
				js.executeScript("arguments[0].scrollIntoView({block: 'center'});", span);
				waitLong.until(ExpectedConditions.elementToBeClickable(span));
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
		waitLong.until(driver -> driver.getWindowHandles().size() > 1);
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));

		testcase.log(Status.PASS, "switched to the new tab");

	}

	public static void validateJobDetailsLive() throws IOException, InterruptedException {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		waitLong.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//*[@col-id='productname']/span/a)[1]")));
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));

//		 String prodName = productname();
//		    By productLocator = By.xpath("((//div[@col-id='productname'])[2])//span//a[contains(text(), '" + prodName + "')]");
//
//
//		    boolean clicked = false;
//		    int attempts = 0;
//
//		    while (attempts < 3 && !clicked) {
//		        try {
//		        	Thread.sleep(2000);
//		            WebElement productElement = waitMed.until(ExpectedConditions.elementToBeClickable(productLocator));
//		            productElement.click();
//		            testcase.log(Status.INFO, "Opened the added product: " + prodName + " to verify saved data");
//		            clicked = true;
//		        } catch (StaleElementReferenceException e) {
//		            System.out.println("Retrying due to stale element (attempt " + (attempts + 1) + ")");
//		            attempts++;
//		        }
//		    }
//
//		    if (!clicked) {
//		        testcase.log(Status.FAIL, "Unable to click product element after retries due to stale reference.");
//		    }

		// Locate first product link inside productname column
		By firstProductLocator = By.xpath("(//div[@col-id='productname']//span//a)[1]");

		boolean clicked = false;
		int attempts = 0;

		while (attempts < 3 && !clicked) {
			try {
				Thread.sleep(2000);
				WebElement productElement = waitMed.until(ExpectedConditions.elementToBeClickable(firstProductLocator));

				String firstProdName = productElement.getText().trim(); // capture name for logging
				productElement.click();

				testcase.log(Status.INFO, "Opened the first product available in the list: " + firstProdName);
				clicked = true;

			} catch (StaleElementReferenceException e) {
				System.out.println("Retrying due to stale element (attempt " + (attempts + 1) + ")");
				attempts++;
			}
		}

		if (!clicked) {
			testcase.log(Status.FAIL, "❌ Unable to click the first product after multiple attempts");
		}

		Properties tradeProps = new Properties();
		Properties existingProps = new Properties();

		FileInputStream tradeStream = new FileInputStream("src/main/resources/TradeUser.properties");
		FileInputStream existingStream = new FileInputStream("src/main/resources/Existingdataes.properties");

		tradeProps.load(tradeStream);
		existingProps.load(existingStream);

		// Extract expected values
		String expectedWidth = tradeProps.getProperty("width").trim();
		String expectedDrop = tradeProps.getProperty("drop").trim();
		String expectedFabric = existingProps.getProperty("fabricname").trim();
		String expectedColor = existingProps.getProperty("colourname").trim();
		String expectedSingleoption = existingProps.getProperty("singleoptionname").trim();
		String expectedText = "Testing text";
		String expectedNumeric = "12233";

		// Extract actual values from job page
		String actualWidth = getTextOrValue("(//*[@id='sampleModal1']//*[text()='Width']//following::input[1])[2]");
		String actualDrop = getTextOrValue("(//*[@id='sampleModal1']//*[text()='Drop']//following::input[1])[2]");
		String actualFabric = getTextOrValue(
				"//label[normalize-space(text())='Blind fabric']/following::div[contains(@class,'combo_input')][1]//input");
		String actualColor = getTextOrValue(
				"//label[normalize-space(text())='Color']/following::div[contains(@class,'combo_input')][1]//input");
		String rawMultilist = getTextOrValue(
				"//label[normalize-space(text())='Multilist']/following::div[contains(@class,'combo_input')][1]//input");
		String actualSingleoption = getTextOrValue(
				"//label[normalize-space(text())='Singlelist']/following::div[contains(@class,'combo_input')][1]//input");
		String actualText = getTextOrValue("//textarea[@type='text']");
		String actualNumeric = getTextOrValue(
				"//label[normalize-space(text())='Numeric Field']/following::div[contains(@class,'width_mm')]//input");

		// Compare and log results
		compareField("Width", expectedWidth, actualWidth);
		compareField("Drop", expectedDrop, actualDrop);
		compareField("Fabric Name", expectedFabric, actualFabric);
		compareField("Color Name", expectedColor, actualColor);

//		// ✅ Multilist comparison logic
//		testcase.log(Status.INFO, "Raw Multilist Value: " + rawMultilist);
//		String[] actualOptions = rawMultilist.split(",");
//		for (int i = 0; i < actualOptions.length; i++) {
//			String option = actualOptions[i].trim();
//			testcase.log(Status.INFO, "Multilist Option " + (i + 1) + ": " + option);
//
//			// compare against expected values if known
//
//			if (option.equalsIgnoreCase("Multi Option C78")) {
//				testcase.log(Status.PASS, "Expected option 'Multi Option C78' found");
//			}
//		}

		compareField("Single option", expectedSingleoption, actualSingleoption);
		compareField("Text Field", expectedText, actualText);
		compareField("Numeric Field", expectedNumeric, actualNumeric);
	}

	public static void compareTradeUserPrices() throws IOException, InterruptedException {

		waitOverlayGone();

		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/TradePortalCalculation.properties");
		props.load(fis);
		fis.close();

		double expectedNetprice = Double.parseDouble(props.getProperty("netPrice"));
		double expectedGST = Double.parseDouble(props.getProperty("gstAmount"));
		double expectedGross = Double.parseDouble(props.getProperty("grossPrice"));

		// extract values from the jobs page
//		String netPriceStr = driver
//				.findElement(By.xpath(
//						"(//div[contains(@class,'net_break')]//span[normalize-space(text())='Net Price']/parent::div/following-sibling::div//input[@type='text'])[1]"))
//				.getAttribute("value").replace("₹", "").replace("£", "").trim();
//		double actualNetprice = Double.parseDouble(netPriceStr);

		// Wait until Net Price input is visible
		WebElement netPriceInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"(//div[contains(@class,'net_break')]//span[normalize-space(text())='Net price']/parent::div/following-sibling::div//input[@type='text'])[1]")));

		// Extract value safely
		String netPriceStr = netPriceInput.getAttribute("value");
		System.out.println("Raw Net Price value: " + netPriceStr);

		// Clean the value (remove currency symbols, commas, etc.)
		netPriceStr = netPriceStr.replaceAll("[^0-9.]", "").trim();

		// Validate before parsing
		double actualNetprice = 0.0;
		if (!netPriceStr.isEmpty()) {
			actualNetprice = Double.parseDouble(netPriceStr);
			System.out.println("✅ Parsed Net Price: " + actualNetprice);
		} else {
			testcase.log(Status.WARNING, "Net Price field is empty or invalid. Raw value: " + netPriceStr);
			System.out.println("⚠️ Net Price field is empty or invalid");
		}

		Thread.sleep(1000);
		try {
			
			//(//span[normalize-space(text())='GST']/ancestor::div[contains(@class,'col-lg-7')]/following-sibling::div//input[@type='text'])[1]
			String gstStr = driver.findElement(By.xpath("//*[@id='collapseTwo']/div/form/div/div[11]/input"))
					.getAttribute("value").replace("₹", "").replace("£", "").trim();
			double actualGST = Double.parseDouble(gstStr);

			String grossStr = driver.findElement(By.xpath(
					"(//span[normalize-space(text())='Total Gross Price']/parent::div/following-sibling::div//input)[1]"))
					.getAttribute("value").replace("₹", "").replace("£", "").trim();
			double actualGross = Double.parseDouble(grossStr);
			// Compare and log results
			compareAndLog("Net Price", expectedNetprice, actualNetprice, testcase);
			compareAndLog("GST Amount", expectedGST, actualGST, testcase);
			compareAndLog("Gross Price", expectedGross, actualGross, testcase);
		} catch (Exception e) {
			//(//span[normalize-space(text())='VAT']/ancestor::div[contains(@class,'col-lg-7')]/following-sibling::div//input[@type='text'])[1]
			String gstStr = driver.findElement(By.xpath(
					"//*[@id='collapseTwo']/div/form/div/div[11]/input"))
					.getAttribute("value").replace("₹", "").replace("£", "").trim();
			double actualGST = Double.parseDouble(gstStr);

			String grossStr = driver.findElement(By.xpath(
					"(//div[normalize-space(text())='Total gross price']//parent::div/following-sibling::div//input)[1]"))
					.getAttribute("value").replace("₹", "").replace("£", "").trim();
			double actualGross = Double.parseDouble(grossStr);
			// Compare and log results
			compareAndLog("Net Price", expectedNetprice, actualNetprice, testcase);
			compareAndLog("GST Amount", expectedGST, actualGST, testcase);
			compareAndLog("Gross Price", expectedGross, actualGross, testcase);

		}

	}

	private static void compareAndLog(String fieldName, double expected, double actual, ExtentTest testcase)
			throws IOException {
		if (Double.compare(expected, actual) == 0) {
			testcase.log(Status.PASS, "✅ " + fieldName + " matches: ₹" + actual);
		} else {
			String screenshotPath = login_the_page.captureScreenshot(driver,
					"test-output/screenshots/" + fieldName.replace(" ", "") + "_Mismatch");
			testcase.fail("❌ " + fieldName + " mismatch. Expected: ₹" + expected + ", Actual: ₹" + actual,
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		}
	}

	public static void saveButton() throws InterruptedException {
		// waitOverlayGone();

		By saveBtnLocator = By.xpath("//*[@class='copybtn']/preceding::button[2]");
		safeClick(saveBtnLocator);

		testcase.log(Status.INFO, "Save button clicked successfully (with smart retry logic)");
	}

	public static void mainSavebtn() throws InterruptedException {

		testcase.log(Status.INFO, "Main save button clicked from the all jobs page");
		Thread.sleep(3000);
		By saveBtnLocator = By.xpath("//button[@id='wholesave' and normalize-space(text())='Save']");
		safeClick(saveBtnLocator);
		testcase.log(Status.INFO, "Save button clicked from the main page");

//		Thread.sleep(3000);
//		By accountManagerLocator = By.xpath("//*[text()='Account manager']//following::select[@id='account_manager']");
//		WebElement accountManager = driver.findElement(accountManagerLocator);
//		safeClick(accountManagerLocator);
//		
//		Select select = new Select(accountManager);
//		select.selectByVisibleText("Automation");
//		testcase.log(Status.PASS, "Selected 'Automation' from Account Manager dropdown");
//		
//		By contactInfoSection = By.xpath("//button[normalize-space(text())='Contact Info']");
//		safeClick(contactInfoSection);
//		testcase.log(Status.PASS, "Contact Info section opened automatically");
//		
//		Thread.sleep(1500);
//		safeClick(saveBtnLocator);
//		testcase.log(Status.PASS, "Clicked Save again after updating Account Manager");

	}

	public static String getTextOrValue(String xpath) throws IOException {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));

			// Try value first (for input fields), fallback to text
			String value = element.getAttribute("value");
			if (value != null && !value.trim().isEmpty()) {
				return value.trim();
			}

			String text = element.getText();
			return (text != null) ? text.trim() : "";

		} catch (StaleElementReferenceException e) {
			// Retry once with fresh reference
			try {
				WebElement element = driver.findElement(By.xpath(xpath));
				String value = element.getAttribute("value");
				if (value != null && !value.trim().isEmpty()) {
					return value.trim();
				}
				String text = element.getText();
				return (text != null) ? text.trim() : "";
			} catch (Exception retryException) {
				logExtractionFailure(xpath, retryException, testcase);
				return "";
			}
		} catch (Exception e) {
			logExtractionFailure(xpath, e, testcase);
			return "";
		}
	}

	private static void logExtractionFailure(String xpath, Exception e, ExtentTest testcase) throws IOException {
		String screenshotPath = login_the_page.captureScreenshot(driver, "ExtractionError_" + xpath.hashCode());
		testcase.log(Status.WARNING, "⚠️ Failed to extract value for XPath: " + xpath + " | " + e.getMessage(),
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
	}

	public static void compareField(String fieldName, String expected, String actual) throws IOException {
		if (expected.equals(actual)) {
			testcase.log(Status.PASS, fieldName + " matched. Value: " + actual);
		} else {
			String screenshotPath = captureScreenshot(driver, fieldName.replace(" ", "_") + "_Mismatch");
			testcase.fail(fieldName + " mismatch. Expected: " + expected + ", Actual: " + actual,
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			// MediaEntityBuilder - utility class provided by Extent Reports that lets you
			// attach rich media—like screenshots, screen recordings, or even logs—to your
			// report entries.
		}
	}

	public static void safeClick(By locator) {
		int attempts = 0;
		while (attempts < 5) {
			try {
				WebElement element = waitMed.until(ExpectedConditions.presenceOfElementLocated(locator));
				waitMed.until(ExpectedConditions.elementToBeClickable(element));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

				// testcase.log(Status.PASS, "Clicked successfully on attempt #" + (attempts +
				// 1));
				return;
			} catch (StaleElementReferenceException | TimeoutException | ElementClickInterceptedException e) {
				testcase.log(Status.WARNING, "Retrying click → " + e.getClass().getSimpleName());
				attempts++;
				try {
					Thread.sleep(1000);
				} catch (InterruptedException ignored) {
				}
			}
		}
		testcase.log(Status.FAIL, "Failed to click element after 5 attempts: " + locator.toString());
	}

	public static void dashboardActivities(ITestContext context) throws Exception {

		allJobsMenu();
  //  	checkEnvandComparefield(context);
		
	}
	
	
	public static void checkEnvandComparefield(ITestContext context) throws Exception {
		
		String env = ConfigReader.get("environment").toUpperCase();

		switch (env) {
		case "LIVE":
			validateJobDetailsLive();
			compareTradeUserPrices();
			saveButton();
			mainSavebtn();
			break;

		case "TEST":
			testcase.log(Status.SKIP, "Validating fields are skipped for final testing");
			break;

		case "LOCAL":

			break;

		default:
			throw new Exception("Invalid environment in config.properties");
		}

		
	}

}
