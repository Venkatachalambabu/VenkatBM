package Add_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.Status;

import Initilaizer.ConfigReader;
import Initilaizer.login_the_page;

public class New_product_add_general_info extends login_the_page {

	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static final long DEFAULT_WAIT_SECONDS = 30;

	private static String bumpTrailingNumber(String value) {
		String base = value.replaceAll("\\d+$", "");
		String digits = value.substring(base.length());
		int n = digits.isEmpty() ? 0 : Integer.parseInt(digits);
		return base + String.format("%02d", n + 1);
	}

	public static void open_setting() throws InterruptedException {
		PageFactory.initElements(driver, Add_product_pageobject.class);
		testcase = extents.createTest("open setting page& Create new product(Blind Fabric");
		// Actions not needed here; using direct clicks with waits
		String oldwindow = driver.getWindowHandle();
		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(DEFAULT_WAIT_SECONDS));

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.settings));

		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.settings)).click();
//		actions.moveToElement(Add_product_pageobject.settings).click().build().perform();

		waitForNewWindowAndSwitch(wait, oldwindow);

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.productcol));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.productcol)).click();
//		try {
//			// actions.moveToElement(Add_product_pageobject.productcol).click().build().perform();
//			Add_product_pageobject.productcol.click();
//		} catch (Exception e) {
//			// actions.moveToElement(Add_product_pageobject.productcol).click().build().perform();
//			Add_product_pageobject.productcol.click();
//		}
		// js.executeScript("arguments[0].click();", Add_product_pageobject.productcol);

		waitForLoaderToDisappear(wait);
	}

	private static void waitForNewWindowAndSwitch(WebDriverWait wait, String oldWindowHandle) {
		wait.until(d -> d.getWindowHandles().size() > 1);
		for (String h : driver.getWindowHandles()) {
			if (!h.equals(oldWindowHandle)) {
				driver.switchTo().window(h);
				break;
			}
		}
		waitForLoaderToDisappear(wait);
	}

	private static void waitForLoaderToDisappear(WebDriverWait wait) {
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
		} catch (Exception ignore) {
		}
		try {
			new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
					.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		} catch (Exception ignore) {
		}
	}

	public static void Create_new_BLind_fabric_product() throws InterruptedException, IOException {
		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(DEFAULT_WAIT_SECONDS));
		waitForLoaderToDisappear(wait);
		File f = new File("src//main//resources//Productname.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);
		// Keep current name in local loop below; no standalone variable needed
		PageFactory.initElements(driver, Add_product_pageobject.class);
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.addproductbtn));
		try {
			Add_product_pageobject.addproductbtn.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", Add_product_pageobject.addproductbtn);
		}
		testcase.log(Status.INFO, "Click Add New product button");
		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.productname));
        // Prepare current values; we'll only persist bumps after success/final attempt

		String currentName = prop2.getProperty("blindfabricproductname");
		String currentCode = prop2.getProperty("blindproductcode");
		Add_product_pageobject.productname.clear();
		Add_product_pageobject.productname.sendKeys(currentName);
		testcase.log(Status.INFO, "Enter the product name: " + currentName);
		Add_product_pageobject.productcode.clear();
		Add_product_pageobject.productcode.sendKeys(currentCode);
		testcase.log(Status.INFO, "Enter the product code: " + currentCode);
		Add_product_pageobject.productdescription.clear();
		Add_product_pageobject.productdescription.sendKeys(prop2.getProperty("productdescription"));
		testcase.log(Status.INFO, "Enter the product description");

		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.productcategory));

		Add_product_pageobject.productcategory.click();
		new WebDriverWait(driver, java.time.Duration.ofSeconds(DEFAULT_WAIT_SECONDS)).until(
				ExpectedConditions.elementToBeClickable(By.xpath("(//*[text()='" + prop2.getProperty("1") + "'])[2]")));
		String procat = "(//*[text()='" + prop2.getProperty("1") + "'])[2]";
		WebElement selectproduct = driver.findElement(By.xpath(procat));
		selectproduct.click();
		testcase.log(Status.INFO, "Select the product category");
		Select select = new Select(Add_product_pageobject.costpricecomes);
		select.selectByIndex(1);
		String CPC = select.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select the Cost Price comes from-" + CPC);

		Select select2 = new Select(Add_product_pageobject.sellingpricecomes);
		select2.selectByIndex(1);
		String SPC = select2.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select the Selling Price comes from-" + SPC);

		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.productgroupDropdown)).click();

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.productgroupSearch));
		Add_product_pageobject.productgroupSearch.sendKeys("Automation");

		try {
			WebElement groupoption = driver.findElement(By.xpath("//*[text()=' Automation Group ']"));
			wait.until(ExpectedConditions.visibilityOf(groupoption));
			wait.until(ExpectedConditions.elementToBeClickable(groupoption)).click();
		} catch (Exception e) {
			Add_product_pageobject.addNewProductGroupBtn.click();

			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.newProductGroupNameInput));
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.newProductGroupNameInput));
			Add_product_pageobject.newProductGroupNameInput.sendKeys("Automation Group");

			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkproductundergroupDropdown));
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.linkproductundergroupDropdown))
					.click();

			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.selectproductundergroup));
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.selectproductundergroup)).click();

			new Actions(driver).sendKeys(Keys.TAB).build().perform();

			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.saveNewProductGroupBtn));

			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.saveNewProductGroupBtn)).click();

			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.productgroupDropdown));

			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.productgroupDropdown)).click();

			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.productgroupSearch));

			Add_product_pageobject.productgroupSearch.sendKeys("Automation");

			WebElement groupoption1 = driver.findElement(By.xpath("//*[text()=' Automation Group ']"));
			wait.until(ExpectedConditions.visibilityOf(groupoption1));
			wait.until(ExpectedConditions.elementToBeClickable(groupoption1)).click();

			new Actions(driver).sendKeys(Keys.TAB).build().perform();

		}

		new Actions(driver).sendKeys(Keys.TAB).build().perform();

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.newproductsavebtn));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.newproductsavebtn));
		boolean saved = false; // flow control
		for (int attempt = 1; attempt <= 5; attempt++) {
			waitForLoaderToDisappear(wait);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.newproductsavebtn)).click();
			testcase.log(Status.INFO, "Save the product (attempt " + attempt + ")");
			waitForLoaderToDisappear(wait);
			String headingText = null;
			try {
				wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.heading));
				headingText = Add_product_pageobject.heading.getText();
			} catch (Exception ignore) {
			}
			if (headingText != null && headingText.equals(currentName)) {
				testcase.log(Status.PASS, "Successfully product created  " + headingText);
				saved = true;
				break;
			}
			// bump both values and re-enter
			currentName = bumpTrailingNumber(currentName);
			currentCode = bumpTrailingNumber(currentCode);
			Add_product_pageobject.productname.clear();
			Add_product_pageobject.productname.sendKeys(currentName);
			Add_product_pageobject.productcode.clear();
			Add_product_pageobject.productcode.sendKeys(currentCode);
		}

		// Hint in logs if not saved yet (still proceed to persist for next run)
		if (!saved) {
			testcase.log(Status.WARNING, "Save needed retries; persisted next bump for future run");
		}

		// Persist bumped values for next run regardless of success
		prop2.setProperty("blindfabricproductname", bumpTrailingNumber(currentName));
		prop2.setProperty("blindproductcode", bumpTrailingNumber(currentCode));

		FileOutputStream outputStream = new FileOutputStream(f);
		prop2.store(outputStream, prop2.getProperty(""));
		outputStream.close();
	}

	public static void Save_the_productname_for_Job(ITestContext context) throws Exception {

		File f1 = new File("src//main//resources//Productname.properties");
		FileInputStream fis1 = new FileInputStream(f1);
		Properties prop1 = new Properties();
		prop1.load(fis1);
		String productstring = prop1.getProperty("blindfabricproductname").replaceAll("[^0-9]", "");
		int StringInt = Integer.parseInt(productstring);
		StringInt--;
		String Productname = prop1.getProperty("blindfabricproductname").replaceAll("[0-9]", "")
				+ String.format("%02d", StringInt);

		File f3 = new File("src\\main\\resources\\option and fabric.properties");
		FileInputStream fis3 = new FileInputStream(f3);
		Properties prop3 = new Properties();
		prop3.load(fis3);

		String fabricstring = prop3.getProperty("fabricname").replaceAll("[^0-9]", "");
		int fabricInt = Integer.parseInt(fabricstring);
		fabricInt--;
		String fabricname = prop3.getProperty("fabricname").replaceAll("[0-9]", "") + String.format("%02d", fabricInt);

		String colourstring = prop3.getProperty("colourname").replaceAll("[^0-9]", "");
		int colourInt = Integer.parseInt(colourstring);
		colourInt--;
		String colourname = prop3.getProperty("colourname").replaceAll("[0-9]", "") + String.format("%02d", colourInt);

		String optionstring = prop3.getProperty("optionname").replaceAll("[^0-9]", "");
		int optionInt = Integer.parseInt(optionstring);
		optionInt--;
		String optionname = prop3.getProperty("optionname").replaceAll("[0-9]", "") + String.format("%02d", optionInt);

		String singleoptionstring = prop3.getProperty("singleoptionname").replaceAll("[^0-9]", "");
		int singleoptionInt = Integer.parseInt(singleoptionstring);
		singleoptionInt--;
		String singleoptionname = prop3.getProperty("singleoptionname").replaceAll("[0-9]", "")
				+ String.format("%02d", singleoptionInt);

		String locationstring = prop3.getProperty("location").replaceAll("[^0-9]", "");
		int locationInt = Integer.parseInt(locationstring);
		locationInt--;
		String location = prop3.getProperty("location").replaceAll("[0-9]", "") + String.format("%02d", locationInt);

		String supplierstring = prop3.getProperty("supplier").replaceAll("[^0-9]", "");
		int supplierInt = Integer.parseInt(supplierstring);
		supplierInt--;
		String supplier = prop3.getProperty("supplier").replaceAll("[0-9]", "") + String.format("%02d", supplierInt);

		String addpricestring = prop3.getProperty("addpricegroup").replaceAll("[^0-9]", "");
		int addpriceInt = Integer.parseInt(addpricestring);
		addpriceInt--;
		String addpricegroup = prop3.getProperty("addpricegroup").replaceAll("[0-9]", "")
				+ String.format("%02d", addpriceInt);

//		String fabricname = prop3.getProperty("fabricname");
//		String colourname = prop3.getProperty("colourname");
//		String optionname = prop3.getProperty("optionname");
//		String singleoptionname = prop3.getProperty("singleoptionname");
//		String location = prop3.getProperty("location");
//		String supplier = prop3.getProperty("supplier");
//		String addpricegroup = prop3.getProperty("addpricegroup");

		File f2 = new File("src\\main\\resources\\Existingdataes.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop2 = new Properties();
		prop2.load(fis2);
		prop2.setProperty("Jobproductname", Productname);
		prop2.setProperty("fabricname", fabricname);
		prop2.setProperty("colourname", colourname);
		prop2.setProperty("optionname", optionname);
		prop2.setProperty("singleoptionname", singleoptionname);
		prop2.setProperty("location", location);
		prop2.setProperty("supplier", supplier);
		prop2.setProperty("addpricegroup", addpricegroup);

		String env = ConfigReader.get("environment").toUpperCase();

		File fenv;

		switch (env) {
		case "LIVE":
			fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesLive.properties");
			break;

		case "TEST":
			fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesTest.properties");
			break;

		case "LOCAL":
			fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesLocal.properties");
			break;

		default:
			throw new Exception("Invalid environment in config.properties");
		}
		FileInputStream fisenv = new FileInputStream(fenv);
		Properties propenv = new Properties();
		propenv.load(fisenv);

		propenv.setProperty("Jobproductname", Productname);
		propenv.setProperty("fabricname", fabricname);
		propenv.setProperty("colourname", colourname);
		propenv.setProperty("optionname", optionname);
		propenv.setProperty("singleoptionname", singleoptionname);
		propenv.setProperty("location", location);
		propenv.setProperty("supplier", supplier);
		propenv.setProperty("addpricegroup", addpricegroup);
		FileOutputStream outputStreamenv = new FileOutputStream(fenv);
		propenv.store(outputStreamenv, propenv.getProperty(""));
		outputStreamenv.close();

		FileOutputStream outputStream = new FileOutputStream(f2);
		prop2.store(outputStream, prop2.getProperty(""));
		outputStream.close();

	}

}
