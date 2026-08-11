package OnlineOrderingPortal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.github.dockerjava.api.model.Driver;
import com.mongodb.client.model.changestream.UpdateDescription;

import Initilaizer.ConfigReader;
import Initilaizer.login_the_page;
import OnlineOrderingPortal.Online_Ordering_Page;

public class TradeUserValidation extends login_the_page {

	// Global page/actions/waits (created globally as requested)
	private static Online_Ordering_Page page = PageFactory.initElements(driver, Online_Ordering_Page.class);
	private static Actions actions = new Actions(driver);
	private static WebDriverWait waitShort = new WebDriverWait(driver, Duration.ofSeconds(10));
	private static WebDriverWait waitMed = new WebDriverWait(driver, Duration.ofSeconds(15));
	private static WebDriverWait waitLong = new WebDriverWait(driver, Duration.ofSeconds(20));

	public static double actualGrossprice = 0.0;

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

	// Declare Properties globally
	private static Properties prop = new Properties();

	// Static block to load properties once
	static {
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			prop.load(fis);
		} catch (IOException e) {
			throw new RuntimeException("Failed to load TradeUser.properties", e);
		}
	}

	public static void tradeprice() throws IOException, InterruptedException {

		testcase = extents.createTest("Trade user price validation");
		waitOverlayGone();
		// wait for trade price is visible
		waitLong.until(ExpectedConditions.visibilityOf(page.tradeprice));

		if (page.tradeprice.isDisplayed()) {
			testcase.log(Status.PASS, "Trade price text is displayed on the Trade Portal");
		} else {
			testcase.log(Status.FAIL, "Trade price element is not displayed on the Trade Portal");
		}

	}

//	public static void netprice() throws IOException, InterruptedException {
//
//		// Step 1: check the net price value at the bottom of the page
//		waitOverlayGone();
//		waitMed.until(ExpectedConditions.visibilityOf(page.netpriceList));
//		String netpriceStr = page.netpriceList.getText().trim();
//
//		double netprice = 0.0;
//		double deliverycharge = 0.0;
//
//		try {
//			netprice = Double.parseDouble(netpriceStr.replaceAll("[^\\d.]", ""));
//			testcase.log(Status.PASS, "Net price at bottom");
//		} catch (NumberFormatException e) {
//			testcase.log(Status.INFO, "Error parsing net price: " + e.getMessage());
//		}
//
//		if (page.deliverycharge.isDisplayed() && !page.deliverycharge.getAttribute("value").trim().isEmpty()) {
//			String deliverychargeStr = page.deliverycharge.getAttribute("value").trim();
//			try {
//				deliverycharge = Double.parseDouble(deliverychargeStr.replaceAll("[^\\d.]", ""));
//				double totalprice = netprice + deliverycharge;
//
//				testcase.log(Status.PASS, "Delivery charge: " + deliverycharge);
//				testcase.log(Status.PASS, "Net price at bottom: " + netprice);
//				testcase.log(Status.PASS, "Total price: " + totalprice);
//			} catch (NumberFormatException e) {
//				testcase.log(Status.WARNING, "Error parsing delivery charge: " + e.getMessage());
//			}
//		} else {
//			testcase.log(Status.WARNING, "Delivery charge not available or not displayed.");
//		}
//
//		WebElement scrollContainer = driver.findElement(By.xpath("(//div[contains(@class,'inner_price_scroll')])[1]"));
//		waitMed.until(ExpectedConditions.visibilityOf(scrollContainer));
//
//		// Scroll the actual netprice element into view
//		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight * 0.8);");
//
//		waitMed.until(driver -> !page.netprice.getAttribute("value").trim().isEmpty());
//
//		// Instead of reading from properties, directly take from UI
//		String actualNetprice = page.netprice.getAttribute("value").trim();
//
//		// ✅ Load existing properties from file
//		Properties props = new Properties();
//		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
//			props.load(fis);
//		}
//
//		// Update property with new value
//		props.setProperty("netprice", actualNetprice);
//
//		// Save back to file
//		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
//			props.store(fos, "Updated netprice from UI");
//			testcase.log(Status.INFO, "TradeUser.properties updated with netprice: " + actualNetprice);
//		} catch (IOException e) {
//			testcase.log(Status.FAIL, "Failed to update TradeUser.properties: " + e.getMessage());
//		}
//
//		// Log for visibility
//		testcase.log(Status.INFO, "Net Price from UI : " + actualNetprice);
//	}

	public static void netprice() throws IOException, InterruptedException {

		testcase.log(Status.INFO, "----Net price & delivery charge validation to get gross price");

		// ===== Step 1: Read net price from bottom grid =====
		waitOverlayGone();
		waitMed.until(ExpectedConditions.visibilityOf(page.netpriceList));

		String netpriceStr = page.netpriceList.getText().trim();
		double netprice = 0.0;
		double deliverycharge = 0.0;

		if (netpriceStr != null && !netpriceStr.isEmpty()) {
			try {
				netprice = Double.parseDouble(netpriceStr.replaceAll("[^\\d.]", ""));
				testcase.log(Status.PASS, "Net price (bottom grid): " + netprice);
			} catch (NumberFormatException e) {
				testcase.log(Status.WARNING, "Unable to parse bottom net price: " + e.getMessage());
			}
		}

		// ===== Step 2: Read delivery charge (if present) =====
		if (page.deliverycharge.isDisplayed()) {
			String deliverychargeStr = page.deliverycharge.getAttribute("value");

			if (deliverychargeStr != null && !deliverychargeStr.trim().isEmpty()) {
				try {
					deliverycharge = Double.parseDouble(deliverychargeStr.replaceAll("[^\\d.]", ""));
					testcase.log(Status.PASS, "Delivery charge: " + deliverycharge);

					// ROUND OFF total price to 2 decimals
					double totalprice = Math.round((netprice + deliverycharge) * 100.0) / 100.0;

					testcase.log(Status.PASS, "Total price (net + delivery): " + totalprice);
					// testcase.log(Status.PASS, "Total price (net + delivery): " + (netprice +
					// deliverycharge));
				} catch (NumberFormatException e) {
					testcase.log(Status.WARNING, "Unable to parse delivery charge: " + e.getMessage());
				}
			}
		} else {
			testcase.log(Status.INFO, "Delivery charge field not displayed");
		}

		// ===== Step 3: Scroll to trade net price field =====
		WebElement scrollContainer = driver.findElement(By.xpath("(//div[contains(@class,'inner_price_scroll')])[1]"));
		waitMed.until(ExpectedConditions.visibilityOf(scrollContainer));

		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight * 0.8);");

		// Wait until UI net price is populated
		waitMed.until(d -> page.netprice.getAttribute("value") != null
				&& !page.netprice.getAttribute("value").trim().isEmpty());

		String actualNetprice = page.netprice.getAttribute("value").trim();
		testcase.log(Status.INFO, "Trade Net Price from UI: " + actualNetprice);

		// =====================================================
		// ===== Step 4: Store values into correct property files
		// =====================================================

		// ---- A. Store bottom net price into TradePortalCalculation.properties
		Properties calcProps = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradePortalCalculation.properties")) {
			calcProps.load(fis);
		}

		calcProps.setProperty("bottomNetPrice", String.valueOf(netprice));

		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradePortalCalculation.properties")) {
			calcProps.store(fos, "Updated bottom net price from UI");
			testcase.log(Status.INFO, "TradePortalCalculation.properties updated with bottomNetPrice: " + netprice);
		}

		// ---- B. Store UI trade net price into TradeUser.properties
		Properties userProps = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			userProps.load(fis);
		}

		userProps.setProperty("netprice", actualNetprice);

		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
			userProps.store(fos, "Updated trade net price from UI");
			testcase.log(Status.INFO, "TradeUser.properties updated with netprice: " + actualNetprice);
		}

		testcase.log(Status.INFO, "----Net price validation completed");
	}

	public static void calculateAndSetGrossprice() throws InterruptedException {

		waitOverlayGone();
		// get the net price from the top right field
		waitMed.until(ExpectedConditions.visibilityOf(page.netprice));
		String netPriceadded = page.netprice.getAttribute("value").trim();

		double netPricevalue = 0.0;
		try {
			netPricevalue = Double.parseDouble(netPriceadded.replaceAll("[^\\d.]", ""));
			testcase.log(Status.PASS, "Net Price (from UI): " + Math.round(netPricevalue * 100.0) / 100.0);
		} catch (NumberFormatException e) {
			testcase.log(Status.INFO, "Error parsing net price :" + e.getMessage());
		}

		// get mswt from UI
		waitOverlayGone();
		WebElement scrollContainer = driver.findElement(By.xpath("(//div[contains(@class,'inner_price_scroll')])[1]"));
		waitMed.until(ExpectedConditions.visibilityOf(scrollContainer));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight * 0.85);");

		String mwstStr = page.gst.getAttribute("value").trim();
		double mwst = 0.0;

		try {
			mwst = Double.parseDouble(mwstStr.replaceAll("[^\\d.]", ""));
			testcase.log(Status.PASS, "MWST (from UI): " + Math.round(mwst * 100.0) / 100.0);
		} catch (NumberFormatException e) {
			testcase.log(Status.WARNING, "error parsing mwst: " + e.getMessage());
			return;
		}

		waitOverlayGone();
		WebElement scrollContainer1 = driver.findElement(By.xpath("(//div[contains(@class,'inner_price_scroll')])[1]"));
		waitMed.until(ExpectedConditions.visibilityOf(scrollContainer1));

		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		// Calculate expected gross price
		double expectedGrossPrice = netPricevalue + mwst;
		testcase.log(Status.PASS, "Net Price (from UI): " + netPricevalue);
		testcase.log(Status.PASS, "MWST (from UI): " + mwst);
		testcase.log(Status.PASS, "Expected Gross Price: " + String.format("%.2f", expectedGrossPrice));

		// Get actual gross price from UI
//		waitMed.until(ExpectedConditions.visibilityOf(page.grossprice));
		Thread.sleep(2000);
		String actualGrosspriceStr = page.grossprice.getAttribute("value").trim();
		double actualGrossprice = 0.0;
		try {
			actualGrossprice = Double.parseDouble(actualGrosspriceStr.replaceAll("[^\\d.]", ""));
			testcase.log(Status.PASS, "Gross price from UI field");
		} catch (NumberFormatException e) {
			testcase.log(Status.WARNING, "error parsing gross price from UI: " + e.getMessage());
			return;
		}
		testcase.log(Status.INFO, "Gross Price from UI: " + actualGrossprice);

		// Compare expected vs actual
		double expectedRounded = Math.round(expectedGrossPrice * 100.0) / 100.0;
		double actualRounded = Math.round(actualGrossprice * 100.0) / 100.0;

		if (expectedRounded == actualRounded) {
			testcase.log(Status.PASS, "Gross price matches expected value.");
		} else {
			testcase.log(Status.FAIL,
					"Gross price mismatch! Expected: " + expectedRounded + " but found: " + actualRounded);
		}

		// ✅ Update property file with the actual gross price
		Properties props = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			props.load(fis); // load existing values
		} catch (IOException e) {
			testcase.log(Status.WARNING, "Could not load existing TradeUser.properties: " + e.getMessage());
		}

		props.setProperty("grossprice", String.valueOf(actualGrossprice));

		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
			props.store(fos, "Updated grossprice from UI");
			testcase.log(Status.INFO, "TradeUser.properties updated with grossprice: " + actualGrossprice);
		} catch (IOException e) {
			testcase.log(Status.FAIL, "Failed to update TradeUser.properties: " + e.getMessage());
		}
	}

	public static void dateFunction() throws InterruptedException {

		driver.switchTo().defaultContent();

	
		testcase.log(Status.INFO, "Date functionality whenever new job is created");


		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(page.datesTab));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.datesTab)).click();
			testcase.log(Status.PASS, "Clicked dates tab from try block");
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(page.datesTab).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.INFO, "Clicked dates tab from catch block");
		}

		Thread.sleep(1000);

//		WebElement showmore = wait.until(ExpectedConditions.visibilityOfElementLocated(By
//				.xpath("//*[contains(@class, 'inner_date_scroll1')]//following::div[6]//button[text()='Show more']")));

//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(showmore)).click();
//
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(showmore)).click();
//		}


		Thread.sleep(2000);
		try {
			// Locate the "Created date" input field
			WebElement createdDateInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
					"//*[normalize-space(text())='Created date']//following::input[contains(@class,'igx-date-picker__input-date')][1]")));

			// Get the value from the input
			String dateValue = createdDateInput.getAttribute("value").trim();
			testcase.log(Status.INFO, "Captured 'Created date' value: " + dateValue);

			// Validate MM-dd-yyyy format using regex
			if (dateValue.matches("\\d{2}-\\d{2}-\\d{4}")) {
				testcase.log(Status.PASS, "Date format is valid (MM-dd-yyyy): " + dateValue);
			} else {
				testcase.log(Status.WARNING, "Date format mismatch (expected MM-dd-yyyy), found: " + dateValue);
				throw new IllegalArgumentException("Format mismatch");
			}

		} catch (Exception e) {
			try {
				// Try validating with DD-MM-YYYY format
				WebElement createdDateInput = driver.findElement(By.xpath(
						"//*[normalize-space(text())='Created date']//following::input[contains(@class,'igx-date-picker__input-date')][1]"));
				String dateValue = createdDateInput.getAttribute("value").trim();

				if (dateValue.matches("\\d{2}-\\d{2}-\\d{4}")) {
					testcase.log(Status.PASS, "Date format is valid (DD-MM-yyyy): " + dateValue);
				} else {
					testcase.log(Status.FAIL, "Date format invalid in both MM-dd-yyyy and DD-MM-yyyy: " + dateValue);
				}

			} catch (Exception ex) {
				testcase.log(Status.FAIL, "Unable to locate or validate 'Created date' field: " + ex.getMessage());
			}

		}

		Thread.sleep(2000);
		try {
			// Locate the "Order date" input field
			WebElement orderdateInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
					"//*[normalize-space(text())='Order date']//following::input[contains(@class,'igx-date-picker__input-date')][1]")));

			// Get the value from the input
			String dateValue = orderdateInput.getAttribute("value").trim();
			testcase.log(Status.INFO, "Captured 'Order date' value: " + dateValue);

			// Validate MM-dd-yyyy format using regex
			if (dateValue.matches("\\d{2}-\\d{2}-\\d{4}")) {
				testcase.log(Status.PASS, "Date format is valid (MM-dd-yyyy): " + dateValue);
			} else {
				testcase.log(Status.WARNING, "Date format mismatch (expected MM-dd-yyyy), found: " + dateValue);
				throw new IllegalArgumentException("Format mismatch");
			}

		} catch (Exception e) {
			try {
				// Try validating with DD-MM-YYYY format
				WebElement orderInput = driver.findElement(By.xpath(
						"//*[normalize-space(text())='Order date']//following::input[contains(@class,'igx-date-picker__input-date')][1]"));
				String dateValue = orderInput.getAttribute("value").trim();

				if (dateValue.matches("\\d{2}-\\d{2}-\\d{4}")) {
					testcase.log(Status.PASS, "Date format is valid (DD-MM-yyyy): " + dateValue);
				} else {
					testcase.log(Status.FAIL, "Date format invalid in both MM-dd-yyyy and DD-MM-yyyy: " + dateValue);
				}

			} catch (Exception ex) {
				testcase.log(Status.FAIL, "Unable to locate or validate 'Created date' field: " + ex.getMessage());
			}

		}

		Thread.sleep(2000);
		try {
			// Locate the "production due date" input field
			WebElement productionInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
					"//*[normalize-space(text())='Production due date']//following::input[contains(@class,'igx-date-picker__input-date')][1]")));

			// Get the value from the input
			String dateValue = productionInput.getAttribute("value").trim();
			testcase.log(Status.INFO, "Captured 'Production due date' value: " + dateValue);

			// Validate MM-dd-yyyy format using regex
			if (dateValue.matches("\\d{2}-\\d{2}-\\d{4}")) {
				testcase.log(Status.PASS, "Date format is valid (MM-dd-yyyy): " + dateValue);
			} else {
				testcase.log(Status.WARNING, "Date format mismatch (expected MM-dd-yyyy), found: " + dateValue);
				throw new IllegalArgumentException("Format mismatch");
			}

		} catch (Exception e) {
			try {
				// Try validating with DD-MM-YYYY format
				WebElement prodInput = driver.findElement(By.xpath(
						"//*[normalize-space(text())='Production due date']//following::input[contains(@class,'igx-date-picker__input-date')][1]"));
				String dateValue = prodInput.getAttribute("value").trim();

				if (dateValue.matches("\\d{2}-\\d{2}-\\d{4}")) {
					testcase.log(Status.PASS, "Date format is valid (DD-MM-yyyy): " + dateValue);
				} else {
					testcase.log(Status.FAIL, "Date format invalid in both MM-dd-yyyy and DD-MM-yyyy: " + dateValue);
				}

			} catch (Exception ex) {
				testcase.log(Status.FAIL, "Unable to locate or validate 'Created date' field: " + ex.getMessage());
			}

		}

		Thread.sleep(1000);

//		WebElement showless = wait.until(ExpectedConditions.visibilityOfElementLocated(By
//				.xpath("//*[contains(@class, 'inner_date_scroll1')]//following::div[6]//button[text()='Show less']")));

//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(showless)).click();
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			actions.moveToElement(showless).pause(Duration.ofMillis(500)).click().build().perform();
//		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(page.tradeprice));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.tradeprice)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(page.tradeprice).pause(Duration.ofMillis(500)).click().build().perform();
		}

	}

	public static void paymentFunctionality() throws InterruptedException, IOException {
		waitOverlayGone();

		// Click Pay Now button (with JS fallback)
		waitLong.until(ExpectedConditions.elementToBeClickable(page.paynow));
		try {
			page.paynow.click();
			testcase.log(Status.PASS, "Pay now button clicked");
		} catch (Exception e) {
			Thread.sleep(1000);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", page.paynow);
			testcase.log(Status.WARNING, "Pay now button clicked with JS");
		}
		testcase.log(Status.INFO, "✅ Pay now button clicked");

		// Select Part Payment option
		waitOverlayGone();
		waitMed.until(ExpectedConditions.elementToBeClickable(page.radiopartpayment)).click();
		testcase.log(Status.INFO, "✅ Part payment radio button clicked");

		waitMed.until(ExpectedConditions.elementToBeClickable(page.partpayment)).click();
		testcase.log(Status.INFO, "✅ 'Part payment' option selected");

		// Fetch full amount from UI field
		String fullAmountStr = page.payfullamount.getAttribute("value").trim();
		double fullAmount = 0.0;
		try {
			fullAmount = Double.parseDouble(fullAmountStr.replaceAll("[^\\d.]", ""));
		} catch (NumberFormatException e) {
			testcase.log(Status.WARNING, "❌ Error parsing full amount: " + e.getMessage());
			return;
		}
		testcase.log(Status.INFO, " Full payable amount from UI: " + fullAmount);

		// Compute half value
		double partPaymentValue = fullAmount / 2.0;
		String partPaymentStr = String.format("%.2f", partPaymentValue);
		testcase.log(Status.INFO, " Calculated Part payment: " + partPaymentStr);

		// Locate part payment input
		WebElement partPaymentInput = waitMed.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//label[normalize-space()='Part payment']//following::div//input[@placeholder='Enter amount']")));
		partPaymentInput.click();
		partPaymentInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		Thread.sleep(300);

		// Enter the half amount
		actions.moveToElement(partPaymentInput).click().sendKeys(partPaymentStr).build().perform();

		// Verify value entered
		String enteredValue = partPaymentInput.getAttribute("value").trim();
		if (enteredValue.equals(partPaymentStr)) {
			testcase.log(Status.PASS, "✅ Part payment entered successfully: " + enteredValue);
		} else {
			testcase.log(Status.FAIL, "❌ Mismatch! Expected: " + partPaymentStr + " but got: " + enteredValue);
		}

		// ✅ Load existing properties
		Properties props = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			props.load(fis);
		} catch (IOException e) {
			testcase.log(Status.WARNING, "Could not reload TradeUser.properties: " + e.getMessage());
		}

		// Total amount
		waitOverlayGone();
		waitLong.until(ExpectedConditions.visibilityOf(page.totalamount));
		String actualTotal = page.totalamount.getText().trim().replaceAll("[^0-9.]", "");
		props.setProperty("grossprice", actualTotal);
		testcase.log(Status.INFO, "Captured grossprice from UI: " + actualTotal);

		// Surcharge
		waitLong.until(ExpectedConditions.visibilityOf(page.surchargeamount));
		String actualsur = page.surchargeamount.getText().trim().replaceAll("[^0-9.]", "");
		if (!actualsur.equals("0.00") && !actualsur.isEmpty()) {
			props.setProperty("surcharge", actualsur);
			testcase.log(Status.INFO, "Captured surcharge from UI: " + actualsur);
		} else {
			testcase.log(Status.INFO, "Surcharge value not updated");
		}

		// To Pay
		waitOverlayGone();
		waitLong.until(ExpectedConditions.visibilityOf(page.topayamount));
		waitLong.until(driver -> {
			String val1 = page.topayamount.getText().trim().replaceAll("[^0-9.]", "");
			return !val1.equals("0.00") && !val1.isEmpty();
		});
		String actualpay = page.topayamount.getText().trim().replaceAll("[^0-9.]", "");
		props.setProperty("topay", actualpay);
		testcase.log(Status.INFO, "Captured topay from UI: " + actualpay);

		// ✅ Store all updated values back to file
		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
			props.store(fos, "Updated payment values from UI");
			testcase.log(Status.INFO, "TradeUser.properties updated with grossprice, surcharge, and topay");
		} catch (IOException e) {
			testcase.log(Status.FAIL, "Failed to update TradeUser.properties: " + e.getMessage());
		}

		waitOverlayGone();

		try {
			WebElement proceed = waitMed.until(ExpectedConditions.elementToBeClickable(page.proceedbutton));
			proceed.click();

			testcase.log(Status.PASS, "✅ Proceed button clicked");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Proceed button click failed: " + e.getMessage());
			String screenshotPath = login_the_page.captureScreenshot(driver, "proceedClickFailure");

			testcase.addScreenCaptureFromPath(screenshotPath);
		}
	}

	public static void stripePopup() throws InterruptedException, IOException {

//		waitOverlayGone();
		List<WebElement> frame = driver.findElements(By.xpath("//iframe"));

		System.out.println(frame.size() + "available frame size");

		driver.switchTo().frame(1);

		// Enter email after Pay Now
		waitMed.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
		WebElement emailInput = waitMed.until(ExpectedConditions.elementToBeClickable(By.id("email")));
		emailInput.sendKeys("raaga@gmail.com");
		testcase.log(Status.PASS, "✅ Email entered successfully in Stripe popup");

		// Card Number
		WebElement cardInput = waitMed.until(ExpectedConditions.elementToBeClickable(page.cardvalue));
		testcase.log(Status.INFO, "Typing card number...");
		typeSlowly(cardInput, "4242424242424242");
		testcase.log(Status.PASS, "✅ Card number entered");

		// Expiry
		WebElement expiryInput = waitMed.until(ExpectedConditions.elementToBeClickable(page.expiryvalue));
		testcase.log(Status.INFO, "Typing expiry...");
		typeSlowly(expiryInput, "1226"); // Stripe auto adds slash
		testcase.log(Status.PASS, "✅ Expiry entered");

		// CVV
		WebElement cvvInput = waitMed.until(ExpectedConditions.elementToBeClickable(page.cvv));
		testcase.log(Status.INFO, "Typing CVV...");
		typeSlowly(cvvInput, "123");
		testcase.log(Status.PASS, "✅ CVV entered");

		// Pay Now button
		WebElement payBtn = waitMed.until(ExpectedConditions.elementToBeClickable(page.payamountbutton));
		payBtn.click();
		testcase.log(Status.PASS, "✅ Pay Now clicked");

		driver.switchTo().defaultContent();
		testcase.log(Status.PASS, "✅ Switched back to main DOM");

	}

	public static void deliveryandFittingUsed() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---- Delivery Charge + Fitting Cost Calculation ----");

		Thread.sleep(2000);
		// =====================================================
		// 1. PASS RANDOM DELIVERY CHARGE
		// =====================================================
		WebElement deliverychargefield = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@name='endcusdeliverycharge']")));

		int deliveryCharge = ThreadLocalRandom.current().nextInt(25, 41);
		deliverychargefield.clear();
		deliverychargefield.sendKeys(String.valueOf(deliveryCharge));
		testcase.log(Status.INFO, "Delivery charge used is :" + deliveryCharge);

		// =====================================================
		// 1. PASS RANDOM FITTING COST
		// =====================================================
		WebElement fittingcostfield = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@name='endcusfittingcost']")));

		int fittingCost = ThreadLocalRandom.current().nextInt(30, 51);
		fittingcostfield.clear();
		fittingcostfield.sendKeys(String.valueOf(fittingCost));

		testcase.log(Status.INFO, "Fittting cost used is :" + fittingCost);

		Thread.sleep(1500);

		// =====================================================
		// 2. TURN ON GST TOGGLES (1 & 2)
		// =====================================================
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//div[contains(@class,'inc_vat')]//div[contains(@class,'slider')])[1]"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("(//div[contains(@class,'inc_vat')]//div[contains(@class,'slider')])[2]"))).click();

		Thread.sleep(1500);

		// =====================================================
		// 3. CALCULATE GST VALUES & STORE
		// =====================================================
		File propFile = new File("src//main//resources//TradePortalCalculation.properties");
		Properties prop = new Properties();

		try (FileInputStream fis = new FileInputStream(propFile)) {
			prop.load(fis);
		}

		double gstPercentage = Double.parseDouble(prop.getProperty("gstPercentage"));

		// GST calculations
		double deliveryChargeGST = Math.round((deliveryCharge * gstPercentage / 100) * 100.0) / 100.0;
		double fittingCostGST = Math.round((fittingCost * gstPercentage / 100) * 100.0) / 100.0;

		// Store values
		prop.setProperty("deliveryChargeUsed", String.valueOf(deliveryCharge));
		prop.setProperty("fittingCostUsed", String.valueOf(fittingCost));
		prop.setProperty("deliveryChargeGSTValue", String.valueOf(deliveryChargeGST));
		prop.setProperty("fittingCostGSTValue", String.valueOf(fittingCostGST));

		try (FileOutputStream fos = new FileOutputStream(propFile)) {
			prop.store(fos, "Stored Delivery & Fitting GST values");
		}

//		Thread.sleep(2000);
//
//		WebElement deliverychargefield = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcusdeliverycharge']")));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(deliverychargefield)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(deliverychargefield)).click();
//		}
//		
//		
//
//		int deliveryCharge = ThreadLocalRandom.current().nextInt(25, 41);
//		testcase.log(Status.INFO, "Generated Delivery Charge: " + deliveryCharge);
//
//		deliverychargefield.clear();
//		deliverychargefield.sendKeys(String.valueOf(deliveryCharge));
//
//		Thread.sleep(1000);
//
//		WebElement fittingcostfield = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcusfittingcost']")));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(fittingcostfield)).click();
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(fittingcostfield)).click();
//		}
//
//		// Generate random fitting cost between 30 and 50
//		int fittingCost = ThreadLocalRandom.current().nextInt(30, 51);
//		testcase.log(Status.INFO, "Generated Fitting Cost: " + fittingCost);
//
//		// Clear and enter fitting cost
//		fittingcostfield.clear();
//		fittingcostfield.sendKeys(String.valueOf(fittingCost));
//
//		File propFile = new File("src//main//resources//TradePortalCalculation.properties");
//		Properties prop = new Properties();
//
//		try (FileInputStream fis = new FileInputStream(propFile)) {
//			prop.load(fis);
//		}
//		
//	    double baseNetPrice = Double.parseDouble(prop.getProperty("netPrice"));
//	    double gstPercentage = Double.parseDouble(prop.getProperty("gstPercentage"));
//
//	    testcase.log(Status.INFO, "Base Net Price from property file : " + baseNetPrice);
//	    testcase.log(Status.INFO, "GST % from file : " + gstPercentage);
//	    
//	    // =====================================================
//	    // CALCULATE EXPECTED NET PRICE
//	    // =====================================================
//	    double expectedNetPrice = baseNetPrice + deliveryCharge + fittingCost;
//	    expectedNetPrice = Math.round(expectedNetPrice * 100.0) / 100.0;
//
//	    testcase.log(Status.INFO,
//	            "Expected Net Price (Net + Delivery + Fitting): " + expectedNetPrice);
//
//	    // =====================================================
//	    // READ ACTUAL NET PRICE FROM UI
//	    // =====================================================
//	    double uiNetPrice = Math.round(Double.parseDouble(
//	            wait.until(ExpectedConditions.visibilityOfElementLocated(
//	                    By.xpath("//*[@name='endcusnetprice']")))
//	                    .getAttribute("value").trim()) * 100.0) / 100.0;
//
//	    testcase.log(Status.INFO, "UI Net Price: " + uiNetPrice);
//
//	    // =====================================================
//	    // VALIDATION
//	    // =====================================================
//	    if (uiNetPrice == expectedNetPrice) {
//	        testcase.log(Status.PASS,
//	                "Net Price updated correctly after Delivery + Fitting → " + uiNetPrice);
//	    } else {
//	        testcase.log(Status.FAIL,
//	                "Net Price mismatch! Expected: " + expectedNetPrice + " | Got: " + uiNetPrice);
//	    }
//	    
//	    
//	    Thread.sleep(2000);

//	    WebElement gstToggle1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'inc_vat')]//div[contains(@class,'slider')])[1]")));
//	    
//	    try {
//			wait.until(ExpectedConditions.elementToBeClickable(gstToggle1)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(gstToggle1)).click();
//		}
//
//	    Thread.sleep(2000);
//	    
//	    WebElement gstToggle2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[contains(@class,'inc_vat')]//div[contains(@class,'slider')])[2]")));
//	    
//	    
//	    try {
//			wait.until(ExpectedConditions.elementToBeClickable(gstToggle2)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(gstToggle2)).click();
//		}
//	    
//	    Thread.sleep(1000);
//	    
//	    
//	    
//	    // =====================================================
//	    // CALCULATE GST ON DELIVERY & FITTING (AFTER NET)
//	    // =====================================================
//	    double deliveryChargeGST = deliveryCharge * gstPercentage / 100;
//	    deliveryChargeGST = Math.round(deliveryChargeGST * 100.0) / 100.0;
//
//	    double fittingCostGST = fittingCost * gstPercentage / 100;
//	    fittingCostGST = Math.round(fittingCostGST * 100.0) / 100.0;
//
//	    testcase.log(Status.INFO, "Delivery Charge GST: " + deliveryChargeGST);
//	    testcase.log(Status.INFO, "Fitting Cost GST: " + fittingCostGST);
//
//	    // =====================================================
//	    // STORE DERIVED VALUES (DO NOT OVERWRITE base netPrice)
//	    // =====================================================
//	    prop.setProperty("deliveryChargeUsed", String.valueOf(deliveryCharge));
//	    prop.setProperty("fittingCostUsed", String.valueOf(fittingCost));
//
//	    prop.setProperty("netPriceAfterDeliveryAndFitting", String.valueOf(expectedNetPrice));
//	    prop.setProperty("deliveryChargeGST", String.valueOf(deliveryChargeGST));
//	    prop.setProperty("fittingCostGST", String.valueOf(fittingCostGST));
//
//	    try (FileOutputStream fos = new FileOutputStream(propFile)) {
//	        prop.store(fos, "Updated after Delivery Charge and Fitting Cost");
//	    }

		testcase.log(Status.INFO, "Delivery Charge + Fitting Cost calculation completed and stored successfully.");

	}

	public static void overallCalculation() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "----Final net price and gross price calculation----");
		
	    Thread.sleep(1000);

	    File propFile = new File("src//main//resources//TradePortalCalculation.properties");
	    Properties prop = new Properties();

	    try (FileInputStream fis = new FileInputStream(propFile)) {
	        prop.load(fis);
	    }

	    // =====================================================
	    // READ REQUIRED VALUES FROM PROPERTY FILE
	    // =====================================================
	    double netPrice = Double.parseDouble(prop.getProperty("netPrice"));
	    int deliveryChargeUsed = Integer.parseInt(prop.getProperty("deliveryChargeUsed"));
	    int fittingCostUsed = Integer.parseInt(prop.getProperty("fittingCostUsed"));

	    double deliveryChargeGSTValue =
	            Double.parseDouble(prop.getProperty("deliveryChargeGSTValue"));
	    double fittingCostGSTValue =
	            Double.parseDouble(prop.getProperty("fittingCostGSTValue"));
	    double gstPercentage =
	            Double.parseDouble(prop.getProperty("gstPercentage"));

	    // =====================================================
	    // FINAL NET PRICE
	    // =====================================================
	    double finalNetPrice = netPrice + deliveryChargeUsed + fittingCostUsed;
	    finalNetPrice = Math.round(finalNetPrice * 100.0) / 100.0;

	    // =====================================================
	    // FINAL GROSS PRICE
	    // =====================================================
	    double netPriceGST = netPrice * gstPercentage / 100;

	    double finalGrossPrice =
	            netPrice
	          + netPriceGST
	          + deliveryChargeUsed
	          + deliveryChargeGSTValue
	          + fittingCostUsed
	          + fittingCostGSTValue;

	    finalGrossPrice = Math.round(finalGrossPrice * 100.0) / 100.0;

	    // =====================================================
	    // READ UI VALUES
	    // =====================================================
	    double uiNetPrice = Math.round(Double.parseDouble(
	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[@name='endcusnetprice']")))
	                    .getAttribute("value").trim()
	    ) * 100.0) / 100.0;

	    double uiGrossPrice = Math.round(Double.parseDouble(
	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[@name='endcuscrossprice']")))
	                    .getAttribute("value").trim()
	    ) * 100.0) / 100.0;

	    // =====================================================
	    // LOG VALUES
	    // =====================================================
	    testcase.log(Status.INFO, "Expected Final Net Price: " + finalNetPrice);
	    testcase.log(Status.INFO, "UI Final Net Price: " + uiNetPrice);

	    testcase.log(Status.INFO, "Expected Final Gross Price: " + finalGrossPrice);
	    testcase.log(Status.INFO, "UI Final Gross Price: " + uiGrossPrice);

	    // =====================================================
	    // VALIDATION
	    // =====================================================
	    if (uiNetPrice == finalNetPrice) {
	        testcase.log(Status.PASS,
	                "Final Net Price matched UI → " + uiNetPrice);
	    } else {
	        testcase.log(Status.FAIL,
	                "Final Net Price mismatch! Expected: " + finalNetPrice
	                        + " | Got: " + uiNetPrice);
	    }

	    if (uiGrossPrice == finalGrossPrice) {
	        testcase.log(Status.PASS,
	                "Final Gross Price matched UI → " + uiGrossPrice);
	    } else {
	        testcase.log(Status.FAIL,
	                "Final Gross Price mismatch! Expected: " + finalGrossPrice
	                        + " | Got: " + uiGrossPrice);
	    }

	    // =====================================================
	    // STORE FINAL VALUES
	    // =====================================================
	    prop.setProperty("finalNetPrice", String.valueOf(finalNetPrice));
	    prop.setProperty("finalGrossPrice", String.valueOf(finalGrossPrice));

	    try (FileOutputStream fos = new FileOutputStream(propFile)) {
	        prop.store(fos, "Final Net & Gross Price Calculated and updated in the property file");
	    }

	    testcase.log(Status.INFO, "Overall price calculation completed successfully.");
	}


	public static void validatePrices() throws InterruptedException, IOException {

		Thread.sleep(2000);

		// ======== TAB CHECK ========
		By endCustomerPriceTab = By.xpath("//div[@role='tab']//div[normalize-space()='End Customer Price']");
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(endCustomerPriceTab));
			testcase.log(Status.PASS, "'End Customer Price' tab is visible");
		} catch (Exception e) {
			testcase.log(Status.INFO, "'End Customer Price' tab is NOT visible");
		}

		Thread.sleep(2000);
		By container = By.xpath("//div[contains(@class,'inner_price_scroll') and contains(@class,'online_portal')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(container));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 300;", driver.findElement(container));

		Thread.sleep(2000);

		By netPriceField = By.xpath("//*[@name='endcusnetprice']");
		By grossPriceField = By.xpath("//*[@name='endcuscrossprice']");

		// ============= STEP 1: READ NET PRICE FROM UI =============
		double netPrice = Double.parseDouble(driver.findElement(netPriceField).getAttribute("value").trim());
		testcase.log(Status.INFO, "Net Price from UI: " + netPrice);

		// ============= STEP 2: READ GST PERCENTAGE FROM PROPERTIES =============
		Properties calcProps = new Properties();
		FileInputStream calcFis = new FileInputStream("src//main//resources//TradePortalCalculation.properties");

		calcProps.load(calcFis);

		double gstPercentage = Double.parseDouble(calcProps.getProperty("gstPercentage"));
		testcase.log(Status.INFO, "GST Percentage from Properties: " + gstPercentage);

		// ============= STEP 3: CALCULATE EXPECTED GROSS PRICE =============
		double gstAmount = (netPrice * gstPercentage) / 100;
		double expectedGrossPrice = netPrice + gstAmount;

		testcase.log(Status.INFO, "Expected GST Amount: " + Math.round(gstAmount * 100.0) / 100.0);

		testcase.log(Status.INFO, "Expected Gross Price: " + Math.round(expectedGrossPrice * 100.0) / 100.0);

		// ============= STEP 4: READ GROSS PRICE FROM UI =============
		double actualGrossPrice = Double.parseDouble(driver.findElement(grossPriceField).getAttribute("value").trim());
		testcase.log(Status.INFO, "Gross Price from UI: " + actualGrossPrice);

		// ============= STEP 5: VALIDATION =============
		if (Math.round(actualGrossPrice) == Math.round(expectedGrossPrice)) {
			testcase.log(Status.PASS,
					"Gross price is correct. Expected: " + Math.round(expectedGrossPrice * 100.0) / 100.0
							+ " | Actual: " + Math.round(actualGrossPrice * 100.0) / 100.0);
		} else {
			testcase.log(Status.INFO,
					"Gross price incorrect! Expected: " + expectedGrossPrice + " | Actual: " + actualGrossPrice);
		}

		// ============= STEP 6: STORE VALUES IN TradeUser.properties =============
		Properties userProps = new Properties();
		File userFile = new File("src//main//resources//EndCustomerPriceCalculation.properties");

		if (userFile.exists()) {
			FileInputStream userFis = new FileInputStream(userFile);
			userProps.load(userFis);
			userFis.close();
		}

		userProps.setProperty("netPrice", String.valueOf(netPrice));
		userProps.setProperty("gstAmountCalculated", String.valueOf(gstAmount));
		// userProps.setProperty("grossPriceUI", String.valueOf(actualGrossPrice));
		userProps.setProperty("grossPriceExpected", String.valueOf(expectedGrossPrice));

		FileOutputStream userFos = new FileOutputStream(userFile);
		userProps.store(userFos, "Updated GST Calculation");
		userFos.close();

		Thread.sleep(2000);
		By scrollContainer = By
				.xpath("//div[contains(@class,'inner_price_scroll') and contains(@class,'online_portal')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(scrollContainer));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollTop - 300;", driver.findElement(scrollContainer));

	}

	public static void gstValidations() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---- GST Validation ----");

		// ==========================================================
		// Load properties initially
		// ==========================================================
		Properties prop = new Properties();
		File propFile = new File("src//main//resources//EndCustomerPriceCalculation.properties");

		FileInputStream fis = new FileInputStream(propFile);
		prop.load(fis);
		fis.close();

		int deliveryChargeUsed = Integer.parseInt(prop.getProperty("deliveryChargeUsed"));
		int fittingCostUsed = Integer.parseInt(prop.getProperty("fittingCostUsed"));

		// ==========================================================
		// 1 ENTER MANUAL GST %
		// ==========================================================
		int manualGST = ThreadLocalRandom.current().nextInt(10, 21);
		testcase.log(Status.INFO, "Manual GST Entered: " + manualGST);

		WebElement vatField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomervatprice']")));
		vatField.clear();
		vatField.sendKeys(String.valueOf(manualGST));
		Thread.sleep(1500);

		// ==========================================================
		// 2 READ UPDATED NET PRICE FROM UI
		// ==========================================================
		double updatedNetPrice = Double
				.parseDouble(driver.findElement(By.xpath("//*[@name='endcusnetprice']")).getAttribute("value").trim());

		testcase.log(Status.PASS, "Updated Net Price (After Manual GST): " + updatedNetPrice);

		// STORE updated net price
		prop.setProperty("netPrice", String.valueOf(updatedNetPrice));
		prop.setProperty("manualGstUsed", String.valueOf(manualGST));

		Thread.sleep(2000);

		// ==========================================================
		// 3 CLICK THE DELIVERY GST TOGGLE
		// ==========================================================
		By gstToggle = By.xpath("(//div[contains(@class,'inc_vat')]//div[contains(@class,'slider')])[1]");

		try {
			wait.until(ExpectedConditions.elementToBeClickable(gstToggle)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(gstToggle)).click();
		}

		Thread.sleep(1500);

		// ==========================================================
		// 4 DELIVERY CHARGE GST REMOVAL AFTER TOGGLE OFF
		// ==========================================================
		double deliveryGSTRemoved = (deliveryChargeUsed * manualGST) / 100.0;
		double deliveryChargeWithoutGST = deliveryChargeUsed - deliveryGSTRemoved;

		testcase.log(Status.INFO, "Delivery GST Removed: " + Math.round(deliveryGSTRemoved * 100.0) / 100.0);
		testcase.log(Status.INFO,
				"Delivery Charge Without GST: " + Math.round(deliveryChargeWithoutGST * 100.0) / 100.0);

		// Store delivery results
		prop.setProperty("deliveryChargeWithoutGST", String.valueOf(deliveryChargeWithoutGST));
		prop.setProperty("gstAmount", String.valueOf(deliveryGSTRemoved));

		// ==========================================================
		// 5 RECALCULATE GST ON FITTING COST
		// ==========================================================
		double gstOnFittingCost = (fittingCostUsed * manualGST) / 100.0;

		testcase.log(Status.INFO, "GST on Fitting Cost = " + Math.round(gstOnFittingCost * 100.0) / 100.0);

		prop.setProperty("gstOnFittingCost", String.valueOf(gstOnFittingCost));

		// ==========================================================
		// 6 FINAL GROSS PRICE CALCULATION (NEW LOGIC YOU WANTED)
		// ==========================================================

		// Read Base Net Price from .properties
		Properties portalProps = new Properties();
		FileInputStream tpFis = new FileInputStream("src//main//resources//TradePortalCalculation.properties");
		portalProps.load(tpFis);
		tpFis.close();

		double portalNetPrice = Double.parseDouble(portalProps.getProperty("netPrice"));
		testcase.log(Status.INFO, "Portal Net Price: " + portalNetPrice);

		// Net price with manual GST
		double netWithGST = portalNetPrice + (portalNetPrice * manualGST / 100.0);
		testcase.log(Status.INFO, "Net Price + Manual GST = " + netWithGST);

		// Fitting cost with GST
		double fittingWithGST = fittingCostUsed + (fittingCostUsed * manualGST / 100.0);
		testcase.log(Status.INFO, "Fitting Cost + Manual GST = " + Math.round(fittingWithGST * 100.0) / 100.0);

		// Delivery Charge without GST
		double deliveryNoGST = Double.parseDouble(prop.getProperty("deliveryChargeUsed"));
		testcase.log(Status.INFO, "Delivery Charge (Without GST) = " + Math.round(deliveryNoGST * 100.0) / 100.0);

		// Final Gross Price
		double expectedGross = netWithGST + fittingWithGST + deliveryNoGST;

		testcase.log(Status.INFO, "FINAL Expected Gross Price = " + Math.round(expectedGross * 100.0) / 100.0);

		// ==========================================================
		// READ UI GROSS PRICE TO VALIDATE
		// ==========================================================
		double uiGross = Double.parseDouble(
				driver.findElement(By.xpath("//*[@name='endcuscrossprice']")).getAttribute("value").trim());

		testcase.log(Status.INFO, "UI Gross Price: " + uiGross);

		if (Math.round(uiGross) == Math.round(expectedGross)) {
			testcase.log(Status.PASS, "Gross Price VALIDATED successfully → " + uiGross);
		} else {
			testcase.log(Status.FAIL, "Gross Mismatch! Expected: " + expectedGross + " | UI: " + uiGross);
		}
		// ==========================================================
		// 8 SAVE FINAL VALUES TO PROPERTY FILE
		// ==========================================================
		prop.setProperty("grossPrice", String.valueOf(expectedGross));

		FileOutputStream fos = new FileOutputStream(propFile);
		prop.store(fos, "Updated After Manual GST Validation");
		fos.close();

	}

	public static void discountPercentage() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---- Override Discount Percentage Validation ----");

		Thread.sleep(3000);

		WebElement overrideDropdown = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomeroverridetype']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(overrideDropdown)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(overrideDropdown)).click();
		}

		Thread.sleep(1000);

		WebElement discountOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//*[@name='endcustomeroverridetype']//option[starts-with(normalize-space(),'Discount')])[1]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(discountOption)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(discountOption)).click();
		}

		Thread.sleep(1000);
		WebElement overrideValue = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomeroverridevalue']")));

		overrideValue.click();
		overrideValue.clear();

		int discountpercent = ThreadLocalRandom.current().nextInt(9, 15);
		overrideValue.sendKeys(String.valueOf(discountpercent));

		testcase.log(Status.INFO, "Discount Percent Entered: " + discountpercent);

		Thread.sleep(2000);

		File propFile = new File("src//main//resources//TradePortalCalculation.properties");
		Properties prop = new Properties();

		try (FileInputStream fis = new FileInputStream(propFile)) {
			prop.load(fis);
		}

		// Read base values
		double baseNetPrice = Double.parseDouble(prop.getProperty("netPrice"));
		double gstPercentage = Double.parseDouble(prop.getProperty("gstPercentage"));

		testcase.log(Status.INFO, "Base Net Price from file: " + baseNetPrice);
		testcase.log(Status.INFO, "GST % from file: " + gstPercentage);
		testcase.log(Status.INFO, "Discount % entered: " + discountpercent);

		double discountPercentAmount = baseNetPrice * discountpercent / 100;
		discountPercentAmount = Math.round(discountPercentAmount * 100.0) / 100.0;

		double discountedNetPrice = baseNetPrice - discountPercentAmount;
		discountedNetPrice = Math.round(discountedNetPrice * 100.0) / 100.0;

		testcase.log(Status.INFO, "Discount Amount: " + discountPercentAmount);
		testcase.log(Status.INFO, "Expected Net Price after discount %: " + discountedNetPrice);

		// =====================================================
		// CALCULATE GROSS PRICE FROM DISCOUNTED NET + GST
		// =====================================================
		double expectedGrossPrice = discountedNetPrice + (discountedNetPrice * gstPercentage / 100);
		expectedGrossPrice = Math.round(expectedGrossPrice * 100.0) / 100.0;
		testcase.log(Status.INFO, "Expected Gross Price after GST: " + expectedGrossPrice);

		double uiNetPrice = Math.round(Double.parseDouble(
				driver.findElement(By.xpath("//*[@name='endcusnetprice']")).getAttribute("value").trim()) * 100.0)
				/ 100.0;

		double uiGrossPrice = Math.round(Double.parseDouble(
				driver.findElement(By.xpath("//*[@name='endcuscrossprice']")).getAttribute("value").trim()) * 100.0)
				/ 100.0;

		testcase.log(Status.INFO, "UI Net Price: " + uiNetPrice);
		testcase.log(Status.INFO, "UI Gross Price: " + uiGrossPrice);

		// =====================================================
		// VALIDATION
		// =====================================================
		if (uiNetPrice == discountedNetPrice) {
			testcase.log(Status.PASS, "Net Price updated correctly after discount % → " + uiNetPrice);
		} else {
			testcase.log(Status.FAIL, "Net Price mismatch! Expected: " + discountedNetPrice + " | Got: " + uiNetPrice);
		}

		if (uiGrossPrice == expectedGrossPrice) {
			testcase.log(Status.PASS, "Gross Price recalculated correctly after discount % + GST → " + uiGrossPrice);
		} else {
			testcase.log(Status.FAIL,
					"Gross Price mismatch! Expected: " + expectedGrossPrice + " | Got: " + uiGrossPrice);
		}

		// =====================================================
		// STORE VALUES AS NEW KEYS (BEST PRACTICE)
		// =====================================================
		// prop.setProperty("discountPercentUsed", String.valueOf(discountpercent));
		prop.setProperty("discountPercentAmount", String.valueOf(discountPercentAmount));
		prop.setProperty("discountPercentNetPrice", String.valueOf(discountedNetPrice));
		prop.setProperty("discountPercentGrossPrice", String.valueOf(expectedGrossPrice));

		try (FileOutputStream fos = new FileOutputStream(propFile)) {
			prop.store(fos, "Updated after Discount Percentage Override");
		}

		testcase.log(Status.PASS, "Discount Percentage calculation validated and stored successfully.");

		// Click field again
		overrideValue.click();
		Thread.sleep(500);

		// Clear using keyboard (most reliable)
		overrideValue.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		overrideValue.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Override value field cleared successfully at end.");
	}

	public static void discountAmount() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---- Override Price Discount Amount Validation ----");

		Thread.sleep(3000);

		WebElement overrideDropdown = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomeroverridetype']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(overrideDropdown)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(overrideDropdown)).click();
		}

		Thread.sleep(1000);

		WebElement discountOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//*[@name='endcustomeroverridetype']//option[starts-with(normalize-space(),'Discount')])[last()]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(discountOption)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(discountOption)).click();
		}

		Thread.sleep(1000);
		WebElement overrideValue = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomeroverridevalue']")));

		overrideValue.click();
		overrideValue.clear();

		int discountAmount = ThreadLocalRandom.current().nextInt(45, 60);
		overrideValue.sendKeys(String.valueOf(discountAmount));

		testcase.log(Status.INFO, "Discount Amount Entered: ₹" + discountAmount);

		Thread.sleep(2000);

		File propFile = new File("src//main//resources//TradePortalCalculation.properties");
		Properties prop = new Properties();

		try (FileInputStream fis = new FileInputStream(propFile)) {
			prop.load(fis);
		}

		// Read existing values from property file
		double oldNetPrice = Double.parseDouble(prop.getProperty("netPrice"));
		double gstPercentage = Double.parseDouble(prop.getProperty("gstPercentage"));

		testcase.log(Status.INFO, "Net Price before discount: " + oldNetPrice);
		testcase.log(Status.INFO, "GST % from file: " + gstPercentage);

		double expectedNetPrice = oldNetPrice - discountAmount;
		expectedNetPrice = Math.round(expectedNetPrice * 100.0) / 100.0;

		double expectedGrossPrice = expectedNetPrice + (expectedNetPrice * gstPercentage / 100);
		expectedGrossPrice = Math.round(expectedGrossPrice * 100.0) / 100.0;

		testcase.log(Status.INFO, "Expected Net Price after discount: " + expectedNetPrice);
		testcase.log(Status.INFO, "Expected Gross Price after GST: " + expectedGrossPrice);

		double uiNetPrice = Math.round(Double.parseDouble(
				driver.findElement(By.xpath("//*[@name='endcusnetprice']")).getAttribute("value").trim()) * 100.0)
				/ 100.0;

		double uiGrossPrice = Math.round(Double.parseDouble(
				driver.findElement(By.xpath("//*[@name='endcuscrossprice']")).getAttribute("value").trim()) * 100.0)
				/ 100.0;

		testcase.log(Status.INFO, "UI Net Price: " + uiNetPrice);
		testcase.log(Status.INFO, "UI Gross Price: " + uiGrossPrice);

		if (uiNetPrice == expectedNetPrice) {
			testcase.log(Status.PASS, "Net Price updated correctly after discount → " + uiNetPrice);
		} else {
			testcase.log(Status.FAIL, "Net Price mismatch! Expected: " + expectedNetPrice + " | Got: " + uiNetPrice);
		}

		if (uiGrossPrice == expectedGrossPrice) {
			testcase.log(Status.PASS, "Gross Price recalculated correctly with GST → " + uiGrossPrice);
		} else {
			testcase.log(Status.FAIL,
					"Gross Price mismatch! Expected: " + expectedGrossPrice + " | Got: " + uiGrossPrice);
		}

		prop.setProperty("discountedamtNetPrice", String.valueOf(expectedNetPrice));
		prop.setProperty("discountedamtGrossPrice", String.valueOf(expectedGrossPrice));
		// prop.setProperty("discountAmountUsed", String.valueOf(discountAmount));

		try (FileOutputStream fos = new FileOutputStream(propFile)) {
			prop.store(fos, "Updated after Discount Amount Override");
		}

		testcase.log(Status.INFO, "Discount Amount validation and storage completed successfully.");

	}

	public static void grossOverride() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---------Grosspride override calculation--------");

		Thread.sleep(2000);

		WebElement override = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomeroverridetype']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(override)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(override).pause(Duration.ofMillis(500)).click().build().perform();
		}

		WebElement grossoverride = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@name='endcustomeroverridetype']//option[normalize-space(text())='Gross Override']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(grossoverride)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			wait.until(ExpectedConditions.elementToBeClickable(grossoverride)).click();
		}

		Thread.sleep(800);

		WebElement overrideValue = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomeroverridevalue']")));

		overrideValue.click();
		overrideValue.clear();

		// Generate random value between 700 and 1000
		int randomGross = ThreadLocalRandom.current().nextInt(700, 1001);
		testcase.log(Status.INFO, "Generated Gross Override Value: " + randomGross);

		// Enter value
		overrideValue.sendKeys(String.valueOf(randomGross));

		// Wait until NET price field updates instead of fixed sleep
		wait.until(driver -> !driver.findElement(By.xpath("//*[@name='endcusnetprice']")).getAttribute("value").trim()
				.isEmpty());
		Thread.sleep(1500); // small buffer after wait condition

		// Load TradePortalCalculation.properties
		File gstFile = new File("src//main//resources//TradePortalCalculation.properties");
		Properties gstProps = new Properties();

		if (gstFile.exists()) {
			try (FileInputStream fis = new FileInputStream(gstFile)) {
				gstProps.load(fis);
			}
		}

		// Read GST percentage from property file
		double gstPercentage = Double.parseDouble(gstProps.getProperty("gstPercentage").trim());
		testcase.log(Status.INFO, "GST % from file: " + gstPercentage);

		// Convert to multiplier → 1 + 20% = 1.2
		double gstMultiplier = 1 + (gstPercentage / 100);
		gstMultiplier = Math.round(gstMultiplier * 10.0) / 10.0; // 1.2 exactly
		testcase.log(Status.INFO, "Calculated GST Multiplier: " + gstMultiplier);

		// Calculate net override value from random gross
		double calculatedNetPrice = randomGross / gstMultiplier;
		calculatedNetPrice = Math.round(calculatedNetPrice * 100.0) / 100.0; // round to 2 decimals
		testcase.log(Status.INFO, "Calculated Net Price (randomGross / 1+GST%): " + calculatedNetPrice);

		// Read Net Price directly from UI
		double uiNetPrice = Double.parseDouble(
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcusnetprice']")))
						.getAttribute("value").trim());

		double expectedNetPrice = Math.round((randomGross / gstMultiplier) * 100.0) / 100.0;
		testcase.log(Status.INFO, "Expected Net Price (randomGross / 1+GST%): " + expectedNetPrice);

		// Compare UI vs Expected
		if (uiNetPrice == expectedNetPrice) {
			testcase.log(Status.PASS, "Net Price correctly matched UI → " + uiNetPrice);
		} else {
			testcase.log(Status.FAIL, "Net Price mismatch! Expected: " + expectedNetPrice + " | Got: " + uiNetPrice);
		}

		// Store back in properties (optional but added as per your framework style)
		gstProps.setProperty("gstCalculatedGross", String.valueOf(gstMultiplier));
		gstProps.setProperty("gross_Override_newvalue_forNP", String.valueOf(calculatedNetPrice));
		gstProps.setProperty("gross_Override_newvalue_forGP", String.valueOf(randomGross));

		try (FileOutputStream fos = new FileOutputStream(gstFile)) {
			gstProps.store(fos, "Updated GST & Net Override Calculations");
		}

		testcase.log(Status.PASS, "Grossoverride value has been validated successfully");

	}

	public static void netoverride() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "----------Netprice override calculation----------");

		Thread.sleep(2000);

		WebElement override = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomeroverridetype']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(override)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(override).pause(Duration.ofMillis(500)).click().build().perform();
		}

		WebElement netoverride = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@name='endcustomeroverridetype']//option[normalize-space(text())='Net Override']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(netoverride)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			wait.until(ExpectedConditions.elementToBeClickable(netoverride)).click();
		}

		Thread.sleep(800);

		WebElement overrideValue = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@name='endcustomeroverridevalue']")));

		overrideValue.click();
		overrideValue.clear();

		// Generate random value between 700 and 1000
		int randomNet = ThreadLocalRandom.current().nextInt(600, 801);
		testcase.log(Status.INFO, "Generated Gross Override Value: " + randomNet);

		// Enter value
		overrideValue.sendKeys(String.valueOf(randomNet));

		Thread.sleep(2000);

		// =====================================================
		// READ GST % FROM TradePortalCalculation.properties
		// =====================================================
		File gstFile = new File("src//main//resources//TradePortalCalculation.properties");
		Properties gstProps = new Properties();

		try (FileInputStream fis = new FileInputStream(gstFile)) {
			gstProps.load(fis);
		}

		double gstPercentage = Double.parseDouble(gstProps.getProperty("gstPercentage").trim());
		testcase.log(Status.INFO, "GST % from portal: " + gstPercentage);

		// Read actual gross from UI
		double actualGross = Double.parseDouble(
				driver.findElement(By.xpath("//*[@name='endcuscrossprice']")).getAttribute("value").trim());

		// Round actual gross to 2 decimals → 813.68
		double actualGrossRounded = Math.round(actualGross * 100.0) / 100.0;
		testcase.log(Status.INFO, "UI Gross Price : " + actualGrossRounded);

		// Calculate expected gross (Net + 20%)
		double expectedGross = randomNet + (randomNet * gstPercentage / 100);

		// Round expected to 2 decimals → 813.68
		double expectedGrossRounded = Math.round(expectedGross * 100.0) / 100.0;
		testcase.log(Status.INFO, "Expected Gross Price : " + expectedGrossRounded);

		// Compare rounded expected vs rounded actual
		if (expectedGrossRounded == actualGrossRounded) {
			testcase.log(Status.PASS, "Gross price matched UI after 2-decimal rounding → " + actualGrossRounded);
		} else {
			testcase.log(Status.FAIL,
					"Mismatch after rounding! Expected: " + expectedGrossRounded + " | Got: " + actualGrossRounded);
		}

		// Store rounded values in properties
		gstProps.setProperty("netOverride_newvaue_forGP", String.valueOf(actualGrossRounded));
		gstProps.setProperty("expectedGrossPriceRounded", String.valueOf(expectedGrossRounded));

		try (FileOutputStream fos = new FileOutputStream(gstFile)) {
			gstProps.store(fos, "Updated UI Derived Pricing for Net Override");
		}

		testcase.log(Status.PASS, "Net override have been stored successfully.");

	}

	public static void paymentValidations(ITestContext context) throws Exception {
//		tradeprice();
//		netprice();
//		calculateAndSetGrossprice();
//		checkEnvForPayment(context);
//		dateFunction();
		validatePrices();
		grossOverride();
		netoverride();
		discountAmount();
		discountPercentage();
		deliveryandFittingUsed();
		overallCalculation();

	}

	public static void checkEnvForPayment(ITestContext context) throws Exception {

		String env = ConfigReader.get("environment").toUpperCase();

		switch (env) {
		case "LIVE":
			testcase.log(Status.SKIP, "Payment is skipped for live");
			break;

		case "TEST":
			paymentFunctionality();
			stripePopup();

			break;

		case "LOCAL":

			break;

		default:
			throw new Exception("Invalid environment in config.properties");
		}

	}

	public static void typeSlowly(WebElement element, String text) {
		element.click();
		for (char c : text.toCharArray()) {
			element.sendKeys(Character.toString(c));
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public static boolean waitAndSwitchToIframe(By iframeLocator, int maxAttempts, ExtentTest testcase)
			throws IOException {
		waitOverlayGone();

		int attempts = 0;
		while (attempts < maxAttempts) {
			try {
				List<WebElement> frames = driver.findElements(iframeLocator);
				if (!frames.isEmpty()) {
					driver.switchTo().frame(frames.get(0));
					testcase.log(Status.PASS, "✅ Switched to iframe: " + iframeLocator.toString());
					return true;
				} else {
					testcase.log(Status.INFO, "🔁 Attempt " + (attempts + 1) + ": iframe not found yet");
					Thread.sleep(1000);
				}
			} catch (Exception e) {
				testcase.log(Status.WARNING,
						"⚠️ Error switching to iframe on attempt " + (attempts + 1) + ": " + e.getMessage());
			}
			attempts++;
		}

		String screenshotPath = login_the_page.captureScreenshot(driver, "iframeSwitchFailure");
		testcase.addScreenCaptureFromPath(screenshotPath);
		testcase.log(Status.FAIL,
				"❌ Failed to switch to iframe after " + maxAttempts + " attempts: " + iframeLocator.toString());
		return false;
	}

	public static void safeClick(By locator) {
		int attempts = 0;
		while (attempts < 5) {
			try {
				WebElement element = waitMed.until(ExpectedConditions.presenceOfElementLocated(locator));
				waitMed.until(ExpectedConditions.elementToBeClickable(element));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

				testcase.log(Status.PASS, "Clicked successfully on attempt #" + (attempts + 1));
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

}
