package OnlineOrderingPortal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.rmi.server.ExportException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;

import com.aventstack.extentreports.Status;

import Initilaizer.ConfigReader;
import Initilaizer.login_the_page;
import Job_form.Add_Job;
import Job_form.Ordering_page2_new;

public class Delete_Functionality extends login_the_page {

	private static Online_Ordering_Page page = PageFactory.initElements(driver, Online_Ordering_Page.class);
	private static Actions actions = new Actions(driver);
	public static JavascriptExecutor js = (JavascriptExecutor) driver;

	public static Properties tradeUserProps = new Properties();
	public static String loginId;
	public static String password;
	public static List<String> jobDetailsList = new ArrayList<>();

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
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(30));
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

	public static void delete_product() throws InterruptedException {

		testcase = extents.createTest("Delete functionality on all jobs");

		Thread.sleep(3000);
		// Common locator for all 'three dots' buttons
		By threeDotsLocator = By.xpath("//i[contains(@class,'fa-ellipsis-v')]/parent::button");

		Thread.sleep(1500);
		// Wait until at least one element is present
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(threeDotsLocator));

		// Get all currently available elements
		List<WebElement> allDots = driver.findElements(threeDotsLocator);
		System.out.println("Total 3-dot elements found in DOM: " + allDots.size());

		Thread.sleep(1500);
		// Filter only visible ones
		List<WebElement> visibleDots =
			    allDots.stream()
			           .filter(WebElement::isDisplayed)
			           .collect(Collectors.toList());
		System.out.println("Visible 3-dot elements: " + visibleDots.size());

		if (visibleDots.isEmpty()) {
			testcase.log(Status.FAIL, "❌ No visible 3-dot buttons found on the page.");
			throw new RuntimeException("No visible 3-dot elements to click.");
		}

		// Get the last visible 3-dot button
		WebElement lastDot = visibleDots.get(visibleDots.size() - 1);

		// Scroll into view (important if last element is off-screen)
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", lastDot);
		Thread.sleep(1000);

		// Safe click with retry to handle dynamic re-render
		int retries = 0;
		boolean clicked = false;
		while (retries < 3 && !clicked) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(lastDot)).click();
				testcase.log(Status.PASS, "✅ Clicked the last visible 3-dot button successfully.");
				clicked = true;
			} catch (StaleElementReferenceException e) {
				retries++;
				testcase.log(Status.WARNING, "Stale element on attempt " + retries + ", retrying...");
				Thread.sleep(1000);
				// Refresh the element reference
				List<WebElement> refreshedList =
				        driver.findElements(threeDotsLocator)
				              .stream()
				              .filter(WebElement::isDisplayed)
				              .collect(Collectors.toList());
				
				if (!refreshedList.isEmpty()) {
					lastDot = refreshedList.get(refreshedList.size() - 1);
				}
			} catch (Exception e) {
				retries++;
				testcase.log(Status.WARNING, "Unexpected click issue on attempt " + retries + ": " + e.getMessage());
				Thread.sleep(1000);
			}
		}

		if (!clicked) {
			testcase.log(Status.FAIL, "❌ Unable to click the last visible 3-dot button after retries.");
			throw new RuntimeException("Failed to click last visible 3-dot element.");
		}

		Thread.sleep(1000);
		WebElement deleteicon = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//a[contains(., 'Delete')]")));
		wait.until(ExpectedConditions.elementToBeClickable(deleteicon));
		deleteicon.click();

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.okbuttonDelete));
		wait.until(ExpectedConditions.elementToBeClickable(page.okbuttonDelete)).click();

	}

	public static void global_delete() throws InterruptedException {

		// Locator for all global product checkboxes

		Thread.sleep(3000);

		List<WebElement> checkboxes = driver.findElements(By.xpath("//div[@ref='eCheckbox']//input[@type='checkbox']"));
		System.out.println("Checkbox count found: " + checkboxes.size());

		if (!checkboxes.isEmpty()) {
			WebElement lastCheckbox = checkboxes.get(checkboxes.size() - 1);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", lastCheckbox);
			lastCheckbox.click();
			System.out.println("Clicked on last checkbox");
		} else {
			System.out.println("No checkboxes found!");
		}

		// clicking on three dots
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.globaldelthreedot));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.globaldelthreedot)).click();
			testcase.log(Status.PASS, "Clicked three dots globally for deleting the product");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.globaldelthreedot)).click();
		}

		// clicking on delete product for deleting globally
		wait.until(ExpectedConditions.visibilityOf(page.globalproductdel));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.globalproductdel)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.globalproductdel)).click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.okbuttonDelete));
		wait.until(ExpectedConditions.elementToBeClickable(page.okbuttonDelete)).click();

		Thread.sleep(1000);
		By saveBtnLocator = By.xpath("//button[@id='wholesave' and normalize-space(text())='Save']");
		safeClick(saveBtnLocator);
		testcase.log(Status.INFO, "Save button clicked from the main page");

	}

	public static void safeClick(By locator) {
		int attempts = 0;
		while (attempts < 5) {
			try {
				WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
				wait.until(ExpectedConditions.elementToBeClickable(element));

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

	public static void deletefunc(ITestContext context) throws Exception {
		priceDetails();
		addnotes();
//		alternateAddressVerify();
		delete_product();
		global_delete();
//		viewAccount();
//		checkEnvAndLogout();
//		checkForSubmittedJobs();
//		checkEnv(context);

	}

	public static void viewAccount() throws Exception {

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.threedotjobs));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.threedotjobs)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(page.threedotjobs).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.viewjobs));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.viewjobs)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(page.viewjobs).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(page.viewaccount));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.viewaccount)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(page.viewaccount).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Clicked on Account button ✔");

		// ---- Wait for new window and switch to the latest opened one ----
		String parentWindow = driver.getWindowHandle();

		// Wait until new window opens
		wait.until(d -> d.getWindowHandles().size() > 1);

		// Convert all windows to list (preserves order)
		ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());

		// Switch to the newest window (last in list)
		driver.switchTo().window(windows.get(windows.size() - 1));

		testcase.log(Status.PASS, "Switched to new window ✔ Title = " + driver.getTitle());

		Thread.sleep(2000);

		WebElement jobhistory = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[normalize-space(text())='Job History']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(jobhistory)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(jobhistory)).click();
		}

		Thread.sleep(2000);

		WebElement unsubmitjob = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//p[normalize-space(text())='Job History']//following::li[text()='Unsubmitted job']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(unsubmitjob)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(unsubmitjob)).click();
		}

		testcase.log(Status.INFO, "Clicked unsubmitted jobs from the job history");

		Thread.sleep(2000);

		WebElement addjob = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space(.)='Add job']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(addjob)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(addjob)).click();
		}

		Thread.sleep(2000);

		// Generate random 4 digit number
		Random random = new Random();
		int randomNum = 1000 + random.nextInt(9000); // ensures 4 digit

		// OR use timestamp for more uniqueness
		String uniqueValue = String.valueOf(System.currentTimeMillis()).substring(7);

		// Create names
		String randomLastName = "AutomationLast" + randomNum;
		String randomFirstName = "UserFirst" + randomNum;

		// Locate fields
		WebElement lastNameField = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='Last Name']")));

		WebElement firstNameField = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='First Name']")));

		Thread.sleep(1000);
		lastNameField.click();
		lastNameField.clear();
		lastNameField.sendKeys(randomLastName);

		Thread.sleep(1000);
		firstNameField.click();
		firstNameField.clear();
		firstNameField.sendKeys(randomFirstName);

		testcase.log(Status.INFO, "Entered Last Name → " + randomLastName);
		testcase.log(Status.INFO, "Entered First Name → " + randomFirstName);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.contactInfofield));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.contactInfofield)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(page.contactInfofield).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.mainsave));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.mainsave)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(page.mainsave).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(3000);
		WebElement submitBtn = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Submit']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(submitBtn).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		// Create local ArrayList
		// List<String> jobDetailsList = new ArrayList<>();

		// Capture Account Ref
		WebElement accountRefField = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//label[normalize-space()='Account Ref']/following::input[@type='text'][1]")));

		String accountRefValue = accountRefField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Captured Account Ref → " + accountRefValue);

		// Capture Job Ref No
		WebElement jobRefField = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//label[normalize-space()='Job Ref No']/following::input[@type='text'][1]")));

		String jobRefValue = jobRefField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Captured Job Ref No → " + jobRefValue);

		// Store in ArrayList
		jobDetailsList.add(accountRefValue);
		jobDetailsList.add(jobRefValue);

		testcase.log(Status.INFO, "Stored values in ArrayList → " + jobDetailsList);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.threedotjobs));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.threedotjobs)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(page.threedotjobs).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.viewjobs));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.viewjobs)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(page.viewjobs).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(page.viewaccount));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.viewaccount)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(page.viewaccount).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Clicked on Account button ✔");

		// ---- Wait for new window and switch to the latest opened one ----
		String parentWindow1 = driver.getWindowHandle();

		// Wait until new window opens
		wait.until(d -> d.getWindowHandles().size() > 1);

		// Convert all windows to list (preserves order)
		ArrayList<String> windows1 = new ArrayList<>(driver.getWindowHandles());

		// Switch to the newest window (last in list)
		driver.switchTo().window(windows1.get(windows1.size() - 1));

		testcase.log(Status.PASS, "Switched to new window ✔ Title = " + driver.getTitle());

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(page.jobhistory));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.jobhistory)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			actions.moveToElement(page.jobhistory).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(page.submitJobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.submitJobs)).click();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(page.submitJobs).pause(Duration.ofMillis(500)).click().build().perform();

		}

		// Get stored Job Ref No from ArrayList
		String storedJobRef = jobDetailsList.get(1);

		testcase.log(Status.INFO, "Searching Job Ref No in filter → " + storedJobRef);

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(page.jobreffilter));

		// Click filter field
		page.jobreffilter.click();

		// Clear if any existing value
		page.jobreffilter.clear();

		// Enter stored Job Ref No
		page.jobreffilter.sendKeys(storedJobRef);
		page.jobreffilter.sendKeys(Keys.ENTER);

		testcase.log(Status.PASS, "Entered Job Ref No in filter successfully → " + storedJobRef);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.clickSubmitThreedot));
		wait.until(ExpectedConditions.elementToBeClickable(page.clickSubmitThreedot)).click();
		testcase.log(Status.INFO, "Clicked three-dot menu for submitted job");

		Thread.sleep(800);
		wait.until(ExpectedConditions.visibilityOf(page.clickCopyJobsSubmitted));
		wait.until(ExpectedConditions.elementToBeClickable(page.clickCopyJobsSubmitted)).click();
		testcase.log(Status.INFO, "Clicked 'Copy job' from submitted job dropdown successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(page.mainsave));

		try {
			page.mainsave.click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(page.mainsave).pause(Duration.ofMillis(300)).click().build().perform();
		}

		testcase.log(Status.INFO, "Clicked 'Save' button");

		Thread.sleep(3000);
		// Wait for new copied Job Ref No field
		WebElement copyJobRefField = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//label[normalize-space()='Job Ref No']/following::input[@type='text'][1]")));

		String copyJobRefValue = copyJobRefField.getAttribute("value").trim();
		testcase.log(Status.INFO, "Captured Copied Job Ref No → " + copyJobRefValue);

		// Store in ArrayList as CopyJobRefNo
		jobDetailsList.add(copyJobRefValue);

	}

	public static void checkForSubmittedJobs() throws InterruptedException {

		testcase.log(Status.INFO, "Navigating to Submitted Jobs section");

		wait.until(ExpectedConditions.visibilityOf(page.clickAllJobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.clickAllJobs)).click();
		} catch (Exception e) {
			actions.moveToElement(page.clickAllJobs).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// ✅ Click Submitted Jobs tab
		WebElement submittedJobsTab = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Submitted jobs']")));

		submittedJobsTab.click();
		testcase.log(Status.INFO, "Clicked 'Submitted jobs' tab");

		// ✅ Safety check
		if (jobDetailsList.isEmpty()) {
			testcase.log(Status.FAIL, "Job details list is empty. Cannot fetch Copied Job Ref No.");
			return;
		}

		// ✅ Get Copied Job Ref No from global list
		String copyJobRefValue = jobDetailsList.get(jobDetailsList.size() - 1);

		testcase.log(Status.INFO, "Searching Copied Job Ref No in filter → " + copyJobRefValue);

		// ✅ Wait for filter input
		WebElement jobRefFilter = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-label='Job Ref No Filter Input']")));

		jobRefFilter.click();
		jobRefFilter.clear();
		jobRefFilter.sendKeys(copyJobRefValue);
		jobRefFilter.sendKeys(Keys.ENTER);

		testcase.log(Status.PASS, "Entered Copied Job Ref No in filter successfully → " + copyJobRefValue);
	}

	public static void checkEnvAndLogout() throws Exception {

		String env = ConfigReader.get("environment").toUpperCase();

		switch (env) {
		case "LIVE":
			logoutUserLive();
			Online_Order.verifyAndLoginTradeUser();
			break;

		case "TEST":
			logoutUserTest();
			Online_Order.verifyAndLoginTradeUser();
			break;

		case "LOCAL":

			break;

		default:
			throw new Exception("Invalid environment in config.properties");
		}

	}

	public static void logoutUserLive() throws InterruptedException {

		testcase.log(Status.INFO, "Initiating logout process");

		Thread.sleep(2000);

		// Click Profile Menu
		WebElement profileMenu = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(@class,'companyname')]//a")));

		profileMenu.click();
		testcase.log(Status.INFO, "Profile menu opened");

		// Click Logout
		WebElement logoutBtn = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//mat-icon[normalize-space()='logout']/ancestor::button")));

		logoutBtn.click();
		testcase.log(Status.PASS, "Clicked logout button successfully");

		Thread.sleep(2000);

		testcase.log(Status.INFO, "Closing all open windows one by one");

		// Get all window handles
		Set<String> allWindows = driver.getWindowHandles();

		// Convert to list for ordered handling
		List<String> windowList = new ArrayList<>(allWindows);

		for (int i = 0; i < windowList.size(); i++) {

			driver.switchTo().window(windowList.get(i));

			// If NOT last window → close it
			if (i != windowList.size() - 1) {

				testcase.log(Status.INFO, "Closing window → " + driver.getTitle());
				driver.close();

			} else {

				testcase.log(Status.INFO, "Last window retained → " + driver.getTitle());
			}
		}

		// Switch to the last remaining window
		driver.switchTo().window(windowList.get(windowList.size() - 1));

		Thread.sleep(1000);

		// Navigate to required URL
		driver.get("https://blindmatrixtradeportal.com/login/AUTESTING2");

		testcase.log(Status.PASS, "All windows closed and redirected to Trade Portal login page successfully");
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

			// driver.get("https://blindmatrix.in/onlineorderfinaltesting/login/AQBLINDS");

			// driver.get("https://blindmatrix.in/onlineorderfinaltesting/login/BMDEMOAUTOMATION");

			driver.get("https://blindmatrix.in/onlineorderfinaltesting/login/AMMOLITE");
			testcase.log(Status.INFO, "Navigated to the trade user portal successfully");
		}

	}

	public static void addnotes() throws InterruptedException {

		Thread.sleep(2000);

		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='notesshowmore']")));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='notesshowmore']")));

		Thread.sleep(2000);
		WebElement clickNotes = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[contains(@class,'activity_inner_contents')]//span[normalize-space()='Notes']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickNotes)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(clickNotes).pause(Duration.ofMillis(500)).click().build().perform();
		}

		testcase.log(Status.INFO, "Click notes from all activities");

		Thread.sleep(2000);
		WebElement addbtn = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//button[contains(@class, 'btndots add_activity')]")));
		wait.until(ExpectedConditions.visibilityOf(addbtn));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(addbtn)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(addbtn).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		WebElement addnotesdropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[contains(@class, 'activity-menu show')]//button[text()='Add notes']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(addnotesdropdown)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			actions.moveToElement(addnotesdropdown).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(3000);
		WebElement dropdown = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='addnotemodalelemfocus']")));

		Select select = new Select(dropdown);

		select.selectByVisibleText("System Notes");

		Thread.sleep(1500);

		WebElement description = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[contains(normalize-space(text()), 'Description')]//following::textarea[@placeholder='Description...']")));

		description.click();
		description.clear();
		description.sendKeys("This is an automated description message");

		Thread.sleep(1000);

		WebElement savebtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[contains(@class, 'modal-footer')]//button[contains(@class, 'Newsavebtn_Onchange')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(savebtn)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(savebtn).pause(Duration.ofMillis(500)).click().build().perform();
		}

	}

	public static void alternateAddressVerify() throws InterruptedException {

		testcase.log(Status.INFO, "Alternate address verified in the contact info");

		Thread.sleep(1000);
		By contactInfoSection = By.xpath("//button[normalize-space(text())='Contact Info']");

		try {
			wait.until(ExpectedConditions.elementToBeClickable(contactInfoSection)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			wait.until(ExpectedConditions.elementToBeClickable(contactInfoSection)).click();
		}

		Thread.sleep(1500);
		// XPath for the Additional Contacts text section
		WebElement additionalContact = driver.findElement(By.xpath("//*[contains(@class,'additional_contact')]"));

		// XPath for the <i> icon inside the Additional contact section
		WebElement toggleIcon = driver.findElement(By.xpath("//*[contains(@class,'additional_contact')]/i"));

		// Get class attribute of the icon (to check open/closed)
		String iconClass = toggleIcon.getAttribute("class").toLowerCase();

		System.out.println("Current icon state: " + iconClass);

		// CASE 1 – Already Open (icon showing UP)
		if (iconClass.contains("up")) {
			System.out.println("Additional contact section is already OPEN → Not clicking again");
			testcase.log(Status.INFO, "Additional contact already expanded");
		}
		// CASE 2 – Closed → Need to click to open
		else if (iconClass.contains("down")) {

			try {
				wait.until(ExpectedConditions.elementToBeClickable(additionalContact)).click();
			} catch (Exception e) {
				actions.moveToElement(additionalContact).pause(Duration.ofMillis(400)).click().build().perform();
			}

			testcase.log(Status.PASS, "Additional contact section expanded");
		}

		else {

			try {
				wait.until(ExpectedConditions.elementToBeClickable(additionalContact)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				actions.moveToElement(additionalContact).click().build().perform();
			}
		}

		Thread.sleep(1000);

		// Scroll only if a scrollable container exists
		try {
			// Locate scroll container (AG Grid viewport or any scrollable div)
			List<WebElement> scrollContainers = driver.findElements(By.xpath("//div[contains(@class,'slidesticky')]"));

			if (!scrollContainers.isEmpty()) {

				WebElement scrollContainer = scrollContainers.get(0);

				// Get total scrollable height + visible height
				long scrollHeight = ((Number) js.executeScript("return arguments[0].scrollHeight;", scrollContainer))
						.longValue();

				long clientHeight = ((Number) js.executeScript("return arguments[0].clientHeight;", scrollContainer))
						.longValue();

				// Scroll only if content exceeds visible area
				if (scrollHeight > clientHeight) {

					long targetScroll = scrollHeight; // ⬅️ SCROLL FULL TO BOTTOM (100%)

					js.executeScript("arguments[0].scrollTop = arguments[1];", scrollContainer, targetScroll);

					testcase.log(Status.INFO, "Scroller found → scrolled to 100% (full bottom)");

				} else {
					testcase.log(Status.INFO, "Scroller exists but content fits—scroll not needed.");
				}

			} else {
				testcase.log(Status.INFO, "No scroller found — skipping scroll");
			}

		} catch (Exception e) {
			testcase.log(Status.WARNING, "Error while scanning scroll container: " + e.getMessage());
		}

//		Thread.sleep(2000);
//		// 1) Click the three-dot menu
//		WebElement threeDot = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.xpath("//*[@id='headingOne2']//i[contains(@class,'fa-ellipsis-v')]")));
//		
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(threeDot)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(threeDot)).click();
//		}
//		
//
//		Thread.sleep(1000);
//		// 2) Wait for dropdown menu to appear
//		WebElement menuPanel = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.xpath("//div[contains(@class,'dropdown-menu') and contains(@class,'show')]")));
//
//		Thread.sleep(1500);
//		WebElement viewBtn = menuPanel.findElement(
//		        By.xpath(".//button[.//p[normalize-space()='View']]"));
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(viewBtn)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(viewBtn)).click();
//		}
//		
//		Thread.sleep(1500);
//		// 1) Scroll popup to 100%
//		WebElement scrollContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.xpath("//*[@id='custform']//div[contains(@class, 'setupHcontain')]")
//		));

		Thread.sleep(1500);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(contactInfoSection)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(contactInfoSection)).click();
		}

	}

	public static void priceDetails() throws InterruptedException, IOException {

		testcase = extents.createTest("Store Trade Price Details from Job Form");

		Thread.sleep(2000);
		WebElement showMore = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//*[text()='Price Details']//following::button[text()='Show more'])[1]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(showMore)).click();
		} catch (Exception e) {
			Thread.sleep(4000);
			wait.until(ExpectedConditions.elementToBeClickable(showMore)).click();
		}

		Thread.sleep(2000);
		WebElement scrollSection = driver.findElement(By.xpath("//*[contains(@class,'price_scroll')]"));

		// Scroll inside the element to 75% height
		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.55;", scrollSection);

		Thread.sleep(1500);

		// ========= READ UI VALUES =========
		String netPrice = driver.findElement(By.xpath("//*[@name='netprice']")).getAttribute("value")
				.replaceAll("[^0-9.]", "");

		String gst = driver.findElement(By.xpath("//*[@name='vatvalue']")).getAttribute("value").replaceAll("[^0-9.]",
				"");

		String grossPrice = driver.findElement(By.xpath("//*[@name='grosspricevalue']")).getAttribute("value")
				.replaceAll("[^0-9.]", "");

		testcase.log(Status.INFO, "UI Net Price : " + netPrice);
		testcase.log(Status.INFO, "UI GST       : " + gst);
		testcase.log(Status.INFO, "UI Gross     : " + grossPrice);

		// ========= STORE INTO PROPERTY FILE =========
		Properties prop = new Properties();
		File file = new File("src/main/resources/AlternatecontactAndPriceDetails.properties");

		// Load existing data if file already exists
		if (file.exists()) {
			FileInputStream fis = new FileInputStream(file);
			prop.load(fis);
			fis.close();
		}

		prop.setProperty("netpriceJobform", netPrice);
		prop.setProperty("gstJobform", gst);
		prop.setProperty("grosspriceJobform", grossPrice);

		FileOutputStream fos = new FileOutputStream(file);
		prop.store(fos, "Stored Job Form Price Details");
		fos.close();

		testcase.log(Status.PASS, "✔ Price details stored successfully in AlternatecontactAndPriceDetails.properties");
//
//		double ui_netPrice = Double.parseDouble(
//				driver.findElement(By.xpath("//*[@name='netprice']")).getAttribute("value").replaceAll("[^0-9.]", ""));
//
//		double ui_gst = Double.parseDouble(
//				driver.findElement(By.xpath("//*[@name='vatvalue']")).getAttribute("value").replaceAll("[^0-9.]", ""));
//
//		double ui_gross = Double.parseDouble(driver.findElement(By.xpath("//*[@name='grosspricevalue']"))
//				.getAttribute("value").replaceAll("[^0-9.]", ""));
//
//		testcase.log(Status.INFO, "UI → Net Price: " + ui_netPrice);
//		testcase.log(Status.INFO, "UI → GST: " + ui_gst);
//		testcase.log(Status.INFO, "UI → Gross Price: " + ui_gross);
//
//		// ------- READ FROM PROPERTY FILE -------
//		Properties p = new Properties();
//
//		FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties");
//		p.load(fis);
//		fis.close();
//
//		double savedNet = Double.parseDouble(p.getProperty("netprice"));
//		double savedGST = Double.parseDouble(p.getProperty("calculatedGST"));
//		double savedGross = Double.parseDouble(p.getProperty("grossprice"));
//
//		// ============= COMPARISON LOGS =============
//
//		// Net Price Check
//		if (ui_netPrice == savedNet)
//			testcase.log(Status.PASS, "✔ Net Price MATCHED → " + ui_netPrice);
//		else
//			testcase.log(Status.FAIL, "❌ Net Price MISMATCH → UI:" + ui_netPrice + " | Saved:" + savedNet);
//
//		// GST Check
//		if (ui_gst == savedGST)
//			testcase.log(Status.PASS, "✔ GST MATCHED → " + ui_gst);
//		else
//			testcase.log(Status.INFO, "❌ GST MISMATCH → UI:" + ui_gst + " | Saved:" + savedGST);
//
//		// Gross Price Check
//		if (ui_gross == savedGross)
//			testcase.log(Status.PASS, "✔ Gross Price MATCHED → " + ui_gross);
//		else
//			testcase.log(Status.INFO, "❌ Gross Price MISMATCH → UI:" + ui_gross + " | Saved:" + savedGross);
//
//		testcase.log(Status.INFO, "🔍 VALIDATION COMPLETE — UI values verified against stored reference.");

		Thread.sleep(2000);

		WebElement clickShowless = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[@id='pricedet']//following::button[text()='Show less']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(clickShowless)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(clickShowless).pause(Duration.ofMillis(500)).click().build().perform();
		}
		testcase.log(Status.INFO, "Clicked show less button after validating price details");

	}

//	public static void submitAndPaymentOptions() throws InterruptedException, FileNotFoundException, IOException
//	
//	{
//		
//		Thread.sleep(1000);
//		
//		WebElement submitbutton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'online_footer')]//button[text()='Submit']")));
//		
//		
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(submitbutton)).click();
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(submitbutton)).click();
//		}
//		
//		Thread.sleep(1500);
//		
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(normalize-space(text()),'Insufficient credit.')]")));
//		
//		
//		Thread.sleep(1000);
//		WebElement paynowbtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='modal-footer']//button[text()='Pay now']")));
//		
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(paynowbtn)).click();
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(paynowbtn)).click();
//		}
//		
//		Thread.sleep(2000);
//		
//		
//		// ===== 1. Read Pay Full Amount value from UI using your XPath =====
//		By payFullLocator = By.xpath("//label[normalize-space(text())='Pay full amount']/following::input[@type='text'][1]");
//
//		WebElement payFullInput = wait.until(ExpectedConditions.visibilityOfElementLocated(payFullLocator));
//		String payFullValue = payFullInput.getAttribute("value").trim();
//
//		testcase.log(Status.INFO, "Pay Full Amount value from UI = " + payFullValue + " ✔");
//		System.out.println("Pay Full Amount: " + payFullValue);
//
//		// ===== 2. Store it into TradeUser.properties =====
//		Properties prop = new Properties();
//
//		// Load existing properties
//		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
//		    prop.load(fis);
//		}
//
//		// Set new value
//		prop.setProperty("payfullamount", payFullValue);
//
//		// Save back to file
//		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
//		    prop.store(fos, "Updated Pay Full Amount from UI");
//		}
//
//		testcase.log(Status.PASS, "Pay Full Amount stored in TradeUser.properties ✔ Value = " + payFullValue);
//
//		
//		wait.until(ExpectedConditions.elementToBeClickable(page.radiopartpayment)).click();
//		testcase.log(Status.INFO, "✅ Part payment radio button clicked");
//
//		// ===== 1. Load properties =====
//		Properties prop = new Properties();
//		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
//		    prop.load(fis);
//		}
//
//		// ===== 2. Read values from file =====
//		double payFull = Double.parseDouble(prop.getProperty("payfullamount").replaceAll("[^0-9.]", ""));
//		double orderDeposit = Double.parseDouble(prop.getProperty("orderdepositpercent").replaceAll("[^0-9.]", ""));
//
//		// ===== 3. Subtract and round properly =====
//		double partPaymentVal = Math.round((payFull - orderDeposit) * 100.0) / 100.0;
//
//		// ===== 4. Store result back into properties =====
//		prop.setProperty("partpaymentval", String.valueOf(partPaymentVal));
//
//		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
//		    prop.store(fos, "Updated Part Payment Value");
//		}
//
//		testcase.log(Status.INFO, "Part Payment calculated = " + partPaymentVal + " ✔");
//		System.out.println("Part Payment: " + partPaymentVal);
//
//		
//	
//	}

	public static void submitAndPaymentOptions() throws InterruptedException, IOException {

		Thread.sleep(1000);

		// ---- Click Submit ----
		WebElement submitbutton = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[contains(@class, 'online_footer')]//button[text()='Submit']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(submitbutton)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(submitbutton)).click();
		}

		Thread.sleep(1500);

		// ---- Wait for insufficient credit message ----
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[contains(normalize-space(text()),'Insufficient credit.')]")));

		Thread.sleep(1000);

		// ---- Click Pay now ----
		WebElement paynowbtn = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[@class='modal-footer']//button[text()='Pay now']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(paynowbtn)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(paynowbtn)).click();
		}

		Thread.sleep(2000);

		// ---- LOAD PROPERTIES ONLY ONCE ----
		Properties prop = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			prop.load(fis);
		}

		// ---- Read Pay Full from UI ----
		By payFullLocator = By
				.xpath("//label[normalize-space(text())='Pay full amount']/following::input[@type='text'][1]");
		WebElement payFullInput = wait.until(ExpectedConditions.visibilityOfElementLocated(payFullLocator));
		String payFullValue = payFullInput.getAttribute("value").trim();

		double payFull = Double.parseDouble(payFullValue.replaceAll("[^0-9.]", ""));
		testcase.log(Status.INFO, "Pay Full Amount from UI = " + payFull);
		System.out.println("Pay Full Amount: " + payFull);

		// Store Pay Full into properties
		prop.setProperty("payfullamount", payFullValue);

		// ---- Get Order Deposit Percent from properties (already stored earlier) ----
		double orderDepositPercent = Double
				.parseDouble(prop.getProperty("orderdepositpercent").replaceAll("[^0-9.]", ""));
		testcase.log(Status.INFO, "Order Deposit % from properties = " + orderDepositPercent + "%");

		// ---- Click Part payment radio ----
		wait.until(ExpectedConditions.elementToBeClickable(page.radiopartpayment)).click();
		testcase.log(Status.INFO, "Part payment radio clicked ✔");

		Thread.sleep(1500);

		// ---- Read Part Payment value from UI ----
		By partPaymentLocator = By
				.xpath("//label[normalize-space(text())='Part payment']/following::input[@type='text'][1]");
		WebElement partPaymentInput = wait.until(ExpectedConditions.visibilityOfElementLocated(partPaymentLocator));
		String partPaymentUIVal = partPaymentInput.getAttribute("value").trim();

		double uiPartPayment = Double.parseDouble(partPaymentUIVal.replaceAll("[^0-9.]", ""));
		testcase.log(Status.INFO, "Part Payment from UI = " + uiPartPayment);

		// ---- Calculate % amount ----
		double calculatedPartPayment = Math.round((payFull * orderDepositPercent / 100.0) * 100.0) / 100.0;
		testcase.log(Status.INFO, "Calculated Part Payment = " + calculatedPartPayment);

		// ---- Compare ----
		if (Math.abs(calculatedPartPayment - uiPartPayment) <= 0.01) {
			testcase.log(Status.PASS,
					"✔ Part Payment Matched ✔ Calculated = " + calculatedPartPayment + " | UI = " + uiPartPayment);
		} else {
			testcase.log(Status.FAIL, "❌ Part Payment Mismatch ❌ Calculated = " + calculatedPartPayment + " | UI = "
					+ calculatedPartPayment);
		}

		// Store only calculated % amount into properties
		prop.setProperty("partpaymentval", String.valueOf(calculatedPartPayment));

		// ---- SAVE BACK ONLY ONCE ----
		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
			prop.store(fos, "Updated Part Payment (percentage amount) ✔");
		}

		testcase.log(Status.INFO,
				"Stored Part Payment % amount in TradeUser.properties ✔ Value = " + calculatedPartPayment);

		Thread.sleep(2000);

		WebElement proceedbtn = wait.until(ExpectedConditions.visibilityOf(page.proceedbutton));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(proceedbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(proceedbtn)).click();
		}

		Thread.sleep(2000);

		List<WebElement> frame = driver.findElements(By.xpath("//iframe[@class='stripe_checkout_app']"));

		System.out.println("Stripe frame count = " + frame.size());

		if (frame.size() >= 3) {
			driver.switchTo().frame(frame.get(2));
			System.out.println("Switched to 3rd Stripe frame ✔");
		} else {
			testcase.log(Status.SKIP, "Stripe payment frame not available ❌");
			return;
		}

		// driver.switchTo().frame(2);

		// Enter email after Pay Now
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
		WebElement emailInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("email")));
		emailInput.sendKeys("raaga@gmail.com");
		testcase.log(Status.PASS, "✅ Email entered successfully in Stripe popup");

		// Card Number
		WebElement cardInput = wait.until(ExpectedConditions.elementToBeClickable(page.cardvalue));
		testcase.log(Status.INFO, "Typing card number...");
		typeSlowly(cardInput, "4242424242424242");
		testcase.log(Status.PASS, "✅ Card number entered");

		// Expiry
		WebElement expiryInput = wait.until(ExpectedConditions.elementToBeClickable(page.expiryvalue));
		testcase.log(Status.INFO, "Typing expiry...");
		typeSlowly(expiryInput, "1226"); // Stripe auto adds slash
		testcase.log(Status.PASS, "✅ Expiry entered");

		// CVV
		WebElement cvvInput = wait.until(ExpectedConditions.elementToBeClickable(page.cvv));
		testcase.log(Status.INFO, "Typing CVV...");
		typeSlowly(cvvInput, "123");
		testcase.log(Status.PASS, "✅ CVV entered");

		// Pay Now button
		WebElement payBtn = wait.until(ExpectedConditions.elementToBeClickable(page.payamountbutton));
		payBtn.click();
		testcase.log(Status.PASS, "✅ Pay Now clicked");

		driver.switchTo().defaultContent();
		testcase.log(Status.PASS, "✅ Switched back to main DOM");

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

	public static void checkEnv(ITestContext context) throws Exception {

		String env = ConfigReader.get("environment").toUpperCase();

		switch (env) {
		case "LIVE":

			testcase.log(Status.SKIP, "Order deposit is skipped for live");
			break;

		case "TEST":

			orderDeposit();
			logout(context);
			Ordering_page2_new.Blind_fabric(context);
			Ordering_page2_new.onlinesaveDetails();
			submitAndPaymentOptions();
			break;

		case "LOCAL":

			break;

		default:
			throw new Exception("Invalid environment in config.properties");
		}

	}

	public static void logout(ITestContext context) throws Exception {

		Thread.sleep(2000);

		WebElement profileMenu = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'companyname')]//a")));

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

		// Wait for logout confirmation (if any spinner or redirect happens)
		Thread.sleep(3000);

		// Get all window handles
		Set<String> allWindows = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(allWindows);

		testcase.log(Status.INFO, "Total open tabs before closing: " + windowList.size());

		// Iterate through all open tabs
		for (int i = 0; i < windowList.size(); i++) {
			driver.switchTo().window(windowList.get(i));
			String currentUrl = driver.getCurrentUrl();
			testcase.log(Status.INFO, "Closing tab " + (i + 1) + " with URL: " + currentUrl);

			// If this is NOT the last tab, close it
			if (i < windowList.size() - 1) {
				driver.close();
				Thread.sleep(1000);
			}
			// If this is the LAST tab
			else {
				testcase.log(Status.INFO, "Last tab detected. Navigating to BlindMatrix login...");
				driver.get("https://blindmatrix.in/onlineorderfinaltesting/login/AQBLINDS");

				// driver.navigate().to("https://blindmatrix.in/testingsource/login");

			}
		}

		// driver.get("https://blindmatrix.in/onlineordertestingsource/login/AMMOLITE");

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

		Thread.sleep(2000);
		WebElement allJobs = wait.until(ExpectedConditions.visibilityOf(page.jobs));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(allJobs)).click();
		} catch (ElementClickInterceptedException e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(allJobs)).click();
		}

		Thread.sleep(2000);
		// ===== 1. Wait for the table and page to load properly =====
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.cssSelector("ag-grid-angular#online_alljob .ag-root-wrapper")));
		waitOverlayGone();
		Thread.sleep(3000);

		// ===== 1. Locate filter input safely =====
		By jobRefFilterLocator = By.xpath("//input[@aria-label='Job Ref No Filter Input']");
		List<WebElement> jobFilterList = driver.findElements(jobRefFilterLocator);

		// ===== 2. Read Job Ref number from property file =====
		Properties prop = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			prop.load(fis);
		}

		String jobrefno = prop.getProperty("jobrefno").trim();
		testcase.log(Status.INFO, "Job Ref No fetched from property file ✔ Value = " + jobrefno);

		// ===== 3. If filter is already visible → enter directly =====
		if (!jobFilterList.isEmpty() && jobFilterList.get(0).isDisplayed()) {

			testcase.log(Status.INFO, "Job Ref No filter input visible without scrolling ✔");

			WebElement jobInputFilter = jobFilterList.get(0);
			wait.until(ExpectedConditions.elementToBeClickable(jobInputFilter)).click();
			jobInputFilter.clear();
			jobInputFilter.sendKeys(jobrefno);

			testcase.log(Status.PASS, "Entered job ref number directly: " + jobrefno + " ✔");

		} else {

			// ===== 4. Scroll horizontally using JS if filter not visible initially =====
			testcase.log(Status.INFO, "Job Ref No filter not visible — performing horizontal scroll using JS...");

			WebElement secondScrollbar = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//*[contains(@class,'ag-body-horizontal-scroll-viewport')])[2]")));

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth * 0.35;", secondScrollbar);
			Thread.sleep(800);

			testcase.log(Status.INFO, "Scrolled horizontally to reveal Job Ref filter ✔");

			// ===== 5. Wait again for filter after scroll =====
			WebElement jobInputFilter = wait.until(ExpectedConditions.visibilityOfElementLocated(jobRefFilterLocator));
			wait.until(ExpectedConditions.elementToBeClickable(jobInputFilter)).click();
			jobInputFilter.clear();
			jobInputFilter.sendKeys(jobrefno);

			testcase.log(Status.PASS, "Entered job ref number after scrolling: " + jobrefno + " ✔");
		}

		Thread.sleep(2000);

		// ===== 1. Wait for the job ref link and click it =====
		By jobRefLinkLocator = By.xpath(
				"//div[@role='gridcell' and @col-id='Job Ref No']//a[normalize-space(text())='" + jobrefno + "']");

		WebElement jobRefLink = wait.until(ExpectedConditions.visibilityOfElementLocated(jobRefLinkLocator));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(jobRefLink)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(jobRefLink)).click();
		}

		testcase.log(Status.PASS, "Clicked Job Ref link ✔ Value = " + jobrefno);
//		System.out.println("Clicked job ref link");

		// ===== 2. Wait for new tab (if opens in new tab) and switch OR stay on same
		// page =====
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));

		testcase.log(Status.PASS, "Switched to the redirected page/tab successfully ✔");

		Thread.sleep(2000);
		WebElement plusicon = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'add')]//*[contains(@class, 'menuicon')]")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(plusicon)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(plusicon)).click();
		}

	}

	public static void orderDeposit() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Validating Order Deposit Toggle & Entering Percentage");

		Thread.sleep(2000);
		WebElement settings = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[@class='nav-head']/mat-toolbar-row/div/div[2]/a[2]/i")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(settings)).click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(settings)).click();
		}

		String parentWindow = driver.getWindowHandle();

		// 1️ Wait until a new tab opens
		wait.until(d -> d.getWindowHandles().size() > 1);

		// 2️ Switch ONLY ONCE to the tab whose title contains "BlindMatrix"
		for (String windowHandle : driver.getWindowHandles()) {
			driver.switchTo().window(windowHandle);

			String title = driver.getTitle();
			if (title != null && title.contains("BlindMatrix")) {
				break;
			}
		}

		System.out.println("Current window title: " + driver.getTitle());

		Thread.sleep(1000);

		waitOverlayGone();

		wait.until(ExpectedConditions.visibilityOf(page.tradeUserSetupLink));
		wait.until(ExpectedConditions.elementToBeClickable(page.tradeUserSetupLink));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
				page.tradeUserSetupLink);
		actions.moveToElement(page.tradeUserSetupLink).pause(Duration.ofMillis(100)).click().build().perform();

		testcase.log(Status.PASS, "Clicked Trade User Setup link");

		waitOverlayGone();
		wait.until(ExpectedConditions.visibilityOf(page.addTradeUser));

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.onlineorderingsetup));

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.onlineorderingsetup)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.onlineorderingsetup)).click();
		}

		testcase.log(Status.PASS, "Clicking Online ordering setup");

		Thread.sleep(2000);
		WebElement scrollContainer = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//*[@class='right_aside']//div[contains(@class,'general online_general')]")));
		wait.until(ExpectedConditions.elementToBeClickable(scrollContainer));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.50;", scrollContainer);

		Thread.sleep(2000);

		// ===== Step 1: Identify ON / OFF using given xpath =====
		List<WebElement> depositState = driver.findElements(
				By.xpath("//*[text()='Order deposit (%)']//following::div[3][contains(@class,'slider round')]//span"));

		String state = "";
		for (WebElement el : depositState) {
			if (el.isDisplayed()) {
				state = el.getText().trim().toLowerCase();
				break;
			}
		}

		WebElement toggle = driver.findElement(
				By.xpath("//*[text()='Order deposit (%)']//following::div[3][contains(@class,'slider round')]"));

		// ===== Step 2: Turn ON if OFF =====
		if (state.equals("off")) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(toggle)).click(); // faster than normal click
				testcase.log(Status.PASS, "Order Deposit was OFF → Turned ON");
			} catch (Exception e) {
				actions.moveToElement(toggle).pause(Duration.ofMillis(500)).click().build().perform();
				testcase.log(Status.INFO, "Toggle clicked using Actions backup");
			}
		} else {
			testcase.log(Status.INFO, "Order Deposit already ON ✔");
		}

		Thread.sleep(800);

		// ===== Step 3: Enter Random % Between 40–60 =====
		int randomPercent = 40 + new Random().nextInt(21); // 40 to 60 range

		Properties prop = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			prop.load(fis);
		}

		prop.setProperty("orderdepositpercent", String.valueOf(randomPercent));
		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
			prop.store(fos, "Updated Order Deposit Percent");
		}

		testcase.log(Status.INFO, "Random Order Deposit % stored in properties ✔ Value = " + randomPercent);

		WebElement input = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@formcontrolname='oos_orderdeposit']")));

		input.clear();
		input.sendKeys(String.valueOf(randomPercent));
		testcase.log(Status.PASS, "Order Deposit % entered → " + randomPercent);

		Thread.sleep(1500);
		By excludeCreditLimitCheckbox = By.xpath("//*[@formcontrolname='oos_excludecreditlimitcustomers']");

		WebElement checkbox = wait.until(ExpectedConditions.visibilityOfElementLocated(excludeCreditLimitCheckbox));

		// Check state and click only if NOT selected
		if (!checkbox.isSelected()) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
			} catch (Exception e) {
				Thread.sleep(800);
				wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
			}
			System.out.println("Checkbox was not selected → clicked now");
		} else {
			System.out.println("Checkbox already selected → no action taken");
		}

	}

}
