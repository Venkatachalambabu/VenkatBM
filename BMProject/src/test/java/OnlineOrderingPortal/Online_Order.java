package OnlineOrderingPortal;

import java.awt.AWTException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.junit.rules.ExpectedException;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.Status;

import Add_customer_scenario.Add_Customer_pageobject;
import Add_customer_scenario.Add_New_Account;
import Add_customer_scenario.Add_customer_info;
import Initilaizer.ConfigReader;
import Initilaizer.login_the_page;
import OnlineOrderingPortal.Online_Ordering_Page;
import Properties_main.TradePortal;

public class Online_Order extends login_the_page {

	private static boolean isSettingsOpened = false;
	private static String settingsWindowHandle = null;
	public static WebElement addTradeUser;
	public static String decrementedCompany;
	public static String firstName;
	public static String lastName;

	// Global page/actions/waits
	public static Online_Ordering_Page page = PageFactory.initElements(driver, Online_Ordering_Page.class);
	private static Actions actions = new Actions(driver);
	private static WebDriverWait waitShort = new WebDriverWait(driver, Duration.ofSeconds(10));
	private static WebDriverWait waitMed = new WebDriverWait(driver, Duration.ofSeconds(15));
	private static WebDriverWait waitLong = new WebDriverWait(driver, Duration.ofSeconds(20));

	public static Properties tradeUserProps = new Properties();
	public static String loginId;
	public static String password;

	static {
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			tradeUserProps.load(fis);

			loginId = tradeUserProps.getProperty("loginId").trim();
			password = tradeUserProps.getProperty("password").trim();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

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

	public static void clickSettings() throws InterruptedException {
		// use global page/actions
		testcase = extents.createTest("Search and Add Trade Users");
		waitOverlayGone();

		Thread.sleep(1500);
		if (!isSettingsOpened) {
			String parentWindow = driver.getWindowHandle();
			Thread.sleep(3000);
			page.settings.click();

			// Wait for a new window
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.numberOfWindowsToBe(2));

			for (String handle : driver.getWindowHandles()) {
				if (!handle.equals(parentWindow)) {
					driver.switchTo().window(handle);
					settingsWindowHandle = handle;
					break;
				}
			}

			isSettingsOpened = true;
			testcase.log(Status.PASS, "Settings window opened in new tab");

		} else {
			// If the stored window handle is missing, reopen settings
			if (settingsWindowHandle == null || !driver.getWindowHandles().contains(settingsWindowHandle)) {
				testcase.log(Status.FAIL, "Settings window handle was missing reopened settings tab");
				isSettingsOpened = false;
				clickSettings();
				return;

			}
			driver.switchTo().window(settingsWindowHandle);
			testcase.log(Status.PASS, "Switched to existing Settings tab");
		}
	}

	public static void clickTradeUserSetup() {

		// Ensure any overlay is gone
		waitOverlayGone();

		waitMed.until(ExpectedConditions.visibilityOf(page.tradeUserSetupLink));
		waitMed.until(ExpectedConditions.elementToBeClickable(page.tradeUserSetupLink));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
				page.tradeUserSetupLink);
		actions.moveToElement(page.tradeUserSetupLink).pause(Duration.ofMillis(100)).click().build().perform();

		testcase.log(Status.PASS, "Clicked Trade User Setup link");

		waitOverlayGone();
		waitMed.until(ExpectedConditions.visibilityOf(page.addTradeUser));
	}

	public static boolean searchAndAddTradeUser() throws InterruptedException, IOException, AWTException {

		waitOverlayGone();

		// Search for user
		waitLong.until(ExpectedConditions.visibilityOf(page.loginSearch));
		try {
			waitLong.until(ExpectedConditions.elementToBeClickable(page.loginSearch)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			page.loginSearch.click();
		}
		page.loginSearch.clear();
		page.loginSearch.sendKeys(loginId);

		Thread.sleep(4000);

		// Locate all rows
		List<WebElement> rows = driver
				.findElements(By.xpath("(//*[contains(@class, 'ag-selectable ag-layout-normal')])[2]"));

		if (rows.isEmpty()) {
			System.out.println("No trade users found in the list");
			testcase.log(Status.FAIL, "No trade users found in the list");
			return false;
		}

		for (WebElement row : rows) {
			try {
				WebElement loginCell = row.findElement(
						By.xpath("(//div[@role='gridcell' and @aria-colindex='2']//a[@class='cellhover'])[1]"));
				String cellText = loginCell.getText().trim();

				if (cellText.equalsIgnoreCase(loginId)) {

					testcase.log(Status.PASS, "Trade user exists: " + loginId);

					// Scoped toggle check within the same row
					List<WebElement> toggleSpans = row
							.findElements(By.xpath(".//div[contains(@class,'onoffswitch')]//span"));
					for (WebElement toggle : toggleSpans) {
						if (toggle.getText().trim().equalsIgnoreCase("OFF")) {
							// 🔍 Highlight the toggle
							((JavascriptExecutor) driver).executeScript(
									"arguments[0].style.border='3px solid red'; arguments[0].style.backgroundColor='yellow';",
									toggle);
							testcase.log(Status.WARNING,
									"Access toggle is OFF for user: " + loginId + " (highlighted)");

							Thread.sleep(3000); // Wait to visually confirm
							return false; // Trigger new user creation
						}
					}

					return true; // User exists and toggle is ON
				}
			} catch (Exception ignored) {
				// Skip rows without expected structure
			}
		}

		testcase.log(Status.WARNING, "Trade user not found: " + loginId);

		return false;

	}

	public static void verifyAndLoginTradeUser() throws IOException, InterruptedException {

		Thread.sleep(2000);

		String loginId = tradeUserProps.getProperty("loginId");
		String loginPassword = tradeUserProps.getProperty("password");

		wait.until(ExpectedConditions.elementToBeClickable(page.onlineUsername)).sendKeys(loginId);
		wait.until(ExpectedConditions.elementToBeClickable(page.onlinePassword)).sendKeys(loginPassword);

		testcase.log(Status.INFO, "Entered login credentials for user: " + loginId);
		testcase.log(Status.INFO, "Entered login credentials for user: " + loginPassword);

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(page.onlineLogin));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.onlineLogin)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(page.onlineLogin)).click();
		}

	}

	// add trade user and login details
	public static void createNewTradeUser() {

		waitOverlayGone();
		// Click Add Trade User button
		waitLong.until(ExpectedConditions.visibilityOf(page.addTradeUser));
		waitLong.until(ExpectedConditions.elementToBeClickable(page.addTradeUser));
		page.addTradeUser.click();
		testcase.log(Status.INFO, "Clicked 'Add Trade User' button");

	}

	public static void selectAndAddCompany(ITestContext context) throws Exception {

		waitOverlayGone();
		waitLong.until(ExpectedConditions.elementToBeClickable(page.clickCompany));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", page.clickCompany);

		waitOverlayGone();
		waitLong.until(ExpectedConditions.elementToBeClickable(page.addCompanyName)).click();
		testcase.log(Status.INFO, "Add New Company clicked");

		// Generate new company and read value
		New_Account.Add_New_Account(context);

		Properties prop = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/Add_conatct2.properties")) {
			prop.load(fis);
		}

		String generatedCompany = prop.getProperty("companyname");
		testcase.log(Status.INFO, "Generated company name is : " + generatedCompany);

		// Extract prefix + number
		String prefix = generatedCompany.replaceAll("[0-9]", "");
		int number = Integer.parseInt(generatedCompany.replaceAll("[^0-9]", ""));

		String finalCompany = prefix + (number - 1);

		testcase.log(Status.INFO, "Using decremented company for UI → " + finalCompany);

		// ==============================
		// STORE IN TradeUser.properties
		// ==============================

		// ==================================================
		try {
			Properties tradeProps = new Properties();
			FileInputStream in = new FileInputStream("src/main/resources/TradeUser.properties");
			tradeProps.load(in);
			in.close();

			tradeProps.setProperty("companyname", finalCompany);

			FileOutputStream out = new FileOutputStream("src/main/resources/TradeUser.properties");
			tradeProps.store(out, "Updated companyname");
			out.close();

			testcase.log(Status.INFO, "Stored companyname in TradeUser.properties: " + finalCompany);
			System.out.println("✅ Stored companyname: " + finalCompany);

		} catch (IOException e) {
			testcase.log(Status.FAIL, "Failed to store companyname");
			System.out.println("❌ Failed to store companyname: " + e.getMessage());
		}

		// this is commented now

//	    Properties tradeProps = new Properties();
//	    File tradeFile = new File("src/main/resources/TradeUser.properties");
//
//	    if (tradeFile.exists()) {
//	        try (FileInputStream fis = new FileInputStream(tradeFile)) {
//	            tradeProps.load(fis);
//	        }
//	    }
//
//	    tradeProps.setProperty("companyname", finalCompany);
//
//	    try (FileOutputStream fos = new FileOutputStream(tradeFile)) {
//	        tradeProps.store(fos, "Updated companyname from Add_conatct2.properties");
//	    }
//
//	    testcase.log(Status.PASS, "Stored company in TradeUser.properties → " + finalCompany);

//		/* ---------------- Prevent Double-Decrement ------------ */
//		File tradeFile = new File("src/main/resources/TradeUser.properties");
//		Properties tradeProps = new Properties();
//
//		String finalCompany;
//
//		if (tradeFile.exists()) {
//			// tradeProps.load(new FileInputStream(tradeFile));
//			try (FileInputStream fis = new FileInputStream(tradeFile)) {
//				tradeProps.load(fis);
//			}
//
//			// ✅ If already stored, reuse (NO decrement again)
//			finalCompany = tradeProps.getProperty("companyname");
//
//			if (finalCompany != null && !finalCompany.isEmpty()) {
//				testcase.log(Status.INFO, "Reusing stored company (no decrement) → " + finalCompany);
//			} else {
//				finalCompany = decrementOnce(generatedCompany);
//			}
//
//		} else {
//			// File does not exist → first time
//			finalCompany = decrementOnce(generatedCompany);
//		}
//
//		// ✅ Store ONLY ONCE
//		tradeProps.setProperty("companyname", finalCompany);
//		try (FileOutputStream fos = new FileOutputStream(tradeFile)) {
//			tradeProps.store(fos, "Company stored once after single decrement");
//		}

//			String stored = tradeProps.getProperty("companyname");
//
//			// If already saved before → keep it (NO second decrement)
//			if (stored != null && stored.equals(prefix + (number - 1))) {
//				finalCompany = stored;
//				testcase.log(Status.INFO, "Already used before → Reusing : " + finalCompany);
//			} else {
//				finalCompany = prefix + (number - 1); // First time decrement only
//			}
//
//		} else {
//			finalCompany = prefix + (number - 1); // No history → do 1 decrement
//		}
//
//		// Save final resolved value → only once
//		tradeProps.setProperty("companyname", finalCompany);
//		tradeProps.store(new FileOutputStream(tradeFile), "Stored Only Once");
//		testcase.log(Status.PASS, "Stored to TradeUser.properties → " + finalCompany);

		/* ---------------- Select dropdown ---------------- */
		Thread.sleep(1200);
		waitOverlayGone();
		page.clickCompany.clear();
		// page.clickCompany.sendKeys(finalCompany);

		for (char c : finalCompany.toCharArray()) {

			page.clickCompany.sendKeys(String.valueOf(c));
			Thread.sleep(150); // delay 150ms between characters
		}

		Thread.sleep(1500);

		WebElement companyInList = waitMed.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//p[normalize-space()='" + finalCompany + "']")));
		companyInList.click();

		testcase.log(Status.PASS, "Company Selected → " + finalCompany);

	}

//	public static void addUserAndLoginDetails(ITestContext context) throws Exception {
//
//		waitOverlayGone();
//
//		// 1️ Open Add User modal
//		waitMed.until(ExpectedConditions.elementToBeClickable(page.clickFirstname));
//		page.clickFirstname.click();
//		testcase.log(Status.INFO, "Clicked First Name field to open Add User modal");
//
//		waitOverlayGone();
//		waitMed.until(ExpectedConditions.elementToBeClickable(page.addUser));
//		page.addUser.click();
//		testcase.log(Status.INFO, "Clicked 'Add User' to open new customer modal");
//
//		// 2️ Add new customer info
//		Add_customer_info.Add_New_Customer_info(context);
//		testcase.log(Status.INFO, "New customer info added");
//
//		// 3 Click outside the modal to dismiss
//		actions.moveByOffset(50, 50).click().build().perform();
//		testcase.log(Status.INFO, "Clicked outside modal to close it");
//
//		// 5️ Load properties and decrement first/last name FROM Add_conatct2.properties
//		Properties prop2 = new Properties();
//		try (FileInputStream fis = new FileInputStream("src/main/resources/Add_conatct2.properties")) {
//			prop2.load(fis);
//		}
//
//		// Source values (e.g., AutomationL312, Team U891)
//		String rawFirstName = prop2.getProperty("firstname"); // AutomationL312
//		String rawLastName = prop2.getProperty("lastname"); // Team U891
//
//		// Split into prefix + number and decrement ONCE
//		String firstNamePrefix = rawFirstName.replaceAll("[0-9]", ""); // AutomationL
//		int firstNameNum = Integer.parseInt(rawFirstName.replaceAll("[^0-9]", "")); // 312
//		String firstName = firstNamePrefix + (firstNameNum - 1); // AutomationL311
//
//		String lastNamePrefix = rawLastName.replaceAll("[0-9]", ""); // Team U
//		int lastNameNum = Integer.parseInt(rawLastName.replaceAll("[^0-9]", "")); // 891
//		String lastName = lastNamePrefix + (lastNameNum - 1); // Team U890
//
//		testcase.log(Status.INFO, "Select firstname and lastname : " + firstName + " " + lastName);
//
//		// == store firstname & lastname into TradeUser.properties ==
////		try {
////			Properties tradeProps = new Properties();
////			File file = new File("src/main/resources/TradeUser.properties");
////
////			if (file.exists()) {
////				FileInputStream fis2 = new FileInputStream(file);
////				tradeProps.load(fis2);
////				fis2.close();
////			}
////
////			// store the ALREADY decremented values
////			tradeProps.setProperty("firstName", firstName);
////			tradeProps.setProperty("lastName", lastName);
////
////			FileOutputStream fos2 = new FileOutputStream(file);
////			tradeProps.store(fos2, "Updated firstName & lastName (decremented once from Add_conatct2)");
////			fos2.close();
////
////			testcase.log(Status.PASS,
////					"Stored first & last name in TradeUser.properties: " + firstName + " " + lastName);
////
////		} catch (Exception ex) {
////			testcase.log(Status.FAIL, "Failed to store first/last name: " + ex.getMessage());
////		}
//
//		// 6️ Type first name and select previous user using the SAME values
//		waitMed.until(ExpectedConditions.elementToBeClickable(page.clickFirstname));
//		page.clickFirstname.click();
//		page.clickFirstname.clear();
//		page.clickFirstname.sendKeys(firstName);
//
//		By fullNameBy = By.xpath("//div[contains(@class,'appdynamicontactinfo')]//p[normalize-space()='" + firstName
//				+ " " + lastName + "']");
//
//		Thread.sleep(2000); // wait for list to populate
//
//		WebElement option = waitLong.until(ExpectedConditions.visibilityOfElementLocated(fullNameBy));
//		try {
//			option.click();
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			actions.moveToElement(option).pause(Duration.ofMillis(500)).click().build().perform();
//		}
//
//		// 7 Generate random loginId and fill login details
//		Thread.sleep(2000);
//
//		Properties cred = TradePortal.TradeUser_random_modify();
//
//		WebElement loginIdField = waitLong.until(ExpectedConditions.elementToBeClickable(page.loginId));
//		loginIdField.clear();
//		loginIdField.sendKeys(cred.getProperty("loginId"));
//
//		WebElement passwordField = waitLong.until(ExpectedConditions.elementToBeClickable(page.password));
//		passwordField.clear();
//		passwordField.sendKeys(tradeUserPropertyFile().getProperty("password"));
//
//		WebElement confirmField = waitLong.until(ExpectedConditions.elementToBeClickable(page.confirmPassword));
//		confirmField.clear();
//		confirmField.sendKeys(tradeUserPropertyFile().getProperty("password"));
//
//		waitLong.until(ExpectedConditions.elementToBeClickable(page.save)).click();
//
//		testcase.log(Status.PASS, "Login details saved for random loginId: " + cred.getProperty("loginId"));
//
//		// === Update TradeUser.properties with new loginId ===
////		try {
////			Properties tradeProps = new Properties();
////			File file = new File("src/main/resources/TradeUser.properties");
////
////			FileInputStream fis = new FileInputStream(file);
////			tradeProps.load(fis);
////			fis.close();
////
////			// Update only loginId field
////			tradeProps.setProperty("loginId", cred.getProperty("loginId"));
////
////			FileOutputStream fos = new FileOutputStream(file);
////			tradeProps.store(fos, "Updated loginId after trade user creation");
////			fos.close();
////
////			testcase.log(Status.PASS, "Updated loginId in TradeUser.properties -> " + cred.getProperty("loginId"));
////
////		} catch (Exception ex) {
////			testcase.log(Status.FAIL, "Error updating loginId in TradeUser.properties: " + ex.getMessage());
////		}
//
//		File tradeFile = new File("src/main/resources/TradeUser.properties");
//		Properties tradeProps = new Properties();
//
//		if (tradeFile.exists()) {
//			try (FileInputStream fis = new FileInputStream(tradeFile)) {
//				tradeProps.load(fis);
//			}
//		}
//
//		tradeProps.setProperty("firstName", firstName);
//		tradeProps.setProperty("lastName", lastName);
//		tradeProps.setProperty("loginId", cred.getProperty("loginId"));
//
//		try (FileOutputStream fos = new FileOutputStream(tradeFile)) {
//			tradeProps.store(fos, "Updated Trade User details (name + loginId)");
//		}
//
//		testcase.log(Status.PASS, "TradeUser.properties updated → " + firstName + " " + lastName + " | loginId: "
//				+ cred.getProperty("loginId"));
//
//		// 8 Search newly created loginId
//		Thread.sleep(2000);
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(page.loginSearch)).click();
//			Thread.sleep(1000);
//			page.loginSearch.clear();
//			Thread.sleep(2000);
//			page.loginSearch.sendKeys(cred.getProperty("loginId"));
//			testcase.log(Status.INFO, "Searched for newly created loginId: " + cred.getProperty("loginId"));
//		} catch (Exception e) {
//			actions.moveToElement(page.loginSearch).pause(Duration.ofMillis(500)).click().build().perform();
//			Thread.sleep(1000);
//			page.loginSearch.clear();
//			Thread.sleep(2000);
//			page.loginSearch.sendKeys(cred.getProperty("loginId"));
//			testcase.log(Status.INFO, "Searched for newly created loginId: " + cred.getProperty("loginId"));
//		}
//		Thread.sleep(4000);
//	}

	public static void addUserAndLoginDetails(ITestContext context) throws Exception {

		waitOverlayGone();

		// 1️ Open Add User modal
		waitMed.until(ExpectedConditions.elementToBeClickable(page.clickFirstname)).click();
		testcase.log(Status.INFO, "Clicked First Name field to open Add User modal");

		waitOverlayGone();
		waitMed.until(ExpectedConditions.elementToBeClickable(page.addUser)).click();
		testcase.log(Status.INFO, "Clicked 'Add User' to open new customer modal");

		// 2️ Add new customer info
		Add_customer_info.Add_New_Customer_info(context);
		testcase.log(Status.INFO, "New customer info added");

		// 3 Click outside modal
		actions.moveByOffset(50, 50).click().build().perform();
		testcase.log(Status.INFO, "Clicked outside modal to close it");

		// 4️ Read Add_conatct2.properties
		Properties prop2 = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/Add_conatct2.properties")) {
			prop2.load(fis);
		}

		String rawFirstName = prop2.getProperty("firstname");
		String rawLastName = prop2.getProperty("lastname");

		String firstName = rawFirstName.replaceAll("[0-9]", "")
				+ (Integer.parseInt(rawFirstName.replaceAll("[^0-9]", "")) - 1);

		String lastName = rawLastName.replaceAll("[0-9]", "")
				+ (Integer.parseInt(rawLastName.replaceAll("[^0-9]", "")) - 1);

		testcase.log(Status.INFO, "Using Name → " + firstName + " " + lastName);

		// 5️ Select user
		Thread.sleep(500);
		page.clickFirstname.click();
		page.clickFirstname.clear();
		Thread.sleep(500);
		page.clickFirstname.sendKeys(firstName);

		By fullNameBy = By.xpath("//div[contains(@class,'appdynamicontactinfo')]//p[normalize-space()='" + firstName
				+ " " + lastName + "']");

		WebElement option = waitLong.until(ExpectedConditions.visibilityOfElementLocated(fullNameBy));
		option.click();

		// 6️ Generate loginId
		Properties cred = TradePortal.TradeUser_random_modify();
		String loginId = cred.getProperty("loginId");

		// 7️ Fill login details
		waitLong.until(ExpectedConditions.elementToBeClickable(page.loginId)).sendKeys(loginId);
		page.password.sendKeys(tradeUserPropertyFile().getProperty("password"));
		page.confirmPassword.sendKeys(tradeUserPropertyFile().getProperty("password"));

		waitLong.until(ExpectedConditions.elementToBeClickable(page.save)).click();

		// 🔑 IMPORTANT: wait until save completes
		Thread.sleep(3000);

		testcase.log(Status.PASS, "Login details saved → " + loginId);

		// ======================================================
		// ✅ STORE TradeUser.properties (SAFE & FINAL)
		// ======================================================
		File tradeFile = new File("src/main/resources/TradeUser.properties");
		Properties tradeProps = new Properties();

		// Load existing
		if (tradeFile.exists()) {
			try (FileInputStream fis = new FileInputStream(tradeFile)) {
				tradeProps.load(fis);
			}
		}

		// Update values
		tradeProps.setProperty("firstName", firstName);
		tradeProps.setProperty("lastName", lastName);
		tradeProps.setProperty("loginId", loginId);

		// Save safely
		try (FileOutputStream fos = new FileOutputStream(tradeFile, false)) {
			tradeProps.store(fos, "Updated TradeUser after user creation");
			fos.flush();
		}

		// 8️ Search loginId
		page.loginSearch.clear();
		page.loginSearch.sendKeys(loginId);

		Thread.sleep(4000);
	}

	public static void loginTradeUserPortal() throws IOException, InterruptedException {

		testcase.log(Status.INFO, "Logging into Trade User Portal to verify job creation");
		Properties tradeProp = TradePortal.loadTradeUserProperties();
		String loginId = tradeProp.getProperty("loginId");
		String password = tradeProp.getProperty("password");

		testcase.log(Status.INFO, "Opened Trade User Portal login page in new tab");

		// Switch to new tab
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));
		testcase.log(Status.INFO, "Switched to Trade User portal tab");

		waitOverlayGone();

		waitMed.until(ExpectedConditions.elementToBeClickable(page.onlineUsername)).sendKeys(loginId);
		waitMed.until(ExpectedConditions.elementToBeClickable(page.onlinePassword)).sendKeys(password);
		testcase.log(Status.PASS, "Entered login credentials for user: " + loginId);

		waitOverlayGone();
		// Click login safely
		try {
			waitMed.until(ExpectedConditions.elementToBeClickable(page.onlineLogin));
			page.onlineLogin.click(); // normal click
			testcase.log(Status.PASS, "Clicked login button");

		} catch (ElementClickInterceptedException e) {
			System.out.println("Login button click intercepted, using JS fallback");
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", page.onlineLogin);
			testcase.log(Status.WARNING, "Login button clicked via JS fallback");

		}

	}

	public static void switchToWindowWithTitle(String partialTitle) {
		for (String handle : driver.getWindowHandles()) {
			driver.switchTo().window(handle);
			if (driver.getTitle().contains(partialTitle)) {
				testcase.log(Status.INFO, "Switched to window: " + driver.getTitle());
				break;
			}
		}
	}

	public static void jobCreationTradeUserPortal() throws InterruptedException, IOException {

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(page.dashletList));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.dashletList)).click();
			testcase.log(Status.PASS, "Clicked dashboard's dropdown list");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.dashletList)).click();
			testcase.log(Status.WARNING, "Clicked dropdown list of dashboard from catch block");
		}

		// Wait until all dropdown options are visible under cdk-drop-list
		List<WebElement> options = wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.xpath("//*[contains(@id,'cdk-drop-list')]//mat-option")));

		// Step 1: Scroll and capture all texts
		List<String> optionTexts = new ArrayList<>();

		for (WebElement option : options) {
			// Scroll into view to make sure option is rendered
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", option);
			Thread.sleep(300); // Small delay to stabilize the scroll

			String text = option.getText().trim();

			if (!text.isEmpty()) {
				optionTexts.add(text);
				System.out.println("Dropdown Option: " + text);
				testcase.log(Status.INFO, "Dropdown Option captured: " + text);
			}
		}

		// Step 2: Log all options together
		testcase.log(Status.PASS, "✅ Total dropdown options found: " + optionTexts.size());
		testcase.log(Status.PASS, "📋 Dropdown values: " + optionTexts);

		Thread.sleep(2000);
		WebElement clickOutside = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'Dashboard Views')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickOutside)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(clickOutside).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		AddProductOnline.allJobs();

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='pills-tab']")));

		WebElement unsubmittab = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//a[normalize-space(text())='Unsubmitted jobs']")));

		try {
			wait.until(ExpectedConditions.visibilityOf(unsubmittab));
			wait.until(ExpectedConditions.elementToBeClickable(unsubmittab)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(unsubmittab)).click();
		}

		Thread.sleep(2000);
		WebElement totalrecVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//mat-tab-body[contains(@class,'mat-tab-body-active')]//div[contains(@class,'mat-tab-body-content')]")));

		wait.until(ExpectedConditions.visibilityOf(totalrecVisible));

		Thread.sleep(5000);
		wait.until(ExpectedConditions.visibilityOf(page.totalrecord));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.totalrecord)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(page.totalrecord).pause(Duration.ofMillis(500)).click().build().perform();
		}

		WebElement totalValue = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'totalclass')]//label)[2]")));

		// Wait until the text actually contains a digit (ensures dynamic text like "3"
		// is rendered)
		wait.until(driver -> totalValue.getText().matches(".*\\d+.*"));

		String totalRecordText = totalValue.getText().trim();
		// System.out.println("Raw total record text: " + totalRecordText);

		// Extract only digits
		String totalRecordCount = totalRecordText.replaceAll("[^0-9]", "");
		// System.out.println("Total record count found: " + totalRecordCount);

		testcase.log(Status.INFO, "Fetched total record count: " + totalRecordCount);

//		// Save to properties
//		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
//			tradeUserProps.setProperty("totalRecordCount", totalRecordCount);
//			tradeUserProps.store(fos, "Updated total record count from jobCreationTradeUserPortal");
//			testcase.log(Status.PASS, "✅ Total record count saved in TradeUser.properties: " + totalRecordCount);
//		}

		// ==============================
		// ✅ SAFE STORE totalRecordCount
		// ==============================
		try {
			Properties tradeProps = new Properties();

			// 1️⃣ LOAD existing file
			try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
				tradeProps.load(fis);
			}

			// 2️⃣ UPDATE only required key
			tradeProps.setProperty("totalRecordCount", totalRecordCount);

			// 3️⃣ STORE back (preserves all previous values)
			try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
				tradeProps.store(fos, "Updated total record count from jobCreationTradeUserPortal");
				fos.flush();
			}

			testcase.log(Status.PASS, "✅ Total record count saved safely in TradeUser.properties: " + totalRecordCount);

		} catch (IOException e) {
			testcase.log(Status.FAIL, "❌ Failed to store totalRecordCount: " + e.getMessage());
			throw e;
		}

		Thread.sleep(2000);
		// Locate the plus button using your global wait
		By plusBy = By.xpath("//*[contains(@class,'add')]//i[contains(@class,'fa-plus')]");
		WebElement plus = waitLong.until(ExpectedConditions.visibilityOfElementLocated(plusBy));

		// Wait until it’s visible and not hidden
		waitLong.until(driver -> !plus.getAttribute("class").contains("d-none"));

		// Click safely using Actions and JS fallback
		try {
			waitLong.until(ExpectedConditions.elementToBeClickable(plus));
			actions.moveToElement(plus).click().build().perform();
			testcase.log(Status.PASS, "Clicked plus button to add new job");
		} catch (ElementClickInterceptedException e) {
			actions.moveToElement(plus).pause(Duration.ofMillis(500)).click().build().perform();
			testcase.log(Status.WARNING, "Plus button clicked via actions");
		}

		waitOverlayGone();

		Thread.sleep(3000);

		// Wait until the input field is visible
		WebElement input = waitLong.until(ExpectedConditions.visibilityOf(page.inputField));

		// Wait until the value attribute is not empty
		waitLong.until(driver -> !input.getAttribute("value").trim().isEmpty());

		// Get actual job reference
		String actualText = input.getAttribute("value").trim();
		testcase.log(Status.INFO, "Extracted job reference: " + actualText);

		// 🔍 Parse the actual job reference
		String[] parts = actualText.split("-");
		if (parts.length >= 2) {
			String namePart = parts[0].trim(); // e.g., "Team Z830 AutomationO204"
			String companyPart = parts[1].trim(); // e.g., "Laraveltest A964"

			// Split namePart into lastname and firstname
			int splitIndex = namePart.lastIndexOf(" ");
			if (splitIndex == -1) {
				testcase.log(Status.FAIL, "Unable to parse name from job reference: " + namePart);
				throw new IllegalStateException("Invalid name format in job reference");
			}

			String lastname = namePart.substring(0, splitIndex).trim(); // "Team Z830"
			String firstname = namePart.substring(splitIndex + 1).trim(); // "AutomationO204"

			// Assign to global variables if needed
			Add_customer_info.firstname = firstname;
			Add_customer_info.lastname = lastname;
			decrementedCompany = companyPart;

			testcase.log(Status.INFO, "Parsed Firstname: " + firstname);
			testcase.log(Status.INFO, "Parsed Lastname: " + lastname);
			testcase.log(Status.INFO, "Parsed Company: " + companyPart);

			// ✅ Build expected job reference
			String expectedText = lastname + " " + firstname + "-" + companyPart;

			// ✅ Compare and validate
			if (actualText.equalsIgnoreCase(expectedText)) {
				testcase.log(Status.PASS, "Job details are displayed correctly: " + actualText);
			} else {
				System.out.println("Job details mismatch! Actual: " + actualText + ", Expected: " + expectedText);
				testcase.log(Status.FAIL,
						"Job details mismatch! Actual: " + actualText + ", Expected: " + expectedText);

			}

		} else {
			testcase.log(Status.FAIL, "Unexpected job reference format: " + actualText);
			throw new IllegalStateException("Unable to parse job reference string");
		}
	}

	public static void logoutUserLive() throws InterruptedException, IOException {

		Thread.sleep(2000);

		WebElement profileMenu = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'companyname')]//a")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
		}

		WebElement logoutBtn = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='logout']/ancestor::button")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
			testcase.log(Status.PASS, "Clicked logout button profile menu");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
			testcase.log(Status.INFO, "Clicked logout button profile menu from catch block");

		}

		testcase.log(Status.INFO, "Logout successful, preparing to close tab...");

		Thread.sleep(2000);

		// close the current tab
		driver.close();

		// switch to previous remaining tab

		Set<String> allTabs = driver.getWindowHandles();

		if (!allTabs.isEmpty()) {
			String remainingTab = allTabs.iterator().next();
			driver.switchTo().window(remainingTab);

			// get the current url for verification
			String currentUrl = driver.getCurrentUrl();
			testcase.log(Status.INFO, "Switched to previous tab :" + currentUrl);

			Thread.sleep(3000);
			// navigate to trade portal login page
			driver.get("https://blindmatrixtradeportal.com/login/AUTESTING2");
			testcase.log(Status.INFO, "Navigated to the trade user portal successfully");
		}

	}

	public static void logoutUserTest() throws InterruptedException, IOException {

		Thread.sleep(3000);

		WebElement profileMenu = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'companyname')]//a")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
		}

		WebElement logoutBtn = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='logout']/ancestor::button")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
			testcase.log(Status.PASS, "Clicked logout button profile menu");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
			testcase.log(Status.INFO, "Clicked logout button profile menu from catch block");

		}

		testcase.log(Status.INFO, "Logout successful, preparing to close tab...");

		Thread.sleep(3000);

		// close the current tab
		driver.close();

		// switch to previous remaining tab

		Set<String> allTabs = driver.getWindowHandles();

		if (!allTabs.isEmpty()) {
			String remainingTab = allTabs.iterator().next();
			driver.switchTo().window(remainingTab);

			// get the current url for verification
			String currentUrl = driver.getCurrentUrl();
			testcase.log(Status.INFO, "Switched to previous tab :" + currentUrl);

			Thread.sleep(3000);
			// navigate to trade portal login page

			driver.get("https://blindmatrix.in/onlineorderfinaltesting/login/AMMOLITE");

			// driver.get("https://blindmatrix.in/onlineordertestingsource/login/AMMOLITE");

			testcase.log(Status.INFO, "Navigated to the trade user portal successfully");
		}

	}

//	public static void checkEnvAndLogout() throws Exception {
//
//		String env = ConfigReader.get("environment").toUpperCase();
//
//		switch (env) {
//		case "LIVE":
//			logoutUserLive();
//			break;
//
//		case "TEST":
//			logoutUserTest();
//			break;
//
//		case "LOCAL":
//            
//			break;
//
//		default:
//			throw new Exception("Invalid environment in config.properties");
//		}
//
//	}

	public static void checkEnvAndLogout() throws Exception {

		String env = ConfigReader.get("environment").toUpperCase();

		switch (env) {
		case "LIVE":
		case "TEST":
		case "LOCAL":
			logoutAndNavigateOnlineOrder();
			break;

		default:
			throw new Exception("Invalid environment in config.properties");
		}
	}

	public static void logoutAndNavigateOnlineOrder() throws Exception {

		Thread.sleep(2000);

		WebElement profileMenu = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'companyname')]//a")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
		}

		WebElement logoutBtn = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//mat-icon[normalize-space()='logout']/ancestor::button")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
			testcase.log(Status.PASS, "Clicked logout button");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
		}

		testcase.log(Status.INFO, "Logout successful, preparing to close tab...");

		Thread.sleep(2000);

		driver.close();

		Set<String> allTabs = driver.getWindowHandles();

		if (!allTabs.isEmpty()) {

			String remainingTab = allTabs.iterator().next();
			driver.switchTo().window(remainingTab);

			String currentUrl = driver.getCurrentUrl();
			testcase.log(Status.INFO, "Switched to previous tab → " + currentUrl);

			Thread.sleep(2000);

			// 🔥 Use dynamic URL
			String onlineOrderUrl = getOnlineOrderUrl();

			driver.get(onlineOrderUrl);

			testcase.log(Status.INFO, "Navigated to Online Order portal → " + onlineOrderUrl);
		}
	}


//	public static String getOnlineOrderUrl() throws IOException {
//
//	    String env = ConfigReader.get("environment").toUpperCase();
//
//	    String baseUrl = "";
//	    String company = "";
//
//	    if (env.equals("TEST")) {
//	        baseUrl = ConfigReader.get("TEST_URL");   // https://blindmatrix.in/finaltesting/login
//	        company = ConfigReader.get("TEST_COMPANY");
//
//	    } else if (env.equals("LIVE")) {
//	        baseUrl = ConfigReader.get("LIVE_URL");   // https://blindmatrix.software/dashboard
//	        company = ConfigReader.get("LIVE_COMPANY");
//
//	    } else if (env.equals("LOCAL")) {
//	        baseUrl = ConfigReader.get("LOCAL_URL");
//	        company = ConfigReader.get("LOCAL_COMPANY");
//	    }
//
//	    // 🔥 Extract environment part (finaltesting / testingsource)
//	    String envPart = baseUrl.split(".in/")[1].split("/")[0];
//
//	    // 🔥 Build final URL
//	    String finalUrl = "https://blindmatrix.in/onlineorder" + envPart + "/login/" + company;
//
//	    return finalUrl;
//	}


	public static String getOnlineOrderUrl() throws IOException {

		String env = ConfigReader.get("environment").toUpperCase();

		String baseUrl = ConfigReader.get(env + "_URL");
		String company = ConfigReader.get(env + "_COMPANY");

		String finalUrl;

		if (baseUrl.contains("blindmatrix.in")) {

			// TEST / LOCAL
			String envPart = baseUrl.split(".in/")[1].split("/")[0];

			finalUrl = "https://blindmatrix.in/onlineorder" + envPart + "/login/" + company;

		} else {

			// LIVE
			finalUrl = "https://blindmatrixtradeportal.com/login/" + company;
		}

		return finalUrl;
	}

	public static Properties tradeUserPropertyFile() throws IOException {
		File f = new File("src/main/resources/TradeUser.properties");
		Properties propertyFile = new Properties();
		try (FileInputStream fis = new FileInputStream(f)) {
			propertyFile.load(fis);
		}
		return propertyFile;
	}

	public static Properties loadAddContactProps() throws IOException {
		File f = new File("src//main//resources//add_contact.properties");
		Properties prop = new Properties();
		try (FileInputStream fis = new FileInputStream(f)) {
			prop.load(fis);
		}
		return prop;
	}

	public static Properties loadRandomContactProps() throws IOException {
		File f = new File("src//main//resources//Add_conatct2.properties");
		Properties prop = new Properties();
		try (FileInputStream fis = new FileInputStream(f)) {
			prop.load(fis);
		}
		return prop;
	}

	public static void alternateaddress() {

		testcase = extents.createTest("Alternate address created - new and existing delivery address check");

	}

	public static void endCustomerAddress() throws InterruptedException {

		testcase = extents.createTest("End customer address functionality");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.billingaddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		}

		By additionalContactBy = By.xpath("//p[contains(@class,'additional_contact')]");

		boolean isHiddenBefore = wait.until(ExpectedConditions.invisibilityOfElementLocated(additionalContactBy));

		if (isHiddenBefore) {
			testcase.log(Status.PASS, "Additional Contact NOT visible before Save");
		} else {
			testcase.log(Status.FAIL, "❌ Additional Contact visible before Save");
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.mainsave));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.mainsave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.mainsave)).click();
		}
		testcase.log(Status.INFO, "Clicked Save button");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.billingaddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		}

		boolean isVisibleAfter = false;

		try {
			WebElement additionalContact = new WebDriverWait(driver, Duration.ofSeconds(5))
					.until(ExpectedConditions.visibilityOfElementLocated(additionalContactBy));

			isVisibleAfter = additionalContact.isDisplayed();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].style.border='3px solid red'", additionalContact);

			Thread.sleep(500);

			js.executeScript("arguments[0].style.border=''", additionalContact);

			testcase.log(Status.PASS, "Additional Contact section highlighted after save");

		} catch (TimeoutException e) {
			isVisibleAfter = false;
		}

		if (isVisibleAfter) {
			testcase.log(Status.PASS, "Additional Contact section appeared after Save");
		} else {
			testcase.log(Status.FAIL, " Additional Contact section did NOT appear after Save");
		}

		By sliderContainerBy = By.xpath("//*[@class='slidesticky']");

		WebElement sliderContainer = null;

		for (int i = 0; i < 10; i++) {

			List<WebElement> elements = driver.findElements(sliderContainerBy);

			if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

				sliderContainer = elements.get(0);

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
						sliderContainer);

				testcase.log(Status.PASS, "Slider section found and aligned");
				break;
			}

			// 🔥 Scroll down gradually
			((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");

			Thread.sleep(300);
		}
		Thread.sleep(2000);

		By altCustomerAddressBy = By.xpath(
				"//*[contains(@class,'slider') and contains(@class,'round')]//span[text()='Alternative customer address']");

		boolean isSliderPresent = false;

		try {
			WebElement sliderText = new WebDriverWait(driver, Duration.ofSeconds(5))
					.until(ExpectedConditions.visibilityOfElementLocated(altCustomerAddressBy));

			isSliderPresent = sliderText.isDisplayed();

		} catch (TimeoutException e) {
			isSliderPresent = false;
		}

		if (isSliderPresent) {
			testcase.log(Status.PASS, "Alternative customer address slider is present");
		} else {
			testcase.log(Status.WARNING, "Alternative customer address slider is NOT present");
		}

		if (!isSliderPresent) {

			testcase.log(Status.INFO, "Slider not visible — clicking Additional Contact to expand");

			// 🔥 Scroll before clicking (important)
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
					Online_Ordering_Page.additionalContact);

			try {
				wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.additionalContact)).click();
			} catch (Exception e) {
				actions.moveToElement(Online_Ordering_Page.additionalContact).pause(Duration.ofMillis(500)).click()
						.perform();
			}

			Thread.sleep(1000);

			try {
				WebElement sliderText = new WebDriverWait(driver, Duration.ofSeconds(5))
						.until(ExpectedConditions.visibilityOfElementLocated(altCustomerAddressBy));

				testcase.log(Status.PASS,
						"Alternative customer address slider appeared after expanding Additional Contact");

			} catch (TimeoutException e) {

				testcase.log(Status.INFO, "Slider still not visible — trying search fallback");

				By searchFieldBy = By.xpath("//input[@placeholder='Add additional contact']");

				WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(searchFieldBy));

				searchField.click();
				testcase.log(Status.INFO, "Clicked Additional Contact search field");

				Thread.sleep(1000);

				By altCustomerInfoBy = By.xpath("//span[text()='Alternative customer info']");

				try {
					WebElement altCustomer = wait
							.until(ExpectedConditions.visibilityOfElementLocated(altCustomerInfoBy));

					testcase.log(Status.PASS, "Alternative customer info is displayed");

					By descBy = By.xpath("//span[text()='Alternative customer info']//following::p[1]");

					WebElement description = wait.until(ExpectedConditions.visibilityOfElementLocated(descBy));

					String descText = description.getText().trim();

					// 🔹 Store in ArrayList
					List<String> customerDetails = new ArrayList<>();
					customerDetails.add(descText);

					testcase.log(Status.INFO, "Captured customer info → " + descText);

					if (!descText.equalsIgnoreCase("Data Not Found") && !descText.isEmpty()) {

						((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
								description);

						Thread.sleep(2000);
						try {
							wait.until(ExpectedConditions.elementToBeClickable(description)).click();
						} catch (Exception e1) {
							Thread.sleep(1000);
							actions.moveToElement(description).pause(Duration.ofMillis(300)).click().perform();
						}

						testcase.log(Status.PASS, "Clicked Alternative customer info description");

					} else {

						testcase.log(Status.WARNING, "Description has 'Data Not Found' — skipping click");

					}

					// testcase.log(Status.PASS, "Clicked Alternative customer info description");

				} catch (TimeoutException ex) {
					testcase.log(Status.FAIL, "Alternative customer info NOT found in search");
				}
			}

		} else {
			testcase.log(Status.INFO, "Slider already visible — skipping Additional Contact click");
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.mainsave));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.mainsave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.mainsave)).click();
		}
		testcase.log(Status.INFO, "Clicked Save button");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.billingaddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.additionalContact));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.additionalContact)).click();
		} catch (Exception e) {
			actions.moveToElement(Online_Ordering_Page.additionalContact).pause(Duration.ofMillis(500)).click()
					.perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.addplusbuttonaddition));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.addplusbuttonaddition)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.addplusbuttonaddition)).click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.endcustomeraddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.endcustomeraddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.endcustomeraddress)).click();
		}

	}

	public static void addingEndCustomerAddress() throws InterruptedException, IOException {

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.mainsave));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.mainsave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.mainsave)).click();
		}
		testcase.log(Status.INFO, "Clicked Save button");

		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.billingaddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.addplusbuttonaddition));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.addplusbuttonaddition)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.addplusbuttonaddition)).click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.endcustomeraddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.endcustomeraddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.endcustomeraddress)).click();
		}

		File propsFile = Paths.get("src", "main", "resources", "EndCustomerDetails.properties").toFile();
		Properties p = new Properties();

		try (FileInputStream in = new FileInputStream(propsFile)) {
			p.load(in);
		}

		// 🔹 Read values
		String title = p.getProperty("title");
		String company = p.getProperty("companyname");
		String firstName = p.getProperty("firstname");
		String surname = p.getProperty("surname");

		Thread.sleep(2000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Wait for modal/form
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Title']")));

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Title']"))).sendKeys(title);

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.companyname));
		wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//*[@id='custform']//input[@placeholder='Company Name']")))
				.sendKeys(company);

		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='custform']//input[@id='First Name']")))
				.sendKeys(firstName);

		Thread.sleep(1000);
		wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='custform']//input[@placeholder='Surname']")))
				.sendKeys(surname);

		testcase.log(Status.INFO, "Entered Company: " + company);
		testcase.log(Status.INFO, "Entered First Name: " + firstName);
		testcase.log(Status.INFO, "Entered Surname: " + surname);

		// 🔹 Increment for next run
		p.setProperty("companyname", bumpTrailingNumber(company));
		p.setProperty("firstname", bumpTrailingNumber(firstName));
		p.setProperty("surname", bumpTrailingNumber(surname));

		// 🔹 Save back to file
		try (FileOutputStream out = new FileOutputStream(propsFile)) {
			p.store(out, "Updated End Customer Details");
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.savebtnEndCustomer));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.savebtnEndCustomer)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.savebtnEndCustomer)).click();
		}

		testcase.log(Status.INFO, "Save button clicked successfully in End Customer Address section");

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.searchField));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.searchField)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.searchField)).click();
		}

		By endCustomerInfoBy = By.xpath("//span[text()='End customer info']");

		By descBy = By.xpath(
				"/html/body/app-root/main/section/app-job/div[3]/div/div[1]/div[1]/div/form/div/div[2]/div/div[2]/div[3]/div[2]/p");

		By sliderContainerBy = By.xpath("//*[@class='slidesticky']");

		By endCustomerAddressBy = By.xpath(
				"//*[contains(@class,'slider') and contains(@class,'round')]//span[text()='End customer address']");
		try {

			wait.until(ExpectedConditions.visibilityOfElementLocated(endCustomerInfoBy));

			WebElement description = wait.until(ExpectedConditions.visibilityOfElementLocated(descBy));

			String descText = description.getText().trim();

			testcase.log(Status.INFO, "End Customer Info Data → " + descText);

			if (!descText.equalsIgnoreCase("Data Not Found") && !descText.isEmpty()) {

				Thread.sleep(2000);
              
				try {
					wait.until(ExpectedConditions.elementToBeClickable(description)).click();
				} catch (Exception e) {
					Thread.sleep(1000);
					wait.until(ExpectedConditions.elementToBeClickable(description)).click();
				}

				testcase.log(Status.PASS, "Clicked End customer info description");

				boolean found = false;

				for (int i = 0; i < 10; i++) {

					// Check if target is visible
					List<WebElement> targetList = driver.findElements(endCustomerAddressBy);

					if (!targetList.isEmpty() && targetList.get(0).isDisplayed()) {

						((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
								targetList.get(0));

						testcase.log(Status.INFO, "Scrolled to End customer address slider");
						found = true;
						break;
					}

					// Scroll vertically
					((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");
				}

				if (!found) {
					testcase.log(Status.WARNING, "Could not scroll to End customer address slider directly");
				}

				// ================= VALIDATION =================
				boolean isSliderPresent;

				try {
					WebElement slider = new WebDriverWait(driver, Duration.ofSeconds(5))
							.until(ExpectedConditions.visibilityOfElementLocated(endCustomerAddressBy));

					isSliderPresent = slider.isDisplayed();

				} catch (TimeoutException e) {
					isSliderPresent = false;
				}

				if (isSliderPresent) {
					testcase.log(Status.PASS, "End customer address slider is present");

				} else {
					testcase.log(Status.FAIL, "End customer address slider NOT found");
				}

			} else {
				testcase.log(Status.WARNING, "Invalid data — skipping click and validation");
			}

		} catch (TimeoutException e) {
			testcase.log(Status.FAIL, "End customer info NOT found in dropdown");
		}
		
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.billingaddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		}
		
		
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.mainsave));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.mainsave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.mainsave)).click();
		}
		testcase.log(Status.INFO, "Clicked Save button");


	}
	
	
	public static void addNewAlternateAddress() throws InterruptedException {
		
	
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.billingaddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
		}
		
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.addplusbuttonaddition));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.addplusbuttonaddition)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.addplusbuttonaddition)).click();
		}
		
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.alternateAddress));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.alternateAddress)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.alternateAddress)).click();
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

	public static void clickWithRetry(By locator) {
		int attempts = 0;

		while (attempts < 2) {
			try {
				WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
				element.click();
				return;
			} catch (StaleElementReferenceException e) {
				attempts++;
			}
		}
	}

	private static String bumpTrailingNumber(String s) {
		String base = s.replaceAll("\\d+$", "");
		String digits = s.substring(base.length());
		int n = digits.isEmpty() ? 0 : Integer.parseInt(digits);
		return base + String.format("%03d", n + 1);
	}

}
