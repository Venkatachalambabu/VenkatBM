package All_Jobs_Module;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class AllJobsViews extends login_the_page {

	private static AllJobsPage alljobspage = PageFactory.initElements(driver, AllJobsPage.class);
	private static Actions actions = new Actions(driver);
	public static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static List<String> selectedColNames = new ArrayList<>();
	public static String newViewName;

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

	public static ArrayList<String> editView() throws InterruptedException {

		testcase = extents.createTest("Edit and Add Views in Main Modules and Subviews");

		testcase.log(Status.INFO, "---Default View selected for editing---");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.visibleDropdown));

		// validateDisabledIconsInDropdown();

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.editView));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.editView)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.editView)).click();
		}
		testcase.log(Status.INFO, "Edit option selected for Default View");

		Thread.sleep(2000);

		List<WebElement> selectedColumns = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
				"//*[@formcontrolname='selectedcolumn']//ul[contains(@class,'e-list-parent')]/li[contains(@class,'e-list-item')]")));

		int totalSelected = selectedColumns.size();
		testcase.log(Status.INFO, "Total items in Selected Columns → " + totalSelected);

		if (totalSelected == 0) {
			testcase.log(Status.FAIL, "Selected Columns list is empty. No item to remove.");
			return new ArrayList<>();
		}

		// Get last item
		WebElement lastSelectedItem = selectedColumns.get(totalSelected - 1);

		String lastItemId = lastSelectedItem.getAttribute("id").trim();
		String lastItemName = lastSelectedItem.getText().trim();

		testcase.log(Status.INFO, "Last Selected Item Name → " + lastItemName);
		testcase.log(Status.INFO, "Last Selected Item ID → " + lastItemId);

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(lastSelectedItem)).click();
			testcase.log(Status.INFO, "Clicked last selected column item → " + lastItemName);
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(lastSelectedItem).pause(Duration.ofMillis(300)).click().build().perform();
			testcase.log(Status.INFO, "Clicked last selected column item using Actions → " + lastItemName);
		}

		Thread.sleep(1000);

		WebElement minusIcon = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='" + lastItemId + "']/span")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(minusIcon)).click();
			testcase.log(Status.PASS, "Removed last selected column successfully → " + lastItemId);
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(minusIcon).pause(Duration.ofMillis(300)).click(minusIcon).build().perform();
			testcase.log(Status.PASS, "Removed last selected column successfully using Actions → " + lastItemId);
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.mainAvailablesearch));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.mainAvailablesearch)).click();
			testcase.log(Status.INFO, "Clicked Available Columns search field");
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.mainAvailablesearch).pause(Duration.ofMillis(300)).click().build()
					.perform();
			testcase.log(Status.INFO, "Clicked Available Columns search field using Actions");
		}

		alljobspage.mainAvailablesearch.click();
		Thread.sleep(300);
		alljobspage.mainAvailablesearch.clear();
		// type character by character
		for (char c : lastItemName.toCharArray()) {
			alljobspage.mainAvailablesearch.sendKeys(String.valueOf(c));
			Thread.sleep(150);
		}

		wait.until(ExpectedConditions.visibilityOf(alljobspage.availablecontainer));
		Thread.sleep(800);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.availablecontainer)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(alljobspage.availablecontainer).pause(Duration.ofMillis(500))
					.click(alljobspage.availablecontainer).build().perform();
		}

		Thread.sleep(1000);

		By availableItemBy = By.xpath("//input[@id='availablecol']/following::ul[contains(@class,'e-list-parent')][1]"
				+ "//li[contains(@class,'e-list-item') and @data-value='" + lastItemName + "']");

		WebElement availableItem = wait.until(ExpectedConditions.visibilityOfElementLocated(availableItemBy));

		String oldStyle = availableItem.getAttribute("style");

		js.executeScript("arguments[0].setAttribute('style', arguments[1]);", availableItem,
				oldStyle + " border: 3px solid red; background: yellow;");

		testcase.log(Status.INFO, "Highlighted Available Column item → " + lastItemName);

		Thread.sleep(1500);

		// ✅ back to normal
		js.executeScript("arguments[0].setAttribute('style', arguments[1]);", availableItem, oldStyle);
		testcase.log(Status.INFO, "Highlight removed and UI restored for → " + lastItemName);

		Thread.sleep(2000);
		List<WebElement> availableColumns = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
				"//input[@id='availablecol']/following::ul[contains(@class,'e-list-parent')][1]/li[contains(@class,'e-list-item')]")));

		int totalAvailable = availableColumns.size();
		testcase.log(Status.INFO, "Total items in Available Columns after search → " + totalAvailable);

		if (totalAvailable == 0) {
			testcase.log(Status.FAIL, "No items found in Available Columns after search");
			return new ArrayList<>();
		}

		WebElement availableItem1 = availableColumns.get(0);

//		String availableItemValue = availableItem1.getAttribute("data-value").trim();
//		String availableItemName = availableItem1.getText().trim();
		String availableItemValue = availableItem1.getAttribute("data-value").trim();

//  	testcase.log(Status.INFO, "Available Item Name → " + availableItemName);
		testcase.log(Status.INFO, "Available Item ID → " + availableItemValue);

		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(availableItem1)).click();

//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(availableItem1)).click();
//			testcase.log(Status.INFO, "Clicked Available item → " + availableItemName);
//		} catch (Exception e) {
//			Thread.sleep(800);
//			actions.moveToElement(availableItem1).pause(Duration.ofMillis(300)).click(availableItem1).build().perform();
//			testcase.log(Status.INFO, "Clicked Available item using Actions → " + availableItemName);
//		}

//		Thread.sleep(2000);
//		WebElement plusIcon = wait.until(ExpectedConditions
//				.visibilityOfElementLocated(By.xpath("//*[@data-value='" + availableItemValue + "']/span")));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
//			testcase.log(Status.PASS, "Clicked PLUS icon and added column back → " + availableItemName);
//
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			actions.moveToElement(plusIcon).pause(Duration.ofMillis(300)).click(plusIcon).build().perform();
//			testcase.log(Status.PASS, "Clicked PLUS icon using Actions and added column back → " + availableItemName);
//		}

		// ✅ Step 2: ADD RETRY LOGIC HERE (REPLACE OLD PLUS CLICK)

		By itemBy = By.xpath("(//*[@id='availablecol'])[1]/following::ul[contains(@class,'e-list-parent')][1]"
				+ "//li[@data-value='" + availableItemValue + "']");

		boolean clicked = false;

		for (int i = 0; i < 3; i++) {

			try {
				WebElement item = wait.until(ExpectedConditions.presenceOfElementLocated(itemBy));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);

				actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();

				WebElement plusIcon = item.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));

				wait.until(d -> plusIcon.isDisplayed() && plusIcon.getSize().height > 0);

				try {
					plusIcon.click();
				} catch (Exception ex) {
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
				}

				testcase.log(Status.PASS, "Clicked PLUS icon → " + availableItemValue);

				clicked = true;
				break;

			} catch (Exception e) {
				Thread.sleep(500);
			}
		}

		if (!clicked) {
			testcase.log(Status.FAIL, "❌ Unable to click PLUS icon → " + availableItemValue);
		}

		Thread.sleep(1500);
		By noRecordsBy = By.xpath("//input[@id='availablecol']/following::ul[contains(@class,'e-list-parent')][1]"
				+ "//li[contains(@class,'e-list-nrt') and normalize-space()='No records found']");

		try {
			WebElement noRecords = wait.until(ExpectedConditions.visibilityOfElementLocated(noRecordsBy));
			String msg = noRecords.getText().trim();

			testcase.log(Status.PASS, "Available Columns shows message → " + msg);

		} catch (Exception e) {
			testcase.log(Status.WARNING, "'No records found' message not displayed in Available Columns");
		}

		Thread.sleep(1000);
		WebElement availableSearch = alljobspage.mainAvailablesearch;

		availableSearch.click();
		Thread.sleep(300);

		// Get current value inside the input
		String currentText = availableSearch.getAttribute("value").trim();
		testcase.log(Status.INFO, "Current Available Search value before clearing → " + currentText);

		// ✅ REPLACE BACKSPACE LOOP WITH CTRL+A + BACKSPACE
		availableSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Thread.sleep(200);

		availableSearch.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(300);

		testcase.log(Status.INFO, "Available Columns search field cleared successfully");

		Thread.sleep(2000);

		By availableItemsBy = By
				.xpath("//input[@id='availablecol']/following::div[contains(@class,'search_columns')][1]"
						+ "//li[contains(@class,'e-list-item')]");
		int itemsToAdd = 4;

		for (int i = 0; i < itemsToAdd; i++) {

			wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(availableItemsBy, 0));

			// Fetch fresh list each time (prevents stale)
			List<WebElement> availableItemsFresh = driver.findElements(availableItemsBy);

			int sizeNow = availableItemsFresh.size();
			testcase.log(Status.INFO, "Available items count before click " + (i + 1) + " → " + sizeNow);

			if (sizeNow == 0) {
				testcase.log(Status.FAIL, "No more items available to click. Stopping loop.");
				break;
			}

			// Always click first item (index 0)
			WebElement item = availableItemsFresh.get(0);

			String dataValue = item.getAttribute("data-value").trim();
			testcase.log(Status.INFO, "Selecting Available item (" + (i + 1) + ") → " + dataValue);

			Thread.sleep(1000);
			// Click item text first
			try {
				wait.until(ExpectedConditions.elementToBeClickable(item)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(item).pause(Duration.ofMillis(200)).click(item).build().perform();
			}

//			Thread.sleep(1500);
//
//			// Click PLUS icon using your format (data-value)
//			WebElement plusIcon1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath(".//span[contains(@class,'e-list-icon') and contains(@class,'fa-plus')]")));
//
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(plusIcon1)).click();
//				testcase.log(Status.PASS, "Clicked PLUS icon for → " + dataValue);
//			} catch (Exception e) {
//				Thread.sleep(1500);
//				actions.moveToElement(plusIcon1).pause(Duration.ofMillis(500)).click().build().perform();
//				testcase.log(Status.PASS, "Clicked PLUS icon using actions for → " + dataValue);
//			}

			// Click PLUS icon using correct locator + retry
			boolean plusClicked = false;

			for (int retry = 0; retry < 3; retry++) {

				try {
					// IMPORTANT: Find PLUS icon INSIDE current item
					WebElement plusIcon1 = item.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));

					// Scroll into view
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
							plusIcon1);

					wait.until(ExpectedConditions.visibilityOf(plusIcon1));
					wait.until(ExpectedConditions.elementToBeClickable(plusIcon1));

					try {
						plusIcon1.click();
					} catch (Exception e) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon1);
					}

					testcase.log(Status.PASS, "Clicked PLUS icon for → " + dataValue);
					plusClicked = true;
					break;

				} catch (Exception e) {
					System.out.println("Retry PLUS click for " + dataValue + " attempt: " + (retry + 1));
					Thread.sleep(800);
				}
			}

			if (!plusClicked) {
				testcase.log(Status.FAIL, "❌ Unable to click PLUS icon for → " + dataValue);
			}

			Thread.sleep(1200);
		}

		Thread.sleep(2000);
		List<WebElement> selectedColumnItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(
				"//*[@formcontrolname='selectedcolumn']//ul[contains(@class,'e-list-parent')]/li[contains(@class,'e-list-item')]")));

		selectedColNames.clear();

		for (WebElement item : selectedColumnItems) {

			String colName = item.getAttribute("data-value").trim();

			if (colName != null && !colName.isEmpty()) {
				selectedColNames.add(colName);
			}
		}

		testcase.log(Status.INFO, "Selected Columns captured before Save → " + selectedColNames);

		Thread.sleep(2000);

		List<WebElement> selectedSubColElements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//*[@formcontrolname='selectedcolumn']//li[contains(@class,'e-list-item')]")));

		ArrayList<String> selectedSubColNames = new ArrayList<>();

		for (WebElement ele : selectedSubColElements) {

			// best way because text contains minus icon also
			String colName = ele.getAttribute("data-value");

			if (colName != null && !colName.trim().isEmpty()) {
				selectedSubColNames.add(colName.trim());
			}
		}

		testcase.log(Status.INFO, "Total Selected Sub Columns -> " + selectedSubColNames.size());
		testcase.log(Status.INFO, "Selected Sub Columns List -> " + selectedSubColNames);

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.INFO, "Save button clicked successfully");

		return selectedSubColNames;

	}

	public static void passJobRefNoandValidate(ArrayList<String> selectedSubColNames)
			throws IOException, InterruptedException {

		Thread.sleep(2000);

		By userViewBy = By.xpath(
				"//mat-tab-group[contains(@class,'job_gird_tab')]//div[@role='tab' and normalize-space()='AutomationJob']");

		try {
			WebElement userViewTab = driver.findElement(userViewBy);

			if (userViewTab.isDisplayed()) {
				testcase.log(Status.INFO, "User-created view 'AutomationJob' is present → skipping Default View click");

			}

		} catch (Exception e) {

			testcase.log(Status.INFO, "User-created view not found → proceeding with Default View");

			By defaultViewTabBy = By.xpath(
					"//mat-tab-group[contains(@class,'job_gird_tab')]//div[@role='tab' and normalize-space()='Default View']");

			WebElement defaultViewTab = wait.until(ExpectedConditions.visibilityOfElementLocated(defaultViewTabBy));

			String ariaSelected = defaultViewTab.getAttribute("aria-selected");

			if (!"true".equalsIgnoreCase(ariaSelected)) {

				testcase.log(Status.INFO, "Default View tab is not active. Clicking Default View tab.");

				try {
					wait.until(ExpectedConditions.elementToBeClickable(defaultViewTab)).click();
				} catch (Exception ex) {
					actions.moveToElement(defaultViewTab).pause(Duration.ofMillis(300)).click().perform();
				}

				wait.until(driver -> driver.findElements(By.xpath("//ag-grid-angular")).size() > 0);

			} else {
				testcase.log(Status.INFO, "Default View tab is already active.");
			}
		}

		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();

		String jobRefNo = props.getProperty("jobRefNo");

		if (jobRefNo == null || jobRefNo.trim().isEmpty()) {
			testcase.log(Status.FAIL, "jobRefNo is missing/empty in AllJobs.properties");
			return;
		}
		testcase.log(Status.INFO, "Job Ref No fetched from property file -> " + jobRefNo);

		Thread.sleep(2000);

		By jobRefFilterInputBy = By.xpath("(//input[@aria-label='Job Ref No Filter Input'])[2]");

		By horizontalScrollerBy = By.xpath(
				"//div[contains(@class,'overalljob')]//mat-tab-group//div[@ref='eViewport' and contains(@class,'ag-body-horizontal-scroll-viewport')]");

		List<WebElement> list = driver.findElements(jobRefFilterInputBy);

		WebElement jobRefFilterInput;

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

			jobRefFilterInput = list.get(0);
			testcase.log(Status.INFO, "Job Ref filter input is visible without scrolling");

		} else {

			testcase.log(Status.INFO, "Job Ref filter not visible — performing horizontal scroll");

			WebElement horizontalScroller = wait
					.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;",
					horizontalScroller);

			jobRefFilterInput = wait.until(ExpectedConditions.visibilityOfElementLocated(jobRefFilterInputBy));
		}

		try {
			wait.until(ExpectedConditions.elementToBeClickable(jobRefFilterInput)).click();
		} catch (Exception e) {
			actions.moveToElement(jobRefFilterInput).pause(Duration.ofMillis(500)).click().perform();
		}

		jobRefFilterInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		jobRefFilterInput.sendKeys(Keys.BACK_SPACE);
		jobRefFilterInput.sendKeys(jobRefNo);

		testcase.log(Status.PASS, "Entered Job Ref No into filter field -> " + jobRefNo);

		Thread.sleep(2000);

//		WebElement dropdownArrow = wait.until(ExpectedConditions
//				.visibilityOfElementLocated(By.xpath("(//span[contains(@class,'ag-icon-tree-closed')])[1]")));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(dropdownArrow)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			actions.moveToElement(dropdownArrow).click().perform();
//		}

		By dropdownArrowBy = By.xpath("(//span[contains(@class,'ag-icon-tree-closed')])[1]");
		List<WebElement> dropdownArrows = driver.findElements(dropdownArrowBy);

		if (!dropdownArrows.isEmpty()) {

			WebElement dropdownArrow = dropdownArrows.get(0);

			try {
				wait.until(ExpectedConditions.elementToBeClickable(dropdownArrow)).click();
				testcase.log(Status.INFO, "Dropdown arrow clicked successfully");
			} catch (Exception e) {
				actions.moveToElement(dropdownArrow).click().perform();
				testcase.log(Status.INFO, "Dropdown arrow clicked using Actions");
			}

			// ✅ Wait for grid to load AFTER dropdown click
			By gridHeaderBy = By
					.xpath("//ag-grid-angular[@id='checklistgrid']//div[contains(@class,'ag-header-viewport')]"
							+ "//span[@ref='eText' and contains(@class,'ag-header-cell-text')]");

			// ✅ IMPORTANT: wait for grid to refresh after expand
			wait.until(driver -> driver
					.findElements(By.xpath("//ag-grid-angular[@id='checklistgrid']//span[@ref='eText']")).size() > 0);

			List<WebElement> gridHeaderElements = driver.findElements(gridHeaderBy);

			ArrayList<String> dropdownHeaderNames = new ArrayList<>();

			for (WebElement header : gridHeaderElements) {
				String headerText = header.getText().trim();

				if (!headerText.isEmpty()) {
					dropdownHeaderNames.add(headerText);
				}
			}

			testcase.log(Status.INFO, "Total Dropdown Header Columns -> " + dropdownHeaderNames.size());
			testcase.log(Status.INFO, "Dropdown Header Columns List -> " + dropdownHeaderNames);

			// ✅ Sort before compare
			Collections.sort(selectedSubColNames);
			Collections.sort(dropdownHeaderNames);

			if (selectedSubColNames.equals(dropdownHeaderNames)) {
				testcase.log(Status.PASS, "✅ Columns match between Selected Sub Columns and Grid Headers");
			} else {
				testcase.log(Status.FAIL, "❌ Columns mismatch" + "<br>Selected Sub Columns -> " + selectedSubColNames
						+ "<br>Dropdown Header Columns -> " + dropdownHeaderNames);
			}

		} else {
			testcase.log(Status.WARNING, "Dropdown arrow not present → skipping expand step");
		}

//		
//		By gridHeaderBy = By.xpath("//ag-grid-angular[@id='checklistgrid']//div[contains(@class,'ag-header-viewport')]"
//		        + "//span[@ref='eText' and contains(@class,'ag-header-cell-text')]");
//
//		wait.until(driver -> driver.findElements(gridHeaderBy).size() > 0);
//
//		List<WebElement> gridHeaderElements = driver.findElements(gridHeaderBy);
//
//		ArrayList<String> dropdownHeaderNames = new ArrayList<>();
//
//		for (WebElement header : gridHeaderElements) {
//		    String headerText = header.getText().trim();
//
//		    if (!headerText.isEmpty()) {
//		        dropdownHeaderNames.add(headerText);
//		    }
//		}
//
//		testcase.log(Status.INFO, "Total Dropdown Header Columns -> " + dropdownHeaderNames.size());
//		testcase.log(Status.INFO, "Dropdown Header Columns List -> " + dropdownHeaderNames);
//
//
//		// ✅ Optional: sort before compare (avoids order issues)
//		Collections.sort(selectedSubColNames);
//		Collections.sort(dropdownHeaderNames);
//
//		if (selectedSubColNames.equals(dropdownHeaderNames)) {
//		    testcase.log(Status.PASS, "✅ Columns match between Selected Sub Columns and Grid Headers");
//		} else {
//		    testcase.log(Status.FAIL,
//		            "❌ Columns mismatch"
//		            + "<br>Selected Sub Columns -> " + selectedSubColNames
//		            + "<br>Dropdown Header Columns -> " + dropdownHeaderNames);
//		}
//		

//		Thread.sleep(1000);
//		By gridHeaderBy = By.xpath("//ag-grid-angular[@id='checklistgrid']//div[contains(@class,'ag-header-viewport')]"
//				+ "//span[@ref='eText' and contains(@class,'ag-header-cell-text')]");
//
//		List<WebElement> gridHeaderElements = wait
//				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(gridHeaderBy));
//
//		ArrayList<String> dropdownHeaderNames = new ArrayList<>();
//
//		for (WebElement header : gridHeaderElements) {
//			String headerText = header.getText().trim();
//
//			if (!headerText.isEmpty()) {
//				dropdownHeaderNames.add(headerText);
//			}
//		}
//
//		testcase.log(Status.INFO, "Total Dropdown Header Columns -> " + dropdownHeaderNames.size());
//		testcase.log(Status.INFO, "Dropdown Header Columns List -> " + dropdownHeaderNames);
//
//		if (selectedSubColNames.equals(dropdownHeaderNames)) {
//			testcase.log(Status.PASS, "✅ Confirmation: Selected Sub Columns and Dropdown Header Columns are EQUAL");
//		} else {
//			testcase.log(Status.FAIL,
//					"❌ Confirmation: Selected Sub Columns and Dropdown Header Columns are NOT EQUAL"
//							+ "<br>Selected Sub Columns -> " + selectedSubColNames + "<br>Dropdown Header Columns -> "
//							+ dropdownHeaderNames);
//		}

	}

	public static void passAccountRefNo(ArrayList<String> selectedSubColNames)
			throws IOException, InterruptedException {

		testcase.log(Status.INFO, "Switching to Account Ref No validation");

		// ✅ Read Account Ref No from AllJobs.properties
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		props.load(fis);
		fis.close();
		String accountRefNo = props.getProperty("accountRef");

		if (accountRefNo == null || accountRefNo.trim().isEmpty()) {
			testcase.log(Status.FAIL, "accountRefNo is missing/empty in AllJobs.properties");
			return;
		}

		testcase.log(Status.INFO, "Account Ref No fetched from property file -> " + accountRefNo);

		Thread.sleep(1000);

		WebElement accountRefFilter = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@aria-label='Account Ref Filter Input']")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(accountRefFilter)).click();
		} catch (Exception ex) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(accountRefFilter)).click();
		}

		accountRefFilter.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		accountRefFilter.sendKeys(Keys.BACK_SPACE);
		accountRefFilter.sendKeys(accountRefNo);

		testcase.log(Status.PASS, "Entered Account Ref No into filter field -> " + accountRefNo);

		// ✅ Expand dropdown arrow
		Thread.sleep(2000);
		WebElement dropdownArrow = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("(//span[contains(@class,'ag-icon-tree-closed')])[1]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(dropdownArrow)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(dropdownArrow).click().perform();
		}

		testcase.log(Status.PASS, "Clicked dropdown arrow for filtered Account Ref No -> " + accountRefNo);

		// ✅ Read dropdown headers
		Thread.sleep(1000);

		By gridHeaderBy = By.xpath("//ag-grid-angular[@id='checklistgrid']//div[contains(@class,'ag-header-viewport')]"
				+ "//span[@ref='eText' and contains(@class,'ag-header-cell-text')]");

		List<WebElement> gridHeaderElements = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(gridHeaderBy));

		ArrayList<String> dropdownHeaderNames = new ArrayList<>();
		for (WebElement header : gridHeaderElements) {
			String headerText = header.getText().trim();
			if (!headerText.isEmpty()) {
				dropdownHeaderNames.add(headerText);
			}
		}

		testcase.log(Status.INFO, "Total Dropdown Header Columns -> " + dropdownHeaderNames.size());
		testcase.log(Status.INFO, "Dropdown Header Columns List -> " + dropdownHeaderNames);

		// ✅ Compare (ignore case + order)
		List<String> expected = selectedSubColNames.stream().map(s -> s.trim().toLowerCase()).toList();

		List<String> actual = dropdownHeaderNames.stream().map(s -> s.trim().toLowerCase()).toList();

		if (actual.containsAll(expected) && expected.containsAll(actual)) {
			testcase.log(Status.PASS, "✅ Confirmation: Selected Sub Columns and Dropdown Header Columns are MATCHING");
		} else {
			testcase.log(Status.FAIL,
					"❌ Confirmation: Selected Sub Columns and Dropdown Header Columns are NOT MATCHING"
							+ "<br>Expected -> " + expected + "<br>Actual -> " + actual);
		}
	}

	public static void validateAddedColumnsInGrid(List<String> selectedColNames) throws InterruptedException {

		testcase.log(Status.INFO, "----Validating added columns are displayed in Grid headers----");

		driver.navigate().refresh();
		Thread.sleep(4000);

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[@id='home']//*[@class='ag-header-viewport']")));

		WebElement scroller = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[@id='home']//div[contains(@class,'scroll-viewport')]")));

		// ✅ Scroll checkpoints
		int[] scrollPercents = { 0, 25, 50, 75, 100 };

		// ✅ Set 0% initially only once
		js.executeScript("arguments[0].scrollLeft = 0;", scroller);
		Thread.sleep(1000);

		for (String expectedCol : selectedColNames) {

			if (expectedCol == null || expectedCol.trim().isEmpty()) {
				continue;
			}

			expectedCol = expectedCol.trim();
			testcase.log(Status.INFO, "Validating Column → " + expectedCol);

			boolean found = false;

			// ✅ Step-by-step percent scroll ONLY if not found
			for (int p : scrollPercents) {

				// ✅ Scroll only if p != 0 (because we are already at 0 at start)
				if (p != 0) {

					long scrollWidth = (long) js.executeScript("return arguments[0].scrollWidth;", scroller);
					long clientWidth = (long) js.executeScript("return arguments[0].clientWidth;", scroller);

					long maxScrollLeft = scrollWidth - clientWidth;
					if (maxScrollLeft < 0)
						maxScrollLeft = 0;

					long targetScrollLeft = (maxScrollLeft * p) / 100;

					js.executeScript("arguments[0].scrollLeft = arguments[1];", scroller, targetScrollLeft);
					Thread.sleep(800);

					testcase.log(Status.INFO, "Scrolled to " + p + "% while searching for → " + expectedCol);
				}

				// ✅ Check column at current position
				By headerBy = By
						.xpath("(//div[contains(@class,'jobs-grid')]//div[@col-id='" + expectedCol + "']//span)[1]");

				// (//*[@col-id='" + expectedCol + "'])[1]
				List<WebElement> headers = driver.findElements(headerBy);

				if (!headers.isEmpty() && headers.get(0).isDisplayed()) {

					testcase.log(Status.PASS, "✅ Column found in header at " + p + "% scroll → " + expectedCol);

					found = true;
					break;
				}
			}

			if (!found) {
				testcase.log(Status.FAIL, "❌ Column NOT found even after scrolling → " + expectedCol);
			}
		}

		testcase.log(Status.INFO, "----Selected Columns header validation completed----");

		Thread.sleep(2000);
		driver.navigate().refresh();
	}

	public static void addViewForJob() throws InterruptedException, IOException {

		testcase = extents.createTest("Initiating creation of a new View and Sub View under Jobs module");

		// ✅ Store added columns for validation
		ArrayList<String> addedMainColumns = new ArrayList<>();
		ArrayList<String> addedSubColumns = new ArrayList<>();

		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dropdownView).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the View dropdown on the All Jobs page");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.addview));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addview)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.addview).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the 'Add View' button successfully from the dropdown");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='addviewform']")));

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.enterViewName));

		alljobspage.enterViewName.sendKeys("AutomationJob");
		testcase.log(Status.PASS, "Entered View Name → AutomationJob");

		Thread.sleep(1000);
		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.createseparateTab));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		}
		// Values you want to add

		List<String> requiredColumns = Arrays.asList("First Name", "Last Name", "Company Name", "Job Ref No",
				"Account Ref", "Job Status", "Account Type", "Order Status", "Order Date", "Created Date",
				"State / County", "Job Due Date", "Address2", "Address1", "Gross Price", "Invoice No", "Zipcode / Postcode");

		By availableSearchBy = By.xpath("(//input[@id='availablecol'])[1]");
//		By availableItemsBy = By
//				.xpath("//input[@id='availablecol']/following::div[contains(@class,'search_columns')][1]"
//						+ "//li[contains(@class,'e-list-item')]");

	
		for (String colName : requiredColumns) {

			testcase.log(Status.INFO, "Searching and adding column → " + colName);

			// =========================================
			// SEARCH FIELD
			// =========================================
			WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(availableSearchBy));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();
			} catch (Exception e) {
				actions.moveToElement(searchField).pause(Duration.ofMillis(300)).click().build().perform();
			}

			Thread.sleep(300);

			// Clear existing text
			searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			searchField.sendKeys(Keys.BACK_SPACE);

			Thread.sleep(500);

			testcase.log(Status.INFO, "Cleared Available Columns search field");

			// Type search value
			for (char c : colName.toCharArray()) {
				searchField.sendKeys(String.valueOf(c));
				Thread.sleep(40);
			}

			testcase.log(Status.INFO, "Entered search text → " + colName);

			Thread.sleep(1500);

			// =========================================
			// EXACT ITEM
			// =========================================
			By itemBy = By.xpath("(//*[@id='availablecol'])[1]" + "/following::ul[contains(@class,'e-list-parent')][1]"
					+ "//li[@data-value=\"" + colName + "\"]");

			boolean columnAdded = false;

			for (int i = 0; i < 3; i++) {

				try {

					WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(itemBy));

					// Scroll item into view
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);

					Thread.sleep(300);

					// Hover item to reveal PLUS icon
					actions.moveToElement(item).pause(Duration.ofMillis(400)).perform();

					testcase.log(Status.INFO, "Hovered column item → " + colName);

					// =========================================
					// PLUS ICON INSIDE EXACT ITEM
					// =========================================
					By plusBy = By.xpath(
							"(//*[@id='availablecol'])[1]" + "/following::ul[contains(@class,'e-list-parent')][1]"
									+ "//li[@data-value=\"" + colName + "\"]" + "//i[contains(@class,'fa-plus')]");

					WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusBy));

					// Click PLUS icon
					try {

						wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();

					} catch (Exception e) {

						((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
					}

					testcase.log(Status.PASS, "Clicked PLUS icon for column → " + colName);

					Thread.sleep(1000);

					// =========================================
					// VALIDATION
					// =========================================
					boolean added = driver.findElements(By.xpath(
							"(//*[@id='droplist_drag_job_parent'])[2]" + "//li[@data-value=\"" + colName + "\"]"))
							.size() > 0;

					if (added) {

						testcase.log(Status.PASS, "Column added successfully → " + colName);

						addedMainColumns.add(colName);

						columnAdded = true;

						break;

					} else {

						testcase.log(Status.WARNING, "Column not added properly → Retry " + (i + 1));
					}

				} catch (Exception e) {

					testcase.log(Status.WARNING, "Retrying PLUS click for → " + colName);

					Thread.sleep(800);
				}
			}

		
			if (!columnAdded) {

				testcase.log(Status.FAIL, "Failed to add column after retries → " + colName);
			}

			Thread.sleep(1200);
		}
		
		
		

//		for (String colName : requiredColumns) {
//
//			testcase.log(Status.INFO, "Searching and adding column → " + colName);
//
//			Thread.sleep(1000);
//			WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(availableSearchBy));
//
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();
//			} catch (Exception e) {
//				actions.moveToElement(searchField).pause(Duration.ofMillis(200)).click().build().perform();
//			}
//
//			Thread.sleep(300);
//
//			searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
//			Thread.sleep(200);
//			searchField.sendKeys(Keys.BACK_SPACE);
//			Thread.sleep(300);
//
//			testcase.log(Status.INFO, "Cleared Available search field");
//
//			for (char c : colName.toCharArray()) {
//				searchField.sendKeys(String.valueOf(c));
//				Thread.sleep(40);
//			}
//
//			testcase.log(Status.INFO, "Entered search text → " + colName);
//
//			Thread.sleep(1500);
//
//			// ✅ 2) Locate exact matching item (NOT first item)
//			By sourceItemBy = By.xpath("(//*[@id='availablecol'])[1]/following::ul[contains(@class,'e-list-parent')][1]"
//					+ "//li[@data-value='" + colName + "']");
//
//			WebElement sourceItem = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceItemBy));
//
//			// Hover the item
//			actions.moveToElement(sourceItem).pause(Duration.ofMillis(300)).perform();
//			testcase.log(Status.INFO, "Source column located for drag → " + colName);
//
//			Thread.sleep(1000);
//
//			WebElement parant = driver.findElement(By.xpath("(//*[@id='droplist_drag_job_parent'])[1]"));
//			WebElement Childtarget = driver.findElement(By.xpath("(//*[@id='droplist_drag_job_parent'])[2]/li"));
//
//			actions.clickAndHold(parant).moveToElement(sourceItem).release(Childtarget).build().perform();
//			Thread.sleep(1000);
//
//			testcase.log(Status.PASS, "Dragged column to SubView Selected Columns → " + colName);
//
//			Thread.sleep(1200);
//
//			testcase.log(Status.INFO, "Clicked list item → " + colName);
//			
//			addedMainColumns.add(colName);
//			testcase.log(Status.INFO, "Stored Main Column in ArrayList → " + colName);
//
//			Thread.sleep(1200);
//		}
//
//		By addedColumnsBy = By.xpath("//div[contains(@class,'search_columns') and contains(@class,'addedcolumn')]//li");
//
//		Set<String> actualColumns = new HashSet<>();
//
//		for (WebElement el : driver.findElements(addedColumnsBy)) {
//			String val = el.getAttribute("data-value");
//			if (val != null) {
//				actualColumns.add(val.trim());
//			}
//		}
//
//		testcase.log(Status.INFO, "Actual columns in UI → " + actualColumns);
//
//		List<String> missingColumns = new ArrayList<>();
//
//		for (String col : requiredColumns) {
//			if (!actualColumns.contains(col)) {
//				missingColumns.add(col);
//			}
//		}
//
//		testcase.log(Status.INFO, "Columns NOT added after drag → " + missingColumns);
//
//		for (String colName : missingColumns) {
//
//			testcase.log(Status.INFO, "Retrying column → " + colName);
//
//			WebElement searchField = wait
//					.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@id='availablecol'])[1]")));
//
//			// clear
//			searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
//			searchField.sendKeys(Keys.DELETE);
//
//			((JavascriptExecutor) driver).executeScript(
//					"arguments[0].value=''; arguments[0].dispatchEvent(new Event('input'));", searchField);
//
//			wait.until(d -> searchField.getAttribute("value").isEmpty());
//
//			// search
//			searchField.sendKeys(colName);
//
//			By itemBy = By.xpath("(//*[@id='availablecol'])[1]/following::ul[contains(@class,'e-list-parent')][1]"
//					+ "//li[@data-value='" + colName + "']");
//
//			boolean clicked = false;
//
//			for (int i = 0; i < 3; i++) {
//				try {
//					WebElement item = wait.until(ExpectedConditions.elementToBeClickable(itemBy));
//
//					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);
//
//					actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();
//
//					WebElement plusIcon = item.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));
//
//					if (plusIcon.isDisplayed() && plusIcon.getSize().height > 0) {
//
//						try {
//							plusIcon.click();
//						} catch (Exception ex) {
//							((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
//						}
//
//						testcase.log(Status.PASS, "Recovered column → " + colName);
//						clicked = true;
//						break;
//					}
//
//				} catch (Exception e) {
//					Thread.sleep(500);
//				}
//			}
//
//			if (!clicked) {
//				testcase.log(Status.FAIL, "❌ Still not added → " + colName);
//			}
//		}

//		//comented for now
//		Thread.sleep(2000);
//		WebElement fromTarget = driver.findElement(By.xpath("(//*[@id='droplist_drag_job_parent'])[2]//li[1]"));
//		WebElement targetelements = driver.findElement(By.xpath("(//*[@id='droplist_drag_job_parent'])[2]"));
//		WebElement toTarget = driver.findElement(By.xpath("(//*[@id='droplist_drag_job_parent'])[2]//li[3]"));
//		
//	
//		actions.moveToElement(targetelements).build().perform();
//		Thread.sleep(2000);
//		actions.clickAndHold(fromTarget).pause(Duration.ofMillis(500)).moveByOffset(0, -150).build().perform();

		testcase.log(Status.PASS, "All required Available Columns processed successfully");
		testcase.log(Status.INFO, "Added Main Columns ArrayList → " + addedMainColumns);

		alljobspage.mainAvailablesearch.click();
		alljobspage.mainAvailablesearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.mainAvailablesearch.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Final clear done for Available Columns search field");

		Thread.sleep(800);

		WebElement outsidearea = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Selected Columns']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();
		}

		testcase.log(Status.INFO, "----Adding Sub View columns from Available Sub Columns----");

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.subViewCheckbox)).click();
			testcase.log(Status.PASS, "Sub View checkbox clicked successfully");
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.subViewCheckbox).pause(Duration.ofMillis(300)).click().build().perform();
			testcase.log(Status.PASS, "Sub View checkbox clicked successfully using Actions");
		}

		Thread.sleep(2000);
		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='childBasedOnmodule']")));
		Select select = new Select(selectDropdown);
		select.selectByIndex(1);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected first module option → " + selectedValue);

		testcase.log(Status.INFO, "----Adding required columns from Available Columns----");

		List<String> subViewColumns = Arrays.asList("Account Type", "Account Ref", "Company Name", "First Name",
				"Last Name");

		for (String colName : subViewColumns) {

			testcase.log(Status.INFO, "----Adding Sub View column → " + colName + " ----");

			Thread.sleep(2000);

			WebElement subViewSearch = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@id='availablecol'])[2]")));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(subViewSearch)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(subViewSearch).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Sub View Available Sub Columns search field");

			for (char c : colName.toCharArray()) {
				subViewSearch.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}
			testcase.log(Status.INFO, "Entered Sub View search value → " + colName);

			Thread.sleep(1200);

			By firstItemBy = By
					.xpath("(//input[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
							+ "//li[contains(@class,'e-list-item')][1]");

			WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));

			String firstItemValue = firstItem.getAttribute("data-value");
			testcase.log(Status.INFO, "First matching Sub View item found → " + firstItemValue);

			try {
				wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
				testcase.log(Status.INFO, "Clicked first item in Sub View list");
			} catch (Exception e) {
				actions.moveToElement(firstItem).pause(Duration.ofMillis(200)).click().build().perform();
				testcase.log(Status.INFO, "Clicked first item in Sub View list using Actions");
			}

			Thread.sleep(800);

			boolean plusClicked = false;

			By plusBy = By.xpath("(//input[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
					+ "//li[contains(@class,'e-list-item')][1]//i[contains(@class,'fa-plus')]");

			for (int i = 0; i < 3; i++) {

				try {
					// 🔹 Re-fetch item (for scroll + hover only)
					WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));

					// 🔹 Scroll
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);

					Thread.sleep(300);

					actions.moveToElement(item).pause(Duration.ofMillis(500)).perform();

					Thread.sleep(1000);
					WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusBy));

					try {
						wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
					} catch (Exception e) {
						wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();

					}

					testcase.log(Status.PASS, "Clicked PLUS icon for first Sub View item");
					plusClicked = true;
					break;

				} catch (Exception e) {
					System.out.println("Retry PLUS click (SubView): " + (i + 1));
					Thread.sleep(500);
				}
			}

			if (!plusClicked) {
				testcase.log(Status.FAIL, "❌ Failed to click PLUS icon for first Sub View item");
			}

//			
//			boolean plusClicked = false;
//
//			for (int i = 0; i < 3; i++) {
//
//			    try {
//			        
//			        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(firstItemBy));
//
//			        String value = item.getAttribute("data-value");
//
//			        // 🔁 Click item to activate
//			        try {
//			            item.click();
//			        } catch (Exception e) {
//			            actions.moveToElement(item).pause(Duration.ofMillis(200)).click().perform();
//			        }
//
//			        // 🔁 Hover to reveal PLUS icon
//			        actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();
//
//			        // 🔁 Find PLUS INSIDE item (NOT global XPath)
//			        WebElement plusIcon = item.findElement(
//			            By.xpath(".//span[contains(@class,'fa-plus') and contains(@class,'subview')]")
//			        );
//
//			        // ✅ Ensure visible
//			        if (plusIcon.isDisplayed() && plusIcon.getSize().height > 0) {
//
//			            try {
//			                plusIcon.click();
//			            } catch (Exception e) {
//			                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
//			            }
//
//			            testcase.log(Status.PASS, "Clicked PLUS icon for Sub View → " + value);
//			            plusClicked = true;
//			            break;
//			        }
//
//			    } catch (Exception e) {
//			        System.out.println("Retry PLUS click (SubView): " + (i + 1));
//			        Thread.sleep(500);
//			    }
//			}
//
//			
//			if (!plusClicked) {
//			    testcase.log(Status.FAIL, "❌ Failed to click PLUS icon for Sub View → " + firstItemValue);
//			 
//			}

			// ✅ STORE in SUB ArrayList after successful add
			addedSubColumns.add(colName);
			testcase.log(Status.INFO, "Stored SubView Column in ArrayList → " + colName);

			Thread.sleep(1000);

			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(500);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(500);

			testcase.log(Status.INFO, "Cleared Sub View search field after adding → " + colName);
		}

		testcase.log(Status.PASS, "All required Sub View Columns processed successfully");
		testcase.log(Status.INFO, "Added SubView Columns ArrayList → " + addedSubColumns);

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.saveBtn).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.PASS, "Save button clicked successfully");

		testcase.log(Status.INFO, "Main columns stored for validation -> " + addedMainColumns);
		testcase.log(Status.INFO, "SubView columns stored for validation -> " + addedSubColumns);

		// validateAddedColumnsInGrid(addedMainColumns); -- not required
		passJobRefNoandValidate(addedSubColumns);

		Thread.sleep(2000);

		// Store parent window
		String parentWindow = driver.getWindowHandle();

		WebElement contactview = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"(//*[@class='ag-center-cols-container']//following::div[@col-id='Account Ref']//span//a)[last()]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(contactview)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(contactview).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// -------------------------------------------------
		// Switch to new window
		// -------------------------------------------------
		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {

			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		// Now driver is in new window
		testcase.log(Status.INFO, "Switched to new window: " + driver.getTitle());

		// -------------------------------------------------
		// 1️⃣ Read property file
		// -------------------------------------------------
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/AllJobs.properties");
		prop.load(fis);
		fis.close();

		String expectedCompanyName = prop.getProperty("companyName").trim();

		Thread.sleep(2000);
		WebElement companyHeader = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='new_header']//li[2]/span")));

		String actualCompanyName = companyHeader.getText().trim();

		if (actualCompanyName.equals(expectedCompanyName)) {
			testcase.log(Status.PASS,
					"Company name matched. Expected: " + expectedCompanyName + " | Actual: " + actualCompanyName);
		} else {
			testcase.log(Status.FAIL,
					"Company name mismatch. Expected: " + expectedCompanyName + " | Actual: " + actualCompanyName);
		}

		Thread.sleep(2000);
		driver.close();

		driver.switchTo().window(parentWindow);

	}

	public static void validateDisabledIconsInDropdown() throws InterruptedException {

		testcase.log(Status.INFO, "----Validating Disabled views and clicking disabled icons----");

		Thread.sleep(2000);

		// ✅ 1. Get disabled view NAME elements
		By disabledNamesBy = By.xpath(
				"//*[@id='accordionExample']//li[contains(@class,'e-list-item')][.//span[contains(@class,'fa-ban')]]//span[contains(@class,'menu-name')]");

		List<WebElement> disabledNameElements = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(disabledNamesBy));

		int disabledCount = disabledNameElements.size();
		testcase.log(Status.INFO, "Total Disabled views found → " + disabledCount);

		if (disabledCount == 0) {
			testcase.log(Status.INFO, "No disabled views found in dropdown!");
			return;
		}

		// ✅ Store disabled names in ArrayList
		List<String> disabledViewNames = new ArrayList<>();

		for (WebElement e : disabledNameElements) {
			String name = e.getText().trim();
			disabledViewNames.add(name);
		}

		testcase.log(Status.PASS, "Disabled View Names stored → " + disabledViewNames);

		// ✅ 2. Now click each disabled icon and validate
		for (int i = 0; i < disabledViewNames.size(); i++) {

			String viewName = disabledViewNames.get(i);
			testcase.log(Status.INFO, "Validating disabled icon for view → " + viewName);

			// ✅ Locate disabled icon for that view row
			By disabledIconBy = By.xpath("//*[@id='accordionExample']//li[contains(@class,'e-list-item')]"
					+ "[.//span[contains(@class,'menu-name') and normalize-space()='" + viewName + "']]"
					+ "//span[contains(@class,'fa-ban')]");

			WebElement disabledIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(disabledIconBy));

			// ✅ Before click validate it is displayed
			if (disabledIcon.isDisplayed()) {
				testcase.log(Status.PASS, "Disabled icon is visible for → " + viewName);
			} else {
				testcase.log(Status.FAIL, "Disabled icon NOT visible for → " + viewName);
				continue;
			}

			Thread.sleep(2000);
			// ✅ Try clicking disabled icon
			try {
				wait.until(ExpectedConditions.elementToBeClickable(disabledIcon)).click();
				testcase.log(Status.INFO, "Clicked disabled icon for → " + viewName);

			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(disabledIcon).pause(Duration.ofMillis(300)).click().build().perform();
				testcase.log(Status.INFO, "Clicked disabled icon using Actions for → " + viewName);
			}

			Thread.sleep(1000);

			// ✅ Validation: dropdown should still be visible (means action didn't break
			// flow)
			boolean dropdownVisible = driver.findElement(By.xpath("//*[@id='accordionExample']")).isDisplayed();

			if (dropdownVisible) {
				testcase.log(Status.PASS, "Dropdown still open after clicking disabled icon (expected) → " + viewName);
			} else {
				testcase.log(Status.FAIL, "Dropdown closed after clicking disabled icon (unexpected) → " + viewName);
			}
		}
	}

	public static void editViewJobProduct() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---Editing automation job for adding Product as sub view---");

		// ✅ Store added sub columns for validation
		ArrayList<String> addedSubColumns = new ArrayList<>();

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

		Thread.sleep(2000);

		// ✅ Click Edit icon for first item in dropdown
		WebElement jobedit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[@id='accordionExample']//ul[contains(@class,'e-list-parent')]/li[1]//span[contains(@class,'edit')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(jobedit)).click();
			testcase.log(Status.PASS, "Clicked edit icon for first view");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(jobedit).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked edit icon for first view using Actions");
		}

		Thread.sleep(2000);

		// ✅ Click outside (to avoid overlay issues)
		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
			testcase.log(Status.INFO, "Clicked outside on View Name label");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.INFO, "Clicked outside on View Name label using Actions");
		}
		Thread.sleep(2000);

		// ✅ Select "Product" in Sub View dropdown (index 2)
		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='childBasedOnmodule']")));

		Select select = new Select(selectDropdown);
		select.selectByIndex(2);

		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected Sub View module option → " + selectedValue);

		testcase.log(Status.INFO, "Adding Product Sub View columns from Available Sub Columns");

		Thread.sleep(1500);
		List<String> productSubColumns = Arrays.asList("Product Name", "Product Code", "Product Status",
				"Product Category");

		for (String colName : productSubColumns) {

			testcase.log(Status.INFO, "Searching and adding Sub View column → " + colName);

			// ✅ 1) Sub View search field (2nd availablecol)
			WebElement subViewSearch = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='availablecol'])[2]")));

			Thread.sleep(1000);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(subViewSearch)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(subViewSearch).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			// ✅ 2) Clear properly (CTRL+A + BACKSPACE)
			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);
			testcase.log(Status.INFO, "Cleared Sub View search field");

			// ✅ 3) Type slowly
			for (char c : colName.toCharArray()) {
				subViewSearch.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}

			testcase.log(Status.INFO, "Entered value in Sub View search → " + colName);
			Thread.sleep(1200);

			// ✅ 4) Click FIRST item from filtered list
			By firstItemBy = By
					.xpath("(//input[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
							+ "//li[contains(@class,'e-list-item')][1]");

			WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));

			String firstItemId = firstItem.getAttribute("id").trim();
			String firstItemValue = firstItem.getAttribute("data-value").trim();

			testcase.log(Status.INFO,
					"First item found after search → " + firstItemValue + " (ID=" + firstItemId + ")");

			Thread.sleep(1000);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(firstItem).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(500);

			// ✅ 5) Click PLUS icon for that first item (Subview)
			By plusIconBy = By.xpath(
					"//*[@id='" + firstItemId + "']//span[contains(@class,'fa-plus') and contains(@class,'subview')]");

			WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusIconBy));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
				testcase.log(Status.PASS, "Clicked PLUS icon for Sub View (first item) → " + firstItemValue);
			} catch (Exception e) {
				Thread.sleep(1500);
				actions.moveToElement(plusIcon).pause(Duration.ofMillis(200)).click().build().perform();
				testcase.log(Status.PASS, "Clicked PLUS icon using Actions for Sub View → " + firstItemValue);
			}

			// ✅ STORE in arraylist (expected column name)
			addedSubColumns.add(colName);
			testcase.log(Status.INFO, "Stored SubView Column in ArrayList → " + colName);

			Thread.sleep(1200);

			// ✅ 6) Clear search again for next loop
			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Sub View search after adding → " + firstItemValue);
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.PASS, "Save button clicked successfully");

		// ✅ CONFIRM stored values
		testcase.log(Status.INFO, "SubView columns stored for validation -> " + addedSubColumns);

		// ✅ VALIDATE after save (jobRefNo -> expand dropdown -> compare headers)
		passJobRefNoandValidate(addedSubColumns);

		Thread.sleep(2000);
		// -------------------------------------------------
		// 1️⃣ Store parent window
		// -------------------------------------------------
		String parentWindow = driver.getWindowHandle();

		// -------------------------------------------------
		// 2️⃣ Locate Product Name link
		// -------------------------------------------------
		WebElement productLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@class='ag-center-cols-container']//following::div[@col-id='Product Name']//span/a")));

		String expectedProductName = productLink.getText().trim();

		testcase.log(Status.INFO, "Product Name before click: " + expectedProductName);

		// -------------------------------------------------
		// 3️⃣ Click the product link
		// -------------------------------------------------
		try {
			wait.until(ExpectedConditions.elementToBeClickable(productLink)).click();
		} catch (Exception e) {
			actions.moveToElement(productLink).pause(Duration.ofMillis(500)).click().perform();
		}

		// -------------------------------------------------
		// 4️⃣ Wait for new window
		// -------------------------------------------------
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		// -------------------------------------------------
		// 5️⃣ Switch to new window
		// -------------------------------------------------
		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {

			if (!window.equals(parentWindow)) {

				driver.switchTo().window(window);
				break;
			}
		}

		testcase.log(Status.INFO, "Switched to new window: " + driver.getTitle());

		// -------------------------------------------------
		// 6️⃣ Get Product Name from new window
		// -------------------------------------------------
		WebElement openedProduct = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@col-id='productname']//span/a)[1]")));

		String actualProductName = openedProduct.getText().trim();

		testcase.log(Status.INFO, "Product Name in opened page: " + actualProductName);

		// -------------------------------------------------
		// 7️⃣ Compare values
		// -------------------------------------------------
		if (expectedProductName.equalsIgnoreCase(actualProductName)) {

			testcase.log(Status.PASS,
					"Product Name matched. Expected: " + expectedProductName + " | Actual: " + actualProductName);

		} else {

			testcase.log(Status.FAIL,
					"Product Name mismatch. Expected: " + expectedProductName + " | Actual: " + actualProductName);

		}

		Thread.sleep(2000);
		// Close current (child) window
		driver.close();

		// Switch to remaining windows
		Set<String> allWindows1 = driver.getWindowHandles();

		for (String window : allWindows1) {
			driver.switchTo().window(window);

			if (driver.getTitle().contains("Jobs")) {
				testcase.log(Status.INFO, "Switched back to Jobs window → " + driver.getTitle());
				break;
			}
		}

	}

	public static void editviewJobTask() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---Editing automation job for adding Task as sub view---");

		// ✅ Store added Task subview columns for validation
		ArrayList<String> addedSubColumns = new ArrayList<>();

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

		Thread.sleep(2000);

		// ✅ Click Edit icon for first item in dropdown
		WebElement jobedit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[@id='accordionExample']//ul[contains(@class,'e-list-parent')]/li[1]//span[contains(@class,'edit')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(jobedit)).click();
			testcase.log(Status.PASS, "Clicked edit icon for first view");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(jobedit).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked edit icon for first view using Actions");
		}

		Thread.sleep(2000);

		// ✅ Click outside (to avoid overlay issues)
		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
			testcase.log(Status.INFO, "Clicked outside on View Name label");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.INFO, "Clicked outside on View Name label using Actions");
		}
		Thread.sleep(2000);

		// ✅ Select "Task" in Sub View dropdown
		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='childBasedOnmodule']")));

		Select select = new Select(selectDropdown);
		select.selectByIndex(3);

		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected Sub View module option → " + selectedValue);

		testcase.log(Status.INFO, "Adding Task Sub View columns from Available Sub Columns");

		// ✅ Task SubView columns to add
		List<String> taskSubViewColumns = Arrays.asList("Task Date", "Description", "Task Created By", "Task Priority",
				"Mark as Completed", "Staff");

		for (String colName : taskSubViewColumns) {

			testcase.log(Status.INFO, "----Adding Task Sub View column → " + colName + " ----");

			Thread.sleep(1500);

			// ✅ Sub View search field
			WebElement subViewSearch = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='availablecol'])[2]")));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(subViewSearch)).click();
			} catch (Exception e) {
				Thread.sleep(800);
				actions.moveToElement(subViewSearch).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			// ✅ Clear search
			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(150);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Sub View search field");

			// ✅ Slow typing
			for (char c : colName.toCharArray()) {
				subViewSearch.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}
			testcase.log(Status.INFO, "Entered Sub View search value → " + colName);

			Thread.sleep(1500);

			// ✅ Click FIRST matching item
			By firstItemBy = By.xpath("(//*[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
					+ "//li[contains(@class,'e-list-item')][1]");

			WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));

			// String firstItemId = firstItem.getAttribute("id").trim();
			String firstItemValue = firstItem.getAttribute("data-value").trim();

//			testcase.log(Status.INFO,
//					"First matching Task sub view item found → " + firstItemValue + " | ID → " + firstItemId);

			try {
				wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
			} catch (Exception e) {
				Thread.sleep(800);
				actions.moveToElement(firstItem).pause(Duration.ofMillis(200)).click().build().perform();
			}

			testcase.log(Status.INFO, "Clicked first matching item in Task Sub View list");

			Thread.sleep(500);

			Thread.sleep(500);

			// 🔹 PLUS inside FIRST item (correct locator)
			By plusIconBy = By.xpath("(//*[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
					+ "//li[contains(@class,'e-list-item')][1]//i[contains(@class,'fa-plus')]");

			WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusIconBy));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
				testcase.log(Status.PASS, "Clicked PLUS icon for Task Sub View");
			} catch (Exception e) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
				testcase.log(Status.PASS, "Clicked PLUS icon using JS fallback");
			}

			// ✅ Store expected column name for validation
			addedSubColumns.add(colName);
			testcase.log(Status.INFO, "Stored Task SubView Column in ArrayList -> " + colName);

			Thread.sleep(1200);

			// ✅ Clear search for next
			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(150);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(250);

			testcase.log(Status.INFO, "Cleared Sub View search field after adding → " + colName);
		}

		testcase.log(Status.PASS, "All Task Sub View required columns added successfully ✅");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.PASS, "Save button clicked successfully");

		// ✅ Validate ONLY SubView dropdown headers
		testcase.log(Status.INFO, "Task SubView columns stored for validation -> " + addedSubColumns);
		passJobRefNoandValidate(addedSubColumns);
	}

	public static void editviewJobAppointment() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---Editing automation job for adding Appointment as sub view---");

		// ✅ Store added Appointment subview columns for validation
		ArrayList<String> addedSubColumns = new ArrayList<>();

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

		Thread.sleep(2000);

		// ✅ Click Edit icon for first item in dropdown
		WebElement jobedit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[@id='accordionExample']//ul[contains(@class,'e-list-parent')]/li[1]//span[contains(@class,'edit')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(jobedit)).click();
			testcase.log(Status.PASS, "Clicked edit icon for first view");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(jobedit).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked edit icon for first view using Actions");
		}

		Thread.sleep(2000);

		// ✅ Click outside
		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
			testcase.log(Status.INFO, "Clicked outside on View Name label");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.INFO, "Clicked outside on View Name label using Actions");
		}
		Thread.sleep(2000);

		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='childBasedOnmodule']")));

		Select select = new Select(selectDropdown);
		select.selectByIndex(4); // ✅ Appointment

		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected Sub View module option → " + selectedValue);

		testcase.log(Status.INFO, "Adding Appointment Sub View columns from Available Sub Columns");

		Thread.sleep(1500);

		// ✅ 1) Sub View Available Search field
		WebElement subViewSearch = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='availablecol'])[2]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(subViewSearch)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(subViewSearch).pause(Duration.ofMillis(200)).click().build().perform();
		}

		// -------------------------------
		// SUB VIEW (Appointment) - Add required columns
		// -------------------------------
		List<String> appointmentSubViewColumns = Arrays.asList("Start Date", "Start Time", "End Date", "End Time",
				"Appointment Type", "Is Confirmed", "Staff");

		for (String colName : appointmentSubViewColumns) {

			testcase.log(Status.INFO, "----Adding Appointment Sub View column → " + colName + " ----");

			Thread.sleep(300);

			// ✅ 2) Clear properly (CTRL+A + BACKSPACE)
			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(150);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Sub View search field");

			// ✅ 3) Type slowly
			for (char c : colName.toCharArray()) {
				subViewSearch.sendKeys(String.valueOf(c));
				Thread.sleep(120);
			}
			testcase.log(Status.INFO, "Entered Sub View search value → " + colName);

//			Thread.sleep(2000);
//
//			WebElement mainsubcolumns = wait.until(ExpectedConditions.visibilityOfElementLocated(By
//					.xpath("(//p[text()='Available Sub Columns']/following::ul[@id='droplist_drag_job_parent'])[1]")));
//			try {
//				actions.moveToElement(mainsubcolumns).pause(Duration.ofMillis(500)).perform();
//			} catch (Exception e) {
//				Thread.sleep(800);
//				actions.moveToElement(mainsubcolumns).pause(Duration.ofMillis(500)).perform();
//			}
//			testcase.log(Status.INFO, "Mouse hovered on Available Sub Columns section");

			Thread.sleep(1500);

			// ✅ 2) Locate exact matching item (NOT first item)
			By sourceItemBy = By.xpath("(//*[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
					+ "//li[@data-value='" + colName + "']");

			WebElement sourceItem = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceItemBy));

			// Hover the item
			actions.moveToElement(sourceItem).pause(Duration.ofMillis(300)).perform();
			testcase.log(Status.INFO, "Source column located for drag → " + colName);

			Thread.sleep(1000);

			WebElement parant = driver.findElement(By.xpath("(//*[@id='droplist_drag_job_parent'])[3]"));
//			WebElement child=driver.findElement(By.xpath("(//*[@id='droplist_drag_job_parent'])[4]"));
			WebElement Childtarget = driver.findElement(By.xpath("(//*[@id='droplist_drag_job_parent'])[4]/li"));

//			// ✅ 3) Locate Target (Selected Sub View Columns container)
//			By targetBy = By.xpath("(//*[@id='selectedcol'])[2]/following::ul[contains(@class,'e-list-parent')][1]");
//
//			WebElement targetArea = wait.until(ExpectedConditions.visibilityOfElementLocated(targetBy));

//			Thread.sleep(1500);
//			actions.moveToElement(sourceItem).pause(Duration.ofMillis(300)).perform();

			actions.clickAndHold(parant).moveToElement(sourceItem).release(Childtarget).build().perform();
			Thread.sleep(1000);

			testcase.log(Status.PASS, "Dragged column to SubView Selected Columns → " + colName);

//			// ✅ 4) Click FIRST matching item
//			By firstItemBy = By.xpath("(//*[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
//					+ "//li[contains(@class,'e-list-item')][1]");
//
//			WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));
//
//			String firstItemId = firstItem.getAttribute("id").trim();
//			String firstItemValue = firstItem.getAttribute("data-value").trim();
//
//			testcase.log(Status.INFO,
//					"First matching Appointment sub view item found → " + firstItemValue + " | ID → " + firstItemId);
//
//			Thread.sleep(1000);
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
//			} catch (Exception e) {
//				Thread.sleep(800);
//				actions.moveToElement(firstItem).pause(Duration.ofMillis(200)).click().build().perform();
//			}
//
//			testcase.log(Status.INFO, "Clicked first matching item in Appointment Sub View list");
//
//			Thread.sleep(500);
//
//			// ✅ 5) Click PLUS icon for FIRST item (Sub View)
//			By plusIconBy = By.xpath(
//					"//*[@id='" + firstItemId + "']//span[contains(@class,'fa-plus') and contains(@class,'subview')]");
//
//			WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusIconBy));
//
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
//				testcase.log(Status.PASS, "Clicked PLUS icon for Appointment Sub View → " + firstItemValue);
//			} catch (Exception e) {
//				Thread.sleep(1000);
//				actions.moveToElement(plusIcon).pause(Duration.ofMillis(200)).click().build().perform();
//				testcase.log(Status.PASS,
//						"Clicked PLUS icon using Actions for Appointment Sub View → " + firstItemValue);
//			}

			addedSubColumns.add(colName);
			testcase.log(Status.INFO, "Stored Appointment SubView Column in ArrayList -> " + colName);

			Thread.sleep(1200);

			// ✅ 6) Clear search again
			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(150);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(250);

			testcase.log(Status.INFO, "Cleared Sub View search field after adding → " + colName);
		}

		testcase.log(Status.PASS, "All Appointment Sub View required columns added successfully ✅");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.PASS, "Save button clicked successfully");

//		// ✅ Validate subview headers using jobRefNo + expand dropdown
//		testcase.log(Status.INFO, "Appointment SubView columns stored for validation -> " + addedSubColumns);
//		passJobRefNoandValidate(addedSubColumns);

	}

	public static void addviewForContact() throws InterruptedException, IOException {

		testcase = extents.createTest("Initiating creation of a new View and Sub View under Contact module");

		// ✅ Store columns for validation
		ArrayList<String> addedMainColumns = new ArrayList<>();
		// ArrayList<String> addedSubColumns = new ArrayList<>();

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
		wait.until(ExpectedConditions.visibilityOf(alljobspage.addview));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addview)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.addview).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the 'Add View' button successfully from the dropdown");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='addviewform']")));

		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.enterViewName));

		alljobspage.enterViewName.sendKeys("AutomationContact");
		testcase.log(Status.PASS, "Entered View Name → Automation Contact");

		Thread.sleep(1000);

		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.createseparateTab));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();

		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		}

		Thread.sleep(2000);
		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='basedOnModuleParent']")));
		Select select = new Select(selectDropdown);
		select.selectByIndex(2);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected first module option → " + selectedValue);

		testcase.log(Status.INFO, "----Adding required columns from Available Columns----");

		// Values you want to add
		List<String> requiredColumns = Arrays.asList("First Name", "Last Name", "Company Name", "Account Ref",
				"Account Type", "Organisation Name", "Source");

		By availableSearchBy = By.xpath("(//input[@id='availablecol'])[1]");
		By availableItemsBy = By
				.xpath("//input[@id='availablecol']/following::div[contains(@class,'search_columns')][1]"
						+ "//li[contains(@class,'e-list-item')]");

		for (String colName : requiredColumns) {

			testcase.log(Status.INFO, "Searching and adding column → " + colName);

			// --------------------------------------------------
			// 1️⃣ Click search field
			// --------------------------------------------------
			WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(availableSearchBy));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();
			} catch (Exception e) {
				actions.moveToElement(searchField).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			// --------------------------------------------------
			searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			searchField.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Available search field");

			for (char c : colName.toCharArray()) {
				searchField.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}

			testcase.log(Status.INFO, "Entered search text → " + colName);

			Thread.sleep(1200);

			List<WebElement> availableItems = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(availableItemsBy));

			if (availableItems.size() == 0) {
				testcase.log(Status.FAIL, "No matching list items shown for → " + colName);
				continue;
			}

			WebElement matchedItem = null;
			for (WebElement item : availableItems) {
				String dv = item.getAttribute("data-value");
				if (dv != null && dv.trim().equalsIgnoreCase(colName)) {
					matchedItem = item;
					break;
				}
			}

			if (matchedItem == null) {
				testcase.log(Status.FAIL, "Exact match not found in list for → " + colName);
				continue;
			}

			try {
				wait.until(ExpectedConditions.elementToBeClickable(matchedItem)).click();
			} catch (Exception e) {
				actions.moveToElement(matchedItem).pause(Duration.ofMillis(200)).click(matchedItem).build().perform();
			}

			testcase.log(Status.INFO, "Clicked list item → " + colName);

//			Thread.sleep(1000);
//
//			WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//*[@data-value='" + colName + "']//span[contains(@class,'fa-plus')]")));
//
//			
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
//				testcase.log(Status.PASS, "Clicked PLUS icon for → " + colName);
//			} catch (Exception e) {
//				Thread.sleep(1000);
//				actions.moveToElement(plusIcon).pause(Duration.ofMillis(300)).click(plusIcon).build().perform();
//				testcase.log(Status.PASS, "Clicked PLUS icon using Actions for → " + colName);
//			}

			boolean clicked = false;

			for (int i = 0; i < 4; i++) {

				try {
					// 🔁 Re-fetch item (important for dynamic DOM)
					WebElement item = wait.until(ExpectedConditions.presenceOfElementLocated(
							By.xpath("//li[contains(@class,'e-list-item') and @data-value='" + colName + "']")));

					// 🔁 Scroll into view
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);

					Thread.sleep(300);

					// 🔁 Click item to activate row
					try {
						wait.until(ExpectedConditions.elementToBeClickable(item)).click();
					} catch (Exception e) {
						actions.moveToElement(item).pause(Duration.ofMillis(200)).click().perform();
					}

					// 🔁 DOUBLE hover (important for your UI)
					actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();
					actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();

					// 🔥 Find PLUS INSIDE item (NOT global XPath)
					WebElement plusIcon = item.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));

					// ✅ Wait until visible properly
					if (plusIcon.isDisplayed() && plusIcon.getSize().height > 0) {

						try {
							plusIcon.click();
						} catch (Exception ex) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
						}

						testcase.log(Status.PASS, "Clicked PLUS icon → " + colName);
						clicked = true;
						break;
					}

				} catch (Exception e) {
					System.out.println("Retry PLUS click: " + (i + 1) + " for " + colName);
					Thread.sleep(800);

					// 🔥 Re-trigger search (VERY IMPORTANT FIX)
					searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
					searchField.sendKeys(Keys.DELETE);
					searchField.sendKeys(colName);
				}
			}

			if (!clicked) {
				testcase.log(Status.FAIL, "❌ Failed to click PLUS icon → " + colName);
				continue; // ❗ DO NOT break test
			}

			// ✅ STORE Main column for validation
			addedMainColumns.add(colName);

			Thread.sleep(1200);
		}
		testcase.log(Status.PASS, "All required Available Columns processed successfully");

		Thread.sleep(1200);

		alljobspage.mainAvailablesearch.click();
		alljobspage.mainAvailablesearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.mainAvailablesearch.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Final clear done for Available Columns search field");

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.subViewCheckbox)).click();
			testcase.log(Status.PASS, "Sub View checkbox clicked successfully");
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.subViewCheckbox).pause(Duration.ofMillis(300)).click().build().perform();
			testcase.log(Status.PASS, "Sub View checkbox clicked successfully using Actions");
		}

		Thread.sleep(2000);
		WebElement selectDropdown1 = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='childBasedOnmodule']")));
		Select select1 = new Select(selectDropdown1);
		select1.selectByIndex(1);
		String selectedValue1 = select1.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected first module option → " + selectedValue1);

		testcase.log(Status.INFO, "----Adding Sub View columns from Available Sub Columns----");

		// -------------------------------
		// SUB VIEW - Add required columns
		// -------------------------------
		List<String> subViewColumns = Arrays.asList("Account Type", "Account Ref", "Company Name", "First Name",
				"Last Name", "Job Ref No", "Job Status", "Order Status");

		for (String colName : subViewColumns) {

			testcase.log(Status.INFO, "----Adding Sub View column → " + colName + " ----");

			Thread.sleep(2000);
			// ✅ 1) Click Sub View Available Search field (2nd availablecol)
			WebElement subViewSearch = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@id='availablecol'])[2]")));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(subViewSearch)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(subViewSearch).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			// ✅ 2) Clear field properly (CTRL+A + BACKSPACE)
			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Sub View Available Sub Columns search field");

			// ✅ 3) Type slowly (character by character)
			for (char c : colName.toCharArray()) {
				subViewSearch.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}
			testcase.log(Status.INFO, "Entered Sub View search value → " + colName);

			Thread.sleep(1200);

			// ✅ 4) Click FIRST matching item from Sub View list (even if duplicates)
			By firstItemBy = By
					.xpath("(//input[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
							+ "//li[contains(@class,'e-list-item')][1]");

			WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));

//			String firstItemValue = firstItem.getAttribute("data-value");
//			testcase.log(Status.INFO, "First matching Sub View item found → " + firstItemValue);

			try {
				wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
				testcase.log(Status.INFO, "Clicked first item in Sub View list");
			} catch (Exception e) {
				Thread.sleep(500);
				actions.moveToElement(firstItem).pause(Duration.ofMillis(200)).click().build().perform();
				testcase.log(Status.INFO, "Clicked first item in Sub View list using Actions");
			}

//			Thread.sleep(2000);
//			String firstItemId = firstItem.getAttribute("id").trim();

			// ✅ Scroll into view
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", firstItem);

			// ✅ Retry logic for PLUS icon
			By plusIconBy = By.xpath(".//span[contains(@class,'fa-plus')]");

			for (int i = 0; i < 3; i++) {
				try {
					// 🔁 Re-hover every time (IMPORTANT)
					actions.moveToElement(firstItem).pause(Duration.ofMillis(300)).perform();

					// 🔁 Re-fetch PLUS icon (avoid stale/hidden)
					WebElement plusIcon = firstItem.findElement(plusIconBy);

					// ✅ Ensure visible (size > 0)
					if (plusIcon.isDisplayed() && plusIcon.getSize().height > 0) {

						// Try normal click
						try {
							plusIcon.click();
						} catch (Exception ex) {
							// Fallback JS click
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
						}

						System.out.println("PLUS icon clicked successfully");
						break;
					}

				} catch (Exception e) {
					System.out.println("Retrying PLUS click... attempt " + (i + 1));
					Thread.sleep(500);
				}
			}

			Thread.sleep(1000);

			// ✅ 6) Clear search again after adding (important)
			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(400);

			testcase.log(Status.INFO, "Cleared Sub View search field after adding → " + colName);
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.saveBtn).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// -------------------------------
		// ✅ VALIDATIONS
		// -------------------------------
		testcase.log(Status.INFO, "MAIN view columns stored for validation -> " + addedMainColumns);
		validateAddedColumnsInGrid(addedMainColumns);

		// testcase.log(Status.INFO, "SUB view columns stored for validation -> " +
		// addedSubColumns);
		// passJobRefNoandValidate(addedSubColumns);

	}

	public static void editContactProduct() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---Editing contact for adding Product as sub view---");

		// ✅ Store subview columns for validation
		ArrayList<String> addedSubColumns = new ArrayList<>();

		Thread.sleep(2000);

		// ✅ Open View Dropdown
		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
			testcase.log(Status.PASS, "Clicked dropdown view");
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(alljobspage.dropdownView).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked dropdown view using Actions");
		}

		Thread.sleep(2000);

		WebElement edit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[@id='accordionExample']//ul[contains(@class,'e-list-parent')]/li[1]//span[contains(@class,'edit')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(edit)).click();
			testcase.log(Status.PASS, "Clicked edit icon for first view");
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(edit).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked edit icon for first view using Actions");
		}

		Thread.sleep(2000);

		// ✅ Click outside (to avoid overlay issues)
		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
			testcase.log(Status.INFO, "Clicked outside on View Name label");
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.INFO, "Clicked outside on View Name label using Actions");
		}

		Thread.sleep(2000);
		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='childBasedOnmodule']")));
		Select select = new Select(selectDropdown);
		select.selectByIndex(2);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected Sub View module option → " + selectedValue);

		testcase.log(Status.INFO, "Adding Product Sub View columns from Available Sub Columns");

		Thread.sleep(1500);
		List<String> productSubColumns = Arrays.asList("Product Name", "Product Code", "Product Status",
				"Product Category", "Product Description", "Product details");

		for (String colName : productSubColumns) {

			testcase.log(Status.INFO, "Searching and adding Sub View column → " + colName);

			WebElement subViewSearch = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='availablecol'])[2]")));

			Thread.sleep(1000);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(subViewSearch)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(subViewSearch).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);
			testcase.log(Status.INFO, "Cleared Sub View search field");

			for (char c : colName.toCharArray()) {
				subViewSearch.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}

			testcase.log(Status.INFO, "Entered value in Sub View search → " + colName);
			Thread.sleep(1200);

			By firstItemBy = By
					.xpath("(//input[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
							+ "//li[contains(@class,'e-list-item')][1]");

			WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));

			// String firstItemId = firstItem.getAttribute("id").trim();
			String firstItemValue = firstItem.getAttribute("data-value").trim();

//			testcase.log(Status.INFO,
//					"First item found after search → " + firstItemValue + " (ID=" + firstItemId + ")");

//			Thread.sleep(1000);
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
//			} catch (Exception e) {
//				Thread.sleep(1000);
//				actions.moveToElement(firstItem).pause(Duration.ofMillis(200)).click().build().perform();
//			}

			By plusIconBy = By.xpath(".//span[contains(@class,'fa-plus')]");

			boolean clicked = false;

			for (int i = 0; i < 3; i++) {
				try {
					// 🔁 Re-fetch first item (avoid stale)
					WebElement item = wait.until(ExpectedConditions.elementToBeClickable(firstItemBy));

					// 🔁 Scroll into view
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);

					// 🔁 Click item (activate row)
					try {
						item.click();
					} catch (Exception e) {
						actions.moveToElement(item).pause(Duration.ofMillis(200)).click().perform();
					}

					// 🔁 Hover to reveal PLUS icon
					actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();

					// 🔁 Find PLUS icon inside item
					WebElement plusIcon = item.findElement(plusIconBy);

					// ✅ Ensure visible (fixes "no size and location")
					if (plusIcon.isDisplayed() && plusIcon.getSize().height > 0) {

						try {
							plusIcon.click();
						} catch (Exception ex) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
						}

						testcase.log(Status.PASS, "Clicked PLUS icon → " + firstItemValue);
						clicked = true;
						break;
					}

				} catch (Exception e) {
					System.out.println("Retry PLUS click attempt: " + (i + 1));
					Thread.sleep(500);
				}
			}

			if (!clicked) {
				testcase.log(Status.FAIL, "Unable to click plus icon" + firstItemValue);

			}

			// ✅ Store expected column for validation
			addedSubColumns.add(colName);
			testcase.log(Status.INFO, "Stored SubView Column in ArrayList → " + colName);

			Thread.sleep(1200);

			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Sub View search after adding → " + firstItemValue);
		}

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.INFO, "Save button clicked successfully");

		// ✅ VALIDATE ONLY SubView headers
		testcase.log(Status.INFO, "Product SubView columns stored for validation -> " + addedSubColumns);
		passAccountRefNo(addedSubColumns);

	}

	public static void editContactTask() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---Editing automation contact for adding Task as sub view---");

		// ✅ Store added subview columns for validation
		ArrayList<String> addedSubColumns = new ArrayList<>();

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
			testcase.log(Status.PASS, "Clicked dropdown view");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dropdownView).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked dropdown view using Actions");
		}

		Thread.sleep(2000);

		WebElement edit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[@id='accordionExample']//ul[contains(@class,'e-list-parent')]/li[1]//span[contains(@class,'edit')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(edit)).click();
			testcase.log(Status.PASS, "Clicked edit icon for first view");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(edit).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked edit icon for first view using Actions");
		}

		Thread.sleep(2000);

		// ✅ Click outside (to avoid overlay issues)
		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
			testcase.log(Status.INFO, "Clicked outside on View Name label");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.INFO, "Clicked outside on View Name label using Actions");
		}
		Thread.sleep(2000);

		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='childBasedOnmodule']")));

		Select select = new Select(selectDropdown);
		select.selectByIndex(3);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected Sub View module option → " + selectedValue);

		testcase.log(Status.INFO, "Adding Task Sub View columns from Available Sub Columns");

		List<String> taskSubViewColumns = Arrays.asList("Task Date", "Description", "Task Created By", "Task Priority",
				"Mark as Completed", "Staff");

		for (String colName : taskSubViewColumns) {

			testcase.log(Status.INFO, "----Adding Task Sub View column → " + colName + " ----");

			Thread.sleep(1500);

			WebElement subViewSearch = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='availablecol'])[2]")));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(subViewSearch)).click();
			} catch (Exception e) {
				Thread.sleep(800);
				actions.moveToElement(subViewSearch).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(150);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Sub View search field");

			for (char c : colName.toCharArray()) {
				subViewSearch.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}
			testcase.log(Status.INFO, "Entered Sub View search value → " + colName);

			Thread.sleep(1500);

			By firstItemBy = By.xpath("(//*[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
					+ "//li[contains(@class,'e-list-item')][1]");

			WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));

			String firstItemId = firstItem.getAttribute("id").trim();
			String firstItemValue = firstItem.getAttribute("data-value").trim();

			testcase.log(Status.INFO,
					"First matching Task sub view item found → " + firstItemValue + " | ID → " + firstItemId);

			try {
				wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
			} catch (Exception e) {
				Thread.sleep(800);
				actions.moveToElement(firstItem).pause(Duration.ofMillis(200)).click().build().perform();
			}

			testcase.log(Status.INFO, "Clicked first matching item in Task Sub View list");

			Thread.sleep(500);

			By plusIconBy = By.xpath(
					"//*[@id='" + firstItemId + "']//span[contains(@class,'fa-plus') and contains(@class,'subview')]");

			WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusIconBy));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
				testcase.log(Status.PASS, "Clicked PLUS icon for Task Sub View → " + firstItemValue);
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(plusIcon).pause(Duration.ofMillis(200)).click().build().perform();
				testcase.log(Status.PASS, "Clicked PLUS icon using Actions for Task Sub View → " + firstItemValue);
			}

			// ✅ Store for validation
			addedSubColumns.add(colName);

			Thread.sleep(1200);

			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(150);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(250);

			testcase.log(Status.INFO, "Cleared Sub View search field after adding → " + colName);
		}

		testcase.log(Status.PASS, "All Task Sub View required columns added successfully ✅");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.INFO, "Save button clicked successfully");

		// ✅ Validate subview headers using Account Ref filter
		testcase.log(Status.INFO, "Task SubView columns stored for validation -> " + addedSubColumns);
		passAccountRefNo(addedSubColumns);

	}

	public static void editContactAppointment() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "---Editing automation contact for adding Appointment as sub view---");

		// ✅ Store added subview columns for validation
		ArrayList<String> addedSubColumns = new ArrayList<>();

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
			testcase.log(Status.PASS, "Clicked dropdown view");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dropdownView).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked dropdown view using Actions");
		}

		Thread.sleep(2000);

		WebElement edit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[@id='accordionExample']//ul[contains(@class,'e-list-parent')]/li[1]//span[contains(@class,'edit')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(edit)).click();
			testcase.log(Status.PASS, "Clicked edit icon for first view");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(edit).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked edit icon for first view using Actions");
		}

		Thread.sleep(2000);

		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
			testcase.log(Status.INFO, "Clicked outside on View Name label");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.INFO, "Clicked outside on View Name label using Actions");
		}
		Thread.sleep(2000);

		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='childBasedOnmodule']")));

		Select select = new Select(selectDropdown);
		select.selectByIndex(4);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected Sub View module option → " + selectedValue);

		testcase.log(Status.INFO, "Adding Appointment Sub View columns from Available Sub Columns");

		List<String> appointmentSubViewColumns = Arrays.asList("Start Date", "Start Time", "End Date", "End Time",
				"Appointment Type", "is Confirmed", "Staff");

		for (String colName : appointmentSubViewColumns) {

			testcase.log(Status.INFO, "----Adding Appointment Sub View column → " + colName + " ----");

			Thread.sleep(1500);

			// ✅ 1) Sub View Available Search field (2nd availablecol)
			WebElement subViewSearch = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='availablecol'])[2]")));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(subViewSearch)).click();
			} catch (Exception e) {
				Thread.sleep(800);
				actions.moveToElement(subViewSearch).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(150);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Sub View search field");

			for (char c : colName.toCharArray()) {
				subViewSearch.sendKeys(String.valueOf(c));
				Thread.sleep(120);
			}
			testcase.log(Status.INFO, "Entered Sub View search value → " + colName);

			Thread.sleep(1500);

			By firstItemBy = By.xpath("(//*[@id='availablecol'])[2]/following::ul[contains(@class,'e-list-parent')][1]"
					+ "//li[contains(@class,'e-list-item')][1]");

			WebElement firstItem = wait.until(ExpectedConditions.visibilityOfElementLocated(firstItemBy));

			String firstItemId = firstItem.getAttribute("id").trim();
			String firstItemValue = firstItem.getAttribute("data-value").trim();

			testcase.log(Status.INFO,
					"First matching Appointment sub view item found → " + firstItemValue + " | ID → " + firstItemId);

			Thread.sleep(1000);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(firstItem)).click();
			} catch (Exception e) {
				Thread.sleep(800);
				actions.moveToElement(firstItem).pause(Duration.ofMillis(200)).click().build().perform();
			}

			testcase.log(Status.INFO, "Clicked first matching item in Appointment Sub View list");

			Thread.sleep(2000);

//			By plusIconBy = By.xpath("//li[@data-value='" + firstItemValue
//					+ "']//span[contains(@class,'fa-plus') and contains(@class,'subview')]");
//
//			WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusIconBy));
//
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
//				testcase.log(Status.PASS, "Clicked PLUS icon for Appointment Sub View → " + firstItemValue);
//			} catch (Exception e) {
//				Thread.sleep(1000);
//				actions.moveToElement(plusIcon).pause(Duration.ofMillis(200)).click().build().perform();
//				testcase.log(Status.PASS,
//						"Clicked PLUS icon using Actions for Appointment Sub View → " + firstItemValue);
//			}

			boolean clicked = false;

			for (int i = 0; i < 3; i++) {

				try {
					// 🔁 Re-fetch item every time (VERY IMPORTANT)
					WebElement item = wait.until(ExpectedConditions
							.elementToBeClickable(By.xpath("//li[@data-value='" + firstItemValue + "']")));

					// 🔁 Scroll into view
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);

					// 🔁 Click item (activate row)
					try {
						item.click();
					} catch (Exception e) {
						actions.moveToElement(item).pause(Duration.ofMillis(200)).click().perform();
					}

					// 🔁 Hover to reveal PLUS icon
					actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();

					// 🔥 IMPORTANT → find PLUS INSIDE item
					WebElement plusIcon = item.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));

					// ✅ Ensure visible
					if (plusIcon.isDisplayed() && plusIcon.getSize().height > 0) {

						try {
							plusIcon.click();
						} catch (Exception ex) {
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
						}

						testcase.log(Status.PASS, "Clicked PLUS icon → " + firstItemValue);
						clicked = true;
						break;
					}

				} catch (Exception e) {
					System.out.println("Retry PLUS click: " + (i + 1) + " for " + firstItemValue);
					Thread.sleep(500);
				}
			}

			if (!clicked) {
				testcase.log(Status.FAIL, "❌ Failed to click PLUS icon → " + firstItemValue);
			}

			// ✅ Store for validation
			addedSubColumns.add(colName);

			Thread.sleep(1200);

			subViewSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(150);
			subViewSearch.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(250);

			testcase.log(Status.INFO, "Cleared Sub View search field after adding → " + colName);
		}

		testcase.log(Status.PASS, "All Appointment Sub View required columns added successfully ✅");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.INFO, "Save button clicked successfully");

		// ✅ Validate subview headers using Account Ref filter
		testcase.log(Status.INFO, "Appointment SubView columns stored for validation -> " + addedSubColumns);
		passAccountRefNo(addedSubColumns);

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

	public static void addMainViewProduct() throws InterruptedException {

		testcase = extents.createTest("Initiating creation of a new View and Sub View under product module");

		// ✅ Store added main columns for validation
		ArrayList<String> addedMainColumns = new ArrayList<>();

		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dropdownView).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the View dropdown on the All Jobs page");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.addview));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addview)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.addview).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the 'Add View' button successfully from the dropdown");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='addviewform']")));

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.enterViewName));

		alljobspage.enterViewName.sendKeys("AutomationMainViewProduct");
		testcase.log(Status.PASS, "Entered View Name → Automation Product");

		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickoutsideInViews));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickoutsideInViews)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.clickoutsideInViews).pause(Duration.ofMillis(500)).click().build()
					.perform();
		}

		wait.until(ExpectedConditions.visibilityOf(alljobspage.createseparateTab));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		}

		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='basedOnModuleParent']")));
		Select select = new Select(selectDropdown);
		select.selectByIndex(3);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected first module option → " + selectedValue);

		testcase.log(Status.INFO, "----Adding required columns from Available Columns----");

		// Values you want to add
		List<String> requiredColumns = Arrays.asList("Product Name", "Product Code", "Product Category", "Gross Price",
				"Cost Price", "Product Due Date", "Product Description");

		By availableSearchBy = By.xpath("(//input[@id='availablecol'])[1]");
		By availableItemsBy = By
				.xpath("//input[@id='availablecol']/following::div[contains(@class,'search_columns')][1]"
						+ "//li[contains(@class,'e-list-item')]");

		for (String colName : requiredColumns) {

			testcase.log(Status.INFO, "Searching and adding column → " + colName);

			// 1️⃣ Click search field
			Thread.sleep(1000);
			WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(availableSearchBy));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();
			} catch (Exception e) {
				Thread.sleep(800);
				actions.moveToElement(searchField).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(300);

			// 2️⃣ Clear search field
			searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(200);
			searchField.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(300);

			testcase.log(Status.INFO, "Cleared Available search field");

			// 3️⃣ Type column name slowly
			for (char c : colName.toCharArray()) {
				searchField.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}

			testcase.log(Status.INFO, "Entered search text → " + colName);

			// Hover below search field to trigger dropdown rendering
			WebElement hoverArea = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//input[@id='availablecol'])[1]/following::div[contains(@class,'search_columns')][1]")));

			actions.moveToElement(hoverArea).pause(Duration.ofMillis(300)).perform();

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@data-value='" + colName + "']")));

			By itemBy = By.xpath("//li[contains(@class,'e-list-item') and @data-value='" + colName + "']");
			By plusIconBy = By.xpath(".//span[contains(@class,'fa-plus')]");

////			boolean clicked = false;
////
////			for (int i = 0; i < 4; i++) {
////
////			    try {
////			        // 🔁 Re-fetch item every time (VERY IMPORTANT)
////			        WebElement item = wait.until(ExpectedConditions.presenceOfElementLocated(itemBy));
////
////			        // Scroll into view
////			        ((JavascriptExecutor) driver).executeScript(
////			                "arguments[0].scrollIntoView({block:'center'});", item);
////
////			        Thread.sleep(300);
////
////			        
////			        try {
////			            wait.until(ExpectedConditions.elementToBeClickable(item)).click();
////			        } catch (Exception e) {
////			            actions.moveToElement(item).pause(Duration.ofMillis(200)).click().perform();
////			        }
////
////			        // 🔁 DOUBLE hover (fix for dynamic UI like yours)
////			        actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();
////			        actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();
////
////			        // 🔁 Wait for PLUS icon INSIDE item
////			        WebElement plusIcon = wait.until(driver -> {
////			            try {
////			                WebElement el = item.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));
////			                return (el.isDisplayed() && el.getSize().height > 0) ? el : null;
////			            } catch (Exception ex) {
////			                return null;
////			            }
////			        });
////
////			        // 🔁 Scroll again (sometimes needed)
////			        ((JavascriptExecutor) driver).executeScript(
////			                "arguments[0].scrollIntoView({block:'center'});", plusIcon);
////
////			        // 🔁 Click PLUS
////			        try {
////			            plusIcon.click();
////			        } catch (Exception ex) {
////			            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
////			        }
////
////			        testcase.log(Status.PASS, "Clicked PLUS icon → " + colName);
////			        clicked = true;
////			        break;
////
////			    } catch (Exception e) {
////			        System.out.println("Retry PLUS click: " + (i + 1) + " for " + colName);
////			        Thread.sleep(800);
////
////			        // 🔥 EXTRA: re-trigger search again (CRITICAL FIX)
////			        searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
////			        searchField.sendKeys(Keys.DELETE);
////			        searchField.sendKeys(colName);
////			    }
////			}
////
////			if (!clicked) {
////			    testcase.log(Status.FAIL, "❌ Failed after retries → " + colName);
////                 continue;
////			}
///

			boolean clicked = false;

			for (int i = 0; i < 4; i++) {

				try {
					// 🔁 Get item INSIDE correct container (important)
					WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
							"(//input[@id='availablecol'])[1]/following::div[contains(@class,'search_columns')][1]"
									+ "//li[contains(@class,'e-list-item') and @data-value='" + colName + "']")));

					// 🔁 Hover item (MANDATORY for PLUS visibility)
					actions.moveToElement(item).pause(Duration.ofMillis(400)).perform();

					Thread.sleep(300);

					// 🔥 Wait for PLUS icon inside same item
					WebElement plusIcon = wait.until(driver -> {
						try {
							WebElement el = item.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));
							return el.isDisplayed() ? el : null;
						} catch (Exception ex) {
							return null;
						}
					});

					// 🔥 Click PARENT element (IMPORTANT FIX)
					WebElement clickable = plusIcon.findElement(By.xpath("./parent::*"));

					try {
						wait.until(ExpectedConditions.elementToBeClickable(clickable)).click();
					} catch (Exception e) {
						actions.moveToElement(clickable).pause(Duration.ofMillis(200)).click().perform();
					}

					testcase.log(Status.PASS, "Clicked PLUS icon → " + colName);

					clicked = true;
					break;

				} catch (Exception e) {

					System.out.println("Retry PLUS click: " + (i + 1) + " for " + colName);
					Thread.sleep(800);

					// 🔁 Re-trigger search (VERY IMPORTANT for your UI)
					searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
					searchField.sendKeys(Keys.DELETE);
					searchField.sendKeys(colName);
				}
			}

			// ❌ If still not clicked
			if (!clicked) {
				testcase.log(Status.FAIL, "❌ Failed to click PLUS icon → " + colName);
				continue;
			}

			// store column for validation
			addedMainColumns.add(colName);

			Thread.sleep(1200);
		}

		testcase.log(Status.PASS, "All required Available Columns processed successfully");

		alljobspage.mainAvailablesearch.click();
		alljobspage.mainAvailablesearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.mainAvailablesearch.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Final clear done for Available Columns search field");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.INFO, "Save button clicked successfully");

		// ✅ VALIDATE ONLY MAIN VIEW HEADERS
		validateAddedColumnsInGrid(addedMainColumns);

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

	}

	public static void addMainViewTask() throws InterruptedException {

		testcase = extents.createTest("Initiating creation of a new View and Sub View under Task module");

		// ✅ Store added main columns for validation
		ArrayList<String> addedMainColumns = new ArrayList<>();

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.dropdownView));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.dropdownView)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(alljobspage.dropdownView).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the View dropdown on the All Jobs page");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.addview));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addview)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.addview).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the 'Add View' button successfully from the dropdown");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='addviewform']")));

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.enterViewName));

		alljobspage.enterViewName.sendKeys("AutomationMainViewTask");
		testcase.log(Status.PASS, "Entered View Name → Automation Task");

		Thread.sleep(1000);

		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.createseparateTab));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		}

		Thread.sleep(2000);
		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='basedOnModuleParent']")));
		Select select = new Select(selectDropdown);
		select.selectByIndex(4);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected first module option → " + selectedValue);

		testcase.log(Status.INFO, "----Adding required columns from Available Columns----");

		// Values you want to add
		List<String> requiredColumns = Arrays.asList("Task Date", "Task Created By", "Task Priority", "Staff",
				"Job Ref No", "Description");

		By availableSearchBy = By.xpath("(//input[@id='availablecol'])[1]");
		By availableItemsBy = By
				.xpath("//input[@id='availablecol']/following::div[contains(@class,'search_columns')][1]"
						+ "//li[contains(@class,'e-list-item')]");

		for (String colName : requiredColumns) {

			testcase.log(Status.INFO, "Searching and adding column → " + colName);

			Thread.sleep(1500);
			WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(availableSearchBy));
			wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();

			searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			searchField.sendKeys(Keys.DELETE);

			testcase.log(Status.INFO, "Cleared Available search field");

			for (char c : colName.toCharArray()) {
				searchField.sendKeys(String.valueOf(c));
				Thread.sleep(60);
			}

			testcase.log(Status.INFO, "Entered search text → " + colName);

			Thread.sleep(1200);

			List<WebElement> availableItems = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(availableItemsBy));

			if (availableItems.size() == 0) {
				testcase.log(Status.FAIL, "No matching list items shown for → " + colName);
				continue;
			}

			WebElement matchedItem = null;
			for (WebElement item : availableItems) {
				String dv = item.getAttribute("data-value");
				if (dv != null && dv.trim().equalsIgnoreCase(colName)) {
					matchedItem = item;
					break;
				}
			}

			if (matchedItem == null) {
				testcase.log(Status.FAIL, "Exact match not found in list for → " + colName);
				continue;
			}

			Thread.sleep(1000);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(matchedItem)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(matchedItem).pause(Duration.ofMillis(200)).click(matchedItem).build().perform();
			}

			testcase.log(Status.INFO, "Clicked list item → " + colName);

			Thread.sleep(500);

			By plusIconBy = By.xpath("//*[@data-value='" + colName + "']//span[contains(@class,'fa-plus')]");

			WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusIconBy));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
				testcase.log(Status.PASS, "Clicked PLUS icon for → " + colName);
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(plusIcon).pause(Duration.ofMillis(300)).click(plusIcon).build().perform();
				testcase.log(Status.PASS, "Clicked PLUS icon using Actions for → " + colName);
			}

			// ✅ STORE for validation
			addedMainColumns.add(colName);

			Thread.sleep(1200);
		}
		testcase.log(Status.PASS, "All required Available Columns processed successfully");

		alljobspage.mainAvailablesearch.click();
		alljobspage.mainAvailablesearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.mainAvailablesearch.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Final clear done for Available Columns search field");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.INFO, "Save button clicked successfully");

		// ✅ Validate MAIN VIEW columns only
		validateAddedColumnsInGrid(addedMainColumns);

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
			actions.moveToElement(alljobspage.deletebutton).pause(Duration.ofMillis(500)).click().build().perform();
		}

		wait.until(ExpectedConditions.visibilityOf(alljobspage.deletepopup));

		Thread.sleep(1500);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickdelOKbutton));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickdelOKbutton)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.clickdelOKbutton).click().build().perform();
		}

	}

	public static void addMainViewAppointment() throws InterruptedException {

		testcase = extents.createTest("Initiating creation of a new View and Sub View under Appointment module");

		// ✅ Store added main columns for validation
		ArrayList<String> addedMainColumns = new ArrayList<>();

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
		wait.until(ExpectedConditions.visibilityOf(alljobspage.addview));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addview)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.addview).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the 'Add View' button successfully from the dropdown");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='addviewform']")));

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.enterViewName));

		alljobspage.enterViewName.sendKeys("AutomationViewAppointment");
		testcase.log(Status.PASS, "Entered View Name → Automation Appointment");

		Thread.sleep(1000);

		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.createseparateTab));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		}

		Thread.sleep(2000);
		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='basedOnModuleParent']")));
		Select select = new Select(selectDropdown);
		select.selectByIndex(5);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected first module option → " + selectedValue);

		testcase.log(Status.INFO, "----Adding required columns from Available Columns----");

		// Values you want to add
		List<String> requiredColumns = Arrays.asList("Start Date", "Start Time", "End Date", "End Time",
				"Appointment Type", "Staff", "Description", "Appointment Status", "Job Ref No");

		By availableSearchBy = By.xpath("(//input[@id='availablecol'])[1]");
		By availableItemsBy = By
				.xpath("//input[@id='availablecol']/following::div[contains(@class,'search_columns')][1]"
						+ "//li[contains(@class,'e-list-item')]");

		for (String colName : requiredColumns) {

			testcase.log(Status.INFO, "Searching and adding column → " + colName);

			Thread.sleep(1500);
			WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(availableSearchBy));
			wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();

			searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			searchField.sendKeys(Keys.DELETE);
			testcase.log(Status.INFO, "Cleared Available search field");

			for (char c : colName.toCharArray()) {
				searchField.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}

			testcase.log(Status.INFO, "Entered search text → " + colName);

			Thread.sleep(1000);

			List<WebElement> availableItems = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(availableItemsBy));

			if (availableItems.size() == 0) {
				testcase.log(Status.FAIL, "No matching list items shown for → " + colName);
				continue;
			}

			WebElement matchedItem = null;
			for (WebElement item : availableItems) {
				String dv = item.getAttribute("data-value");
				if (dv != null && dv.trim().equalsIgnoreCase(colName)) {
					matchedItem = item;
					break;
				}
			}

			if (matchedItem == null) {
				testcase.log(Status.FAIL, "Exact match not found in list for → " + colName);
				continue;
			}

			// ✅ Hover first (VERY IMPORTANT for PLUS icon visibility)
			actions.moveToElement(matchedItem).pause(Duration.ofMillis(300)).perform();

			// ✅ Retry logic for PLUS click
			boolean plusClicked = false;

			for (int retry = 0; retry < 3; retry++) {

				try {
					// 🔥 IMPORTANT: find PLUS icon INSIDE matchedItem (not global)
					WebElement plusIcon = matchedItem.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));

					// Scroll into view
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
							plusIcon);

					wait.until(ExpectedConditions.visibilityOf(plusIcon));
					wait.until(ExpectedConditions.elementToBeClickable(plusIcon));

					try {
						plusIcon.click();
					} catch (Exception e) {
						// JS fallback
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
					}

					testcase.log(Status.PASS, "Clicked PLUS icon for → " + colName);
					plusClicked = true;
					break;

				} catch (Exception e) {
					System.out.println("Retry PLUS click for " + colName + " attempt: " + (retry + 1));
					Thread.sleep(800);
				}
			}

			// ❌ If still not clicked
			if (!plusClicked) {
				testcase.log(Status.FAIL, "❌ Unable to click PLUS icon for → " + colName);
			}

//			Thread.sleep(800);
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(matchedItem)).click();
//			} catch (Exception e) {
//				Thread.sleep(1000);
//				actions.moveToElement(matchedItem).pause(Duration.ofMillis(200)).click(matchedItem).build().perform();
//			}
//
//			testcase.log(Status.INFO, "Clicked list item → " + colName);
//
//			Thread.sleep(500);
//
//			By plusIconBy = By.xpath("//*[@data-value='" + colName + "']//span[contains(@class,'fa-plus')]");
//
//			WebElement plusIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(plusIconBy));
//
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
//				testcase.log(Status.PASS, "Clicked PLUS icon for → " + colName);
//			} catch (Exception e) {
//				Thread.sleep(500);
//				actions.moveToElement(plusIcon).pause(Duration.ofMillis(300)).click(plusIcon).build().perform();
//				testcase.log(Status.PASS, "Clicked PLUS icon using Actions for → " + colName);
//			}

			// ✅ Store for validation
			addedMainColumns.add(colName);

			Thread.sleep(1000);
		}
		testcase.log(Status.PASS, "All required Available Columns processed successfully");

		alljobspage.mainAvailablesearch.click();
		alljobspage.mainAvailablesearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.mainAvailablesearch.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Final clear done for Available Columns search field");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.INFO, "Save button clicked successfully");

		// ✅ Validate main view columns only
		validateAddedColumnsInGrid(addedMainColumns);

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
			actions.moveToElement(alljobspage.deletebutton).pause(Duration.ofMillis(500)).click().build().perform();
		}

		wait.until(ExpectedConditions.visibilityOf(alljobspage.deletepopup));

		Thread.sleep(1500);

		wait.until(ExpectedConditions.visibilityOf(alljobspage.clickdelOKbutton));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.clickdelOKbutton)).click();
		} catch (Exception e) {
			actions.moveToElement(alljobspage.clickdelOKbutton).click().build().perform();
		}

	}

	public static void addViewInvoice() throws InterruptedException {

		testcase = extents.createTest("Initiating creation of a new View and Sub View for Invoice module");

		// ✅ Store added main columns for validation
		ArrayList<String> addedMainColumns = new ArrayList<>();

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
		wait.until(ExpectedConditions.visibilityOf(alljobspage.addview));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.addview)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(alljobspage.addview).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked the 'Add View' button successfully from the dropdown");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='addviewform']")));

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.enterViewName));

		alljobspage.enterViewName.sendKeys("AutomationMainViewInvoice");
		testcase.log(Status.PASS, "Entered View Name → Automation Product");

		Thread.sleep(1000);

		WebElement clickOutside = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//label[contains(normalize-space(),'View Name')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.createseparateTab));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.createseparateTab)).click();
		}

		Thread.sleep(2000);
		WebElement selectDropdown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//select[@formcontrolname='basedOnModuleParent']")));
		Select select = new Select(selectDropdown);
		select.selectByIndex(6);
		String selectedValue = select.getFirstSelectedOption().getText().trim();
		testcase.log(Status.PASS, "Selected first module option → " + selectedValue);

		testcase.log(Status.INFO, "----Adding required columns from Available Columns----");

		// Values you want to add
		List<String> requiredColumns = Arrays.asList("Invoice Amount", "Paid Amount", "Payment Status",
				"Payment Due Date", "Job Ref No", "Job Status", "Invoice No");

		By availableSearchBy = By.xpath("(//input[@id='availablecol'])[1]");
		By availableItemsBy = By
				.xpath("//input[@id='availablecol']/following::div[contains(@class,'search_columns')][1]"
						+ "//li[contains(@class,'e-list-item')]");

		for (String colName : requiredColumns) {

			testcase.log(Status.INFO, "Searching and adding column → " + colName);

			Thread.sleep(1500);
			WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(availableSearchBy));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(searchField)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(searchField).pause(Duration.ofMillis(200)).click().build().perform();
			}

			Thread.sleep(1000);

			searchField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			Thread.sleep(800);
			searchField.sendKeys(Keys.BACK_SPACE);
			Thread.sleep(800);

			testcase.log(Status.INFO, "Cleared Available search field");

			for (char c : colName.toCharArray()) {
				searchField.sendKeys(String.valueOf(c));
				Thread.sleep(50);
			}

			testcase.log(Status.INFO, "Entered search text → " + colName);

			Thread.sleep(1200);

			List<WebElement> availableItems = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(availableItemsBy));

			if (availableItems.size() == 0) {
				testcase.log(Status.FAIL, "No matching list items shown for → " + colName);
				continue;
			}

			WebElement matchedItem = null;
			for (WebElement item : availableItems) {
				String dv = item.getAttribute("data-value");
				if (dv != null && dv.trim().equalsIgnoreCase(colName)) {
					matchedItem = item;
					break;
				}
			}

			if (matchedItem == null) {
				testcase.log(Status.FAIL, "Exact match not found in list for → " + colName);
				continue;
			}

			Thread.sleep(1000);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(matchedItem)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(matchedItem).pause(Duration.ofMillis(200)).click(matchedItem).build().perform();
			}

			testcase.log(Status.INFO, "Clicked list item → " + colName);

			boolean clicked = false;

			for (int i = 0; i < 3; i++) {
				try {
					// ✅ Re-fetch item (important)
					WebElement item = wait.until(ExpectedConditions.presenceOfElementLocated(
							By.xpath("(//*[@id='availablecol'])[1]/following::ul[contains(@class,'e-list-parent')][1]"
									+ "//li[@data-value='" + colName + "']")));

					// scroll into view
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", item);

					// ✅ Hover (MANDATORY)
					actions.moveToElement(item).pause(Duration.ofMillis(300)).perform();

					// ✅ Find PLUS relative to item
					WebElement plusIcon = item.findElement(By.xpath(".//span[contains(@class,'fa-plus')]"));

					// wait until visible (height > 0)
					wait.until(d -> plusIcon.isDisplayed() && plusIcon.getSize().height > 0);

					try {
						plusIcon.click();
					} catch (Exception ex) {
						((JavascriptExecutor) driver).executeScript("arguments[0].click();", plusIcon);
					}

					testcase.log(Status.PASS, "Clicked PLUS icon → " + colName);

					clicked = true;
					break;

				} catch (Exception e) {
					System.out.println("Retry PLUS → " + colName + " attempt " + (i + 1));
					Thread.sleep(500);
				}
			}

			if (!clicked) {
				testcase.log(Status.FAIL, "❌ Unable to click PLUS icon → " + colName);
			}

			// ✅ Store for validation
			addedMainColumns.add(colName);

			Thread.sleep(1200);
		}

		testcase.log(Status.PASS, "All required Available Columns processed successfully");

		alljobspage.mainAvailablesearch.click();
		alljobspage.mainAvailablesearch.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		alljobspage.mainAvailablesearch.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Final clear done for Available Columns search field");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(alljobspage.saveBtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(alljobspage.saveBtn)).click();
		}
		testcase.log(Status.INFO, "Save button clicked successfully");

		// ✅ Validate main view columns only
		validateAddedColumnsInGrid(addedMainColumns);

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

	}

	public static void views(ITestContext context) throws Throwable {

//		ArrayList<String> selectedSubColNames = editView();
//		validateAddedColumnsInGrid(selectedColNames);
//		passJobRefNoandValidate(selectedSubColNames);

//		addViewForJob();
//		editViewJobProduct();
//		editviewJobTask();
//		editviewJobAppointment();
		AllJobs.addCustomer();
		AllJobs.copyCustomerandProduct();
		AllJobs.captureAndStoreJobRefNo();
		AllJobs.viewJobs();
		AllJobs.copyProduct();
		AllJobs.addTask();
//		AllJobs.addEvent();
		AllJobs.createJob(context);
		AllJobs.searchFor();
		AllJobs.searchFields();
		AllJobs.resetColumnSize();
		AllJobs.manageColumns();

	}

}
