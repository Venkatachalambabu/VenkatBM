
package Job_form;

import static org.testng.Assert.assertEquals;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import java.util.Properties;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.time.Duration;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.json.JsonException;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
//import com.mongodb.gridfs.CLI;

import Add_customer_scenario.Contact_comparison_info_pageobject;
import Initilaizer.login_pageobject;
import Initilaizer.login_the_page;

public class Ordering_page2_new extends Add_Job {

	static Actions action = new Actions(driver);

	public static int productsize;

	public static String productname() throws IOException {

		File fpinfo = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
		FileInputStream fisprodcut = new FileInputStream(fpinfo);
		Properties propproductinfo = new Properties();
		propproductinfo.load(fisprodcut);

		File fgroup = new File("src\\main\\resources\\SQL_Tables\\product_groupings.properties");
		FileInputStream fisgroup = new FileInputStream(fgroup);
		Properties propgroup = new Properties();
		propgroup.load(fisgroup);

		String productname = propproductinfo.getProperty("productname");

		return productname;

	}

	public static List<String> rollerinfoinput = new ArrayList<String>();
	public static String currentrul;

	public static void Blind_fabric(ITestContext context) throws Exception {

		Thread.sleep(5000);

		testcase = extents.createTest("Blind fabric product ordering ").assignCategory("Order Module");
		PageFactory.initElements(driver, Order_page_pageobject.class);
		waitForOverlaysToDisappear();

		List<WebElement> Products = driver.findElements(By.xpath("//*[@col-id='productname']"));
//		js.executeScript("arguments[0].scrollIntoView(true);", Products.get(0));
		productsize = Products.size();
		
		System.out.println("Total products in selector: " + productsize);

		// Open product selector and search
//		clickWithRetries(Order_page_pageobject.selectproduct);

		try {
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectproduct));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.selectproduct)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			Order_page_pageobject.selectproduct.click();
		}

		waitForOverlaysToDisappear();

		File f3 = new File("src\\main\\resources\\Existingdataes.properties");
		FileInputStream fis3 = new FileInputStream(f3);
		Properties prop3 = new Properties();
		prop3.load(fis3);

		File fpinfo = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
		FileInputStream fisprodcut = new FileInputStream(fpinfo);
		Properties propproductinfo = new Properties();
		propproductinfo.load(fisprodcut);

		File fgroup = new File("src\\main\\resources\\SQL_Tables\\product_groupings.properties");
		FileInputStream fisgroup = new FileInputStream(fgroup);
		Properties propgroup = new Properties();
		propgroup.load(fisgroup);

		String productname = propproductinfo.getProperty("productname");
//		String productgroupid = propproductinfo.getProperty("productgroup");

		String expectedgroupname = propgroup.getProperty("groupname");

		System.out.println("Expected group name: " + expectedgroupname);

		String placeholderValue = Order_page_pageobject.searchfield.getAttribute("placeholder");

		if (placeholderValue.equals("Search groupname")) {
//			System.out.println("Grouping available");
			testcase.log(Status.INFO, "Product grouping available");

			action.moveToElement(Order_page_pageobject.searchfield)
					.sendKeys(Order_page_pageobject.searchfield, expectedgroupname).build().perform();

			waitForOverlaysToDisappear();
			WebElement groupelement = driver.findElement(By.xpath("//*[@title='" + expectedgroupname + "']"));

			wait.until(ExpectedConditions.visibilityOf(groupelement));
			wait.until(ExpectedConditions.visibilityOf(groupelement)).click();
//			clickWithRetries(Order_page_pageobject.selectgroup);
Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath("//*[@title='" + productname + "']"));

			wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();

		} else {
//			System.out.println("Normal product");
			testcase.log(Status.INFO, "Normal product available");

			action.moveToElement(Order_page_pageobject.searchfield)
					.sendKeys(Order_page_pageobject.searchfield, productname).build().perform();

			WebElement element = driver
					.findElement(By.xpath("(//*[normalize-space(text())='" + productname + "'])[1]"));
			wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();

		}

		waitForOverlaysToDisappear();

		testcase.log(Status.INFO, "Select the product from product selector:" + productname);
		

		
		
		// Verify heading
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.heading));
		String heading = Order_page_pageobject.heading.getText();
		if (heading.equalsIgnoreCase(productname + " Info")) {
			testcase.log(Status.PASS, "Selected product open successfully" + heading);
		} else {
			testcase.log(Status.FAIL, "Selected product not open properlly" + heading);
		}
		
		
		
		FillProductfields(context);
		
		
	}
	
	public static void FillProductfields(ITestContext context) throws Exception {
	Thread.sleep(3000);
		File typeFile = new File("src\\main\\resources\\SQL_Tables\\Field_type.properties");
		Properties typeProps = new Properties();
		typeProps.load(new FileInputStream(typeFile));

		File Availablefield = new File("src\\main\\resources\\SQL_Tables\\Available_mainFields.properties");
		Properties avaifieldsProps = new Properties();
		avaifieldsProps.load(new FileInputStream(Availablefield));

		String Supplierfield = null;
		String Pricinggroupfield = null;

		for (String fieldName : avaifieldsProps.stringPropertyNames()) {

			String fieldId = avaifieldsProps.getProperty(fieldName);
			String fieldType = null;

			// ✅ Reverse lookup (find key using value)
			for (String key : typeProps.stringPropertyNames()) {
				if (typeProps.getProperty(key).trim().equals(fieldId)) {
					fieldType = key; // ✅ found field type
					break;
				}
			}

			if (fieldType == null) {
				System.out.println("❌ No matching field type found for ID: " + fieldId);
				continue;
			}

			String UifieldName = fieldName.replaceAll("_+", " ");

			WebElement label = driver.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

			js.executeScript("arguments[0].scrollIntoView(true);", label);

			String[] result = Supplierpricegroup(UifieldName, fieldType, Supplierfield, Pricinggroupfield);
			Supplierfield = result[0];
			Pricinggroupfield = result[1];

			System.out.println("supplierfield:" + Supplierfield);
			System.out.println("Pricinggroupfield:" + Pricinggroupfield);

		}

		// Supplier & pricing group validation

		// 1) Load supplier ID -> name
		Properties supplierProps = new Properties();
		supplierProps.load(new FileInputStream("src\\main\\resources\\SQL_Tables\\Pricegroup\\Supplier.properties"));

		// 2) Load groupName -> supplierName
		Properties groupToSupplierProps = new Properties();
		groupToSupplierProps.load(
				new FileInputStream("src\\main\\resources\\SQL_Tables\\Pricegroup\\Pricegroup_Supplier.properties"));

		// 2b) Build supplierName -> List<groupName>
		Map<String, List<String>> supplierToGroups = new LinkedHashMap<>();

		for (String groupName : groupToSupplierProps.stringPropertyNames()) {
			String supplierName = groupToSupplierProps.getProperty(groupName).trim(); // e.g. "Excel", "Decora"

			supplierToGroups.computeIfAbsent(supplierName, k -> new ArrayList<>()).add(groupName);
		}

		// 3) Build list of supplier names from Supplier.properties values
		List<String> supplierNames = supplierProps.stringPropertyNames().stream()
				.map(id -> supplierProps.getProperty(id).trim()) // "Excel", "Decora", ...
				.distinct().collect(Collectors.toList());

		Collections.sort(supplierNames);

		if (Supplierfield != null && Pricinggroupfield != null) {
			System.out.println("Supplier field: " + Supplierfield);
			System.out.println("Pricing group field: " + Pricinggroupfield);

			// 4) Loop over each supplier
			for (String supplierName : supplierNames) {

				testcase.log(Status.INFO, "---- Checking supplier: " + supplierName + " ----");

				WebElement supplierElement = driver
						.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + Supplierfield
								+ "']//following::select[1]"));
				Select supplierSelect = new Select(supplierElement);

				supplierSelect.selectByVisibleText(supplierName);
				Thread.sleep(2000); // or WebDriverWait

				// Expected groups for this supplier from supplierToGroups map
				List<String> expectedGroups = supplierToGroups.get(supplierName);
				if (expectedGroups == null) {
					testcase.log(Status.FAIL, "No expected price groups configured for supplier: " + supplierName);
					System.out.println("No expected price groups configured for supplier: " + supplierName);
					continue;
				}

				// locate the Pricing Group dropdown using label text (dynamic)
				WebElement priceGroupElement = driver
						.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + Pricinggroupfield
								+ "']//following::select[1]"));
				Select priceGroupSelect = new Select(priceGroupElement);

				List<String> actualGroups = priceGroupSelect.getOptions().stream().map(WebElement::getText)
						.map(String::trim).filter(t -> !t.equalsIgnoreCase("Select")).collect(Collectors.toList());

				// Ignore order
				Collections.sort(expectedGroups);
				Collections.sort(actualGroups);

				testcase.log(Status.INFO, "Expected groups for " + supplierName + ": " + expectedGroups);
			    System.out.println("Expected groups for " + supplierName + ": " + expectedGroups);
				testcase.log(Status.INFO, "Actual groups on UI: " + actualGroups);
			    System.out.println("Actual groups on UI: " + actualGroups);

				if (actualGroups.equals(expectedGroups)) {
					testcase.log(Status.PASS, "Price groups correctly filtered for supplier: " + supplierName);
			        System.out.println("PASS - " + supplierName + " => " + actualGroups);
				} else {
					testcase.log(Status.FAIL, "Price groups mismatch for supplier: " + supplierName);
			        System.out.println("FAIL - " + supplierName + 
			                           "\nExpected: " + expectedGroups + 
			                           "\nActual:   " + actualGroups);
				}
				
			}
			
			WebElement supplierElement = driver
					.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + Supplierfield
							+ "']//following::select[1]"));
			Select supplierSelect = new Select(supplierElement);
			
			supplierSelect.selectByIndex(1); // reset to default (e.g. "Select") before next iteration)
			String selectedSupplier = supplierSelect.getFirstSelectedOption().getText().trim();
			System.out.println("Reset supplier selection to: @@@@@@@@@@" + selectedSupplier);
		}

//		try {
//			// 4) Loop over each supplier
//			for (String supplierName : supplierNames) {
//
//				testcase.log(Status.INFO, "---- Checking supplier: " + supplierName + " ----");
//
//				WebElement supplierElement = driver
//						.findElement(By.xpath("//*[@id='sampleModal']//*[normalize-space(text())='" + Supplierfield
//								+ "']//following::select[1]"));
//				Select supplierSelect = new Select(supplierElement);
//
//				supplierSelect.selectByVisibleText(supplierName);
//				Thread.sleep(500); // or WebDriverWait
//
//				// Expected groups for this supplier from supplierToGroups map
//				List<String> expectedGroups = supplierToGroups.get(supplierName);
//				if (expectedGroups == null) {
//					testcase.log(Status.FAIL, "No expected price groups configured for supplier: " + supplierName);
//					System.out.println("No expected price groups configured for supplier: " + supplierName);
//					continue;
//				}
//
//				// locate the Pricing Group dropdown using label text (dynamic)
//				WebElement priceGroupElement = driver
//						.findElement(By.xpath("//*[@id='sampleModal']//*[normalize-space(text())='" + Pricinggroupfield
//								+ "']//following::select[1]"));
//				Select priceGroupSelect = new Select(priceGroupElement);
//
//				List<String> actualGroups = priceGroupSelect.getOptions().stream().map(WebElement::getText)
//						.map(String::trim).filter(t -> !t.equalsIgnoreCase("Select")).collect(Collectors.toList());
//
//				// Ignore order
//				Collections.sort(expectedGroups);
//				Collections.sort(actualGroups);
//
//				testcase.log(Status.INFO, "Expected groups for " + supplierName + ": " + expectedGroups);
////			    System.out.println("Expected groups for " + supplierName + ": " + expectedGroups);
//				testcase.log(Status.INFO, "Actual groups on UI: " + actualGroups);
////			    System.out.println("Actual groups on UI: " + actualGroups);
//
//				if (actualGroups.equals(expectedGroups)) {
//					testcase.log(Status.PASS, "Price groups correctly filtered for supplier: " + supplierName);
////			        System.out.println("PASS - " + supplierName + " => " + actualGroups);
//				} else {
//					testcase.log(Status.FAIL, "Price groups mismatch for supplier: " + supplierName);
////			        System.out.println("FAIL - " + supplierName + 
////			                           "\nExpected: " + expectedGroups + 
////			                           "\nActual:   " + actualGroups);
//				}
//			}
//		} catch (Exception e) {
//			testcase.log(Status.WARNING, "Error during supplier-price group validation: " + e.getMessage());
//		}

		File availableFieldFile = new File("src\\main\\resources\\SQL_Tables\\Available_mainFields.properties");

		// key = fieldName, value = fieldId, in file order
		Map<String, String> avaifieldsMap = new LinkedHashMap<String, String>();

		BufferedReader br = new BufferedReader(new FileReader(availableFieldFile));
		try {
			String line;
			while ((line = br.readLine()) != null) {
				line = line.trim();
				if (line.isEmpty() || line.startsWith("#")) {
					continue; // skip blank lines & comments
				}

				int idx = line.indexOf('=');
				if (idx <= 0) {
					continue; // skip malformed lines
				}

				String key = line.substring(0, idx).trim(); // e.g. "Chain"
				String value = line.substring(idx + 1).trim(); // e.g. "3"

				avaifieldsMap.put(key, value); // preserves order
			}
		} finally {
			br.close();
		}

		
		
		for (Map.Entry<String, String> entry : avaifieldsMap.entrySet()) {

			String fieldName = entry.getKey(); // from file, in fi_seq order
			String fieldId = entry.getValue();
			String fieldType = null;

			// ✅ Reverse lookup (find type name using value)
			for (String key : typeProps.stringPropertyNames()) {
				if (typeProps.getProperty(key).trim().equals(fieldId)) {
					fieldType = key;
					break;
				}
			}

//			System.out.println("Working: " + fieldName + "  | ID=" + fieldId + "  | Type=" + fieldType);

			if (fieldType == null) {
				System.out.println("❌ No matching field type found for ID: " + fieldId);
				continue;
			}
			
			File f2 = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
			FileInputStream fis2 = new FileInputStream(f2);
			Properties prop4 = new Properties();
			prop4.load(fis2);

			String productid = prop4.getProperty("productid");
			String UifieldName = fieldName.replaceAll("_+", " ");
			try {
				WebElement label = driver.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

				js.executeScript("arguments[0].scrollIntoView(true);", label);

				

				supplierpricehandleField(UifieldName, fieldType, productid, context);
			} catch (NoSuchElementException e) {
				// TODO: handle exception
			}
			
                
			

		}
		String selectedSupplier = null;
		if (Supplierfield != null) {
		    Select supplierSelect = new Select(driver.findElement(By.xpath(
		        "(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + Supplierfield + "']//following::select[1]")));
		    selectedSupplier = supplierSelect.getFirstSelectedOption().getText().trim();
		    System.out.println("Currently selected supplier in UI: " + selectedSupplier);
		} else {
		    System.out.println("No Supplier field found for this product — skipping supplier selection.");
		}
//	System.out.println("Currently selected supplier in UI: " + selectedSupplier);
	
	String supplierId = null;

	// Reverse lookup: value -> key
	for (String key : supplierProps.stringPropertyNames()) {
	    String value = supplierProps.getProperty(key).trim();

	    if (value.equalsIgnoreCase(selectedSupplier)) {
	        supplierId = key;
	        break;
	    }
	}

	System.out.println("Supplier ID: " + supplierId);
		
		
		
		
		// ---------- now iterate in correct sequence ----------
		for (Map.Entry<String, String> entry : avaifieldsMap.entrySet()) {

			String fieldName = entry.getKey(); // from file, in fi_seq order
			String fieldId = entry.getValue();
			String fieldType = null;

			// ✅ Reverse lookup (find type name using value)
			for (String key : typeProps.stringPropertyNames()) {
				if (typeProps.getProperty(key).trim().equals(fieldId)) {
					fieldType = key;
					break;
				}
			}

			System.out.println("Working: " + fieldName + "  | ID=" + fieldId + "  | Type=" + fieldType);

			if (fieldType == null) {
				System.out.println("❌ No matching field type found for ID: " + fieldId);
				continue;
			}
			
			File f2 = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
			FileInputStream fis2 = new FileInputStream(f2);
			Properties prop4 = new Properties();
			prop4.load(fis2);

			String productid = prop4.getProperty("productid");
			String UifieldName = fieldName.replaceAll("_+", " ");
			
			String uiFieldName = UifieldName; // e.g. "Window Type"
			String safeName = uiFieldName.replace("'", "''");

			String supplierIdsCsv = null;

			ResultSet rsSup = statement(context).executeQuery(
			        "SELECT fi_supplierid " +
			        "FROM bm_fields " +
			        "WHERE fi_productId = " + productid + " " +
			        "AND fi_fieldName = '" + safeName + "' " +
			        "LIMIT 1"
			);

			if (rsSup.next()) {
			    supplierIdsCsv = rsSup.getString("fi_supplierid"); // can be "15" or "19,12,15,25" or JSON-like
			}

			System.out.println("Field [" + uiFieldName + "] fi_supplierid => " + supplierIdsCsv);
			System.out.println("Supplier name referrence: " + Supplierfield);
			
//			Select select=new Select(driver.findElement(By.xpath("//*[@id='sampleModal']//*[normalize-space(text())='" + Supplierfield + "']//following::select[1]")));
//			String selectedSupplier = select.getFirstSelectedOption().getText().trim();
//			System.out.println("Currently selected supplier in UI: " + selectedSupplier);
			
			
//			if (supplierIdsCsv == null || supplierIdsCsv.trim().isEmpty() || supplierIdsCsv.equals("0") 
//				    || (supplierId != null && supplierIdsCsv.contains(supplierId))) {
				
			if (supplierId == null || supplierIdsCsv == null || supplierIdsCsv.trim().isEmpty() || supplierIdsCsv.equals("0") 
				    || supplierIdsCsv.contains(supplierId)) {
			    testcase.log(Status.INFO, "Supplier-filtered field: " + uiFieldName + " => " + supplierNames);
			
			    
			    testcase.log(Status.INFO, "Non-supplier-filtered field: " + uiFieldName);
                WebElement label = driver.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

				js.executeScript("arguments[0].scrollIntoView(true);", label);

				

				mainhandleField(UifieldName, fieldType, productid, context);
			}else {
               
		System.err.println("Non supplier filtered field: " + uiFieldName);
                }
			
		
		}

		// select all sub fields

		File fsubfield = new File("src\\main\\resources\\SQL_Tables\\All_sub_fields.properties");
		Properties subfieldProps = new Properties();
		subfieldProps.load(new FileInputStream(fsubfield));

		for (String fieldName : subfieldProps.stringPropertyNames()) {

			String fieldId = subfieldProps.getProperty(fieldName);
			String fieldType = null;

			// ✅ Reverse lookup (find key using value)
			for (String key : typeProps.stringPropertyNames()) {
				if (typeProps.getProperty(key).trim().equals(fieldId)) {
					fieldType = key; // ✅ found field type
					break;
				}
			}

			System.out.println("Working: " + fieldName + "  | ID=" + fieldId + "  | Type=" + fieldType);

			if (fieldType == null) {
				System.out.println("❌ No matching field type found for ID: " + fieldId);
				continue;
			}

			String UifieldName = null;

			try {
				UifieldName = fieldName.replaceAll("_+", " ");

				WebElement label = driver.findElement(
						By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + UifieldName + "']"));

				js.executeScript("arguments[0].scrollIntoView(true);", label);

				try {
					handleField(UifieldName, fieldType);
				} catch (NoSuchElementException | TimeoutException e) {
					testcase.log(Status.INFO, "Element not found for: " + UifieldName);
				}

				testcase.log(Status.PASS, "Filled mandatory field: " + UifieldName);

			} catch (org.openqa.selenium.NoSuchElementException e) {
				testcase.log(Status.INFO, "UI label not found: " + UifieldName);
			}

//			System.out.println("✅ Completed: " + UifieldName);

		}

		File ffabric = new File("src\\main\\resources\\SQL_Tables\\fabric_and_colour.properties");
		Properties fabricProps = new Properties();
		fabricProps.load(new FileInputStream(ffabric));

		for (String fieldName : fabricProps.stringPropertyNames()) {

			String fieldId = fabricProps.getProperty(fieldName);
			String fieldType = null;

			// ✅ Reverse lookup (find key using value)
			for (String key : typeProps.stringPropertyNames()) {
				if (typeProps.getProperty(key).trim().equals(fieldId)) {
					fieldType = key; // ✅ found field type
					break;
				}
			}

			System.out.println("Working: " + fieldName + "  | ID=" + fieldId + "  | Type=" + fieldType);

			if (fieldType == null) {
				System.out.println("❌ No matching field type found for ID: " + fieldId);
				continue;
			}

			String UifieldName = null;

			try {
				UifieldName = fieldName.replaceAll("_+", " ");

				WebElement label = driver.findElement(
						By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + UifieldName + "']"));

				js.executeScript("arguments[0].scrollIntoView(true);", label);

				try {
					fabrichandleField(UifieldName, fieldType);
				} catch (NoSuchElementException e) {
					testcase.log(Status.INFO, "handleField failed for: " + UifieldName);
				}

				testcase.log(Status.PASS, "Filled mandatory field: " + UifieldName);

			} catch (org.openqa.selenium.NoSuchElementException e) {
				testcase.log(Status.INFO, "UI label not found: " + UifieldName);
			}

//			System.out.println("✅ Completed: " + UifieldName);

		}

		// first select the mandatory fields

		File fMandatory = new File("src\\main\\resources\\SQL_Tables\\mandatory_subfields.properties");
		Properties mandatoryProps = new Properties();
		mandatoryProps.load(new FileInputStream(fMandatory));

		for (String fieldName : mandatoryProps.stringPropertyNames()) {

			String fieldId = mandatoryProps.getProperty(fieldName);
			String fieldType = null;

			// ✅ Reverse lookup (find key using value)
			for (String key : typeProps.stringPropertyNames()) {
				if (typeProps.getProperty(key).trim().equals(fieldId)) {
					fieldType = key; // ✅ found field type
					break;
				}
			}

			System.out.println("Working: " + fieldName + "  | ID=" + fieldId + "  | Type=" + fieldType);

			if (fieldType == null) {
				System.out.println("❌ No matching field type found for ID: " + fieldId);
				continue;
			}

			String UifieldName = null;

			try {
				UifieldName = fieldName.replaceAll("_+", " ");

				WebElement label = driver.findElement(
						By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + UifieldName + "']"));

				js.executeScript("arguments[0].scrollIntoView(true);", label);

				try {
					handleField(UifieldName, fieldType);
				} catch (NoSuchElementException e) {
					testcase.log(Status.INFO, "handleField failed for: " + UifieldName);
				} catch (TimeoutException e) {
					testcase.log(Status.WARNING, "handleField timeout for: " + UifieldName);
				}

				testcase.log(Status.PASS, "Filled mandatory field: " + UifieldName);

			} catch (org.openqa.selenium.NoSuchElementException e) {
				testcase.log(Status.INFO, "UI label not found: " + UifieldName);
			}

//					System.out.println("✅ Completed: " + UifieldName);

		}

		testcase.log(Status.INFO, "Verifying all mandatory fields are filled");
		List<WebElement> labels = driver
				.findElements(By.xpath("(//*[@id='sampleModal1'])[2]//*[contains(text(),'*')]/parent::label[1]"));

		List<WebElement> fields = driver.findElements(By.xpath(
				"((//*[@id='sampleModal1'])[2]//*[contains(text(),'*')]/following::*[self::input or self::select][1])"));

		for (int i = 0; i < fields.size(); i++) {
			String label = labels.get(i).getText();
			String value = fields.get(i).getAttribute("value");
			String clean = label.replace("*", "").trim().replaceAll("\\s+", " ");
//    System.out.println(clean);

			if (value == null || value.trim().isEmpty()) {
				System.err.println(label + " → MISSING");
				testcase.log(Status.FAIL, "Mandatory field MISSING: " + label + " → " + value);
				handleField(clean, "List");

			} else {
//			        System.out.println(label + " → Filled (" + value + ")");
				testcase.log(Status.PASS, "Mandatory field filled: " + label + " → " + value);
			}
		}

		File f2 = new File("src//main//resources//Price_calcualtion//Orderitemprice.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);

		if (Pricinggroupfield != null) {

			WebElement priceGroupElement = driver
					.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + Pricinggroupfield
							+ "']//following::select[1]"));

			Select priceGroupSelect = new Select(priceGroupElement);
			String selectedPriceBand = priceGroupSelect.getFirstSelectedOption().getText().trim();

			testcase.log(Status.INFO, "Selected Pricing Band: " + selectedPriceBand);

			prop4.setProperty("selectedPriceBand", selectedPriceBand);

		}

		FileOutputStream outputStream2 = new FileOutputStream(f2);
		prop4.store(outputStream2, prop4.getProperty(""));
		outputStream2.close();
try {
	captureModalFieldsToProperties("src\\main\\resources\\Captured_CreateJob_Fields.properties");
} catch (Exception e) {
	testcase.log(Status.WARNING,
	        "Modal closed before capture — skipping captureModal in Save&Next flow: "
	        + e.getMessage());
}
		

	}

	public static void onlinesaveDetails() throws IOException, InterruptedException {

		File f2 = new File("src//main//resources//Price_calcualtion//Orderitemprice.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);
		PageFactory.initElements(driver, Price_based_pageobject.class);
//		String Pricinggroupfield = null;

		// this code is added getting issue in online portal for tax
		String GSTvalue = "";

		String Netpricevalue = "";

		String ToatlGrossvalue = "";

		try {
			GSTvalue = Price_based_pageobject.GSTprice.getAttribute("value");
			Netpricevalue = Price_based_pageobject.netprice.getAttribute("value");
			ToatlGrossvalue = Price_based_pageobject.toatlgrossprice.getAttribute("value");
		} catch (Exception e) {
			Thread.sleep(2000);

			GSTvalue = Price_based_pageobject.GSTprice1.getAttribute("value");
			Netpricevalue = Price_based_pageobject.netprice1.getAttribute("value");
			ToatlGrossvalue = Price_based_pageobject.totalgrossprice1.getAttribute("value");
		}

//			String GSTpercent = new Select((Price_based_pageobject.GSTPercentage)).getFirstSelectedOption().getText();

//		prop4.setProperty("costprice", Price_based_pageobject.costprice.getAttribute("value"));
		prop4.setProperty("netprice", Netpricevalue);
		prop4.setProperty("GSTprice", GSTvalue);
		prop4.setProperty("grossprice", ToatlGrossvalue);

		prop4.setProperty("GSTpercentage",
				new Select((Price_based_pageobject.GSTPercentage)).getFirstSelectedOption().getText());

//		// Pricinggroupfield = label text for "Pricing Band *"
//		WebElement priceGroupElement = driver.findElement(By.xpath("//*[@id='sampleModal']//*[normalize-space(text())='"
//				+ Pricinggroupfield + "']//following::select[1]"));
//
//		Select priceGroupSelect = new Select(priceGroupElement);
//		String selectedPriceBand = priceGroupSelect.getFirstSelectedOption().getText().trim();
//
//		testcase.log(Status.INFO, "Selected Pricing Band: " + selectedPriceBand);
//
//		prop4.setProperty("selectedPriceBand", selectedPriceBand);

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}

		Thread.sleep(3000);

		PageFactory.initElements(driver, Add_job_pageobject.class);
		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.savebtn));

		try {
			Add_job_pageobject.savebtn.click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.savebtn)).click();

		}

	}

	public static void saveproductdetails() throws Exception {

		File f2 = new File("src//main//resources//Price_calcualtion//Orderitemprice.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);
		PageFactory.initElements(driver, Price_based_pageobject.class);

		Price_based_pageobject.productiontab.click();
		Thread.sleep(2000);

		String pricecost = "";
		try {
			pricecost = Price_based_pageobject.pricetablesellingprice.getAttribute("value").substring(2);
		} catch (Exception e) {
//			 pricecost=null;
		}

		String GSTvalue = Price_based_pageobject.GSTprice.getAttribute("value");

//			String GSTpercent = new Select((Price_based_pageobject.GSTPercentage)).getFirstSelectedOption().getText();
		String Netpricevalue = Price_based_pageobject.netprice.getAttribute("value");
		String ToatlGrossvalue = Price_based_pageobject.toatlgrossprice.getAttribute("value");

		prop4.setProperty("costprice", Price_based_pageobject.costprice.getAttribute("value"));
		prop4.setProperty("netprice", Netpricevalue);
		prop4.setProperty("GSTprice", GSTvalue);
		prop4.setProperty("grossprice", ToatlGrossvalue);
		prop4.setProperty("pricetableprice", pricecost);

		prop4.setProperty("GSTpercentage",
				new Select((Price_based_pageobject.GSTPercentage)).getFirstSelectedOption().getText());

		System.out.println("Gstvalue:" + GSTvalue);
		System.out.println("Netpricevalue:" + Netpricevalue);
		System.out.println("ToatlGrossvalue:" + ToatlGrossvalue);
		System.out.println("Costprice:" + Price_based_pageobject.costprice.getAttribute("value"));
		System.out.println("GSTpercentage:"
				+ new Select((Price_based_pageobject.GSTPercentage)).getFirstSelectedOption().getText());

		// Pricinggroupfield = label text for "Pricing Band *"

		String rawDate = Order_page_pageobject.productduedate.getAttribute("placeholder");
		System.out.println("Raw Date: " + rawDate);

		String createddateproductfirst = Order_page_pageobject.createddateproduct.getAttribute("value");

		String productduedatefirst = Order_page_pageobject.productduedate.getAttribute("value");
		DateFormat dateFormat = new SimpleDateFormat(rawDate);
		Date date = new Date();
		String currentdate = dateFormat.format(date);

		System.out.println("Created date: " + createddateproductfirst);
		System.out.println("Due date: " + productduedatefirst);
		System.out.println("Current date: " + currentdate);

		if (createddateproductfirst.equals(currentdate)) {
			testcase.log(Status.PASS, "Created date correctly populated with current date: " + createddateproductfirst);
		} else {
			testcase.log(Status.FAIL,
					"Created date mismatch. Expected: " + currentdate + ", Found: " + createddateproductfirst);

		}

		// Due date verification its empty or not if empty then it will take current
		// date as due date

//		if (productduedatefirst.equals("") || productduedatefirst.isEmpty()) {
//		testcase.log(Status.INFO, "Due date not populated currectly due to order date is empty");
//		System.out.println("Due date not populated currectly due to order date is empty");
//
//		try {
//			Thread.sleep(3000);
//			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
//			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
//
//			captureToastAndScreenshot("Order_saved_successfully");
//
//		} catch (Exception e) {
//			Thread.sleep(3000);
//			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
//			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
//
//			captureToastAndScreenshot("Order_saved_successfully");
//		
//		
//		}
//		
//		
//		
//		
//		
//		
//		PageFactory.initElements(driver, Add_job_pageobject.class);
//
//		 Thread.sleep(3000);
//
//		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.dates));
//
//		testcase = extents.createTest("Jobpage_date_validation & check invoice status")
//				.assignCategory("Job Form Module");
//
//		Add_job_pageobject.dates.click();
//		Thread.sleep(3000);
//
//		try {
//			Actions dateaction = new Actions(driver);
//			dateaction.moveToElement(Add_job_pageobject.datesshow).click(Add_job_pageobject.datesshow).build()
//					.perform();
//
//		} catch (Throwable e) {
//			Add_job_pageobject.datesshow.click();
//			// Thread.sleep(3000);
//		}
//
//		
//		// order date validation
//
//		String orderdatebefore = Add_job_pageobject.orderdate.getAttribute("value");
//
//		Select select5 = new Select(Add_job_pageobject.jobstatus);
//		String jobstatus = select5.getFirstSelectedOption().getText();
//		if (jobstatus.equalsIgnoreCase("Order")) {
//			if (orderdatebefore.isEmpty()) {
//				System.out.println("order date field is empty");
//				testcase.log(Status.PASS, "order date field is empty");
//			} else {
//				String orderdate = Add_job_pageobject.orderdate.getAttribute("value");
//				System.out.println("*order date create before order stage moved  Order date:" + orderdate);
//				testcase.log(Status.FAIL, "*order date create before order stage moved  Order date:" + orderdate);
//			}
//
//		} else {
//
//			testcase.log(Status.INFO, "job status not in order stage(" + jobstatus
//					+ ") that why we change to order stage the create order date");
//			Select select = new Select(Add_job_pageobject.jobstatus);
//
//			try {
//				String orderstatus = orderstatusestring.get(0);
//
//				select.selectByVisibleText(orderstatus);
//			} catch (Exception e) {
//				select.selectByVisibleText("Agent Order");
//			}
//
////			select.selectByVisibleText("Order");
//			testcase.log(Status.INFO, "job status change to order");
//			Thread.sleep(1000);
//			String orderdateafter = Add_job_pageobject.orderdate.getAttribute("value");
//			if (orderdateafter.isEmpty()) {
//				testcase.log(Status.FAIL, "order date field is empty after order stage");
//			} else {
//
//				testcase.log(Status.PASS, "order date create after move to order stage" + orderdateafter);
//			}
//		}
//		String orderdateafter = Add_job_pageobject.orderdate.getAttribute("value");
//
////		DateFormat dateFormat = new SimpleDateFormat("MM-dd-yyyy");
////		Date date = new Date();
////		String currentdate = dateFormat.format(date);
//		
//		
//		
//		
//		
//
//	
//
////		testcase.log(Status.INFO, "Due date selected " + duedate);
//		
//		try {
//			PageFactory.initElements(driver, Add_job_pageobject.class);
//
//			wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.savebtn));
//			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.savebtn));
//			Add_job_pageobject.savebtn.click();
//
////			captureToastAndScreenshot("Job_saved_successfully");
//
//		} catch (Exception e) {
//
//			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
//			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2));
//			action.moveToElement(Order_page_pageobject.productsave2).click().build().perform();
//
//			captureToastAndScreenshot("Order_saved_successfully");
//
//			Thread.sleep(4000);
//			wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.savebtn));
//			Add_job_pageobject.savebtn.click();
////			captureToastAndScreenshot("Job_saved_successfully");
//
//		}
//		testcase.log(Status.INFO, "Product details saved successfully");
//		
//		Thread.sleep(4000);
//		
//		String duedate = Add_job_pageobject.duedate.getAttribute("value");
//		
//		
//		if (!duedate.isEmpty()) {
//            testcase.log(Status.PASS, "Due date showing after change the order status to order stage");
//             String screenshotPath2 = captureScreenshot(driver, "Due date showing after change the order status to order stage");
//             testcase.pass("Due date showing after change the order status to order stage", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
//             
//
//             prop4.setProperty("duedate", duedate);
//            
//		}else if (duedate.isEmpty()) {
//            testcase.log(Status.FAIL, "Due date not showing after change the order status to order stage");
//             String screenshotPath2 = captureScreenshot(driver, "Due date not showing after change the order status to order stage");
//             testcase.fail("Due date not showing after change the order status to order stage", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
//             
//		}
//		
//		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
//		List<WebElement> Products1 = driver.findElements(By.xpath("//*[@col-id='productname']"));
//		js.executeScript("arguments[0].scrollIntoView(true);", Products1.get(0));
//		int productsize1 = Products1.size();
//		if (productsize1 > productsize) {
//			testcase.log(Status.PASS, "Product added in order item list");
//		} else {
//			testcase.log(Status.FAIL, "Product not added in order item list");
//		}
//
//		String listnetprice = Order_page_pageobject.Listnetprice.getAttribute("value");
//
//		WebElement productelement = driver.findElement(By.xpath("((//div[@col-id='productname'])[" + productsize
//				+ "])//span//a[contains(text(), '" + productname() + "')]"));
//
//		productelement.click();
//		
//		    testcase.log(Status.INFO, "Open the added product to production due date check");
//		Thread.sleep(2000);
//		String productduedatenow = Order_page_pageobject.productduedate.getAttribute("value");
//		System.out.println("Due date: " + productduedatenow);
//		
//		if (!productduedatenow.isEmpty()) {
//            testcase.log(Status.PASS, "Due date showing in order item after change the order status to order stage");
//             String screenshotPath2 = captureScreenshot(driver, "Due date showing in order item after change the order status to order stage");
//             testcase.pass("Due date showing in order item after change the order status to order stage", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
//             
//             prop4.setProperty("duedate", productduedatenow);
//		}
//		else if (productduedatenow.isEmpty()) {
//            testcase.log(Status.FAIL, "Due date not showing in order item after change the order status to order stage");
//             String screenshotPath2 = captureScreenshot(driver, "Due date not showing in order item after change the order status to order stage");
//             testcase.fail("Due date not showing in order item after change the order status to order stage", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
//		}
//		
//		DateFormat dateFormat2 = new SimpleDateFormat("MM-dd-yyyy");
//		Date date2 = new Date();
//		String currentdate2 = dateFormat.format(date2);
//		
//		if (productduedatenow.equals(currentdate2)) {
//            testcase.log(Status.PASS, "Due date correctly populated with current date: " + productduedatenow);
//        } else {
//            testcase.log(Status.FAIL,
//                    "Due date mismatch. Expected: " + currentdate2 + ", Found: " + productduedatenow);
//
//            String screenshotPath2 = captureScreenshot(driver, "Due date mismatch");
//            testcase.fail("Due date mismatch. Expected: " + currentdate2 + ", Found: " + productduedatenow,
//                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
//        }
//		
//		
//		
//		} else {
//		testcase.log(Status.FAIL, "due date showing check the order status");
//		System.out.println("Due date showing check the order status ");
//		}

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();

			captureToastAndScreenshot("Order_saved_successfully");

		} catch (Exception e) {
			Thread.sleep(4000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();

			captureToastAndScreenshot("Order_saved_successfully");

		}

		Thread.sleep(3000);

		FileOutputStream outputStream2 = new FileOutputStream(f2);
		prop4.store(outputStream2, prop4.getProperty(""));
		outputStream2.close();

		try {
			PageFactory.initElements(driver, Add_job_pageobject.class);

			wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.savebtn));
			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.savebtn));
			Add_job_pageobject.savebtn.click();

//			captureToastAndScreenshot("Job_saved_successfully");

		} catch (Exception e) {

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2));
			action.moveToElement(Order_page_pageobject.productsave2).click().build().perform();

			captureToastAndScreenshot("Order_saved_successfully");

			Thread.sleep(4000);
			wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.savebtn));
			
			try {
			Add_job_pageobject.savebtn.click();
			} catch(Exception e1) {
				Thread.sleep(2000);
				wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.savebtn)).click();
			}
//			captureToastAndScreenshot("Job_saved_successfully");

		}
		testcase.log(Status.INFO, "Product details saved successfully");
	}
	
	
	public static void saveAndNextThenFillNewOrderItem( ITestContext context) throws Exception {

	    PageFactory.initElements(driver, Order_page_pageobject.class);

		Thread.sleep(4000);
		// Verify in list
		
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
		List<WebElement> Products1 = driver.findElements(By.xpath("//*[@col-id='productname']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Products1.get(0));
		int productsize1 = Products1.size();
		System.out.println("Product size before adding new item Svae & next: " + productsize);
		if (productsize1 > productsize) {
			testcase.log(Status.PASS, "Product added in order item list");
		} else {
			testcase.log(Status.FAIL, "Product not added in order item list");
		}

		String listnetprice = Order_page_pageobject.Listnetprice.getAttribute("value");

		WebElement productelement = driver.findElement(By.xpath("((//div[@col-id='productname'])[" + productsize
				+ "])//span//a[contains(text(), '" + productname() + "')]"));

		productelement.click();
		testcase.log(Status.INFO, "Open the added product to verify saved data");
		Thread.sleep(4000);
	    
	    
	    
	    
	    // Step 1: Click the arrow button to open the Save dropdown
	    testcase.log(Status.INFO, "Clicking Savearrow to open Save dropdown");
	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.Savearrow));
	        action.moveToElement(Order_page_pageobject.Savearrow).click().build().perform();
	    } catch (Exception e) {
	        Thread.sleep(2000);
	        js.executeScript("arguments[0].click();", Order_page_pageobject.Savearrow);
	    }
	    Thread.sleep(1000);

	    // Step 2: Hover over and click "Save & next" from the dropdown
	    testcase.log(Status.INFO, "Hovering and clicking Save & next");
	    try {
	        wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.savenext));
	        action.moveToElement(Order_page_pageobject.savenext).click().build().perform();
	    } catch (Exception e) {
	        Thread.sleep(2000);
	        js.executeScript("arguments[0].click();", Order_page_pageobject.savenext);
	    }

	    // Step 3: Wait for the new order item form to open
	    Thread.sleep(5000);
	    waitForOverlaysToDisappear();
	    testcase.log(Status.INFO, "New order item form opened after Save & next");

	    FillProductfields(context);
	   
	    // Step 8: Save the new order item using the regular Save button
	    Thread.sleep(2000);
	    testcase.log(Status.INFO, "Saving the new order item");
	    try {
	        wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
	        wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
	    } catch (Exception e) {
	        Thread.sleep(3000);
	        wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
	    }

	    testcase.log(Status.PASS, "New order item saved successfully after Save & next");
	    Thread.sleep(3000);
	    
	    wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
		List<WebElement> Products2 = driver.findElements(By.xpath("//*[@col-id='productname']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Products1.get(0));
		int productsize2 = Products2.size();
		    System.out.println("Product size after adding new item Save & next: " + productsize2);
		if (productsize2 > productsize1) {
			testcase.log(Status.PASS, "Product added in order item list After Save & next ");
		} else {
			testcase.log(Status.FAIL, "Product not added in order item list After Save & next"+ " Before: " + productsize1 + ", After: " + productsize2);
		}
	    
	    
	    
	    
	    
	    
	    
	    
	    
	}
	
	
	
	public static void delete_order_item() throws IOException, InterruptedException {
		
	PageFactory.initElements(driver, Order_page_pageobject.class);
	
	
	wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
	List<WebElement> Products1 = driver.findElements(By.xpath("//*[@col-id='productname']"));
	js.executeScript("arguments[0].scrollIntoView(true);", Products1.get(0));
	int productsize = Products1.size();
	int productsize1 = Products1.size()-1;
	int productsize2 = Products1.size()-2;
	
	WebElement productthreedot;
	try {
		productthreedot = driver.findElement(By.xpath("((//*[@col-id='productname'])[" + productsize1 + "]//following::div[@name='right'])[1]/div[2]/div[1]/app-jobmoreoptionrender/div/button/i"));
		productthreedot.click();
	} catch (Exception e) {
		
	
	} 
	
//	WebElement productthreedot = driver.findElement(By.xpath("((//div[@col-id='productname'])[" + productsize + "])//span//a[contains(text(), '" + productname() + "')]")); 
	
	
	


	
	
	Thread.sleep(2000);
	
	WebElement productdelete = driver.findElement(By.xpath("(//a[normalize-space(text())='Delete'])[" + productsize2+ "]")); 
	
	productdelete.click();

	Thread.sleep(2000);

	try {
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.confirmdelete));
		Order_page_pageobject.confirmdelete.click();
		testcase.log(Status.INFO, "Confirm delete clicked");
	} catch (Exception e) {
		testcase.log(Status.ERROR, "Confirm delete button not found");
	}

	Thread.sleep(3000);

	wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
	List<WebElement> Products2 = driver.findElements(By.xpath("//*[@col-id='productname']"));
	js.executeScript("arguments[0].scrollIntoView(true);", Products2.get(0));
	int productsize3 = Products2.size();
	System.out.println("Product size after deletion: " + productsize3);
	if (productsize3 < productsize) {
		testcase.log(Status.PASS, "Product deleted from order item list");
	} else {
		testcase.log(Status.FAIL,
				"Product not deleted from order item list. Before: " + productsize + ", After: " + productsize3);
	}
	
	
//	((//*[@col-id='productname'])[3]//following::div[@name='right'])[1]/div[2]/div[1]/app-jobmoreoptionrender/div/button/i
	
	}
	
	
	
	
	

	public static void change_duedate() throws Exception {

		Thread.sleep(4000);
		// Verify in list
		File f2 = new File("src//main//resources//Price_calcualtion//Orderitemprice.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
		List<WebElement> Products1 = driver.findElements(By.xpath("//*[@col-id='productname']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Products1.get(0));
		int productsize1 = Products1.size();
		if (productsize1 > productsize) {
			testcase.log(Status.PASS, "Product added in order item list");
		} else {
			testcase.log(Status.FAIL, "Product not added in order item list");
		}

		String listnetprice = Order_page_pageobject.Listnetprice.getAttribute("value");

		WebElement productelement = driver.findElement(By.xpath("((//div[@col-id='productname'])[" + productsize
				+ "])//span//a[contains(text(), '" + productname() + "')]"));

		productelement.click();
		testcase.log(Status.INFO, "Open the added product to verify saved data");
		Thread.sleep(2000);

		Order_page_pageobject.productduedate.click();
		Thread.sleep(1000);
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

		testcase.log(Status.INFO, "Change the product due date ");
		String screenshotPath2 = captureScreenshot(driver, "Changed product due date");
		testcase.pass("Changed product due date",
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.duedatewarning));

			Order_page_pageobject.duedatewarningok.click();

			Thread.sleep(2000);
			testcase.log(Status.INFO, "Due date warning handled ");
		} catch (Exception e) {
			testcase.log(Status.ERROR, "No due date warning popup ");
		}

		String productduedatefirstafter = Order_page_pageobject.productduedate.getAttribute("value");

		System.out.println("Due date after change: " + productduedatefirstafter);

		testcase.log(Status.INFO, "Due date changed to: " + productduedatefirstafter);

		prop4.setProperty("duedate", productduedatefirstafter);

		FileOutputStream outputStream2 = new FileOutputStream(f2);
		prop4.store(outputStream2, prop4.getProperty(""));
		outputStream2.close();

		verifyCapturedOrderFields("src\\main\\resources\\order_fields.properties");

		verifyModalFieldsFromProperties("src\\main\\resources\\Captured_CreateJob_Fields.properties");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));

		String listnetprice2 = Order_page_pageobject.Listnetprice.getAttribute("value");

		if (listnetprice.equals(listnetprice2)) {
			testcase.log(Status.PASS, "Net price remain unchanged after due date change and edit order item");
		} else {
			testcase.log(Status.FAIL,
					"Net price changed after due date change. Before: " + listnetprice + ", After: " + listnetprice2);
		}

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}

	}

	public static void Order_item_override_Functions() throws Exception {
		PageFactory.initElements(driver, Order_page_pageobject.class);
		Thread.sleep(5000);
		testcase = extents.createTest("Verify order item Override Functions").assignCategory("Order Module");

		PageFactory.initElements(driver, Order_page_pageobject.class);
		PageFactory.initElements(driver, Price_based_pageobject.class);
		PageFactory.initElements(driver, Add_job_pageobject.class);
		PageFactory.initElements(driver, Job_page_pageobject.class);

		verifyGrossOverrideFunctions();

		verifyNetOverrideFunctions();

		Orderitem_discount();

	}

	// check and verify override fields

	public static void verifyGrossOverrideFunctions() throws Exception {
		PageFactory.initElements(driver, Order_page_pageobject.class);

		PageFactory.initElements(driver, Order_page_pageobject.class);
		PageFactory.initElements(driver, Price_based_pageobject.class);
		PageFactory.initElements(driver, Add_job_pageobject.class);
		PageFactory.initElements(driver, Job_page_pageobject.class);

		try {
			Order_page_pageobject.productroller1.click();
		} catch (Exception e) {
			Thread.sleep(3000);
			Order_page_pageobject.productroller1.click();
		}
		Thread.sleep(3000);
		testcase.log(Status.INFO,
				"Open the added product to verify <b><span style='color:green;'> Gross Override fields</span></b>");
		String mainnetprice = Price_based_pageobject.netprice.getAttribute("value");
//		System.out.println("Main net price before override:"+mainnetprice);

		Price_based_pageobject.overridesectiondropdown.click();

		testcase.log(Status.INFO, "Open the Override section");

		Thread.sleep(1000);

		Price_based_pageobject.grossoverride.click();

		testcase.log(Status.INFO, "Select Gross Override option");

		Thread.sleep(2000);

		Price_based_pageobject.overidebox.click();

		Thread.sleep(1000);

		Price_based_pageobject.overidebox.sendKeys("125");

		testcase.log(Status.INFO, "Enter Override gross price: 125");

		Select select = new Select(Price_based_pageobject.GSTPercentage);

		String selectedgst = select.getFirstSelectedOption().getText();
		selectedgst = selectedgst.replace("%", "").substring(0, 5);
//		System.out.println("Selected GST percentage:"+selectedgst);

		double gstvalue = Double.parseDouble(selectedgst) / 100;
		double netpricecalculation = 125 / (1 + gstvalue);
		netpricecalculation = Math.round(netpricecalculation * 100.0) / 100.0;
		String netpricecalculationstring = String.format("%.2f", netpricecalculation);

		testcase.log(Status.INFO, "Calculated net price after override gross price:" + netpricecalculationstring);
//		System.out.println("Net price after override calculation:"+netpricecalculationstring);

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}
		testcase.log(Status.INFO, "Save the product after gross override");
		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));

		wait.until(ExpectedConditions.visibilityOf(Job_page_pageobject.showmorebtn));
		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.showmorebtn));

		Job_page_pageobject.showmorebtn.click();
		Thread.sleep(2000);

		String overridenetprice = "";
		WebElement gridViewport=null;
		try {
			 overridenetprice = Price_based_pageobject.overridenetprice1
				    .getText().replaceAll("[^0-9.]", "").trim();
				
		} catch (Exception e) {
			// Scroll the ag-grid horizontally to bring Override column into view
			 gridViewport = driver.findElement(By.xpath(
			    "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[5]/div[2]"));
			js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;", gridViewport);
			Thread.sleep(1000);

			// Wait for Override column cell to be rendered in DOM
			wait.until(ExpectedConditions.visibilityOfElementLocated(
			    By.xpath("(//*[@col-id='overridenetprice'])[2]")));

			// Now safely get the value
			 overridenetprice = Price_based_pageobject.overridenetprice1
			    .getText().replaceAll("[^0-9.]", "").trim();
			 
			 
				testcase.log(Status.INFO, "Fetch the Override net price from Override column:" + overridenetprice);
//				System.out.println("over ride net"+overridenetprice);
		Thread.sleep(1000);
				// After getting override value, scroll back to left
				js.executeScript("arguments[0].scrollLeft = 0;", gridViewport);
				Thread.sleep(500);
			 
			 
		}
		
		
		
		
		
		
		
		
		
		
	
		
		String Delevirychargevalue = Job_page_pageobject.deliverycostbox.getAttribute("value");

		String listnetprice = Job_page_pageobject.Listnetprice.getAttribute("value");

//		System.out.println("Deleviry charge value"+Delevirychargevalue);

		System.out.println("List net price" + listnetprice);

		if (overridenetprice.equals(String.valueOf(netpricecalculationstring))) {
			testcase.log(Status.PASS, "Override gross price calculated correctly:" + overridenetprice);
		} else {
			testcase.log(Status.FAIL, "Override gross price calculation mismatch. Expected:" + netpricecalculationstring
					+ ", Found:" + overridenetprice);
		}

		double delevirycharge = Double.parseDouble(Delevirychargevalue);
		double overridenetpricedouble = Double.parseDouble(overridenetprice);

		double finalnetprice = delevirycharge + overridenetpricedouble;

		finalnetprice = Math.round(finalnetprice * 100.0) / 100.0;
		String finalnetpricestring = String.format("%.2f", finalnetprice);

		System.out.println("Final net price after adding delivery charge:" + finalnetpricestring);

		if (listnetprice.equals(String.valueOf(finalnetpricestring))) {
			testcase.log(Status.PASS,
					"Final net price after adding delivery charge calculated correctly:" + listnetprice);
		} else {
			testcase.log(Status.FAIL, "Final net price calculation mismatch. Expected:" + finalnetpricestring
					+ ", Found:" + listnetprice);
		}

	}

	public static void verifyNetOverrideFunctions() throws Exception {
		PageFactory.initElements(driver, Order_page_pageobject.class);
		Thread.sleep(2000);
		String inputnetprice = "200.25";

		PageFactory.initElements(driver, Order_page_pageobject.class);
		PageFactory.initElements(driver, Price_based_pageobject.class);
		PageFactory.initElements(driver, Add_job_pageobject.class);
		PageFactory.initElements(driver, Job_page_pageobject.class);

		Order_page_pageobject.productroller1.click();
		Thread.sleep(5000);
		testcase.log(Status.INFO,
				"Open the added product to verify <b><span style='color:green;'> Net Override fields</span></b>");
		String mainnetprice = Price_based_pageobject.netprice.getAttribute("value");
//		System.out.println("Main net price before override:"+mainnetprice);

		Price_based_pageobject.overridesectiondropdown.click();

		testcase.log(Status.INFO, "Open the Override section");

		Thread.sleep(1000);

		Price_based_pageobject.netoverride.click();

		testcase.log(Status.INFO, "Select Net Override option");

		Thread.sleep(2000);

		Price_based_pageobject.overidebox.click();

		Thread.sleep(1000);

		Price_based_pageobject.overidebox.sendKeys(inputnetprice);

		testcase.log(Status.INFO, "Enter Override Net price: " + inputnetprice);

//		Select select= new Select(Price_based_pageobject.GSTPercentage);
//		
//		String selectedgst= select.getFirstSelectedOption().getText();
//		selectedgst=selectedgst.replace("%", "").substring(0, 5);
////		System.out.println("Selected GST percentage:"+selectedgst);
//		
//		double gstvalue= Double.parseDouble(selectedgst)/100;
//		double netpricecalculation=125/(1+gstvalue);
//		netpricecalculation= Math.round(netpricecalculation * 100.0) / 100.0;
//	String    netpricecalculationstring= String.format("%.2f", netpricecalculation);
//	
//	testcase.log(Status.INFO, "Calculated net price after override gross price:"+netpricecalculationstring);

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}
		testcase.log(Status.INFO, "Save the product after gross override");
		Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));

//		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.showmorebtn));
//		
//		Job_page_pageobject.showmorebtn.click();
//		Thread.sleep(2000);

////		String grossoverridenetprice = Price_based_pageobject.overridenetprice1.getText().substring(2);
//		String grossoverridenetprice = "";
//		try {
//			 grossoverridenetprice = Price_based_pageobject.overridenetprice1.getText().replaceAll("[^0-9.]", "").trim();
//		} catch (Exception e) {
//			// TODO: handle exception
//		}

		String grossoverridenetprice = "";
		WebElement gridViewport=null;
		try {
			grossoverridenetprice = Price_based_pageobject.overridenetprice1
				    .getText().replaceAll("[^0-9.]", "").trim();
				
		} catch (Exception e) {
			// Scroll the ag-grid horizontally to bring Override column into view
			 gridViewport = driver.findElement(By.xpath(
			    "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[5]/div[2]"));
			js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;", gridViewport);
			Thread.sleep(1000);

			// Wait for Override column cell to be rendered in DOM
			wait.until(ExpectedConditions.visibilityOfElementLocated(
			    By.xpath("(//*[@col-id='overridenetprice'])[2]")));

			// Now safely get the value
			grossoverridenetprice = Price_based_pageobject.overridenetprice1
			    .getText().replaceAll("[^0-9.]", "").trim();
			
			
//			System.out.println("over ride net"+overridenetprice);
	Thread.sleep(1000);
			// After getting override value, scroll back to left
			js.executeScript("arguments[0].scrollLeft = 0;", gridViewport);
			Thread.sleep(500);
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		testcase.log(Status.INFO,
				"Fetch the Override net price from Override column after net override:" + grossoverridenetprice);
//		System.out.println("over ride net"+overridenetprice);

		String Delevirychargevalue = Job_page_pageobject.deliverycostbox.getAttribute("value");

		String listnetprice = Job_page_pageobject.Listnetprice.getAttribute("value");

//		System.out.println("Deleviry charge value"+Delevirychargevalue);

		System.out.println("List net price" + listnetprice);

		if (grossoverridenetprice.equals(String.valueOf(inputnetprice))) {
			testcase.log(Status.PASS, "Override net price calculated correctly:" + grossoverridenetprice);
		} else {
			testcase.log(Status.FAIL, "Override net price calculation mismatch. Expected:" + inputnetprice + ", Found:"
					+ grossoverridenetprice);
		}

		double delevirycharge = Double.parseDouble(Delevirychargevalue);
		double overridenetpricedouble = Double.parseDouble(grossoverridenetprice);

		double finalnetprice = delevirycharge + overridenetpricedouble;

		finalnetprice = Math.round(finalnetprice * 100.0) / 100.0;
		String finalnetpricestring = String.format("%.2f", finalnetprice);

//		System.out.println("Final net price after adding delivery charge:"+finalnetpricestring);

		if (listnetprice.equals(String.valueOf(finalnetpricestring))) {
			testcase.log(Status.PASS, " After Added Net Override List net price calculated correctly:" + listnetprice);
		} else {
			testcase.log(Status.FAIL, "After Added Net Override List net price calculation mismatch. Expected:"
					+ finalnetpricestring + ", Found:" + listnetprice);
		}

	}

	// verify discount override function

	public static void Orderitem_discount() throws InterruptedException {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		Thread.sleep(2000);
		String inputdiscount = "12.25";

		PageFactory.initElements(driver, Order_page_pageobject.class);
		PageFactory.initElements(driver, Price_based_pageobject.class);
		PageFactory.initElements(driver, Add_job_pageobject.class);
		PageFactory.initElements(driver, Job_page_pageobject.class);

		Order_page_pageobject.productroller1.click();
		Thread.sleep(5000);
		wait.until(ExpectedConditions.visibilityOf(Price_based_pageobject.netprice));

		testcase.log(Status.INFO,
				"Open the added product to verify <b><span style='color:green;'> Discount percentage</span></b>");
		String mainnetprice = Price_based_pageobject.netprice.getAttribute("value");
//		System.out.println("Main net price before override:"+mainnetprice);

		Price_based_pageobject.overridesectiondropdown.click();

		testcase.log(Status.INFO, "Open the Override section");

		Thread.sleep(1000);

		Price_based_pageobject.discountpercent.click();

		testcase.log(Status.INFO, "Select discount percentage option");

		Thread.sleep(2000);

		Price_based_pageobject.overidebox.click();

		Thread.sleep(1000);

		Price_based_pageobject.overidebox.sendKeys(inputdiscount);

		testcase.log(Status.INFO, "Enter Override Net price: " + inputdiscount);

		String netprice = Price_based_pageobject.netprice.getAttribute("value");
		double netpricedouble = Double.parseDouble(netprice);

//double discountcalculation= (netpricedouble* Double.parseDouble(inputdiscount))/100;
//double finalnetpriceafterdiscount= netpricedouble - discountcalculation;
//finalnetpriceafterdiscount= Math.round(finalnetpriceafterdiscount * 100.0) / 100.0;
//String finalnetpriceafterdiscountstring= String.format("%.2f", finalnetpriceafterdiscount);

		BigDecimal netPrice = BigDecimal.valueOf(netpricedouble);
		BigDecimal discount = BigDecimal.valueOf(Double.parseDouble(inputdiscount));

		BigDecimal discountCalculation = netPrice.multiply(discount).divide(BigDecimal.valueOf(100));

		System.out.println("Discount calculation: " + discountCalculation);

		BigDecimal finalNetPrice = netPrice.subtract(discountCalculation).setScale(2, RoundingMode.HALF_UP);

		String finalnetpriceafterdiscountstring = finalNetPrice.toString();

		testcase.log(Status.INFO, "Calculated net price after discount percentage:" + finalnetpriceafterdiscountstring);

		System.out.println("Net price after override calculation:" + finalnetpriceafterdiscountstring);

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}
		testcase.log(Status.INFO, "Save the product after gross override");
		Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));

//		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.showmorebtn));
//		
//		Job_page_pageobject.showmorebtn.click();
//		Thread.sleep(2000);

//		String overridenetprice = Price_based_pageobject.overridenetprice1.getText().substring(2);
		
		
		
//		String overridenetprice = Price_based_pageobject.overridenetprice1.getText().replaceAll("[^0-9.]", "").trim();
		
		
		String overridenetprice = "";
		WebElement gridViewport=null;
		try {
			overridenetprice = Price_based_pageobject.overridenetprice1
				    .getText().replaceAll("[^0-9.]", "").trim();
				
		} catch (Exception e) {
			// Scroll the ag-grid horizontally to bring Override column into view
			 gridViewport = driver.findElement(By.xpath(
			    "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[5]/div[2]"));
			js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;", gridViewport);
			Thread.sleep(1000);

			// Wait for Override column cell to be rendered in DOM
			wait.until(ExpectedConditions.visibilityOfElementLocated(
			    By.xpath("(//*[@col-id='overridenetprice'])[2]")));

			// Now safely get the value
			overridenetprice = Price_based_pageobject.overridenetprice1
			    .getText().replaceAll("[^0-9.]", "").trim();
			
		
//			System.out.println("over ride net"+overridenetprice);
	Thread.sleep(1000);
			// After getting override value, scroll back to left
			js.executeScript("arguments[0].scrollLeft = 0;", gridViewport);
			Thread.sleep(500);
			
		}
		
		
		

		testcase.log(Status.INFO,
				"Fetch the Override net price from Override column after Discount%:" + overridenetprice);
//		System.out.println("over ride net"+overridenetprice);

		String Delevirychargevalue = Job_page_pageobject.deliverycostbox.getAttribute("value");

		String listnetprice = Job_page_pageobject.Listnetprice.getAttribute("value");

//		System.out.println("Deleviry charge value"+Delevirychargevalue);

		System.out.println("List net price" + listnetprice);

		if (overridenetprice.equals(String.valueOf(finalnetpriceafterdiscountstring))) {
			testcase.log(Status.PASS, "Override discount% price calculated correctly:" + overridenetprice);
		} else {
			testcase.log(Status.FAIL, "Override discount% calculation mismatch. Expected:"
					+ finalnetpriceafterdiscountstring + ", Found:" + overridenetprice);

		}

		double delevirycharge = Double.parseDouble(Delevirychargevalue);
		double overridenetpricedouble = Double.parseDouble(overridenetprice);

		double finalnetprice = delevirycharge + overridenetpricedouble;

		finalnetprice = Math.round(finalnetprice * 100.0) / 100.0;
		String finalnetpricestring = String.format("%.2f", finalnetprice);

//		System.out.println("Final net price after adding delivery charge:"+finalnetpricestring);

		if (listnetprice.equals(String.valueOf(finalnetpricestring))) {
			testcase.log(Status.PASS, " After Added discount% List net price calculated correctly:" + listnetprice);
		} else {
			testcase.log(Status.FAIL, "After Added discount% List net price calculation mismatch. Expected:"
					+ finalnetpricestring + ", Found:" + listnetprice);
		}
		Thread.sleep(3000);
		Order_page_pageobject.productroller1.click();
		Thread.sleep(5000);
		Price_based_pageobject.overridesectiondropdown.click();
		Thread.sleep(1000);
		Price_based_pageobject.overrideselection.click();

		testcase.log(Status.INFO, "Remove the Override selection after verification");

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}
		testcase.log(Status.INFO, "Save the product after removing override");

	}

	public static void verifyCapturedOrderFields(String propsPath) throws Exception {
		// ---------- 1) Load captured values ----------
		Properties capturedProps = new Properties();
		try (FileInputStream fis = new FileInputStream(propsPath)) {
			capturedProps.load(fis);
		}

		testcase = extents.createTest("Verify captured order fields").assignCategory("Order Module");

		// ---------- 2) Load Available_mainFields (fieldName -> fieldId) ----------
		Properties availableFields = new Properties();
		availableFields.load(new FileInputStream("src\\main\\resources\\SQL_Tables\\Available_mainFields.properties"));

		// 🔹 2b) Load fabric_and_colour (for Fabric, Color, etc.)
		Properties fabricColourFields = new Properties();
		fabricColourFields.load(new FileInputStream("src\\main\\resources\\SQL_Tables\\fabric_and_colour.properties"));

		// ---------- 3) Load Field_type (typeName -> fieldId) ----------
		Properties typeProps = new Properties();
		typeProps.load(new FileInputStream("src\\main\\resources\\SQL_Tables\\Field_type.properties"));

		System.out.println("Loaded captured fields from: " + propsPath);

		for (String fieldKey : capturedProps.stringPropertyNames()) {

			String expectedValue = capturedProps.getProperty(fieldKey, "").trim();
			String uiLabel = fieldKey.replaceAll("_+", " ").trim(); // Notes_Fabric -> Notes Fabric

			// 🔹 4) Get fieldId: first from Available_mainFields, then from
			// fabric_and_colour
			String fieldId = availableFields.getProperty(fieldKey);
			if (fieldId == null) {
				fieldId = fabricColourFields.getProperty(fieldKey); // e.g. Fabric, Color
			}

			if (fieldId == null) {
				testcase.log(Status.WARNING, "No fieldId found for key: " + fieldKey
						+ " (not in Available_mainFields or fabric_and_colour)");
				System.out.println("⚠ No fieldId for " + fieldKey + " – skipping.");
				continue;
			}

			// 5) Reverse-lookup field type from Field_type.properties
			String fieldType = null;
			for (String typeName : typeProps.stringPropertyNames()) {
				if (typeProps.getProperty(typeName).trim().equals(fieldId.trim())) {
					fieldType = typeName; // e.g. List, Numeric_X, Text, Blinds_Fabrics_Materials...
					break;
				}
			}

			if (fieldType == null) {
				testcase.log(Status.WARNING,
						"No fieldType found in Field_type.properties for id=" + fieldId + " (field=" + fieldKey + ")");
				System.out.println("⚠ No fieldType for " + fieldKey + " (id=" + fieldId + ") – skipping.");
				continue;
			}

//			System.out.println("Checking field: " + uiLabel + " | ID=" + fieldId + " | Type=" + fieldType
//					+ " | Expected='" + expectedValue + "'");

			String actualValue = readFieldValueByType(uiLabel, fieldType);

			if (actualValue == null) {
				testcase.log(Status.WARNING, "Could not read value from UI for field '" + uiLabel + "'");
				System.out.println("⚠ Could not read value for: " + uiLabel);
				continue;
			}

			if (actualValue.equals(expectedValue)) {
				testcase.log(Status.PASS,
						"Selected Field '" + uiLabel + "' matches expected value: '" + expectedValue + "'");
//                System.out.println("✅ MATCH: " + uiLabel + " = " + actualValue);
			} else {
				testcase.log(Status.WARNING, "Field '" + uiLabel + "' mismatch. Expected='" + expectedValue
						+ "', Actual='" + actualValue + "'");
				System.out.println(
						"❌ MISMATCH: " + uiLabel + " | Expected='" + expectedValue + "', Actual='" + actualValue + "'");
			}
		}
	}

	private static String readFieldValueByType(String labelText, String fieldType) {
		String value = null;

		try {
			switch (fieldType) {

			// ---------- LIST-LIKE FIELDS (combrogrid) ----------
			case "List":
			case "Blinds_Fabrics_Materials":

			{
				// 1) combrogrid input (multi/single list)
				List<WebElement> comboInputs = driver.findElements(By.xpath("//*[normalize-space(text())='" + labelText
						+ "']" + "//following::div[1]//app-combrogrid//input[1]"));
				if (!comboInputs.isEmpty()) {
					value = comboInputs.get(0).getAttribute("value");
					if (value != null)
						value = value.trim();
					break;

				}

				// 2) fallback: plain input after label
//	                value = readFirstNonEmptyInputAfterLabel(labelText);
				// IMPORTANT: do NOT fall back to select here, to avoid VAT 20.000%
				break;
			}

			// ---------- DROPDOWNS (real <select>) ----------
			case "Supplier":
			case "Pricing_Group":
			case "Unit_Type": {
				List<WebElement> selects = driver.findElements(
						By.xpath("//*[normalize-space(text())='" + labelText + "']//following::select[1]"));
				if (!selects.isEmpty()) {
					Select sel = new Select(selects.get(0));
					value = sel.getFirstSelectedOption().getText().trim();
				}

				break;
			}
			case "Numeric": {
			    // Read the number input directly — do NOT fall to default which
			    // picks up the fraction <select> instead.
			    List<WebElement> numInputs = driver.findElements(By.xpath(
			        "//*[@id='ordergrid']//*[normalize-space(text())='" + labelText + "']//following::input[1]"));
			    if (!numInputs.isEmpty()) {
			        value = numInputs.get(0).getAttribute("value");
			        if (value != null)
			            value = value.trim();
			    }
			    break;
			}
			case "Numeric_X":
			case "Numeric_Y":
			case "Qty": {
			    List<WebElement> comboInputs = driver.findElements(By.xpath(
			        "//*[@id='ordergrid']//*[normalize-space(text())='" + labelText + "']//following::input[1]"));
			    if (!comboInputs.isEmpty()) {
			        String whole = comboInputs.get(0).getAttribute("value");
			        if (whole != null) {
			            whole = whole.trim();
			            // Also read fraction <select> if present and combine into decimal
			            try {
			                List<WebElement> fracSelects = driver.findElements(By.xpath(
			                    "//*[@id='ordergrid']//*[normalize-space(text())='" + labelText + "']//following::select[1]"));
			                if (!fracSelects.isEmpty()) {
			                    Select fracSel = new Select(fracSelects.get(0));
			                    String frac = fracSel.getFirstSelectedOption().getText().trim();
			                    if (!frac.isEmpty() && !frac.equals("0") && !frac.equals("-")
			                            && !frac.equalsIgnoreCase("select") && frac.contains("/")) {
			                        value = String.valueOf(fractionToDecimal(whole + " " + frac));
			                    } else {
			                        value = whole;
			                    }
			                } else {
			                    value = whole;
			                }
			            } catch (Exception fe) {
			                value = whole;
			            }
			        }
			    }
			    break;
			}

			case "Text":
			

			{
				// 1) check textarea(s) first
				List<WebElement> areas = driver
						.findElements(By.xpath("//*[@id='ordergrid']//*[normalize-space(text())='" + labelText
								+ "']//following::textarea[1]"));
				if (!areas.isEmpty()) {
					value = areas.get(0).getAttribute("value");
					if (value != null)
						value = value.trim();
					break;
				}

				break;
			}
			
		
			case "Location_Text":

			{
				// 1) check textarea(s) first
				List<WebElement> areas = driver
						.findElements(By.xpath("//*[@id='ordergrid']//*[normalize-space(text())='" + labelText
								+ "']//following::input[1]"));
				if (!areas.isEmpty()) {
					value = areas.get(0).getAttribute("value");
					if (value != null)
						value = value.trim();
					break;
				}

				break;
			}
			
			

			// ---------- DEFAULT / OTHER ----------
			default: {

				if (value != null)
					break;

				List<WebElement> selects = driver.findElements(
						By.xpath("//*[normalize-space(text())='" + labelText + "']//following::select[1]"));
				if (!selects.isEmpty()) {
					Select sel = new Select(selects.get(0));
					value = sel.getFirstSelectedOption().getText().trim();
					break;
				}

				List<WebElement> areas = driver.findElements(
						By.xpath("//*[normalize-space(text())='" + labelText + "']//following::textarea[1]"));
				if (!areas.isEmpty()) {
					value = areas.get(0).getText();
					if (value != null)
						value = value.trim();
				}
				break;
			}
			}
		} catch (Exception e) {
			System.out.println(
					"Error reading value for label '" + labelText + "' (type=" + fieldType + "): " + e.getMessage());
		}

		return value;

	}

	public static void Pricetable_price_check(ITestContext context) throws Exception {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		waitForOverlaysToDisappear();
		Thread.sleep(4000);
		// Verify in list
		List<WebElement> Products = driver.findElements(By.xpath("//*[@col-id='productname']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Products.get(0));
		int productsize3 = Products.size() - 1;

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
//				List<WebElement> Products1 = driver.findElements(By.xpath("//*[@col-id='productname']"));
//				js.executeScript("arguments[0].scrollIntoView(true);", Products1.get(0));
//				int productsize1 = Products1.size()-1;
//				if (productsize1 > productsize) {
//					testcase.log(Status.PASS, "Product added in order item list");
//				} else {
//					testcase.log(Status.FAIL, "Product not added in order item list");
//				}

		WebElement productelement = driver.findElement(By.xpath("((//div[@col-id='productname'])[" + productsize3
				+ "])//span//a[contains(text(), '" + productname() + "')]"));

		productelement.click();
		testcase.log(Status.INFO, "Open the added product to verify saved data");

		waitForOverlaysToDisappear();
		Thread.sleep(5000);

		File f2 = new File("src//main//resources//Price_calcualtion//Orderitemprice.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);

		Properties groupIdToName = new Properties();
		groupIdToName
				.load(new FileInputStream("src\\main\\resources\\SQL_Tables\\Pricegroup\\PricegroupName.properties"));

		String selectedGroupId = null;

		for (String id : groupIdToName.stringPropertyNames()) {
			String name = groupIdToName.getProperty(id).trim();

			System.out.println("Checking price band: " + name + " (ID: " + id + ") against selected price band: "
					+ prop4.getProperty("selectedPriceBand").trim());
			if (name.equals(prop4.getProperty("selectedPriceBand").trim())) {
				selectedGroupId = id;

				break;
			}
		}

		System.out.println("Selected price band from properties: " + prop4.getProperty("selectedPriceBand").trim());

		if (selectedGroupId == null) {
			testcase.log(Status.FAIL, "Could not find group ID for price band: "
					+ prop4.getProperty("selectedPriceBand").trim() + "-------" + selectedGroupId);

			System.err.println(
					"⚠ Could not find group ID for price band: " + prop4.getProperty("selectedPriceBand").trim());
		} else {
			testcase.log(Status.INFO, "Price band '" + prop4.getProperty("selectedPriceBand").trim()
					+ "' has GroupTypeID: " + selectedGroupId);
			System.out.println("Price band ID: " + selectedGroupId);
		}

		// Load price group details to get the expected price for the selected price
		// band
		// Verify costpricecomesfrom condition
		File f3 = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
		FileInputStream fis3 = new FileInputStream(f3);
		Properties pricegroupDetails = new Properties();

		pricegroupDetails.load(fis3);

		if (pricegroupDetails.getProperty("costpricecomesfrom").equals("2") && selectedGroupId != null) {

			Price_based_pageobject.productiontab.click();
			Thread.sleep(2000);

			String pricecost = "";
			try {
//				pricecost = Price_based_pageobject.pricetablecost.getAttribute("value").substring(2);
				pricecost = Price_based_pageobject.pricetablecost.getAttribute("value").replaceAll("[^0-9.]", "").trim();
			} catch (Exception e) {
//				 pricecost=null;
			}

			System.out.println("Price cost displayed in UI: " + pricecost);

			File f4 = new File("src\\main\\resources\\Price_calcualtion\\Orderitemprice.properties");
			FileInputStream fis4 = new FileInputStream(f4);
			Properties pricegroup = new Properties();

			pricegroup.load(fis4);

			String pricegroupname = pricegroup.getProperty("selectedPriceBand").trim();

			String pricegroupid = "";
			String sqlGroupId = "SELECT pgd_id " + "FROM bm_productgroupdetails " + "WHERE pgd_groupname = '"
					+ pricegroupname + "' " + "AND pgd_status = 0";

			ResultSet rsGroupId = statement(context).executeQuery(sqlGroupId);

			while (rsGroupId.next()) {

				pricegroupid = rsGroupId.getString("pgd_id").trim();

			}
			System.out.println(
					"Price group ID fetched from database for group '" + pricegroupname + "': " + pricegroupid);
			File fproductinfo = new File("src\\main\\resources\\SQL_Tables\\product_details.properties");
			FileInputStream fisproductinfo = new FileInputStream(fproductinfo);
			Properties productinfo = new Properties();
			productinfo.load(fisproductinfo);

			String qty = productinfo.getProperty("Quantity");
			String width = productinfo.getProperty("Width");
			String drop = productinfo.getProperty("drop");

			File f3acc = new File("src\\main\\resources\\Price_calcualtion\\Orderitemprice.properties");
			FileInputStream fisacc = new FileInputStream(f3acc);
			Properties propacc = new Properties();
			propacc.load(fisacc);

			String accountdisplay = propacc.getProperty("accounttype");

			String Accountactual = "";

			String account = "SELECT ct_name " + "FROM bm_customertype " + "WHERE ct_display_name = '" + accountdisplay
					+ "'";

			ResultSet accounttype = statement(context).executeQuery(account);

			while (accounttype.next()) {
				Accountactual = accounttype.getString("ct_name").trim();

			}

			Accountactual = Accountactual.toLowerCase();

			String expectedPrice = "";

			String sqlPrice = "SELECT ppd_price " + "FROM bm_productpricedetails " + "WHERE ppd_groupmapid = "
					+ pricegroupid + " " + "AND ppd_width >= " + width + " " + "AND ppd_drop >= " + drop + " "
					+ "LIMIT 1";

			ResultSet rsPrice = statement(context).executeQuery(sqlPrice);

			while (rsPrice.next()) {
				expectedPrice = rsPrice.getString("ppd_price").trim();

			}
			System.out.println("Expected price from database for group '" + pricegroupname + "': " + expectedPrice);

			
			if (expectedPrice == null || expectedPrice.isEmpty()) {
				expectedPrice = "0.00";
			}
			
			String productid = pricegroupDetails.getProperty("productid");

			String supplierdiscount = "";
			String accountmarkup = "";
			String sql = "SELECT ppm_supplierdiscount, ppm_" + Accountactual + "markup " + "FROM bm_productpricemap "
					+ "WHERE ppm_grouptypeid = " + pricegroupid + " " + "AND ppm_productid = " + productid;
			ResultSet pricemark = statement(context).executeQuery(sql);
			while (pricemark.next()) {
				supplierdiscount = pricemark.getString("ppm_supplierdiscount").trim();
				accountmarkup = pricemark.getString("ppm_" + Accountactual + "markup").trim();

			}

			testcase.log(Status.INFO,
					"Supplier discount for price group '" + pricegroupname + "': " + supplierdiscount);
			testcase.log(Status.INFO, "Account markup for price group '" + pricegroupname + "' and account type '"
					+ Accountactual + "': " + accountmarkup);

//		System.out.println("Supplier discount: " + supplierdiscount);
//		System.out.println("Account markup: " + accountmarkup);

			double supplierdiscountDouble = Double.parseDouble(supplierdiscount);
			double accountmarkupDouble = Double.parseDouble(accountmarkup);
			double expectedPriceDouble = Double.parseDouble(expectedPrice);
			double pricecostDouble = Double.parseDouble(pricecost);

			double discountedPrice = expectedPriceDouble - (expectedPriceDouble * supplierdiscountDouble / 100);
//			discountedPrice= Math.round(discountedPrice * 100.0) / 100.0;
			String discountedPriceString = String.format("%.2f", discountedPrice);

			System.out.println("account markup double: " + accountmarkupDouble);
			System.out.println("Price after supplier discount: " + discountedPriceString);

			double qtyDouble = 1.00;
			try {
				qtyDouble = Double.parseDouble(qty);
			} catch (Exception e) {
				testcase.log(Status.WARNING, "Could not parse quantity to double: '" + qty + "'. Defaulting to 1.");
				System.out.println("⚠ Could not parse quantity: '" + qty + "'. Defaulting to 1.");
				qty = "1";
				qtyDouble = Double.parseDouble(qty);
			}

			double totalCost = discountedPrice * qtyDouble;
			totalCost = Math.round(totalCost * 100.0) / 100.0;
			String totalCostString = String.format("%.2f", totalCost);
			System.out.println("Total cost (expected price * quantity): " + totalCostString);

			if (pricecost.equals(totalCostString)) {
				testcase.log(Status.PASS, "Price in price table matches expected price from database: " + pricecost
						+ " = " + totalCostString);
			} else {
				testcase.log(Status.FAIL, "Price mismatch! Expected: " + totalCostString + ", Found: " + pricecost);
				System.err.println("❌ Price mismatch! Expected: " + totalCostString + ", Found: " + pricecost);
			}
		
			if (accountmarkupDouble!=0.0) {
				double finalPrice = (totalCost * accountmarkupDouble);
				finalPrice = Math.round(finalPrice * 100.0) / 100.0;
				String finalPriceString = String.format("%.2f", finalPrice);
				System.out.println("Final price after adding account markup: " + finalPriceString);

				String sellingprice = "";
				try {
					sellingprice = Price_based_pageobject.pricetablesellingprice.getAttribute("value").substring(2);
					
				} catch (Exception e) {
//					 pricecost=null;
				}

				if (sellingprice.equals(finalPriceString)) {
					testcase.log(Status.PASS, "Selling price in price table matches expected final price: "
							+ sellingprice + " = " + finalPriceString);

					System.out.println(
							"✅ Selling price matches expected final price: " + sellingprice + " = " + finalPriceString);
				} else {
					testcase.log(Status.FAIL,
							"Selling price mismatch! Expected: " + finalPriceString + ", Found: " + sellingprice);
					System.err.println(
							"❌ Selling price mismatch! Expected: " + finalPriceString + ", Found: " + sellingprice);
				}

			} else {
				testcase.log(Status.INFO, "No account markup applied.");
			}

		}

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();
		}

	}

	public static String[] Supplierpricegroup(String filedname, String type, String supplier, String pricegroup) {
		switch (type) {
		case "Supplier":
			supplier = filedname;
			break;

		case "Pricing_Group":
			pricegroup = filedname;
			break;
		}

		return new String[] { supplier, pricegroup };
	}

	public static void fabrichandleField(String filedname, String type) throws InterruptedException {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		switch (type) {

		case "Blinds_Fabrics_Materials":
		case "Soft_Furnishings_Materials":
		case "Awnings_Materials":
		case "Shutter_Materials":
		case "Blinds_Slat_Materials":

			testcase.log(Status.INFO, "Select the fabric field: " + filedname);
			List<WebElement> fabricFields = driver.findElements(By.xpath("//*[normalize-space(text())='" + filedname
					+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span"));

			for (WebElement fieldBlock : fabricFields) {
				js.executeScript("arguments[0].scrollIntoView(true);", fieldBlock);
				Thread.sleep(2000);
				fieldBlock.click();
				Thread.sleep(2000);
				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));
				testcase.log(Status.INFO, "Select the fabric option ");

//				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));

				// ✅ Only visible datagrid rows
				List<WebElement> rows = driver.findElements(
						By.xpath("//div[contains(@class,'panel') and not(contains(@style,'display: none'))]"
								+ "//table[contains(@class,'datagrid-btable')]//tr[contains(@class,'datagrid-row')]"));

				boolean selected = false;

				for (WebElement row : rows) {
					String optionName = "";
					try {
						// ✅ correct: td field='optionname' contains a div with the text
						optionName = row.findElement(By.xpath(".//td[@field='optionname']//div")).getText().trim();
					} catch (Exception ignore) {
					}

					// skip "-" and empty
					if (optionName.isEmpty() || optionName.equals("-")) {
						continue;
					}

					row.click();
					testcase.log(Status.INFO, "Selected fabric option: " + optionName);
					selected = true;
					break;
				}

				if (!selected) {
					testcase.log(Status.WARNING, "No valid fabric option found (all are '-' or empty).");
				}
				Thread.sleep(3000);


			

			}

			WebElement fabricvalueselement = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
					+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span/input[1]"));

			String fabricvalues = fabricvalueselement.getAttribute("value");

			storeFieldValue(filedname, fabricvalues);

			WebElement coloreleement = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid/div/span"));
			js.executeScript("arguments[0].scrollIntoView(true);", coloreleement);
			Thread.sleep(2000);
			coloreleement.click();

			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));
			String selectedcolour = Order_page_pageobject.selectedoptionname.getText();

			try {
				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1)).click();
			} catch (Exception e) {
				Thread.sleep(2000);
				Order_page_pageobject.selectoption1.click();
			}

			WebElement colorfieldeleement = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid/div/span/input[1]"));

			String colorvalues = colorfieldeleement.getAttribute("value");
			storeFieldValue("Color", colorvalues);

			break;

		}

	}

	public static String supplierFieldNameString;
	public static String Unitype = "";
	
	public static void supplierpricehandleField(String filedname, String type, String productId, ITestContext context)
			throws InterruptedException {
		PageFactory.initElements(driver, Order_page_pageobject.class);
		switch (type) {
		case "Supplier":
		case "Pricing_Group":

			if (type.equals("Supplier")) {
				testcase.log(Status.INFO,
						"Select the supplier field: <span style='color:Orange;'>" + filedname + "</span></b>>");
				WebElement elementsupplier = driver
						.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname
								+ "']//following::select[1]"));
				Select supplierSelect = new Select(elementsupplier);
				supplierSelect.selectByIndex(1);
				String selectedSupplier = supplierSelect.getFirstSelectedOption().getText();
				testcase.log(Status.INFO, "Selected Supplier: " + selectedSupplier);

				supplierFieldNameString = filedname;
				System.out.println("Supplier selected fiels-=-=-=-=: " + supplierFieldNameString);
			} else if (type.equals("Pricing_Group")) {
				WebElement elementpricegroup = driver
						.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname
								+ "']//following::select[1]"));
				Select pricegroupSelect = new Select(elementpricegroup);
				pricegroupSelect.selectByIndex(1);
				Thread.sleep(2000);
				String selectedPricegroup = pricegroupSelect.getFirstSelectedOption().getText();
				testcase.log(Status.INFO, "Selected Pricing Group: " + selectedPricegroup);

			}

			break;
		}

	}
	
	/**
	 * Checks bm_rulesetup to see if a field is locked by a rule (rs_override = 0).
	 * Returns true  → field is EDITABLE (no rule, or rs_override = 1)
	 * Returns false → field is LOCKED   (rs_override = 0, skip interaction)
	 */
	public static boolean isFieldEditable(String filedname, String productId, ITestContext context) {
	    try {
	        // Step 1: Get fi_fieldId from bm_fields
	        String safeFieldName = filedname.replace("'", "''");
	        ResultSet rsField = statement(context).executeQuery(
	            "SELECT fi_fieldId FROM bm_fields " +
	            "WHERE fi_productId = " + productId + " " +
	            "AND fi_fieldName = '" + safeFieldName + "' " +
	            "LIMIT 1"
	        );

	        if (!rsField.next()) {
	            System.out.println("ℹ️ No fi_fieldId found for field [" + filedname + "] → treating as editable.");
	            return true; // no field record → allow
	        }

	        String fieldId = rsField.getString("fi_fieldId");
	        System.out.println("Field [" + filedname + "] fi_fieldId => " + fieldId);

	        // Step 2: Check rs_override in bm_rulesetup
	        ResultSet rsRule = statement(context).executeQuery(
	            "SELECT rs_override FROM bm_rulesetup " +
	            "WHERE rs_fieldid = " + fieldId + " " +
	            "AND rs_status = 0 " +
	            "LIMIT 1"
	        );

	        if (rsRule.next()) {
	            int rsOverride = rsRule.getInt("rs_override");
	            System.out.println("Field [" + filedname + "] rs_override => " + rsOverride);
	            if (rsOverride == 0) {
	                System.out.println("🔒 Field [" + filedname + "] is rule-locked (rs_override=0) → SKIP");
	                return false; // locked
	            }
	        } else {
	            System.out.println("ℹ️ No rule found for field [" + filedname + "] → treating as editable.");
	        }

	    } catch (Exception e) {
	        System.err.println("⚠️ isFieldEditable() error for [" + filedname + "]: " + e.getMessage());
	        // on any DB error → allow interaction (fail safe)
	    }
	    return true; // editable
	}

	
	
	
	
	
	
	
	
	
	
	
	public static String selectedUnitType = "";


	public static void mainhandleField(String filedname, String type, String productId, ITestContext context)
			throws SQLException, Exception {

//	    String tag = element.getTagName();
		PageFactory.initElements(driver, Order_page_pageobject.class);
		 // ✅ GLOBAL RULE CHECK — applies to ALL field types
	    if (!isFieldEditable(filedname, productId, context)) {
	        testcase.log(Status.INFO, "⏭️ Field [" + filedname + "] skipped — locked by rule (rs_override=0)");
	        storeFieldValue(filedname, "rule_locked");
	        return; // skip the entire field — no interaction at all
	    }

		
		switch (type) {
		case "Unit_Type": {

		    WebElement elementunittype = driver.findElement(
		        By.xpath("//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
		    Select unittypeSelect = new Select(elementunittype);

		    // STEP 1: Read the default unit type
		    String defaultUnit = unittypeSelect.getFirstSelectedOption().getText().trim();
		    testcase.log(Status.INFO, "Default Unit Type detected: " + defaultUnit);
		    System.out.println("Default Unit Type detected: " + defaultUnit);

		    // STEP 2: Switch to mm
		    unittypeSelect.selectByVisibleText("mm");
		    Thread.sleep(1000);
		    testcase.log(Status.INFO, "Switched to mm for testing");
		    System.out.println("Switched Unit Type to: mm");

		    // STEP 3: Revert back to default
		    unittypeSelect = new Select(driver.findElement(
		        By.xpath("//*[normalize-space(text())='" + filedname + "']//following::select[1]")));
		    unittypeSelect.selectByVisibleText(defaultUnit);
		    Thread.sleep(1000);
		    testcase.log(Status.INFO, "Reverted back to default Unit Type: " + defaultUnit);
		    System.out.println("Reverted Unit Type to: " + defaultUnit);

		    // STEP 4: Store the default unit for use in Numeric_X and Numeric_Y
		    selectedUnitType = defaultUnit;
		    storeFieldValue(filedname, defaultUnit);

		    break;
		}


		case "Qty":

			WebElement elementqty = driver.findElement(
					By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='Quantity']//following::input[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementqty);
			elementqty.clear();
			elementqty.sendKeys("2");

			getproduct_details("Quantity", "2");
			storeFieldValue("Quantity", "2");
			testcase.log(Status.INFO, "Entered the quantity: 2");

			break;

//		case "Blinds_Fabrics_Materials":
//		case "Soft_Furnishings_Materials":
//		case "Awnings_Materials":
//		case "Shutter_Materials":
//		case "Blinds_Slat_Materials":
//
//			testcase.log(Status.INFO, "Select the fabric field: " + filedname);
//			List<WebElement> fabricFields = driver.findElements(By.xpath("//*[normalize-space(text())='" + filedname
//					+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span"));
//
//			for (WebElement fieldBlock : fabricFields) {
//				js.executeScript("arguments[0].scrollIntoView(true);", fieldBlock);
//				Thread.sleep(2000);
//				fieldBlock.click();
//				Thread.sleep(2000);
//				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));
//				testcase.log(Status.INFO, "Select the fabric option ");
//
//				String selectedFabric = Order_page_pageobject.selectedoptionname.getText();
//
//				try {
//					wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1)).click();
//
//					testcase.log(Status.INFO, "Select the first fabric option ");
//				} catch (Exception e) {
//					wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption2)).click();
//					testcase.log(Status.INFO, "Select the second fabric option ");
//				}
//				Thread.sleep(3000);
//
//			}
//
//			WebElement fabricvalueselement = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
//					+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span/input[1]"));
//
//			String fabricvalues = fabricvalueselement.getAttribute("value");
//
//			storeFieldValue(filedname, fabricvalues);
//
//			WebElement coloreleement = driver.findElement(By.xpath(
//					"//*[@id='sampleModal']//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid/div/span"));
//			js.executeScript("arguments[0].scrollIntoView(true);", coloreleement);
//			Thread.sleep(2000);
//			coloreleement.click();
//
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));
//			String selectedcolour = Order_page_pageobject.selectedoptionname.getText();
//
//			try {
//				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1)).click();
//			} catch (Exception e) {
//				Thread.sleep(2000);
//				Order_page_pageobject.selectoption1.click();
//			}
//
//			WebElement colorfieldeleement = driver.findElement(By.xpath(
//					"//*[@id='sampleModal']//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid/div/span/input[1]"));
//
//			String colorvalues = colorfieldeleement.getAttribute("value");
//			storeFieldValue("Color", colorvalues);
//
//			break;

//		case "Supplier":
//		case "Pricing_Group":
//
//			if (type.equals("Supplier")) {
//				testcase.log(Status.INFO,
//						"Select the supplier field: <span style='color:Orange;'>" + filedname + "</span></b>>");
//				WebElement elementsupplier = driver
//						.findElement(By.xpath("//*[@id='sampleModal']//*[normalize-space(text())='" + filedname
//								+ "']//following::select[1]"));
//				Select supplierSelect = new Select(elementsupplier);
//				supplierSelect.selectByIndex(1);
//				String selectedSupplier = supplierSelect.getFirstSelectedOption().getText();
//				testcase.log(Status.INFO, "Selected Supplier: " + selectedSupplier);
//
//				supplierFieldNameString = filedname;
//				System.out.println("Supplier selected fiels-=-=-=-=: " + supplierFieldNameString);
//			} else if (type.equals("Pricing_Group")) {
//				WebElement elementpricegroup = driver
//						.findElement(By.xpath("//*[@id='sampleModal']//*[normalize-space(text())='" + filedname
//								+ "']//following::select[1]"));
//				Select pricegroupSelect = new Select(elementpricegroup);
//				pricegroupSelect.selectByIndex(1);
//				Thread.sleep(2000);
//				String selectedPricegroup = pricegroupSelect.getFirstSelectedOption().getText();
//				testcase.log(Status.INFO, "Selected Pricing Group: " + selectedPricegroup);
//
//			}
//
//			break;

		case "List":
			

			if (supplierFieldNameString != null) {
				System.out.println("Handling List field: " + filedname + " | Supplier: " + supplierFieldNameString);
				WebElement elementsupplier = driver
						.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='"
								+ supplierFieldNameString + "']//following::select[1]"));
				Select supplierSelect = new Select(elementsupplier);
				supplierSelect.selectByIndex(0);

				Thread.sleep(2000);
			}

			testcase.log(Status.INFO,
					"Select the list field: <span style='color:Orange;'>" + filedname + "</span></b>>");

			String fieldId = "";
			String defaultfieldoptionId = "";
			String fieldType = "";

			String safeFieldName = filedname.replace("'", "''"); // escape single quotes

			ResultSet rs = statement(context).executeQuery("SELECT fi_fieldId, fi_defaultOption, fi_selection " + // ✅
																													// space
																													// at
																													// end
					"FROM bm_fields " + "WHERE fi_productId = " + productId + " " + "AND fi_fieldName = '"
					+ safeFieldName + "' " + "AND fi_fabricorcolor = 0 " + "AND fi_showFieldOnJob = 1 "
					+ "AND fi_isMainField = 0 " + "AND fi_status = 0 " + "AND fi_fieldType = 3");

			while (rs.next()) {
				fieldId = rs.getString("fi_fieldId"); // e.g. 6511, 6512, 6513
				defaultfieldoptionId = rs.getString("fi_defaultOption");
				fieldType = rs.getString("fi_selection");
			}
			System.out.println("Field Type from DB =>" + fieldType + " | fieldId=" + fieldId + " | defaultOptionId="
					+ defaultfieldoptionId + " | fieldName=" + filedname);
//			System.out.println("Field IDs => " + fieldId);

			// ✅ stop if no fieldId found
			if (fieldId == null || fieldId.trim().isEmpty()) {
				System.out.println("❌ No fieldId found for fieldName=" + filedname + " productId=" + productId);
				return; // or throw exception
			}

			List<String> optionIds = new ArrayList<>();

			String sqlOption = "SELECT fol_optionId " + "FROM bm_fieldOptionLink " + "WHERE fol_fieldId = " + fieldId
					+ " " + "AND fol_productId = " + productId + " " + "AND fol_status = 0 " + "ORDER BY fol_seq ASC";

			ResultSet rsOpt = statement(context).executeQuery(sqlOption);

			while (rsOpt.next()) {
				optionIds.add(rsOpt.getString("fol_optionId"));
			}

//			System.out.println("Option IDs => " + optionIds);

			// get option names for the option ids

			List<String> optionNames = new ArrayList<>();
			Map<String, String> optionNameToPriceMap = new HashMap<>();
			for (String optionId : optionIds) {

				String sqlOption2 = "SELECT op_customisedformdata " + "FROM bm_option " + "WHERE op_optionId = "
						+ optionId;

				ResultSet rsOptName = statement(context).executeQuery(sqlOption2);

				if (rsOptName.next()) {
					String jsonString = rsOptName.getString("op_customisedformdata");

					if (jsonString != null && !jsonString.trim().isEmpty()) {
						try {
							JSONObject obj = new JSONObject(jsonString);

							// ✅ Your option name is stored under key "94"
							String name = obj.optString("94", "").trim();

							// fallback if empty
							if (name.isEmpty()) {
								name = "OPTION_" + optionId;
							}

							optionNames.add(name);

							// read ct_id from Orderitemprice.properties and calculate the JSON price key
							// ct_id=1→105, 2→107, 3→109, 4→111, 5→113  (formula: 103 + ct_id*2)
							try {
								Properties ctProps = new Properties();
								ctProps.load(new FileInputStream("src\\main\\resources\\Price_calcualtion\\Orderitemprice.properties"));
								int ctId = Integer.parseInt(ctProps.getProperty("ct_id", "1").trim());
								int priceKeyInt = 103 + (ctId * 2);
								String priceKey = String.valueOf(priceKeyInt);
								String price = obj.optString(priceKey, "").trim();
//								System.out.println("ct_id=" + ctId + " → using JSON key '" + priceKey + "' → price=" + price);
								if (!price.isEmpty()) {
									optionNameToPriceMap.put(name, price);
								}
							} catch (Exception e) {
								System.out.println("Failed to read ct_id or extract price: " + e.getMessage());
							}
						} catch (Exception e) {
							System.out
									.println("❌ JSON parse failed for optionId=" + optionId + " => " + e.getMessage());
							optionNames.add("OPTION_" + optionId);
						}
					} else {
						optionNames.add("OPTION_" + optionId);
					}
				} else {
					optionNames.add("OPTION_" + optionId);
				}
			}

			System.out.println("Option Names => " + optionNames);
			String defaultOptionName = "";

			// check default option is selected in the list or not
			if (defaultfieldoptionId != null && !defaultfieldoptionId.trim().isEmpty()) {

				String sqlDefaultOption = "SELECT op_customisedformdata " + "FROM bm_option " + "WHERE op_optionId = "
						+ defaultfieldoptionId;

				ResultSet rsDefaultOpt = statement(context).executeQuery(sqlDefaultOption);

				if (rsDefaultOpt.next()) {
					String jsonString = rsDefaultOpt.getString("op_customisedformdata");

					if (jsonString != null && !jsonString.trim().isEmpty()) {
						try {
							JSONObject obj = new JSONObject(jsonString);
							defaultOptionName = obj.optString("94", "").trim();

							if (optionNames.contains(defaultOptionName)) {
								testcase.log(Status.PASS, "Default option '" + defaultOptionName
										+ "' is present in the list for field '" + filedname + "'.");
								System.out.println("✅ Default option '" + defaultOptionName
										+ "' is in the list for field '" + filedname + "'.");

								WebElement defaultselectedoption = driver
										.findElement(By.xpath("//*[normalize-space(text())='" + filedname
												+ "']//following::div[1]/div[1]/div/app-combrogrid/div/input[1]"));

								String defualtoptionvalues = defaultselectedoption.getAttribute("value");

								if (defualtoptionvalues.equals(defaultOptionName)) {
									testcase.log(Status.PASS, "Default option '" + defaultOptionName
											+ "' is selected by default for field '" + filedname + "'.");
									System.out.println("✅ Default option '" + defaultOptionName
											+ "' is selected by default for field '" + filedname + "'.");
								} else {
									testcase.log(Status.FAIL, "Default option '" + defaultOptionName
											+ "' is NOT selected by default for field '" + filedname + "'.");
									System.out.println("❌ Default option '" + defaultOptionName
											+ "' is NOT selected by default for field '" + filedname + "'.");
								}

							} else {
								testcase.log(Status.FAIL, "Default option '" + defaultOptionName
										+ "' is NOT present in the list for field '" + filedname + "'.");
								System.out.println("❌ Default option '" + defaultOptionName
										+ "' is NOT in the list for field '" + filedname + "'.");
							}

						} catch (Exception e) {
							System.out.println("❌ JSON parse failed for default optionId=" + defaultfieldoptionId
									+ " => " + e.getMessage());
							testcase.log(Status.WARNING,
									"Could not parse default option name for field '" + filedname + "'.");
						}
					} else {
						testcase.log(Status.WARNING, "No customised form data for default option ID="
								+ defaultfieldoptionId + " for field '" + filedname + "'.");
					}
				} else {
					testcase.log(Status.WARNING, "No record found for default option ID=" + defaultfieldoptionId
							+ " for field '" + filedname + "'.");
				}

			} else {
				testcase.log(Status.INFO, "No default option specified for field '" + filedname + "'.");
				System.out.println("ℹ No default option specified for field '" + filedname + "'.");
			}

			List<WebElement> allColourFields = driver.findElements(By.xpath("//*[normalize-space(text())='" + filedname
					+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span"));

			int colourfieldsize = allColourFields.size();
			System.out.println("Total number of fields found for '" + filedname + "': " + colourfieldsize);

//			String fieldnameoption = filedname; // e.g. "Components Bottom Bar"
			for (WebElement fieldBlock : allColourFields) {
				js.executeScript("arguments[0].scrollIntoView(true);", fieldBlock);
				Thread.sleep(3000);
				fieldBlock.click();
				Thread.sleep(4000);

				System.out
						.println("Clicked on the field block for '" + filedname + "'. Waiting for options to load...");
//			List<String> fieldIds = new ArrayList<>();

				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));
				testcase.log(Status.INFO, "Select the list option -- " + filedname);

				List<WebElement> optionNamelist = driver.findElements(By.xpath(
						"//table[@class='datagrid-btable' and not(ancestor::div[contains(@style,'display: none')])]//tr/td[@field='optionname']/div/span"));

				List<String> optionNamelistText = new ArrayList<>();
				for (WebElement option : optionNamelist) {
					optionNamelistText.add(option.getText().replaceAll("\\s+", " ").trim());
//				    System.out.println(option.getText().trim()+"-----option name in the list");
				}

				// verify the option names in the list with the option names fetched from
				// database
				// database
				int optionlist = optionNames.size();
				System.out.println("option lists size : " + optionlist);

				// FIX: Compare by EXISTENCE not by POSITION
				// because the default selected option moves to the TOP of the UI list
				for (int i = 0; i < optionlist; i++) {
				    String expectedOption = optionNames.get(i).replaceAll("\\s+", " ").trim();

				    if (optionNamelistText.contains(expectedOption)) {
				        testcase.log(Status.PASS, "Option name found in list. Expected: '" + expectedOption + "' ✅");
				        System.out.println("Option name match. Expected: '" + expectedOption + "', Found in UI list");
				    } else {
				        testcase.log(Status.FAIL, "Option name NOT found in list. Expected: '" + expectedOption + "' ❌");
				        System.err.println("Option name mismatch. Expected: '" + expectedOption + "' NOT found in UI options: " + optionNamelistText);
				    }
				}

				// Also verify UI has no EXTRA options not in DB list
				for (String uiOption : optionNamelistText) {
				    if (!optionNames.stream().map(o -> o.replaceAll("\\s+", " ").trim()).collect(Collectors.toList()).contains(uiOption)) {
				        testcase.log(Status.FAIL, "Extra option found in UI not in DB: '" + uiOption + "' ❌");
				        System.err.println("Extra option in UI not in DB: '" + uiOption + "'");
				    }
				}

//				List<WebElement> okBtn = driver
//						.findElements(By.xpath("//div[@class='fullPanel']//button[text()='Ok']"));
				List<String> selectedNames = new ArrayList<>();

				switch (fieldType) {

				case "1": // MULTI SELECT
					testcase.log(Status.INFO,
							"Field allows <b>Multiple selection</b>. Selecting multiple options for field: "
									+ filedname);

					WebElement multiRow = Order_page_pageobject.selectoption1;
					String multiClasses = multiRow.getAttribute("class");

					try {
						if (multiClasses.contains("datagrid-row-selected")
								|| multiClasses.contains("datagrid-row-checked")) {

							Thread.sleep(1000);
							Order_page_pageobject.selectoption2.click();
							testcase.log(Status.INFO, "Selected second option");

							String opt1 = Order_page_pageobject.selectedoptionname.getText();
							String opt2 = Order_page_pageobject.selectedoptionname2.getText();

							selectedNames.add(opt1);
							selectedNames.add(opt2);

						} else {
							Thread.sleep(1000);
							Order_page_pageobject.selectoption1.click();

							String opt1 = Order_page_pageobject.selectedoptionname.getText();
							selectedNames.add(opt1);
						}

						wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.MulitiselctOk))
								.click();

						testcase.log(Status.INFO, "Selected multi options " + selectedNames + " in " + filedname);

					} catch (Exception e) {
						wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.optioncancel)).click();
					}
					break;

				case "0": // SINGLE SELECT
					testcase.log(Status.INFO,
							"Field allows <b>single selection</b>. Selecting single option for field: " + filedname);

					WebElement singleRow = Order_page_pageobject.selectoption1;
					String singleClasses = singleRow.getAttribute("class");

					try {
						if (singleClasses.contains("datagrid-row-selected")
								|| singleClasses.contains("datagrid-row-checked")) {

							Thread.sleep(1000);
							Order_page_pageobject.selectoption2.click();

							String opt2 = Order_page_pageobject.selectedoptionname2.getText();
							selectedNames.add(opt2);

						} else {
							wait.until(ExpectedConditions.visibilityOf(singleRow)).click();

							String opt1 = Order_page_pageobject.selectedoptionname.getText();
							selectedNames.add(opt1);
						}

						testcase.log(Status.INFO, "Selected single option " + selectedNames + " in " + filedname);

					} catch (Exception e) {
						Thread.sleep(2000);
						wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.optioncancel)).click();
					}
					break;

				default:
					testcase.log(Status.FAIL, "Unsupported field type: " + fieldType + " for " + filedname);
					System.out.println("Unsupported field type: " + fieldType);
				}

				testcase.log(Status.INFO, "Selected  options for the field: " + filedname);

//				System.out.println("Selected multiple options handled" + selectedNamesmulti);

				WebElement optionvalueselement = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
						+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span/input[1]"));

				String optionvalues = optionvalueselement.getAttribute("value"); // e.g. "White Components Bottom Bar,
																					// Skirting Cut Out"

				System.out.println("Field option values: " + optionvalues);
				// --- normalize the field text once ---
				String fieldNorm = normalize(optionvalues);

				System.out.println("Normalized field text: '" + fieldNorm + "'");

				// If you only have a single selected name as String, wrap it:
				// List<String> selectedNamesmulti =
				// Collections.singletonList(singleSelectedName);

				boolean allFound = true;
				for (String selected : selectedNames) {
					String selNorm = normalize(selected);

					if (!fieldNorm.contains(selNorm)) {
						allFound = false;
						System.out.println("MISSING in field: '" + selNorm + "'");
						testcase.log(Status.FAIL, "Selected option NOT visible in the field. Missing: '" + selNorm
								+ "' | Field text: '" + optionvalues + "' | " + filedname);
					} else {
						System.out.println("FOUND in field : '" + selNorm + "'");
						testcase.log(Status.INFO, "Selected option visible in the field: '" + selNorm
								+ "' | Field text: '" + optionvalues + "' | " + filedname);
					}
					String joinedSelected = String.join(", ", selectedNames);
					storeFieldValue(filedname, joinedSelected);
				}
				
				// write option name and price to Option_price.properties
				try {
					File optionPriceFile = new File("src\\main\\resources\\SQL_Tables\\Option_price.properties");
					Properties optionPriceProps = new Properties();
					if (optionPriceFile.exists()) {
						optionPriceProps.load(new FileInputStream(optionPriceFile));
					}
					for (Map.Entry<String, String> entry : optionNameToPriceMap.entrySet()) {
						String key = entry.getKey().trim().replace(" ", "_");
						String price = entry.getValue();
						optionPriceProps.setProperty(key, price);
						testcase.log(Status.INFO, "Stored option price: " + key + " = " + price);
						System.out.println("Option price stored: " + key + " = " + price);
					}
					optionPriceProps.store(new FileOutputStream(optionPriceFile), "Option name to price mapping");
				} catch (Exception e) {
					System.out.println("Failed to write Option_price.properties: " + e.getMessage());
				}

				if (allFound) {
					testcase.log(Status.PASS, "All selected options are visible in the field: " + selectedNames
							+ " | Field text: '" + optionvalues + "' | " + filedname);
					System.out.println("All selected options visible in the field: " + optionvalues);
				}

			}

			Thread.sleep(2000);

			break;

		case "Lining_Type":

			WebElement elementlining = driver.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='"
					+ filedname + "']//following::div[1]/div[1]/div/app-combrogrid/div/span"));

			try {
				elementlining.click();
			} catch (Exception e) {
				Thread.sleep(2000);
				js.executeScript("arguments[0].click();", elementlining);

			}

			Thread.sleep(2000);

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));

			String Selectedoption1 = Order_page_pageobject.selectedoptionname.getText();

			testcase.log(Status.INFO, "First Lining option selected: " + Selectedoption1);

			storeFieldValue(filedname, Selectedoption1);

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1)).click();
			Thread.sleep(2000);
			testcase.log(Status.INFO, "Select the lining type option ");

			break;

		case "Numeric_X": {

		    WebElement elementnumericx = driver.findElement(By.xpath(
		        "(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::input[1]"));

		    // Alpha validation
		    elementnumericx.sendKeys("sasa");
		    if (elementnumericx.getAttribute("value").isEmpty()) {
		        testcase.log(Status.PASS, "Alphabets not allowed in Width field");
		    } else {
		        testcase.log(Status.FAIL, "Alphabets allowed in Width field");
		        elementnumericx.clear();
		    }

		    // Determine value based on unit type
		    String unitForX = selectedUnitType.toLowerCase().trim();
		    String widthValue = "";

		    switch (unitForX) {
		        case "inches":
		            widthValue = "36"; // 2-digit
		            elementnumericx.sendKeys(widthValue);
		            testcase.log(Status.INFO, "Entered Width (inches): " + widthValue);

		            // Select fraction dropdown (the select next to width input for inches)
		            try {
		                WebElement fractionSelectEl = driver.findElement(By.xpath(
		                    "(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
		                Select fractionSel = new Select(fractionSelectEl);
		                List<WebElement> opts = fractionSel.getOptions();
		                String chosenFraction = "";
		                for (WebElement opt : opts) {
		                    String txt = opt.getText().trim();
		                    if (!txt.isEmpty() && !txt.equals("0") && !txt.equals("-")) {
		                        fractionSel.selectByVisibleText(txt);
		                        chosenFraction = txt;
		                        break;
		                    }
		                }
		                testcase.log(Status.INFO, "Selected fraction: " + chosenFraction);
		                widthValue = String.valueOf(fractionToDecimal(widthValue + " " + chosenFraction));
		            } catch (Exception fe) {
		                testcase.log(Status.INFO, "No fraction dropdown found for Width");
		            }
		            break;

		        case "mm":
		            widthValue = "1000"; // 4-digit
		            elementnumericx.sendKeys(widthValue);
		            testcase.log(Status.INFO, "Entered Width (mm): " + widthValue);
		            break;

		        case "cm":
		            widthValue = "100"; // 3-digit
		            elementnumericx.sendKeys(widthValue);
		            testcase.log(Status.INFO, "Entered Width (cm): " + widthValue);
		            break;

		        case "m":
		            widthValue = "3"; // 1-digit
		            elementnumericx.sendKeys(widthValue);
		            testcase.log(Status.INFO, "Entered Width (m): " + widthValue);
		            break;

		        default:
		            widthValue = "1000"; // fallback
		            elementnumericx.sendKeys(widthValue);
		            testcase.log(Status.WARNING, "Unknown unit '" + selectedUnitType + "', using fallback: " + widthValue);
		            break;
		    }

		    getproduct_details("Width", widthValue);
		    storeFieldValue(filedname, widthValue);
		    break;
		}


		case "Numeric_Y": {

		    WebElement elementnumericy = driver.findElement(By.xpath(
		        "(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::input[1]"));

		    // Alpha validation
		    elementnumericy.sendKeys("sasa");
		    if (elementnumericy.getAttribute("value").isEmpty()) {
		        testcase.log(Status.PASS, "Alphabets not allowed in Drop field");
		    } else {
		        testcase.log(Status.FAIL, "Alphabets allowed in Drop field");
		        elementnumericy.clear();
		    }

		    // Determine value based on unit type
		    String unitForY = selectedUnitType.toLowerCase().trim();
		    String dropValue = "";

		    switch (unitForY) {
		        case "inches":
		            dropValue = "48"; // 2-digit (different from width)
		            elementnumericy.sendKeys(dropValue);
		            testcase.log(Status.INFO, "Entered Drop (inches): " + dropValue);
		            
		            // Select fraction dropdown
		            try {
		                WebElement fractionSelectEl = driver.findElement(By.xpath(
		                    "(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
		                Select fractionSel = new Select(fractionSelectEl);
		                List<WebElement> opts = fractionSel.getOptions();
		                String chosenFraction = "";
		                for (WebElement opt : opts) {
		                    String txt = opt.getText().trim();
		                    if (!txt.isEmpty() && !txt.equals("0") && !txt.equals("-")) {
		                        fractionSel.selectByVisibleText(txt);
		                        chosenFraction = txt;
		                        break;
		                    }
		                }
		                testcase.log(Status.INFO, "Selected fraction: " + chosenFraction);
		                dropValue = String.valueOf(fractionToDecimal(dropValue + " " + chosenFraction));
		            } catch (Exception fe) {
		                testcase.log(Status.INFO, "No fraction dropdown found for Drop");
		            }
		            break;

		        case "mm":
		            dropValue = "2000"; // 4-digit
		            elementnumericy.sendKeys(dropValue);
		            testcase.log(Status.INFO, "Entered Drop (mm): " + dropValue);
		            break;

		        case "cm":
		            dropValue = "200"; // 3-digit
		            elementnumericy.sendKeys(dropValue);
		            testcase.log(Status.INFO, "Entered Drop (cm): " + dropValue);
		            break;

		        case "m":
		            dropValue = "2"; // 1-digit
		            elementnumericy.sendKeys(dropValue);
		            testcase.log(Status.INFO, "Entered Drop (m): " + dropValue);
		            break;

		        default:
		            dropValue = "2000"; // fallback
		            elementnumericy.sendKeys(dropValue);
		            testcase.log(Status.WARNING, "Unknown unit '" + selectedUnitType + "', using fallback: " + dropValue);
		            break;
		    }

		    getproduct_details("drop", dropValue);
		    storeFieldValue(filedname, dropValue);
		    break;
		}


		case "Numeric":

			try {
			

				WebElement elementnumeric = driver.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(.)='"
						+ filedname
						+ "'] /following::input[   @tabindex='0'   and not(contains(@style,'pointer-events: none')) ][1]"));

				elementnumeric.click();
				elementnumeric.clear();
				elementnumeric.sendKeys("123");
			} catch (Exception e) {
				WebElement elementnumeric = driver.findElement(By.xpath(
						"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
				elementnumeric.click();
				elementnumeric.clear();
				elementnumeric.sendKeys("123");
			}
			storeFieldValue(filedname, "123");

			break;

		case "Text":
			WebElement elementtext = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::textarea[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementtext);
			elementtext.clear();
			elementtext.sendKeys("Testing text");

			storeFieldValue(filedname, "Testing text");
			break;

		case "Location_Text":

			WebElement elementlocationtext = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementlocationtext);
			elementlocationtext.clear();
			elementlocationtext.sendKeys("Location text");
			storeFieldValue(filedname, "Location text");

			break;

		default:
			System.out.println("⚠ Unknown Type → Just click");
			Thread.sleep(2000);
		}

		flushFieldValuesToFile();
		flushproductValuesToFile();

	}

	public static void handleField(String filedname, String type) throws SQLException, Exception {

//	    String tag = element.getTagName();
		PageFactory.initElements(driver, Order_page_pageobject.class);
		switch (type) {

//		case "Unit_Type":
//
//			WebElement elementunittype = driver
//					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
//			Select unittypeSelect = new Select(elementunittype);
//			unittypeSelect.selectByVisibleText(" mm "); // Select second option for testing
//			String selectedUnit = unittypeSelect.getFirstSelectedOption().getText();
//			testcase.log(Status.INFO, "Selected Unit Type: " + selectedUnit);
//			storeFieldValue(filedname, selectedUnit);
//
//			break;

		case "Qty":

			WebElement elementqty = driver.findElement(
					By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='Quantity']//following::input[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementqty);
			elementqty.clear();
			elementqty.sendKeys("2");

			storeFieldValue("Quantity", "2");
			testcase.log(Status.INFO, "Entered the quantity: 2");

			break;

//		case "Blinds_Fabrics_Materials":
//		case "Soft_Furnishings_Materials":
//		case "Awnings_Materials":
//		case "Shutter_Materials":
//		case "Blinds_Slat_Materials":
//
//			testcase.log(Status.INFO, "Select the fabric field: " + filedname);
//			List<WebElement> fabricFields = driver.findElements(By.xpath("//*[normalize-space(text())='" + filedname
//					+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span"));
//
//			for (WebElement fieldBlock : fabricFields) {
//				js.executeScript("arguments[0].scrollIntoView(true);", fieldBlock);
//				Thread.sleep(2000);
//				fieldBlock.click();
//				Thread.sleep(2000);
//				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));
//				testcase.log(Status.INFO, "Select the fabric option ");
//
//				String selectedFabric = Order_page_pageobject.selectedoptionname.getText();
//
//				try {
//					wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1)).click();
//
//					testcase.log(Status.INFO, "Select the first fabric option ");
//				} catch (Exception e) {
//					wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption2)).click();
//					testcase.log(Status.INFO, "Select the second fabric option ");
//				}
//				Thread.sleep(3000);
//
//			}
//
//			WebElement fabricvalueselement = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
//					+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span/input[1]"));
//
//			String fabricvalues = fabricvalueselement.getAttribute("value");
//
//			storeFieldValue(filedname, fabricvalues);
//
//			WebElement coloreleement = driver.findElement(By.xpath(
//					"//*[@id='sampleModal']//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid/div/span"));
//			js.executeScript("arguments[0].scrollIntoView(true);", coloreleement);
//			Thread.sleep(2000);
//			coloreleement.click();
//
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));
//			String selectedcolour = Order_page_pageobject.selectedoptionname.getText();
//
//			try {
//				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1)).click();
//			} catch (Exception e) {
//				Thread.sleep(2000);
//				Order_page_pageobject.selectoption1.click();
//			}
//
//			WebElement colorfieldeleement = driver.findElement(By.xpath(
//					"//*[@id='sampleModal']//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid/div/span/input[1]"));
//
//			String colorvalues = colorfieldeleement.getAttribute("value");
//			storeFieldValue("Color", colorvalues);
//
//			break;

		case "Supplier":

			WebElement elementsupplier = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
			Select supplierSelect = new Select(elementsupplier);
			supplierSelect.selectByIndex(1);
			String selectedSupplier = supplierSelect.getFirstSelectedOption().getText();
			testcase.log(Status.INFO, "Selected Supplier: " + selectedSupplier);

			break;

		case "Pricing_Group":

			WebElement elementpricegroup = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
			Select pricegroupSelect = new Select(elementpricegroup);
			pricegroupSelect.selectByIndex(1);
			Thread.sleep(2000);
			String selectedPricegroup = pricegroupSelect.getFirstSelectedOption().getText();
			testcase.log(Status.INFO, "Selected Pricing Group: " + selectedPricegroup);

			break;

		case "List":

			List<WebElement> allColourFields = driver.findElements(By.xpath("//*[normalize-space(text())='" + filedname
					+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span"));

			String fieldnameoption = filedname; // e.g. "Components Bottom Bar"
			for (WebElement fieldBlock : allColourFields) {
				js.executeScript("arguments[0].scrollIntoView(true);", fieldBlock);
				Thread.sleep(3000);
				fieldBlock.click();
				Thread.sleep(2000);

				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));
				testcase.log(Status.INFO, "Select the list option -- " + filedname);

				List<WebElement> okBtn = driver
						.findElements(By.xpath("//div[@class='fullPanel']//button[text()='Ok']"));
				List<String> selectedNamesmulti = new ArrayList<>();

				if (okBtn.size() > 0) {

					WebElement row = Order_page_pageobject.selectoption1;
					String classes = row.getAttribute("class");
					if (classes.contains("datagrid-row-selected") || classes.contains("datagrid-row-checked")) {
						System.out.println("Option already selected");

						try {

							Thread.sleep(1000);
							Order_page_pageobject.selectoption2.click();
							testcase.log(Status.INFO, "Select the second option ");

							String Selectedoption1 = Order_page_pageobject.selectedoptionname.getText();
							String Selectedoption2 = Order_page_pageobject.selectedoptionname2.getText();

							System.out.println(Selectedoption1 + "  first selected option");
							System.out.println(Selectedoption2 + "  second selected option");

							selectedNamesmulti.add(Selectedoption1);
							selectedNamesmulti.add(Selectedoption2);

						} catch (Exception e) {
							wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.optioncancel)).click();

						}
					} else {
						Thread.sleep(1000);

						try {
							Thread.sleep(1000);
							Order_page_pageobject.selectoption1.click();
						} catch (Exception e) {

						}

						String Selectedoption1 = Order_page_pageobject.selectedoptionname.getText();
						System.out.println(Selectedoption1 + "  first selected option");
						selectedNamesmulti.add(Selectedoption1);

					}

					wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.MulitiselctOk));
					wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.MulitiselctOk)).click();
					testcase.log(Status.INFO, "Select the mutli option-- " + selectedNamesmulti + " in " + filedname);

				} else {

					wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));

					WebElement row = Order_page_pageobject.selectoption1;
					String classes = row.getAttribute("class");
					if (classes.contains("datagrid-row-selected") || classes.contains("datagrid-row-checked")) {
						System.out.println("Option already selected");

						try {

							Thread.sleep(1000);
							Order_page_pageobject.selectoption2.click();
							testcase.log(Status.INFO, "Select the second option ");

							String Selectedoption2 = Order_page_pageobject.selectedoptionname2.getText();

							System.out.println(Selectedoption2 + "  second selected option single selection");
							selectedNamesmulti.add(Selectedoption2);
						} catch (Exception e) {
							wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.optioncancel)).click();

						}

					} else {
//						 System.out.println("Option not selected"); 

						String Selectedoption1 = Order_page_pageobject.selectedoptionname.getText();
//						 System.out.println(Selectedoption1+"  first selected option single selection");
						testcase.log(Status.INFO, "First option selected: " + Selectedoption1);

						selectedNamesmulti.add(Selectedoption1);
						wait.until(ExpectedConditions.visibilityOf(row)).click();
					}
					testcase.log(Status.INFO, "Select the single  option-- " + selectedNamesmulti + " in " + filedname);

				}

				testcase.log(Status.INFO, "Selected  options for the field: " + filedname);

				System.out.println("Selected multiple options handled" + selectedNamesmulti);

				WebElement optionvalueselement = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
						+ "']//following::div[1]/div[1]/div/app-combrogrid/div/span/input[1]"));

				String optionvalues = optionvalueselement.getAttribute("value"); // e.g. "White Components Bottom Bar,
																					// Skirting Cut Out"

				System.out.println("Field option values: " + optionvalues);
				// --- normalize the field text once ---
				String fieldNorm = normalize(optionvalues);

				System.out.println("Normalized field text: '" + fieldNorm + "'");

				// If you only have a single selected name as String, wrap it:
				// List<String> selectedNamesmulti =
				// Collections.singletonList(singleSelectedName);

				boolean allFound = true;
				for (String selected : selectedNamesmulti) {
					String selNorm = normalize(selected);

					if (!fieldNorm.contains(selNorm)) {
						allFound = false;
						System.out.println("MISSING in field: '" + selNorm + "'");
						testcase.log(Status.FAIL, "Selected option NOT visible in the field. Missing: '" + selNorm
								+ "' | Field text: '" + optionvalues + "' | " + filedname);
					} else {
						System.out.println("FOUND in field : '" + selNorm + "'");
						testcase.log(Status.INFO, "Selected option visible in the field: '" + selNorm
								+ "' | Field text: '" + optionvalues + "' | " + filedname);
					}
					String joinedSelected = String.join(", ", selectedNamesmulti);
					storeFieldValue(filedname, joinedSelected);
				}

				if (allFound) {
					testcase.log(Status.PASS, "All selected options are visible in the field: " + selectedNamesmulti
							+ " | Field text: '" + optionvalues + "' | " + filedname);
					System.out.println("All selected options visible in the field: " + optionvalues);
				}

			}

			Thread.sleep(2000);

			break;

		case "Lining_Type":

			WebElement elementlining = driver.findElement(By.xpath("(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='"
					+ filedname + "']//following::div[1]/div[1]/div/app-combrogrid/div/span"));

			try {
				elementlining.click();
			} catch (Exception e) {
				Thread.sleep(2000);
				js.executeScript("arguments[0].click();", elementlining);

			}

			Thread.sleep(2000);

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1));

			String Selectedoption1 = Order_page_pageobject.selectedoptionname.getText();

			testcase.log(Status.INFO, "First Lining option selected: " + Selectedoption1);

			storeFieldValue(filedname, Selectedoption1);

			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.selectoption1)).click();
			Thread.sleep(2000);
			testcase.log(Status.INFO, "Select the lining type option ");

			break;

		case "Numeric_X":

			try {
				WebElement elementnumericx = driver.findElement(By.xpath(
						"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
				elementnumericx.sendKeys("sasa");
				if (elementnumericx.getAttribute("value").isEmpty()) {
					testcase.log(Status.PASS, "alphapets not allowed in width field ");
					elementnumericx.sendKeys("1000");
				} else {
					testcase.log(Status.FAIL, "Alphapets& simples allowed in width field");
				}
			} catch (Exception e) {
				WebElement elementnumericx = driver.findElement(By.xpath(
						"//*[@id='ordergrid']//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
				elementnumericx.sendKeys("sasa");
				if (elementnumericx.getAttribute("value").isEmpty()) {
					testcase.log(Status.PASS, "alphapets not allowed in width field ");
					elementnumericx.sendKeys("1000");
				} else {
					testcase.log(Status.FAIL, "Alphapets& simples allowed in width field");
				}
			}

//			elementnumericx.sendKeys("sasa");
//			if (elementnumericx.getAttribute("value").isEmpty()) {
//				testcase.log(Status.PASS, "alphapets not allowed in width field ");
//				elementnumericx.sendKeys("1000");
//			} else {
//				testcase.log(Status.FAIL, "Alphapets& simples allowed in width field");
//			}
			storeFieldValue(filedname, "1000");
			break;

		case "Numeric_Y":

			WebElement elementnumericy = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::input[1]"));

			elementnumericy.sendKeys("sasa");
			if (elementnumericy.getAttribute("value").isEmpty()) {
				testcase.log(Status.PASS, "alphapets not allowed in width field ");
				elementnumericy.sendKeys("1000");
			} else {
				testcase.log(Status.FAIL, "Alphapets& simples allowed in width field");
			}
			storeFieldValue(filedname, "1000");
			break;

		case "Numeric":

			try {
				WebElement elementnumeric = driver.findElement(By.xpath(
						"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::input[1]"));

				elementnumeric.clear();
				elementnumeric.sendKeys("123");
			} catch (ElementNotInteractableException e) {
				// TODO: handle exception
			}
			storeFieldValue(filedname, "123");

			break;

		case "Text":
			WebElement elementtext = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::textarea[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementtext);
			elementtext.clear();
			elementtext.sendKeys("Testing text");

			storeFieldValue(filedname, "Testing text");
			break;

		case "Location_Text":

			WebElement elementlocationtext = driver.findElement(By.xpath(
					"(//*[@id='sampleModal1'])[2]//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementlocationtext);
			elementlocationtext.clear();
			elementlocationtext.sendKeys("Location text");
			storeFieldValue(filedname, "Location text");

			break;

		default:
			System.out.println("⚠ Unknown Type → Just click");
			Thread.sleep(2000);
		}

		flushFieldValuesToFile();
		flushproductValuesToFile();
	}
	
	public static double fractionToDecimal(String value) {
	    value = value.trim();
	    if (value.contains(" ")) {
	        String[] parts = value.split(" ");
	        double whole = Double.parseDouble(parts[0]);
	        String[] frac = parts[1].split("/");
	        return whole + (Double.parseDouble(frac[0]) / Double.parseDouble(frac[1]));
	    } else if (value.contains("/")) {
	        String[] frac = value.split("/");
	        return Double.parseDouble(frac[0]) / Double.parseDouble(frac[1]);
	    }
	    return Double.parseDouble(value);
	}
	
	
	
	
	
	
	

	private static final Properties fieldValues = new Properties();
	private static final String PROP_FILE_PATH = "src/main/resources/order_fields.properties";

	public static void storeFieldValue(String fieldLabel, String value) {
		if (fieldLabel == null)
			return;
		if (value == null)
			value = "";

		// Normalize key a bit (optional)
		String key = fieldLabel.trim().replace(" ", "_");
		fieldValues.setProperty(key, value.trim());
	}

	public static void flushFieldValuesToFile() {
		try (FileOutputStream fos = new FileOutputStream(PROP_FILE_PATH)) {
			fieldValues.store(fos, "Captured field values from order screen");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static final Properties productValues = new Properties();
	private static final String PROP_DETAILS_FILE_PATH = "src\\main\\resources\\SQL_Tables\\product_details.properties";

	public static void getproduct_details(String fieldLabel, String value) {
		if (fieldLabel == null)
			return;
		if (value == null)
			value = "";

		// Normalize key a bit (optional)
		String key = fieldLabel.trim().replace(" ", "_");
		productValues.setProperty(key, value.trim());
	}

	public static void flushproductValuesToFile() {
		try (FileOutputStream fos = new FileOutputStream(PROP_DETAILS_FILE_PATH)) {
			productValues.store(fos, "Get the product details");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static final org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(
			driver, Duration.ofSeconds(20));

	private static void waitForOverlaysToDisappear() {
		try {
			wait.until(org.openqa.selenium.support.ui.ExpectedConditions
					.invisibilityOfElementLocated(org.openqa.selenium.By.cssSelector(".cdk-overlay-backdrop")));
		} catch (Exception ignore) {
		}
		try {
			wait.until(org.openqa.selenium.support.ui.ExpectedConditions
					.invisibilityOfElementLocated(org.openqa.selenium.By.cssSelector("div.load")));
		} catch (Exception ignore) {
		}
	}

	private static void clickWithRetries(org.openqa.selenium.WebElement element) {
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(element));
		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		element.click();
		return;

	}

	private static void sendKeysWhenVisible(org.openqa.selenium.WebElement element, String text) {
		org.openqa.selenium.WebElement el = wait
				.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(element));
		el.clear();
		el.sendKeys(text);
	}

	private static String normalize(String s) {
		if (s == null)
			return "";
		return s.replace('\u00A0', ' ') // non-breaking spaces -> normal spaces
				.trim().replaceAll("\\s+", " "); // collapse multiple spaces
	}

	public static void captureModalFieldsToProperties(String outputFilePath) throws Exception {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		List<WebElement> labels = null;
		String modalId = "sampleModal"; // default modal ID, change if needed"
		WebElement modal = null;
		try {
			 modalId = "sampleModal"; // change if needed

			 modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(modalId)));

			// Pick only real field labels (your label has class edit_job_popup_label)
			 labels = modal
					.findElements(By.xpath(".//label[normalize-space(.)!='' and (@for='[object Object]')]"));
		} catch (Exception e) {
			 modalId = "sampleModal1"; // change if needed

			 modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='"+modalId+"'])[1]")));

			// Pick only real field labels (your label has class edit_job_popup_label)
			 labels = modal
					.findElements(By.xpath(".//label[normalize-space(.)!='' and (@for='[object Object]')]"));
		}
		
		
		
		
		
		
		
		
		

		Properties props = new Properties();
		System.out.println("Total labels found in modal: " + labels.size());

		for (WebElement label : labels) {

			String labelText = label.getText();
			if (labelText == null)
				continue;

			labelText = labelText.replace("*", "").trim();
			if (labelText.isEmpty())
				continue;

			// Property key
			String key = labelText.replace("/", " ").replaceAll("\\s+", " ").trim().replace(" ", "_");

//			System.out.println("Reading field: " + labelText + " -> key=" + key);

			try {
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", label);
			} catch (Exception ignore) {
			}

			// ✅ IMPORTANT: value is usually in the NEXT SIBLING DIV (right-side column)
			WebElement valueContainer = null;

			try {
				// Most common structure: <div>(label)</div><div>(control)</div>
				valueContainer = label.findElement(By.xpath("./parent::*[self::div]/following-sibling::div[1]"));
			} catch (Exception e1) {
				try {
					// If label is wrapped differently, go up one more level
					valueContainer = label.findElement(By.xpath("./ancestor::div[1]/following-sibling::div[1]"));
				} catch (Exception e2) {
					try {
						// Last fallback: nearest parent div that contains the label text, then next
						// sibling
						valueContainer = modal.findElement(By.xpath(".//label[normalize-space(.)='" + labelText
								+ "']/parent::div/following-sibling::div[1]"));
					} catch (Exception e3) {
						System.out.println("⚠ Could not locate value container for: " + labelText);
						continue;
					}
				}
			}

			String actualValue = "";

			try {
				// 1) ng-select selected value
				List<WebElement> ngValue = valueContainer.findElements(
						By.xpath(".//*[contains(@class,'ng-select')]//span[contains(@class,'ng-value-label')]"));
				if (!ngValue.isEmpty() && ngValue.get(0).isDisplayed()) {
					actualValue = ngValue.get(0).getText().trim();
				}

				// 2) <select> — may be a fraction dropdown for Numeric_X / Numeric_Y fields
				if (actualValue.isEmpty()) {
				    List<WebElement> selects = valueContainer.findElements(By.xpath(".//select"));
				    WebElement sel = null;
				    for (WebElement s : selects) {
				        if (s.isDisplayed() && s.isEnabled()) {
				            sel = s;
				            break;
				        }
				    }
				    if (sel != null) {
				        Select dd = new Select(sel);
				        String selVal = dd.getFirstSelectedOption().getText().trim();
				        if (selVal.equalsIgnoreCase("select"))
				            selVal = "";
				        if (!selVal.isEmpty() && selVal.contains("/")) {
				            // Fraction dropdown — also read the whole-number input in the same
				            // container and combine into decimal (e.g. "36" + "1/8" → 36.125)
				            String wholeNum = "";
				            List<WebElement> numInputs = valueContainer.findElements(
				                By.xpath(".//input[not(@type='hidden') and not(@type='checkbox')]"));
				            for (WebElement ni : numInputs) {
				                if (ni.isDisplayed()) {
				                    String v = ni.getAttribute("value");
				                    if (v != null && !v.trim().isEmpty()) {
				                        wholeNum = v.trim();
				                        break;
				                    }
				                }
				            }
				            actualValue = wholeNum.isEmpty() ? selVal
				                    : String.valueOf(fractionToDecimal(wholeNum + " " + selVal));
				        } else {
				            actualValue = selVal;
				        }
				    }
				}

				// 3) input (textbox-text / easyui / normal)
				if (actualValue.isEmpty()) {
					// Prefer visible text input first
					List<WebElement> inputs = valueContainer.findElements(By.xpath(".//input[not(@type='hidden')]"));

					WebElement inp = null;
					for (WebElement i : inputs) {
						if (i.isDisplayed()) {
							inp = i;
							break;
						}
					}

					if (inp != null) {
						String type = (inp.getAttribute("type") == null) ? "" : inp.getAttribute("type").toLowerCase();
						if (type.equals("checkbox")) {
							actualValue = String.valueOf(inp.isSelected());
						} else {
							String val = inp.getAttribute("value");
							actualValue = (val == null) ? "" : val.trim();
						}
					}
				}

				// ✅ EASYUI COMBO IMPORTANT:
				// Sometimes visible input is empty and value is in a hidden input
				// ".textbox-value"
				if (actualValue.isEmpty()) {
					List<WebElement> hiddenComboVal = valueContainer.findElements(By.xpath(
							".//input[contains(@class,'textbox-value') or contains(@class,'validatebox-text')][@type='hidden']"));
					if (!hiddenComboVal.isEmpty()) {
						String hv = hiddenComboVal.get(0).getAttribute("value");
						if (hv != null)
							actualValue = hv.trim();
					}
				}

				// 4) textarea
				if (actualValue.isEmpty()) {
					List<WebElement> textareas = valueContainer.findElements(By.xpath(".//textarea"));
					WebElement ta = null;
					for (WebElement t : textareas) {
						if (t.isDisplayed()) {
							ta = t;
							break;
						}
					}
					if (ta != null) {
						String val = ta.getAttribute("value");
						actualValue = (val != null && !val.trim().isEmpty()) ? val.trim() : ta.getText().trim();
					}
				}

				// 5) fallback visible text
				if (actualValue.isEmpty()) {
					String txt = valueContainer.getText();
					if (txt != null)
						actualValue = txt.trim();
				}

			} catch (Exception e) {
				System.out.println("⚠ Error reading '" + labelText + "': " + e.getMessage());
			}

			props.setProperty(key, actualValue);
//			System.out.println("✅ " + key + " = " + actualValue);
		}

		File outFile = new File(outputFilePath);
		if (outFile.getParentFile() != null)
			outFile.getParentFile().mkdirs();

		try (FileOutputStream fos = new FileOutputStream(outFile, false)) {
			props.store(fos, "Captured field values from modal: " + modalId);
		}

//		System.out.println("✅ Saved to: " + outFile.getAbsolutePath());
	}

	public static void verifyModalFieldsFromProperties(String expectedPropsPath) throws Exception {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		String modalId = "ordergrid"; // change if needed

		// Load expected properties
		Properties expectedProps = new Properties();
		try (FileInputStream fis = new FileInputStream(expectedPropsPath)) {
			expectedProps.load(fis);
		}

		System.out.println("Loaded expected fields from: " + expectedPropsPath);

		// Wait modal visible
		WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(modalId)));

		for (String key : expectedProps.stringPropertyNames()) {

			String expectedValue = expectedProps.getProperty(key, "").trim();

			// Convert key back to label text (Notes_Fabric -> Notes Fabric)
			String uiLabel = key.replace("_", " ").trim();

//			System.out.println("Checking field: " + uiLabel + " | Expected='" + expectedValue + "'");

			// Find the label
			List<WebElement> labels = modal.findElements(
					By.xpath(".//label[normalize-space(text())='" + uiLabel + "' and (@for='[object Object]')]"));

			if (labels.isEmpty()) {
				System.out.println("⚠ Label not found: " + uiLabel);
				if (testcase != null)
					testcase.log(Status.WARNING, "Label not found in UI: " + uiLabel);
				continue;
			}

			WebElement label = labels.get(0);

			try {
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", label);
			} catch (Exception ignore) {
			}

			// Find value container (RIGHT column)
			WebElement valueContainer;
			try {
				valueContainer = label.findElement(By.xpath("./parent::div/following-sibling::div[1]"));
			} catch (Exception e1) {
				try {
					valueContainer = label.findElement(By.xpath("./ancestor::div[1]/following-sibling::div[1]"));
				} catch (Exception e2) {
					System.out.println("⚠ Could not locate value container for: " + uiLabel);
					if (testcase != null)
						testcase.log(Status.WARNING, "Value container not found for: " + uiLabel);
					continue;
				}
			}

			String actualValue = "";

			try {
				// 1) ng-select selected value
				List<WebElement> ngValue = valueContainer.findElements(
						By.xpath(".//*[contains(@class,'ng-select')]//span[contains(@class,'ng-value-label')]"));
				if (!ngValue.isEmpty() && ngValue.get(0).isDisplayed()) {
					actualValue = ngValue.get(0).getText().trim();
				}

				// 2) <select> — may be a fraction dropdown for Numeric_X / Numeric_Y fields
				if (actualValue.isEmpty()) {
				    List<WebElement> selects = valueContainer.findElements(By.xpath(".//select"));
				    WebElement sel = null;
				    for (WebElement s : selects) {
				        if (s.isDisplayed() && s.isEnabled()) {
				            sel = s;
				            break;
				        }
				    }
				    if (sel != null) {
				        Select dd = new Select(sel);
				        String selVal = dd.getFirstSelectedOption().getText().trim();
				        if (selVal.equalsIgnoreCase("select"))
				            selVal = "";
				        if (!selVal.isEmpty() && selVal.contains("/")) {
				            // Fraction dropdown — also read the whole-number input in the same
				            // container and combine into decimal (e.g. "36" + "1/8" → 36.125)
				            String wholeNum = "";
				            List<WebElement> numInputs = valueContainer.findElements(
				                By.xpath(".//input[not(@type='hidden') and not(@type='checkbox')]"));
				            for (WebElement ni : numInputs) {
				                if (ni.isDisplayed()) {
				                    String v = ni.getAttribute("value");
				                    if (v != null && !v.trim().isEmpty()) {
				                        wholeNum = v.trim();
				                        break;
				                    }
				                }
				            }
				            actualValue = wholeNum.isEmpty() ? selVal
				                    : String.valueOf(fractionToDecimal(wholeNum + " " + selVal));
				        } else {
				            actualValue = selVal;
				        }
				    }
				}

				// 3) visible input
				if (actualValue.isEmpty()) {
					List<WebElement> inputs = valueContainer.findElements(By.xpath(".//input[not(@type='hidden')]"));

					WebElement inp = null;
					for (WebElement i : inputs) {
						if (i.isDisplayed()) {
							inp = i;
							break;
						}
					}

					if (inp != null) {
						String type = (inp.getAttribute("type") == null) ? "" : inp.getAttribute("type").toLowerCase();
						if (type.equals("checkbox")) {
							actualValue = String.valueOf(inp.isSelected());
						} else {
							String val = inp.getAttribute("value");
							actualValue = (val == null) ? "" : val.trim();
						}
					}
				}

				// 4) EASYUI combo hidden value (if visible input is blank)
				if (actualValue.isEmpty()) {
					List<WebElement> hiddenComboVal = valueContainer.findElements(By.xpath(
							".//input[@type='hidden' and (contains(@class,'textbox-value') or contains(@name,'ordertext'))]"));
					if (!hiddenComboVal.isEmpty()) {
						String hv = hiddenComboVal.get(0).getAttribute("value");
						if (hv != null)
							actualValue = hv.trim();
					}
				}

				// 5) textarea
				if (actualValue.isEmpty()) {
					List<WebElement> textareas = valueContainer.findElements(By.xpath(".//textarea"));
					WebElement ta = null;
					for (WebElement t : textareas) {
						if (t.isDisplayed()) {
							ta = t;
							break;
						}
					}
					if (ta != null) {
						String val = ta.getAttribute("value");
						actualValue = (val != null && !val.trim().isEmpty()) ? val.trim() : ta.getText().trim();
					}
				}

				// 6) final fallback text
				if (actualValue.isEmpty()) {
					String txt = valueContainer.getText();
					if (txt != null)
						actualValue = txt.trim();
				}

			} catch (Exception e) {
				System.out.println("⚠ Error reading value for '" + uiLabel + "': " + e.getMessage());
				if (testcase != null)
					testcase.log(Status.WARNING, "Error reading field: " + uiLabel + " => " + e.getMessage());
				continue;
			}

			// Normalize (optional but helps with spacing differences)
			String normExpected = (expectedValue == null) ? "" : expectedValue.replaceAll("\\s+", " ").trim();
			String normActual = (actualValue == null) ? "" : actualValue.replaceAll("\\s+", " ").trim();

			// If actual looks like a fractional inch value (e.g. "48 1/8" or "1/8"),
			// convert to decimal so it matches the stored decimal expected value (e.g. "48.125")
			if (normActual.matches("\\d+\\s+\\d+/\\d+") || normActual.matches("\\d+/\\d+")) {
			    try {
			        normActual = String.valueOf(fractionToDecimal(normActual));
			    } catch (Exception ignore) {}
			}
			String showExpected = normExpected.isEmpty() ? "<EMPTY>" : normExpected;
			String showActual = normActual.isEmpty() ? "<EMPTY>" : normActual;

			// Compare
			if (normActual.equals(normExpected)) {
//				System.out.println("✅ MATCH: " + uiLabel + " | Expected=" + showExpected + " | Actual=" + showActual);
				if (testcase != null)
					testcase.log(Status.PASS,
							"MATCH: " + uiLabel + " | Expected=" + showExpected + " | Actual=" + showActual);
			} else {
				System.out
						.println("❌ MISMATCH: " + uiLabel + " | Expected=" + showExpected + " | Actual=" + showActual);
				if (testcase != null)
					testcase.log(Status.FAIL,
							"MISMATCH: " + uiLabel + " | Expected=" + showExpected + " | Actual=" + showActual);
			}
		}
	}

	// order item copy

	public static void copyOrderItem() throws Exception {

		PageFactory.initElements(driver, Job_page_pageobject.class);
		Thread.sleep(4000);

		testcase = extents.createTest("Order Item single Copy and Hold").assignCategory("Order Module");
		List<WebElement> netpricelist = driver.findElements(By.xpath("//*[@col-id='netprice']"));
		double netpricesize = netpricelist.size();
		System.out.println("Net price size before copy: " + netpricesize);

		WebElement netpriceelement = driver
				.findElement(By.xpath("((//div[@col-id='netprice'])[" + netpricesize + "])//span/a"));
		String netprice1 = netpriceelement.getText().replaceAll("[^0-9.\\-]", "");
		System.out.println("Net price before copy: " + netprice1);
		double netpricebeforecopy1 = Double.parseDouble(netprice1);

		Job_page_pageobject.showmorebtn.click();
		Thread.sleep(2000);

		String Totalcostprice1 = Job_page_pageobject.Totalcostprice.getAttribute("value");
		double totalcostbeforecopy = Double.parseDouble(Totalcostprice1);

		String deleverycost1 = Job_page_pageobject.deliverycostbox.getAttribute("value");
		double deliverycostbeforecopy = Double.parseDouble(deleverycost1);
		String listnetprice1 = Job_page_pageobject.Listnetprice.getAttribute("value");
		double listnetpricebeforecopy = Double.parseDouble(listnetprice1);

		PageFactory.initElements(driver, Order_page_pageobject.class);

		List<WebElement> Products = driver.findElements(By.xpath("//*[@col-id='productname']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Products.get(0));

		double productsize = Products.size() - 1;

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
		WebElement copyelement = driver.findElement(By.xpath("((//div[@col-id='productname'])[" + productsize
				+ "])//span//a[contains(text(), '" + productname() + "')]//following::i[1]"));

		File fpinfo = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
		FileInputStream fisprodcut = new FileInputStream(fpinfo);
		Properties propproductinfo = new Properties();
		propproductinfo.load(fisprodcut);

		String productname = propproductinfo.getProperty("productname");

		try {
			wait.until(ExpectedConditions.visibilityOf(copyelement));
			wait.until(ExpectedConditions.elementToBeClickable(copyelement)).click();
		} catch (Exception e) {

			try {
				Thread.sleep(2000);
				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.threedot));
				wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.threedot)).click();
			} catch (Exception ex) {

			}
		}

		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.copy2));
		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.copy2)).click();

		// Verify heading
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.heading));
		String heading = Order_page_pageobject.heading.getText();
		if (heading.equalsIgnoreCase(productname + " Info")) {
			testcase.log(Status.PASS, "Selected product open successfully" + heading);
		} else {
			testcase.log(Status.FAIL, "Selected product not open properlly" + heading);
		}
		Thread.sleep(2000);

		verifyModalFieldsFromProperties("src\\main\\resources\\Captured_CreateJob_Fields.properties");

		testcase.log(Status.INFO, "Verifying all mandatory fields are filled");
		List<WebElement> labels = driver
				.findElements(By.xpath("//*[@id='ordergrid']//*[contains(text(),'*')]/parent::label[1]"));

		List<WebElement> fields = driver.findElements(By
				.xpath("(//*[@id='ordergrid']//*[contains(text(),'*')]/following::*[self::input or self::select][1])"));

		for (int i = 0; i < fields.size(); i++) {
			String label = labels.get(i).getText();
			String value = fields.get(i).getAttribute("value");
			String clean = label.replace("*", "").trim().replaceAll("\\s+", " ");
//    System.out.println(clean);

			if (value == null || value.trim().isEmpty()) {
				System.err.println(label + " → MISSING");
				testcase.log(Status.FAIL, "Mandatory field MISSING: " + label + " → " + value);
				handleField(clean, "Numeric_X");

			} else {
//			        System.out.println(label + " → Filled (" + value + ")");
				testcase.log(Status.PASS, "Mandatory field filled: " + label + " → " + value);
			}
		}

		saveproductdetails();

		Thread.sleep(3000);

		WebElement copyelement2 = driver.findElement(By.xpath("((//div[@col-id='productname'])[" + productsize
				+ "])//span//a[contains(text(), '" + productname() + "')]//following::i[1]"));

		wait.until(ExpectedConditions.visibilityOf(copyelement2));
		List<WebElement> netpricelist2 = driver.findElements(By.xpath("//*[@col-id='netprice']"));
		int netpricesize2 = netpricelist2.size();
		System.out.println("Net price size before copy: " + netpricesize2);

		WebElement netpriceelement2 = driver
				.findElement(By.xpath("(//div[@col-id='netprice'])[" + netpricesize2 + "]//span/a"));
		String netprice2 = netpriceelement2.getText().substring(2);
		double netpriceaftercopy2 = Double.parseDouble(netprice2);

		String Totalcostprice2 = Job_page_pageobject.Totalcostprice.getAttribute("value");
		double totalcostaftercopy2 = Double.parseDouble(Totalcostprice2);
		String deleverycost2 = Job_page_pageobject.deliverycostbox.getAttribute("value");
		double deliverycostaftercopy2 = Double.parseDouble(deleverycost2);
		String listnetprice2 = Job_page_pageobject.Listnetprice.getAttribute("value");
		double listnetpriceaftercopy2 = Double.parseDouble(listnetprice2);

		double netpriceaftercopycal = netpricebeforecopy1 * 2;
		netpriceaftercopycal = Math.round(netpriceaftercopycal * 100.0) / 100.0;

		if (netpriceaftercopy2 == netpriceaftercopycal) {

			System.out.println(
					"Order item copied successfully, Net price before copy: " + netpricebeforecopy1 + " after copy: "
							+ netpriceaftercopy2 + "calculated net price after copy: " + netpriceaftercopycal);

			testcase.log(Status.PASS, "Order item copied successfully, Net price before copy: " + netpricebeforecopy1
					+ " after copy: " + netpriceaftercopy2);
		} else {
			System.err.println("Order item not copied successfully, Net price before copy: " + netpricebeforecopy1
					+ " after copy: " + netpriceaftercopy2 + "calculated net price after copy: "
					+ netpriceaftercopycal);
			testcase.log(Status.FAIL, "Order item not copied successfully, Net price before copy: "
					+ netpricebeforecopy1 + " after copy: " + netpriceaftercopy2);

		}
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.threedot2));
		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.threedot2)).click();
		testcase.log(Status.INFO, "Click on the three dot option for hold the order item");
		waitForOverlaysToDisappear();

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.hold2));

		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.hold2)).click();

		testcase.log(Status.INFO, "Select the hold option from the order item");

		captureToastAndScreenshot("Single order item Hold from three dot done Successfully");

		Thread.sleep(3000);

		WebElement netpriceelement3 = driver
				.findElement(By.xpath("((//div[@col-id='netprice'])[" + netpricesize2 + "])//span/a"));
//		String netprice3 = netpriceelement3.getText().replace("£", "").trim();
		String netprice3 = netpriceelement3.getText().substring(2).trim();

		double netpriceafterhold = Double.parseDouble(netprice3);

		double netpriceaftercal = netpriceaftercopy2 / 2;
		netpriceaftercal = Math.round(netpriceaftercal * 100.0) / 100.0;

		if (netpriceafterhold == netpriceaftercal) {

			System.out.println("Order item hold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after hold: " + netpriceafterhold + "calculated net price after hold: " + netpriceaftercal);

			testcase.log(Status.PASS, "Order item held successfully, Net price after copy: " + netpriceaftercopy2
					+ " after hold: " + netpriceafterhold);
		} else {
			System.err.print("Order item not hold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after hold: " + netpriceafterhold + "calculated net price after hold: " + netpriceaftercal);
			testcase.log(Status.FAIL, "Order item not hold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after hold: " + netpriceafterhold);

		}

		testcase.log(Status.INFO, "Click on the three dot option for unhold the order item");
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.threedot2));
		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.threedot2)).click();

		waitForOverlaysToDisappear();

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.unhold));

		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.unhold)).click();

		testcase.log(Status.INFO, "Select the unhold option from the order item");

		captureToastAndScreenshot("Single order item Unhold from three dot done Successfully");

		Thread.sleep(3000);
		WebElement netpriceelement4 = driver
				.findElement(By.xpath("(//div[@col-id='netprice'])[" + netpricesize2 + "]//span/a"));
		String netpriceunhold = netpriceelement4.getText().replaceAll("[^0-9.,-]", "").trim();
		double netpriceafterunhold = Double.parseDouble(netpriceunhold);

		if (netpriceaftercopy2 == netpriceafterunhold) {
			System.out.println("Order item unhold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after unhold: " + netpriceafterunhold);
			testcase.log(Status.PASS, "Order item unhold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after unhold: " + netpriceafterunhold);
		} else {
			System.err.print("Order item not unhold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after unhold: " + netpriceafterunhold);
			testcase.log(Status.FAIL, "Order item not unhold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after unhold: " + netpriceafterunhold);
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.secondcheckbox));

		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.secondcheckbox)).click();

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalthreedot));

		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalthreedot)).click();

		testcase.log(Status.INFO, "Click on the global three dot option for refresh the order item");

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.Markas));
		Actions actions = new Actions(driver);
		actions.moveToElement(Order_page_pageobject.Markas).build().perform();
		actions.click(Order_page_pageobject.Markas).build().perform();

		testcase.log(Status.INFO, "Select the markass option from the Global three dot");

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.markashold));

		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.markashold)).click();

		testcase.log(Status.INFO, "Select the On hold option from the Global three dot");

		captureToastAndScreenshot("Global order item Hold done Successfully");

		Thread.sleep(3000);

		WebElement netpriceelement5 = driver
				.findElement(By.xpath("((//div[@col-id='netprice'])[" + netpricesize2 + "])//span/a"));
//		String netprice5 = netpriceelement5.getText().replace("£", "").trim();
		String netprice5 = netpriceelement5.getText().substring(2);
		double netpriceafterhold5 = Double.parseDouble(netprice5);

		double netpriceaftercal5 = netpriceaftercopy2 / 2;
		netpriceaftercal5 = Math.round(netpriceaftercal5 * 100.0) / 100.0;

		if (netpriceafterhold5 == netpriceaftercal5) {

			System.out.println("Order item hold successfully from Global three dot, Net price after copy: "
					+ netpriceaftercopy2 + " after hold: " + netpriceafterhold5 + "calculated net price after hold: "
					+ netpriceaftercal5);

			testcase.log(Status.PASS, "Order item hold successfully from Global three dot, Net price after copy:"
					+ netpriceaftercopy2 + " after hold: " + netpriceafterhold5);
		} else {
			System.err.print("Order item not hold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after hold: " + netpriceafterhold5 + "calculated net price after hold: " + netpriceaftercal5);
			testcase.log(Status.FAIL, "Order item not hold , Net price after copy: " + netpriceaftercopy2
					+ " after hold: " + netpriceafterhold5);

		}

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.secondcheckbox));

		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.secondcheckbox)).click();

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalthreedot));

		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalthreedot)).click();

		testcase.log(Status.INFO, "Click on the global three dot option for refresh the order item");

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.Markas));

		actions.moveToElement(Order_page_pageobject.Markas).build().perform();
		actions.click(Order_page_pageobject.Markas).build().perform();

		testcase.log(Status.INFO, "Select the markass option from the Global three dot");

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.markasunhold));

		actions.moveToElement(Order_page_pageobject.markasunhold).build().perform();
		actions.click(Order_page_pageobject.markasunhold).build().perform();

		testcase.log(Status.INFO, "Select the unhol option from the Global three dot to unhold the order item");

		captureToastAndScreenshot("Global order item Unhold done Successfully");
		Thread.sleep(3000);

		WebElement netpriceelement6 = driver
				.findElement(By.xpath("(//div[@col-id='netprice'])[" + netpricesize2 + "]//span/a"));
		String netpriceunhold6 = netpriceelement6.getText().replaceAll("[^0-9.,-]", "").trim();
		double netpriceafterunhold6 = Double.parseDouble(netpriceunhold6);

		if (netpriceaftercopy2 == netpriceafterunhold6) {
			System.out.println("Order item unhold  from three dot successfully, Net price after copy: "
					+ netpriceaftercopy2 + " after unhold: " + netpriceafterunhold6);
			testcase.log(Status.PASS, "Order item unhold  from three dot successfully, Net price after copy: "
					+ netpriceaftercopy2 + " after unhold: " + netpriceafterunhold6);
		} else {
			System.err.print("Order item not unhold successfully from three dot, Net price after copy: "
					+ netpriceaftercopy2 + " after unhold: " + netpriceafterunhold6);
			testcase.log(Status.FAIL, "Order item not unhold successfully, Net price after copy: " + netpriceaftercopy2
					+ " after unhold: " + netpriceafterunhold6);
		}

	}

	// threedot copy paste
	public static void threedotcopypaste() throws Exception {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		Thread.sleep(2000);

		List<WebElement> Products = driver.findElements(By.xpath("//*[@col-id='productname']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Products.get(0));

		int productsize = Products.size() - 1;

		System.out.println("Product size before copy paste: " + productsize);
		testcase = extents.createTest("Order Item Copy Paste Test").assignCategory("Order Module");

		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
		WebElement checkbox = driver.findElement(By.xpath("(//div[@col-id='productname' and normalize-space(.)='"
				+ productname() + "']/preceding::*[@ref='eCheckbox'][" + productsize + "])"));

		File fpinfo = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
		FileInputStream fisprodcut = new FileInputStream(fpinfo);
		Properties propproductinfo = new Properties();
		propproductinfo.load(fisprodcut);

		String productname = propproductinfo.getProperty("productname");

		try {
			wait.until(ExpectedConditions.visibilityOf(checkbox));
			wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
		} catch (Exception e) {

			try {
				Thread.sleep(2000);
				wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.secondcheckbox));
				wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.secondcheckbox)).click();
			} catch (Exception ex) {

			}
		}
		testcase.log(Status.INFO, "Select the checkbox for update the order item: " + productname);
		Thread.sleep(2000);
		
		
		
		
		
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalthreedot));
		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalthreedot)).click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Click on the global three dot option for Force price update the order item");
		
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalupdate));
		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalupdate)).click();
		testcase.log(Status.INFO, "Select the Force price update option from the Global three dot");
		
		
		Thread.sleep(2000);
		
		if(Order_page_pageobject.priceupdatepopup.isDisplayed()) {
            testcase.log(Status.PASS, "Price update confirmation popup displayed successfully");
            wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.priceupdatepopupok)); 
            wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.priceupdatepopupok)).click();
          
            
            } else {
            	testcase.log(Status.FAIL, "Price update confirmation popup did not display");
            }
		
		
//		
//		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.Jobsavepopupokay)); 
//        wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.Jobsavepopupokay)).click();
//        
//        
//		Thread.sleep(5000);

		  Thread.sleep(9000);
		
		  try {
				wait.until(ExpectedConditions.visibilityOf(checkbox));
				wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
			} catch (Exception e) {

				try {
					Thread.sleep(2000);
					wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.secondcheckbox));
					wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.secondcheckbox)).click();
				} catch (Exception ex) {

				}
			}
			testcase.log(Status.INFO, "Select the checkbox for copy the order item: " + productname);
			Thread.sleep(2000);
	
		
		try {
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalthreedot));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalthreedot)).click();
			
			
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalthreedot));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalthreedot)).click();
	
			
		}
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Click on the global three dot option for copy the order item");
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalcopy));
		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalcopy)).click();
		testcase.log(Status.INFO, "Select the copy option from the Global three dot");
		Thread.sleep(1000);

		captureToastAndScreenshot("Global order item Copy done Successfully");

		Thread.sleep(2000);
		


		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalthreedot));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalthreedot)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalthreedot)).click();
		}
	
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Click on the global three dot option for paste the order item");
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalpaste));
		
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalpaste)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalpaste)).click();
		}
	

		testcase.log(Status.INFO, "Select the paste option from the Global three dot");

		captureToastAndScreenshot("Global order item Paste done Successfully");

		Thread.sleep(3000);

		List<WebElement> Products2 = driver.findElements(By.xpath("//*[@col-id='productname']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Products2.get(0));

		int productsize2 = Products2.size() - 1;
		System.out.println("Product size after copy paste: " + productsize2);
		if (productsize2 == productsize + 1) {
			testcase.log(Status.PASS, "Order item copied and pasted successfully, Total items before copy: "
					+ productsize + " after copy paste: " + productsize2);
		} else {
			testcase.log(Status.FAIL, "Order item not copied and pasted successfully, Total items before copy: "
					+ productsize + " after copy paste: " + productsize2);
		}

	}

	public static void verifyExpandedProductDetailsFromProps() throws Exception {

		testcase = extents.createTest("Verify Expanded Product Details from Properties").assignCategory("Order Module");
		PageFactory.initElements(driver, Order_page_pageobject.class);

		Thread.sleep(3000);
		Order_page_pageobject.firstarrowcolumn.click();
		testcase.log(Status.INFO, "Click on the first arrow to expand the product details");
		Thread.sleep(2000);
		String screenshotPath2 = captureScreenshot(driver, "Expanded product details view");
		testcase.pass("Expanded product details view",
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());

		Thread.sleep(1000);

// 1) Load properties
		Properties expectedProps = new Properties();
		try (FileInputStream fis = new FileInputStream("src\\main\\resources\\Captured_CreateJob_Fields.properties")) {
			expectedProps.load(fis);
		}

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//		JavascriptExecutor js = (JavascriptExecutor) driver;

		// 2) Wait until productdetail renderer appears (row should be expanded before
		// calling this)
		By pLocator = By
				.xpath("//*[@id='jobproduct_grid']//app-productdetailcellrenderer//p[contains(@class,'spanCls')]");
		wait.until(ExpectedConditions.presenceOfElementLocated(pLocator));

		List<WebElement> rows = driver.findElements(pLocator);

		// 3) Build UI map: Label -> Value
		Map<String, String> uiMap = new LinkedHashMap<>();

		System.out.println("Total detail <p> rows found: " + rows.size());

		for (WebElement p : rows) {
			try {
				if (!p.isDisplayed())
					continue;

				String full = p.getText();
				if (full == null)
					full = "";
				full = full.replace("\n", " ").replaceAll("\\s+", " ").trim();
				if (full.isEmpty() || !full.contains(":"))
					continue;

				String label = full.substring(0, full.indexOf(":")).trim();

				String value = "";
				List<WebElement> bTags = p.findElements(By.xpath(".//b"));
				if (!bTags.isEmpty()) {
					value = bTags.get(0).getText();
				} else {
					value = full.substring(full.indexOf(":") + 1).trim();
				}

				if (value == null)
					value = "";

				// ✅ IMPORTANT FIX: remove trailing comma(s) like "Left," "1000," "-,"
				value = value.replace("\n", " ").replaceAll("\\s+", " ").trim().replaceAll(",+$", "") // remove comma(s)
																										// at end
						.trim();

				// Also clean label
				label = label.replace("\n", " ").replaceAll("\\s+", " ").trim();

				uiMap.put(label, value);

//	            System.out.println("UI => [" + label + "] = [" + value + "]");

			} catch (StaleElementReferenceException ignore) {
			} catch (Exception e) {
				System.out.println("⚠ Error reading one detail row: " + e.getMessage());
			}
		}

		// 4) Compare each property with UI map
		for (String key : expectedProps.stringPropertyNames()) {

			String expectedValue = expectedProps.getProperty(key, "");
			if (expectedValue == null)
				expectedValue = "";

			expectedValue = expectedValue.replace("\n", " ").replaceAll("\\s+", " ").trim().replaceAll(",+$", "") // just
																													// in
																													// case
																													// props
																													// has
																													// commas
					.trim();

			String uiLabel = key.replace("_", " ").replaceAll("\\s+", " ").trim();

			String actualValue = null;

			// Direct match
			if (uiMap.containsKey(uiLabel)) {
				actualValue = uiMap.get(uiLabel);
			} else {
				// case-insensitive fallback
				for (String k : uiMap.keySet()) {
					if (k.equalsIgnoreCase(uiLabel)) {
						actualValue = uiMap.get(k);
						break;
					}
				}
			}

			if (actualValue == null) {
//	            System.out.println("⚠ Label not found in UI details: " + uiLabel);
				if (testcase != null)
					testcase.log(Status.INFO, "⚠ Label not found in UI details: " + uiLabel);
				continue;
			}

			actualValue = actualValue.replace("\n", " ").replaceAll("\\s+", " ").trim().replaceAll(",+$", "").trim();

			String showExpected = expectedValue.isEmpty() ? "<EMPTY>" : expectedValue;
			String showActual = actualValue.isEmpty() ? "<EMPTY>" : actualValue;

			if (actualValue.equals(expectedValue)) {
//	            System.out.println("✅ MATCH: " + uiLabel + " | Expected=" + showExpected + " | Actual=" + showActual);
				if (testcase != null)
					testcase.log(Status.PASS,
							"MATCH: " + uiLabel + " | Expected=" + showExpected + " | Actual=" + showActual);
			} else {
				System.err
						.println("❌ MISMATCH: " + uiLabel + " | Expected=" + showExpected + " | Actual=" + showActual);
				if (testcase != null)
					testcase.log(Status.FAIL,
							"MISMATCH: " + uiLabel + " | Expected=" + showExpected + " | Actual=" + showActual);
			}
		}

		Order_page_pageobject.firstarrowcolumn.click();
		testcase.log(Status.INFO, "Click on the first order  arrow to close the product details");
		Thread.sleep(2000);

	}

	public static void draganddrop() throws InterruptedException {

		Thread.sleep(3000);

		PageFactory.initElements(driver, Order_page_pageobject.class);
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productroller1));
		Order_page_pageobject.productroller1.click();

		Thread.sleep(3000);
wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.costoverride));
wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.costoverride));
		Order_page_pageobject.costoverride.click();
 
	
		Thread.sleep(2000);

		Order_page_pageobject.costoverridebox.clear();
		Thread.sleep(1000); 
		
		Order_page_pageobject.costoverridebox.sendKeys("100");

		Thread.sleep(2000);

		try {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();

			captureToastAndScreenshot("Order_saved_successfully");

		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.productsave2));
			wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.productsave2)).click();

			captureToastAndScreenshot("Order_saved_successfully");

		}

		Thread.sleep(3000);

		String itemprice = Order_page_pageobject.itemprice.getText().substring(2);

		if (itemprice.equals("100.00")) {

			System.out.println("Item price updated successfully to 100.00 after cost override");
			testcase.log(Status.PASS, "Item price updated successfully to 100.00 after cost override");
		} else {
			System.err.println("Item price not updated successfully to 100.00 after cost override");
			testcase.log(Status.FAIL, "Item price not updated successfully to 100.00 after cost override");
		}

		Actions actions = new Actions(driver);
		actions.moveToElement(Order_page_pageobject.seq1).clickAndHold().pause(Duration.ofMillis(200))
				.moveToElement(Order_page_pageobject.seq2).pause(Duration.ofMillis(200)).release().build().perform();

		Thread.sleep(2000);

		driver.navigate().refresh();
		String itemprice2 = "";

		try {
			Thread.sleep(4000);

			itemprice2 = Order_page_pageobject.itemprice2.getText().substring(2);
		} catch (Exception e) {
			Thread.sleep(2000);

			itemprice2 = Order_page_pageobject.itemprice2.getText().substring(2);
		}

		if (itemprice2.equals("100.00")) {

			System.out.println("Drag and drop successful, Item price updated to 100.00--current" + itemprice2);
			testcase.log(Status.PASS, "Drag and drop successful, Item price updated to 100.00");
		} else {
			System.err.println("Drag and drop failed, Item price not updated to 100.00--current" + itemprice2);
			testcase.log(Status.FAIL, "Drag and drop failed, Item price not updated to 100.00");
		}
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.globalthreedot));
		wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.globalthreedot));
		Order_page_pageobject.globalthreedot.click();
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.view));
		actions.moveToElement(Order_page_pageobject.view).click(Order_page_pageobject.view).build().perform();
		wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.alljobsview));
		actions.moveToElement(Order_page_pageobject.alljobsview).click(Order_page_pageobject.alljobsview).build()
				.perform();
		Thread.sleep(4000);

//	WebElement coloumn=driver.findElement(By.xpath("(//*[@row-id='0'])[2]"));

		WebElement coloumn;
		try {
			coloumn = driver.findElement(By.xpath("(//*[@row-id='0'])[2]"));

		} catch (Exception e) {
			Thread.sleep(2000);
			coloumn = driver.findElement(By.xpath("(//*[@row-id='0'])[2]"));

			try {

				Order_page_pageobject.filter.click();
				Thread.sleep(2000);
				Order_page_pageobject.clearFilter.click();
				Thread.sleep(2000);
				coloumn = driver.findElement(By.xpath("(//*[@row-id='0'])[2]"));
			} catch (Exception ex) {

			}

		}

		wait.until(ExpectedConditions.visibilityOf(coloumn));

		List<WebElement> cols = driver.findElements(By.xpath("//*[@col-id='selectColumn']"));

		int colsize = cols.size() - 1;

		System.out.println("Total coloumn size: " + colsize);

		Order_page_pageobject.totalrecord.click();

		Thread.sleep(2000);

		String totalrecord = Order_page_pageobject.totalrecorecount.getText().substring(2);

		System.out.println("Total job record: " + totalrecord);

		if (colsize == Integer.parseInt(totalrecord)) {

			System.out.println("Job records match with total records count: " + totalrecord);
			testcase.log(Status.PASS, "Job records match with total records count: " + totalrecord);
		} else {
			System.err.println("Job records do not match with total records count: " + totalrecord);
			testcase.log(Status.FAIL, "Job records do not match with total records count: " + totalrecord);
		}

		driver.navigate().back();

		Thread.sleep(3000);
		try {
			if (Order_page_pageobject.editjobheading.isDisplayed()) {

				testcase.log(Status.PASS, "Navigated back to Order page successfully");
				System.out.println("Navigation back to Order page successful");
			} else {
				testcase.log(Status.FAIL, "Navigation back to Order page failed");
				System.err.println("Navigation back to Order page failed");
			}
		} catch (Exception e) {

			driver.navigate().back();

			Thread.sleep(3000);

			if (Order_page_pageobject.editjobheading.isDisplayed()) {

				testcase.log(Status.PASS, "Navigated back to Order page successfully");
				System.out.println("Navigation back to Order page successful");
			} else {
				testcase.log(Status.FAIL, "Navigation back to Order page failed");
				System.err.println("Navigation back to Order page failed");
			}

		}

	}
	

	

}
