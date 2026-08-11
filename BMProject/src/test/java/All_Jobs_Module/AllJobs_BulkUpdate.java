package All_Jobs_Module;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class AllJobs_BulkUpdate extends login_the_page {

	// Global page/actions/waits (created globally as requested)
	private static AllJobsPage alljobspage = PageFactory.initElements(driver, AllJobsPage.class);
	private static Actions actions = new Actions(driver);
	public static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static List<String> selectedColNames = new ArrayList<>();

	public static Properties allJobsProperty() throws IOException {

		File f = new File("src/main/resources/AllJobsBulkupdate.properties");
		Properties prop = new Properties();

		try (FileInputStream fis = new FileInputStream(f)) {
			prop.load(fis);
		}

		return prop;
	}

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

	public static void bulkupdateJobStatus() throws IOException, InterruptedException {

		testcase = extents.createTest("Verify bulk update workflow and validate updated details");
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String accountRef = props.getProperty("accountRef");
		testcase.log(Status.INFO, "Account Ref from properties → " + accountRef);

		By accountRefFilterInputBy = By.xpath("//*[@aria-label='Account Ref Filter Input']");

		By horizontalScrollerBy = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement horizontalScroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		WebElement accountRefFilterInput = null;
		boolean found = false;

		// 👉 scroll step-by-step until found
		for (int i = 0; i < 15; i++) {

			try {
				accountRefFilterInput = driver.findElement(accountRefFilterInputBy);

				if (accountRefFilterInput.isDisplayed()) {
					found = true;
					testcase.log(Status.PASS, "Account Ref filter found after scrolling");
					break;
				}

			} catch (Exception e) {
				// ignore and continue scrolling
			}

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollLeft + 250;",
					horizontalScroller);

			Thread.sleep(400);
		}

		if (!found) {
			testcase.log(Status.FAIL, "❌ Account Ref filter not found after horizontal scrolling");

		}

		try {
			wait.until(ExpectedConditions.elementToBeClickable(accountRefFilterInput)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(accountRefFilterInput).click().build().perform();
		}
		accountRefFilterInput.clear();
		accountRefFilterInput.sendKeys(accountRef);
		testcase.log(Status.INFO, "Filtered jobs using Account Ref → " + accountRef);

//		Thread.sleep(3000);
//		// List<WebElement> list = driver.findElements(accountRefFilterInputBy);
//
//		// Wait until grid is ready
//		wait.until(ExpectedConditions.presenceOfElementLocated(accountRefFilterInputBy));
//
//		WebElement accountRefFilterInput;
//
//		try {
//			// Try locating normally
//			accountRefFilterInput = wait.until(ExpectedConditions.elementToBeClickable(accountRefFilterInputBy));
//
//			testcase.log(Status.INFO, "Account Ref filter input visible without scrolling");
//
//		} catch (TimeoutException e) {
//
//			testcase.log(Status.INFO, "Filter not visible — scrolling horizontally");
//
//			WebElement horizontalScroller = wait
//					.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));
//
//			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;",
//					horizontalScroller);
//
//			// Retry after scroll
//			accountRefFilterInput = wait.until(ExpectedConditions.elementToBeClickable(accountRefFilterInputBy));
//		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.overallCheckbox));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.overallCheckbox)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.overallCheckbox).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.bulkUpdate));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.bulkUpdate)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.bulkUpdate).pause(Duration.ofMillis(500)).click(alljobspage.bulkUpdate)
					.build().perform();
		}

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.bulkupdateselectDropdown)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(alljobspage.bulkupdateselectDropdown).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//mat-option[@aria-disabled='false']//span[@class='mat-option-text']")));

		// Get first option text
		String firstOptionText = options.get(0).getText().trim();

		testcase.log(Status.INFO, "First option text → " + firstOptionText);

		// Click first option
		options.get(0).click();

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickOutside));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOutside)).click();
		}

		Thread.sleep(2000);

		// Locate the select dropdown
		WebElement dropdown = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@formcontrolname='updateValue']")));
		// Create Select object
		Select select = new Select(dropdown);
		select.selectByVisibleText("Order");
		testcase.log(Status.INFO, "Selected dropdown value → Order");

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.updatebtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.updatebtn)).click();
		}

		Thread.sleep(1500);

		// Wait until grid rows are loaded
		wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//div[contains(@class,'ag-center-cols-container')]//div[@role='row']")));

		List<WebElement> jobStatusCells = driver.findElements(
				By.xpath("//div[contains(@class,'ag-center-cols-container')]//div[@col-id='Job Status']"));

		int matchCount = 0;

		for (WebElement cell : jobStatusCells) {

			String text = cell.getText().trim();

			if (text.equalsIgnoreCase("Order")) {

				matchCount++;

				JavascriptExecutor js = (JavascriptExecutor) driver;

				// Store original style
				String originalStyle = cell.getAttribute("style");

				// Apply highlight
				js.executeScript("arguments[0].style.background='yellow'; arguments[0].style.border='2px solid red';",
						cell);

				// Wait 2 seconds (adjust if needed)
				Thread.sleep(4000);

				// Restore original style
				js.executeScript("arguments[0].setAttribute('style', arguments[1]);", cell, originalStyle);
			}
		}

		testcase.log(Status.INFO, "Highlighted Order rows: " + matchCount);

		Thread.sleep(3000);

		// Store parent window BEFORE clicking
		String parentWindow = driver.getWindowHandle();

		WebElement lastElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("(//div[contains(@class,'ag-center-cols-container')]//div[@col-id='Job Ref No']//a)[last()]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(lastElement)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(lastElement).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// Wait for new window to open
		wait.until(driver -> driver.getWindowHandles().size() > 1);

		// Switch to new window
		for (String handle : driver.getWindowHandles()) {
			if (!handle.equals(parentWindow)) {
				driver.switchTo().window(handle);
				break;
			}
		}

		testcase.log(Status.INFO, "Switched to new window");

		// --------------------------------------------------
		// Store ALL values in AllJobs.properties (WRITE ONCE)
		// --------------------------------------------------

		File allJobsFile = new File("src/main/resources/AllJobsBulkupdate.properties");
		Properties allJobsProps = new Properties();

		// Load existing file if present
		if (allJobsFile.exists()) {
			FileInputStream fis1 = new FileInputStream(allJobsFile);
			allJobsProps.load(fis1);
			fis1.close();
		}

		Thread.sleep(2000);

		// --------------------------------------------------
		// Read Job Status (dropdown visible text)
		// --------------------------------------------------
		WebElement jobStatusDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[normalize-space()='Job Status']/following::select[1]")));

		Select jobStatusSelect = new Select(jobStatusDropdown);
		String jobStatus = jobStatusSelect.getFirstSelectedOption().getText().trim();
		testcase.log(Status.INFO, "Job Status selected → " + jobStatus);

		Thread.sleep(1000);
		// --------------------------------------------------
		// Read Job Ref No
		// --------------------------------------------------
		WebElement jobRefNoField = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[normalize-space()='Job Ref No']/following::input[1]")));

		String jobRefNo = jobRefNoField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Job Ref No captured → " + jobRefNo);

		Thread.sleep(1000);
		// --------------------------------------------------
		// Read Account Ref
		// --------------------------------------------------
		WebElement accountRefField = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[text()='Account Ref']//following::input[1]")));

		String accountRef1 = accountRefField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Account Ref captured → " + accountRef1);

		Thread.sleep(1000);
		// --------------------------------------------------
		// Read Order Status (dropdown visible text)
		// --------------------------------------------------
		WebElement orderStatusDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[text()='Order Status']/following::select[1]")));

		Select orderStatusSelect = new Select(orderStatusDropdown);
		String orderStatus = orderStatusSelect.getFirstSelectedOption().getText().trim();

		testcase.log(Status.INFO, "Order Status selected → " + orderStatus);

		// --------------------------------------------------
		// Read Order Date
		// --------------------------------------------------
		WebElement orderDateField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//span[normalize-space()='Order date']/following::input[contains(@class,'igx-date-picker__input-date')][1]")));

		String orderDate = orderDateField.getAttribute("value").trim();

		testcase.log(Status.INFO, "Order Date captured → " + orderDate);

		// Set new values
		allJobsProps.setProperty("jobstatus", jobStatus);
		allJobsProps.setProperty("jobRefNo", jobRefNo);
		allJobsProps.setProperty("accountRef", accountRef1);
		allJobsProps.setProperty("orderstatus", orderStatus);
		allJobsProps.setProperty("orderDate", orderDate);

		// Write back to file
		FileOutputStream fos = new FileOutputStream(allJobsFile);
		allJobsProps.store(fos, "Stored Bulk Update Job Details");
		fos.close();

		testcase.log(Status.INFO, "All bulk update values stored successfully");

		Thread.sleep(2000);

//		// Store current window (child)
//		String currentWindow = driver.getWindowHandle();
//
//		// Close child window
//		driver.close();
//
//		// Wait until only parent window remains
//		wait.until(d -> d.getWindowHandles().size() == 1);

		// Switch to parent
		driver.switchTo().window(parentWindow);

		testcase.log(Status.PASS, "Switched back to parent window successfully");

	}

	public static void bulkupdateOrderStatus() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Executing bulk update workflow for Order Status");
		
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.overallCheckbox));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.overallCheckbox)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.overallCheckbox).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.bulkUpdate));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.bulkUpdate)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.bulkUpdate).pause(Duration.ofMillis(500)).click(alljobspage.bulkUpdate)
					.build().perform();
		}

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.bulkupdateselectDropdown)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(alljobspage.bulkupdateselectDropdown).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}

		Thread.sleep(1500);

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//mat-option[@aria-disabled='false']//span[@class='mat-option-text']")));

		// Get second option text
		String firstOptionText = options.get(1).getText().trim();

		testcase.log(Status.INFO, "First option text → " + firstOptionText);

		// Click second option
		options.get(1).click();

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickOutside));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOutside)).click();
		}

		Thread.sleep(2000);

		// --------------------------------------------------
		// Read stored order status from properties
		// --------------------------------------------------
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String storedOrderStatus = props.getProperty("orderstatus").trim();

		testcase.log(Status.INFO, "Stored order status from properties → " + storedOrderStatus);

		// --------------------------------------------------
		// Locate dropdown
		// --------------------------------------------------
		WebElement dropdown = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@formcontrolname='updateValue']")));

		Select select = new Select(dropdown);

		List<WebElement> allOptions = select.getOptions();
		List<String> validOptions = new ArrayList<>();

		for (WebElement option : allOptions) {

			String text = option.getText().trim();

			if (!text.equalsIgnoreCase("Select") && !text.equalsIgnoreCase(storedOrderStatus)) {

				validOptions.add(text);
			}
		}

		// Safety check
		if (validOptions.isEmpty()) {
			throw new RuntimeException("No valid dropdown options available for random selection!");
		}

		Random random = new Random();
		String randomValue = validOptions.get(random.nextInt(validOptions.size()));

		select.selectByVisibleText(randomValue);

		testcase.log(Status.PASS, "Random order status selected → " + randomValue);

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.updatebtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.updatebtn)).click();
		}
		Thread.sleep(2000);

		wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'warningyellowbox')]")));

		// Capture heading
		String warningTitle = driver
				.findElement(By.xpath("//div[contains(@class,'warningyellowbox')]//p[contains(@class,'head')]"))
				.getText().trim();

		// Capture description
		String warningMessage = driver
				.findElement(By.xpath("//div[contains(@class,'warningyellowbox')]//p[contains(@class,'para')]"))
				.getText().trim();

		// Combine full message
		String fullWarning = warningTitle + " " + warningMessage;
		testcase.log(Status.PASS, "Warning displayed: " + fullWarning);

		Thread.sleep(1500);

		List<WebElement> jobRefElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[contains(@class,'ag-center-cols-container')]//div[@col-id='job_ref']")));

		// Create list to store values
		List<String> jobRefList = new ArrayList<>();

		// Loop and capture text
		for (WebElement element : jobRefElements) {

			String jobRef = element.getText().trim();

			if (!jobRef.isEmpty()) {
				jobRefList.add(jobRef);
			}
		}

		// Log captured values
		testcase.log(Status.INFO, "Captured Job Ref numbers: " + jobRefList);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.proceedbtn));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.proceedbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.proceedbtn).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[contains(@class,'success_updatecontent')]")));

		Thread.sleep(2000);
		// Capture heading
		String successTitle = driver
				.findElement(By.xpath("//div[contains(@class,'success_updatecontent')]//p[contains(@class,'head')]"))
				.getText().trim();

		// Capture description
		String successMessage = driver
				.findElement(By.xpath("//div[contains(@class,'success_updatecontent')]//p[contains(@class,'para')]"))
				.getText().trim();

		// Combine full message
		String fullmessage = successTitle + " " + successMessage;
		testcase.log(Status.PASS, "Succes message displayed: " + fullmessage);

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='bulkupdateforceclose']")));

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.cancelBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.cancelBtn)).click();

		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.cancelBtn).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		Properties bulkProps = allJobsProperty();
		String storedJobRef = bulkProps.getProperty("jobRefNo").trim();
		String expectedStatus = bulkProps.getProperty("orderstatus").trim();
		testcase.log(Status.INFO, "Validating Job → " + storedJobRef + " | Expected Order Status → " + expectedStatus);

		By jobRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");
		By horizontalScrollerBy = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement horizontalScroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		boolean jobRefFound = false;

		// 👉 Reset scroll to start (VERY IMPORTANT)
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = 0;", horizontalScroller);
		Thread.sleep(500);

		// 👉 Scroll step-by-step
		for (int i = 0; i < 15; i++) {

			try {
				WebElement header = driver.findElement(jobRefHeaderBy);

				if (header.isDisplayed()) {
					jobRefFound = true;
					testcase.log(Status.PASS, "Job Ref No column found after scrolling");
					break;
				}

			} catch (Exception e) {
				// ignore
			}

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollLeft + 250;",
					horizontalScroller);

			Thread.sleep(400);
		}

		// ❌ Fail if not found
		if (!jobRefFound) {
			testcase.log(Status.FAIL, "❌ Job Ref No column not visible after scrolling");

		}

		WebElement targetRow = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='row' and @row-index]"
						+ "[.//div[@col-id='Job Ref No']//a[text()='" + storedJobRef + "']]")));

		Thread.sleep(1000);

		By orderStatusHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Order Status']");

		WebElement horizontalScroller1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//div[contains(@class,'overalljob')]//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]")));

		boolean found = false;

		// 👉 scroll in percentage steps
		int[] scrollSteps = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };

		for (int percent : scrollSteps) {

			// 🔥 scroll to percentage
			((JavascriptExecutor) driver).executeScript(
					"arguments[0].scrollLeft = (arguments[0].scrollWidth * arguments[1]) / 100;", horizontalScroller1,
					percent);

			Thread.sleep(600);

			// 👉 try to find header AFTER scroll
			List<WebElement> headers = driver.findElements(orderStatusHeaderBy);

			if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

				testcase.log(Status.PASS, "Order Status column found at scroll → " + percent + "%");

				// 🔥 bring to center for stability
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});",
						headers.get(0));

				found = true;
				break;
			}

			testcase.log(Status.INFO, "Order Status not found at " + percent + "% scroll");
		}

		if (!found) {
			testcase.log(Status.FAIL, "❌ Order Status column NOT found after full horizontal scroll");
		}

		// Get Order Status cell
		WebElement statusCell = targetRow
				.findElement(By.xpath("//div[@role='row' and @row-index]" + "[.//div[@col-id='Job Ref No']//a[text()='"
						+ storedJobRef + "']]" + "//div[@col-id='Order Status']"));

		String actualStatus1 = statusCell.getText().trim();

		testcase.log(Status.INFO, "Captured UI Order Status → " + actualStatus1);

		String originalStyle = statusCell.getAttribute("style");

		js.executeScript("arguments[0].style.background='yellow';" + "arguments[0].style.border='2px solid red';",
				statusCell);

		// Show highlight for 3 seconds
		Thread.sleep(3000);

		// Restore original style
		js.executeScript("arguments[0].setAttribute('style', arguments[1]);", statusCell, originalStyle);

		if (expectedStatus.equalsIgnoreCase(actualStatus1)) {
			testcase.log(Status.PASS, "Order Status matched for Job → " + storedJobRef + " | Value → " + actualStatus1);

		} else {
			testcase.log(Status.FAIL, "Order Status mismatch for Job → " + storedJobRef + " | Expected: "
					+ expectedStatus + " | Actual: " + actualStatus1);
		}

		Thread.sleep(2000);

		By jobRefHeaderBy1 = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");

		WebElement horizontalScroller11 = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		boolean jobRefVisible = false;

		for (int i = 0; i < 12; i++) {

			List<WebElement> headers = driver.findElements(jobRefHeaderBy1);

			if (!headers.isEmpty() && headers.get(0).isDisplayed()) {
				testcase.log(Status.INFO, "Job Ref No column visible");
				jobRefVisible = true;
				break;
			}

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft -= 300;", horizontalScroller11);

			Thread.sleep(400);
		}

		if (!jobRefVisible) {
			testcase.log(Status.FAIL, "❌ Job Ref No column not visible after scrolling back");
		}

		List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//div[contains(@class,'ag-center-cols-container')]//div[contains(@class,'ag-row')]")));

		int totalRows = rows.size();
		testcase.log(Status.INFO, "Total rows available → " + totalRows);

		
		WebElement firstJobRefElement = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@col-id='Job Ref No']//span//a)[1]")));

		String firstJobRef = firstJobRefElement.getText().trim();
		testcase.log(Status.INFO, "First Job Ref No → " + firstJobRef);

	
		String parentWindow = driver.getWindowHandle();

		Set<String> oldWindows = driver.getWindowHandles();
		testcase.log(Status.INFO, "Existing window count → " + oldWindows.size());

		try {
			wait.until(ExpectedConditions.elementToBeClickable(firstJobRefElement)).click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstJobRefElement);
		}

		testcase.log(Status.PASS, "Job link clicked successfully → " + firstJobRef);

		wait.until(driver -> driver.getWindowHandles().size() > oldWindows.size());

		Set<String> newWindows = driver.getWindowHandles();

		for (String window : newWindows) {
			if (!oldWindows.contains(window)) {
				driver.switchTo().window(window);
				testcase.log(Status.INFO, "Switched to new job window successfully");
				break;
			}
		}

		Thread.sleep(3000);

		// Load properties
		Properties bulkProps1 = allJobsProperty();

		// Capture Order Status
		WebElement orderStatusDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[text()='Order Status']/following::select[1]")));

		Select orderSelect = new Select(orderStatusDropdown);

		String randomOrderStatusValue = orderSelect.getFirstSelectedOption().getText().trim();

		testcase.log(Status.INFO, "Captured Order Status → " + randomOrderStatusValue);

		// Capture Order Date
		WebElement orderDateField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//span[normalize-space()='Order date']/following::input[contains(@class,'igx-date-picker__input-date')][1]")));

		String orderStatusDate = orderDateField.getAttribute("value").trim();

		testcase.log(Status.INFO, "Captured Order Date → " + orderStatusDate);

		// Update properties
		bulkProps1.setProperty("randomOrderStatusValue", randomOrderStatusValue);
		bulkProps1.setProperty("neworderstatusdate", orderStatusDate);

		// Save to file
		FileOutputStream fos = new FileOutputStream("src/main/resources/AllJobsBulkupdate.properties");
		bulkProps1.store(fos, "Updated random order status and date");
		fos.close();
		testcase.log(Status.PASS, "Property file updated successfully");

//		Thread.sleep(2000);
//		driver.close();
//		
//		Thread.sleep(2000);
//		driver.switchTo().window(parentWindow);
//		testcase.log(Status.PASS, "Switched back to main Jobs window successfully");
		
		
		Thread.sleep(2000);
		// Get all windows
		Set<String> allWindows = driver.getWindowHandles();

		boolean switched = false;

		for (String window : allWindows) {

		    driver.switchTo().window(window);

		    String title = driver.getTitle();

		    // ❌ Close all windows except "Jobs"
		    if (!title.contains("Jobs")) {
		        testcase.log(Status.INFO, "Closing window → " + title);
		        driver.close();
		    } else {
		        testcase.log(Status.INFO, "Keeping Jobs window → " + title);
		        switched = true;
		    }
		}
		
		Thread.sleep(2000);

		// ✅ Switch back to Jobs window
		for (String window : driver.getWindowHandles()) {
		    driver.switchTo().window(window);

		    if (driver.getTitle().contains("Jobs")) {
		        testcase.log(Status.PASS, "Switched to Jobs window successfully");
		        break;
		    }
		}
		

	}

	public static void bulkupdateOrderDate() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Executing bulk update of order due date and validating results for selected jobs");

		Thread.sleep(2000);
	
		WebElement lastElement = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='home']/div/div[2]/div[2]/div[3]/div[1]/div[2]/div[1]/div/div/div/div[2]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(lastElement)).click();
		} catch (Exception e) {
			actions.moveToElement(lastElement).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.bulkUpdate)).click();

		Thread.sleep(2000);

		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.bulkupdateselectDropdown)).click();

		Thread.sleep(1500);

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//mat-option[@aria-disabled='false']//span[@class='mat-option-text']")));

		String firstOptionText = options.get(3).getText().trim();
		testcase.log(Status.INFO, "Selected option → " + firstOptionText);

		options.get(3).click();

		Thread.sleep(1500);

		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOutside)).click();

		Thread.sleep(1000);

		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dateInput)).click();

		Thread.sleep(2000);

		actions.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ENTER).perform();

		testcase.log(Status.INFO, "Selected Order Date (+2 days from current)");

		Thread.sleep(2000);

		// ✅ Capture raw date
		String rawDate = alljobspage.dateInput.getAttribute("value").trim();

		testcase.log(Status.INFO, "Raw captured date → " + rawDate);

		// ✅ Normalize date format
		LocalDate parsedDate;
		DateTimeFormatter f1 = DateTimeFormatter.ofPattern("MM-dd-yyyy");
		DateTimeFormatter f2 = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		try {
			parsedDate = LocalDate.parse(rawDate, f1);
		} catch (Exception e) {
			parsedDate = LocalDate.parse(rawDate, f2);
		}

		String selectedOrderDate = parsedDate.format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));

		if (!selectedOrderDate.isEmpty()) {
			testcase.log(Status.PASS, "Order Date selected successfully → " + selectedOrderDate);
		} else {
			testcase.log(Status.FAIL, "Order Date selection failed");
		}

		// ✅ Open job from properties
		Properties bulkProps = allJobsProperty();
		String storedJobRef = bulkProps.getProperty("jobRefNo").trim();

		testcase.log(Status.INFO, "Opening job from properties → " + storedJobRef);

		Thread.sleep(2000);

		// --------------------------------------------------
		// ✅ Step 1: Find row using Job Ref (LEFT side)
		// --------------------------------------------------
		WebElement targetRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[@role='row'][.//div[@col-id='Job Ref No']//a[text()='" + storedJobRef + "']]")));

		// 🔥 Capture row-index (CRITICAL)
		String rowIndex = targetRow.getAttribute("row-index");

		testcase.log(Status.INFO, "Captured row index → " + rowIndex);

		// --------------------------------------------------
		// ✅ Step 2: Scroll to Order Date column
		// --------------------------------------------------
		By orderDateHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Order Date']");

		WebElement horizontalScroller = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//div[contains(@class,'overalljob')]//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]")));

		boolean found = false;

		int[] scrollSteps = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };

		for (int percent : scrollSteps) {

			((JavascriptExecutor) driver).executeScript(
					"arguments[0].scrollLeft = (arguments[0].scrollWidth * arguments[1]) / 100;", horizontalScroller,
					percent);

			Thread.sleep(500);

			List<WebElement> headers = driver.findElements(orderDateHeaderBy);

			if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

				testcase.log(Status.PASS, "Order Date column found at → " + percent + "%");

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});",
						headers.get(0));

				found = true;
				break;
			}

			testcase.log(Status.INFO, "Order Date not found at " + percent + "% scroll");
		}

		if (!found) {
			testcase.log(Status.FAIL, "❌ Order Date column NOT found after scrolling");
			throw new RuntimeException("Order Date column not visible");
		}

		// --------------------------------------------------
		// ✅ Step 3: Capture Order Date from GRID
		// --------------------------------------------------
		By orderDateCellBy = By
				.xpath("//div[@role='row' and @row-index='" + rowIndex + "']//div[@col-id='Order Date']");

		WebElement orderDateCell = wait.until(ExpectedConditions.visibilityOfElementLocated(orderDateCellBy));

		String gridOrderDate = orderDateCell.getText().trim();

		testcase.log(Status.INFO, "Captured Order Date from Grid → " + gridOrderDate);

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/SQL_Tables/Application_setup.properties");
		prop.load(fis);
		fis.close();

		String formatValue = prop.getProperty("dateformat", "1");

		DateTimeFormatter formatter;

		if (formatValue.equals("1")) {
			formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		} else {
			formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		}

		Thread.sleep(2000);

		By jobRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");

		WebElement horizontalScroller1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//div[contains(@class,'overalljob')]//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]")));

		boolean jobRefFound = false;

		// 👉 Reset scroll to start (VERY IMPORTANT)
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = 0;", horizontalScroller1);
		Thread.sleep(500);

		// 👉 Scroll step-by-step
		for (int i = 0; i < 10; i++) {

			List<WebElement> headers = driver.findElements(jobRefHeaderBy);

			if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

				testcase.log(Status.PASS, "Job Ref No column is visible");

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});",
						headers.get(0));

				jobRefFound = true;
				break;
			}

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft -= 300;", horizontalScroller1);

			Thread.sleep(400);
		}

//		if (!jobRefFound) {
//			testcase.log(Status.FAIL, "❌ Job Ref No column NOT visible after scrolling");
//			throw new RuntimeException("Job Ref No column not found");
//		}

		
		Thread.sleep(2500);
		WebElement jobLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[@role='row' and @row-index]" + "[.//div[@col-id='Job Ref No']//a[text()='"
						+ storedJobRef + "']]//div[@col-id='Job Ref No']//a")));

		String parentWindow = driver.getWindowHandle();

		wait.until(ExpectedConditions.elementToBeClickable(jobLink)).click();

		testcase.log(Status.PASS, "Job opened successfully → " + storedJobRef);

		Thread.sleep(2000);
		wait.until(d -> d.getWindowHandles().size() > 1);

		for (String window : driver.getWindowHandles()) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		testcase.log(Status.PASS, "Switched to new job tab successfully");

		Thread.sleep(3000);
		// ✅ Capture actual date from opened job
		WebElement jobOrderDateField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Order date']"
						+ "/following::input[contains(@class,'igx-date-picker__input-date')][1]")));

		String actualDateStr = jobOrderDateField.getAttribute("value").trim();

		testcase.log(Status.INFO, "Actual Order Date from Job → " + actualDateStr);

		Thread.sleep(2000);
		Properties prop1 = new Properties();
		FileInputStream fis1 = new FileInputStream("src/main/resources/SQL_Tables/Application_setup.properties");
		prop1.load(fis1);
		fis1.close();

		String formatValue1 = prop1.getProperty("dateformat", "1");

		DateTimeFormatter formatter1;

		if (formatValue1.equals("1")) {
			formatter1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		} else {
			formatter1 = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		}

		gridOrderDate = gridOrderDate.replace("-", "/");
		actualDateStr = actualDateStr.replace("-", "/");

		LocalDate expectedDate = LocalDate.parse(gridOrderDate, formatter);
		LocalDate actualDate = LocalDate.parse(actualDateStr, formatter);

		if (expectedDate.equals(actualDate)) {
			testcase.log(Status.PASS, "Order Date matched successfully → " + actualDateStr);
		} else {
			testcase.log(Status.FAIL, "Order Date mismatch ❌ Grid: " + gridOrderDate + " | Job: " + actualDateStr);
		}

	}

	public static void bulkupdateJobDueDate() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Executing bulk update of job due date and validating the updated value");

		Thread.sleep(3000);

		// ✅ Get all open windows
		Set<String> allWindows = driver.getWindowHandles();

		// ✅ Identify first window (parent)
		String firstWindow = allWindows.iterator().next();

		testcase.log(Status.INFO, "Total open tabs → " + allWindows.size());

		// ✅ Close all tabs except the first one
		for (String window : allWindows) {

			if (!window.equals(firstWindow)) {

				driver.switchTo().window(window);
				testcase.log(Status.INFO, "Closing extra tab → " + driver.getTitle());

				driver.close();
			}
		}

		Thread.sleep(2000);
		// ✅ Switch back to first tab
		driver.switchTo().window(firstWindow);

		testcase.log(Status.INFO, "Switched back to first tab → " + driver.getTitle());

		// ✅ Validate title contains "Jobs"
		if (driver.getTitle().contains("Jobs")) {

			testcase.log(Status.PASS, "First tab validated successfully with title 'Jobs'");

		} else {

			testcase.log(Status.FAIL, "First tab does not contain 'Jobs'. Actual title → " + driver.getTitle());
		}

		Thread.sleep(2000);

	
		WebElement firstElement = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[@id='home']/div/div[2]/div[2]/div[3]/div[1]/div[1]/div[1]/div/div/div/div[2]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(firstElement)).click();
		} catch (Exception e) {
			actions.moveToElement(firstElement).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.bulkUpdate)).click();

		Thread.sleep(2000);

		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.bulkupdateselectDropdown)).click();

		Thread.sleep(1500);

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//mat-option[@aria-disabled='false']//span[@class='mat-option-text']")));

		String firstOptionText = options.get(3).getText().trim();
		testcase.log(Status.INFO, "Selected option → " + firstOptionText);

		options.get(4).click();

		Thread.sleep(1500);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickOutside));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickOutside)).click();
		}

		Thread.sleep(2000);

//		// Local ArrayList inside method
//		List<String> selectedDates = new ArrayList<>();
//
		// Locate date input
		By dateInputBy = By.xpath("//igx-date-picker[@formcontrolname='updateValue']//input[@igxinput]");

		// Click date field
		WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(dateInputBy));
		dateInput.click();

		testcase.log(Status.INFO, "Clicked Job due Date input field");

		// Small wait for calendar to load
		Thread.sleep(1500);

		// Move +2 days using arrow keys

		actions.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ENTER).build().perform();

		testcase.log(Status.INFO, "Selected Job due Date (+2 days from current)");

		Thread.sleep(1500);

//		// Capture raw date from input field
//		String rawDate = dateInput.getAttribute("value").trim();
//		testcase.log(Status.INFO, "Raw captured date → " + rawDate);
//
//		if (rawDate.isEmpty()) {
//			testcase.log(Status.FAIL, "Date field is empty after selection");
//			return;
//		}
//
//		// Normalize format safely
//		LocalDate parsedDate;
//		DateTimeFormatter mmdd = DateTimeFormatter.ofPattern("MM-dd-yyyy");
//		DateTimeFormatter ddmm = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//
//		try {
//			parsedDate = LocalDate.parse(rawDate, mmdd);
//		} catch (Exception e) {
//			parsedDate = LocalDate.parse(rawDate, ddmm);
//		}
//
//		// Convert to standard format
//		String formattedDate = parsedDate.format(mmdd);
//
//		// Store in ArrayList
//		selectedDates.add(formattedDate);
//
//		testcase.log(Status.INFO, "Stored normalized date in ArrayList → " + selectedDates);
//		testcase.log(Status.PASS, "Job due Date selected successfully → " + formattedDate);
//
//		Thread.sleep(2000);
//
//		// 1️⃣ Locate first row
//		WebElement firstRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
//				By.xpath("(//div[contains(@class,'ag-center-cols-container')]//div[contains(@class,'ag-row')])[1]")));
//
//		// 2️⃣ Find Job Ref link inside that row (relative search)
//		WebElement jobLink = firstRow.findElement(By.xpath(".//*[@col-id='Job Ref No']//span/a"));
//
//		// 3️⃣ Capture Job Ref number
//		String jobRef = jobLink.getText().trim();
//		testcase.log(Status.INFO, "First Job Ref found → " + jobRef);
//
//		// 4️⃣ Handle new tab open properly
//		String parentWindow = driver.getWindowHandle();
//		Set<String> oldWindows = driver.getWindowHandles();
//
//		// 5️⃣ Click link
//		wait.until(ExpectedConditions.elementToBeClickable(jobLink)).click();
//		testcase.log(Status.PASS, "Clicked first Job Ref link → " + jobRef);
//
//		// 6️⃣ Wait for new tab
//		wait.until(d -> d.getWindowHandles().size() > oldWindows.size());
//
//		// 7️⃣ Switch to new tab
//		for (String win : driver.getWindowHandles()) {
//			if (!oldWindows.contains(win)) {
//				driver.switchTo().window(win);
//				break;
//			}
//		}
//
//		testcase.log(Status.PASS, "Switched to Job tab successfully");
//
//		Thread.sleep(2000);
//
//		// ✅ Expected date from ArrayList
//		String expectedDateStr = selectedDates.get(0);
//
//		testcase.log(Status.INFO, "Expected Job due Date from ArrayList → " + expectedDateStr);
//
//		// ✅ Capture actual date from opened job
//		WebElement jobOrderDateField = wait.until(
//				ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Production due date']"
//						+ "/following::input[contains(@class,'igx-date-picker__input-date')][1]")));
//
//		String actualDateStr = jobOrderDateField.getAttribute("value").trim();
//
//		testcase.log(Status.INFO, "Actual Job due Date from Job → " + actualDateStr);
//
//		LocalDate expectedDate = LocalDate.parse(expectedDateStr, DateTimeFormatter.ofPattern("MM-dd-yyyy"));
//
//		LocalDate actualDate;
//
//		try {
//			actualDate = LocalDate.parse(actualDateStr, DateTimeFormatter.ofPattern("MM-dd-yyyy"));
//		} catch (Exception e) {
//			actualDate = LocalDate.parse(actualDateStr, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
//		}
//
//		// ✅ Final comparison
//
//		if (expectedDate.equals(actualDate)) {
//			testcase.log(Status.PASS, "Job due Date matched successfully → " + actualDateStr);
//		} else {
//			testcase.log(Status.FAIL,
//					"Job due Date mismatch ❌ Expected: " + expectedDateStr + " | Actual: " + actualDateStr);
//		}
//


		By jobDueDateHeader = By.xpath("//div[@role='columnheader' and @col-id='Job Due Date']");

		WebElement horizontalScroller = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//div[contains(@class,'overalljob')]//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]")));

		boolean found = false;

		int[] scrollSteps = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };

		for (int percent : scrollSteps) {

			((JavascriptExecutor) driver).executeScript(
					"arguments[0].scrollLeft = (arguments[0].scrollWidth * arguments[1]) / 100;", horizontalScroller,
					percent);

			Thread.sleep(500);

			List<WebElement> headers = driver.findElements(jobDueDateHeader);

			if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

				testcase.log(Status.PASS, "Job Due Date column found at → " + percent + "%");

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});",
						headers.get(0));

				found = true;
				break;
			}
		}

		if (!found) {
			throw new RuntimeException("❌ Job Due Date column not visible");
		}

		WebElement firstRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//div[contains(@class,'ag-center-cols-container')]//div[contains(@class,'ag-row')])[1]")));

		WebElement jobDueDateCell = firstRow.findElement(By.xpath(".//div[@col-id='Job Due Date']"));

		String gridDate = jobDueDateCell.getText().trim();

		testcase.log(Status.INFO, "Captured Job Due Date from Grid → " + gridDate);

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/SQL_Tables/Application_setup.properties");
		prop.load(fis);
		fis.close();

		String formatValue = prop.getProperty("dateformat", "1");

		DateTimeFormatter formatter;

		if (formatValue.equals("1")) {
			formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		} else {
			formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		}

		// Normalize grid date
		gridDate = gridDate.replace("-", "/");

		// Parse expected date
		LocalDate expectedDate = LocalDate.parse(gridDate, formatter);

		Thread.sleep(2000);

		By jobRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");

		WebElement horizontalScroller1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
				"//div[contains(@class,'overalljob')]//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]")));

		boolean jobRefFound = false;

		// 👉 Reset scroll to start (VERY IMPORTANT)
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = 0;", horizontalScroller1);
		Thread.sleep(500);

		// 👉 Scroll step-by-step
		for (int i = 0; i < 10; i++) {

			List<WebElement> headers = driver.findElements(jobRefHeaderBy);

			if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

				testcase.log(Status.PASS, "Job Ref No column is visible");

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});",
						headers.get(0));

				jobRefFound = true;
				break;
			}

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft -= 300;", horizontalScroller1);

			Thread.sleep(400);
		}

		if (!jobRefFound) {
			testcase.log(Status.FAIL, "❌ Job Ref No column NOT visible after scrolling");
			throw new RuntimeException("Job Ref No column not found");
		}

		WebElement jobLink = firstRow.findElement(By.xpath(".//*[@col-id='Job Ref No']//span/a"));

		String parentWindow = driver.getWindowHandle();
		Set<String> oldWindows = driver.getWindowHandles();

		wait.until(ExpectedConditions.elementToBeClickable(jobLink)).click();

		wait.until(d -> d.getWindowHandles().size() > oldWindows.size());

		for (String win : driver.getWindowHandles()) {
			if (!oldWindows.contains(win)) {
				driver.switchTo().window(win);
				break;
			}
		}

		testcase.log(Status.PASS, "Switched to Job tab successfully");

		WebElement jobOrderDateField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//span[normalize-space()='Production due date']/following::input[contains(@class,'igx-date-picker__input-date')][1]")));

		String actualDateStr = jobOrderDateField.getAttribute("value").trim();

		testcase.log(Status.INFO, "Actual Job due Date from Job → " + actualDateStr);

		// Normalize
		actualDateStr = actualDateStr.replace("-", "/");

		// Parse actual date
		LocalDate actualDate = LocalDate.parse(actualDateStr, formatter);

		
		if (expectedDate.equals(actualDate)) {
			testcase.log(Status.PASS, "Job due Date matched successfully → " + actualDateStr);
		} else {
			testcase.log(Status.FAIL, "Job due Date mismatch ❌ Grid: " + gridDate + " | Job: " + actualDateStr);
		}
		
		
		Thread.sleep(2000);
		String currentWindow = driver.getWindowHandle();

		driver.close();

		testcase.log(Status.INFO, "Closed current Job tab");

		Set<String> remainingWindows = driver.getWindowHandles();

		boolean switched = false;

		for (String window : remainingWindows) {

			driver.switchTo().window(window);

			String title = driver.getTitle();

			if (title.contains("Jobs")) {
				testcase.log(Status.PASS, "Switched back to Jobs window → " + title);
				switched = true;
				break;
			}
		}
		if (!switched) {
			testcase.log(Status.FAIL, "❌ Could not find Jobs window after closing tab");

		}

	}

	public static void executeBulkUpdateWorkflow() throws IOException, InterruptedException {
		bulkupdateJobStatus();
		bulkupdateOrderStatus();
		bulkupdateOrderDate();
     	bulkupdateJobDueDate();
	}

}
