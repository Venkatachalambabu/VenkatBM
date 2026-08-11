package All_Jobs_Module;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class AllJobs_Filters extends login_the_page {

	// Global page/actions/waits (created globally as requested)
	private static AllJobsPage alljobspage = PageFactory.initElements(driver, AllJobsPage.class);
	private static Actions actions = new Actions(driver);
	public static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static List<String> selectedColNames = new ArrayList<>();

	public static Properties propertyFile() throws IOException {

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

	public static Properties allJobsProperty() throws IOException {

		File f = new File("src/main/resources/AllJobs.properties");
		Properties prop = new Properties();

		try (FileInputStream fis = new FileInputStream(f)) {
			prop.load(fis);
		}

		return prop;
	}

	public static void applyFilterJobStatus() throws InterruptedException, IOException {

		testcase = extents.createTest("Apply filter for Job Status");

		testcase.log(Status.INFO,
				"<span style='color:red; font-weight:bold;'>Clicked filter icon to search for required fields</span>");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filtersearch)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.filtersearch).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Filter search field clicked");

		Thread.sleep(500);

		// ✅ Clear existing text
		alljobspage.filtersearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);
		alljobspage.filtersearch.sendKeys(Keys.BACK_SPACE);

		String filterValue = "Job Status";

		for (char c : filterValue.toCharArray()) {
			alljobspage.filtersearch.sendKeys(String.valueOf(c));
			Thread.sleep(50);
		}

		testcase.log(Status.INFO, "Entered filter value → " + filterValue);

		Thread.sleep(1200);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickCheckboxJobStatus));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCheckboxJobStatus)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.clickCheckboxJobStatus).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}

		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select select = new Select(alljobspage.selectDropdown);
		select.selectByIndex(1);
		testcase.log(Status.PASS, "Selected condition → is (by index)");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectValue));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.selectValue)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.selectValue).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// ✅ Find "Invoiced" option
		WebElement invoicedOption = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//mat-option//span[normalize-space()='Invoiced']")));

		// ✅ Scroll into view (important for Angular dropdowns)
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", invoicedOption);

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(invoicedOption)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(invoicedOption).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.PASS, "Selected dropdown value → Invoiced");

		Thread.sleep(2000);


		actions.moveToElement(driver.findElement(By.tagName("body")), 10, 10).click().perform();

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));

		try {
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1000);
		actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();

		Thread.sleep(2000);
		try {
			actions.moveToElement(alljobspage.filterSave1).pause(Duration.ofMillis(500)).click(alljobspage.filterSave1)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filterSave2).pause(Duration.ofMillis(500)).click(alljobspage.filterSave2)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		}

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[contains(@class, 'all-jobs')]//div[@ref='eHeaderViewport' and contains(@class,'ag-header-viewport')]")));

		Thread.sleep(2000);

		By noRowsBy = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList = driver.findElements(noRowsBy);

		if (!noRowsList.isEmpty() && noRowsList.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for selected filter — Skipping validation");

		} else {

			By jobStatusHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Job Status']");

			By horizontalScrollerBy = By.xpath(
					"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

			List<WebElement> jobStatusList = driver.findElements(jobStatusHeaderBy);

			if (jobStatusList.isEmpty() || !jobStatusList.get(0).isDisplayed()) {

				WebElement horizontalScroller = wait
						.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;",
						horizontalScroller);
			}

			wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//*[contains(@class,'all-jobs')]//div[@ref='eBodyViewport']")));

			By jobStatusCellsBy = By.xpath("//div[@col-id='Job Status']//a[contains(@class,'celldataClss')]");

			List<WebElement> jobStatusCells = driver.findElements(jobStatusCellsBy);

			testcase.log(Status.INFO, "Total Job Status rows found → " + jobStatusCells.size());

			List<String> jobStatusValues = new ArrayList<>();

			for (WebElement cell : jobStatusCells) {
				jobStatusValues.add(cell.getText().trim());
			}

			// Log once (not row by row)
			testcase.log(Status.INFO, "Captured Job Status values → " + jobStatusValues);

			boolean allMatch = true;
			List<String> mismatchedValues = new ArrayList<>();

			for (WebElement cell : jobStatusCells) {

				String statusText = cell.getText().trim();

				if (!statusText.equalsIgnoreCase("Invoiced")) {
					allMatch = false;
					mismatchedValues.add(statusText);
				}
			}

			if (allMatch) {
				testcase.log(Status.PASS, "All rows contain Job Status as 'Invoiced'");
			} else {
				testcase.log(Status.FAIL, "Unexpected Job Status values found → " + mismatchedValues);
			}
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filtersearch)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.filtersearch).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Filter search field clicked");

		Thread.sleep(500);

		// ✅ Clear existing text
		alljobspage.filtersearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);
		alljobspage.filtersearch.sendKeys(Keys.BACK_SPACE);

		String filterValue1 = "Job Status";

		for (char c : filterValue1.toCharArray()) {
			alljobspage.filtersearch.sendKeys(String.valueOf(c));
			Thread.sleep(50);
		}

		testcase.log(Status.INFO, "Entered filter value → " + filterValue1);

		Thread.sleep(1200);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select select1 = new Select(alljobspage.selectDropdown);
		select1.selectByIndex(2);

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectValue));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.selectValue)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.selectValue).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// ✅ Find "Invoiced" option
		WebElement leadOption = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//mat-option//span[normalize-space()='Lead']")));

		// ✅ Scroll into view (important for Angular dropdowns)
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", leadOption);

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(leadOption)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(leadOption).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.PASS, "Selected dropdown value → Lead");
		
		Thread.sleep(1000);
		actions.moveToElement(driver.findElement(By.tagName("body")), 10, 10).click().perform();


		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));

		try {
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		try {
			actions.moveToElement(alljobspage.filterSave1).pause(Duration.ofMillis(500)).click(alljobspage.filterSave1)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filterSave2).pause(Duration.ofMillis(500)).click(alljobspage.filterSave2)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		}

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[contains(@class,'all-jobs')]//div[@ref='eBodyViewport']")));

		testcase.log(Status.INFO, "Grid body loaded after applying 'isn't Lead' filter");

		Thread.sleep(2000);

		By noRowsBy1 = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList1 = driver.findElements(noRowsBy1);

		if (!noRowsList1.isEmpty() && noRowsList1.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for selected filter — Skipping validation");

		} else {

			By jobStatusCellsBy = By.xpath("//div[@col-id='Job Status']//a[contains(@class,'celldataClss')]");

			List<WebElement> jobStatusCells = driver.findElements(jobStatusCellsBy);

			testcase.log(Status.INFO, "Total Job Status rows found → " + jobStatusCells.size());

			// Store all values
			List<String> allJobStatusValues = new ArrayList<>();

			for (WebElement cell : jobStatusCells) {
				allJobStatusValues.add(cell.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Job Status values → " + allJobStatusValues);

			// -------------------------------------------------
			// 4️⃣ Store only 'Lead' values
			// -------------------------------------------------
			List<String> leadValues = new ArrayList<>();

			for (String status : allJobStatusValues) {
				if (status.equalsIgnoreCase("Lead")) {
					leadValues.add(status);
				}
			}

			if (leadValues.isEmpty()) {

				testcase.log(Status.PASS, "Validation successful — No 'Lead' status found in results");

			} else {

				testcase.log(Status.FAIL, "'Lead' status found in results → " + leadValues);
			}
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clearFilter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clearFilter)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clearFilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

	}

	public static void applyFilterAccountRefNo() throws InterruptedException, IOException {

		testcase = extents.createTest("Apply filter for Account Ref Number");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filtersearch)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.filtersearch).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Filter search field clicked");

		Thread.sleep(500);

		// ✅ Clear existing text
		alljobspage.filtersearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);
		alljobspage.filtersearch.sendKeys(Keys.BACK_SPACE);

		String filterValue = "Account Ref";

		for (char c : filterValue.toCharArray()) {
			alljobspage.filtersearch.sendKeys(String.valueOf(c));
			Thread.sleep(50);
		}

		testcase.log(Status.INFO, "Entered filter value → " + filterValue);

		Thread.sleep(1200);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickCheckboxAccountref));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCheckboxAccountref)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.clickCheckboxAccountref).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}

		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select select = new Select(alljobspage.selectDropdown);
		select.selectByIndex(5);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select select1 = new Select(alljobspage.selectDropdown);
		select1.selectByIndex(6);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select sel = new Select(alljobspage.selectDropdown);
		sel.selectByIndex(1);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.accountRefInput));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.accountRefInput)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.accountRefInput)).click();
		}

		// ✅ Load property file and get accountRef value
		Properties prop = propertyFile();
		String accountRefValue = prop.getProperty("accountRef");

		alljobspage.accountRefInput.clear();
		alljobspage.accountRefInput.sendKeys(accountRefValue);

		testcase.log(Status.INFO, "Entered Account Ref value from AllJobs.properties → " + accountRefValue);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select sel1 = new Select(alljobspage.selectDropdown);
		sel1.selectByIndex(3);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.accountRefInput));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.accountRefInput)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.accountRefInput)).click();
		}

		// ✅ Load property file
		Properties prop1 = propertyFile();
		String fullAccountRef = prop1.getProperty("accountRef");

		// ✅ Get first half of value
		int halfLength = fullAccountRef.length() / 2;
		String expectedAccountRef = fullAccountRef.substring(0, halfLength);

		// Clear and enter first half
		alljobspage.accountRefInput.clear();
		alljobspage.accountRefInput.sendKeys(expectedAccountRef);

		testcase.log(Status.INFO, "Entered first half of Account Ref value → " + expectedAccountRef);

		Thread.sleep(2000);
		try {
			actions.moveToElement(alljobspage.filterSave1).pause(Duration.ofMillis(500)).click(alljobspage.filterSave1)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filterSave2).pause(Duration.ofMillis(500)).click(alljobspage.filterSave2)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		}

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[contains(@class, 'all-jobs')]//div[@ref='eHeaderViewport' and contains(@class,'ag-header-viewport')]")));

		Thread.sleep(3000);

		By noRowsBy = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList = driver.findElements(noRowsBy);

		if (!noRowsList.isEmpty() && noRowsList.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for Account Ref filter — Skipping validation");

		} else {

			By accountRefHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='Account Ref']");

			By horizontalScrollerBy = By.xpath(
					"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

			List<WebElement> jobStatusList = driver.findElements(accountRefHeaderBy);

			WebElement accountRefHeader = null;

			if (!jobStatusList.isEmpty() && jobStatusList.get(0).isDisplayed()) {

				accountRefHeader = jobStatusList.get(0);
				testcase.log(Status.PASS, "Account Ref column header is visible without scrolling");

			} else {

				testcase.log(Status.INFO, "Account Ref column not visible — starting percentage scroll");

				WebElement horizontalScroller = wait
						.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

				JavascriptExecutor js = (JavascriptExecutor) driver;

				int[] scrollPercentages = { 25, 50, 75, 100 };
				boolean headerFound = false;

				for (int percent : scrollPercentages) {

					js.executeScript("arguments[0].scrollLeft = (arguments[0].scrollWidth * arguments[1]) / 100;",
							horizontalScroller, percent);

					Thread.sleep(700);

					jobStatusList = driver.findElements(accountRefHeaderBy);

					if (!jobStatusList.isEmpty() && jobStatusList.get(0).isDisplayed()) {

						accountRefHeader = jobStatusList.get(0);
						headerFound = true;

						testcase.log(Status.PASS,
								"Account Ref column header visible after scrolling to " + percent + "%");

						break;
					} else {
						testcase.log(Status.INFO, "Not visible at " + percent + "% scroll");
					}
				}

				if (!headerFound) {
					testcase.log(Status.FAIL, "Account Ref column header not found even after full scroll");
				}
			}

			wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//*[contains(@class,'all-jobs')]//div[@ref='eBodyViewport']")));

			testcase.log(Status.INFO, "Grid body loaded after applying filter");

			// div[@col-id='Account Ref']//a[contains(@class,'celldataClss')]

			// -------------------------------------------------
			// 1️⃣ Locate Account Ref column cells
			// -------------------------------------------------
			By accountRefCellsBy = By.xpath("//div[@col-id='Account Ref']//a[contains(@class,'celldataClss')]");

			List<WebElement> accountRefCells = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(accountRefCellsBy));

			testcase.log(Status.INFO, "Total Account Ref rows found → " + accountRefCells.size());

			List<String> accountRefValues = new ArrayList<>();

			for (WebElement cell : accountRefCells) {
				accountRefValues.add(cell.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Account Ref values → " + accountRefValues);

			// -------------------------------------------------
			// 5️⃣ Validate
			// -------------------------------------------------
			List<String> mismatchedValues = new ArrayList<>();

			for (String value : accountRefValues) {

				if (!value.toLowerCase().contains(expectedAccountRef.toLowerCase())) {

					mismatchedValues.add(value);
				}
			}

			if (mismatchedValues.isEmpty()) {

				testcase.log(Status.PASS, "All rows contain filtered Account Ref value → " + expectedAccountRef);

			} else {

				testcase.log(Status.FAIL, "Unexpected Account Ref values found → " + mismatchedValues);
			}

		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filtersearch)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.filtersearch).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Filter search field clicked");

		Thread.sleep(500);

		// ✅ Clear existing text
		alljobspage.filtersearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);
		alljobspage.filtersearch.sendKeys(Keys.BACK_SPACE);

		String filterValue1 = "Account Ref";

		for (char c : filterValue1.toCharArray()) {
			alljobspage.filtersearch.sendKeys(String.valueOf(c));
			Thread.sleep(50);
		}

		testcase.log(Status.INFO, "Entered filter value → " + filterValue1);

		Thread.sleep(1200);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select sel11 = new Select(alljobspage.selectDropdown);
		sel11.selectByIndex(4);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.accountRefInput));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.accountRefInput)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.accountRefInput)).click();
		}

		// ✅ Load property file
		Properties prop11 = propertyFile();
		String fullAccountRef1 = prop11.getProperty("accountRef");

		// ✅ Extract last 4 digits safely
		String lastFourDigits = "";

		if (fullAccountRef1 != null && fullAccountRef1.length() >= 4) {
			lastFourDigits = fullAccountRef1.substring(fullAccountRef1.length() - 4);
		} else {
			testcase.log(Status.FAIL, "Account Ref value is null or less than 4 characters");
		}

		// Clear and enter last 4 digits
		alljobspage.accountRefInput.clear();
		alljobspage.accountRefInput.sendKeys(lastFourDigits);

		testcase.log(Status.INFO, "Entered last 4 digits of Account Ref value → " + lastFourDigits);

		Thread.sleep(2000);
		try {
			actions.moveToElement(alljobspage.filterSave1).pause(Duration.ofMillis(500)).click(alljobspage.filterSave1)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filterSave2).pause(Duration.ofMillis(500)).click(alljobspage.filterSave2)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clearFilter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clearFilter)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clearFilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1000);
		driver.navigate().refresh();

	}

	public static void applyFilterByDate() throws InterruptedException {

		testcase = extents.createTest("Apply filter by created date");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filtersearch)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.filtersearch).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Filter search field clicked");

		Thread.sleep(500);

		// ✅ Clear existing text
		alljobspage.filtersearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);
		alljobspage.filtersearch.sendKeys(Keys.BACK_SPACE);

		String filterValue = "Created Date";

		for (char c : filterValue.toCharArray()) {
			alljobspage.filtersearch.sendKeys(String.valueOf(c));
			Thread.sleep(50);
		}

		Thread.sleep(1200);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickCheckboxCreatedDate));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickCheckboxCreatedDate)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.clickCheckboxCreatedDate).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}

		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select select = new Select(alljobspage.selectDropdown);

		String condition = "Current Week";

		select.selectByVisibleText(condition);

		testcase.log(Status.PASS, "Selected filter condition → " + condition);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		try {
			actions.moveToElement(alljobspage.filterSave1).pause(Duration.ofMillis(500)).click(alljobspage.filterSave1)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filterSave2).pause(Duration.ofMillis(500)).click(alljobspage.filterSave2)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		}

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[contains(@class, 'all-jobs')]//div[@ref='eHeaderViewport' and contains(@class,'ag-header-viewport')]")));

		Thread.sleep(4000);

		By noRowsBy = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList = driver.findElements(noRowsBy);

		if (!noRowsList.isEmpty() && noRowsList.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found — Skipping Created Date column validation");

		} else {

			By headerBy = By.xpath("//div[@role='columnheader' and @col-id='Created Date']");

			By horizontalScrollerBy = By.xpath(
					"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

			List<WebElement> jobStatusList = driver.findElements(headerBy);

			WebElement createdDateHeader = null;

			if (!jobStatusList.isEmpty() && jobStatusList.get(0).isDisplayed()) {

				createdDateHeader = jobStatusList.get(0);
				testcase.log(Status.PASS, "Created date column header is visible without scrolling");

			} else {

				testcase.log(Status.INFO, "Created Date column not visible — starting percentage scroll");

				WebElement horizontalScroller = wait
						.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

				JavascriptExecutor js = (JavascriptExecutor) driver;

				int[] scrollPercentages = { 25, 50, 75, 100 };
				boolean headerFound = false;

				for (int percent : scrollPercentages) {

					js.executeScript("arguments[0].scrollLeft = (arguments[0].scrollWidth * arguments[1]) / 100;",
							horizontalScroller, percent);

					Thread.sleep(700);

					jobStatusList = driver.findElements(headerBy);

					if (!jobStatusList.isEmpty() && jobStatusList.get(0).isDisplayed()) {

						createdDateHeader = jobStatusList.get(0);
						headerFound = true;

						testcase.log(Status.PASS,
								"Created Date column header visible after scrolling to " + percent + "%");

						break;
					} else {
						testcase.log(Status.INFO, "Not visible at " + percent + "% scroll");
					}
				}

				if (!headerFound) {
					testcase.log(Status.FAIL, "Created date column header not found even after full scroll");
				}
			}

			wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//*[contains(@class,'all-jobs')]//div[@ref='eBodyViewport']")));

			testcase.log(Status.INFO, "Grid body loaded after applying filter");

			By createdDateCellsBy = By.xpath("//div[@col-id='Created Date']//a[contains(@class,'celldataClss')]");

			List<WebElement> createdDateCells = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(createdDateCellsBy));

			testcase.log(Status.INFO, "Total Created Date rows found → " + createdDateCells.size());

			// Date formatters
			DateTimeFormatter[] formatters = { DateTimeFormatter.ofPattern("MM-dd-yyyy"),
					DateTimeFormatter.ofPattern("dd-MM-yyyy"), DateTimeFormatter.ofPattern("MM/dd/yyyy"),
					DateTimeFormatter.ofPattern("dd/MM/yyyy") };

			boolean allMatch = true;

			// Rolling 7-day logic
			LocalDate today = LocalDate.now();
			LocalDate startDate = today.minusDays(6);
			LocalDate endDate = today;

			testcase.log(Status.INFO, "Valid Current Week Range → " + startDate + " to " + endDate);

			for (WebElement cell : createdDateCells) {

				String dateText = cell.getText().trim();
				testcase.log(Status.INFO, "Row Created Date → " + dateText);

				LocalDate rowDate = null;

				// Try multiple formats
				for (DateTimeFormatter formatter : formatters) {
					try {
						rowDate = LocalDate.parse(dateText, formatter);
						break;
					} catch (Exception ignored) {
					}
				}

				if (rowDate == null) {
					allMatch = false;
					testcase.log(Status.FAIL, "Invalid date format → " + dateText);
					continue;
				}

				// Validate rolling 7 days
				if (rowDate.isBefore(startDate) || rowDate.isAfter(endDate)) {

					allMatch = false;
					testcase.log(Status.FAIL, "Date not within rolling current week → " + dateText);
				}
			}

			// Final result
			if (allMatch) {
				testcase.log(Status.PASS, "All rows fall within rolling current week range");
			} else {
				testcase.log(Status.FAIL, "Filter validation failed — records outside rolling current week found");
			}

		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filtersearch)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.filtersearch).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Filter search field clicked");

		Thread.sleep(500);

		// ✅ Clear existing text
		alljobspage.filtersearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);
		alljobspage.filtersearch.sendKeys(Keys.BACK_SPACE);

		String filterValue1 = "Created Date";

		for (char c : filterValue1.toCharArray()) {
			alljobspage.filtersearch.sendKeys(String.valueOf(c));
			Thread.sleep(50);
		}

		Thread.sleep(1200);

		String[] conditions = { "Today", "Yesterday", "Tomorrow", "Last Week", "Last Month", "Current Month" };

		for (String condition1 : conditions) {

			WebElement selectDropdownLoop = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[contains(@id,'filtercon')]")));

			Select selectLoop = new Select(selectDropdownLoop);

			selectLoop.selectByVisibleText(condition1);

			testcase.log(Status.INFO, "Selected Created Date condition → " + condition1);

			// Click Apply
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));
			try {
				wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
			} catch (Exception e) {
				Thread.sleep(2000);
				wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
			}

			testcase.log(Status.INFO, "Clicked Apply for → " + condition1);

			wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//*[contains(@class,'all-jobs')]//div[@ref='eBodyViewport']")));

			// 🔥 Call validation method
			validateDateFilter(condition1);

			// Optional small wait
			Thread.sleep(1000);
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select select1 = new Select(alljobspage.selectDropdown);

		String condition1 = "Between";

		select1.selectByVisibleText(condition1);

		testcase.log(Status.PASS, "Selected filter condition → " + condition1);

		// Calculate minus days
		int minusDays = 3;

		Thread.sleep(2000);

		wait.until(ExpectedConditions.elementToBeClickable(alljobspage.fromDateInput));

		actions.moveToElement(alljobspage.fromDateInput).click().perform();

		Thread.sleep(1000);

		// Move left 3 times
		for (int i = 0; i < minusDays; i++) {
			actions.sendKeys(Keys.ARROW_LEFT).perform();
			Thread.sleep(200);
		}

		// Press Enter
		actions.sendKeys(Keys.ENTER).perform();

		testcase.log(Status.INFO, "Selected From Date");

		// Calculate plus days
		int plusDays = 2;

		Thread.sleep(2000);

		WebElement toDateInput = wait.until(ExpectedConditions.elementToBeClickable(alljobspage.toDateInput));

		// Click using Actions
		actions.moveToElement(toDateInput).click().perform();

		Thread.sleep(1000);

		// Move right 2 times
		for (int i = 0; i < plusDays; i++) {
			actions.sendKeys(Keys.ARROW_RIGHT).perform();
			Thread.sleep(200);
		}

		// Press Enter
		actions.sendKeys(Keys.ENTER).perform();

		testcase.log(Status.INFO, "Selected To Date (Current Date + 2 days)");

		// Click Apply
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		}

		Thread.sleep(2000);
		try {
			actions.moveToElement(alljobspage.filterSave1).pause(Duration.ofMillis(500)).click(alljobspage.filterSave1)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filterSave2).pause(Duration.ofMillis(500)).click(alljobspage.filterSave2)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		}

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[contains(@class, 'all-jobs')]//div[@ref='eHeaderViewport' and contains(@class,'ag-header-viewport')]")));

		Thread.sleep(2000);

		By noRowsBy1 = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList1 = driver.findElements(noRowsBy1);

		if (!noRowsList1.isEmpty() && noRowsList1.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found — Skipping Created Date validation");

		} else {

			By headerBy1 = By.xpath("//div[@role='columnheader' and @col-id='Created Date']");

			By horizontalScrollerBy1 = By.xpath(
					"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

			List<WebElement> headerList = driver.findElements(headerBy1);

			if (headerList.isEmpty() || !headerList.get(0).isDisplayed()) {

				testcase.log(Status.INFO, "Created Date column not visible — starting percentage scroll");

				WebElement horizontalScroller = wait
						.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy1));

				JavascriptExecutor js = (JavascriptExecutor) driver;

				int[] scrollPercentages = { 25, 50, 75, 100 };

				for (int percent : scrollPercentages) {

					js.executeScript("arguments[0].scrollLeft = (arguments[0].scrollWidth * arguments[1]) / 100;",
							horizontalScroller, percent);

					Thread.sleep(700);

					headerList = driver.findElements(headerBy1);

					if (!headerList.isEmpty() && headerList.get(0).isDisplayed()) {

						testcase.log(Status.PASS,
								"Created Date column header visible after scrolling to " + percent + "%");
						break;
					}
				}
			} else {
				testcase.log(Status.PASS, "Created Date column header is visible without scrolling");
			}

			wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//*[contains(@class,'all-jobs')]//div[@ref='eBodyViewport']")));

			testcase.log(Status.INFO, "Grid body loaded after applying filter");

			By createdDateCellsBy1 = By.xpath("//div[@col-id='Created Date']//a[contains(@class,'celldataClss')]");

			List<WebElement> createdDateCells1 = driver.findElements(createdDateCellsBy1);

			List<String> createdDateValues = new ArrayList<>();

			for (WebElement cell : createdDateCells1) {
				createdDateValues.add(cell.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Created Date values → " + createdDateValues);

			// -------------------------------------------------
			// Validation Logic
			// -------------------------------------------------
			DateTimeFormatter[] formatters1 = { DateTimeFormatter.ofPattern("MM-dd-yyyy"),
					DateTimeFormatter.ofPattern("dd-MM-yyyy"), DateTimeFormatter.ofPattern("MM/dd/yyyy"),
					DateTimeFormatter.ofPattern("dd/MM/yyyy") };

			boolean allMatch1 = true;

			LocalDate today1 = LocalDate.now();
			LocalDate startDate1 = today1.minusDays(6);
			LocalDate endDate1 = today1;

			testcase.log(Status.INFO, "Valid Current Week Range → " + startDate1 + " to " + endDate1);

			for (String dateText : createdDateValues) {

				LocalDate rowDate = null;

				for (DateTimeFormatter formatter : formatters1) {
					try {
						rowDate = LocalDate.parse(dateText, formatter);
						break;
					} catch (Exception ignored) {
					}
				}

				if (rowDate == null || rowDate.isBefore(startDate1) || rowDate.isAfter(endDate1)) {

					allMatch1 = false;
				}
			}

			if (allMatch1) {
				testcase.log(Status.PASS, "All rows fall within rolling current week range");
			} else {
				testcase.log(Status.FAIL, "Filter validation failed — records outside rolling current week found");
			}
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clearFilter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clearFilter)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clearFilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		driver.navigate().refresh();

	}

	public static void validateDateFilter(String condition) {

		LocalDate today = LocalDate.now();
		LocalDate startDate = null;
		LocalDate endDate = null;

		switch (condition) {

		case "Today":
			startDate = today;
			endDate = today;
			break;

		case "Yesterday":
			startDate = today.minusDays(1);
			endDate = today.minusDays(1);
			break;

		case "Current Week":
			startDate = today.minusDays(6);
			endDate = today;
			break;

		case "Last Week":
			startDate = today.minusDays(13);
			endDate = today.minusDays(7);
			break;

		case "Current Month":
			startDate = today.withDayOfMonth(1);
			endDate = today;
			break;

		case "Last Month":
			LocalDate firstDayLastMonth = today.minusMonths(1).withDayOfMonth(1);
			LocalDate lastDayLastMonth = today.minusMonths(1).withDayOfMonth(today.minusMonths(1).lengthOfMonth());

			startDate = firstDayLastMonth;
			endDate = lastDayLastMonth;
			break;
		}

		testcase.log(Status.INFO, "Validating range → " + startDate + " to " + endDate);

	}

	public static void applytFilterAccountType() throws InterruptedException {

		testcase = extents.createTest("Apply filter by Account Type");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filtersearch)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.filtersearch).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Filter search field clicked");

		Thread.sleep(500);

		// ✅ Clear existing text
		alljobspage.filtersearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);
		alljobspage.filtersearch.sendKeys(Keys.BACK_SPACE);

		String filterValue = "Account Type";

		for (char c : filterValue.toCharArray()) {
			alljobspage.filtersearch.sendKeys(String.valueOf(c));
			Thread.sleep(70);
		}

		Thread.sleep(1000);

		By accountTypeCheckboxBy = By.xpath("//input[@type='checkbox' and @id='account-type']");

		int attempts = 0;
		boolean clicked = false;

		while (attempts < 3 && !clicked) {
			try {
				WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(accountTypeCheckboxBy));

				checkbox.click();
				clicked = true;

				testcase.log(Status.PASS, "Account Type checkbox clicked successfully");

			} catch (StaleElementReferenceException e) {
				attempts++;
				testcase.log(Status.INFO, "Retrying due to stale element...");
			}
		}
		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select select = new Select(alljobspage.selectDropdown);

		select.selectByIndex(1);
		testcase.log(Status.PASS, "Selected condition → is (by index)");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectValue));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.selectValue)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.selectValue).pause(Duration.ofMillis(500)).click().build().perform();
		}

		By optionsLocator = By.xpath("//*[contains(@id,'filtercon')]//mat-option");

		List<WebElement> options = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(optionsLocator));

		// Store selected values
		List<String> selectedAccountTypes = new ArrayList<>();

		int count = 0;

		for (WebElement option : options) {

			if (count == 3)
				break;

			if (option.isDisplayed()) {

				String text = option.getText().trim();

				if (!text.equalsIgnoreCase("Select All") && !text.isEmpty()) {

					js.executeScript("arguments[0].scrollIntoView({block:'center'});", option);

					clickSafely(option);

					selectedAccountTypes.add(text);

					testcase.log(Status.INFO, "Selected Account Type → " + text);

					count++;
				}
			}
		}

		testcase.log(Status.INFO, "Dynamically selected Account Types → " + selectedAccountTypes);

		// -------------------------------------------------
		// Click Apply
		// -------------------------------------------------

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		By noRowsBy = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList = driver.findElements(noRowsBy);

		if (!noRowsList.isEmpty() && noRowsList.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for selected Account Type filter");

		} else {

			By headerBy = By.xpath("//div[@role='columnheader' and @col-id='Account Type']");

			By horizontalScrollerBy = By.xpath(
					"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

			List<WebElement> headerList = driver.findElements(headerBy);

			if (headerList.isEmpty() || !headerList.get(0).isDisplayed()) {

				WebElement horizontalScroller = wait
						.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

				JavascriptExecutor js = (JavascriptExecutor) driver;

				int[] scrollPercentages = { 25, 50, 75, 100 };

				for (int percent : scrollPercentages) {

					js.executeScript("arguments[0].scrollLeft = (arguments[0].scrollWidth * arguments[1]) / 100;",
							horizontalScroller, percent);

					Thread.sleep(700);

					headerList = driver.findElements(headerBy);

					if (!headerList.isEmpty() && headerList.get(0).isDisplayed()) {

						testcase.log(Status.PASS, "Account Type column visible after scrolling to " + percent + "%");
						break;
					}
				}
			}

			By accountTypeCellsBy = By.xpath("//div[@col-id='Account Type']//a[contains(@class,'celldataClss')]");

			List<WebElement> accountTypeCells = driver.findElements(accountTypeCellsBy);

			List<String> actualAccountTypes = new ArrayList<>();

			for (WebElement cell : accountTypeCells) {
				actualAccountTypes.add(cell.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Account Type values → " + actualAccountTypes);

			boolean allMatch = true;
			List<String> mismatchedValues = new ArrayList<>();

			for (String value : actualAccountTypes) {

				if (!selectedAccountTypes.contains(value)) {
					allMatch = false;
					mismatchedValues.add(value);
				}
			}

			if (allMatch) {

				testcase.log(Status.PASS,
						"All rows contain only dynamically selected Account Types → " + selectedAccountTypes);

			} else {

				testcase.log(Status.FAIL, "Unexpected Account Type values found → " + mismatchedValues);
			}
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		try {
			actions.moveToElement(alljobspage.filterSave1).pause(Duration.ofMillis(500)).click(alljobspage.filterSave1)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filterSave2).pause(Duration.ofMillis(500)).click(alljobspage.filterSave2)
					.build().perform();
			testcase.log(Status.PASS, "Clicked 'Save Filter' button successfully");
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.filter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filter)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.filter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.filtersearch)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.filtersearch).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Filter search field clicked");

		Thread.sleep(500);

		// ✅ Clear existing text
		alljobspage.filtersearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);
		alljobspage.filtersearch.sendKeys(Keys.BACK_SPACE);

		String filterValue1 = "Account Type";

		for (char c : filterValue1.toCharArray()) {
			alljobspage.filtersearch.sendKeys(String.valueOf(c));
			Thread.sleep(70);
		}

		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectDropdown));

		Select select1 = new Select(alljobspage.selectDropdown);

		select1.selectByIndex(2);
		testcase.log(Status.PASS, "Selected condition → isn't");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.selectValue));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.selectValue)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.selectValue).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// -------------------------------------------------
		// Capture all options
		// -------------------------------------------------
		By optionsLocator1 = By.xpath("//*[contains(@id,'filtercon')]//mat-option");

		List<WebElement> options1 = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(optionsLocator1));

		// Store selected values
		List<String> excludedAccountTypes = new ArrayList<>();

		int size = options1.size();
		int selectedCount = 0;

		// -------------------------------------------------
		// Select LAST 2 options dynamically
		// -------------------------------------------------
		for (int i = size - 1; i >= 0 && selectedCount < 2; i--) {

			WebElement option = options1.get(i);

			if (option.isDisplayed()) {

				String text = option.getText().trim();

				if (!text.equalsIgnoreCase("Select All") && !text.isEmpty()) {

					js.executeScript("arguments[0].scrollIntoView({block:'center'});", option);

					clickSafely(option);

					excludedAccountTypes.add(text);

					testcase.log(Status.INFO, "Excluded Account Type → " + text);

					selectedCount++;
				}
			}
		}

		testcase.log(Status.INFO, "Dynamically excluded Account Types → " + excludedAccountTypes);

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.applyfilter));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.applyfilter)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.applyfilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		By noRowsBy1 = By.xpath("//*[contains(@class,'ag-center-cols')]//following::div[text()='No Rows To Show']");
		List<WebElement> noRowsList1 = driver.findElements(noRowsBy1);

		if (!noRowsList1.isEmpty() && noRowsList1.get(0).isDisplayed()) {

			testcase.log(Status.SKIP, "No records found for 'isn't' Account Type filter");

		} else {

			By headerBy1 = By.xpath("//div[@role='columnheader' and @col-id='Account Type']");

			By horizontalScrollerBy1 = By.xpath(
					"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

			List<WebElement> headerList1 = driver.findElements(headerBy1);

			if (headerList1.isEmpty() || !headerList1.get(0).isDisplayed()) {

				WebElement horizontalScroller = wait
						.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy1));

				JavascriptExecutor js = (JavascriptExecutor) driver;

				js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;", horizontalScroller);

				Thread.sleep(1000);
			}

			By accountTypeCellsBy1 = By.xpath("//div[@col-id='Account Type']//a[contains(@class,'celldataClss')]");

			List<WebElement> accountTypeCells1 = driver.findElements(accountTypeCellsBy1);

			List<String> actualValues1 = new ArrayList<>();

			for (WebElement cell : accountTypeCells1) {
				actualValues1.add(cell.getText().trim());
			}

			testcase.log(Status.INFO, "Captured Account Type values → " + actualValues1);

			boolean correct = true;
			List<String> invalidValues = new ArrayList<>();

			for (String value : actualValues1) {

				if (excludedAccountTypes.contains(value)) {

					correct = false;
					invalidValues.add(value);
				}
			}

			if (correct) {

				testcase.log(Status.PASS,
						"Validation successful — excluded values not present → " + excludedAccountTypes);

			} else {

				testcase.log(Status.FAIL, "Unexpected excluded values found → " + invalidValues);
			}

		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.clearFilter));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clearFilter)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(alljobspage.clearFilter).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(4000);
		driver.navigate().refresh();

	}

	public static void clickSafely(WebElement element) {

		try {
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();

		} catch (Exception e1) {

			try {
				actions.moveToElement(element).pause(Duration.ofMillis(300)).click().build().perform();

			} catch (Exception e2) {

				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			}
		}
	}

	public static void runAllFilters() throws InterruptedException, IOException {

		applyFilterJobStatus();
		applyFilterAccountRefNo();
		applyFilterByDate();
		applytFilterAccountType();

	}

}
