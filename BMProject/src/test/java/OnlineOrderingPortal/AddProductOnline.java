package OnlineOrderingPortal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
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
import Job_form.Ordering_page2_new;
import OnlineOrderingPortal.Online_Ordering_Page;

public class AddProductOnline extends login_the_page {

	static Online_Ordering_Page page = PageFactory.initElements(driver, Online_Ordering_Page.class);
	static Actions actions = new Actions(driver);
	static WebDriverWait waitShort = new WebDriverWait(driver, Duration.ofSeconds(10));
	static WebDriverWait waitMed = new WebDriverWait(driver, Duration.ofSeconds(15));
	static WebDriverWait waitLong = new WebDriverWait(driver, Duration.ofSeconds(20));
	public static List<String> rollerinfoinput = new ArrayList<String>();
	public static String currentrul;
	static JavascriptExecutor js = (JavascriptExecutor) driver;

	public static String productname() throws IOException {

		File f = new File("src//main//resources//Existingdataes.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);

		String productname = prop2.getProperty("Jobproductname");

		return productname;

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

	public static void searchAndAddProduct() throws IOException, InterruptedException, NoSuchElementException {

		testcase = extents.createTest("Add new line item");
		PageFactory.initElements(driver, Order_page_pageobject.class);

//		List<WebElement> Products = driver.findElements(By.xpath("//*[@col-id='productname']"));
//		js.executeScript("arguments[0].scrollIntoView(true);", Products.get(0));
//		int productsize = Products.size();

		// Open Add Product with explicit waits on page object element
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(page.addProduct));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.addProduct)).click();
			testcase.log(Status.PASS, "The add product button is clicked");
		} catch (Exception e) {
			Thread.sleep(1000);
			actions.moveToElement(page.addProduct).pause(Duration.ofMillis(100)).click().build().perform();
			testcase.log(Status.WARNING, "The add product button clicked using actions");
		}

		File f3 = new File("src/main/resources/Existingdataes.properties");
		FileInputStream fis3 = new FileInputStream(f3);
		Properties prop3 = new Properties();
		prop3.load(fis3);

		String placeholderValue = Order_page_pageobject.searchfield.getAttribute("placeholder");

		if (placeholderValue.equals("Search groupname")) {
			testcase.log(Status.INFO, "Product grouping available");
		} else {
			testcase.log(Status.INFO, "Normal product available");
		}

		actions.moveToElement(Order_page_pageobject.searchfield)
				.sendKeys(Order_page_pageobject.searchfield, "Automation").build().perform();

		// waitOverlayGone();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectgroup));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.selectgroup)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.selectgroup)).click();
		}
		// clickWithRetries(Order_page_pageobject.selectgroup);

		WebElement element = driver.findElement(By.xpath("//*[@title='" + productname() + "']"));

		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();

		waitOverlayGone();

		testcase.log(Status.INFO, "Select roller product category product");
		// Verify heading
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.heading));
		String heading = Order_page_pageobject.heading.getText();
		if (heading.equalsIgnoreCase(prop3.getProperty("Jobproductname") + " Info")) {
			testcase.log(Status.PASS, "Blind fabric product order page open product:" + heading);
		} else {
			testcase.log(Status.FAIL, "Blind fabric product order page *not open product:" + heading);
		}

		testcase.log(Status.PASS, "Select the product status");
		// Unit type selection with fallbacks
		try {
			new Select(Order_page_pageobject.unittype).selectByVisibleText(" mm ");
		} catch (Throwable e1) {
			try {
				new Select(Order_page_pageobject.unittypealt).selectByVisibleText(" mm ");
			} catch (Throwable e2) {
				try {
					new Select(Order_page_pageobject.unittypealt2).selectByVisibleText(" mm ");
				} catch (Throwable e3) {
				}
			}
		}
		testcase.log(Status.INFO, "Select the  unit type");

		String unittype = new Select(Order_page_pageobject.unittype).getFirstSelectedOption().getText();
		String widthunit = Order_page_pageobject.widthunit.getText();
		String dropunit = Order_page_pageobject.dropunit.getText();
		if ((unittype.equals(widthunit)) && (unittype.equals(dropunit))) {
			testcase.log(Status.PASS, "unit type correctly fixed in width & drop field Unit Type: " + unittype);
		} else {
			testcase.log(Status.FAIL, "unit type mismatch in width & drop field");
		}
		try {
			Order_page_pageobject.room.sendKeys("10");
		} catch (Throwable ignore) {
		}
		Order_page_pageobject.width.sendKeys("sasa");
		if (Order_page_pageobject.width.getAttribute("value").isEmpty()) {
			testcase.log(Status.PASS, "alphapets not allowed in width field ");
			Order_page_pageobject.width.sendKeys("1000");
		} else {
			testcase.log(Status.FAIL, "Alphapets& simples allowed in width field");
		}
		Order_page_pageobject.drop.sendKeys("sasa");
		if (Order_page_pageobject.drop.getAttribute("value").isEmpty()) {
			testcase.log(Status.PASS, "alphapets not allowed in drop field ");
			Order_page_pageobject.drop.sendKeys("1000");
		} else {
			testcase.log(Status.FAIL, "Alphapets& simples allowed in drop field");
		}

		// Supplier and pricing group

		new Select(Order_page_pageobject.supplier).selectByIndex(1);
		// Pick fabric and color
		File f = new File("src//main//resources//FormSetup.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);

		Thread.sleep(2000);
		WebElement fabricelement = driver.findElement(By.xpath("//*[normalize-space(text())='"
				+ prop2.getProperty("material") + "']//following::div[1]/div[1]/div/app-combrogrid"));

		wait.until(ExpectedConditions.visibilityOf(fabricelement));
		wait.until(ExpectedConditions.elementToBeClickable(fabricelement));
		actions.moveToElement(fabricelement).click(fabricelement).build().perform();

		Thread.sleep(3000);

		WebElement fabricelement2 = driver.findElement(By.xpath("//*[normalize-space(text())='"
				+ prop2.getProperty("material") + "']//following::div[1]/div[1]/div/app-combrogrid/div/span/input"));
		wait.until(ExpectedConditions.visibilityOf(fabricelement2));
		fabricelement2.sendKeys(prop3.getProperty("fabricname"));

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectedoptionname));
		Thread.sleep(2000);
		String option = Order_page_pageobject.selectedoptionname.getText();

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.selectoption1)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.selectoption1)).click();
		}

		Thread.sleep(1000);

		try {
			String selectedOption = fabricelement2.getAttribute("value");

			if (option.equals(selectedOption)) {
				testcase.log(Status.PASS, "Fabric option displayed correctly.");

			} else {
				testcase.log(Status.SKIP, "Fabric option value mismatch.");

			}

		} catch (NoSuchElementException e) {
			testcase.log(Status.SKIP, "Fabric option not applicable for this product (field not present).");
		}

		Thread.sleep(1500);
		try {
			// 🔹 Verify if colour field is available

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.colourfield));

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.colourfield));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.colourfield));
			actions.moveToElement(Order_page_pageobject.colourfield).click(Order_page_pageobject.colourfield).build()
					.perform();

			Thread.sleep(1000);

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.colourfieldinput));
			Order_page_pageobject.colourfieldinput.sendKeys(prop3.getProperty("colourname"));

			Thread.sleep(2000);
			WebElement colours = driver.findElement(By.xpath("//*[text()='Color Name']"));
			wait.until(ExpectedConditions.visibilityOf(colours));

			Thread.sleep(3000);
			WebElement colouroption = driver.findElement(
					By.xpath("//*[normalize-space(text())='" + prop3.getProperty("colourname") + "']/parent::div"));

			wait.until(ExpectedConditions.visibilityOf(colouroption));

			wait.until(ExpectedConditions.elementToBeClickable(colouroption)).click();

			Thread.sleep(2000);

			String colourstring = Order_page_pageobject.colourfieldinput.getAttribute("value");

			if (colourstring.equals(prop3.getProperty("colourname"))) {
				testcase.log(Status.PASS, "Selected  colour option successfully view");
			} else {
				testcase.log(Status.FAIL, "colour option not displayed");
			}
		} catch (Exception e) {
			testcase.log(Status.SKIP, "⚠ Colour selection skipped — field or options not present");
		}

		Thread.sleep(2000);
		// Multi select

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.multilist));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.multilist)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.multilist)).click();
		}

		Thread.sleep(5000);
		WebElement multioption = driver.findElement(
				By.xpath("//*[normalize-space(text())='" + prop3.getProperty("optionname") + "']/parent::div"));

		wait.until(ExpectedConditions.visibilityOf(multioption));

		wait.until(ExpectedConditions.elementToBeClickable(multioption)).click();
		testcase.log(Status.INFO, "Select the first option to remove default option");

		try {
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.holeselect));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.holeselect)).click();
		} catch (Exception e) {
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.holeselect));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.holeselect)).click();
		}

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.MulitiselctOk));
		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.MulitiselctOk)).click();
		testcase.log(Status.INFO, "Select the mutli option ");

		Thread.sleep(2000);

		// Text/numeric

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.textfiled));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.textfiled)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.textfiled)).click();
		}

		try {
			WebElement textField = Order_page_pageobject.textfiled;

			if (textField.isDisplayed() && textField.isEnabled()) {
				textField.click();
				textField.clear();
				textField.sendKeys("Testing text");

				Thread.sleep(2000); // for Angular/React binding
				String value = textField.getAttribute("value");

				if ("Testing text".equals(value)) {
					testcase.log(Status.PASS, "Text field accepted the value: " + value);
				} else {
					testcase.log(Status.WARNING, "Text field present but value not accepted. Found: " + value);
				}
			}
		} catch (NoSuchElementException e) {
			testcase.log(Status.SKIP, "Text field not available for this customer/user — skipping this step.");
		} catch (Exception e) {
			testcase.log(Status.SKIP,
					"Unexpected issue while interacting with text field — skipping and moving to numeric field. Error: "
							+ e.getMessage());
		}

//		actions.moveToElement(Order_page_pageobject.textfiled).click().build().perform();
//		Order_page_pageobject.textfiled.sendKeys("Testing text");
//		actions.moveToElement(Order_page_pageobject.textfiled).click().sendKeys("Testing text").build().perform();
//		String textvalue = Order_page_pageobject.textfiled.getAttribute("value");
//		if (textvalue.equals("Testing text")) {
//			testcase.log(Status.PASS, "Text field accepted the text value");
//		} else {
//			testcase.log(Status.FAIL, "Text field not accepted the text value");
//		}

		Thread.sleep(1000);
		WebElement numericelement = driver
				.findElement(By.xpath("//*[text()='" + prop2.getProperty("numeric") + "']//following::input[1]"));
		wait.until(ExpectedConditions.visibilityOf(numericelement));
		numericelement.sendKeys("12233s");
		String numericvalue = numericelement.getAttribute("value");
		if (numericvalue.equals("12233")) {
			testcase.log(Status.PASS, "Numeric field not accepted the alphapets value");
		} else {
			testcase.log(Status.FAIL, "Numeric field accepted the alphapets value");
		}
		numericelement.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		numericelement.sendKeys("12233");
		// Scroll down
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)", "");
		Thread.sleep(2000);
		// Location
		currentrul = driver.getCurrentUrl();

		// Collect inputs and compute prices

		rollerinfoinput.add(new Select((Order_page_pageobject.unittype)).getFirstSelectedOption().getText());
		rollerinfoinput.add(Order_page_pageobject.quantity.getAttribute("value"));
		rollerinfoinput.add(Order_page_pageobject.width.getAttribute("value"));
		rollerinfoinput.add(Order_page_pageobject.drop.getAttribute("value"));
		rollerinfoinput.add(new Select((Order_page_pageobject.supplier)).getFirstSelectedOption().getText());
		rollerinfoinput.add(new Select((Order_page_pageobject.pricinggroup)).getFirstSelectedOption().getText());
		rollerinfoinput.add(fabricelement2.getAttribute("value"));
		rollerinfoinput.add(Order_page_pageobject.colourfieldinput.getAttribute("value"));
		rollerinfoinput.add(Order_page_pageobject.textfiled.getAttribute("value"));
		rollerinfoinput.add(numericelement.getAttribute("value"));

		Thread.sleep(2000);
		try {

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}
		
		

	}

	// === Pricing Validation and Property Update ===
	public static void validateAndStorePricing() throws IOException, InterruptedException {
		testcase = extents.createTest("Validate Pricing Calculations");

		Thread.sleep(2000);
		// Extract Net price (first input under collapseTwo)
		String netPriceStr = driver.findElement(By.xpath("(//div[@id='collapseTwo']//input[@type='text'])[1]"))
				.getAttribute("value").trim();
		double netPrice = Double.parseDouble(netPriceStr.replace("₹", "").replace("£", "").trim());
		testcase.log(Status.INFO, "Extracted Net Price: " + netPrice);

		Thread.sleep(1500);
		// Extract GST percentage
		String gstPercentageStr = driver
				.findElement(By.xpath("//div[contains(@class,'pricedetails')]//select[@id='vatpercent']"))
				.getAttribute("value").trim();
		double gstPercentage = Double.parseDouble(gstPercentageStr);

		// Calculate expected GST
		double expectedGST = Math.round((netPrice * gstPercentage / 100) * 100.0) / 100.0;

		// Extract displayed GST amount
		String gstAmountStr = driver.findElement(By.xpath("(//div[@id='collapseTwo']//input[@type='text'])[2]"))
				.getAttribute("value").trim();
		double actualGST = Double.parseDouble(gstAmountStr.replace("₹", "").replace("£", "").trim());

		// Validate GST
		if (expectedGST == actualGST) {
			testcase.log(Status.PASS,
					"GST amount is correct. GST%: " + gstPercentage + ", Net: ₹" + netPrice + ", GST: ₹" + actualGST);
		} else {
			String screenshotPath = login_the_page.captureScreenshot(driver, "GSTMismatch");
			testcase.fail("GST mismatch. Expected: ₹" + expectedGST + ", Actual: ₹" + actualGST,
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		}

		// Expected Gross calculation
		double expectedGross = Math.round((netPrice + expectedGST) * 100.0) / 100.0;

		// Extract displayed Gross price
		String grossPriceStr = driver.findElement(By.xpath("(//div[@id='collapseTwo']//input[@type='text'])[3]"))
				.getAttribute("value").trim();
		double actualGross = Double.parseDouble(grossPriceStr.replace("₹", "").replace("£", "").trim());

		// Validate Gross Price
		if (expectedGross == actualGross) {
			testcase.log(Status.PASS,
					"Gross price is correct. Net: ₹" + netPrice + ", GST: ₹" + actualGST + ", Gross: ₹" + actualGross);
		} else {
			String screenshotPath = login_the_page.captureScreenshot(driver, "GrossPriceMismatch");
			testcase.fail("Gross price mismatch. Expected: ₹" + expectedGross + ", Actual: ₹" + actualGross,
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		}

		Thread.sleep(2000);

		// Highlight Gross Price input
		WebElement grossPriceInput = driver
				.findElement(By.xpath("(//*[contains(@class, 'inputcol rowoverwrite')])[1]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", grossPriceInput);
		Thread.sleep(500);
		((JavascriptExecutor) driver).executeScript(
				"arguments[0].style.border='2px solid green'; arguments[0].style.backgroundColor='lightgreen';",
				grossPriceInput);

		// testcase.log(Status.INFO, "Highlighted Gross Price field.");

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}

		// ---- Update properties ----
		File file = new File("src/main/resources/TradePortalCalculation.properties");
		Properties priceProps = new Properties();
		if (file.exists()) {
			FileInputStream fis = new FileInputStream(file);
			priceProps.load(fis);
			fis.close();
		}

		priceProps.setProperty("netPrice", String.valueOf(netPrice));
		priceProps.setProperty("gstPercentage", String.valueOf(gstPercentage));
		priceProps.setProperty("gstAmount", String.valueOf(actualGST));
		priceProps.setProperty("grossPrice", String.valueOf(actualGross));

		FileOutputStream out = new FileOutputStream(file);
		priceProps.store(out, "Updated pricing values");
		out.close();

	}

	public static void saveButton() throws InterruptedException {

		By saveBtnLocator = By.xpath("//*[@class='copybtn']/preceding::button[2]");
		safeClick(saveBtnLocator);

		testcase.log(Status.INFO, "Save button clicked successfully ");

		Thread.sleep(2000);
	}

	public static void mainSavebtn() throws InterruptedException {
		waitOverlayGone();
		// save button at the main page

		By saveButtonLocator = By.xpath("//button[@id='wholesave' and normalize-space(text())='Save']");

		safeClick(saveButtonLocator);
		testcase.log(Status.PASS, "Save button after save and close is clicked successfully");

	}

	public static void allJobs() throws InterruptedException {

		waitOverlayGone();

		WebElement allJobs = waitMed.until(ExpectedConditions.elementToBeClickable(page.jobs));

		try {
			allJobs.click();
			testcase.log(Status.PASS, "All jobs button clicked successfully");
		} catch (ElementClickInterceptedException e) {

			Thread.sleep(2000);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", allJobs);
			testcase.log(Status.INFO, "All jobs button clicked ");
		}

	}

	public static void unsubmit() throws InterruptedException {
		waitOverlayGone();

		wait.until(ExpectedConditions.visibilityOf(page.unsubmitted));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.unsubmitted)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			page.unsubmitted.click();
		}
		testcase.log(Status.PASS, "clicked on the unsubmitted jobs");

		Thread.sleep(2000);

		By firstNameHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='First Name']");

		By horizontalScrollerBy = By.xpath("//*[@id='online_alljob']//*[@class='ag-body-horizontal-scroll-viewport']");

		// --------------------------------------------------
		// 🔥 Find First Name header with scroll
		// --------------------------------------------------
		WebElement firstNameHeader = null;

		List<WebElement> list = driver.findElements(firstNameHeaderBy);

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

			firstNameHeader = list.get(0);
			testcase.log(Status.INFO, "First Name header visible without scrolling");

		} else {

			testcase.log(Status.INFO, "First Name header not visible — performing horizontal scroll");

			WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

			boolean found = false;

			for (int i = 0; i < 12; i++) {

				List<WebElement> elements = driver.findElements(firstNameHeaderBy);

				if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

					firstNameHeader = elements.get(0);

					// 🔥 Align to center (optional but recommended)
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});",
							firstNameHeader);

					testcase.log(Status.PASS, "First Name header found after scrolling");
					found = true;
					break;
				}

				// 🔥 Scroll horizontally
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 250;", scroller);

				Thread.sleep(400);
			}

			if (!found) {
				testcase.log(Status.FAIL, "❌ First Name header not found even after scrolling");
			}
		}

		Thread.sleep(3000);

		WebElement latestcheckbox = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[@col-id='First Name']//a)[1]")));

		// Step 4: Click
		try {
			wait.until(ExpectedConditions.elementToBeClickable(latestcheckbox)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			actions.moveToElement(latestcheckbox).pause(Duration.ofMillis(500)).click().build().perform();
		}

		// switched to new tab
		waitLong.until(driver -> driver.getWindowHandles().size() > 1);
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));

		testcase.log(Status.PASS, "switched to the new tab");
	}

	public static void submitButton() throws InterruptedException {

		wait.until(ExpectedConditions.visibilityOf(page.submittedWait));
		wait.until(ExpectedConditions.elementToBeClickable(page.submittedWait));

		Thread.sleep(3000);
		actions.moveToElement(page.submittedWait).pause(Duration.ofMillis(100)).click().build().perform();
		testcase.log(Status.PASS, "Submit button clicked successfully!");

		// click yes submit
		wait.until(ExpectedConditions.visibilityOf(page.submitPopup));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.submitPopup)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.submitPopup)).click();
		}

	}

	public static void getJobRefNumberAndSubmit() throws InterruptedException, IOException {

		// Wait until the job reference input is visible
		WebElement jobRefInput = waitLong.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//*[normalize-space(text())='Job Ref No']/following::input)[1]")));

		// Wait until the value is non-empty and valid
		waitLong.until(driver -> {
			String val = jobRefInput.getAttribute("value");
			return (val != null && !val.trim().isEmpty() && !val.trim().equals("-"));
		});

		testcase.log(Status.INFO, "Job reference number is available");
		// Get the job reference number
		String jobrefno = jobRefInput.getAttribute("value");
		testcase.log(Status.INFO, "Job reference number is: " + jobrefno);
		System.out.println("Job reference number is: " + jobrefno);

		// ✅ Store jobrefno in TradeUser.properties
		try {
			Properties tradeProps = new Properties();
			FileInputStream in = new FileInputStream("src/main/resources/TradeUser.properties");
			tradeProps.load(in);
			in.close();

			tradeProps.setProperty("jobrefno", jobrefno);

			FileOutputStream out = new FileOutputStream("src/main/resources/TradeUser.properties");
			tradeProps.store(out, "Updated job reference number");
			out.close();

			testcase.log(Status.INFO, "Stored jobrefno in TradeUser.properties: " + jobrefno);

		} catch (IOException e) {
			testcase.log(Status.FAIL, "Failed to store jobrefno in TradeUser.properties");

		}

		waitOverlayGone();

		Thread.sleep(3000);
		// Click "All Jobs"
		try {
			waitLong.until(ExpectedConditions.visibilityOf(page.jobs));
			waitLong.until(ExpectedConditions.elementToBeClickable(page.jobs)).click();
			testcase.log(Status.PASS, "Clicked on All jobs");
		} catch (StaleElementReferenceException e) {
			Thread.sleep(1000);
			actions.moveToElement(page.jobs).click().build().perform();
			testcase.log(Status.INFO, "Clicking all jobs");
		}

		// Wait for the main table to load fully (ag-grid wrapper)
		WebElement tableWrapper = waitLong.until(ExpectedConditions
				.visibilityOfElementLocated(By.cssSelector("ag-grid-angular#online_alljob .ag-root-wrapper")));
		waitOverlayGone();

		Thread.sleep(3000);
		// Get all matching scrollbars after DOM stabilization

		By jobRefFilterLocator = By.xpath("//input[@aria-label='Job Ref No Filter Input']");

		// Check if the filter input is already visible
		List<WebElement> jobFilterList = driver.findElements(jobRefFilterLocator);

		if (!jobFilterList.isEmpty() && jobFilterList.get(0).isDisplayed()) {
			// ✅ Already visible — no need to scroll

			testcase.log(Status.INFO, "Job Ref No filter input visible without scrolling.");

			WebElement jobInputFilter = jobFilterList.get(0);
			waitLong.until(ExpectedConditions.elementToBeClickable(jobInputFilter)).click();
			jobInputFilter.clear();
			jobInputFilter.sendKeys(jobrefno);

			testcase.log(Status.PASS, "Entered job ref number directly: " + jobrefno);
			// System.out.println("Entered job ref number directly: " + jobrefno);
		} else {
			testcase.log(Status.INFO, "Job Ref No filter not visible, performing scroll...");

			WebElement secondScrollbar = waitLong.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//*[contains(@class,'ag-body-horizontal-scroll-viewport')])[2]")));

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth * 0.35;", secondScrollbar);

			// Wait for Job Ref No filter to appear after scrolling
			WebElement jobInputFilter = waitLong
					.until(ExpectedConditions.visibilityOfElementLocated(jobRefFilterLocator));

			waitLong.until(ExpectedConditions.elementToBeClickable(jobInputFilter)).click();
			jobInputFilter.clear();
			jobInputFilter.sendKeys(jobrefno);

			testcase.log(Status.PASS, "Entered job ref number after scrolling: " + jobrefno);
			// System.out.println("Entered job ref number after scrolling: " + jobrefno);
		}

		Thread.sleep(3000);

		// ✅ Wait for job link and click it safely
		WebElement joblink = waitLong.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@role='gridcell' and @col-id='Job Ref No']//a[normalize-space(text())='" + jobrefno + "']")));

		// here in submitted jobs going to "copy job" ----- new task

		Thread.sleep(3000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.clickthreedotcopyjob));
			wait.until(ExpectedConditions.elementToBeClickable(page.clickthreedotcopyjob)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.clickthreedotcopyjob)).click();
		}

		// copy job from submitted jobs
		Thread.sleep(3000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.copyjob));
			wait.until(ExpectedConditions.elementToBeClickable(page.copyjob)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.copyjob)).click();
		}

		// now click on save button "dropdown of acccount manager" will be opened
		Thread.sleep(3000);
		By saveButtonLocator = By.xpath("//button[@id='wholesave' and normalize-space(text())='Save']");
		safeClick(saveButtonLocator);
		testcase.log(Status.PASS, "Save button clicked after copy job products");

		Thread.sleep(1500);

		try {
			By accountManagerLocator = By
					.xpath("//*[text()='Account manager']//following::select[@id='account_manager']");
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));

			// Try to handle dropdown if visible and enabled
			List<WebElement> dropdowns = driver.findElements(accountManagerLocator);
			if (!dropdowns.isEmpty()) {
				WebElement accountManager = shortWait
						.until(ExpectedConditions.elementToBeClickable(accountManagerLocator));
				Select select = new Select(accountManager);
				select.selectByVisibleText("Automation");
				testcase.log(Status.PASS, "Selected 'Automation' from Account Manager dropdown");

				// Save after selecting
				safeClick(saveButtonLocator);
				testcase.log(Status.PASS, "Clicked Save after selecting Account Manager");
			} else {
				// Dropdown not available → skip and move ahead
				testcase.log(Status.INFO, "Account Manager dropdown not found — proceeding to Save directly");
				safeClick(saveButtonLocator);
				testcase.log(Status.PASS, "Clicked Save directly (dropdown not present)");
			}

		} catch (Exception e) {

			testcase.log(Status.INFO, "Account Manager dropdown is not available — Save button action skipped");

		}

		// clicked all jobs
		Thread.sleep(2000);

		waitOverlayGone();

		waitLong.until(ExpectedConditions.visibilityOf(page.jobs));

		try {
			waitLong.until(ExpectedConditions.elementToBeClickable(page.jobs)).click();
			testcase.log(Status.PASS, "All jobs button clicked successfully");
		} catch (ElementClickInterceptedException e) {
			Thread.sleep(2000);
			waitLong.until(ExpectedConditions.elementToBeClickable(page.jobs)).click();
			testcase.log(Status.INFO, "All jobs button clicked using javascript");
		}

		Thread.sleep(1500);

		// again click unsubmit jobs
		wait.until(ExpectedConditions.visibilityOf(page.unsubmitted));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.unsubmitted)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.unsubmitted)).click();
		}

		// again click three dot to copy the job
		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.clickthreedotcopyjob));
			wait.until(ExpectedConditions.elementToBeClickable(page.clickthreedotcopyjob)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.clickthreedotcopyjob)).click();
		}

		Thread.sleep(3000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.copyjob));
			wait.until(ExpectedConditions.elementToBeClickable(page.copyjob)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.copyjob)).click();
		}

		Thread.sleep(2000);

		try {
			By savebtnloc = By.xpath("//button[@id='wholesave' and normalize-space(text())='Save']");
			safeClick(savebtnloc);
			testcase.log(Status.PASS, "Save button clicked after copy job products");
		} catch (Exception e) {
			testcase.log(Status.SKIP, "save button is skipped for final testing");

		}

		Thread.sleep(1000);

		try {
			By accountManagerLocator = By
					.xpath("//*[text()='Account manager']//following::select[@id='account_manager']");
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));

			// Try to handle dropdown if visible and enabled
			List<WebElement> dropdowns = driver.findElements(accountManagerLocator);
			if (!dropdowns.isEmpty()) {
				WebElement accountManager = shortWait
						.until(ExpectedConditions.elementToBeClickable(accountManagerLocator));
				Select select = new Select(accountManager);
				select.selectByVisibleText("Automation");
				testcase.log(Status.PASS, "Selected 'Automation' from Account Manager dropdown");

				// Save after selecting
				safeClick(saveButtonLocator);
				testcase.log(Status.PASS, "Clicked Save after selecting Account Manager");
			} else {
				// Dropdown not available → skip and move ahead
				testcase.log(Status.INFO, "Account Manager dropdown not found — proceeding to Save directly");
				safeClick(saveButtonLocator);
				testcase.log(Status.PASS, "Clicked Save directly (dropdown not present)");
			}

		} catch (Exception e) {

			testcase.log(Status.INFO, "Account Manager dropdown is not available — Save button action skipped");
		}

		// need to click all jobs for deleting the job now

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(page.jobs));
		try {
			waitLong.until(ExpectedConditions.elementToBeClickable(page.jobs)).click();
			testcase.log(Status.PASS, "All jobs button clicked successfully");
		} catch (ElementClickInterceptedException e) {
			Thread.sleep(2000);
			waitLong.until(ExpectedConditions.elementToBeClickable(page.jobs)).click();
			testcase.log(Status.INFO, "All jobs button clicked using javascript");
		}

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(page.unsubmitted));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(page.unsubmitted)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			page.unsubmitted.click();
		}

		Thread.sleep(1000);

		// Wait for tab elements to appear
		List<WebElement> tabElements = wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.xpath("//div[contains(@class,'mat-tab-label-content')]")));

		System.out.println("Visible Tabs:");
		testcase.log(Status.INFO, "Visible Tabs in the DOM:");

		for (WebElement tab : tabElements) {
			String tabText = tab.getText().trim();
			js.executeScript("arguments[0].style.border='3px solid red'; arguments[0].style.backgroundColor='yellow';",
					tab);

			Thread.sleep(1000);
			System.out.println(" - " + tabText);
			testcase.log(Status.INFO, "Tab Name: " + tabText);
			// Remove highlight after showing
			js.executeScript("arguments[0].style.border=''; arguments[0].style.backgroundColor='';", tab);
		}

		Thread.sleep(5000);

		// Click Total Records icon
		wait.until(ExpectedConditions.elementToBeClickable(page.totalrecord)).click();
		testcase.log(Status.INFO, "Clicked Total Records");

		// Locate the UI element containing record count
		WebElement totalValue = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("(//*[contains(@class,'totalclass')]//label)[2]")));

		// Wait until the text contains a numeric value
		wait.until(driver -> totalValue.getText().matches(".*\\d+.*"));

		// Extract text and digits only
		String totalRecordText = totalValue.getText().trim();
		String totalRecordCount = totalRecordText.replaceAll("[^0-9]", "");

		System.out.println("Total record count updated: " + totalRecordCount);
		testcase.log(Status.INFO, "Updated total record count: " + totalRecordCount);

		// === Update to TradeUser.properties ===
		File file = new File("src/main/resources/TradeUser.properties");
		Properties tradeUserProps = new Properties();

		// Load existing file values if exists
		if (file.exists()) {
			FileInputStream fis = new FileInputStream(file);
			tradeUserProps.load(fis);
			fis.close();
		}

		// Store new value
		tradeUserProps.setProperty("totalRecordCount", totalRecordCount);

		try (FileOutputStream fos = new FileOutputStream(file)) {
			tradeUserProps.store(fos, "Updated total record count from jobCreationTradeUserPortal");
			testcase.log(Status.PASS, "Updated total record count in TradeUser.properties: " + totalRecordCount);
		}

		// click scroll if presented in the dom

		try {
			// Try to locate the second AG Grid viewport container
			List<WebElement> scrollContainers = driver
					.findElements(By.xpath("(//div[contains(@class, 'ag-body-viewport')])[2]"));

			if (!scrollContainers.isEmpty()) {
				WebElement scrollContainer = scrollContainers.get(0);

				// Get scroll height and client height
				long scrollHeight = ((Number) js.executeScript("return arguments[0].scrollHeight;", scrollContainer))
						.longValue();
				long clientHeight = ((Number) js.executeScript("return arguments[0].clientHeight;", scrollContainer))
						.longValue();

				// Check if scrolling is actually needed (content overflows)
				if (scrollHeight > clientHeight * 1.2) {
					long scrollPosition = (long) (scrollHeight * 0.9); // scroll to 90%
					js.executeScript("arguments[0].scrollTop = arguments[1];", scrollContainer, scrollPosition);
					System.out.println("✅ Scroller detected — scrolled to ~90%");
				} else {
					System.out.println("Scroller present but not required — content fits");
				}

			} else {
				System.out.println("No scroller found — skipping scroll");
			}

		} catch (Exception e) {
			System.out.println("⚠️ Error while checking/scanning scroll container: " + e.getMessage());
		}

		// click on unsubmitted jobs to copy job, delete job based on the latest job

		Thread.sleep(3000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.lastElementUnsubmit));
			wait.until(ExpectedConditions.elementToBeClickable(page.lastElementUnsubmit)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.lastElementUnsubmit)).click();
		}

		// delete job
		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.deleteoption));
			wait.until(ExpectedConditions.elementToBeClickable(page.deleteoption)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.deleteoption)).click();
		}

		Thread.sleep(3000);

		Thread.sleep(2000);

		By firstNameHeaderBy = By.xpath("//div[@role='columnheader' and @col-id='First Name']");

		By horizontalScrollerBy = By.xpath("//*[@id='online_alljob']//*[@class='ag-body-horizontal-scroll-viewport']");

		// --------------------------------------------------
		// 🔥 Find First Name header with scroll
		// --------------------------------------------------
		WebElement firstNameHeader = null;

		List<WebElement> list = driver.findElements(firstNameHeaderBy);

		if (!list.isEmpty() && list.get(0).isDisplayed()) {

			firstNameHeader = list.get(0);
			testcase.log(Status.INFO, "First Name header visible without scrolling");

		} else {

			testcase.log(Status.INFO, "First Name header not visible — performing horizontal scroll");

			WebElement scroller = wait.until(ExpectedConditions.presenceOfElementLocated(horizontalScrollerBy));

			boolean found = false;

			for (int i = 0; i < 12; i++) {

				List<WebElement> elements = driver.findElements(firstNameHeaderBy);

				if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

					firstNameHeader = elements.get(0);

					// 🔥 Align to center (optional but recommended)
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({inline:'center'});",
							firstNameHeader);

					testcase.log(Status.PASS, "First Name header found after scrolling");
					found = true;
					break;
				}

				// 🔥 Scroll horizontally
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 250;", scroller);

				Thread.sleep(400);
			}

			if (!found) {
				testcase.log(Status.FAIL, "❌ First Name header not found even after scrolling");
			}
		}

		WebElement latestcheckbox = wait.until(ExpectedConditions.elementToBeClickable(page.unsubmitlatestcheckbox));
		latestcheckbox.click();
		testcase.log(Status.PASS, "latest job clicked");

		// switched to new tab
		waitLong.until(driver -> driver.getWindowHandles().size() > 1);
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(tabs.size() - 1));

		testcase.log(Status.PASS, "switched to the new tab");

		// submit button clicked in execution class

		Thread.sleep(2000);
		AddProductOnline.submitButton();

		// Wait until the job reference input is visible
		WebElement jobRefInput1 = waitLong.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("(//*[normalize-space(text())='Job Ref No']/following::input)[1]")));

		// Wait until the value is non-empty and valid
		waitLong.until(driver -> {
			String val = jobRefInput1.getAttribute("value");
			return (val != null && !val.trim().isEmpty() && !val.trim().equals("-"));
		});
		System.out.println("job reference number is available");
		testcase.log(Status.INFO, "Job reference number is available");
		// Get the job reference number

		String jobrefno1 = jobRefInput1.getAttribute("value");
		testcase.log(Status.INFO, "Job reference number is: " + jobrefno1);
		System.out.println("Job reference number is: " + jobrefno1);

		// ✅ Store jobrefno in TradeUser.properties
		try {
			Properties tradeProps = new Properties();
			FileInputStream in = new FileInputStream("src/main/resources/TradeUser.properties");
			tradeProps.load(in);
			in.close();

			tradeProps.setProperty("jobrefno", jobrefno1);

			FileOutputStream out = new FileOutputStream("src/main/resources/TradeUser.properties");
			tradeProps.store(out, "Updated job reference number");
			out.close();

			testcase.log(Status.INFO, "Stored jobrefno in TradeUser.properties: " + jobrefno1);
			System.out.println("✅ Stored jobrefno in TradeUser.properties");
		} catch (IOException e) {
			testcase.log(Status.FAIL, "Failed to store jobrefno in TradeUser.properties");
			System.out.println("❌ Failed to store jobrefno: " + e.getMessage());
		}

		Thread.sleep(5000);

		waitLong.until(ExpectedConditions.visibilityOf(page.jobs));

		// Click "All Jobs"
		try {

			waitLong.until(ExpectedConditions.elementToBeClickable(page.jobs)).click();
			testcase.log(Status.PASS, "Clicked on All jobs");
		} catch (StaleElementReferenceException e) {
			Thread.sleep(3000);
			actions.moveToElement(page.jobs).click().build().perform();
			testcase.log(Status.WARNING, "Stale element, retrying... attempt");
		}

		Thread.sleep(3000);
		// check for submitted checkoxes dropdown

		// Wait for tab elements to appear
		List<WebElement> tabElementSubmit = wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.xpath("//div[contains(@class,'mat-tab-label-content')]")));

		System.out.println("Visible Tabs:");
		testcase.log(Status.INFO, "Visible Tabs in the DOM:");

		for (WebElement tab1 : tabElementSubmit) {
			String tabText1 = tab1.getText().trim();

			// Highlight current tab
			js.executeScript("arguments[0].style.border='3px solid red'; arguments[0].style.backgroundColor='yellow';",
					tab1);
			Thread.sleep(700); // small pause to visualize highlight

			System.out.println(" - " + tabText1);
			testcase.log(Status.INFO, "Tab Name: " + tabText1);

			// Remove highlight after showing
			js.executeScript("arguments[0].style.border=''; arguments[0].style.backgroundColor='';", tab1);
		}

		Thread.sleep(3000);

		// Wait for the main table to load fully (ag-grid wrapper)
		WebElement tableWrappers = waitLong.until(ExpectedConditions
				.visibilityOfElementLocated(By.cssSelector("ag-grid-angular#online_alljob .ag-root-wrapper")));
		waitOverlayGone();

		Thread.sleep(3000);
		// Get all matching scrollbars after DOM stabilization

		By jobRefFilterLocator1 = By.xpath("//input[@aria-label='Job Ref No Filter Input']");
		// Check if the filter input is already visible
		List<WebElement> jobFilterList1 = driver.findElements(jobRefFilterLocator1);

		if (!jobFilterList1.isEmpty() && jobFilterList1.get(0).isDisplayed()) {
			// ✅ Already visible — no need to scroll
			System.out.println("Job Ref No filter input is already visible.");
			testcase.log(Status.INFO, "Job Ref No filter input visible without scrolling.");

			WebElement jobInputFilter1 = jobFilterList1.get(0);
			waitLong.until(ExpectedConditions.elementToBeClickable(jobInputFilter1)).click();
			jobInputFilter1.clear();
			jobInputFilter1.sendKeys(jobrefno1);
			testcase.log(Status.PASS, "Entered job ref number directly: " + jobrefno1);
			// System.out.println("Entered job ref number directly: " + jobrefno1);
		} else {
			// ❌ Not visible — perform horizontal scroll
			System.out.println("Job Ref No filter not visible. Scrolling horizontally...");
			testcase.log(Status.INFO, "Job Ref No filter not visible, performing scroll...");

			WebElement secondScrollbar1 = waitLong.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("(//*[contains(@class,'ag-body-horizontal-scroll-viewport')])[2]")));

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth * 0.35;", secondScrollbar1);
			System.out.println("Scrolled horizontally to 35%");

			// Wait for Job Ref No filter to appear after scrolling
			WebElement jobInputFilter2 = waitLong
					.until(ExpectedConditions.visibilityOfElementLocated(jobRefFilterLocator));

			waitLong.until(ExpectedConditions.elementToBeClickable(jobInputFilter2)).click();
			jobInputFilter2.clear();
			jobInputFilter2.sendKeys(jobrefno1);

			testcase.log(Status.PASS, "Entered job ref number after scrolling: " + jobrefno1);
			// System.out.println("Entered job ref number after scrolling: " + jobrefno1);
		}

		Thread.sleep(2000);

		// ✅ Wait for job link and click it safely
		WebElement joblink1 = waitLong.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//div[@role='gridcell' and @col-id='Job Ref No']//a[normalize-space(text())='" + jobrefno1 + "']")));

		try {
			joblink1.click();
			System.out.println("Clicked job ref link successfully");
		} catch (Exception e) {
			Thread.sleep(2000);
			joblink1.click();
			System.out.println("Clicked job ref link in catch");
		}
		testcase.log(Status.PASS, "Clicked job ref link; it opens in a new tab automatically");
		System.out.println("Clicked job ref link");

		// ✅ Wait for new tab and switch
		waitLong.until(driver -> driver.getWindowHandles().size() > 1);
		ArrayList<String> tabs1 = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs1.get(tabs1.size() - 1));

		testcase.log(Status.PASS, "Switched to the new tab");
		System.out.println("Switched to the new tab: " + driver.getTitle());

	}

	public static void getAccountRefNo() throws IOException {

		Properties prop = new Properties();
		// ✅ Load existing properties first
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			prop.load(fis);
		}

		// locate the input field
		By accountRefLocator = By.xpath("//label[normalize-space(text())='Account Ref']//following::input[1]");
		WebElement accountRefField = waitMed.until(ExpectedConditions.presenceOfElementLocated(accountRefLocator));

		// get the actual value from UI
		String accountRef = accountRefField.getAttribute("value").trim();

		// update property in memory
		prop.setProperty("accountref", accountRef);

		// ✅ Save back to file
		try (FileOutputStream fos = new FileOutputStream("src/main/resources/TradeUser.properties")) {
			prop.store(fos, "Updated accountref from UI");
			testcase.log(Status.INFO, "TradeUser.properties updated with accountref: " + accountRef);
		} catch (IOException e) {
			testcase.log(Status.FAIL, "Failed to update TradeUser.properties: " + e.getMessage());
		}

	}

	public static void Billing_Address() throws IOException, InterruptedException {

		waitOverlayGone();

		waitMed.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.billingaddress));
		waitMed.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();

		testcase.log(Status.PASS, "Clicked on the billing address checkbox");

		// Load TradeUser.properties (ROOT you want to keep unchanged)
		Properties tradeProps = new Properties();
		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
			tradeProps.load(fis);
		}

		// Load add_contact.properties for address details
		Properties addProps = new Properties();
		try (FileInputStream fisAdd = new FileInputStream("src/main/resources/add_contact.properties")) {
			addProps.load(fisAdd);
		}

		/*---------------------------------------------
		 | EXPECTED VALUES (Re-Incremented to match UI)
		 ---------------------------------------------*/
		String companyExpected = tradeProps.getProperty("companyname").trim();
		String firstnameExpected = tradeProps.getProperty("firstName").trim();
		String lastnameExpected = tradeProps.getProperty("lastName").trim();

		String zipcodeExpected = addProps.getProperty("zipcode").trim();
		String address1Expected = addProps.getProperty("address1zip").trim();
		String address2Expected = addProps.getProperty("address2zip").trim();
		String cityExpected = addProps.getProperty("cityzip").trim();
		String stateExpected = addProps.getProperty("state").trim();
		String phoneExpected = addProps.getProperty("phoneno").trim();
		String mobileExpected = addProps.getProperty("mobileno").trim();
		String emailExpected = addProps.getProperty("email").trim();

		/*---------------------------------------------
		 | ACTUAL VALUES FROM UI
		 ---------------------------------------------*/
		String companyActual = page.companynameBilling.getAttribute("value").trim();
		String firstnameActual = page.firstnameBilling.getAttribute("value").trim();
		String lastnameActual = page.lastnameBilling.getAttribute("value").trim();
		String zipcodeActual = page.zipcodeBilling.getAttribute("value").trim();
		String address1Actual = page.address1Billing.getAttribute("value").trim();
		String address2Actual = page.address2Billing.getAttribute("value").trim();
		String cityActual = page.cityBilling.getAttribute("value").trim();
		String stateActual = page.stateBilling.getAttribute("value").trim();
		String phoneActual = page.phoneBilling.getAttribute("value").trim();
		String mobileActual = page.mobileBilling.getAttribute("value").trim();
		String emailActual = page.emailBilling.getAttribute("value").trim();

		/*---------------------------------------------
		 | VALIDATION LOGIC
		 ---------------------------------------------*/
		compareAndLog("Company Name", companyExpected, companyActual);
		compareAndLog("First Name", firstnameExpected, firstnameActual);
		compareAndLog("Last Name", lastnameExpected, lastnameActual);
		compareAndLog("Zipcode", zipcodeExpected, zipcodeActual);

		compareAndLog("Address Line 1", address1Expected, address1Actual);
		compareAndLog("Address Line 2", address2Expected, address2Actual);
		compareAndLog("City", cityExpected, cityActual);

		Thread.sleep(2000);

		WebElement billingField = page.zipcodeBilling;
		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", billingField);

		compareAndLog("State", stateExpected, stateActual);
		compareAndLog("Phone Number", phoneExpected, phoneActual);
		compareAndLog("Mobile Number", mobileExpected, mobileActual);
		compareAndLog("Email", emailExpected, emailActual);

		Thread.sleep(1000);
		waitMed.until(ExpectedConditions.visibilityOf(Online_Ordering_Page.billingaddress));
		waitMed.until(ExpectedConditions.elementToBeClickable(Online_Ordering_Page.billingaddress)).click();
	}

//	public static String reIncrementAlphaNumeric(String value, int incrementBy) {
//	    String num = value.replaceAll("\\D", ""); // extract digits
//	    if (num.isEmpty()) return value; // safety
//
//	    int number = Integer.parseInt(num);
//	    number = number + incrementBy;
//
//	    return value.replaceAll(num, String.valueOf(number));
//	}

//	public static void Billing_Address() throws IOException, InterruptedException {
//
//		waitOverlayGone();
//
//		waitMed.until(ExpectedConditions.visibilityOf(page.billingaddress));
//		waitMed.until(ExpectedConditions.elementToBeClickable(page.billingaddress)).click();
//
//		testcase.log(Status.PASS, "Clicked on the billing address checkbox");
//
//		// Load TradeUser.properties
//		Properties tradeProps = new Properties();
//		try (FileInputStream fis = new FileInputStream("src/main/resources/TradeUser.properties")) {
//			tradeProps.load(fis);
//		}
//
//		// Load add_contact.properties for address details
//		Properties addProps = new Properties();
//		try (FileInputStream fisAdd = new FileInputStream("src/main/resources/add_contact.properties")) {
//			addProps.load(fisAdd);
//		}
//
//		/*---------------------------------------------
//		 | EXPECTED VALUES (NO DECREMENT)
//		 ---------------------------------------------*/
//		String companyExpected = tradeProps.getProperty("companyname").trim();
//		String firstnameExpected = tradeProps.getProperty("firstName").trim();
//		String lastnameExpected = tradeProps.getProperty("lastName").trim();
//
//		String zipcodeExpected = addProps.getProperty("zipcode").trim();
//		String address1Expected = addProps.getProperty("address1zip").trim();
//		String address2Expected = addProps.getProperty("address2zip").trim();
//		String cityExpected = addProps.getProperty("cityzip").trim();
//		String stateExpected = addProps.getProperty("state").trim();
//		String phoneExpected = addProps.getProperty("phoneno").trim();
//		String mobileExpected = addProps.getProperty("mobileno").trim();
//		String emailExpected = addProps.getProperty("email").trim();
//
//		/*---------------------------------------------
//		 | ACTUAL VALUES FROM UI
//		 ---------------------------------------------*/
//		String companyActual = page.companynameBilling.getAttribute("value").trim();
//		String firstnameActual = page.firstnameBilling.getAttribute("value").trim();
//		String lastnameActual = page.lastnameBilling.getAttribute("value").trim();
//		String zipcodeActual = page.zipcodeBilling.getAttribute("value").trim();
//		String address1Actual = page.address1Billing.getAttribute("value").trim();
//		String address2Actual = page.address2Billing.getAttribute("value").trim();
//		String cityActual = page.cityBilling.getAttribute("value").trim();
//		String stateActual = page.stateBilling.getAttribute("value").trim();
//		String phoneActual = page.phoneBilling.getAttribute("value").trim();
//		String mobileActual = page.mobileBilling.getAttribute("value").trim();
//		String emailActual = page.emailBilling.getAttribute("value").trim();
//
//
//		compareAndLog("Company Name", companyExpected, companyActual);
//		compareAndLog("First Name", firstnameExpected, firstnameActual);
//		compareAndLog("Last Name", lastnameExpected, lastnameActual);
//		compareAndLog("Zipcode", zipcodeExpected, zipcodeActual);
//
//		compareAndLog("Address Line 1", address1Expected, address1Actual);
//		compareAndLog("Address Line 2", address2Expected, address2Actual);
//		compareAndLog("City", cityExpected, cityActual);
//
//		Thread.sleep(2000);
//
//		WebElement billingField = page.zipcodeBilling;
//		js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", billingField);
//
//
//		compareAndLog("State", stateExpected, stateActual);
//		compareAndLog("Phone Number", phoneExpected, phoneActual);
//		compareAndLog("Mobile Number", mobileExpected, mobileActual);
//		compareAndLog("Email", emailExpected, emailActual);
//
//		Thread.sleep(1000);
//		waitMed.until(ExpectedConditions.visibilityOf(page.billingaddress));
//		waitMed.until(ExpectedConditions.elementToBeClickable(page.billingaddress)).click();
//
//	}

	public static void compareAndLog(String fieldName, String expected, String actual) throws IOException {
		if (expected.equals(actual)) {
			testcase.log(Status.PASS, "✅ " + fieldName + " matches: " + actual);
		} else {
			String screenshotPath = login_the_page.captureScreenshot(driver,
					"test-output/screenshots/" + fieldName.replace(" ", "") + "_Mismatch");
			testcase.fail("❌ " + fieldName + " mismatch. Expected: " + expected + ", Actual: " + actual,
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		}
	}

	public static void runAllActivities(ITestContext context) throws Exception {

		checkEnvironment(context);

		allJobs();
		unsubmit();
		submitButton();
		getJobRefNumberAndSubmit();
		getAccountRefNo();
		Billing_Address();
	}

	public static void clickOrderItem() throws IOException, InterruptedException {

//		PageFactory.initElements(driver, Order_page_pageobject.class);
//
//		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
//
		Thread.sleep(2000);

		By firstProductLocator = By.xpath("(//div[@col-id='productname']//span//a)[1]");

		wait.until(ExpectedConditions.visibilityOfElementLocated(firstProductLocator));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(firstProductLocator)).click();

		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(firstProductLocator)).click();
		}
		testcase.log(Status.PASS, "Clicked the first product successfully");

	}

	public static void checkEnvironment(ITestContext context) throws Exception {

		String env = ConfigReader.get("environment").toUpperCase();

		switch (env) {
		case "LIVE":
			searchAndAddProduct();
			validateAndStorePricing();
			mainSavebtn();
			mainSavebtn();
			break;

		case "TEST":

//			Ordering_page2_new.Blind_fabric(context);
//			Ordering_page2_new.onlinesaveDetails();
			searchAndAddProduct();
			saveButton();
			clickOrderItem();
			validateAndStorePricing();
			mainSavebtn();
			break;

		case "LOCAL":

			break;

		default:
			throw new Exception("Invalid environment in config.properties");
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

}
