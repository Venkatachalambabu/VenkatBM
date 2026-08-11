package Add_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
//import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.ElementClickInterceptedException;

import com.aventstack.extentreports.Status;

public class Add_Option_Multi extends New_Blindfabric_formsetup {

	public static List<String> beforeaddoption = new ArrayList<String>();

	public static Properties prop3;
	public static String optionString;

	private static final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	protected static void waitForOverlaysToDisappear() {
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		} catch (Exception ignore) {
		}
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
		} catch (Exception ignore) {
		}
	}

	private static void sendKeysWhenVisible(WebElement element, String text) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(element));
		el.clear();
		el.sendKeys(text);
	}

	private static void clickWithRetries(WebElement element) {
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		element.click();
		return;

	}

	private static void clickWithRetry(WebElement element) {
		waitForOverlaysToDisappear();

		for (int i = 1; i <= 4; i++) {
			try {
				wait.until(ExpectedConditions.visibilityOf(element));
				wait.until(ExpectedConditions.elementToBeClickable(element));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);

				element.click();
				return; // success
			} catch (ElementClickInterceptedException e) {
				// If click blocked → use JS Click fallback
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
				return;
			} catch (StaleElementReferenceException e) {
				// re-locate element to avoid stale element
				try {
					Thread.sleep(400);
				} catch (Exception ignored) {
				}
				continue;
			} catch (Exception e) {
				try {
					Thread.sleep(500);
				} catch (Exception ignored) {
				}
			}
		}

		throw new RuntimeException("❌ Failed to click even after 4 retry attempts");
	}

	public static Properties options() throws IOException {

		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop3 = new Properties();
		prop3.load(fis);

		return prop3;

	}

	public static void add_new_option() throws IOException, InterruptedException {

		testcase = extents.createTest("Add New multi Option And link ");

		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		prop3 = new Properties();
		prop3.load(fis);
		waitForOverlaysToDisappear();

		optionString = prop3.getProperty("optionname");

		testcase.log(Status.INFO, "option string value" + optionString);
		System.out.println(" option string value" + optionString);

		String bg = "//*[text()=' " + formproperty().getProperty("multilist") + "  ']";

		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(bg)));

		wait.until(ExpectedConditions.visibilityOf(element));
		clickWithRetries(element);
		testcase.log(Status.INFO, "Click the list option field");

		waitForOverlaysToDisappear();

		PageFactory.initElements(driver, Add_product_pageobject.class);

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkoptionbox));
		beforeaddoption.add(Add_product_pageobject.linkoptionbox.getText());

		if (Add_product_pageobject.fieldname.getAttribute("value").equals(element.getText())) {
			testcase.log(Status.PASS, "list option correctly opened");
		} else {
			testcase.log(Status.FAIL, "option wronly open*");
		}

		clickWithRetries(Add_product_pageobject.linkoptionplus);
		testcase.log(Status.INFO, "Click Plus button to open the exixting option pop-up");
		waitForOverlaysToDisappear();

		try {
			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewoption));
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.addnewoption)).click();

		} catch (Exception e) {
			Thread.sleep(2000);
			Add_product_pageobject.addnewoption.click();
		}

//		Add_product_pageobject.addnewoption.click();
		testcase.log(Status.INFO, "Click + Add New Option button");
		waitForOverlaysToDisappear();

		PageFactory.initElements(driver, Add_Option_pageobject.class);
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionname));
		sendKeysWhenVisible(Add_Option_pageobject.optionname, prop3.getProperty("optionname"));
		testcase.log(Status.INFO, "Enter the option name");

		String optionamestring = prop3.getProperty("optionname").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(optionamestring);
		nameInt++; // Increment the numeric value
		String nameplus = prop3.getProperty("optionname").replaceAll("[0-9]", "") + String.format("%02d", nameInt);

		prop3.setProperty("optionname", nameplus);

		sendKeysWhenVisible(Add_Option_pageobject.optioncode, prop3.getProperty("optioncode"));
		testcase.log(Status.INFO, "Enter the Option code");

		String optioncodestring = prop3.getProperty("optioncode").replaceAll("[^0-9]", "");
		int codeInt = Integer.parseInt(optioncodestring);
		codeInt++;
		String codeplus = prop3.getProperty("optioncode").replaceAll("[0-9]", "") + String.format("%02d", codeInt);

		prop3.setProperty("optioncode", codeplus);

		sendKeysWhenVisible(Add_Option_pageobject.description, prop3.getProperty("description"));
		testcase.log(Status.INFO, "Enter the description");

		clickWithRetries(Add_Option_pageobject.supplierdropdown);
		testcase.log(Status.INFO, "Click the Supplier field to open the drop down");
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.selectsupplier));
		clickWithRetries(Add_Option_pageobject.selectsupplier);
		testcase.log(Status.INFO, "Select the Supplier");

		try {
			clickWithRetry(Add_Option_pageobject.optionhasprice);
		} catch (Exception e) {
			Thread.sleep(2000);
			clickWithRetry(Add_Option_pageobject.optionhasprice);
		}

		testcase.log(Status.INFO, "Click the Option has Price toggle button");

		sendKeysWhenVisible(Add_Option_pageobject.unitcost, prop3.getProperty("unitcost"));
		testcase.log(Status.INFO, "Enter Unit cost value");

		// new code added here

//		// 🔹 Expected value
//		String expectedValue = prop3.getProperty("unitcost");
//
//		Map<String, By> fieldMap = new LinkedHashMap<>();
//
//		fieldMap.put("Retail Selling Price", By.xpath("//input[@placeholder='Retail Selling Price']"));
//		fieldMap.put("Contractor Selling Price", By.xpath("//input[@placeholder='Contractor Selling Price']"));
//		fieldMap.put("Dealers Selling Price", By.xpath("//input[@placeholder='Dealers Selling Price']"));
//		fieldMap.put("Builder Selling Price", By.xpath("//input[@placeholder='Builder Selling Price']"));
//		fieldMap.put("ECommerce Selling Price", By.xpath("//input[@placeholder='ECommerce Selling Price']"));
//
//		for (Map.Entry<String, By> entry : fieldMap.entrySet()) {
//
//			String fieldName = entry.getKey();
//			WebElement field = driver.findElement(entry.getValue());
//
//			String actualValue = field.getAttribute("value").trim();
//
//			if (actualValue.equals(expectedValue)) {
//				testcase.log(Status.PASS, fieldName + " value matched → " + actualValue);
//			} else {
//				testcase.log(Status.FAIL,
//						fieldName + " mismatch → Expected: " + expectedValue + " | Actual: " + actualValue);
//			}
//
//			// Editable check
//			if (!field.isEnabled() || field.getAttribute("readonly") != null) {
//				testcase.log(Status.PASS, fieldName + " is NOT editable");
//			} else {
//				testcase.log(Status.FAIL, fieldName + " is editable");
//			}
//		}
//
//		sendKeysWhenVisible(Add_Option_pageobject.retailmarkup, prop3.getProperty("retailvalue"));
//		testcase.log(Status.INFO, "Entered Retail Markup value");
//
//		// 🔹 Get values from property
//		String unitCostStr = prop3.getProperty("unitcost"); // e.g. 25
//		String retailMarkupStr = prop3.getProperty("retailvalue"); // e.g. 2
//
//		double unitCost = Double.parseDouble(unitCostStr);
//		double retailMarkup = Double.parseDouble(retailMarkupStr);
//
//		// 🔹 Calculate expected value
//		double expectedValue1 = unitCost * retailMarkup;
//
//		// 🔹 Get actual value from UI
//		WebElement retailSellingPriceField = driver
//				.findElement(By.xpath("//input[@placeholder='Retail Selling Price']"));
//
//		String actualValueStr = retailSellingPriceField.getAttribute("value").trim();
//
//		// 🔥 Handle decimal cases
//		double actualValue = Double.parseDouble(actualValueStr);
//
//		// 🔹 Validation
//		if (actualValue == expectedValue1) {
//			testcase.log(Status.PASS,
//					"Retail Selling Price correct → Expected: " + expectedValue1 + " | Actual: " + actualValue);
//		} else {
//			testcase.log(Status.FAIL,
//					"Retail Selling Price mismatch → Expected: " + expectedValue1 + " | Actual: " + actualValue);
//		}
//
//		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionHasPriceDropdown));
//
//		Select select = new Select(Add_Option_pageobject.optionHasPriceDropdown);
//		select.selectByValue("2");
//
//		// 🔹 Read values from property
//		double unitCost1 = Double.parseDouble(prop3.getProperty("unitcost"));
//		double retailMarkup1 = Double.parseDouble(prop3.getProperty("retailvalue"));
//
//		// 🔹 Calculate expected value (Cost + Percentage)
//		double expectedValue11 = unitCost1 + (unitCost1 * retailMarkup1 / 100);
//
//		// 🔹 Get actual UI value
//		WebElement retailSellingPrice = driver.findElement(By.xpath("//input[@placeholder='Retail Selling Price']"));
//
//		String actualStr = retailSellingPrice.getAttribute("value").trim();
//		double actualValue1 = Double.parseDouble(actualStr);
//
//		// 🔹 Validation
//		if (Math.round(actualValue1 * 100.0) / 100.0 == Math.round(expectedValue11 * 100.0) / 100.0) {
//
//			testcase.log(Status.PASS,
//					"Retail Selling Price correct → Expected: " + expectedValue11 + " | Actual: " + actualValue1);
//
//		} else {
//
//			testcase.log(Status.FAIL,
//					"Retail Selling Price mismatch → Expected: " + expectedValue11 + " | Actual: " + actualValue1);
//		}
//
//		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionHasPriceDropdown));
//
//		Select select1 = new Select(Add_Option_pageobject.optionHasPriceDropdown);
//		select1.selectByValue("3");
//
//		Map<String, By> markupFields = new LinkedHashMap<>();
//
//		markupFields.put("Retail Markup", By.xpath("//input[@placeholder='Retail Markup']"));
//		markupFields.put("Contractor Markup", By.xpath("//input[@placeholder='Contractor Markup']"));
//		markupFields.put("Dealers Markup", By.xpath("//input[@placeholder='Dealers Markup']"));
//		markupFields.put("Builder Markup", By.xpath("//input[@placeholder='Builder Markup']"));
//		markupFields.put("ECommerce Markup", By.xpath("//input[@placeholder='ECommerce Markup']"));
//
//		for (Map.Entry<String, By> entry : markupFields.entrySet()) {
//
//			String fieldName = entry.getKey();
//
//			WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(entry.getValue()));
//
//			if (!field.isEnabled() || field.getAttribute("readonly") != null) {
//				testcase.log(Status.PASS, fieldName + " is NOT editable");
//			} else {
//				testcase.log(Status.FAIL, fieldName + " is editable");
//			}
//		}
//
//		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.retailSellingPrice));
//
//		Add_Option_pageobject.retailSellingPrice.clear();
//		// Enter invalid value
//		Add_Option_pageobject.retailSellingPrice.sendKeys("abc");
//
//		testcase.log(Status.INFO, "Entered invalid value 'abc' in Retail Selling Price");
//		// ===============================
//		// 🔹 STEP 3: Validate error message
//		// ===============================
//
//		By errorMsgBy = By.xpath("//*[contains(text(),'Only numeric with two decimal places are allowed')]");
//
//		WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsgBy));
//
//		String errorText = errorMsg.getText().trim();
//
//		if (errorText.contains("Only numeric")) {
//			testcase.log(Status.PASS, "Validation message displayed correctly → " + errorText);
//		} else {
//			testcase.log(Status.FAIL, "Validation message NOT displayed properly");
//		}
//
//		// ===============================
//		// 🔹 STEP 4: Enter valid value (55)
//		// ===============================
//
//		Add_Option_pageobject.retailSellingPrice.clear();
//		Add_Option_pageobject.retailSellingPrice.sendKeys("55");
//
//		testcase.log(Status.PASS, "Entered valid value");
//
//		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionHasPriceDropdown));
//
//		Select select2 = new Select(Add_Option_pageobject.optionHasPriceDropdown);
//		select2.selectByValue("1");
//
//		sendKeysWhenVisible(Add_Option_pageobject.retailmarkup, prop3.getProperty("retailvalue"));
//		testcase.log(Status.INFO, "Entered Retail Markup value");

		Thread.sleep(1000);
		try {
			clickWithRetries(Add_Option_pageobject.optionhasstock);
		} catch (Exception e) {
			testcase.log(Status.INFO, "Click the Option has Stock toggle button");
		}

		waitForOverlaysToDisappear();
		clickWithRetries(Add_Option_pageobject.optionsavebtn);
		testcase.log(Status.INFO, "Click the save button to save the option");
		waitForOverlaysToDisappear();

		try {
			clickWithRetries(Add_Option_pageobject.optioncancelbtn);
		} catch (Throwable e) {
			testcase.log(Status.PASS, "Successfully add a option");

		}

		FileOutputStream outputStream = new FileOutputStream(f);
		prop3.store(outputStream, prop3.getProperty(""));
		outputStream.close();

	}

	public static void link_the_option() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_Option_pageobject.class);
		waitForOverlaysToDisappear();
		String optionamestring = prop3.getProperty("optionname").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(optionamestring);
		nameInt--; // Increment the numeric value
		String nameplus = prop3.getProperty("optionname").replaceAll("[0-9]", "") + String.format("%02d", nameInt);
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionsearch));
		Add_Option_pageobject.optionsearch.clear();
		Add_Option_pageobject.optionsearch.sendKeys(nameplus);
//		sendKeysWhenVisible(Add_Option_pageobject.optionsearch, nameplus);

		waitForOverlaysToDisappear();
//		try {
//			wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optioncheckboxs));
//			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optioncheckboxs)).click();
//		} catch (Throwable e) {
//			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", Add_Option_pageobject.optioncheckboxs);
//		}

		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optioncheckboxs));
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optioncheckboxs)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			Add_Option_pageobject.optioncheckboxs.click();
		}

		testcase.log(Status.INFO, "Click  Option check box");

		// removed unused variable capture of checkbox text

		PageFactory.initElements(driver, Add_product_pageobject.class);
		Add_product_pageobject.linkoption.click();
		testcase.log(Status.INFO, "Click the Link option button to link the option");

		Thread.sleep(3000);
//		String afteraddoption=Add_product_pageobject.linkoptionbox.getText();
		List<String> afteraddoption = new ArrayList<String>();
		afteraddoption.add(Add_product_pageobject.linkoptionbox.getText());

		if (beforeaddoption.equals(afteraddoption)) {
			testcase.log(Status.FAIL, "Option not linked");
		} else {
			testcase.log(Status.PASS, "Option Successfully linked with the product");
		}
		Thread.sleep(3000);
		try {
			Add_product_pageobject.linkoptionbox.click();
		} catch (Exception e) {
			Thread.sleep(1000);
			Add_product_pageobject.linkoptionbox.click();
		}
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Click Linked option box to open  ");

		PageFactory.initElements(driver, Add_Option_pageobject.class);

		WebElement listPanel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("listOptions")));
		WebElement optionelement = wait.until(driver1 -> {
			try {
				return listPanel.findElement(By.xpath(".//*[normalize-space(text())='" + optionString + "']"));
			} catch (Throwable ignore) {
				return null;
			}
		});
		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'});", optionelement);
		String op = optionelement.getText();
		if (optionelement.isDisplayed()) {
			testcase.log(Status.PASS, "option displayed successfully" + op);
		} else {
			testcase.log(Status.FAIL, "*option not linked");
		}
		int k = 0;
		try {
			for (int i = 1; i <= 20; i++) {
				WebElement element = driver.findElement(By
						.xpath("(//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[" + i + "]/div[1])[2]"));
				element.getText();
				k++;
			}

		} catch (Throwable e) {

			testcase.log(Status.INFO, "Linked option count: " + k);
		}
		testcase.log(Status.INFO, "Linked option count: " + k);

		clickWithRetries(Add_Option_pageobject.optionlistcancelbtn);
	}

	public static void save_the_options() throws InterruptedException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
		waitForOverlaysToDisappear();

//		try {
//			Add_product_pageobject.optiondefaultmulti.click();
//			Thread.sleep(1000);
//			Add_product_pageobject.selectdefaultoption.click();
//		} catch (Throwable e) {
//			// TODO: handle exception
//		}
//		try {
//			Thread.sleep(1000);
//			Select select =new Select(Add_product_pageobject.optiondefaultsingle);
//			select.selectByIndex(1);
//		} catch (Throwable e) {
//			
//		}
//		

		clickWithRetries(Add_product_pageobject.multiselect);
		testcase.log(Status.INFO, "Click multi select radio button");
		clickWithRetries(Add_product_pageobject.optiondefaultmulti);
		testcase.log(Status.INFO, "Click default box field");
		clickWithRetries(Add_product_pageobject.selectdefaultoption);
		waitForOverlaysToDisappear();

		String mdefault = Add_product_pageobject.optiondefaultmulti.getText();

		testcase.log(Status.INFO, "Select desierd deafult field multiple-" + mdefault);

//		Add_product_pageobject.singelselect.click();
//		Thread.sleep(1000);
//		testcase.log(Status.INFO, "Click single select radio button");
//
//		Select select = new Select(Add_product_pageobject.optiondefaultsingle);
//		select.selectByIndex(1);
//
//		String sdefault = select.getFirstSelectedOption().getText();
//		testcase.log(Status.INFO, "Select deafult option-" + sdefault);

		waitForOverlaysToDisappear();
		clickWithRetries(Add_product_pageobject.fieldsavebtn);
		testcase.log(Status.INFO, "Save the Option field");
	}

	public static void subfield() throws InterruptedException, IOException {

		waitForOverlaysToDisappear();

		String substring = "//*[text()=' " + formproperty().getProperty("multilist") + "  ']";

		WebElement subelement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(substring)));

		Actions actions = new Actions(driver);

		actions.moveToElement(subelement).moveToElement(subelement, -60, 0).click().build().perform();

		waitForOverlaysToDisappear();
		testcase.log(Status.INFO, "Click sub option  button");

		try {
			String op = "//*[text()=' " + optionString + "  ']";
			WebElement element3 = driver.findElement(By.xpath(op));
			if (element3.isDisplayed()) {

				testcase.log(Status.PASS, "linked option successfully viewed" + element3.getText());
			} else {
				testcase.log(Status.FAIL, "linked option not viewed" + element3.getText());
			}
		} catch (Throwable e) {
			// TODO: handle exception
		}

		try {
			String op = "//*[text()=' " + prop3.getProperty("optionname") + "  ']";
			WebElement element3 = driver.findElement(By.xpath(op));
			if (element3.isDisplayed()) {

				testcase.log(Status.PASS, "linked option successfully viewed" + element3.getText());
			} else {
				testcase.log(Status.FAIL, "linked option not viewed" + element3.getText());
			}
		} catch (Throwable e) {
			// TODO: handle exception
		}

		int k = 0;
		try {
			for (int i = 2; i <= 20; i++) {
				WebElement element = driver.findElement(By.xpath("(//*[@col-id='Option Name'])[" + i + "]"));
				element.getText();
				k++;
			}

		} catch (Throwable e) {

			testcase.log(Status.INFO, "Linked option count sub view: " + k);
		}

		waitForOverlaysToDisappear();

	}

	public static void threedotoptions() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_Option_pageobject.class);
		waitForOverlaysToDisappear();

		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		prop3 = new Properties();
		prop3.load(fis);
		// read optionnameT if needed; not used currently

		String substring = "//*[text()=' " + formproperty().getProperty("multilist") + "  ']";
//
//		WebElement subelement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(substring)));
//		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", subelement);
//		try {
//			subelement.click();
//		} catch (org.openqa.selenium.ElementClickInterceptedException e) {
//			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", subelement);
//		}
		waitForOverlaysToDisappear();
		int attempts = 0;
		boolean popupOpened = false;
		while (attempts < 3 && !popupOpened) {
			attempts++;
			waitForOverlaysToDisappear();
			WebElement threeDot = wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.threedot));
			((org.openqa.selenium.JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block:'center'});", threeDot);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(threeDot)).click();
			} catch (org.openqa.selenium.ElementClickInterceptedException e) {
				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", threeDot);
			}
			waitForOverlaysToDisappear();
			WebElement addNewMenu = wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.threedotaddnew));
			((org.openqa.selenium.JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block:'center'});", addNewMenu);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(addNewMenu)).click();
			} catch (org.openqa.selenium.ElementClickInterceptedException e) {
				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", addNewMenu);
			}
			waitForOverlaysToDisappear();

			Thread.sleep(2000);

		}
		// Final assurance
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionname));

		String optionT = prop3.getProperty("optionnameT");

		Add_Option_pageobject.optionname.sendKeys(prop3.getProperty("optionnameT"));
		testcase.log(Status.INFO, "Enter the option name");

		String optionamestring = prop3.getProperty("optionnameT").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(optionamestring);
		nameInt++; // Increment the numeric value
		String nameplus = prop3.getProperty("optionnameT").replaceAll("[0-9]", "") + String.format("%02d", nameInt);
		prop3.setProperty("optionnameT", nameplus);

		Add_Option_pageobject.optioncode.sendKeys(prop3.getProperty("optioncodeT"));
		testcase.log(Status.INFO, "Enter the Option code");

		String optioncodestring = prop3.getProperty("optioncodeT").replaceAll("[^0-9]", "");
		int codeInt = Integer.parseInt(optioncodestring);
		codeInt++; // Increment the numeric value
		String codeplus = prop3.getProperty("optioncodeT").replaceAll("[0-9]", "") + String.format("%02d", codeInt);

		prop3.setProperty("optioncodeT", codeplus);

		Add_Option_pageobject.description.sendKeys(prop3.getProperty("descriptionT"));
		testcase.log(Status.INFO, "Enter the description");

		clickWithRetries(Add_Option_pageobject.supplierdropdown);
		testcase.log(Status.INFO, "Clcik the Supplier field to open the drop down");
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.selectsupplier));
		clickWithRetries(Add_Option_pageobject.selectsupplier);
		testcase.log(Status.INFO, "Select the Supplier");

		clickWithRetry(Add_Option_pageobject.optionhasprice);
		testcase.log(Status.INFO, "Click the Option has Price toggle button");

		sendKeysWhenVisible(Add_Option_pageobject.unitcost, prop3.getProperty("unitcostT"));
		testcase.log(Status.INFO, "Enter Unit cost value");

		clickWithRetry(Add_Option_pageobject.optionhasstock);
		testcase.log(Status.INFO, "Click the Option has Stock toggle button");

		waitForOverlaysToDisappear();
		clickWithRetry(Add_Option_pageobject.optionsavebtn);
		testcase.log(Status.INFO, "Click the save button to save the option");
		waitForOverlaysToDisappear();
		Thread.sleep(2000);
//		try {
//			Add_Option_pageobject.optioncancelbtn.click();
//		} catch (Throwable e) {
//			testcase.log(Status.PASS, "Successfully add a option");

//		}
		waitForOverlaysToDisappear();
		FileOutputStream outputStream = new FileOutputStream(f);
		prop3.store(outputStream, prop3.getProperty(""));
		outputStream.close();

		String op = "//*[text()=' " + optionT + "  ']";
		WebElement element3 = driver.findElement(By.xpath(op));
		if (element3.isDisplayed()) {

			testcase.log(Status.PASS, "linked option successfully viewed from three dot add new" + element3.getText());
		}
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.threedot));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.threedot)).click();

		waitForOverlaysToDisappear();

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.threedotuseexits));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.threedotuseexits)).click();
//		Actions actions2 = new Actions(driver);
//		actions2.moveToElement(Add_Option_pageobject.threedotuseexits).click().perform();
		testcase.log(Status.INFO, "Click  Option check box");
		waitForOverlaysToDisappear();
//		Actions action2=new Actions(driver);
//		action2.moveToElement(Add_Option_pageobject.optionsearch).sendKeys(Add_Option_pageobject.optionsearch, "multioption");

		sendKeysWhenVisible(Add_Option_pageobject.optionsearch, "Multi");

		waitForOverlaysToDisappear();

		try {
			Thread.sleep(2000);
			Add_Option_pageobject.optioncheckboxs.click();
		} catch (Exception e) {
			sendKeysWhenVisible(Add_Option_pageobject.optionsearch, "A");
			waitForOverlaysToDisappear();
			Thread.sleep(2000);
			Add_Option_pageobject.optioncheckboxs.click();
		}

//try {
//	wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optioncheckboxs));
//
//	wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optioncheckboxs)).click();
//
//} catch (Exception e) {
//	Thread.sleep(2000);
//	Add_Option_pageobject.optioncheckboxs.click();
//}

		// Select first 3 row checkboxes with stale-safe re-fetch and JS fallback
//		By rowCheckboxes = By.xpath("//*[@id='optionmyGrids']//div[@role='row']//input[@type='checkbox']");
//		int selectedCount = 0;
//		int index = 0;
//		List<WebElement> initial = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(rowCheckboxes));
//		while (selectedCount < 3 && index < initial.size()) {
//			waitForOverlaysToDisappear();
//			List<WebElement> current = driver.findElements(rowCheckboxes);
//			if (index >= current.size()) { break; }
//			WebElement box = current.get(index);
//			if (!box.isDisplayed()) { index++; continue; }
//			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", box);
//			try {
//				wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(box))).click();
//				selectedCount++;
//				index++;
//				continue;
//			} catch (org.openqa.selenium.StaleElementReferenceException se) {
//				continue; // re-loop to re-fetch
//			} catch (Throwable e) {
//				try {
//					((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", box);
//					selectedCount++;
//					index++;
//				} catch (Throwable ignore) {
//					index++;
//				}
//			}
//		}
//		testcase.log(Status.INFO, "Selected checkboxes: " + selectedCount);

		PageFactory.initElements(driver, Add_product_pageobject.class);

		clickWithRetries(Add_product_pageobject.linkoption);
		testcase.log(Status.INFO, "Click the Link option button to link the option");

		waitForOverlaysToDisappear();

		// new code added for sub fields

		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.multilistSubField1)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.multilistSubField1)).click();
		}

		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.clickThreedotSub)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.clickThreedotSub)).click();
		}

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addFieldSuboption));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.addFieldSuboption)).click();

		// add sub field from option 2
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.fieldNameSub));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.fieldNameSub)).click();

		Add_product_pageobject.fieldNameSub.clear();
		// Send value
		Add_product_pageobject.fieldNameSub.sendKeys("Multioption subfield");
		testcase.log(Status.INFO, "Entered value in Sub Field Name → Multioption subfield");

		Thread.sleep(1000);
		WebElement dropdown = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//select[@formcontrolname='field_type']/following-sibling::div")));

		dropdown.click();

		testcase.log(Status.INFO, "Clicked Field Type dropdown (overlay)");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='calappoinmentdrop']")));
		testcase.log(Status.INFO, "List options dropdown appeared successfully");

		Select select = new Select(Add_product_pageobject.fieldTypeDropdown);
		select.selectByVisibleText("List");

		testcase.log(Status.INFO, "Selected Field Type → List");

		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionname1btn)).click();

		Thread.sleep(1000);
		try {
			Add_product_pageobject.newoptionsub.click();
		} catch (Exception e) {
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.newoptionsub)).click();
		}

		Thread.sleep(2000);
		WebElement optionInput = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Option Name']")));

		int randomNum = (int) (Math.random() * 1000);
		String optionName = "chain" + String.format("%03d", randomNum);
		testcase.log(Status.INFO, "Generated Option Name → " + optionName);

		optionInput.clear();
		optionInput.sendKeys(optionName);

		testcase.log(Status.INFO, "Entered Option Name → " + optionName);

		prop3.setProperty("suboptionname", optionName);

		// Write back to file
		FileOutputStream fos = new FileOutputStream(f);
		prop3.store(fos, "Updated option name");
		fos.close();

		testcase.log(Status.INFO, "Option Name stored in property file → " + optionName);

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.optionsave));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionsave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionsave)).click();
		}

		Thread.sleep(2000);
	//	waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.filterinput));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.filterinput)).click();
		} catch (Exception e) {
			waitForOverlaysToDisappear();
			Thread.sleep(1500);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.filterinput)).click();
		}

		String subOptionName = prop3.getProperty("suboptionname").trim();

		Add_product_pageobject.filterinput.clear();
		Add_product_pageobject.filterinput.sendKeys(subOptionName);

		waitForOverlaysToDisappear();

		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optioncheckboxs));
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optioncheckboxs)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			Add_Option_pageobject.optioncheckboxs.click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkfabricbtn));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.linkfabricbtn)).click();

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.saveEditOption));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.saveEditOption)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.saveEditOption)).click();
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.multilistsubfield2));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.multilistsubfield2)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.multilistsubfield2)).click();
		}

		Thread.sleep(2000);
		String expectedOption = prop3.getProperty("suboptionname").trim();

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.optionnameCompare));

		String actualOption = Add_product_pageobject.optionnameCompare.getText().trim();

		testcase.log(Status.INFO, "Expected Option → " + expectedOption);
		testcase.log(Status.INFO, "Actual Option → " + actualOption);

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.multilistsubfield3));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.multilistsubfield3)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.multilistsubfield3)).click();
		}

		WebElement container = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@class='field_option internalappend']//*[contains(@class,'ptservicegird')]")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.3;",
				container);

		Thread.sleep(1500);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.clickThreedotSub));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.clickThreedotSub)).click();

		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.addFieldSuboption)).click();

		// add sub field from option 2
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.fieldNameSub));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.fieldNameSub)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.fieldNameSub)).click();
		}

		Add_product_pageobject.fieldNameSub.clear();
		Add_product_pageobject.fieldNameSub.sendKeys("Multioption subfield2");
		testcase.log(Status.INFO, "Entered value in Sub Field Name → Multioption subfield");

		Thread.sleep(1000);
		WebElement dropdown1 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//select[@formcontrolname='field_type']/following-sibling::div")));

		dropdown1.click();

		testcase.log(Status.INFO, "Clicked Field Type dropdown (overlay)");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='calappoinmentdrop']")));
		testcase.log(Status.INFO, "List options dropdown appeared successfully");

		Select select1 = new Select(Add_product_pageobject.fieldTypeDropdown);
		select1.selectByVisibleText("List");

		testcase.log(Status.INFO, "Selected Field Type → List");

		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionname1btn)).click();

		Thread.sleep(2000);

		sendKeysWhenVisible(Add_Option_pageobject.optionsearch, "Multi");

		waitForOverlaysToDisappear();

		try {
			Thread.sleep(2000);
			Add_Option_pageobject.optioncheckboxs.click();
		} catch (Exception e) {
			sendKeysWhenVisible(Add_Option_pageobject.optionsearch, "A");
			waitForOverlaysToDisappear();
			Thread.sleep(2000);
			Add_Option_pageobject.optioncheckboxs.click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkfabricbtn));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.linkfabricbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.linkfabricbtn)).click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.saveEditOption));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.saveEditOption)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.saveEditOption)).click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.multilastfieldview));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.multilastfieldview)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.multilastfieldview)).click();
		}

		Thread.sleep(2000);
		driver.navigate().refresh();

//		Thread.sleep(2000);
//		updatePricingType();

	}

	public static void updatePricingType() throws InterruptedException, IOException {

		testcase.log(Status.INFO, "Updating pricing types in the multi-list options");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.multilist));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.multilist)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.multilist)).click();
		}

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.clickSecondDropdown));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.clickSecondDropdown)).click();

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.scroller));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.4;",
				Add_Option_pageobject.scroller);

		testcase.log(Status.INFO, "Scrolled 40% inside mat-tab-body");

		Thread.sleep(2000);
		By pricingTypeBy = By.xpath("//select[@id='pricing_type']");

		WebElement pricingDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(pricingTypeBy));

		wait.until(ExpectedConditions.visibilityOf(pricingDropdown));

		Select select = new Select(pricingDropdown);

		select.selectByValue("2");

		testcase.log(Status.PASS, "Selected pricing type → Percentage of price table cost price");

		Thread.sleep(1500);

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionsavebtn));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optionsavebtn)).click();
		} catch (Exception e) {
			Thread.sleep(500);
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optionsavebtn)).click();
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.clickThirdDropdown));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.clickThirdDropdown)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.clickThirdDropdown)).click();
		}

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.scroller));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollTop = arguments[0].scrollHeight * 0.4;",
				Add_Option_pageobject.scroller);

		testcase.log(Status.INFO, "Scrolled 40% inside mat-tab-body");

		Thread.sleep(2000);

		// ── Toggle "Option has Price" slider ON if it is currently OFF ──
		WebElement optionHasPriceSlider = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[text()='Option has Price']//following::div[@class='slider round']")));

		boolean isChecked = (Boolean) ((JavascriptExecutor) driver)
				.executeScript("return arguments[0].previousElementSibling.checked;", optionHasPriceSlider);

		if (!isChecked) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(optionHasPriceSlider)).click();
			} catch (Exception e) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", optionHasPriceSlider);
			}
			testcase.log(Status.INFO, "Option has Price slider was OFF — toggled ON");
		} else {
			testcase.log(Status.INFO, "Option has Price slider already ON — no action needed");
		}

		Thread.sleep(1000);

		By pricetable = By.xpath("//select[@id='pricing_type']");

		WebElement pricetabledropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(pricetable));

		Select sel = new Select(pricetabledropdown);

		sel.selectByVisibleText("Price Table");

		testcase.log(Status.PASS, "Selected pricing type → Price Table");

		Thread.sleep(1000);
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.editpricetable));

		// Force scroll the element into center of viewport first
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({block:'center', inline:'center'});",
				Add_Option_pageobject.editpricetable);

		Thread.sleep(500); // brief pause to let scroll settle

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.editpricetable)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Add_Option_pageobject.editpricetable);
		}

		waitForOverlaysToDisappear();

		By dropdownBy = By.xpath("//select[@name='fieldtypeidht']");

		WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownBy));

		Select select1 = new Select(dropdown);

		String selectedValue = "";
		try {
			selectedValue = select1.getFirstSelectedOption().getText().trim();
		} catch (Exception e) {
			// no option selected yet — selectedValue stays ""
			testcase.log(Status.INFO, "No option selected in fieldtypeidht dropdown — will select mm");
		}

		if (!selectedValue.equals("mm")) {
			select1.selectByVisibleText("mm");
			testcase.log(Status.PASS, "Selected value → mm");
		} else {
			testcase.log(Status.INFO, "mm already selected — no action needed");
		}

		Thread.sleep(2000);

		PageFactory.initElements(driver, Price_table_pageobject.class);
		Thread.sleep(2000);

		Actions outerAction = new Actions(driver);

		// ── Width cell 1: click widthplus1 → enter 1000 ──
		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.widthplus1));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus1)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus1)).click();
		}
		Thread.sleep(2000);

		WebElement wCell1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id=\"pricegroup\"]/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[1]")));
		outerAction.doubleClick(wCell1).build().perform();
		Thread.sleep(500);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(
				driver.findElement(
						By.xpath("//*[@id=\"pricegroup\"]/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[1]")),
				"1000").build().perform();
		Thread.sleep(1000);

		// ── Width cell 2: click widthplus1 → enter 2000 ──
		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.widthplus1));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus1)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus1)).click();
		}
		Thread.sleep(2000);

		WebElement wCell2 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[2]")));
		outerAction.doubleClick(wCell2).build().perform();
		Thread.sleep(500);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(
				driver.findElement(
						By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[2]")),
				"2000").build().perform();
		Thread.sleep(1000);

		// ── Drop cell 1: click dropplus1 → enter 500 ──
		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.dropplus1));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.dropplus1)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.dropplus1)).click();
		}
		Thread.sleep(2000);

		WebElement dCell1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[2]/div[2]")));
		outerAction.doubleClick(dCell1).build().perform();
		Thread.sleep(500);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction
				.sendKeys(driver.findElement(
						By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[2]/div[2]")), "500")
				.build().perform();
		Thread.sleep(1000);

		// ── Drop cell 2: click dropplus1 → enter 1000 ──
		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.dropplus1));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.dropplus1)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.dropplus1)).click();
		}
		Thread.sleep(2000);

		WebElement dCell2 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[3]/div[2]")));
		outerAction.doubleClick(dCell2).build().perform();
		Thread.sleep(500);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(
				driver.findElement(By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[3]/div[2]")),
				"1000").build().perform();
		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.widthplus1));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus1)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus1)).click();
		}
		Thread.sleep(2000);

		WebElement wCell3 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[3]")));
		outerAction.doubleClick(wCell3).build().perform();
		Thread.sleep(500);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(
				driver.findElement(
						By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[3]")),
				"2500").build().perform();

		Thread.sleep(2000);

		WebElement dCell3 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[4]/div[2]")));
		outerAction.doubleClick(dCell3).build().perform();
		Thread.sleep(500);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(
				driver.findElement(By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[4]/div[2]")),
				"1500").build().perform();
		Thread.sleep(1000);

		// ── Width cell 4: click widthplus1 → enter 3000 ──
		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.widthplus1));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus1)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus1)).click();
		}
		Thread.sleep(2000);

		WebElement wCell4 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[4]")));
		outerAction.doubleClick(wCell4).build().perform();
		Thread.sleep(500);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(
				driver.findElement(
						By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[4]")),
				"3000").build().perform();
		Thread.sleep(1000);

		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.dropplus1));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.dropplus1)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.dropplus1)).click();
		}
		Thread.sleep(2000);

		WebElement dCell4 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[5]/div[2]")));
		outerAction.doubleClick(dCell4).build().perform();
		Thread.sleep(500);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(Keys.BACK_SPACE).build().perform();
		Thread.sleep(300);
		outerAction.sendKeys(
				driver.findElement(By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[5]/div[2]")),
				"2000").build().perform();
		Thread.sleep(1000);

		testcase.log(Status.PASS, "Filled all outer width and drop header cells");

		// ─── INNER CELLS — values 10, 20, 30 ... 120 ──────────────────────────────

		int row = 4;
		int column = 4;

		for (int k = 1; k <= row; k++) {
			for (int j = 1; j <= column; j++) {

				// div[k+1] → row 1=div[2], row 2=div[3], row 3=div[4], row 4=div[5]
				// div[j] → col 1=div[1], col 2=div[2], col 3=div[3], col 4=div[4]
				String cellXpath = "//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[" + (k + 1)
						+ "]/div[" + j + "]";

				int cellValue = (k - 1) * column * 10 + j * 10;

				WebElement cell = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(cellXpath)));

				Actions cellAction = new Actions(driver);
				cellAction.doubleClick(cell).build().perform();
				Thread.sleep(500);

				cellAction.sendKeys(Keys.BACK_SPACE).build().perform();
				Thread.sleep(300);
				cellAction.sendKeys(Keys.BACK_SPACE).build().perform();
				Thread.sleep(300);

				WebElement cell2 = driver.findElement(By.xpath(cellXpath));
				cellAction.sendKeys(cell2, String.valueOf(cellValue)).build().perform();
				Thread.sleep(800);
			}
		}

		// ── Click outside to commit the last cell value ──
		new Actions(driver)
				.click(driver.findElement(By.xpath("//*[@id='pricegroup']/div/div[2]/div[2]/div[3]/div[1]/div[1]")))
				.build().perform();
		Thread.sleep(1000);

		testcase.log(Status.PASS, "Filled all inner price table cells (10 → 160)");

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.savePriceTable));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.savePriceTable)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.savePriceTable)).click();
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.saveokbtn));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.saveokbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.saveokbtn)).click();
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.popUpSave));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.popUpSave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.popUpSave)).click();
		}

	}
	
	
	public static List<String> optionNamesList = new ArrayList<>();
	
	
	// In Add_Option_Multi
	public static void storeAlltheOptionNames() throws InterruptedException {

		Thread.sleep(2000);
	    // Always click toggle to ensure THIS row's panel opens
	    WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[8]/div[2]/span/span[2]/span")));
	    
	    ((JavascriptExecutor) driver).executeScript(
	    	    "arguments[0].scrollIntoView({block: 'center', inline: 'center'});", toggle);
	    Thread.sleep(2000);
	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(toggle)).click();
	    } catch (Exception e) {
	    	Thread.sleep(1000);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
	    }
	
	    testcase.log(Status.INFO, "Clicked multilist options toggle");

	    Thread.sleep(2000);
	    
	    By allOptionAnchors = By.xpath(
	        "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div/div/div[1]/span");

	    List<WebElement> optionElements = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(allOptionAnchors));

	    optionNamesList.clear();
	    for (WebElement el : optionElements) {
	        String name = el.getText().trim();
	        if (!name.isEmpty()) {
	            optionNamesList.add(name);
	            testcase.log(Status.INFO, "Stored option name: " + name);
	        }
	    }

	    testcase.log(Status.PASS, "Total multilist options stored: " + optionNamesList.size()
	            + " → " + optionNamesList);
	}

//	public static void storeAlltheOptionNames() throws InterruptedException {
//
//	    // ── Check if the options panel is already open ──
//	    By optionContainer = By.xpath(
//	        "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div");
//
//	    boolean isPanelOpen = false;
//	    try {
//	        List<WebElement> containers = driver.findElements(optionContainer);
//	        isPanelOpen = !containers.isEmpty() && containers.get(0).isDisplayed();
//	    } catch (Exception ignore) {}
//
//	    if (!isPanelOpen) {
//	        // Panel not open — click the toggle to expand
//	        WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	            By.xpath("//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[8]/div[2]/span/span[2]/span")));
//	        try {
//	            wait.until(ExpectedConditions.elementToBeClickable(toggle)).click();
//	        } catch (Exception e) {
//	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
//	        }
//	        Thread.sleep(2000);
//	        testcase.log(Status.INFO, "Options panel was closed — clicked to expand");
//	    } else {
//	        testcase.log(Status.INFO, "Options panel already open — no click needed");
//	    }
//
//	    // ── Get all option names dynamically (works for 3, 4 or any count) ──
//	    // Pattern: div[i]/div[1]/span — getText() returns text whether inside span or span/a
//	    By allOptionSpans = By.xpath(
//	        "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div/div/div[1]/span");
//
//	    List<WebElement> optionElements = wait.until(
//	        ExpectedConditions.visibilityOfAllElementsLocatedBy(allOptionSpans));
//
//	    optionNamesList.clear();
//	    for (WebElement el : optionElements) {
//	        String name = el.getText().trim();
//	        if (!name.isEmpty()) {
//	            optionNamesList.add(name);
//	            testcase.log(Status.INFO, "Stored option name: " + name);
//	        }
//	    }
//
//	    testcase.log(Status.PASS, "Total options stored: " + optionNamesList.size() + " → " + optionNamesList);
//	}

}
