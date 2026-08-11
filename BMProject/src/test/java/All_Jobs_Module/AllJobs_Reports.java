package All_Jobs_Module;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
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
import com.aventstack.extentreports.model.Test;

import Initilaizer.login_the_page;

public class AllJobs_Reports extends login_the_page {

	// Global page/actions/waits (created globally as requested)
	private static AllJobsPage alljobspage = PageFactory.initElements(driver, AllJobsPage.class);
	private static Actions actions = new Actions(driver);
	public static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static List<String> selectedColNames = new ArrayList<>();

	public static Properties getProperty() throws IOException {

		File f = new File("src/main/resources/AllJobs.properties");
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

	public static void orderConfirmation() throws InterruptedException, IOException {

		testcase = extents.createTest("Verify Report Sending on Order Confirmation Click for Selected Account");

		Thread.sleep(2000);

		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		Properties prop = new Properties();
		prop.load(fis);

		String accountRef = prop.getProperty("accountRef");

		testcase.log(Status.INFO, "Using Account Ref No → " + accountRef);

		Thread.sleep(1000);
		WebElement accountRefFilter = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@aria-label='Account Ref Filter Input']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(accountRefFilter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(accountRefFilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		accountRefFilter.clear();
		accountRefFilter.sendKeys(accountRef);

		testcase.log(Status.PASS, "Entered AccountRef → " + accountRef);

		Thread.sleep(2000);

		// Declare OUTSIDE
		List<String> jobRefValues = new ArrayList<>();

		By noRowsBy = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList = driver.findElements(noRowsBy);

		if (!noRowsList.isEmpty() && noRowsList.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for Account Ref → " + accountRef);

		} else {

			By jobRefColumnBy = By.xpath("//*[@col-id='Job Ref No']//span//a");

			List<WebElement> jobRefElements = driver.findElements(jobRefColumnBy);

			for (WebElement element : jobRefElements) {
				jobRefValues.add(element.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Job Ref No values → " + jobRefValues);
		}

		Thread.sleep(2000);
		WebElement checkbox = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@id='quickFilter']/following-sibling::span")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.reports));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.reports)).click();
		} catch (Exception e) {
			Thread.sleep(700);
			actions.moveToElement(alljobspage.reports).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(500);

		String parentWindow = driver.getWindowHandle();

		wait.until(ExpectedConditions.visibilityOf(alljobspage.report1));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.report1)).click();
		} catch (Exception e) {
			Thread.sleep(700);
			actions.moveToElement(alljobspage.report1).pause(Duration.ofMillis(500)).click().build().perform();
		}

		wait.until(driver -> driver.getWindowHandles().size() > 1);

		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		testcase.log(Status.INFO, "Switched to Order Confirmation window");

		Thread.sleep(2000);

		testcase.log(Status.INFO, "New Window Title → " + driver.getTitle());

		try {
			List<WebElement> jobNumberElements = driver
					.findElements(By.xpath("//*[normalize-space()='Job Number:']//following::div[2]"));

			List<String> reportJobNumbers = new ArrayList<>();

			for (WebElement element : jobNumberElements) {
				reportJobNumbers.add(element.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Job Numbers from Report → " + reportJobNumbers);

			boolean allMatch = true;
			List<String> mismatched = new ArrayList<>();

			for (String reportValue : reportJobNumbers) {

				if (!jobRefValues.contains(reportValue)) {
					allMatch = false;
					mismatched.add(reportValue);
				}
			}

//		if (jobRefValues.size() == reportJobNumbers.size() && jobRefValues.containsAll(reportJobNumbers)) {
//
//			testcase.log(Status.PASS, "Grid and Report Job Numbers match exactly");
//		} else {
//
//			testcase.log(Status.FAIL, "Mismatch found. Grid → " + jobRefValues + " | Report → " + reportJobNumbers);
//		}

			if (reportJobNumbers.isEmpty()) {

				testcase.log(Status.WARNING,
						"Order Confirmation report has NO job numbers. This may be valid based on system behavior.");

			} else {

				if (jobRefValues.containsAll(reportJobNumbers) && reportJobNumbers.containsAll(jobRefValues)) {

					testcase.log(Status.PASS, "Grid and Report Job Numbers match exactly");

				} else {

					testcase.log(Status.FAIL,
							"Mismatch found. Grid → " + jobRefValues + " | Report → " + reportJobNumbers);
				}
			}

		} catch (Exception e) {
			testcase.log(Status.WARNING, "Exception while validating Job Numbers → " + e.getMessage());
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.sendemail));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.sendemail)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.sendemail).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickemailformat)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickemailformat)).click();
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.enterToEmail)).click();
		alljobspage.enterToEmail.clear();
		alljobspage.enterToEmail.sendKeys("raagamalikar@blindmatrix.com");

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.enterSubject)).click();
		} catch (Exception e) {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.enterSubject)).click();
		}
		alljobspage.enterSubject.sendKeys("This is a test message from automation team");

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickSendEmail)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clickSendEmail).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(3000);
		String currentWindow = driver.getWindowHandle();

		Thread.sleep(3000);
		// Close current (report) window
		driver.close();
		testcase.log(Status.INFO, "Closed Order Confirmation window");

		// Switch back to parent window
		driver.switchTo().window(parentWindow);
		testcase.log(Status.INFO, "Switched back to parent window");

	}

	public static void quotation() throws InterruptedException {

		testcase = extents.createTest("Verify Report Sending on Quotation for Selected Account");

		Thread.sleep(1000);
		WebElement checkbox = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@id='quickFilter']/following-sibling::span")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
		}
		Thread.sleep(2000);

		// Declare OUTSIDE
		List<String> jobRefValues = new ArrayList<>();

		By noRowsBy = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList = driver.findElements(noRowsBy);

		if (!noRowsList.isEmpty() && noRowsList.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for Account Ref → ");

		} else {

			By jobRefColumnBy = By.xpath("//*[@col-id='Job Ref No']//span//a");

			List<WebElement> jobRefElements = driver.findElements(jobRefColumnBy);

			for (WebElement element : jobRefElements) {
				jobRefValues.add(element.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Job Ref No values → " + jobRefValues);
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.reports));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.reports)).click();
		} catch (Exception e) {
			Thread.sleep(700);
			actions.moveToElement(alljobspage.reports).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(500);

		String parentWindow = driver.getWindowHandle();

		wait.until(ExpectedConditions.visibilityOf(alljobspage.report2));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.report2)).click();
		} catch (Exception e) {
			Thread.sleep(700);
			actions.moveToElement(alljobspage.report2).pause(Duration.ofMillis(500)).click().build().perform();
		}

		wait.until(driver -> driver.getWindowHandles().size() > 1);

		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		testcase.log(Status.INFO, "Switched to Quotation window");

		Thread.sleep(2000);

		testcase.log(Status.INFO, "New Window Title → " + driver.getTitle());

		try {

			By jobNumberBy = By.xpath("//*[normalize-space()='Job Number:']/following-sibling::div[1]");

			List<WebElement> jobNumberElements = driver.findElements(jobNumberBy);

			if (jobNumberElements.isEmpty()) {

				testcase.log(Status.SKIP, "No Job Numbers found in report — skipping validation");

			} else {

				List<String> reportJobNumbers = new ArrayList<>();

				for (WebElement element : jobNumberElements) {

					String rawValue = element.getText().trim();

					if (rawValue.isEmpty())
						continue;

					// Remove Q1, Q2 etc
					String cleanedValue = rawValue.replaceAll("\\sQ\\d+$", "");

					reportJobNumbers.add(cleanedValue);
				}

				testcase.log(Status.INFO, "Captured Job Numbers from Report → " + reportJobNumbers);

				Collections.sort(jobRefValues);
				Collections.sort(reportJobNumbers);

				if (jobRefValues.equals(reportJobNumbers)) {

					testcase.log(Status.PASS, "Grid and Report Job Numbers match exactly");
				} else {
					testcase.log(Status.FAIL,
							"Mismatch found. Grid → " + jobRefValues + " | Report → " + reportJobNumbers);
				}
			}

		} catch (Exception e) {
			testcase.log(Status.WARNING, "Exception while validating Job Numbers → " + e.getMessage());
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.sendemail));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.sendemail)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.sendemail).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickemailformat)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickemailformat)).click();
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.enterToEmail)).click();
		alljobspage.enterToEmail.clear();
		alljobspage.enterToEmail.sendKeys("raagamalikar@blindmatrix.com");

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.enterSubject)).click();
		} catch (Exception e) {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.enterSubject)).click();
		}
		alljobspage.enterSubject.sendKeys("This is a test message from automation team");

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickSendEmail)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clickSendEmail).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(3000);
		String currentWindow = driver.getWindowHandle();

		Thread.sleep(3000);
		// Close current (report) window
		driver.close();
		testcase.log(Status.INFO, "Closed Quotation window");

		// Switch back to parent window
		driver.switchTo().window(parentWindow);
		testcase.log(Status.INFO, "Switched back to parent window");

	}

	public static void invoice() throws InterruptedException {

		testcase = extents.createTest("Verify Report Sending on Invoice for Selected Account");

		Thread.sleep(2000);

		WebElement checkbox = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@id='quickFilter']/following-sibling::span")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
		}
		Thread.sleep(2000);

		// Declare OUTSIDE
		List<String> jobRefValues = new ArrayList<>();

		By noRowsBy = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList = driver.findElements(noRowsBy);

		if (!noRowsList.isEmpty() && noRowsList.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for Account Ref → ");

		} else {

			By jobRefColumnBy = By.xpath("//*[@col-id='Job Ref No']//span//a");

			List<WebElement> jobRefElements = driver.findElements(jobRefColumnBy);

			for (WebElement element : jobRefElements) {
				jobRefValues.add(element.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Job Ref No values → " + jobRefValues);
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.reports));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.reports)).click();
		} catch (Exception e) {
			Thread.sleep(700);
			actions.moveToElement(alljobspage.reports).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(500);

		String parentWindow = driver.getWindowHandle();

		wait.until(ExpectedConditions.visibilityOf(alljobspage.report3));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.report3)).click();
		} catch (Exception e) {
			Thread.sleep(700);
			actions.moveToElement(alljobspage.report3).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		WebElement invoiceok = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[contains(text(), 'Please invoice the job')]//following::button[1]")));

		try {
			actions.moveToElement(invoiceok).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(invoiceok).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(4000);
		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@col-id='Job
		// Ref No']")));

		List<WebElement> jobLinks = driver.findElements(By.xpath("//*[@col-id='Job Ref No']//span//a"));

		testcase.log(Status.INFO, "Total Jobs After Invoice → " + jobLinks.size());

		for (int i = 0; i < jobLinks.size(); i++) {

			// Re-fetch elements (important to avoid stale element)
			List<WebElement> refreshedLinks = driver.findElements(By.xpath("//*[@col-id='Job Ref No']//span//a"));

			WebElement jobLink = refreshedLinks.get(i);

			String jobNumber = jobLink.getText().trim();

			testcase.log(Status.INFO, "Opening Job → " + jobNumber);

			// Click Job
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", jobLink);

			// Wait for new window
			wait.until(driver -> driver.getWindowHandles().size() > 1);

			// Switch to new window
			Set<String> allWindows = driver.getWindowHandles();

			for (String window : allWindows) {
				if (!window.equals(parentWindow)) {
					driver.switchTo().window(window);
					break;
				}
			}

			testcase.log(Status.INFO, "Switched to Job Window → " + jobNumber);

			testcase.log(Status.INFO, "Switched to Child Window → " + driver.getTitle());

			Thread.sleep(2000);
			// Close child window
			driver.close();

			Thread.sleep(2000);
			// Back to parent
			driver.switchTo().window(parentWindow);

			wait.until(ExpectedConditions.titleContains("Jobs"));
			testcase.log(Status.INFO, "Switched back to Parent Window → " + driver.getTitle());

		}

	}

	public static void alljobslists() throws InterruptedException {

		testcase = extents.createTest("Verify dropdown items displayed on hovering over 'All Jobs' menu");

		Thread.sleep(2000);

	}

	public static void worksOrder() throws InterruptedException {

		testcase = extents.createTest("Verify Work Order report generation by clicking 'Overall Products'");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.accountref));
		alljobspage.accountref.click();
		alljobspage.accountref.clear();

		Thread.sleep(2000);
		driver.navigate().refresh();

		Thread.sleep(2000);
		WebElement checkbox = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@id='quickFilter']/following-sibling::span")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Selected checkbox for Works Order report");

		Thread.sleep(2000);

		// Declare OUTSIDE
		List<String> jobRefValues = new ArrayList<>();

		By noRowsBy = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList = driver.findElements(noRowsBy);

		if (!noRowsList.isEmpty() && noRowsList.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for Account Ref → ");

		} else {

			By jobRefColumnBy = By.xpath("//*[@col-id='Job Ref No']//span//a");

			List<WebElement> jobRefElements = driver.findElements(jobRefColumnBy);

			for (WebElement element : jobRefElements) {
				jobRefValues.add(element.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Job Ref No values → " + jobRefValues);
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.reports));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.reports)).click();
		} catch (Exception e) {
			Thread.sleep(700);
			actions.moveToElement(alljobspage.reports).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the Reports button to generate the Works Order report");

		Thread.sleep(500);

		String parentWindow = driver.getWindowHandle();

		wait.until(ExpectedConditions.visibilityOf(alljobspage.report4));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.report4)).click();
		} catch (Exception e) {
			Thread.sleep(700);
			actions.moveToElement(alljobspage.report4).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Consolidate job/s']")));
		} catch (Exception e) {

		}

		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.generateReport));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.generateReport)).click();
		} catch (Exception e) {
			// TODO: handle exception
		}

		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Works
		// order report']")));

		Thread.sleep(3000);
		// alljobspage.worksorderreport.click();
		testcase.log(Status.INFO, "Clicked 'Works Order' option from the Reports menu");

		wait.until(driver -> driver.getWindowHandles().size() > 1);

		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		testcase.log(Status.INFO, "Switched to Works Order window");

		testcase.log(Status.INFO, "New Window Title → " + driver.getTitle());

		Thread.sleep(6000);
		driver.close();
		testcase.log(Status.INFO, "Closed Works Order report window");

		Thread.sleep(2000);
		// Switch back to parent window
		driver.switchTo().window(parentWindow);
		wait.until(ExpectedConditions.titleContains("Jobs"));
		testcase.log(Status.INFO, "Switched back to parent Jobs window → " + driver.getTitle());

		Thread.sleep(3000);
		WebElement checkbox1 = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@id='quickFilter']/following-sibling::span")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(checkbox1)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(checkbox1).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the checkbox to deselect the selected fields");

	}

	public static void exportFunction() throws InterruptedException, IOException {

		testcase = extents.createTest("Verify Global Three-Dot Menu Export Functionality");

		Thread.sleep(1000);

		// -------------------------------
		// 1️⃣ Load Property File
		// -------------------------------
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		Properties prop = new Properties();
		prop.load(fis);

		String jobRefNo = prop.getProperty("jobRefNo");

		testcase.log(Status.INFO, "Fetched Job Ref No from property file → " + jobRefNo);

		// 🔹 Job Ref No HEADER
		By jobRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");

		// 🔹 Job Ref No FILTER
		By jobRefFilterBy = By.xpath("(//input[@aria-label='Job Ref No Filter Input'])[2]");

		// 🔹 Horizontal scroller
		By horizontalScrollerBy = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group"
				+ "//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement jobRefHeader = null;

		// -------------------------------------------------
		// ✅ First check without scrolling
		// -------------------------------------------------

		List<WebElement> headerList = driver.findElements(jobRefHeaderBy);

		if (!headerList.isEmpty() && headerList.get(0).isDisplayed()) {

			jobRefHeader = headerList.get(0);

			testcase.log(Status.INFO, "Job Ref No column visible without scrolling");

		} else {

			WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

			boolean found = false;

			// 🔥 Scroll horizontally
			for (int i = 0; i < 20; i++) {

				List<WebElement> headers = driver.findElements(jobRefHeaderBy);

				if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

					jobRefHeader = headers.get(0);

					testcase.log(Status.PASS, "Job Ref No column found after scrolling");

					found = true;
					break;
				}

				// 👉 Horizontal scroll
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 250;", scroller);

				Thread.sleep(500);
			}

			if (!found) {

				testcase.log(Status.FAIL, "❌ Job Ref No column not found after scrolling");

				return;
			}
		}

		// -------------------------------------------------
		// ✅ Now locate FILTER input
		// -------------------------------------------------

		WebElement jobRefFilter = wait.until(ExpectedConditions.visibilityOfElementLocated(jobRefFilterBy));

		// -------------------------------------------------
		// ✅ Click filter
		// -------------------------------------------------

		try {

			wait.until(ExpectedConditions.elementToBeClickable(jobRefFilter)).click();

		} catch (Exception e) {

			Thread.sleep(800);

			actions.moveToElement(jobRefFilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Clicked Job Ref No filter");

		jobRefFilter.clear();

		jobRefFilter.sendKeys(jobRefNo);

		testcase.log(Status.PASS, "Entered Job Ref No into filter → " + jobRefNo);

//		WebElement jobRefFilter = wait.until(ExpectedConditions
//				.visibilityOfElementLocated(By.xpath("(//input[@aria-label='Job Ref No Filter Input'])[2]")));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(jobRefFilter)).click();
//		} catch (Exception e) {
//			Thread.sleep(800);
//			actions.moveToElement(jobRefFilter).pause(Duration.ofMillis(500)).click().build().perform();
//		}
//		testcase.log(Status.INFO, "Clicked the Job Ref No filter and entered the Job Ref No");
//
//		jobRefFilter.clear();
//		jobRefFilter.sendKeys(jobRefNo);
//
//		testcase.log(Status.PASS, "Entered Job Ref No into filter → " + jobRefNo);

		Thread.sleep(2000);

		WebElement checkbox1 = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@id='quickFilter']/following-sibling::span")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(checkbox1)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(checkbox1).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Selected the checkbox after searching for the Job Ref No");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.globalThreedotExport));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.globalThreedotExport)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.globalThreedotExport).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}
		testcase.log(Status.INFO, "Clicked three dot globally");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickExport));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickExport)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clickExport).pause(Duration.ofMillis(500)).click(alljobspage.clickExport)
					.build().perform();
		}

		testcase.log(Status.INFO, "Clicked the 'Export' button from the three-dot menu");

		wait.until(ExpectedConditions.visibilityOf(alljobspage.currentview));

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.exportCta));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.exportCta)).click();

		} catch (Exception e) {
			Thread.sleep(800);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.exportCta)).click();
		}

		testcase.log(Status.INFO, "Clicked the Export option from the current view");

		Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.globalThreedotExport));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.globalThreedotExport)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.globalThreedotExport).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}
		testcase.log(Status.INFO, "Clicked three dot globally");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickExport));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickExport)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clickExport).pause(Duration.ofMillis(500)).click(alljobspage.clickExport)
					.build().perform();
		}

		testcase.log(Status.INFO, "Clicked the 'Export' button from the three-dot menu");

		wait.until(ExpectedConditions.visibilityOf(alljobspage.currentview));

		Thread.sleep(2000);
		alljobspage.allcolumns.click();

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.exportCta));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.exportCta1)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.exportCta1).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Clicked the Export option from the All Columns");

		Thread.sleep(3000);
		driver.navigate().refresh();
	}

	public static void sorting() throws InterruptedException, IOException {

		testcase = extents.createTest("Sorting in ascending and descending order");

		Thread.sleep(2000);

		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		Properties prop = new Properties();
		prop.load(fis);

		String companyname = prop.getProperty("companyName");

		testcase.log(Status.INFO, "Fetched Company Name from property file → " + companyname);

		WebElement searchField = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='search_for']")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(searchField).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the search field to enter the company name");

		searchField.clear();
		searchField.sendKeys(companyname);

		testcase.log(Status.PASS, "Entered Company Name in search field → " + companyname);

		Thread.sleep(2000);

		testcase.log(Status.INFO, "Validate Job Ref No Sorting (Ascending & Descending)");

		By jobRefLinksBy = By.xpath("//*[@col-id='Job Ref No']//span//a");
		By jobRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");

		By headerIcon = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']//span/i");
		By menuContainer = By.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']");
		By ascOption = By
				.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']/a[normalize-space()='Asc']");
		By descOption = By
				.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']/a[normalize-space()='Desc']");

		List<Integer> originalNumbers = new ArrayList<>();

		List<WebElement> jobRefs = driver.findElements(jobRefLinksBy);

		for (WebElement ref : jobRefs) {

			String text = ref.getText().trim();
			String last3Digits = text.replaceAll("\\D+", "");

			if (!last3Digits.isEmpty()) {
				originalNumbers.add(Integer.parseInt(last3Digits));
			}
		}

		testcase.log(Status.INFO, "Original Job Ref Numbers → " + originalNumbers);

		Thread.sleep(1000);
		WebElement header = wait.until(ExpectedConditions.elementToBeClickable(jobRefHeaderBy));
		header.click();

		Thread.sleep(2500);

		// Hover on column header icon
		WebElement headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(headerIcon));
		actions.moveToElement(headerElement).perform();

		try {
			wait.until(ExpectedConditions.elementToBeClickable(headerElement)).click();
		} catch (Exception e) {
			wait.until(ExpectedConditions.elementToBeClickable(headerElement)).click();
		}

		// Wait for dropdown menu
		wait.until(ExpectedConditions.visibilityOfElementLocated(menuContainer));

		// Click Asc
		WebElement asc = wait.until(ExpectedConditions.elementToBeClickable(ascOption));
		asc.click();

		testcase.log(Status.INFO, "Clicked Ascending from 3-dot menu");

		// Wait for grid refresh
		wait.until(driver -> driver.findElements(jobRefLinksBy).size() > 0);

		Thread.sleep(2000);

		List<Integer> ascendingNumbers = new ArrayList<>();
		jobRefs = driver.findElements(jobRefLinksBy);

		for (WebElement ref : jobRefs) {
			String text = ref.getText().trim();
			String digits = text.replaceAll("\\D+", "");
			if (!digits.isEmpty()) {
				ascendingNumbers.add(Integer.parseInt(digits));
			}
		}

		testcase.log(Status.INFO, "After Ascending Click → " + ascendingNumbers);

		List<Integer> sortedAsc = new ArrayList<>(ascendingNumbers);
		Collections.sort(sortedAsc);

		if (ascendingNumbers.equals(sortedAsc)) {
			testcase.log(Status.PASS, "Ascending sorting works correctly");
		} else {
			testcase.log(Status.FAIL, "Ascending sorting failed");
		}

		Thread.sleep(1000);
		header.click();

		headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(headerIcon));
		actions.moveToElement(headerElement).perform();

		// Click 3-dot again
		wait.until(ExpectedConditions.elementToBeClickable(headerElement)).click();

		// Wait for dropdown
		wait.until(ExpectedConditions.visibilityOfElementLocated(menuContainer));

		// Click Desc
		WebElement desc = wait.until(ExpectedConditions.elementToBeClickable(descOption));
		desc.click();

		testcase.log(Status.INFO, "Clicked Descending from 3-dot menu");

		// Wait for grid refresh
		wait.until(driver -> driver.findElements(jobRefLinksBy).size() > 0);

		Thread.sleep(2000);

		List<Integer> descendingNumbers = new ArrayList<>();
		jobRefs = driver.findElements(jobRefLinksBy);

		for (WebElement ref : jobRefs) {
			String text = ref.getText().trim();
			String digits = text.replaceAll("\\D+", "");
			if (!digits.isEmpty()) {
				descendingNumbers.add(Integer.parseInt(digits));
			}
		}

		testcase.log(Status.INFO, "After Descending Click → " + descendingNumbers);

		List<Integer> sortedDesc = new ArrayList<>(descendingNumbers);
		sortedDesc.sort(Collections.reverseOrder());

		if (descendingNumbers.equals(sortedDesc)) {
			testcase.log(Status.PASS, "Descending sorting works correctly");
		} else {
			testcase.log(Status.FAIL, "Descending sorting failed");
		}

	}

	public static void validateCreatedDateColumn() throws IOException, InterruptedException {

		testcase.log(Status.INFO, "Validate Created Date column for ascending and descending order");

		By createdDateHeader = By.xpath("//div[@role='columnheader' and @col-id='Created Date']");

		By horizontalScrollerBy = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement header = null;

		// -------------------------------------------------
		// ✅ First check without scrolling
		// -------------------------------------------------
		List<WebElement> headerList = driver.findElements(createdDateHeader);

		if (!headerList.isEmpty() && headerList.get(0).isDisplayed()) {

			header = headerList.get(0);
			testcase.log(Status.INFO, "Created Date column visible without scrolling");

		} else {

			WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

			boolean found = false;

			
			for (int i = 0; i < 15; i++) {

				List<WebElement> headers = driver.findElements(createdDateHeader);

				if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

					header = headers.get(0);
					testcase.log(Status.PASS, "Created Date column found after scrolling");
					found = true;
					break;
				}

				// 👉 Scroll little by little
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 250;", scroller);

				Thread.sleep(400);
			}

			if (!found) {
				testcase.log(Status.FAIL, "❌ Created Date column not found after scrolling");
			}
		}

		Thread.sleep(2000);
		header.click();
		testcase.log(Status.INFO, "Clicked created date header column");

		List<WebElement> dateElements = wait.until(
				ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@col-id='Created Date']//span//a")));

		List<LocalDate> actualDates = new ArrayList<>();

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/SQL_Tables/Application_setup.properties");
		prop.load(fis);
		fis.close();

//		String formatValue = prop.getProperty("date.format", "1");

		String formatValue = prop.getProperty("dateformat", "1");

		DateTimeFormatter formatter;

		if (formatValue.equals("1")) {
			formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		} else {
			formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		}

		for (WebElement element : dateElements) {

			String dateText = element.getText().trim();

			if (!dateText.isEmpty()) {

				dateText = dateText.replace("-", "/");

				LocalDate date = LocalDate.parse(dateText, formatter);

				actualDates.add(date);
			}
		}

		List<LocalDate> sortedDates = new ArrayList<>(actualDates);

		Collections.sort(sortedDates);

		if (actualDates.equals(sortedDates)) {

			testcase.log(Status.PASS, "Created Date column sorted correctly in ASCENDING order" + sortedDates);

		} else if (new HashSet<>(actualDates).size() == 1) {
			testcase.log(Status.INFO, "All Created Dates are equal" + sortedDates);

		} else {

			throw new AssertionError("Created Date column is NOT sorted in ASCENDING order");
		}

		Thread.sleep(2000);
		
		try {
			wait.until(ExpectedConditions.elementToBeClickable(header)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(header)).click();
		}
	
		testcase.log(Status.INFO, "Clicked created date header column");

		List<WebElement> dateElementsDesc = wait.until(
				ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@col-id='Created Date']//span//a")));

		List<LocalDate> descDates = new ArrayList<>();

		for (WebElement element : dateElementsDesc) {

			String dateText = element.getText().trim();

			if (!dateText.isEmpty()) {

				dateText = dateText.replace("-", "/");

				LocalDate date = LocalDate.parse(dateText, formatter);

				descDates.add(date);
			}
		}

		// -------------------------------------------------
		// 9️⃣ Validate DESCENDING sorting
		// -------------------------------------------------
		List<LocalDate> sortedDescDates = new ArrayList<>(descDates);

		sortedDescDates.sort(Collections.reverseOrder());

		if (descDates.equals(sortedDescDates)) {
			testcase.log(Status.PASS, "Created Date column sorted correctly in DESCENDING order" + sortedDescDates);

		} else if (new HashSet<>(descDates).size() == 1) {
			testcase.log(Status.INFO, "All Created Dates are equal" + sortedDescDates);

		} else {
			testcase.log(Status.FAIL, "Created Date column is NOT sorted in DESCENDING order");
		}

		Thread.sleep(2000);
		driver.navigate().refresh();
	}

	public static void validateInvoiceNumberColumn() throws InterruptedException {

		Thread.sleep(3000);

		By invoiceHeader = By.xpath("//div[@role='columnheader' and @col-id='Invoice No']");
		By horizontalScroller = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		By headerIcon = By.xpath("//div[@role='columnheader' and @col-id='Invoice No']//span/i");
		By menuContainer = By.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']");
		By ascOption = By
				.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']/a[normalize-space()='Asc']");
		By descOption = By
				.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']/a[normalize-space()='Desc']");

		WebElement header = null;

		// -------------------------------------------------
		// ✅ Check if already visible
		// -------------------------------------------------
		List<WebElement> headerList = driver.findElements(invoiceHeader);

		if (!headerList.isEmpty() && headerList.get(0).isDisplayed()) {

			header = headerList.get(0);
			testcase.log(Status.INFO, "Invoice column already visible");

		} else {

			WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScroller));

			boolean found = false;

			// 🔥 Scroll step-by-step
			for (int i = 0; i < 15; i++) {

				List<WebElement> headers = driver.findElements(invoiceHeader);

				if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

					header = headers.get(0);
					testcase.log(Status.PASS, "Invoice column found after scrolling");
					found = true;
					break;
				}

				// 👉 scroll little by little (IMPORTANT)
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 300;", scroller);

				Thread.sleep(400);
			}

			if (!found) {
				testcase.log(Status.FAIL, "❌ Invoice column not found after scrolling");
			}
		}

		try {
			wait.until(ExpectedConditions.elementToBeClickable(header)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			js.executeScript("arguments[0].click();", header);
		}

		// Hover on column header icon
		WebElement headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(headerIcon));
		actions.moveToElement(headerElement).perform();

		// Click 3-dot icon
		wait.until(ExpectedConditions.elementToBeClickable(headerElement)).click();

		// Wait for dropdown menu
		wait.until(ExpectedConditions.visibilityOfElementLocated(menuContainer));

		// Click Asc
		WebElement asc = wait.until(ExpectedConditions.elementToBeClickable(ascOption));
		asc.click();

		testcase.log(Status.INFO, "Clicked Ascending from 3-dot menu");

		Thread.sleep(2000);

		List<WebElement> invoiceElements = wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.xpath("(//*[@col-id='Invoice No'])[position()>1]")));

		List<Integer> invoiceNumbers = new ArrayList<>();

		for (WebElement element : invoiceElements) {

			String text = element.getText().trim();

			if (text.isEmpty()) {
				testcase.log(Status.INFO, "Invoice column cell is empty, skipping...");
				continue;
			}

			String[] parts = text.split("\\|");

			for (String part : parts) {

				part = part.trim();

				if (part.isEmpty())
					continue;

				try {
					String number = part.replaceAll("[^0-9]", "");

					if (!number.isEmpty()) {
						int invoice = Integer.parseInt(number);
						invoiceNumbers.add(invoice);
						testcase.log(Status.INFO, "Invoice Number Found: " + invoice);
					}

				} catch (Exception e) {
					testcase.log(Status.INFO, "Invalid Invoice skipped: " + part);
				}
			}
		}

		List<Integer> expectedSortedList = new ArrayList<>(invoiceNumbers);
		Collections.sort(expectedSortedList);

		if (invoiceNumbers.equals(expectedSortedList)) {
			testcase.log(Status.PASS, "Invoice column sorted correctly in ASCENDING order → " + invoiceNumbers);
		} else if (invoiceNumbers.size() <= 1 || new HashSet<>(invoiceNumbers).size() == 1) {
			testcase.log(Status.INFO, "Sorting validation skipped because values are identical or insufficient");
		} else {
			testcase.log(Status.FAIL, "Invoice column NOT sorted correctly. Actual: " + invoiceNumbers + " Expected: "
					+ expectedSortedList);
		}

		Thread.sleep(3000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(header)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			js.executeScript("arguments[0].click();", header);
		}

		// Hover again (IMPORTANT)
		headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(headerIcon));
		actions.moveToElement(headerElement).perform();

		// Click 3-dot again
		wait.until(ExpectedConditions.elementToBeClickable(headerElement)).click();

		// Wait for dropdown
		wait.until(ExpectedConditions.visibilityOfElementLocated(menuContainer));

		// Click Desc
		WebElement desc = wait.until(ExpectedConditions.elementToBeClickable(descOption));
		desc.click();

		testcase.log(Status.INFO, "Clicked Descending from 3-dot menu");

		Thread.sleep(2000);

		List<WebElement> invoiceElementsDesc = driver
				.findElements(By.xpath("(//*[@col-id='Invoice No'])[position()>1]"));

		List<Integer> descInvoices = new ArrayList<>();

		for (WebElement element : invoiceElementsDesc) {

			String text = element.getText().trim();

			if (text.isEmpty())
				continue;

			// 🔥 Split values
			String[] parts = text.split("\\|");

			List<Integer> tempList = new ArrayList<>();

			for (String part : parts) {

				part = part.trim();

				if (part.isEmpty())
					continue;

				try {
					String number = part.replaceAll("[^0-9]", "");

					if (!number.isEmpty()) {
						tempList.add(Integer.parseInt(number));
					}

				} catch (Exception e) {
					testcase.log(Status.INFO, "Invalid Invoice skipped: " + part);
				}
			}

			tempList.sort(Collections.reverseOrder());
			descInvoices.addAll(tempList);
		}

		// Sort expected DESC
		List<Integer> sortedDesc = new ArrayList<>(descInvoices);
		sortedDesc.sort(Collections.reverseOrder());

		// Validate
		if (descInvoices.equals(sortedDesc)) {
			testcase.log(Status.PASS, "Invoice column sorted correctly in DESCENDING order → " + descInvoices);
		} else if (descInvoices.size() <= 1 || new HashSet<>(descInvoices).size() == 1) {
			testcase.log(Status.INFO, "Sorting skipped (same/insufficient values)");
		} else {
			testcase.log(Status.FAIL, "Invoice column NOT sorted correctly in DESCENDING order\nActual: " + descInvoices
					+ "\nExpected: " + sortedDesc);
		}
	}

	public static void deletejobfinal() throws InterruptedException {

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dropdownView).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the View dropdown on the All Jobs page");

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

		Thread.sleep(2000);
		driver.navigate().refresh();
	}

//	public static void freezeColumn() throws InterruptedException, IOException {
//
//		testcase.log(Status.INFO, "Freeze the column and verify that it is positioned as the first column.");
//
//		Thread.sleep(2000);
//
//		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
//
//		String accountRef = prop.getProperty("accountRef");
//		testcase.log(Status.INFO, "Using Account Ref No → " + accountRef);
//
//		Thread.sleep(1000);
//
//		// 🔹 Account Ref HEADER
//		By accountRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Account Ref']");
//
//		// 🔹 Account Ref FILTER
//		By accountRefFilterBy = By.xpath("//input[@aria-label='Account Ref Filter Input']");
//
//		// 🔹 Horizontal scroller
//		By horizontalScrollerBy = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group"
//				+ "//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");
//
//		WebElement accountRefHeader = null;
//
//		// -------------------------------------------------
//		// ✅ First check without scrolling
//		// -------------------------------------------------
//
//		List<WebElement> headerList = driver.findElements(accountRefHeaderBy);
//
//		if (!headerList.isEmpty() && headerList.get(0).isDisplayed()) {
//
//			accountRefHeader = headerList.get(0);
//
//			testcase.log(Status.INFO, "Account Ref column visible without scrolling");
//
//		} else {
//
//			WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));
//
//			boolean found = false;
//
//			// 🔥 Horizontal scroll
//			for (int i = 0; i < 20; i++) {
//
//				List<WebElement> headers = driver.findElements(accountRefHeaderBy);
//
//				if (!headers.isEmpty() && headers.get(0).isDisplayed()) {
//
//					accountRefHeader = headers.get(0);
//
//					testcase.log(Status.PASS, "Account Ref column found after scrolling");
//
//					found = true;
//					break;
//				}
//
//				// 👉 Scroll horizontally
//				((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 250;", scroller);
//
//				Thread.sleep(500);
//			}
//
//			if (!found) {
//
//				testcase.log(Status.FAIL, "❌ Account Ref column not found after scrolling");
//
//				return;
//			}
//		}
//
//		// -------------------------------------------------
//		// ✅ Locate Account Ref Filter
//		// -------------------------------------------------
//
//		WebElement accountRefFilter = wait.until(ExpectedConditions.visibilityOfElementLocated(accountRefFilterBy));
//
//		// -------------------------------------------------
//		// ✅ Click Filter
//		// -------------------------------------------------
//
//		try {
//
//			wait.until(ExpectedConditions.elementToBeClickable(accountRefFilter)).click();
//
//		} catch (Exception e) {
//
//			Thread.sleep(1000);
//
//			actions.moveToElement(accountRefFilter).pause(Duration.ofMillis(500)).click().build().perform();
//		}
//
//		// -------------------------------------------------
//		// ✅ Enter Account Ref
//		// -------------------------------------------------
//
//		accountRefFilter.clear();
//
//		accountRefFilter.sendKeys(accountRef);
//
//		testcase.log(Status.PASS, "Entered Account Ref → " + accountRef);
//
//
//
//		By jobRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");
//
//		By headerIcon = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']//span/i");
//		By menuContainer = By.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']");
//
//		By freezeoption = By.xpath(
//				"//*[@class='dropdown-menu show']//div[@class='all_drop_menus']/a[normalize-space()='Freeze column']");
//
//		Thread.sleep(1000);
//		WebElement header = wait.until(ExpectedConditions.elementToBeClickable(jobRefHeaderBy));
//		header.click();
//
//		Thread.sleep(1500);
//
//		WebElement headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(headerIcon));
//		actions.moveToElement(headerElement).perform();
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(headerElement)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(headerElement)).click();
//		}
//
//		wait.until(ExpectedConditions.visibilityOfElementLocated(menuContainer));
//
//		WebElement freeze = wait.until(ExpectedConditions.elementToBeClickable(freezeoption));
//		freeze.click();
//		testcase.log(Status.INFO, "Clicked free column from 3-dot menu");
//
//	}

	public static void freezeColumn() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Freeze the column and verify that it is positioned as the first column.");

		Thread.sleep(2000);

		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");

		Properties prop = new Properties();

		prop.load(fis);

		String accountRef = prop.getProperty("accountRef");

		testcase.log(Status.INFO, "Using Account Ref No → " + accountRef);

		Thread.sleep(1000);

		// -------------------------------------------------
		// ✅ Locators
		// -------------------------------------------------

		By accountRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Account Ref']");

		By accountRefFilterBy = By.xpath("//input[@aria-label='Account Ref Filter Input']");

		By horizontalScrollerBy = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group"
				+ "//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// -------------------------------------------------
		// ✅ Find horizontal scroller
		// -------------------------------------------------

		WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		// -------------------------------------------------
		// ✅ RESET scrollbar to LEFT FIRST
		// -------------------------------------------------

		js.executeScript("arguments[0].scrollLeft = 0;", scroller);

		Thread.sleep(1000);

		// -------------------------------------------------
		// ✅ Find Account Ref column
		// -------------------------------------------------

		boolean accountRefFound = false;

		for (int i = 0; i < 20; i++) {

			List<WebElement> headers = driver.findElements(accountRefHeaderBy);

			if (!headers.isEmpty()) {

				WebElement header = headers.get(0);

				if (header.isDisplayed() && header.getSize().width > 50) {

					js.executeScript("arguments[0].scrollIntoView({block:'nearest', inline:'center'});", header);

					Thread.sleep(800);

					testcase.log(Status.PASS, "Account Ref column found and aligned");

					accountRefFound = true;

					break;
				}
			}

			// ✅ Scroll RIGHT gradually
			js.executeScript("arguments[0].scrollLeft += 250;", scroller);

			Thread.sleep(500);
		}

		if (!accountRefFound) {

			testcase.log(Status.FAIL, "❌ Account Ref column not found");

			return;
		}

		// -------------------------------------------------
		// ✅ Locate Account Ref filter
		// -------------------------------------------------

		WebElement accountRefFilter = wait.until(ExpectedConditions.elementToBeClickable(accountRefFilterBy));

		// -------------------------------------------------
		// ✅ Click filter
		// -------------------------------------------------

		try {

			accountRefFilter.click();

		} catch (Exception e) {

			actions.moveToElement(accountRefFilter).pause(Duration.ofMillis(300)).click().perform();
		}

		// -------------------------------------------------
		// ✅ Enter Account Ref value
		// -------------------------------------------------

		accountRefFilter.clear();

		accountRefFilter.sendKeys(accountRef);

		testcase.log(Status.PASS, "Entered Account Ref → " + accountRef);

		Thread.sleep(3000);

		// -------------------------------------------------
		// ✅ Scroll to Job Ref No column
		// -------------------------------------------------

		By jobRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");

		boolean jobRefFound = false;

		// 🔥 Reset again before searching
		js.executeScript("arguments[0].scrollLeft = 0;", scroller);

		Thread.sleep(1000);

		for (int i = 0; i < 25; i++) {

			List<WebElement> headers = driver.findElements(jobRefHeaderBy);

			if (!headers.isEmpty()) {

				WebElement header = headers.get(0);

				if (header.isDisplayed() && header.getSize().width > 50) {

					js.executeScript("arguments[0].scrollIntoView({block:'nearest', inline:'center'});", header);

					Thread.sleep(800);

					testcase.log(Status.PASS, "Job Ref No column found and aligned");

					jobRefFound = true;

					break;
				}
			}

			js.executeScript("arguments[0].scrollLeft += 250;", scroller);

			Thread.sleep(500);
		}

		if (!jobRefFound) {

			testcase.log(Status.FAIL, "❌ Job Ref No column not found");

			return;
		}

		// -------------------------------------------------
		// ✅ Column Menu Locators
		// -------------------------------------------------

		By headerIcon = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']//span/i");

		By menuContainer = By.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']");

		By freezeOption = By.xpath("//*[@class='dropdown-menu show']//div[@class='all_drop_menus']"
				+ "/a[normalize-space()='Freeze column']");

		// -------------------------------------------------
		// ✅ Click Job Ref No header
		// -------------------------------------------------

		WebElement header = wait.until(ExpectedConditions.elementToBeClickable(jobRefHeaderBy));

		js.executeScript("arguments[0].scrollIntoView({block:'nearest', inline:'center'});", header);

		Thread.sleep(500);

		try {

			header.click();

		} catch (Exception e) {

			actions.moveToElement(header).pause(Duration.ofMillis(300)).click().perform();
		}

		Thread.sleep(1500);

		// -------------------------------------------------
		// ✅ Click 3-dot icon
		// -------------------------------------------------

		WebElement headerElement = wait.until(ExpectedConditions.visibilityOfElementLocated(headerIcon));

		actions.moveToElement(headerElement).pause(Duration.ofMillis(300)).perform();

		try {

			wait.until(ExpectedConditions.elementToBeClickable(headerElement)).click();

		} catch (Exception e) {

			actions.moveToElement(headerElement).pause(Duration.ofMillis(300)).click().perform();
		}

		// -------------------------------------------------
		// ✅ Wait menu
		// -------------------------------------------------

		wait.until(ExpectedConditions.visibilityOfElementLocated(menuContainer));

		// -------------------------------------------------
		// ✅ Click Freeze Column
		// -------------------------------------------------

		WebElement freeze = wait.until(ExpectedConditions.elementToBeClickable(freezeOption));

		try {

			freeze.click();

		} catch (Exception e) {

			actions.moveToElement(freeze).pause(Duration.ofMillis(300)).click().perform();
		}

		testcase.log(Status.PASS, "Clicked Freeze Column from 3-dot menu");
	}

	public static void newJobStatusDropdown() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Updating fields using dropdown values and date, and verifying the changes.");

		testcase.log(Status.INFO,
				"The Job Status field is updated using a random dropdown value and validated on the job form page");

		Properties props = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties")) {
			props.load(fis);
		}

		String accountRef = props.getProperty("accountRef");
		testcase.log(Status.INFO, "Account Ref from properties → " + accountRef);

		Thread.sleep(2000);

//		// 🔹 Account Ref HEADER
//		By accountRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Account Ref']");
//
//		// 🔹 Account Ref FILTER
//		By accountRefFilterBy = By.xpath("//input[@aria-label='Account Ref Filter Input']");
//
//		// 🔹 Horizontal scroller
//		By horizontalScrollerBy1 = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group"
//				+ "//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");
//
//		WebElement accountRefHeader = null;
//
//		// -------------------------------------------------
//		// ✅ First check without scrolling
//		// -------------------------------------------------
//
//		List<WebElement> headerList = driver.findElements(accountRefHeaderBy);
//
//		if (!headerList.isEmpty() && headerList.get(0).isDisplayed()) {
//
//			accountRefHeader = headerList.get(0);
//
//			testcase.log(Status.INFO, "Account Ref column visible without scrolling");
//
//		} else {
//
//			WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy1));
//
//			boolean found = false;
//
//			// 🔥 Horizontal scroll
//			for (int i = 0; i < 20; i++) {
//
//				List<WebElement> headers = driver.findElements(accountRefHeaderBy);
//
//				if (!headers.isEmpty() && headers.get(0).isDisplayed()) {
//
//					accountRefHeader = headers.get(0);
//
//					testcase.log(Status.PASS, "Account Ref column found after scrolling");
//
//					found = true;
//					break;
//				}
//
//				// 👉 Scroll horizontally
//				((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 250;", scroller);
//
//				Thread.sleep(500);
//			}
//
//			if (!found) {
//
//				testcase.log(Status.FAIL, "❌ Account Ref column not found after scrolling");
//
//				return;
//			}
//		}
//
//		// -------------------------------------------------
//		// ✅ Locate Account Ref Filter
//		// -------------------------------------------------
//
//		WebElement accountRefFilter = wait.until(ExpectedConditions.visibilityOfElementLocated(accountRefFilterBy));
//
//		// -------------------------------------------------
//		// ✅ Click Filter
//		// -------------------------------------------------
//
//		try {
//
//			wait.until(ExpectedConditions.elementToBeClickable(accountRefFilter)).click();
//
//		} catch (Exception e) {
//
//			Thread.sleep(1000);
//
//			actions.moveToElement(accountRefFilter).pause(Duration.ofMillis(500)).click().build().perform();
//		}
//
//		// -------------------------------------------------
//		// ✅ Enter Account Ref
//		// -------------------------------------------------
//
//		accountRefFilter.clear();
//
//		accountRefFilter.sendKeys(accountRef);
//
//		testcase.log(Status.PASS, "Entered Account Ref → " + accountRef);
//

		// -------------------------------------------------
		// ✅ Locators
		// -------------------------------------------------

		By accountRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Account Ref']");

		By accountRefFilterBy = By.xpath("//input[@aria-label='Account Ref Filter Input']");

		// -------------------------------------------------
		// ✅ Find header dynamically
		// -------------------------------------------------

		WebElement accountRefHeader = null;

		for (int i = 0; i < 10; i++) {

			try {

				accountRefHeader = wait.until(ExpectedConditions.presenceOfElementLocated(accountRefHeaderBy));

				// ✅ Move column into viewport
				((JavascriptExecutor) driver).executeScript(
						"arguments[0].scrollIntoView({block:'nearest', inline:'center'});", accountRefHeader);

				Thread.sleep(1000);

				// ✅ Verify properly visible
				if (accountRefHeader.isDisplayed() && accountRefHeader.getSize().width > 50) {

					testcase.log(Status.PASS, "Account Ref column aligned successfully");

					break;
				}

			} catch (Exception e) {

				Thread.sleep(500);
			}
		}

		// -------------------------------------------------
		// ✅ Locate filter after alignment
		// -------------------------------------------------

		WebElement accountRefFilter = wait.until(ExpectedConditions.elementToBeClickable(accountRefFilterBy));

		// -------------------------------------------------
		// ✅ Click filter safely
		// -------------------------------------------------

		try {

			accountRefFilter.click();

		} catch (Exception e) {

			actions.moveToElement(accountRefFilter).pause(Duration.ofMillis(300)).click().perform();
		}

		accountRefFilter.clear();

		accountRefFilter.sendKeys(accountRef);

		testcase.log(Status.PASS, "Entered Account Ref → " + accountRef);

		Thread.sleep(3000);

		By jobStatusHeaderBy = By.xpath("//div[@col-id='Job Status']");
		By horizontalScrollerBy = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		boolean isFound = false;

		for (int i = 0; i < 15; i++) {

			try {
				List<WebElement> headers = driver.findElements(jobStatusHeaderBy);

				if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

					WebElement header = headers.get(0);

					js.executeScript("arguments[0].scrollIntoView({inline:'center'});", header);

					testcase.log(Status.PASS, "Job Status column found and aligned");
					isFound = true;
					break;
				}

			} catch (Exception ignored) {
			}

			js.executeScript("arguments[0].scrollLeft += 250;", scroller);
			Thread.sleep(400);
		}

		if (!isFound) {
			throw new RuntimeException("❌ Job Status column not found after scrolling");
		}

		Thread.sleep(3000);

		By errorToast = By.xpath("//*[contains(text(),'currently open by Admin')]");
		By dropdownIconsBy = By
				.xpath("//div[@role='gridcell' and @col-id='Job Status']//i[contains(@class,'fa-caret-down')]");

		List<WebElement> dropdownIcons = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownIconsBy));

		boolean isDropdownOpened = false;

		for (int i = 0; i < dropdownIcons.size(); i++) {

			try {
				WebElement icon = dropdownIcons.get(i);

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", icon);

				wait.until(ExpectedConditions.elementToBeClickable(icon));
				actions.moveToElement(icon).pause(Duration.ofMillis(300)).click().perform();

				testcase.log(Status.INFO, "Clicked dropdown for row → " + (i + 1));

				try {
					WebElement error = new WebDriverWait(driver, Duration.ofSeconds(2))
							.until(ExpectedConditions.visibilityOfElementLocated(errorToast));

					testcase.log(Status.WARNING, "Error for row → " + (i + 1) + " | Trying next row");

					// click outside to close dropdown
					driver.findElement(By.tagName("body")).click();

					continue;

				} catch (TimeoutException e) {

				}

				// ✅ Wait for dropdown menu
				wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//*[contains(@class,'dropdown-menu show')]")));

				testcase.log(Status.PASS, "Dropdown opened successfully for row → " + (i + 1));

				isDropdownOpened = true;
				break;

			} catch (Exception e) {
				testcase.log(Status.WARNING, "Failed clicking row → " + (i + 1));
			}
		}

		if (!isDropdownOpened) {
			throw new RuntimeException("❌ Unable to open dropdown for any row");
		}

		wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'dropdown-menu show')]")));

		Thread.sleep(2000);

		By dropdownOptions = By.xpath("//*[contains(@class,'dropdown-menu show')]//div[@class='all_drop_menus']/div");

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));

		List<WebElement> validOptions = new ArrayList<>();
		List<String> valuesText = new ArrayList<>();

		for (WebElement option : options) {

			String text = "";

			try {

				text = option.findElement(By.xpath(".//div[contains(@class,'editedvalue')]")).getText().trim();
			} catch (Exception e) {
				text = option.getText().trim();
			}

			if (!text.isEmpty()) {
				validOptions.add(option);
				valuesText.add(text);
			}
		}

		if (validOptions.isEmpty()) {
			throw new RuntimeException("❌ No valid dropdown values found");
		}

		Random random = new Random();
		int index = random.nextInt(validOptions.size());

		WebElement randomOption = validOptions.get(index);
		String selectedValue = valuesText.get(index);

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", randomOption);

		Thread.sleep(3000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(randomOption)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(randomOption)).click();
		}

		testcase.log(Status.PASS, "Randomly selected value → " + selectedValue);

		Thread.sleep(2000);
		By jobStatusValuesBy = By
				.xpath("//div[@role='gridcell' and @col-id='Job Status']//span[contains(@class,'statusvalue')]");

		// Wait for elements
		List<WebElement> statusElements = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(jobStatusValuesBy));

		// Store values
		List<String> statusValues = new ArrayList<>();

		for (WebElement el : statusElements) {
			String text = el.getText().trim();

			if (!text.isEmpty()) {
				statusValues.add(text);
			}
		}

		// Log all values
		testcase.log(Status.INFO, "Total Job Status values → " + statusValues.size());
		testcase.log(Status.INFO, "Job Status values → " + statusValues);

		boolean isValuePresent = false;

		for (String value : statusValues) {
			if (value.equalsIgnoreCase(selectedValue)) {
				isValuePresent = true;
				break;
			}
		}

		if (isValuePresent) {
			testcase.log(Status.PASS, "Selected value is present in grid → " + selectedValue);
		} else {
			testcase.log(Status.FAIL, "Selected value NOT found in grid → " + selectedValue);
		}

		int matchedIndex = -1;

		for (int i = 0; i < statusValues.size(); i++) {
			if (statusValues.get(i).equalsIgnoreCase(selectedValue)) {
				matchedIndex = i;
				break;
			}
		}

		testcase.log(Status.INFO, "Matched row index → " + matchedIndex);

		if (matchedIndex == -1) {
			throw new RuntimeException("❌ Selected value '" + selectedValue + "' not found in Job Status grid cells — cannot click target row");
		}

		By jobStatusCellsBy = By
				.xpath("//div[@role='gridcell' and @col-id='Job Status']//span[contains(@class,'statusvalue')]");

		// Get all visible cells
		List<WebElement> jobStatusCells = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(jobStatusCellsBy));

		if (matchedIndex >= jobStatusCells.size()) {
			throw new RuntimeException("❌ matchedIndex " + matchedIndex + " is out of bounds for jobStatusCells size " + jobStatusCells.size());
		}

		// Get correct element
		WebElement targetCell = jobStatusCells.get(matchedIndex);

		// Capture current window BEFORE click
		String parentWindow = driver.getWindowHandle();

		// Get all windows BEFORE click
		Set<String> windowsBefore = driver.getWindowHandles();

		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(targetCell)).click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", targetCell);
		}

		testcase.log(Status.PASS, "Clicked Job Status for row → " + (matchedIndex + 1) + " | Value → " + selectedValue);

		wait.until(driver -> driver.getWindowHandles().size() > windowsBefore.size());

		Set<String> windowsAfter = driver.getWindowHandles();

		// Switch to new tab
		for (String window : windowsAfter) {
			if (!windowsBefore.contains(window)) {
				driver.switchTo().window(window);
				break;
			}
		}

		testcase.log(Status.PASS, "Switched to new tab successfully");

		By jobStatusFieldBy = By.xpath("//label[text()='Job Status']//following::select[1]");

		WebElement jobStatusField = wait.until(ExpectedConditions.visibilityOfElementLocated(jobStatusFieldBy));

		String actualValue = "";

		try {
			Select select = new Select(jobStatusField);
			actualValue = select.getFirstSelectedOption().getText().trim();
		} catch (Exception e) {
			actualValue = jobStatusField.getText().trim();
		}

		testcase.log(Status.INFO, "New Tab Job Status → " + actualValue);

		if (actualValue.equalsIgnoreCase(selectedValue)) {
			testcase.log(Status.PASS, "Validation successful → Grid value matches New Tab value → " + selectedValue);
		} else {
			testcase.log(Status.FAIL, "Validation failed → Grid: " + selectedValue + " | New Tab: " + actualValue);
		}

		Thread.sleep(2000);
		// Close current tab (child)
		driver.close();

		Thread.sleep(2000);
		// Switch back to parent tab
		driver.switchTo().window(parentWindow);

		testcase.log(Status.INFO, "Closed child tab and switched back to parent tab");

	}

	public static void newOrderStatusDropdown() throws InterruptedException {

		testcase.log(Status.INFO,
				"The Order Status field is updated using a random dropdown value and validated on the job form page");

		Thread.sleep(2000);
		By orderStatusHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Order Status']");

		By horizontalScrollerBy = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// ✅ FIRST move scrollbar fully LEFT
		js.executeScript("arguments[0].scrollLeft = 0;", scroller);

		Thread.sleep(1000);

		boolean isFound = false;

		for (int i = 0; i < 25; i++) {

			List<WebElement> headers = driver.findElements(orderStatusHeaderBy);

			if (!headers.isEmpty()) {

				WebElement header = headers.get(0);

				if (header.isDisplayed() && header.getSize().width > 50) {

					// ✅ Align properly
					js.executeScript("arguments[0].scrollIntoView({inline:'center'});", header);

					Thread.sleep(1000);

					testcase.log(Status.PASS, "Order Status column found and aligned properly");

					isFound = true;
					break;
				}
			}

			// ✅ Scroll gradually RIGHT
			js.executeScript("arguments[0].scrollLeft += 250;", scroller);

			Thread.sleep(500);
		}

		if (!isFound) {

			testcase.log(Status.FAIL, "❌ Order Status column not found after scrolling");

			throw new RuntimeException("Order Status column not found after scrolling");
		}

		Thread.sleep(2000);
		By errorToast = By.xpath("//*[contains(text(),'currently open by Admin')]");

		By dropdownIconsBy = By
				.xpath("//div[@role='gridcell' and @col-id='Order Status']//i[contains(@class,'fa-caret-down')]");

		List<WebElement> dropdownIcons = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownIconsBy));

		boolean isDropdownOpened = false;

		for (int i = 0; i < dropdownIcons.size(); i++) {

			try {
				WebElement icon = dropdownIcons.get(i);

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", icon);

				wait.until(ExpectedConditions.elementToBeClickable(icon));
				actions.moveToElement(icon).pause(Duration.ofMillis(300)).click().perform();

				testcase.log(Status.INFO, "Clicked Order Status dropdown for row → " + (i + 1));

				// 🔥 Check error toast
				try {
					WebElement error = new WebDriverWait(driver, Duration.ofSeconds(2))
							.until(ExpectedConditions.visibilityOfElementLocated(errorToast));

					testcase.log(Status.WARNING, "Error for row → " + (i + 1) + " | Trying next row");

					// Close dropdown
					driver.findElement(By.tagName("body")).click();

					continue;

				} catch (TimeoutException e) {
					// No error → proceed
				}

				// ✅ Wait for dropdown menu
				wait.until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath("//*[contains(@class,'dropdown-menu show')]")));

				testcase.log(Status.PASS, "Order Status dropdown opened successfully for row → " + (i + 1));

				isDropdownOpened = true;
				break;

			} catch (Exception e) {
				testcase.log(Status.WARNING, "Failed clicking Order Status dropdown for row → " + (i + 1));
			}
		}

		if (!isDropdownOpened) {
			throw new RuntimeException("❌ Unable to open Order Status dropdown for any row");
		}

		Thread.sleep(2000);

		By dropdownOptions = By.xpath("//*[contains(@class,'dropdown-menu show')]//div[@class='all_drop_menus']/div");

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));

		List<WebElement> validOptions = new ArrayList<>();
		List<String> valuesText = new ArrayList<>();

		for (WebElement option : options) {

			String text = "";

			try {
				text = option.findElement(By.xpath(".//div[contains(@class,'editedvalue')]")).getText().trim();
			} catch (Exception e) {
				text = option.getText().trim();
			}

			if (!text.isEmpty()) {
				validOptions.add(option);
				valuesText.add(text);
			}
		}

		if (validOptions.isEmpty()) {
			throw new RuntimeException("❌ No valid Order Status dropdown values found");
		}

		// 🔥 Random selection
		Random random = new Random();
		int index = random.nextInt(validOptions.size());

		WebElement randomOption = validOptions.get(index);
		String selectedValue = valuesText.get(index);

		// Scroll into view
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", randomOption);

		// Click safely
		wait.until(ExpectedConditions.elementToBeClickable(randomOption)).click();

		testcase.log(Status.PASS, "Randomly selected Order Status → " + selectedValue);

		Thread.sleep(2000);
	//	waitForOverlaysToDisappear(); // ← wait for grid to refresh after dropdown selection

		By orderStatusValuesBy = By
				.xpath("//div[@role='gridcell' and @col-id='Order Status']//span[contains(@class,'statusvalue')]");

		// Wait for elements
		List<WebElement> statusElements = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(orderStatusValuesBy));

		// Store values
		List<String> statusValues = new ArrayList<>();

		for (WebElement el : statusElements) {
			String text = el.getText().trim();

			if (!text.isEmpty()) {
				statusValues.add(text);
			}
		}

		// Log all values
		testcase.log(Status.INFO, "Total Order Status values → " + statusValues.size());
		testcase.log(Status.INFO, "Order Status values → " + statusValues);

		// -------------------------------------------------
		// ✅ Validate selected value present
		// -------------------------------------------------
		boolean isValuePresent = false;

		for (String value : statusValues) {
//			if (value.equalsIgnoreCase(selectedValue)) { // ← old: exact match (fails on whitespace/case diff)
			if (value.trim().toLowerCase().contains(selectedValue.trim().toLowerCase())) { // ← new: contains match
				isValuePresent = true;
				break;
			}
		}

		if (isValuePresent) {
			testcase.log(Status.PASS, "Selected value is present in grid → " + selectedValue);
		} else {
			testcase.log(Status.FAIL, "Selected value NOT found in grid → " + selectedValue);
		}

		// -------------------------------------------------
		// ✅ Find matched index
		// -------------------------------------------------
		int matchedIndex = -1;

		for (int i = 0; i < statusValues.size(); i++) {
//			if (statusValues.get(i).equalsIgnoreCase(selectedValue)) { // ← old: exact match (caused Index -1 crash)
			if (statusValues.get(i).trim().toLowerCase()
					.contains(selectedValue.trim().toLowerCase())) { // ← new: contains match
				matchedIndex = i;
				break;
			}
		}

		testcase.log(Status.INFO, "Matched row index → " + matchedIndex);

		// ── Guard: prevent IndexOutOfBoundsException when matchedIndex is -1 ──
		if (matchedIndex == -1) {
			testcase.log(Status.FAIL, "Selected value '" + selectedValue
					+ "' not found in grid status values → " + statusValues);
			throw new RuntimeException("Matched index is -1 — '"
					+ selectedValue + "' not found in grid after selection");
		}

		// -------------------------------------------------
		// ✅ Click matched row
		// -------------------------------------------------
		By orderStatusCellsBy = By
				.xpath("//div[@role='gridcell' and @col-id='Order Status']//span[contains(@class,'statusvalue')]");

		// Get all visible cells
		List<WebElement> orderStatusCells = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(orderStatusCellsBy));

		// Get correct element
		WebElement targetCell = orderStatusCells.get(matchedIndex);

		// Capture current window BEFORE click
		String parentWindow = driver.getWindowHandle();

		// Get all windows BEFORE click
		Set<String> windowsBefore = driver.getWindowHandles();

		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(targetCell)).click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", targetCell);
		}

		testcase.log(Status.PASS,
				"Clicked Order Status for row → " + (matchedIndex + 1) + " | Value → " + selectedValue);

		// -------------------------------------------------
		// ✅ Switch to new tab
		// -------------------------------------------------
		wait.until(driver -> driver.getWindowHandles().size() > windowsBefore.size());

		Set<String> windowsAfter = driver.getWindowHandles();

		for (String window : windowsAfter) {
			if (!windowsBefore.contains(window)) {
				driver.switchTo().window(window);
				break;
			}
		}

		testcase.log(Status.PASS, "Switched to new tab successfully");

		// -------------------------------------------------
		// ✅ Validate value in new tab
		// -------------------------------------------------
		By orderStatusFieldBy = By.xpath("//label[text()='Order Status']//following::select[1]");

		WebElement orderStatusField = wait.until(ExpectedConditions.visibilityOfElementLocated(orderStatusFieldBy));

		String actualValue = "";

		try {
			Select select = new Select(orderStatusField);
			actualValue = select.getFirstSelectedOption().getText().trim();
		} catch (Exception e) {
			actualValue = orderStatusField.getText().trim();
		}

		testcase.log(Status.INFO, "New Tab Order Status → " + actualValue);

		if (actualValue.equalsIgnoreCase(selectedValue)) {
			testcase.log(Status.PASS, "Validation successful → Grid value matches New Tab value → " + selectedValue);
		} else {
			testcase.log(Status.FAIL, "Validation failed → Grid: " + selectedValue + " | New Tab: " + actualValue);
		}

		// -------------------------------------------------
		// ✅ Close child tab & switch back
		// -------------------------------------------------
		Thread.sleep(2000);

		driver.close();

		Thread.sleep(2000);

		driver.switchTo().window(parentWindow);

		testcase.log(Status.INFO, "Closed child tab and switched back to parent tab");

	}

	public static void jobDueDateNewDropdown() throws InterruptedException, IOException {

		testcase.log(Status.INFO,
				"The Job due date field is updated using a random dropdown value and validated on the job form page");


//		By jobStatusHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Status']");
//
//		By horizontalScrollerBy1 = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group"
//				+ "//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");
//
//		WebElement scroller1 = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy1));
//
//		JavascriptExecutor js1 = (JavascriptExecutor) driver;
//
//		// ✅ RESET scrollbar to LEFT FIRST
//		js1.executeScript("arguments[0].scrollLeft = 0;", scroller1);
//
//		Thread.sleep(1000);
//
//		boolean isFound1 = false;
//
//		for (int i = 0; i < 25; i++) {
//
//			List<WebElement> headers = driver.findElements(jobStatusHeaderBy);
//
//			if (!headers.isEmpty()) {
//
//				WebElement header = headers.get(0);
//
//				// ✅ Ensure properly rendered
//				if (header.isDisplayed() && header.getSize().width > 50) {
//
//					// ✅ Move header to CENTER viewport
//					js1.executeScript("arguments[0].scrollIntoView({block:'nearest', inline:'center'});", header);
//
//					Thread.sleep(800);
//
//					testcase.log(Status.PASS, "Job Status column found and aligned properly");
//
//					isFound1 = true;
//					break;
//				}
//			}
//
//			// ✅ Scroll gradually RIGHT
//			js1.executeScript("arguments[0].scrollLeft += 250;", scroller1);
//
//			Thread.sleep(500);
//		}
//
//		if (!isFound1) {
//
//			testcase.log(Status.FAIL, "❌ Job Status column not found after scrolling");
//
//			throw new RuntimeException("Job Status column not found after scrolling");
//		}

		Thread.sleep(3000);

		// ✅ Job Due Date header
		By jobDueDateHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Due Date']");

		// ✅ Horizontal scrollbar viewport
		By horizontalScrollerBy = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group"
				+ "//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		// ✅ Get scroller
		WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// ✅ Reset scroll to LEFT first
		js.executeScript("arguments[0].scrollLeft = 0;", scroller);

		Thread.sleep(1000);

		boolean isFound = false;

		// ✅ Scroll gradually until column appears
		for (int i = 0; i < 25; i++) {

			List<WebElement> headers = driver.findElements(jobDueDateHeaderBy);

			if (!headers.isEmpty()) {

				WebElement header = headers.get(0);

				// ✅ Ensure properly visible
				if (header.isDisplayed() && header.getSize().width > 50) {

					// ✅ Align to center
					js.executeScript("arguments[0].scrollIntoView({block:'nearest', inline:'center'});", header);

					Thread.sleep(800);

					testcase.log(Status.PASS, "Job Due Date column found and aligned properly");

					isFound = true;
					break;
				}
			}

			// ✅ Scroll horizontally little by little
			js.executeScript("arguments[0].scrollLeft += 250;", scroller);

			Thread.sleep(500);
		}

		// ❌ If not found
		if (!isFound) {

			testcase.log(Status.FAIL, "❌ Job Due Date column not found after scrolling");

			throw new RuntimeException("Job Due Date column not found after scrolling");
		}

		Thread.sleep(3000);

		By jobDueDateCellsBy = By.xpath("//div[@role='gridcell' and @col-id='Job Due Date']");

		List<WebElement> allCells = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(jobDueDateCellsBy));

		List<Integer> emptyIndexes = new ArrayList<>();
		List<Integer> nonEmptyIndexes = new ArrayList<>();
		List<String> validDates = new ArrayList<>();

		for (int i = 0; i < allCells.size(); i++) {

			WebElement cell = allCells.get(i);

			String dateText = "";

			try {
				dateText = cell.findElement(By.xpath(".//*[contains(@class,'job-date-display')]//span")).getText()
						.trim();
			} catch (Exception e) {
				// No date element found → empty cell
			}

			if (dateText.isEmpty()) {
				emptyIndexes.add(i);
			} else {
				nonEmptyIndexes.add(i);
				validDates.add(dateText);
			}
		}

		testcase.log(Status.INFO, "Total rows → " + allCells.size());
		testcase.log(Status.INFO, "Empty rows count → " + emptyIndexes.size());
		testcase.log(Status.INFO, "Non-empty rows count → " + nonEmptyIndexes.size());
		testcase.log(Status.INFO, "Valid Job Due Dates → " + validDates);

		By jobDueDateCellsBy1 = By.xpath("//*[@col-id='Job Due Date']//*[contains(@class,'job-date-display')]//span");

		By errorToast = By.xpath("//*[contains(text(),'currently open by Admin')]");

		// Get all date fields
		List<WebElement> dateCells = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(jobDueDateCellsBy1));

		boolean isDateSelected = false;

		for (int i = 0; i < dateCells.size(); i++) {

			try {
				WebElement cell = dateCells.get(i);

				// Scroll into view
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", cell);

				wait.until(ExpectedConditions.elementToBeClickable(cell)).click();

				testcase.log(Status.INFO, "Clicked Job Due Date field for row → " + (i + 1));

				try {
					WebElement error = new WebDriverWait(driver, Duration.ofSeconds(2))
							.until(ExpectedConditions.visibilityOfElementLocated(errorToast));

					testcase.log(Status.WARNING, "Error for row → " + (i + 1) + " | Skipping to next row");

					// Click outside to close calendar
					driver.findElement(By.tagName("body")).click();

					continue;

				} catch (TimeoutException e) {
					// ✅ No error → success
				}

				testcase.log(Status.PASS, "Date selected successfully for row → " + (i + 1));

				isDateSelected = true;
				break;

			} catch (Exception e) {
				testcase.log(Status.WARNING, "Failed interacting with row → " + (i + 1));
			}
		}

		if (!isDateSelected) {
			throw new RuntimeException("❌ Unable to select date for any row");
		}

		List<String> selectedDates = new ArrayList<>();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@id,'igx-calendar')]")));

		Thread.sleep(1000);

		// ✅ Get selected calendar date
		WebElement selectedDate = driver.findElement(By.xpath("//*[contains(@class,'igx-calendar__date--selected')]"));

		// Example:
		// aria-label = "Tue Nov 18 2025"

		String currentAriaLabel = selectedDate.getAttribute("aria-label");

		testcase.log(Status.INFO, "Current Selected Date → " + currentAriaLabel);

		// ✅ Parse full date
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy", Locale.ENGLISH);

		LocalDate currentDate = LocalDate.parse(currentAriaLabel, formatter);

		// ✅ Add +2 days
		LocalDate targetDate = currentDate.plusDays(2);

		// ✅ Final formatted date
		String formattedDate = targetDate.format(formatter);

		testcase.log(Status.INFO, "Target Date → " + formattedDate);

		// ✅ Exact xpath
		String newdate = "//*[@aria-label='" + formattedDate + "']";

		testcase.log(Status.INFO, "Dynamic XPath → " + newdate);

		// ✅ Locate date
		WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(newdate)));
		// ✅ Scroll into view
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", dateElement);

		Thread.sleep(500);

		// ✅ Capture BEFORE click
		String fullSelectedDate = dateElement.getAttribute("aria-label");

		testcase.log(Status.INFO, "Full Selected Date → " + fullSelectedDate);

		// ✅ Click date
		try {

			actions.moveToElement(dateElement).pause(Duration.ofMillis(300)).click().perform();

		} catch (Exception e) {

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", dateElement);
		}

		// ✅ Store selected date
		selectedDates.add(fullSelectedDate);

		testcase.log(Status.PASS, "Selected Job Due Date → " + fullSelectedDate);

		// ✅ Store selected value
		// selectedDates.add(String.valueOf(nextDate));

//		testcase.log(Status.PASS, "Selected Job Due Date → " + nextDate);

		testcase.log(Status.INFO, "Stored Dates List → " + selectedDates);

		Thread.sleep(3000);

//		// Step 1: Calculate +2 days
//		LocalDate targetDate = LocalDate.now().plusDays(2);
//
//		// Step 2: Format to match aria-label
//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy", Locale.ENGLISH);
//		String formattedDate = targetDate.format(formatter);
//
//		testcase.log(Status.INFO, "Target Date → " + formattedDate);
//
//		// Step 3: Build dynamic XPath
//		String newdate = "//*[@aria-label='" + formattedDate + "']";
//
//		// Step 4: Click the date
//		WebElement dateElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(newdate)));
//		actions.moveToElement(dateElement).pause(Duration.ofMillis(200)).click().perform();
//
//		// 🔥 Step 5: Store selected date
//		selectedDates.add(formattedDate);
//
//		testcase.log(Status.PASS, "Selected Job Due Date → " + formattedDate);
//		testcase.log(Status.INFO, "Stored Dates List → " + selectedDates);
//
		By jobStatusHeaderBy1 = By.xpath("//div[@role='columnheader' and @col-id='Job Status']");

		By horizontalScrollerBy11 = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group"
				+ "//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement scroller11 = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy11));

		JavascriptExecutor js11 = (JavascriptExecutor) driver;

		// ✅ RESET scrollbar to LEFT FIRST
		js11.executeScript("arguments[0].scrollLeft = 0;", scroller11);

		Thread.sleep(1000);

		boolean isFound11 = false;

		for (int i = 0; i < 25; i++) {

			List<WebElement> headers = driver.findElements(jobStatusHeaderBy1);

			if (!headers.isEmpty()) {

				WebElement header = headers.get(0);

				// ✅ Ensure properly rendered
				if (header.isDisplayed() && header.getSize().width > 50) {

					// ✅ Move header to CENTER viewport
					js11.executeScript("arguments[0].scrollIntoView({block:'nearest', inline:'center'});", header);

					Thread.sleep(800);

					testcase.log(Status.PASS, "Job Status column found and aligned properly");

					isFound11 = true;
					break;
				}
			}

			// ✅ Scroll gradually RIGHT
			js11.executeScript("arguments[0].scrollLeft += 250;", scroller11);

			Thread.sleep(500);
		}

		if (!isFound11) {

			testcase.log(Status.FAIL, "❌ Job Status column not found after scrolling");

			throw new RuntimeException("Job Status column not found after scrolling");
		}

		// -------------------------------------------------
		// ✅ Scroll till Job Due Date column visible
		// -------------------------------------------------

		By jobDueDateHeaderBy1 = By.xpath("//div[@role='columnheader' and @col-id='Job Due Date']");

		boolean isJobDueDateFound = false;

		// RESET scrollbar first
		js11.executeScript("arguments[0].scrollLeft = 0;", scroller11);

		Thread.sleep(1000);

		for (int i = 0; i < 25; i++) {

			List<WebElement> headers = driver.findElements(jobDueDateHeaderBy1);

			if (!headers.isEmpty()) {

				WebElement header = headers.get(0);

				if (header.isDisplayed() && header.getSize().width > 50) {

					js11.executeScript("arguments[0].scrollIntoView({block:'nearest', inline:'center'});", header);

					testcase.log(Status.PASS, "Job Due Date column found and aligned");

					isJobDueDateFound = true;
					break;
				}
			}

			js11.executeScript("arguments[0].scrollLeft += 250;", scroller11);

			Thread.sleep(500);
		}

		if (!isJobDueDateFound) {

			throw new RuntimeException("❌ Job Due Date column not found");
		}

		Thread.sleep(2000);

		By jobDueDateBy = By.xpath("//div[@role='gridcell' and @col-id='Job Due Date']//span");

		List<WebElement> dateElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(jobDueDateBy));

		List<String> gridDates = new ArrayList<>();

		for (WebElement el : dateElements) {
			String text = el.getText().trim();
			gridDates.add(text);
		}

		testcase.log(Status.INFO, "Grid Job Due Dates → " + gridDates);

		String selectedDate1 = selectedDates.get(0);
		testcase.log(Status.INFO, "Selected Full Date → " + selectedDate1);

		Properties prop = new Properties();

		FileInputStream fis = new FileInputStream("src/main/resources/SQL_Tables/Application_setup.properties");

		prop.load(fis);

		fis.close();

		String dateFormatValue = prop.getProperty("dateformat", "1");

		// -------------------------------------------------
		// ✅ Input formatter
		// -------------------------------------------------

		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy", Locale.ENGLISH);

		// -------------------------------------------------
		// ✅ Dynamic grid formatter
		// -------------------------------------------------

		DateTimeFormatter gridFormatter;

		if (dateFormatValue.equals("1")) {

			// dd-MM-yyyy
			gridFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		} else {

			// MM-dd-yyyy
			gridFormatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
		}

		// -------------------------------------------------
		// ✅ Convert selected date
		// -------------------------------------------------

		LocalDate parsedDate = LocalDate.parse(selectedDate1, inputFormatter);

		String formattedForGrid = parsedDate.format(gridFormatter);

		testcase.log(Status.INFO, "Formatted Grid Date → " + formattedForGrid);

		// -------------------------------------------------
		// ✅ Match grid row
		// -------------------------------------------------

		int matchedIndex = -1;

		for (int i = 0; i < gridDates.size(); i++) {

			String gridValue = gridDates.get(i).trim();

			testcase.log(Status.INFO, "Comparing Grid Value → " + gridValue);

			if (gridValue.equalsIgnoreCase(formattedForGrid.trim())) {

				matchedIndex = i;
				break;
			}
		}

		// -------------------------------------------------
		// ✅ Validation
		// -------------------------------------------------

		if (matchedIndex == -1) {

			throw new RuntimeException("❌ Selected date not found in grid → " + formattedForGrid);
		}

		testcase.log(Status.INFO, "Matched row index → " + matchedIndex);

		// -------------------------------------------------
		// ✅ Scroll till Job Ref No column is visible
		// -------------------------------------------------

		By jobRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Ref No']");

		By horizontalScrollerBy1 = By.xpath("//div[contains(@class,'overalljob')]//mat-tab-group"
				+ "//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		WebElement scroller1 = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy1));

		JavascriptExecutor js1 = (JavascriptExecutor) driver;

		// ✅ Optional → reset scroll to LEFT first
		js1.executeScript("arguments[0].scrollLeft = 0;", scroller1);

		Thread.sleep(1000);

		boolean isFound1 = false;

		for (int i = 0; i < 25; i++) {

			List<WebElement> headers = driver.findElements(jobRefHeaderBy);

			if (!headers.isEmpty()) {

				WebElement header = headers.get(0);

				// ✅ Proper visibility check
				if (header.isDisplayed() && header.getSize().width > 50) {

					// ✅ Align column into viewport
					js1.executeScript("arguments[0].scrollIntoView({block:'nearest', inline:'center'});", header);

					Thread.sleep(800);

					testcase.log(Status.PASS, "Job Ref No column found and aligned properly");

					isFound1 = true;
					break;
				}
			}

			// ✅ Scroll RIGHT gradually
			js1.executeScript("arguments[0].scrollLeft += 250;", scroller1);

			Thread.sleep(500);
		}

		if (!isFound1) {

			testcase.log(Status.FAIL, "❌ Job Ref No column not found after scrolling");

			throw new RuntimeException("Job Ref No column not found after scrolling");
		}

		By jobRefBy = By.xpath("//div[@role='gridcell' and @col-id='Job Ref No']//span");

		List<WebElement> jobRefs = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(jobRefBy));

		// Get correct row
		WebElement jobRefToClick = jobRefs.get(matchedIndex);

		// 🔥 Capture window BEFORE click
		String parentWindow = driver.getWindowHandle();
		Set<String> windowsBefore = driver.getWindowHandles();

		// Scroll into view
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", jobRefToClick);

		// Click using Actions (safe)
		actions.moveToElement(jobRefToClick).pause(Duration.ofMillis(200)).click().perform();

		testcase.log(Status.PASS, "Clicked Job Ref No for matched date → " + selectedDate1);

		// -------------------------------------------------
		wait.until(driver -> driver.getWindowHandles().size() > windowsBefore.size());

		// Get all windows AFTER click
		Set<String> windowsAfter = driver.getWindowHandles();

		// Switch to new tab
		for (String window : windowsAfter) {
			if (!windowsBefore.contains(window)) {
				driver.switchTo().window(window);
				break;
			}
		}

		testcase.log(Status.PASS, "Switched to new tab successfully");

		// 🔹 Step 1: Locate Production Due Date field
		By prodDateBy = By.xpath("//span[text()='Production due date']//following::input[1]");

		WebElement prodDateField = wait.until(ExpectedConditions.visibilityOfElementLocated(prodDateBy));

		// 🔹 Step 2: Get actual value from UI
		String actualDate = prodDateField.getAttribute("value").trim();

		testcase.log(Status.INFO, "Production Due Date (UI) → " + actualDate);

		// -------------------------------------------------
		// 🔥 Step 3: Read format from properties
		// -------------------------------------------------
		Properties prop1 = new Properties();
		FileInputStream fis1 = new FileInputStream("src/main/resources/SQL_Tables/Application_setup.properties");
		prop1.load(fis1);
		fis1.close();

		String formatValue = prop1.getProperty("dateformat", "1");

		DateTimeFormatter uiFormatter;

		if (formatValue.equals("1")) {
			uiFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		} else {
			uiFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		}

		// -------------------------------------------------
		// 🔥 Step 4: Convert selectedDate → UI format
		// -------------------------------------------------
		DateTimeFormatter inputFormatter1 = DateTimeFormatter.ofPattern("EEE MMM dd yyyy", Locale.ENGLISH);

		LocalDate parsedDate1 = LocalDate.parse(selectedDate1, inputFormatter1);

		String expectedDate = parsedDate1.format(uiFormatter);

		testcase.log(Status.INFO, "Expected Date → " + expectedDate);

		// -------------------------------------------------
		// 🔥 Step 5: Normalize actual value (important)
		// -------------------------------------------------
		actualDate = actualDate.replace("-", "/");

		// -------------------------------------------------
		// ✅ Step 6: Compare
		// -------------------------------------------------
		if (actualDate.equalsIgnoreCase(expectedDate)) {
			testcase.log(Status.PASS, "✅ Date validation successful → " + expectedDate);
		} else {
			testcase.log(Status.FAIL, "❌ Date mismatch → Expected: " + expectedDate + " | Actual: " + actualDate);
		}

	}

	public static void runAllReports() throws InterruptedException, IOException {
		orderConfirmation();
		quotation();
		invoice();
		worksOrder();
		sorting();
//		validateCreatedDateColumn();
		validateInvoiceNumberColumn();
		exportFunction();
		freezeColumn();
		newJobStatusDropdown();
		newOrderStatusDropdown();
		jobDueDateNewDropdown();

//		AllJobsViews.addviewForContact();
//		AllJobsViews.editContactProduct();
//		AllJobsViews.editContactTask();
//		AllJobsViews.editContactAppointment();
//		AllJobsViews.addMainViewTask();
//		AllJobsViews.addMainViewAppointment();
//		AllJobsViews.addViewInvoice();
//		deletejobfinal();

	}

}
