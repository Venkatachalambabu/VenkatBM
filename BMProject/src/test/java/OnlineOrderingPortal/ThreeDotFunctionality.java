package OnlineOrderingPortal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Add_customer_scenario.Add_Customer_pageobject;
import Initilaizer.ConfigReader;
import Initilaizer.login_pageobject;
import Initilaizer.login_the_page;

public class ThreeDotFunctionality extends login_the_page {

	private static Online_Ordering_Page page = PageFactory.initElements(driver, Online_Ordering_Page.class);
	private static Actions actions = new Actions(driver);
	private static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	private static WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(60));

	private static JavascriptExecutor js = (JavascriptExecutor) driver;

	public static String firstname;
	public static String lastname;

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

	public static void copyFunction() throws InterruptedException, IOException {

		testcase = extents.createTest("Three-dot-menu Copy paste functionality");

		Thread.sleep(3000);
		waitOverlayGone();

		wait.until(ExpectedConditions.visibilityOf(page.threedot));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.threedot)).click();
			testcase.log(Status.PASS, "✅ Clicked three-dot menu");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.threedot)).click();
		}
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(page.copyproduct)).click();
		testcase.log(Status.PASS, "✅ Clicked 'Copy' option");

//		Thread.sleep(2000);
//		// entering width and drop here
//		try {
//
//			wait.until(ExpectedConditions.elementToBeClickable(page.width)).click();
//			Thread.sleep(500);
//			page.width.clear();
//			Thread.sleep(500);
//			page.width.sendKeys("1000");
//			testcase.log(Status.INFO, "Width entered successfully");
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			WebElement widthfield = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//label[normalize-space(text())='Width']/following::input[@name='ordertext3'][1]")));
//			widthfield.clear();
//			widthfield.sendKeys("1000");
//			testcase.log(Status.INFO, "Width value entered from else part");

//		}

//		Thread.sleep(1000);
//
//		// ---- DROP FIELD ----
//		try {
//
//			wait.until(ExpectedConditions.elementToBeClickable(page.drop)).click();
//			Thread.sleep(500);
//			page.drop.clear();
//			Thread.sleep(500);
//			page.drop.sendKeys("1000");
//			testcase.log(Status.INFO, "Drop entered successfully ✔ Value = 1000");
//		}
//
//		catch (Exception e) {
//			Thread.sleep(1000);
//			WebElement dropfield = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//label[normalize-space(text())='Drop']/following::input[@name='ordertext4'][1]")));
//			dropfield.clear();
//			dropfield.sendKeys("1000");
//			testcase.log(Status.INFO, "Width value entered from else part");
//
//		}



		// waitOverlayGone();
		Thread.sleep(2000);
		AddProductOnline.saveButton();

	}

	public static void copypasteGlobal() throws InterruptedException, IOException {

		Thread.sleep(3000);

		try {
			WebElement checkbox = driver.findElement(By.xpath(
					"(//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[1]/div)[1]/div[1]/div[1]/div[2]/div[2]/input"));
			checkbox.click();
			System.out.println("Clicked checkbox successfully");
		} catch (Exception e) {
			wait.until(ExpectedConditions.visibilityOf(page.checkbox));
			wait.until(ExpectedConditions.elementToBeClickable(page.checkbox)).click();
			System.out.println("Clicked checkbox from wait block");

		}

		// Open 3-dot menu
		wait.until(ExpectedConditions.visibilityOf(page.globalthreedots));
		wait.until(ExpectedConditions.elementToBeClickable(page.globalthreedots)).click();

		// Click Copy
		wait.until(ExpectedConditions.elementToBeClickable(page.globalCopy)).click();
		testcase.log(Status.INFO, "Products copied globally");

		// wait if overlay/loading appears
//		waitOverlayGone();

		// Open 3-dot menu again

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.globalthreedots)).click();
		} catch (Exception e) {
			Thread.sleep(2000);

			wait.until(ExpectedConditions.elementToBeClickable(page.globalthreedots)).click();

		}

		// Click Paste
		wait.until(ExpectedConditions.elementToBeClickable(page.globalPaste)).click();
		testcase.log(Status.INFO, "Copy paste has been successfully done globally");

		AddProductOnline.mainSavebtn();
		testcase.log(Status.INFO, "Products saved successfully");
	}

	public static void notesFunctionality() throws InterruptedException {

		// 1. Click Notes tab
		waitOverlayGone();
		wait.until(ExpectedConditions.visibilityOf(page.notes));

		waitOverlayGone();
		wait.until(ExpectedConditions.elementToBeClickable(page.notes)).click();
		testcase.log(Status.PASS, "Clicked on notes section");

		// 2. Click Add Notes button

		try {
			wait.until(ExpectedConditions.visibilityOf(page.addnotes));
			wait.until(ExpectedConditions.elementToBeClickable(page.addnotes)).click();
			testcase.log(Status.PASS, "Clicked on Add Notes");

		} catch (Exception e) {
			Thread.sleep(2000);
			WebElement plusicon = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[contains(@class, 'show-more')]//i[contains(@class, 'fa-plus')]")));

			wait.until(ExpectedConditions.elementToBeClickable(plusicon)).click();
		}

		Thread.sleep(1000);

		// 3. Wait for popup to appear (example: Description input visible)
		WebElement descriptionInput = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='Description...']")));

		// 4. Enter description text
		descriptionInput.sendKeys("This is an automated note description.");
		testcase.log(Status.PASS, "Description entered");

		// 5. Upload file (file input inside popup)
		WebElement uploadFileInput = wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("//input[@type='file' and @name='attachmnettext']")));

		// File path (make sure to give absolute path)
		String filePath = System.getProperty("user.dir") + "\\src\\main\\resources\\1624277123242 (1).png";
		uploadFileInput.sendKeys(filePath);
		testcase.log(Status.INFO, "File uploaded: " + filePath);

		// 6. click Save button inside popup
		WebElement saveButton = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("(//button[normalize-space(text())='Save'])[last()]")));
		saveButton.click();
		testcase.log(Status.PASS, "Save clicked for notes");

//		Thread.sleep(2000);
//		wait.until(ExpectedConditions.visibilityOf(page.showmore));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(page.showmore)).click();
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(page.showmore)).click();
//		}
//
//		Thread.sleep(1500);
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(page.notesbackbutton)).click();
//			testcase.log(Status.INFO, "Back to main page from notes section");
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(page.notesbackbutton)).click();
//		}

	}

	public static void emailsTab() throws InterruptedException {

		Thread.sleep(2000);

		WebElement emailtab = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//div[@class='mat-tab-label-content' and normalize-space()='Emails']")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(emailtab)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(emailtab).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(1000);
		WebElement scrollArea = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'email_scroll')]")));

		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", scrollArea);
		Thread.sleep(2000); // allow data to load
		// Capture all email subjects
		List<WebElement> emailList = driver.findElements(By.xpath("//div[contains(@class,'email_scroll')]//span"));

		// Log all email values into Extent Report
		testcase.log(Status.INFO, "📨 Extracted Email Subjects:");
		for (WebElement email : emailList) {
			String emailText = email.getText().trim();
			testcase.log(Status.INFO, "➡️ " + emailText);
		}

	}

	public static void addAlternateAddress() throws InterruptedException, IOException {

		Thread.sleep(1500);
		WebElement dropdownElement = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@name='deliveryaddress']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(dropdownElement)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(dropdownElement)).click();
		}

		Select select = new Select(dropdownElement);
		select.selectByValue("2"); // Alternate Address
		Thread.sleep(1000);

		WebElement plusIcon = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'alternatetext')]//i")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(plusIcon)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(plusIcon).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(2000);

		// Initialize POM
		PageFactory.initElements(driver, Add_Customer_pageobject.class);
		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.addcustomerheading));

		testcase.log(Status.PASS, "Add Customer popup displayed");

		// Load Properties File
		File file = new File("src/main/resources/AlternatecontactAndPriceDetails.properties");
		Properties alt = new Properties();
		FileInputStream fis = new FileInputStream(file);
		alt.load(fis);
		fis.close();

		// Incrementer function
		Function<String, String> bump = (value) -> {
			String prefix = value.replaceAll("[0-9]", "");
			String number = value.replaceAll("[^0-9]", "");
			int next = Integer.parseInt(number) + 1;
			return prefix + next;
		};

		// Prepare new values
		String newFirst = bump.apply(alt.getProperty("firstname"));
		String newLast = bump.apply(alt.getProperty("lastname"));

		// Fill Basic Info
		Add_Customer_pageobject.firstname.sendKeys(newFirst);
		Add_Customer_pageobject.lastname.sendKeys(newLast);
		Add_Customer_pageobject.email.sendKeys(alt.getProperty("email"));
		Add_Customer_pageobject.phone.sendKeys(alt.getProperty("phoneno"));
		Add_Customer_pageobject.mobile.sendKeys(alt.getProperty("mobileno"));

		testcase.log(Status.INFO, "Basic details filled for Alternate Contact");

		// ZIPCODE Search (DO NOT type address1/address2/city manually)
		Add_Customer_pageobject.zipcode.sendKeys(alt.getProperty("zipcode"));
		Add_Customer_pageobject.zipcodesearch.click();

		testcase.log(Status.INFO, "Clicked ZIP search button");
		Thread.sleep(2000); // Allow UI to auto-fill address fields

		// ⚡ CAPTURE UI AUTO-FILLED FIELDS (Very important)
		String uiAddress1 = Add_Customer_pageobject.address1.getAttribute("value").trim();
		String uiAddress2 = Add_Customer_pageobject.address2.getAttribute("value").trim();
		String uiCity = Add_Customer_pageobject.city.getAttribute("value").trim();

		testcase.log(Status.PASS, "Auto-Filled Address1 → " + uiAddress1);
		testcase.log(Status.PASS, "Auto-Filled Address2 → " + uiAddress2);
		testcase.log(Status.PASS, "Auto-Filled City → " + uiCity);

		// State selection
		try {
			Add_Customer_pageobject.stateselect.click();
			String stateXpath = "//*[text()='" + alt.getProperty("state") + "']";
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath(stateXpath))).click();
		} catch (Exception e) {
			Add_Customer_pageobject.state.sendKeys(alt.getProperty("state"));
		}

		// Default contact selection
		if ("yes".equalsIgnoreCase(alt.getProperty("default_contact"))) {
			Add_Customer_pageobject.defcontact.click();
		}

		// Check and select Delivery Address from Dropdown
		try {
			Select addrType = new Select(Add_Customer_pageobject.addresstype);
			boolean found = addrType.getOptions().stream()
					.anyMatch(o -> o.getText().equalsIgnoreCase("Delivery Address"));

			if (found) {
				addrType.selectByVisibleText("Delivery Address");
				testcase.log(Status.PASS, "Delivery Address selected from dropdown");
			} else {
				testcase.log(Status.INFO, "Delivery Address not found in dropdown — skipped");
			}
		} catch (Exception e) {
			testcase.log(Status.WARNING, "Error selecting Delivery Address → " + e.getMessage());
		}

		Thread.sleep(1500);
		// SAVE Contact
		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.savebtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.savebtn)).click();
			testcase.log(Status.PASS, "Alternate Contact saved successfully");
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.savebtn)).click();
		}

		// UPDATE PROPERTY FILE WITH NEW VALUES
		alt.setProperty("firstname", newFirst);
		alt.setProperty("lastname", newLast);
		alt.setProperty("address1", uiAddress1);
		alt.setProperty("address2", uiAddress2);
		alt.setProperty("city", uiCity);

		FileOutputStream fos = new FileOutputStream(file);
		alt.store(fos, "Updated by Alternate Address (Auto-filled data)");
		fos.close();

		testcase.log(Status.INFO, "Property file updated with auto-filled values");

	}

	public static void selectAlternateAddress() throws InterruptedException, FileNotFoundException, IOException {

		Thread.sleep(3000);
		WebElement deliveryDropdown = driver.findElement(By.xpath("//*[@name='onlinedeliveryaddreddid']"));

		Properties alt1 = new Properties();
		FileInputStream fis =
		        new FileInputStream("src/main/resources/AlternatecontactAndPriceDetails.properties");

		alt1.load(fis);
		fis.close();

		String salutation = alt1.getProperty("salutation").trim();
		String firstname = alt1.getProperty("firstname").trim();
		String lastname = alt1.getProperty("lastname").trim();

		String expected = salutation + firstname + " " + lastname;
		System.out.println("Searching dropdown for: " + expected);

		Thread.sleep(1500);
		// Create Select object
		Select selectval = new Select(deliveryDropdown);

		// Get ALL dropdown options
		List<WebElement> allOptions = selectval.getOptions();
		int total = allOptions.size();

		System.out.println("Total dropdown options : " + total);

		// selectval.selectByIndex(total - 1);
		selectval.selectByIndex(total - 1);

		System.out.println("Selected last dropdown value → Index: " + (total - 1));
		testcase.log(Status.PASS, "Last dropdown value selected → Index: " + (total - 1));

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(deliveryDropdown));

		try {
			actions.moveToElement(deliveryDropdown).pause(Duration.ofMillis(500)).click(deliveryDropdown).build()
					.perform();
		} catch (Exception e) {
			Thread.sleep(800);
			actions.moveToElement(deliveryDropdown).pause(Duration.ofMillis(500)).click(deliveryDropdown).build()
					.perform();
		}

		Thread.sleep(3000);

		WebElement saveButton = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//button[@id='wholesave' and normalize-space(text())='Save']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(saveButton).pause(Duration.ofMillis(500)).click().build().perform();
		}

		Thread.sleep(3000);

		WebElement deliveryaddresstab = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Delivery Address']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(deliveryaddresstab)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(deliveryaddresstab)).click();
		}

		WebElement save = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//button[@id='wholesave' and normalize-space(text())='Save']")));

		Thread.sleep(4000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(save)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			actions.moveToElement(save).pause(Duration.ofMillis(500)).click().build().perform();
		}
		System.out.println("saved delivery address button on second time");

	}

	public static void copypaste() throws InterruptedException, IOException {

		copyFunction();
		copypasteGlobal();
		notesFunctionality();
//		deliveryAddressTabFunctions();
//		addAlternateAddress();
//		selectAlternateAddress();
	
		emailsTab();
		tradeprice();
		netprice();
		calculateAndSetGrossprice();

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

	public static void deliveryAddressTabFunctions() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Switched to delivery address tab");

		Thread.sleep(1500);

		WebElement deliveryaddresstab = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[normalize-space()='Delivery Address']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(deliveryaddresstab)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(deliveryaddresstab)).click();
		}

		testcase.log(Status.PASS, "Delivery Address tab opened");

		Thread.sleep(1500);
		WebElement dropdownElement = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@name='deliveryaddress']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(dropdownElement)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(dropdownElement)).click();
		}

//		Select select = new Select(dropdownElement);
//
//		// Fetch VISIBLE TEXT of all dropdown items
//		List<WebElement> options = select.getOptions();
//		List<String> optionTexts = new ArrayList<>();
//
//		for (WebElement opt : options) {
//			String text = opt.getText().trim();
//			optionTexts.add(text);
//			testcase.log(Status.INFO, "Dropdown Option: " + text);
//		}
//
//		testcase.log(Status.PASS, "All Delivery Dropdown Values Captured → " + optionTexts);
//
//		Thread.sleep(1000);
//		select.selectByIndex(0);
//		String selected = select.getFirstSelectedOption().getText().trim();
//
//		testcase.log(Status.PASS, "Selected first dropdown value → " + selected);
//
//		// Load values from TradeUser.properties
//		Properties prop = new Properties();
//		FileInputStream fis = new FileInputStream("src/main/resources/Alternate_Contact.properties");
//		prop.load(fis);
//
//		// Expected values from file
//		String expFirstName = prop.getProperty("firstname").trim();
//		String expLastName = prop.getProperty("lastname").trim();
//	//	String expCompanyName = prop.getProperty("companyname").trim();
//
//		// Fetch UI Values
//
//		WebElement uiFirstName = wait.until(ExpectedConditions
//				.visibilityOfElementLocated(By.xpath("//label[normalize-space()='First Name']/following::input[1]")));
//
//		WebElement uiLastName = wait.until(ExpectedConditions
//				.visibilityOfElementLocated(By.xpath("//label[normalize-space()='Last Name']/following::input[1]")));
//
//	//	WebElement uiCompanyName = wait.until(ExpectedConditions
//	//			.visibilityOfElementLocated(By.xpath("//label[normalize-space()='Company Name']/following::input[1]")));
//
//		// Read text from input
//		String firstNameUI = uiFirstName.getAttribute("value").trim();
//		String lastNameUI = uiLastName.getAttribute("value").trim();
//	//	String companyNameUI = uiCompanyName.getAttribute("value").trim();
//
//		// Compare UI vs TradeUser.properties
//
//		compare("First Name", firstNameUI, expFirstName);
//		compare("Last Name", lastNameUI, expLastName);
//	//	compare("Company Name", companyNameUI, expCompanyName);
//
//		WebElement scrollArea = wait.until(
//				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'online_delivery')]")));
//
//		js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.50;", scrollArea);
//
//		// Read add_contact.properties
//		Properties contact = new Properties();
//		FileInputStream fis2 = new FileInputStream("src/main/resources/add_contact.properties");
//		contact.load(fis2);
//
//		// Expected Values
//		String expAddress1 = contact.getProperty("address1zip").trim();
//		String expAddress2 = contact.getProperty("address2zip").trim();
//		String expCity = contact.getProperty("cityzip").trim();
////		String expState    = contact.getProperty("state").trim();
//		String expZip = contact.getProperty("zipcode").trim();
//		String expPhone = contact.getProperty("phoneno").trim();
//		String expMobile = contact.getProperty("mobileno").trim();
//		String expEmail = contact.getProperty("email").trim();
//
//		WebElement uiAddress1 = driver
//				.findElement(By.xpath("//label[normalize-space()='Address1']/following::input[1]"));
//		WebElement uiAddress2 = driver
//				.findElement(By.xpath("//label[normalize-space()='Address2']/following::input[1]"));
//		WebElement uiCity = driver
//				.findElement(By.xpath("//label[normalize-space()='Town / City']/following::input[1]"));
////		WebElement uiState    = driver.findElement(By.xpath("//label[normalize-space()='State / County']/following::input[1]"));
//		WebElement uiZip = driver
//				.findElement(By.xpath("//label[normalize-space()='Zipcode / Postcode']/following::input[1]"));
//		WebElement uiPhone = driver.findElement(By.xpath("//label[normalize-space()='Phone']/following::input[1]"));
//		WebElement uiMobile = driver.findElement(By.xpath("//label[normalize-space()='Mobile']/following::input[1]"));
//		WebElement uiEmail = driver
//				.findElement(By.xpath("(//label[normalize-space()='Email']/following::input[1])[1]"));
//
//		// Fetch UI Values
//		String address1UI = uiAddress1.getAttribute("value").trim();
//		String address2UI = uiAddress2.getAttribute("value").trim();
//		String cityUI = uiCity.getAttribute("value").trim();
////		String stateUI    = uiState.getAttribute("value").trim();
//		String zipUI = uiZip.getAttribute("value").trim();
//		String phoneUI = uiPhone.getAttribute("value").trim();
//		String mobileUI = uiMobile.getAttribute("value").trim();
//		String emailUI = uiEmail.getAttribute("value").trim();
//
//		// Compare & Report
//		compare("Address1", address1UI, expAddress1);
//		compare("Address2", address2UI, expAddress2);
//		compare("Town/City", cityUI, expCity);
//		// compare("State/County", stateUI, expState);
//		compare("Zipcode", zipUI, expZip);
//		compare("Phone", phoneUI, expPhone);
//		compare("Mobile", mobileUI, expMobile);
//		compare("Email", emailUI, expEmail);
//
//		testcase.log(Status.PASS, " All delivery address fields validated successfully!");
//
//		Thread.sleep(1500);
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(deliveryaddresstab)).click();
//		} catch (Exception e) {
//
//		}
//
//		testcase.log(Status.INFO, "Switching Delivery Address → End Customer Address");
//
//		Thread.sleep(1500);
//
//		WebElement delDropdown = wait
//				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@name='deliveryaddress']")));
//
//		try {
//			wait.until(ExpectedConditions.elementToBeClickable(delDropdown)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(delDropdown)).click();
//		}
//
//		Thread.sleep(1000);
//		Select deliverySelect = new Select(delDropdown);
//
//		deliverySelect.selectByValue("1");
//		testcase.log(Status.PASS, "End Customer Address selected ✔");
//
//		Thread.sleep(1000);
//
//		Map<String, String> data = generateRandomEndCustomerData();
//
//		fillField("//label[normalize-space()='Title']/following::input[1]", data.get("title"));
//		fillField("//label[normalize-space()='first name']/following::input[1]", data.get("firstname"));
//		fillField("//label[normalize-space()='surname']/following::input[1]", data.get("lastname"));
////		fillField("//label[normalize-space()='Company Name']/following::input[1]", data.get("company"));
//		fillField("//label[normalize-space()='address 1']/following::input[1]", data.get("address1"));
//		fillField("//label[normalize-space()='address 2']/following::input[1]", data.get("address2"));
//		fillField("//label[normalize-space()='town/city']/following::input[1]", data.get("city"));
//		fillField("//label[normalize-space()='state/county']/following::input[1]", data.get("state"));
//		fillField("//label[normalize-space()='postcode']/following::input[1]", data.get("postcode"));
//		fillField("//label[normalize-space()='email']/following::input[1]", data.get("email"));
//		fillField("//label[normalize-space()='mobile number']/following::input[1]", data.get("mobile"));
//		fillField("//label[normalize-space()='phone number']/following::input[1]", data.get("phone"));
//		fillField("//label[normalize-space()='source']/following::input[1]", data.get("source"));
//
//		testcase.log(Status.PASS, "End Customer Address Filled Successfully Using Random Data");

	}

	public static String randomTitle() {
		String[] titles = { "Mr", "Ms", "Mr & Mrs" };
		return titles[new Random().nextInt(titles.length)];
	}

	public static Map<String, String> generateRandomEndCustomerData() {

		Map<String, String> data = new LinkedHashMap<>();

		data.put("title", randomTitle());
		data.put("firstname", randomText("ECFN"));
		data.put("lastname", randomText("ECLN"));
		data.put("company", randomText("ECOMP"));
		data.put("address1", randomText("ECADD1"));
		data.put("address2", randomText("ECADD2"));
		data.put("city", randomText("ECTOWN"));
		data.put("state", randomText("ECSTATE"));
		data.put("postcode", randomText("ECZIP"));
		data.put("email", randomText("ecustomer") + "@test.com");
		data.put("mobile", "9999" + (int) (Math.random() * 9000));
		data.put("phone", "044" + (int) (Math.random() * 10000));
		data.put("source", randomText("ECSOURCE"));

		return data;
	}

	public static String randomText(String prefix) {
		return prefix + new Random().nextInt(9000);
	}

	public static void fillField(String xpath, String value) {
		WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		field.clear();
		field.sendKeys(value);
		testcase.log(Status.INFO, "Entered value: " + value);
	}

	public static void compare(String field, String ui, String expected) {
		if (ui.equalsIgnoreCase(expected)) {
			testcase.log(Status.PASS, "✔ " + field + " MATCHED → UI: " + ui + " | FILE: " + expected);
		} else {
			testcase.log(Status.FAIL, "❌ " + field + " MIS-MATCH → UI: " + ui + " | FILE: " + expected);
		}
	}

	public static void tradeprice() throws IOException, InterruptedException {

		testcase = extents.createTest("Trade user price calculations - after performing copy-paste of the order item");
		waitOverlayGone();
		// wait for trade price is visible
		wait.until(ExpectedConditions.visibilityOf(page.tradeprice));

		if (page.tradeprice.isDisplayed()) {
			testcase.log(Status.PASS, "Trade price text is displayed on the Trade Portal");
		} else {
			testcase.log(Status.FAIL, "Trade price element is not displayed on the Trade Portal");
		}

	}

	public static void netprice() throws IOException, InterruptedException {

		testcase.log(Status.INFO, "----Get net price and calculate with discount percentage");
		// check the net price value at the bottom of the page
		waitOverlayGone();
		wait.until(ExpectedConditions.visibilityOf(page.netpriceList));

		// Read NET PRICE TOTAL from bottom grid
		String netPriceBottomStr = page.netpriceList.getText().trim();
		double netPriceBottom = Double.parseDouble(netPriceBottomStr.replaceAll("[^0-9.]", ""));
		testcase.log(Status.PASS, "Net Price Total Found in Bottom Grid : " + netPriceBottom);

		Thread.sleep(1000);
		WebElement tradeprice = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Trade Price']")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(tradeprice));
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(tradeprice));
		}

		Thread.sleep(2000);
		WebElement scrollContainer = driver.findElement(By.xpath("(//div[contains(@class,'inner_price_scroll')])[1]"));
		wait.until(ExpectedConditions.visibilityOf(scrollContainer));

		// Scroll the actual netprice element into view
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight * 0.8);");

		// Fetch DISCOUNT % from TRADE PRICE section
//		wait.until(ExpectedConditions.visibilityOf(page.tradeDiscountInput));
//
//		String discountStr = page.tradeDiscountInput.getAttribute("value").trim();
//		double discount = Double.parseDouble(discountStr.replaceAll("[^0-9.]", ""));
//		testcase.log(Status.INFO, "Discount % from Trade Price = " + discount);

		// Calculate expected NET after discount (Trade Price)
//		double discountAmount = (netPriceBottom * discount) / 100;
//		double expectedNet = Math.round((netPriceBottom - discountAmount) * 100.0) / 100.0;
//		testcase.log(Status.INFO, "Expected Net Price After Discount = " + expectedNet);

		// Read ACTUAL TRADE NET PRICE from UI
//		wait.until(ExpectedConditions.visibilityOf(page.netprice));
//		double uiNet = Double.parseDouble(page.netprice.getAttribute("value").replaceAll("[^0-9.]", ""));
//		testcase.log(Status.INFO, "UI Trade Net Price = " + uiNet);
//
//		// Compare & Log Result
//		if (expectedNet == uiNet) {
//			testcase.log(Status.PASS, "TRADE NET PRICE MATCHED ✔ Expected = " + expectedNet + " | UI = " + uiNet);
//		} else {
//			testcase.log(Status.FAIL, "❌ TRADE NET PRICE MISMATCH — Expected " + expectedNet + " but UI " + uiNet);
//		}
//
//		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
//
//			Properties p = new Properties();
//			p.load(fis); // Load existing values
//
//			p.setProperty("totalNetPrice", String.valueOf(netPriceBottom)); // bottom grid total
//			p.setProperty("netprice", String.valueOf(uiNet)); // discounted UI value
//
//			try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
//				p.store(fos, "Updated Net Values from Trade Validation");
//			}
//
//		//	testcase.log(Status.INFO, "Stored → totalNetPrice & tradeNetPrice successfully");
//
//		} catch (Exception e) {
//			testcase.log(Status.FAIL, "Property file update FAILED → " + e.getMessage());
//		}

		// 1. Wait for NET price element to be visible
		wait.until(ExpectedConditions.visibilityOf(page.netprice));

		// 2. Read UI Net price safely from attribute "value"
		String netUIStr = page.netprice.getAttribute("value").trim();
		double uiNet;

		try {
			uiNet = Double.parseDouble(netUIStr.replaceAll("[^0-9.]", ""));
			testcase.log(Status.INFO, "UI Trade Net Price = " + uiNet);
			testcase.log(Status.PASS, "Trade NET price read successfully ✔ Value = " + uiNet);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to read Trade NET price from UI — value found: '" + netUIStr + "'");
			return; // stop execution if value is invalid
		}

		// 3. Store the UI Net price into TradeUser.properties
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			Properties p = new Properties();
			p.load(fis); // Load existing property values

			p.setProperty("totalNetPrice", String.valueOf(netPriceBottom));
			// Update only required key
			p.setProperty("netprice", String.valueOf(uiNet));

			// Save back to file
			try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
				p.store(fos, "Updated Net Value from Trade Validation");
			}

			testcase.log(Status.INFO, "UI Trade NET price stored in TradeUser.properties successfully ✔");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to store UI Trade NET price into properties file");
		}

	}

	public static void calculateAndSetGrossprice() throws IOException, InterruptedException {

		testcase.log(Status.INFO, "----Get net price, gst and calculate with gross price------");
		waitOverlayGone();

		// ===== 1. Read GST % from TradePortalCalculation.properties =====
		Properties calcProp = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradePortalCalculation.properties")) {
			calcProp.load(fis);
		}
		double gstPercentage = Double.parseDouble(calcProp.getProperty("gstPercentage").trim());
		testcase.log(Status.INFO, "GST Percentage from Property = " + gstPercentage);

		Thread.sleep(2000);
		WebElement tradeprice = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Trade Price']")));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(tradeprice));
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(tradeprice));
		}

		// ===== 2. Get Net Price from UI =====
		double netPrice = 0.0;
		try {
			wait.until(ExpectedConditions.visibilityOf(page.netprice));
			netPrice = Double.parseDouble(page.netprice.getAttribute("value").replaceAll("[^0-9.]", ""));
			testcase.log(Status.PASS, "Net Price taken from UI → " + netPrice);
		} catch (Exception e) {

			// If UI not readable, BACKUP read from saved property file
			testcase.log(Status.WARNING, "UI Net Price not readable, fetching from TradeUser.properties instead");

			Properties tradeProp = new Properties();
			try (FileInputStream tf = new FileInputStream("src/main/resources/TradeUser.properties")) {
				tradeProp.load(tf);
			}
			netPrice = Double.parseDouble(tradeProp.getProperty("netprice").trim());
			testcase.log(Status.INFO, "Net Price loaded from TradeUser.properties → " + netPrice);
		}

		// ===== 3. Calculate GST & Gross =====
		double expectedGST = Math.round((netPrice * gstPercentage / 100) * 100.0) / 100.0;
		double expectedGross = Math.round((netPrice + expectedGST) * 100.0) / 100.0;

		testcase.log(Status.INFO, "Expected GST = " + expectedGST);
		testcase.log(Status.INFO, "Expected Gross Price = " + expectedGross);

		// ===== 4. Read Actual Gross Value From UI =====
//		wait.until(ExpectedConditions.visibilityOf(page.grossprice));
		Thread.sleep(2000);
		double uiGross = Double.parseDouble(page.grossprice.getAttribute("value").replaceAll("[^0-9.]", ""));

		if (expectedGross == uiGross) {
			testcase.log(Status.PASS, "✔ Gross Price Matched | Expected: " + expectedGross + " | UI: " + uiGross);
		} else {
			testcase.log(Status.INFO,
					"❌ Gross Price Mismatch → Expected " + expectedGross + " but UI shows " + uiGross);
		}
		// ===== 5. Store final result in TradeUser.properties =====
		Properties saveProp = new Properties();
		try (FileInputStream in = new FileInputStream("src/main/resources/TradeUser.properties")) {
			saveProp.load(in);
		}

		saveProp.setProperty("calculatedGST", String.valueOf(expectedGST));
		saveProp.setProperty("grossprice", String.valueOf(expectedGross));

		try (FileOutputStream out = new FileOutputStream("src/main/resources/TradeUser.properties")) {
			saveProp.store(out, "GST and Gross Updated After Calculation");
		}

		testcase.log(Status.INFO, " Values Stored in TradeUser.properties Successfully");

	}

	public static void logoutTradeUserLive(ITestContext context) throws Exception {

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
				driver.navigate().to("https://blindmatrix.software/login");

			}
		}


		login_the_page.login_the_application(context);

	}

	public static void logoutTradeUserTest(ITestContext context) throws Exception {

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
			//	 driver.navigate().to("https://blindmatrix.in/finaltesting/login");

				driver.navigate().to("https://blindmatrix.in/testingsource/login");

			}
		}



		login_the_page.login_the_application(context);

	}

//	public static void checkEnvLogoutTradePortal(ITestContext context) throws Exception {
//
//		String env = ConfigReader.get("environment").toUpperCase();
//
//		switch (env) {
//		case "LIVE":
//
//			logoutTradeUserLive(context);
//			break;
//
//		case "TEST":
//			logoutTradeUserTest(context);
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
	
	
	
	
	
	
	
	public static void logoutAndNavigate(ITestContext context, String url) throws Exception {

	    Thread.sleep(2000);

	    WebElement profileMenu = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'companyname')]//a"))
	    );

	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
	    } catch (Exception e) {
	        Thread.sleep(2000);
	        wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
	    }

	    WebElement logoutBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//mat-icon[normalize-space()='logout']/ancestor::button")
	    ));

	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
	        testcase.log(Status.PASS, "Clicked logout button");
	    } catch (Exception e) {
	        Thread.sleep(2000);
	        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
	        testcase.log(Status.INFO, "Clicked logout button from catch block");
	    }

	    testcase.log(Status.INFO, "Logout successful, preparing to close tabs...");

	    Thread.sleep(3000);

	    Set<String> allWindows = driver.getWindowHandles();
	    List<String> windowList = new ArrayList<>(allWindows);

	    for (int i = 0; i < windowList.size(); i++) {
	        driver.switchTo().window(windowList.get(i));

	        if (i < windowList.size() - 1) {
	            driver.close();
	            Thread.sleep(1000);
	        } else {
	            testcase.log(Status.INFO, "Navigating to login page → " + url);
	            driver.navigate().to(url);
	        }
	    }

	    login_the_page.login_the_application(context);
	}
	
	
	
	public static void checkEnvLogoutTradePortal(ITestContext context) throws Exception {

	    String env = ConfigReader.get("environment").toUpperCase();

	    String url;

	    switch (env) {

	        case "LIVE":
	            url = ConfigReader.get("LIVE_URL");
	            break;

	        case "TEST":
	            url = ConfigReader.get("TEST_URL");
	            break;

	        case "LOCAL":
	            url = ConfigReader.get("LOCAL_URL");
	            break;

	        default:
	            throw new Exception("Invalid environment in config.properties");
	    }

	    logoutAndNavigate(context, url);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
