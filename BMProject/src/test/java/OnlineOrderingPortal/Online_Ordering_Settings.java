package OnlineOrderingPortal;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.stream.Collectors;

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

public class Online_Ordering_Settings extends login_the_page {

	static Online_Ordering_Page page = PageFactory.initElements(driver, Online_Ordering_Page.class);
	static Actions actions = new Actions(driver);
	static WebDriverWait waitShort = new WebDriverWait(driver, Duration.ofSeconds(10));
	static WebDriverWait waitMed = new WebDriverWait(driver, Duration.ofSeconds(15));
	static WebDriverWait waitLong = new WebDriverWait(driver, Duration.ofSeconds(20));
	static JavascriptExecutor js = (JavascriptExecutor) driver;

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

	public static void createnewjob() throws InterruptedException {
		testcase = extents.createTest("Online ordering setup actions");

		waitLong.until(ExpectedConditions.visibilityOf(page.onlineorderingsetup));
		Thread.sleep(2000);
		try {
			waitLong.until(ExpectedConditions.elementToBeClickable(page.onlineorderingsetup)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			waitLong.until(ExpectedConditions.elementToBeClickable(page.onlineorderingsetup)).click();
		}
		testcase.log(Status.PASS, "Clicking Online ordering setup");

		Thread.sleep(1500);

		// Step 1: Wait for "General settings" section to be visible
		WebElement generalSettings = wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//*[contains(@class, 'online_general')]//following::div[4]//div[text()='General settings']")));
		testcase.log(Status.INFO, "'General settings' section is visible");
		System.out.println("'General settings' section is visible");

		Thread.sleep(2000);
		List<WebElement> statusElements = driver
				.findElements(By.xpath("//*[text()='Create new job']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : statusElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		if (statusText.equals("off")) {
			waitMed.until(ExpectedConditions.elementToBeClickable(page.newjobtoggle)).click();
			testcase.log(Status.INFO, "'Create new job' toggle was OFF, now turned ON");
		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Create new job' toggle already ON, moving to next toggle");
		} else {
			testcase.log(Status.WARNING, "Could not determine toggle state, found: " + statusText);
		}

	}
	public static void dashlet() throws InterruptedException {

		testcase.log(Status.INFO, "Validating Dashlet Toggle & Dashlet Options");

		// Step 1: Determine toggle state by checking visible span
		List<WebElement> dashletElements = driver
				.findElements(By.xpath("//*[text()='Dashlet']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : dashletElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		By dropdownLocator = By.xpath("//mat-select[@formcontrolname='oos_dashboardview']");

		// check dashlet toggle state
		if (statusText.equals("off")) {
			WebElement dropdown = driver.findElement(dropdownLocator);
			if (!dropdown.isEnabled()) {
				testcase.log(Status.PASS, "Dashlet dropdown is disabled when toggle is OFF");
			} else {
				testcase.log(Status.INFO, "Dashlet dropdown is enabled even though toggle is OFF");
			}

			Thread.sleep(2000);

			try {
				wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(
						By.xpath("//*[text()='Dashlet']//following::div[2][contains(@class, 'slider round')]"))))
						.click();

			} catch (Exception e) {
				Thread.sleep(1000);
				wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(
						By.xpath("//*[text()='Dashlet']//following::div[2][contains(@class, 'slider round')]"))))
						.click();

			}

			testcase.log(Status.INFO, "'Dashlet' toggle was OFF, now turned ON");
		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Dashlet' toggle already ON, skipping click");

		} else {
			testcase.log(Status.INFO, "Could not determine Dashlet toggle state, found: " + statusText);
		}

		Thread.sleep(1500);

		// ===== 2. Open Dropdown =====
		clickSafely(page.dashletoptions);

		// ===== 3. Read All Options =====
		List<WebElement> options = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//mat-option")));

		// ===== 4. Select All Checkboxes reliably =====
		for (WebElement option : options) {

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", option);
			Thread.sleep(200); // short wait for stability

			WebElement checkbox = option.findElement(By.tagName("mat-pseudo-checkbox"));
			boolean selected = checkbox.getAttribute("class").contains("checked");

			if (!selected) {
				clickSafely(option); // CLICK OPTION INSTEAD OF THE CHECKBOX → more stable
				testcase.log(Status.INFO, "Checked → " + option.getText().trim());
			}
		}

		// ===== 5. Uncheck FIRST Option =====
		WebElement firstOption = options.get(0);
		WebElement firstCheck = firstOption.findElement(By.tagName("mat-pseudo-checkbox"));

		if (firstCheck.getAttribute("class").contains("checked")) {
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", firstOption);
			clickSafely(firstOption);
			testcase.log(Status.PASS, "Un-Checked first → " + firstOption.getText().trim());
		}

		// Close dropdown

		Thread.sleep(1500);
		WebElement outsidearea = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Dashlet']")));
		wait.until(ExpectedConditions.visibilityOf(outsidearea));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();

		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();

		}
	}

	public static void clickSafely(WebElement el) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(el)).click();
		} catch (Exception e) {
			try {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", el); // JS CLICK fallback
			} catch (Exception ex) {
				actions.moveToElement(el).click().perform(); // LAST fallback
			}
		}
	}

	public static void submittedJobs() throws InterruptedException {

		testcase.log(Status.INFO, "Validating Submitted Jobs Toggle & Options");
		WebElement scrollContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));
		wait.until(ExpectedConditions.elementToBeClickable(scrollContainer));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.10;", scrollContainer);

		// Determine toggle state by checking visible span
		List<WebElement> submittedElements = driver
				.findElements(By.xpath("//*[text()='Submitted jobs']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : submittedElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// By dropdownLocator =
		// By.xpath("//mat-select[@formcontrolname='oos_submittedjobview']");

		// check dashlet toggle state
		if (statusText.equals("off")) {
//			WebElement dropdown = driver.findElement(dropdownLocator);
//			if (!dropdown.isEnabled()) {
//				testcase.log(Status.PASS, "Submitted jobs dropdown is disabled when toggle is OFF");
//			} else {
//				testcase.log(Status.INFO, "Submitted jobs dropdown is enabled even though toggle is OFF");
//			}

			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(
					By.xpath("//*[text()='Submitted jobs']//following::div[2][contains(@class, 'slider round')]"))))
					.click();

			testcase.log(Status.INFO, "'Submitted jobs' toggle was OFF, now turned ON");
		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Submitted jobs' toggle already ON, skipping click");

		} else {
			testcase.log(Status.WARNING, "Could not determine Submitted jobs toggle state, found: " + statusText);
		}

		// Open Dropdown
		Thread.sleep(1200);
		clickSafely(page.submittedOptions);
		testcase.log(Status.INFO, "Submitted Jobs dropdown opened");

		// Select all available options
		List<WebElement> options = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//mat-option")));

		for (WebElement option : options) {
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", option);
			Thread.sleep(200);

			WebElement checkbox = option.findElement(By.tagName("mat-pseudo-checkbox"));
			boolean selected = checkbox.getAttribute("class").contains("checked");

			if (!selected) {
				clickSafely(option);
				testcase.log(Status.INFO, "Checked → " + option.getText().trim());
			}
		}

		// Uncheck FIRST OPTION
		WebElement firstOption = options.get(0);
		WebElement firstCheck = firstOption.findElement(By.tagName("mat-pseudo-checkbox"));

		if (firstCheck.getAttribute("class").contains("checked")) {
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", firstOption);
			clickSafely(firstOption);
			testcase.log(Status.PASS, "Un-Checked First → " + firstOption.getText().trim());
		}

		// Close dropdown
		Thread.sleep(1500);
		WebElement outside = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Submitted jobs']")));
		wait.until(ExpectedConditions.visibilityOf(outside));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(outside)).click();

		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(outside).pause(Duration.ofMillis(500)).click().build().perform();

		}

//		// Step 1: Determine toggle state by checking visible span
//		List<WebElement> submittedElements = driver
//				.findElements(By.xpath("//*[text()='Submitted jobs']//following::div[2]//span"));
//
//		String statusText = "";
//		for (WebElement el : submittedElements) {
//			if (el.isDisplayed()) {
//				statusText = el.getText().trim().toLowerCase();
//				break;
//			}
//		}
//
//		By dropdownLocator = By.xpath("//mat-select[@formcontrolname='oos_submittedjobview']");
//
//		// check dashlet toggle state
//		if (statusText.equals("off")) {
//			WebElement dropdown = driver.findElement(dropdownLocator);
//			if (!dropdown.isEnabled()) {
//				testcase.log(Status.PASS, "Submitted jobs dropdown is disabled when toggle is OFF");
//			} else {
//				testcase.log(Status.INFO, "Submitted jobs dropdown is enabled even though toggle is OFF");
//			}
//
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(
//					By.xpath("//*[text()='Submitted jobs']//following::div[2][contains(@class, 'slider round')]"))))
//					.click();
//
//			testcase.log(Status.INFO, "'Submitted jobs' toggle was OFF, now turned ON");
//		} else if (statusText.equals("on")) {
//			testcase.log(Status.INFO, "'Submitted jobs' toggle already ON, skipping click");
//
//		} else {
//			testcase.log(Status.WARNING, "Could not determine Submitted jobs toggle state, found: " + statusText);
//		}
//
//		// handle dropdown checkboxes
//
//		Thread.sleep(2000);
//		wait.until(ExpectedConditions.visibilityOf(page.submittedOptions));
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(page.submittedOptions)).click();
//			testcase.log(Status.PASS, "Clicked dashlet options");
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			actions.moveToElement(page.submittedOptions).pause(Duration.ofSeconds(500)).click().build().perform();
//			testcase.log(Status.INFO, "Clicked dashlet options from catch block");
//
//		}
//
//		// Wait until at least one dropdown option appears
//
//		Thread.sleep(2000);
//		// Capture all option elements
//		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
//				By.xpath("//mat-select[@formcontrolname='oos_submittedjobview']//following::mat-option")));
//
//		for (WebElement option : options) {
//
//			String text = option.getText().trim();
//
//			WebElement checkbox = driver
//					.findElement(By.xpath("//*[text()='" + text + "']//parent::mat-option/mat-pseudo-checkbox"));
//
//			boolean isSelected = checkbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");
//
//			if (!isSelected) {
//
//				try {
//					checkbox.click();
//				} catch (Exception e) {
//					Thread.sleep(2000);
//					actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
//				}
//				System.out.println("Checkbox clicked for option: " + text);
//				testcase.log(Status.PASS, "Checkbox clicked for option:" + text);
//
//			} else {
//				System.out.println("Checkbox already selected for option: " + text);
//				testcase.log(Status.INFO, "Checkbox clicked for option:" + text);
//			}
//
//		}
//
//		// need to uncheck the firstcheckbox
//
//		WebElement firstOption = options.get(0);
//		WebElement firstCheckbox = driver.findElement(
//				By.xpath("//*[text()='" + firstOption.getText().trim() + "']//parent::mat-option/mat-pseudo-checkbox"));
//
//		if (firstCheckbox.getAttribute("class").contains("mat-pseudo-checkbox-checked")) {
//
//			try {
//
//				WebElement dropdownPanel = driver
//						.findElement(By.xpath("//div[contains(@class,'mat-select-panel') and @role='listbox']"));
//
//				// Scroll to the top of the dropdown
//				((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop = 0;", dropdownPanel);
//				Thread.sleep(1500);
//				firstCheckbox.click();
//			} catch (Exception e) {
//				Thread.sleep(2000);
//				actions.moveToElement(firstCheckbox).pause(Duration.ofMillis(500)).click().build().perform();
//			}
//			testcase.log(Status.INFO, "Unchecked first checkbox: " + firstOption.getText().trim());
//		}

		// Click outside to close the dropdown

//		Thread.sleep(2000);
//		WebElement outsidearea = wait
//				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Submitted jobs']")));
//		wait.until(ExpectedConditions.visibilityOf(outsidearea));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();
//
//		} catch (Exception e) {
//			Thread.sleep(1500);
//			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();
//
//		}

	}

	public static void unsubmittedJobs() throws InterruptedException {

		testcase.log(Status.INFO, "Validating Unsubmitted Jobs Toggle & Options");

		// Determine toggle state by checking visible span
		List<WebElement> unsubmittedElements = driver
				.findElements(By.xpath("//*[text()='Unsubmitted jobs']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : unsubmittedElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// By dropdownLocator =
		// By.xpath("//*[@formcontrolname='oos_unsubmittedjobview']");

		// check dashlet toggle state
		if (statusText.equals("off")) {
//			WebElement dropdown = driver.findElement(dropdownLocator);
//			if (!dropdown.isEnabled()) {
//				testcase.log(Status.INFO, "Unsubmitted jobs dropdown is disabled when toggle is OFF");
//			} else {
//				testcase.log(Status.FAIL, "Unsubmitted jobs dropdown is enabled even though toggle is OFF");
//			}

			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(
					By.xpath("//*[text()='Unsubmitted jobs']//following::div[2][contains(@class,'slider round')]"))))
					.click();

			testcase.log(Status.INFO, "'Unsubmitted jobs' toggle was OFF, now turned ON");
		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Unsubmitted jobs' toggle already ON, skipping click");

		} else {
			testcase.log(Status.WARNING, "Could not determine Unsubmitted jobs toggle state, found: " + statusText);
		}

		// Open Dropdown
		Thread.sleep(1200);
		clickSafely(page.unsubmittedOptions);
		testcase.log(Status.PASS, "Dropdown opened - Unsubmitted Jobs");

		Thread.sleep(1500);

		// Select all options
		List<WebElement> options = wait
				.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//mat-option")));

		for (WebElement option : options) {
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", option);
			Thread.sleep(200);

			WebElement checkbox = option.findElement(By.tagName("mat-pseudo-checkbox"));
			boolean selected = checkbox.getAttribute("class").contains("checked");

			if (!selected) {
				clickSafely(option);
				testcase.log(Status.INFO, "Checked → " + option.getText().trim());
			}
		}

		// Uncheck FIRST option
		WebElement firstOption = options.get(0);
		WebElement firstCheck = firstOption.findElement(By.tagName("mat-pseudo-checkbox"));

		if (firstCheck.getAttribute("class").contains("checked")) {
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", firstOption);
			clickSafely(firstOption);
			testcase.log(Status.PASS, "Un-Checked First → " + firstOption.getText().trim());
		}

		// Close dropdown
		Thread.sleep(1200);
		WebElement outside = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Unsubmitted jobs']")));

		wait.until(ExpectedConditions.visibilityOf(outside));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(outside)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(outside).pause(Duration.ofMillis(500)).click().build().perform();
		}

	}

	public static void globalCustomerDiscount() throws InterruptedException, IOException {

		Thread.sleep(1000);

		WebElement scrollContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));
		wait.until(ExpectedConditions.elementToBeClickable(scrollContainer));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.2;", scrollContainer);

		Thread.sleep(1000);
		By toggleLocator = By.xpath(
				"//*[text()='Global customer discount']//following::div[2]//div[contains(@class, 'slider round')]");

		List<WebElement> globalDiscount = driver.findElements(toggleLocator);
		String statusText = "";

		for (WebElement el : globalDiscount) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Step 2 : Ensure the toggle is on
		if (statusText.equals("off")) {
			// ✅ Click toggle directly when it's OFF
			WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(toggleLocator));
			toggle.click();
			testcase.log(Status.INFO, "'Global customer discount' toggle was OFF, now turned ON");

		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Global customer discount' toggle already ON, skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine Global customer discount toggle state, found: " + statusText);
		}

		Thread.sleep(2000);

		By dropdownLocator = By.xpath("//*[@formcontrolname='oos_discounttype']");

		// Step 3: Wait for dropdown to be visible and enabled
		WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));

		if (dropdown.isEnabled()) {
			testcase.log(Status.INFO, "Global customer discount dropdown is ENABLED after toggle ON");

			// Open dropdown
			dropdown.click();
			testcase.log(Status.INFO, "Clicked on 'Global customer discount' dropdown successfully");

			// Step 4: Get selected option
			Select select = new Select(dropdown);
			String selectedValue = select.getFirstSelectedOption().getText().trim();

			// Step 5: Validation and click selected option to close dropdown
			if (selectedValue.equalsIgnoreCase("Percentage(%)")) {
				testcase.log(Status.PASS, "Dropdown value is correctly set to 'Percentage(%)'");

				// ✅ Click the same option to close the dropdown cleanly
				Thread.sleep(2000);
				// After selecting dropdown value
				WebElement outsideClick = driver.findElement(By.xpath("//*[text()='Global customer discount']"));
				outsideClick.click();
				testcase.log(Status.INFO, "Clicked outside (on 'Global customer discount' label) to close dropdown");
				testcase.log(Status.INFO, "Clicked 'Percentage(%)' option again to close dropdown");

			} else {
				testcase.log(Status.FAIL, "Dropdown value is '" + selectedValue + "', expected 'Percentage(%)'");
			}

		} else {
			testcase.log(Status.FAIL, "Global customer discount dropdown is DISABLED even after toggle ON");
		}

		// need to do randomization on the discount checkbox
		// Step 1 : Generate random value between 10–30
		int min = 10;
		int max = 30;
		int randomDiscount = new Random().nextInt(max - min + 1) + min;

		// Step 2: File path
		String filePath = "src/main/resources/TradeUser.properties";
		Properties tradeProps = new Properties();

		// Step 3: Load existing properties before updating
		try (FileInputStream in = new FileInputStream(filePath)) {
			tradeProps.load(in);
		}

		// Step 4: Update only the new value
		tradeProps.setProperty("discountValue", String.valueOf(randomDiscount));

		// Step 5: Save back (without deleting others)
		try (FileOutputStream out = new FileOutputStream(filePath)) {
			String timestamp = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now());
			tradeProps.store(out, "#Updated discountValue on " + timestamp);
		}

		testcase.log(Status.INFO, "Stored random discount value: " + randomDiscount + " in TradeUser.properties");

		// Step 4: Enter discount value in UI
		WebElement discountField = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@formcontrolname='oos_discountvalue']")));

		discountField.clear();
		discountField.sendKeys(String.valueOf(randomDiscount));
		testcase.log(Status.PASS, "Entered discount value: " + randomDiscount);

	}

	public static void productGroupingview() throws InterruptedException {

		Thread.sleep(1000);
		// Step 1: Find toggle status (ON / OFF)
		List<WebElement> productGroupingElements = driver
				.findElements(By.xpath("//*[text()='Product grouping view']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : productGroupingElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Step 2: Log and handle based on toggle state
		if (statusText.equals("off")) {
			testcase.log(Status.INFO, "'Product grouping view' toggle is currently OFF");

			Thread.sleep(1500);
			// Click to turn it ON
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//*[text()='Product grouping view']//following::div[2][contains(@class, 'slider round')]")));
			try {
				wait.until(ExpectedConditions.elementToBeClickable(toggleButton)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(toggleButton).pause(Duration.ofMillis(500)).click().build().perform();
			}

			testcase.log(Status.PASS, "'Product grouping view' toggle was OFF — successfully turned ON");

		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Product grouping view' toggle is already ON — skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine 'Product grouping view' toggle state. Found text: " + statusText);
		}

	}

	public static void showDates() throws InterruptedException {

		Thread.sleep(1000);

		WebElement scrollContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));
		wait.until(ExpectedConditions.elementToBeClickable(scrollContainer));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.4;", scrollContainer);

		Thread.sleep(1500);

		// Find toggle status (ON / OFF)
		List<WebElement> showdatesElements = driver
				.findElements(By.xpath("//*[text()='Show dates']//following::div[2]//span"));

		String statusText = showdatesElements.stream().filter(WebElement::isDisplayed)
				.map(el -> el.getText().trim().toLowerCase()).findFirst().orElse("");

		// Handle toggle state
		if ("off".equals(statusText)) {
			testcase.log(Status.INFO, "'Show dates' toggle is currently OFF");
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//*[text()='Show dates']//following::div[2][contains(@class, 'slider round')]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Show dates' toggle was OFF — successfully turned ON");
		} else if ("on".equals(statusText)) {
			testcase.log(Status.INFO, "'Show dates' toggle is already ON — skipping click");
		} else {
			testcase.log(Status.WARNING, "Could not determine 'Show dates' toggle state. Found text: " + statusText);
		}

		// Open Dropdown
		Thread.sleep(1200);
		clickSafely(page.showDatesDropdown);
		testcase.log(Status.PASS, "Show Dates dropdown opened");

		Thread.sleep(1500);

		// Wait until at least one dropdown option appears
		List<WebElement> options = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
				By.xpath("//*[@formcontrolname='oos_datesoptionview']//following::mat-option")));

		for (WebElement option : options) {

			String text = option.getText().trim();

			WebElement checkbox = driver.findElement(
					By.xpath("//*[normalize-space(text())='" + text + "']/preceding-sibling::mat-pseudo-checkbox"));

			boolean isSelected = checkbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");

			if (!isSelected) {

				try {
					checkbox.click();
				} catch (Exception e) {
					Thread.sleep(1000);
					actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
				}
				System.out.println("Checkbox clicked for option: " + text);
				testcase.log(Status.PASS, "Checkbox clicked for option:" + text);

			} else {
				System.out.println("Checkbox already selected for option: " + text);
				testcase.log(Status.INFO, "Checkbox clicked for option:" + text);
			}

		}

		// Click outside to close the dropdown

		Thread.sleep(1500);
		WebElement outsidearea = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Show dates']")));
		wait.until(ExpectedConditions.visibilityOf(outsidearea));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();

		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();

		}

	}

	public static void allowEditJob() throws InterruptedException {

		Thread.sleep(2000);
		// Step 1: Find toggle status (ON / OFF)
		List<WebElement> allowEditElements = driver
				.findElements(By.xpath("//*[text()='Allow edit after job submitted']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : allowEditElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Step 2: Log and handle based on toggle state
		if (statusText.equals("off")) {
			testcase.log(Status.INFO, "'Allow edit after job' toggle is currently OFF");

			// Click to turn it ON
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//*[text()='Allow edit after job submitted']//following::div[2][contains(@class, 'slider round')]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Allow edit after job' toggle was OFF — successfully turned ON");

		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Allow edit after job' toggle is already ON — skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine 'Allow edit after job' toggle state. Found text: " + statusText);
		}

	}

	public static void showNotes() throws InterruptedException {

		Thread.sleep(1000);

		// Find toggle status (ON / OFF)
		List<WebElement> shownotesElements = driver
				.findElements(By.xpath("//*[text()='Show notes']//following::div[2]//span"));

		String statusText = shownotesElements.stream().filter(WebElement::isDisplayed)
				.map(el -> el.getText().trim().toLowerCase()).findFirst().orElse("");

		// Handle toggle state
		if ("off".equals(statusText)) {
			testcase.log(Status.INFO, "'Show notes' toggle is currently OFF");
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//*[text()='Show notes']//following::div[2][contains(@class, 'slider round')]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Show notes' toggle was OFF — successfully turned ON");
		} else if ("on".equals(statusText)) {
			testcase.log(Status.INFO, "'Show notes' toggle is already ON — skipping click");
		} else {
			testcase.log(Status.WARNING, "Could not determine 'Show notes' toggle state. Found text: " + statusText);
		}

		// Open dropdown
		Thread.sleep(1500);

		clickSafely(page.notesDropdown);
		testcase.log(Status.PASS, "Show Notes dropdown opened");

		Thread.sleep(1000);

		// Wait until at least one dropdown option appears
		List<WebElement> options = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
				By.xpath("//*[@formcontrolname='oos_notesoptionview']//following::mat-option")));

		for (WebElement option : options) {

			String text = option.getText().trim();

			WebElement checkbox = driver.findElement(
					By.xpath("//*[normalize-space(text())='" + text + "']/preceding-sibling::mat-pseudo-checkbox"));

			boolean isSelected = checkbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");

			if (!isSelected) {

				try {
					checkbox.click();
				} catch (Exception e) {
					Thread.sleep(2000);
					actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
				}

				testcase.log(Status.PASS, "Checkbox clicked for option:" + text);

			} else {

				testcase.log(Status.INFO, "Checkbox clicked for option:" + text);
			}

		}

		int countToUncheck = 3;
		for (int i = 0; i < Math.min(countToUncheck, options.size()); i++) {
			WebElement option = options.get(i);
			String text = option.getText().trim();

			WebElement checkbox = driver.findElement(
					By.xpath("//*[normalize-space(text())='" + text + "']/preceding-sibling::mat-pseudo-checkbox"));

			boolean isSelected = checkbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");

			if (isSelected) {
				try {

					WebElement dropdownPanel = driver
							.findElement(By.xpath("//div[contains(@class,'mat-select-panel') and @role='listbox']"));

					// Scroll to the top of the dropdown
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop = 0;", dropdownPanel);
					Thread.sleep(1000);

					checkbox.click();
					testcase.log(Status.INFO, "Unchecked checkbox for option: " + text);
				} catch (Exception e) {
					Thread.sleep(1000);
					actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().perform();
					testcase.log(Status.INFO, "Unchecked checkbox for option (from catch): " + text);
				}
			} else {
				testcase.log(Status.INFO, "Checkbox already unchecked for option: " + text);
			}

		}

		// Click outside to close the dropdown

		Thread.sleep(2000);
		WebElement outsidearea = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Show notes']")));
		wait.until(ExpectedConditions.visibilityOf(outsidearea));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();

		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();

		}

	}

	public static void enableOnlinePayment() throws InterruptedException {

		Thread.sleep(2000);
		// Find toggle status (ON / OFF)
		List<WebElement> paymentElements = driver
				.findElements(By.xpath("//*[text()='Enable online payment']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : paymentElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Log and handle based on toggle state
		if (statusText.equals("off")) {
			testcase.log(Status.INFO, "'Enable online payment' toggle is currently OFF");

			// Click to turn it ON
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//*[text()='Enable online payment']//following::div[2][contains(@class, 'slider round')]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Enable online payment' toggle was OFF — successfully turned ON");

		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Enable online payment' toggle is already ON — skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine 'Enable online payment' toggle state. Found text: " + statusText);
		}

		Thread.sleep(1500);

		wait.until(ExpectedConditions.visibilityOf(page.editOnlinePayment));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.editOnlinePayment)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(page.editOnlinePayment)).click();
		}

		// click arrow mark on "payment configuration"
		Thread.sleep(2000);

		WebElement arrowMark = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'fa-chevron-up')]")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(arrowMark)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(arrowMark).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// we have to check whether its connected or not

		Thread.sleep(2000);
		try {
			WebElement connectedStatus = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//*[contains(@class, 'conectView')]//p[normalize-space(text())='Connected']")));

			if (connectedStatus.isDisplayed()) {
				testcase.log(Status.PASS, "Payment gateway is connected successfully: " + connectedStatus.getText());
			} else {
				testcase.log(Status.WARNING, "Connected status element not visible, might be disconnected.");
			}

		} catch (Exception e) {
			testcase.log(Status.FAIL, "Failed to verify connected status: " + e.getMessage());
		}

		// here after checking enable online payment we have to redirect to the previous
		// page
		Thread.sleep(3000);

		try {
			driver.get("https://blindmatrix.software/settings/online-ordering/generalsetting");
			wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//*[normalize-space(text())='General settings']")));
			testcase.log(Status.PASS, "Navigated to General Settings via direct URL");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "Direct navigation to General Settings failed: " + e.getMessage());
		}

	}

	public static void netpriceBreakup() throws InterruptedException {

		Thread.sleep(2000);
		// Find toggle status (ON / OFF)
		List<WebElement> netPriceElments = driver
				.findElements(By.xpath("//*[text()='Net price breakup']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : netPriceElments) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Log and handle based on toggle state
		if (statusText.equals("off")) {
			testcase.log(Status.INFO, "'Net price breakup' toggle is currently OFF");

			// Click to turn it ON
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//*[text()='Net price breakup']//following::div[2][contains(@class, 'slider round')]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Net price breakup' toggle was OFF — successfully turned ON");

		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Net price breakup' toggle is already ON — skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine 'Net price breakup' toggle state. Found text: " + statusText);
		}

	}

	public static void showUnits() throws InterruptedException {

		Thread.sleep(2000);

		// Wait until at least one dropdown option appears
		List<WebElement> options = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
				By.xpath("//*[text()='Show units for jobs']//following::div[2]//label")));

		// Loop through each option
		for (WebElement option : options) {

			String text = option.getText().trim();

			WebElement checkbox = driver.findElement(By.xpath(
					"//label[normalize-space(text())='" + text + "']/preceding-sibling::input[@type='checkbox']"));

			boolean isSelected = checkbox.isSelected();

			// boolean isSelected =
			// checkbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");

			if (!isSelected) {

				try {
					checkbox.click();
				} catch (Exception e) {
					Thread.sleep(2000);
					actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
				}
				System.out.println("Checkbox clicked for option: " + text);
				testcase.log(Status.PASS, "Checkbox clicked for option:" + text);

			} else {
				System.out.println("Checkbox already selected for option: " + text);
				testcase.log(Status.INFO, "Checkbox clicked for option:" + text);
			}

		}

		// Click outside to close the dropdown

		Thread.sleep(2000);
		WebElement outsidearea = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Show units for jobs']")));
		wait.until(ExpectedConditions.visibilityOf(outsidearea));

		try {
			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.PASS, "Clicked outside the dropdown list");
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.WARNING, "Clicked outside the dropdown list from catch block");
		}

	}

	public static void sessionTimeout() throws InterruptedException {

		Thread.sleep(2000);

		WebElement scrollContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.6;", scrollContainer);

		Thread.sleep(2000);
		clickSafely(page.sessionDropdown);
		testcase.log(Status.PASS, "Session dropdown clicked");

		Thread.sleep(1500);
		// ===== Fetch dropdown options (Fast + Stable) =====
		List<WebElement> options = wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.xpath("//*[text()='Session time out']//following::mat-option")));

		// Store option text
		List<String> optionTexts = new ArrayList<>();

		// Loop FAST – fresh lookup inside loop
		for (int i = 0; i < options.size(); i++) {

			// Re-fetch each option fresh → NO stale exception possible
			WebElement opt = driver.findElements(By.xpath("//*[text()='Session time out']//following::mat-option"))
					.get(i);

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", opt); // fast load

			String text = opt.getText().trim();
			optionTexts.add(text);

			testcase.log(Status.INFO, "Captured option : " + text);
		}

		// ===== Final Log Summary =====
		testcase.log(Status.PASS, "Session Timeout Options → " + optionTexts);

		// Click outside to close the dropdown

		Thread.sleep(2000);
		WebElement outsidearea = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Session time out']")));
		wait.until(ExpectedConditions.visibilityOf(outsidearea));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();

		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();

		}

	}

	public static void showAlternativeAddress() throws InterruptedException {

		Thread.sleep(2000);
		// Find toggle status (ON / OFF)
		List<WebElement> alternateElements = driver
				.findElements(By.xpath("//*[text()='Show alternative customer address']//following::div[2]//span"));

		String statusText = "";
		for (WebElement el : alternateElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Log and handle based on toggle state
		if (statusText.equals("off")) {
			testcase.log(Status.INFO, "'Show alternative customer address' toggle is currently OFF");

			// Click to turn it ON
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//*[text()='Show alternative customer address']//following::div[2][contains(@class, 'slider round')]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Show alternate customer address' toggle was OFF — successfully turned ON");

		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Show alternate customer address' toggle is already ON — skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine 'Show alternate customer address' toggle state. Found text: " + statusText);
		}

		Thread.sleep(2000);
		// Find toggle status (ON / OFF)
		List<WebElement> alternateElements1 = driver
				.findElements(By.xpath("//*[text()='Add alternative customer address']//following::div[2]//span"));

		String statusText1 = "";
		for (WebElement el : alternateElements1) {
			if (el.isDisplayed()) {
				statusText1 = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Log and handle based on toggle state
		if (statusText1.equals("off")) {
			testcase.log(Status.INFO, "'Show alternative customer address' toggle is currently OFF");

			// Click to turn it ON
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//*[text()='Add alternative customer address']//following::div[2][contains(@class, 'slider round')]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Show alternate customer address' toggle was OFF — successfully turned ON");

		} else if (statusText1.equals("on")) {
			testcase.log(Status.INFO, "'Show alternate customer address' toggle is already ON — skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine 'Show alternate customer address' toggle state. Found text: " + statusText1);
		}
	}

	public static void tradeSettings() throws InterruptedException {

		Thread.sleep(1000);

		WebElement scrollContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.7;", scrollContainer);

		Thread.sleep(1000);
		// Find toggle status (ON / OFF)
		List<WebElement> alternateElements = driver.findElements(
				By.xpath("//div[contains(text(), 'Trade customer settings')]//div[contains(@class,'slider')]"));

		String statusText = "";
		for (WebElement el : alternateElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Log and handle based on toggle state
		if (statusText.equals("off")) {
			testcase.log(Status.INFO, "'Trade customer settings' toggle is currently OFF");

			// Click to turn it ON
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//div[contains(text(), 'Trade customer settings')]//div[contains(@class,'slider')]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Trade customer settings' toggle was OFF — successfully turned ON");

		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Trade customer settings' toggle is already ON — skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine 'Trade customer settings' toggle state. Found text: " + statusText);
		}

		Thread.sleep(1500);
		clickSafely(page.tradeCustomerDropdown);
		testcase.log(Status.PASS, "Dropdown opened - Trade customer report");

		Thread.sleep(1500);
		// === 1) Fetch all dropdown options ===
		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//mat-select[@formcontrolname='tradecustomerChecked']//following::mat-option")));

		// === 2) Select ALL options fast / no stale issues ===
		for (int i = 0; i < options.size(); i++) {

			// 🔥 Refetch elements every loop → prevents StaleElementReference
			List<WebElement> freshList = driver.findElements(
					By.xpath("//mat-select[@formcontrolname='tradecustomerChecked']//following::mat-option"));

			WebElement opt = freshList.get(i);
			String text = opt.getText().trim();

			WebElement checkbox = driver.findElement(
					By.xpath("//span[normalize-space(text())='" + text + "']/parent::mat-option/mat-pseudo-checkbox"));

			boolean isTicked = checkbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");

			if (!isTicked) {
				try {
					js.executeScript("arguments[0].click();", opt);
				} catch (Exception e) {
					actions.moveToElement(opt).click().perform();
				}
				testcase.log(Status.PASS, "✔ Selected → " + text);
			} else {
				testcase.log(Status.INFO, "Already Selected → " + text);
			}
		}

		// UNCHECK LAST OPTION ONLY
		String lastText = driver
				.findElement(By
						.xpath("//mat-select[@formcontrolname='tradecustomerChecked']//following::mat-option[last()]"))
				.getText().trim();

		WebElement lastCheckbox = driver.findElement(
				By.xpath("//span[normalize-space(text())='" + lastText + "']/parent::mat-option/mat-pseudo-checkbox"));

		boolean lastSelected = lastCheckbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");

		if (lastSelected) {
			try {
				js.executeScript("arguments[0].click();", lastCheckbox);
			} catch (Exception e) {
				actions.moveToElement(lastCheckbox).click().perform();
			}
			testcase.log(Status.PASS, "❗ Last Option UNCHECKED → " + lastText);
		} else {
			testcase.log(Status.INFO, "Last option was already unchecked → " + lastText);
		}

		Thread.sleep(1500);
		WebElement outsidearea = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Trade customer report']")));
		wait.until(ExpectedConditions.visibilityOf(outsidearea));

		try {

			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();

		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();

		}

	}

	public static void endCustomerSettings() throws InterruptedException {

		Thread.sleep(1000);

		WebElement scrollContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.9;", scrollContainer);

		Thread.sleep(2000);
		// Find toggle status (ON / OFF)
		List<WebElement> endCustomerElements = driver.findElements(By.xpath(
				"//div[contains(@class,'domain_title') and contains(normalize-space(.),'End customer settings')]//div[contains(@class,'slider')][1]"));

		String statusText = "";
		for (WebElement el : endCustomerElements) {
			if (el.isDisplayed()) {
				statusText = el.getText().trim().toLowerCase();
				break;
			}
		}

		// Log and handle based on toggle state
		if (statusText.equals("off")) {
			testcase.log(Status.INFO, "'End customer settings' toggle is currently OFF");

			// Click to turn it ON
			WebElement toggleButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//div[contains(@class,'domain_title') and contains(normalize-space(.),'End customer settings')]//div[contains(@class,'slider')][1]")));
			toggleButton.click();
			testcase.log(Status.PASS, "'Trade customer settings' toggle was OFF — successfully turned ON");

		} else if (statusText.equals("on")) {
			testcase.log(Status.INFO, "'Trade customer settings' toggle is already ON — skipping click");

		} else {
			testcase.log(Status.WARNING,
					"Could not determine 'Trade customer settings' toggle state. Found text: " + statusText);
		}

		Thread.sleep(1200);
		clickSafely(page.endcustomerDropdown);
		testcase.log(Status.PASS, "Dropdown opened - end customer report dropdown");

		Thread.sleep(1000);
		// Wait for dropdown options
		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//*[@formcontrolname='endcustomerChecked']//following::mat-option")));

		for (int i = 0; i < options.size(); i++) {

			// Refresh list each loop → prevents StaleElementReference
			List<WebElement> freshOptions = driver
					.findElements(By.xpath("//*[@formcontrolname='endcustomerChecked']//following::mat-option"));

			WebElement option = freshOptions.get(i);
			String text = option.getText().trim();

			// Checkbox using your SAME xpath
			WebElement checkbox = driver.findElement(
					By.xpath("//span[normalize-space(text())='" + text + "']/parent::mat-option/mat-pseudo-checkbox"));

			boolean isSelected = checkbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");

			// Click only if not selected
			if (!isSelected) {
				try {
					wait.until(ExpectedConditions.elementToBeClickable(option)).click();

				} catch (Exception e) {
					actions.moveToElement(option).click().perform();
				}

				testcase.log(Status.PASS, "✔ Selected → " + text);
			} else {
				testcase.log(Status.INFO, "Already Selected → " + text);
			}
		}

//	
//		Thread.sleep(2000);
//		// Capture all option elements
//		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
//				By.xpath("//*[@formcontrolname='endcustomerChecked']//following::mat-option")));
//
//		for (WebElement option : options) {
//
//			String text = option.getText().trim();
//
//			WebElement checkbox = driver.findElement(
//					By.xpath("//span[normalize-space(text())='" + text + "']/parent::mat-option/mat-pseudo-checkbox"));
//
//			boolean isSelected = checkbox.getAttribute("class").contains("mat-pseudo-checkbox-checked");
//
//			if (!isSelected) {
//
//				try {
//					checkbox.click();
//				} catch (Exception e) {
//					Thread.sleep(2000);
//					actions.moveToElement(checkbox).pause(Duration.ofMillis(500)).click().build().perform();
//				}
//				System.out.println("Checkbox clicked for option: " + text);
//				testcase.log(Status.PASS, "Checkbox clicked for option:" + text);
//
//			} else {
//				System.out.println("Checkbox already selected for option: " + text);
//				testcase.log(Status.INFO, "Checkbox clicked for option:" + text);
//			}
//
//		}

		// Click outside to close the dropdown

		Thread.sleep(2000);
		WebElement outsidearea = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='End customer reports']")));
		wait.until(ExpectedConditions.visibilityOf(outsidearea));

		try {

			wait.until(ExpectedConditions.elementToBeClickable(outsidearea)).click();

		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(outsidearea).pause(Duration.ofMillis(500)).click().build().perform();

		}

	}

	// 🔹 Main orchestrator method
	public static void runAllSettings() throws InterruptedException, IOException {
		createnewjob();
		dashlet();
		submittedJobs();
		unsubmittedJobs();
		globalCustomerDiscount();
		productGroupingview();
		showDates();
		allowEditJob();
		showNotes();
////	enableOnlinePayment();
		netpriceBreakup();
		orderDeposit();
		showUnits();
		sessionTimeout();
		showAlternativeAddress();
		showFields();
		tradeSettings();
		endCustomerSettings();
	}

	public static void showFields() throws InterruptedException {

		Thread.sleep(2000);

		By dropdownBy = By.xpath("//*[@formcontrolname='oos_showfields']");
		By panelBy = By.xpath("//*[contains(@class,'custom-panel')]");

		// option text (row)
		By deliveryOptionBy = By.xpath("//mat-option//span[normalize-space()='Delivery charge']");

		// selected state (Angular Material adds this class when checked)
		By deliverySelectedBy = By
				.xpath("//mat-option[contains(@class,'mat-selected')]//span[normalize-space()='Delivery charge']");

		// 🔹 Step 1: Open dropdown
		WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownBy));
		dropdown.click();

		// 🔹 Step 2: Wait for panel to open
		wait.until(ExpectedConditions.visibilityOfElementLocated(panelBy));

		// 🔹 Step 3: Check if already selected
		boolean isSelected = !driver.findElements(deliverySelectedBy).isEmpty();

		if (isSelected) {

			testcase.log(Status.INFO, "Delivery charge is already selected");

			Thread.sleep(4000);

			Actions actions = new Actions(driver);

			actions.moveByOffset(500, 10).click().perform();

		} else {

			testcase.log(Status.INFO, "Delivery charge not selected → selecting now");

			WebElement option = wait.until(ExpectedConditions.elementToBeClickable(deliveryOptionBy));

			Thread.sleep(1000);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(option)).click();
			} catch (Exception e) {
				Thread.sleep(500);
				wait.until(ExpectedConditions.elementToBeClickable(option)).click();
			}

			Thread.sleep(4000);

			Actions actions = new Actions(driver);

			// get page body
			WebElement body = driver.findElement(By.tagName("body"));

			// move from viewport origin (safe)
			actions.moveByOffset(500, 10).click().perform();

//			// reset mouse (IMPORTANT)
//			actions.moveByOffset(-500, -10).perform();
//			

		}

	}

	public static void orderDeposit() throws InterruptedException {

		testcase.log(Status.INFO, "Validating Order Deposit Toggle & Entering Percentage");

		// ===== Step 1: Identify toggle state (ON/OFF) =====
		List<WebElement> depositState = driver.findElements(
				By.xpath("//*[text()='Order deposit (%)']//following::div[3][contains(@class,'slider round')]//span"));

		String state = "";
		for (WebElement el : depositState) {
			if (el.isDisplayed()) {
				state = el.getText().trim().toLowerCase();
				break;
			}
		}

		// ===== Step 2: Locate the toggle switch =====
		By toggleLocator = By
				.xpath("//*[text()='Order deposit (%)']//following::div[3][contains(@class,'slider round')]");
		WebElement toggle = driver.findElement(toggleLocator);

		// ===== Step 3: Turn OFF if it's currently ON =====
		if (state.equals("on")) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(toggle)).click();
				testcase.log(Status.PASS, "Order Deposit was ON → Turned OFF ✔");
			} catch (Exception e) {
				actions.moveToElement(toggle).pause(Duration.ofMillis(500)).click().build().perform();
				testcase.log(Status.INFO, "Toggle turned OFF using Actions backup ✔");
			}
		} else {
			testcase.log(Status.SKIP, "Order Deposit already OFF — no action needed ✔");
		}

	}

}
