package Job_form;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import org.checkerframework.framework.qual.JavaExpression;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import com.mongodb.assertions.Assertions;

import Task_module.Add_task;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;

public class Job_module extends Add_Job {
	
	public static JavascriptExecutor javascript = (JavascriptExecutor) driver;

	private static final DateTimeFormatter[] SUPPORTED_DATE_FORMATS = new DateTimeFormatter[] {
			DateTimeFormatter.ofPattern("MM-dd-yyyy"), DateTimeFormatter.ofPattern("dd-MM-yyyy"),
			DateTimeFormatter.ofPattern("MM/dd/yyyy"), DateTimeFormatter.ofPattern("dd/MM/yyyy"),
			DateTimeFormatter.ofPattern("yyyy-MM-dd") };
	
	
	public static String notestype( ITestContext context) throws Exception {
		
		ResultSet rs9 = statement(context).executeQuery("SELECT mnt_name FROM `bm_manualnotestype` WHERE mnt_iseditable=1 AND mnt_status=0 AND mnt_onlyformobile=0 AND mnt_fromtradeportal=1 LIMIT 1;");
		String notestypename="";
		while (rs9.next()) {
			notestypename = rs9.getString("mnt_name").trim();
			testcase.log(Status.INFO, "Notes type from DB: " + notestypename);
			System.out.println("Notes type from DB: " + notestypename);
		}
		
		
		return notestypename;
		
	}

	public static void job_date_validation(ITestContext context)
			throws InterruptedException, SQLException, ClassNotFoundException, IOException {

		PageFactory.initElements(driver, Add_job_pageobject.class);

		Thread.sleep(3000);
		testcase = extents.createTest("Jobpage_date_validation & check invoice status")
				.assignCategory("Job Form Module");

		Add_job_pageobject.dates.click();
		Thread.sleep(4000);

		Actions action = new Actions(driver);
		action.moveToElement(Add_job_pageobject.datesshow).click(Add_job_pageobject.datesshow).build().perform();

		Thread.sleep(1000);

		Properties dateExpectations = loadDateExpectations();
		String expectedCreatedDate = normalize(dateExpectations.getProperty("jobCreatedDate"));
		String expectedOrderDate = normalize(dateExpectations.getProperty("jobOrderDate"));
		String expectedProductionDueDate = normalize(dateExpectations.getProperty("jobProductionDueDate"));

		if (!isBlank(expectedCreatedDate) || !isBlank(expectedOrderDate) || !isBlank(expectedProductionDueDate)) {
			testcase.log(Status.INFO, "Loaded expected job date values from Existingdataes.properties");
		}

		// order date validation

		String orderdatebefore = Add_job_pageobject.orderdate.getAttribute("value");

		Select select5 = new Select(Add_job_pageobject.jobstatus);
		String jobstatus = select5.getFirstSelectedOption().getText();
		if (jobstatus.equalsIgnoreCase("Order") || jobstatus.equalsIgnoreCase("Invoice")
				|| jobstatus.equalsIgnoreCase("Invoiced")) {
			if (orderdatebefore.isEmpty()) {

				testcase.log(Status.PASS, "order date field is empty");
			} else {
				String orderdate = Add_job_pageobject.orderdate.getAttribute("value");

				testcase.log(Status.FAIL, "*order date create before order stage moved  Order date:" + orderdate);
			}

		} else {

			testcase.log(Status.INFO, "job status not in order stage(" + jobstatus
					+ ") that why we change to order stage the create order date");
			Select select = new Select(Add_job_pageobject.jobstatus);
			select.selectByVisibleText("Agent Order");
			testcase.log(Status.INFO, "job status change to order");
			Thread.sleep(1000);
			String orderdateafterStageChange = Add_job_pageobject.orderdate.getAttribute("value");
			if (orderdateafterStageChange.isEmpty()) {
				testcase.log(Status.FAIL, "order date field is empty after order stage");
			} else {

				testcase.log(Status.PASS, "order date create after move to order stage" + orderdateafterStageChange);
			}
		}
		String orderdateafter = Add_job_pageobject.orderdate.getAttribute("value");

		String createddate = Add_job_pageobject.createddate.getAttribute("value");

		LocalDate createdDateParsed = parseToLocalDate(createddate);
		if (!isBlank(expectedCreatedDate)) {
			if (datesMatch(createddate, expectedCreatedDate)) {
				testcase.log(Status.PASS, "Created date matches configured job created date => " + createddate);
			} else {
				testcase.log(Status.FAIL,
						"Created date mismatch. Actual: " + createddate + " Expected: " + expectedCreatedDate);
			}
		} else if (!isBlank(createddate)) {
			testcase.log(Status.PASS, "Captured created date from job => " + createddate);
		} else {
			testcase.log(Status.FAIL, "Created date field is empty");
		}

		LocalDate orderDateParsed = parseToLocalDate(orderdateafter);
		if (!isBlank(expectedOrderDate)) {
			if (datesMatch(orderdateafter, expectedOrderDate)) {
				testcase.log(Status.PASS, "Order date matches configured expectation => " + orderdateafter);
			} else {
				testcase.log(Status.FAIL,
						"Order date mismatch. Actual: " + orderdateafter + " Expected: " + expectedOrderDate);
			}
		} else if (orderdateafter.isEmpty()) {
			testcase.log(Status.FAIL, "Order date field is empty after moving job to order stage");
		} else if (createdDateParsed != null && orderDateParsed != null
				&& orderDateParsed.isBefore(createdDateParsed)) {
			testcase.log(Status.FAIL,
					"Order date (" + orderdateafter + ") is before created date (" + createddate + ")");
		} else {
			testcase.log(Status.PASS, "Order date generated based on order stage => " + orderdateafter);
		}

		String productionDueDateValue = Add_job_pageobject.duedate.getAttribute("value");
		if (isBlank(productionDueDateValue) && isBlank(expectedProductionDueDate)) {
			productionDueDateValue = trySelectingProductionDueDate();
		}
		LocalDate productionDueDateParsed = parseToLocalDate(productionDueDateValue);
		if (!isBlank(expectedProductionDueDate)) {
			if (datesMatch(productionDueDateValue, expectedProductionDueDate)) {
				testcase.log(Status.PASS,
						"Production due date matches configured order production date => " + productionDueDateValue);
			} else {
				testcase.log(Status.FAIL, "Production due date mismatch. Actual: " + productionDueDateValue
						+ " Expected: " + expectedProductionDueDate);
			}
		} else if (isBlank(productionDueDateValue)) {
			testcase.log(Status.FAIL, "Production due date is empty even after attempting to set it");
		} else if (orderDateParsed != null && productionDueDateParsed != null
				&& productionDueDateParsed.isBefore(orderDateParsed)) {
			testcase.log(Status.FAIL, "Production due date (" + productionDueDateValue + ") is before order date ("
					+ orderdateafter + ")");
		} else {
			testcase.log(Status.PASS,
					"Production due date captured based on order production date => " + productionDueDateValue);
		}

		String createdDateBeforeSave = createddate;
		String productionDueDateBeforeSave = productionDueDateValue;

		Thread.sleep(1000);
		Add_job_pageobject.orderdate.click();
		Thread.sleep(1000);
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ENTER).perform();
		String orderDateBeforeSave = Add_job_pageobject.orderdate.getAttribute("value");

		Select select2 = new Select(Add_job_pageobject.orderstatus);
		select2.selectByValue("2");

		String selected = select2.getFirstSelectedOption().getText();

		System.out.println(selected);

		testcase.log(Status.INFO, "Order status change to Ordered" + selected);
		Thread.sleep(2000);

		Add_job_pageobject.savebtn.click();
		testcase.log(Status.INFO, "After change the job status ,Click the hole save button");
		Thread.sleep(4000);

		Actions action2 = new Actions(driver);
		action2.moveToElement(Add_job_pageobject.datesshow).click(Add_job_pageobject.datesshow).build().perform();
		Thread.sleep(2000);
		String createdDateAfterSave = Add_job_pageobject.createddate.getAttribute("value");
		if (datesMatch(createdDateAfterSave, createdDateBeforeSave)) {
			testcase.log(Status.PASS, "Created date persisted after save => " + createdDateAfterSave);
		} else {
			testcase.log(Status.FAIL, "Created date changed after save. Before: " + createdDateBeforeSave + " After: "
					+ createdDateAfterSave);
		}

		String orderDateAfterSave = Add_job_pageobject.orderdate.getAttribute("value");
		if (datesMatch(orderDateAfterSave, orderDateBeforeSave)) {
			testcase.log(Status.PASS, "Order date persisted after save => " + orderDateAfterSave);
		} else {
			testcase.log(Status.FAIL,
					"Order date changed after save. Before: " + orderDateBeforeSave + " After: " + orderDateAfterSave);
		}

		String productionDueDateAfterSave = Add_job_pageobject.duedate.getAttribute("value");
		if (datesMatch(productionDueDateAfterSave, productionDueDateBeforeSave)) {
			testcase.log(Status.PASS, "Production due date persisted after save => " + productionDueDateAfterSave);
		} else {
			testcase.log(Status.FAIL, "Production due date changed after save. Before: " + productionDueDateBeforeSave
					+ " After: " + productionDueDateAfterSave);
		}

		action2.moveToElement(Add_job_pageobject.datesshow).click(Add_job_pageobject.datesshow).build().perform();

	}

	public static void verify_orderandjob_status_list(ITestContext context) throws Exception {

		testcase = extents.createTest("Verify Order Status & Job Status dropdown values against DB")
				.assignCategory("Job Form Module");
		ResultSet rs = statement(context).executeQuery("SELECT osl_name, osl_default " + "FROM bm_orderstatuslist "
				+ "WHERE osl_status = 0 " + "ORDER BY osl_seqno ASC");

		List<String> dbStatusNames = new ArrayList<String>();
		String defaultStatusName = null;

		while (rs.next()) {
			String name = rs.getString("osl_name").trim(); // already "1) Enquiry", "2) New Order", ...
			int isDefault = rs.getInt("osl_default");

			dbStatusNames.add(name);

			if (isDefault == 1) {
				defaultStatusName = name; // e.g. "1) Enquiry"
			}
		}

//		System.out.println("DB statuses : " + dbStatusNames);
//		System.out.println("Default DB status : " + defaultStatusName);
		WebElement orderStatusElement = driver
				.findElement(By.xpath("//*[normalize-space(text())='Order Status']//following::select[1]"));
		Select orderStatusSelect = new Select(orderStatusElement);

		List<String> actualUiTexts = orderStatusSelect.getOptions().stream().map(WebElement::getText).map(String::trim)
				.filter(t -> !t.equalsIgnoreCase("Select")).collect(Collectors.toList());

//		System.out.println("Actual UI texts : " + actualUiTexts);

		if (actualUiTexts.equals(dbStatusNames)) {
			testcase.log(Status.PASS, "Order Status dropdown values match DB list");
			testcase.log(Status.INFO, "Order Status list: " + actualUiTexts);
			testcase.log(Status.INFO, "Default Order Status: " + defaultStatusName);
//		    System.out.println("✅ Order Status list matches DB" );
		} else {
			testcase.log(Status.FAIL, "Order Status dropdown values do NOT match DB");
			System.err.println("❌ MISMATCH\nExpected: " + dbStatusNames + "\nActual:   " + actualUiTexts);
		}
		String selectedUiText = orderStatusSelect.getFirstSelectedOption().getText().trim();
//		System.out.println("Selected UI text: " + selectedUiText);

		if (defaultStatusName == null || defaultStatusName.equals(selectedUiText)) {
			testcase.log(Status.PASS, "Default Order Status matches DB default: " + defaultStatusName);
//		    System.out.println("✅ Default Order Status OK: " + defaultStatusName);
			
		} else {
			testcase.log(Status.FAIL,
					"Default Order Status mismatch. DB: " + defaultStatusName + ", UI: " + selectedUiText);
			System.err.println("❌ Default mismatch. DB: " + defaultStatusName + ", UI: " + selectedUiText);
		}

		// Get all active job statuses in js_seqno order
		ResultSet rs2 = statement(context)
				.executeQuery("SELECT js_name, js_default " + "FROM bm_jobstatus " + "WHERE js_status = 0 " + // remove
																												// if
																												// js_status
																												// column
																												// not
																												// used
						"ORDER BY js_menutype ASC, js_seqno DESC");

		List<String> dbJobStatuses = new ArrayList<String>();
		String defaultJobStatus = null;

		while (rs2.next()) {
			String name = rs2.getString("js_name").trim(); // e.g. "Lead", "Agent Order"
			int isDefault = rs2.getInt("js_default"); // 1 = default

			dbJobStatuses.add(name);

			if (isDefault == 1) {
				defaultJobStatus = name;
			}
		}

//		System.out.println("DB Job Statuses : " + dbJobStatuses);
//		System.out.println("Default DB Job Status : " + defaultJobStatus);
		WebElement jobStatusElement = driver.findElement(By.xpath("(//*[@id='dynamicAboveSelect'])[1]"));

		Select jobStatusSelect = new Select(jobStatusElement);

		List<String> actualJobStatuses = jobStatusSelect.getOptions().stream().map(WebElement::getText)
				.map(String::trim).filter(t -> !t.equalsIgnoreCase("Select")) // if there is a placeholder
				.collect(Collectors.toList());

//		System.out.println("Actual Job Statuses in UI : " + actualJobStatuses);
		if (actualJobStatuses.equals(dbJobStatuses)) {
			testcase.log(Status.PASS, "Job Status dropdown values match DB list");
			testcase.log(Status.INFO, "Job Status list: " + actualJobStatuses);
//		    System.out.println("✅ Job Status list matches DB");
		} else {
			testcase.log(Status.FAIL, "Job Status dropdown values do NOT match DB");
			System.err.println("❌ MISMATCH" + "\nExpected: " + dbJobStatuses + "\nActual:   " + actualJobStatuses);
		}
		String selectedJobStatusUi = jobStatusSelect.getFirstSelectedOption().getText().trim();
//		System.out.println("Selected Job Status in UI: " + selectedJobStatusUi);

		if (defaultJobStatus != null && defaultJobStatus.equals(selectedJobStatusUi)) {
			testcase.log(Status.PASS, "Default Job Status matches DB default: " + defaultJobStatus);
//		    System.out.println("✅ Default Job Status OK: " + defaultJobStatus);
		} else {
			testcase.log(Status.WARNING,
					"Default Job Status mismatch or Not Set. DB: " + defaultJobStatus + ", UI: " + selectedJobStatusUi);
			System.err.println("❌ Default mismatch. DB: " + defaultJobStatus + ", UI: " + selectedJobStatusUi);
		}

		// select order status from properties file and print the list
		File orderStatusFile = new File("src\\main\\resources\\SQL_Tables\\OrderStatus.properties");

		List<String> orderStatusNames = new ArrayList<String>();

		BufferedReader br = new BufferedReader(new FileReader(orderStatusFile));
		try {
			String line;
			while ((line = br.readLine()) != null) {
				line = line.trim();
				if (line.isEmpty() || line.startsWith("#")) {
					continue; // skip comments / blank lines
				}

				int idx = line.indexOf('=');
				if (idx <= 0) {
					continue; // malformed
				}

				String name = line.substring(0, idx).trim(); // e.g. "1) Enquiry"
				// String id = line.substring(idx + 1).trim(); // "3" (only needed if you use
				// it)

				orderStatusNames.add(name);
			}
		} finally {
			br.close();
		}

//		System.out.println("Order statuses from file (in order): " + orderStatusNames);

		// Locator for the Order Status dropdown – adjust if your locator is different
		// This uses the label text "Order Status"
		By orderStatusDropdownLocator = By.xpath("//*[normalize-space(text())='Order Status']//following::select[1]");

		for (String statusName : orderStatusNames) {
			// Re-find dropdown each time (in case page re-renders)
			WebElement orderStatusElement2 = driver.findElement(orderStatusDropdownLocator);
			Select orderStatusSelect2 = new Select(orderStatusElement2);

			// Check this status exists in UI
			boolean presentInUi = orderStatusSelect2.getOptions().stream().map(WebElement::getText).map(String::trim)
					.anyMatch(t -> t.equals(statusName));

			if (!presentInUi) {
				System.out.println("Skipping (not present in UI): " + statusName);
				testcase.log(Status.WARNING, "Order Status not present in UI: " + statusName);
				continue;
			}

			// Select the status
			orderStatusSelect2.selectByVisibleText(statusName);
			testcase.log(Status.INFO, "Selected Order Status: " + statusName);
//		    System.out.println("Selected Order Status: " + statusName);

			// small pause so you can see the change / let UI react
			Thread.sleep(1000); // replace with WebDriverWait if you need to wait for something specific
		}

	}

	public static void Add_new_notes(ITestContext context) throws Exception {
		PageFactory.initElements(driver, Notes_pageobject.class);
		testcase = extents.createTest("Add new notes").assignCategory("Job Form Module");
		Thread.sleep(3000);
wait.until(ExpectedConditions.visibilityOf(Notes_pageobject.Notestag));
wait.until(ExpectedConditions.elementToBeClickable(Notes_pageobject.Notestag));
//		try {
		Notes_pageobject.notesplus.click();
		wait.until(ExpectedConditions.elementToBeClickable(Notes_pageobject.notesplus2));
		Notes_pageobject.notesplus2.click();
		testcase.log(Status.INFO, "Click notes plus button to open add notes page");
//		} catch (NoSuchElementException e) {
//			
//		}
		testcase.log(Status.INFO, "Click notes plus button to open add notes page");

		wait.until(ExpectedConditions.elementToBeClickable(Notes_pageobject.notestype));
		Thread.sleep(3000);

		Select select = new Select(Notes_pageobject.notestype);

		select.selectByVisibleText(notestype(context));
		Thread.sleep(1000);
		String notestype = select.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select notes type: " + notestype);

		Notes_pageobject.description.sendKeys(
				"BlindMatrix is the world’s leading software provider for companies that retail and manufacture Blinds, curtains, awnings, and shutters. BlindMatrix has users all over the world including the UK, US, Australia, Canada, New Zealand, South Africa, and many other countries.\r\n"
						+ "");
		testcase.log(Status.INFO, "Enter Description");

		String dateString = Notes_pageobject.date.getAttribute("value");

		System.out.println(dateString);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy h:mm a");

		try {
			// Parse the string to LocalDateTime
			LocalDateTime givenDateTime = LocalDateTime.parse(dateString, formatter);

			// Get current date & time
			LocalDateTime now = LocalDateTime.now(ZoneId.systemDefault());

			// Compare
			if (givenDateTime.isBefore(now)) {
				System.out.println("Given date/time is in the past." + givenDateTime);
			} else if (givenDateTime.isAfter(now)) {
				System.out.println("Given date/time is in the future." + givenDateTime);
			} else {
				System.out.println("Given date/time is exactly now!" + givenDateTime);
			}

		} catch (DateTimeParseException e) {
			System.out.println("Invalid date format: " + e.getMessage());
		}

		LocalFileDetector detector = new LocalFileDetector();
		String path1 = new File("src//main//resources//1624277123242 (1).png").getAbsolutePath();
		String path2 = new File("src//main//resources//Files//PiAI-QA-Toolkit.pdf").getAbsolutePath();
		String path3 = new File("src//main//resources//Files//SQl Querys.txt").getAbsolutePath();
		File file = detector.getLocalFile(path1);
		File file2 = detector.getLocalFile(path2);
		File file3 = detector.getLocalFile(path3);
		
		
		
		Notes_pageobject.upload.sendKeys(file.getAbsolutePath() + "\n" + file2.getAbsolutePath() + "\n" + file3.getAbsolutePath());
		
		testcase.log(Status.INFO, "Attachement added");
		Notes_pageobject.save.click();

		captureToastAndScreenshot("Notes added successfully");
		testcase.log(Status.INFO, "Finally save the Notes");

	}

	public static void Multi_quotation() throws InterruptedException, IOException {
		Thread.sleep(5000);
		PageFactory.initElements(driver, Add_job_pageobject.class);
		testcase = extents.createTest("Multi Quotation").assignCategory("Job Form Module");

		Select select = new Select(Add_job_pageobject.jobstatus);
		String jobstatus = select.getFirstSelectedOption().getText();

		File f2 = new File("src\\main\\resources\\SQL_Tables\\JobStatus.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);

		String status = prop4.getProperty(jobstatus).trim().replaceAll("_+", " ");

		System.out.println("Current job status: " + jobstatus);
		System.out.println("Mapped value from properties: " + status);

		if (status.equals("2") || status.equals("3")) {
			testcase.log(Status.INFO, "Job status is in order stage, so we can't able to create new quotation");
			System.out.println("Job status is in order stage, so we can't able to create new quotation");

		} else {
			testcase.log(Status.INFO, "Job status is not in order stage, so we can create new quotation");
		}

		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.GlobalThreeDots));
		wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.GlobalThreeDots));
		Add_job_pageobject.GlobalThreeDots.click();
 
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.createnew_btn));

		wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.createnew_btn));

		action.moveToElement(Add_job_pageobject.createnew_btn).click(Add_job_pageobject.createnew_btn).build()
				.perform();

		Thread.sleep(2000);

		String pointerEvents = Add_job_pageobject.newversionquotation.getCssValue("pointer-events"); // "none" when
																										// disabled
		String opacity = Add_job_pageobject.newversionquotation.getCssValue("opacity");

		if ("none".equals(pointerEvents)) {
			System.out.println("✅ New version quotation is DISABLED (pointer-events=none, opacity=" + opacity + ")");
		} else {
			System.out.println("❌ New version quotation is ENABLED (pointer-events=" + pointerEvents + ", opacity="
					+ opacity + ")");

		}

//	
//	if(Add_job_pageobject.newversionquotation.isEnabled()) {
//		System.out.println("Create new quotation button enabled");
//		testcase.log(Status.INFO, "Create new quotation button enabled");
//		
//	}else {
//		System.err.println("Create new quotation button not enabled");
//		testcase.log(Status.ERROR, "Create new quotation button not enabled");
//	}
//	
//	

		Add_job_pageobject.jobreqquotation.click();

		Thread.sleep(2000);

		List<WebElement> quotationlist = driver.findElements(By.xpath("//*[@id='quotataionmenu']"));

		int quotationcountfirst = quotationlist.size();

		testcase.log(Status.INFO, "Quotation count before adding new quotation: " + quotationcountfirst);

		if (Add_job_pageobject.acceptedtag.isDisplayed()) {

			testcase.log(Status.INFO, "accepted tag showing");

			String firstquote = Add_job_pageobject.Qutationname.getText();
			System.out.println("Default accepted qutation: " + firstquote);

			testcase.log(Status.INFO, "Default accepted quotation: " + firstquote);

		} else {
			testcase.log(Status.ERROR, "accepted tag not showing");
		}

		Add_job_pageobject.jobreqquotation.click();
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.GlobalThreeDots));
		wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.GlobalThreeDots));
		Add_job_pageobject.GlobalThreeDots.click();

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.createnew_btn));

		wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.createnew_btn));

		action.moveToElement(Add_job_pageobject.createnew_btn).click(Add_job_pageobject.createnew_btn).build()
				.perform();

		Thread.sleep(2000);
		action.moveToElement(Add_job_pageobject.newversionquotation).click(Add_job_pageobject.newversionquotation)
				.build().perform();

		captureToastAndScreenshot("multi version quotation created");
		Thread.sleep(4000);

		
		
        
        
        try {
        	wait.until(ExpectedConditions.visibilityOf(Order_page_pageobject.Jobsavepopupokay)); 
            wait.until(ExpectedConditions.elementToBeClickable(Order_page_pageobject.Jobsavepopupokay)).click();
		} catch (Exception e) {
		    System.out.println("No popup appeared after creating new quotation, continuing...");
		}
        
        
		Thread.sleep(5000);
		
		
		
		Add_job_pageobject.jobreqquotation.click();

		Thread.sleep(2000);

		List<WebElement> quotationlist2 = driver.findElements(By.xpath("//*[@id='quotataionmenu']"));

		int quotationcountsecond = quotationlist2.size();

		testcase.log(Status.INFO, "Quotation count before adding new quotation: " + quotationcountsecond);

		System.out.println("Quotation count before adding new quotation: " + quotationcountsecond);

		if (quotationcountsecond > quotationcountfirst) {
			testcase.log(Status.PASS, "New quotation added successfully");
		} else {
			testcase.log(Status.WARNING, "New quotation not added");
			System.err.println("New quotation not added");
		}

		action.moveToElement(Add_job_pageobject.Qutationname).click(Add_job_pageobject.Qutationname).build().perform();

		Thread.sleep(3000);

	}

	// all activites (notes ,sms and email)

	public static void All_activites(ITestContext context) throws SQLException, Exception {
		
		
		
		PageFactory.initElements(driver, All_activities_pageobject.class);
		testcase = extents.createTest("All activities").assignCategory("Job Form Module");
		Thread.sleep(3000);

		
		
		
		
		All_activities_pageobject.allactivites.click();

		Thread.sleep(1000);

		All_activities_pageobject.showmore.click();
		Thread.sleep(2000);

		if (All_activities_pageobject.allactiviteshead.isDisplayed()) {
			testcase.log(Status.PASS, "All activities page opened");
		} else {
			testcase.log(Status.FAIL, "All activities page not opened");
			System.err.println("All activities page not opened");

		}

		List<WebElement> notelist = driver.findElements(
				By.xpath(" //*[@id='jobmodulesmodal']/div[2]/div/mat-tab-group/mat-tab-header/div[2]/div/div/div/div"));

		int count = notelist.size();

		if (count == 6) {
			
			testcase.log(Status.PASS, "All activities showing");
		} else {
			testcase.log(Status.FAIL, "All activities not showing");
		}

		for (WebElement activites : notelist) {
			String activitename = activites.getText();
			System.out.println("Activities: " + activitename);

			testcase.log(Status.INFO, "Activities: " + activitename);
		}

		All_activities_pageobject.notestag.click();
		Thread.sleep(2000);

		All_activities_pageobject.addnotesbtn.click();

		PageFactory.initElements(driver, Notes_pageobject.class);

		wait.until(ExpectedConditions.elementToBeClickable(Notes_pageobject.notestype));
		Thread.sleep(3000);

		Select select = new Select(Notes_pageobject.notestype);

		select.selectByVisibleText(notestype(context));
		
		Thread.sleep(1000);
		String notestype = select.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select notes type: " + notestype);
		
		
		
		

		boolean productSelected = false;
		String selectedProductName = null;

		Select productSelect = new Select(Notes_pageobject.product);

		// Example checks (adjust the text checks based on your app)
		if (Notes_pageobject.product.isEnabled()) {
		    List<WebElement> options = productSelect.getOptions();

		    // If dropdown has only 1 option like "Select" then skip
		    if (options != null && options.size() > 1) {

		        // pick index 1 but also validate its text
		        String optionText = options.get(1).getText();

		        if (optionText != null && !optionText.trim().isEmpty()
		                && !optionText.equalsIgnoreCase("Select")
		                && !optionText.equalsIgnoreCase("--Select--")) {

		            productSelect.selectByIndex(1);
		            selectedProductName = productSelect.getFirstSelectedOption().getText();
		            productSelected = true;

		            testcase.log(Status.INFO, "Select product: " + selectedProductName);
		        } else {
		            testcase.log(Status.INFO, "Product option is empty/default, continuing without product.");
		        }

		    } else {
		        testcase.log(Status.INFO, "No product options available, continuing without product.");
		    }
		} else {
		    testcase.log(Status.INFO, "Product dropdown disabled, continuing without product.");
		}


		
		
		Notes_pageobject.description.sendKeys(
				"BlindMatrix is the world’s leading software provider for companies that retail and manufacture Blinds, curtains, awnings, and shutters. BlindMatrix has users all over the world including the UK, US, Australia, Canada, New Zealand, South Africa, and many other countries.\r\n"
						+ "");
		testcase.log(Status.INFO, "Enter Description");

		String dateString = Notes_pageobject.date.getAttribute("value");

		System.out.println(dateString);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy h:mm a");

		try {
			// Parse the string to LocalDateTime
			LocalDateTime givenDateTime = LocalDateTime.parse(dateString, formatter);

			// Get current date & time
			LocalDateTime now = LocalDateTime.now(ZoneId.systemDefault());

			// Compare
			if (givenDateTime.isBefore(now)) {
				System.out.println("Given date/time is in the past." + givenDateTime);
			} else if (givenDateTime.isAfter(now)) {
				System.out.println("Given date/time is in the future." + givenDateTime);
			} else {
				System.out.println("Given date/time is exactly now!" + givenDateTime);
			}

		} catch (DateTimeParseException e) {
			System.out.println("Invalid date format: " + e.getMessage());
		}


		LocalFileDetector detector = new LocalFileDetector();
		String path1 = new File("src//main//resources//1624277123242 (1).png").getAbsolutePath();
		String path2 = new File("src//main//resources//Files//PiAI-QA-Toolkit.pdf").getAbsolutePath();
		String path3 = new File("src//main//resources//Files//SQl Querys.txt").getAbsolutePath();
		File file = detector.getLocalFile(path1);
		File file2 = detector.getLocalFile(path2);
		File file3 = detector.getLocalFile(path3);
		
		
		
		Notes_pageobject.upload.sendKeys(file.getAbsolutePath() + "\n" + file2.getAbsolutePath() + "\n" + file3.getAbsolutePath());

		testcase.log(Status.INFO, "Attachement added");
		Notes_pageobject.save.click();

		Thread.sleep(1000);
		captureToastAndScreenshot("Notes added successfully");
		testcase.log(Status.INFO, "Notes added from all activeties");

		Thread.sleep(2000);

		WebElement notesdesc1 = driver.findElement(By.xpath("(//*[@col-id='desc'])[2]/span/a/span/span"));

		action.moveToElement(notesdesc1).build().perform();

		if (notesdesc1.isDisplayed()) {
			testcase.log(Status.PASS, "Notes showing in all activities");
		} else {
			testcase.log(Status.FAIL, "Notes not showing in all activities");
			System.err.println("Notes not showing in all activities");
		}

		action.moveToElement(notesdesc1).click(notesdesc1).build().perform();

		Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(Notes_pageobject.editnotesheading));

		if (Notes_pageobject.editnotesheading.isDisplayed()) {
			testcase.log(Status.PASS, "Edit notes page opened from all activities");
		} else {
			testcase.log(Status.FAIL, "Edit notes page not opened from all activities");
			System.err.println("Edit notes page not opened from all activities");
		}

		Notes_pageobject.description.click();

		Notes_pageobject.description.clear();

		Notes_pageobject.description.sendKeys("Description updated from all activities page");

		testcase.log(Status.INFO, "Update the description from all activities page");
		
		Notes_pageobject.uploadview.click();
		Thread.sleep(2000);
		
		try {
			Notes_pageobject.editnoteimageview.click();
			testcase.log(Status.PASS, "Attached image showing Edit notes page from all activities");
//			System.out.println("Attached image showing Edit notes page from all activities");
	
		} catch (Exception e) {
			System.err.println("Attachment not showing in all activities");
			testcase.log(Status.FAIL, "Attachment Image not showing Edit notes page from all activities");
		}
		
		Notes_pageobject.editnotescloseview.click();
		Thread.sleep(1000);
		
		
		
		

		Notes_pageobject.save.click();

		Thread.sleep(4000);
		WebElement notesdesc = driver.findElement(By.xpath("(//*[@col-id='desc'])[2]/span/a/span/span"));
		
		wait.until(ExpectedConditions.visibilityOf(notesdesc));
		wait.until(ExpectedConditions.elementToBeClickable(notesdesc));
		
		WebElement attachment = driver.findElement(By.xpath("(//*[@col-id='attachmnettext'])[2]/span/p[1]"));

		action.moveToElement(attachment).click(attachment).build().perform();
		
		
		
		Thread.sleep(3000);
		try {
			Notes_pageobject.imageview.click();
			testcase.log(Status.PASS, "Attached image showing in all activities column section");
//			System.out.println("Attached image showing in all activities column section");
		} catch (Exception e) {
			
			try {
				Thread.sleep(2000);
				action.moveToElement(attachment).click(attachment).build().perform();
				Thread.sleep(3000);
				Notes_pageobject.imageview.click();
				testcase.log(Status.PASS, "Attached image showing in all activities column section");
			} catch (Exception e2) {
				System.err.println("Attachment not showing in all activities");
				testcase.log(Status.FAIL, "Attachment Image not showing in all activities");
			}	
			
		}
		
		Notes_pageobject.viewnxtslide.click();
		Thread.sleep(1000);
		
		try {
			Notes_pageobject.pdfview.click();
			testcase.log(Status.PASS, "PDF Attachment showing in all activities column section");
//			System.out.println("PDF Attachment showing in all activities column section");
		} catch (Exception e) {
//			System.err.println("PDF Attachment not showing in all activities");
			testcase.log(Status.FAIL, "PDF Attachment not showing in all activities");
		}
		
		
		
		Notes_pageobject.closeview.click();
		Thread.sleep(1000);
	
	

		captureToastAndScreenshot("Notes updated successfully");

		String notesdesc2 = driver.findElement(By.xpath("(//*[@col-id='desc'])[2]/span/a/span/span")).getText();

		if (notesdesc2.equals("Description updated from all activities page")) {
			testcase.log(Status.PASS, "Notes description updated successfully in all activities");
//			System.out.println("Notes description updated successfully in all activities");

		} else {
			testcase.log(Status.FAIL, "Notes description not updated in all activities");
			System.err.println("Notes description not updated in all activities");
		}
		wait.until(ExpectedConditions.visibilityOf(All_activities_pageobject.smstag));
wait.until(ExpectedConditions.elementToBeClickable(All_activities_pageobject.smstag));

		All_activities_pageobject.smstag.click();

		Thread.sleep(2000);
		
		try {

			All_activities_pageobject.addsmsbtn.click();

			Thread.sleep(2000);

			List<WebElement> customercount = driver
					.findElements(By.xpath("//*[@id='newSmsComposePage']/div[2]/div/div[2]/span[2]"));

			int customercountnumber = customercount.size();

			WebElement customercountnumber1 = driver.findElement(
					By.xpath("(//*[@id='newSmsComposePage']/div[2]/div/div[2]/span[2])[1]"));

			String customercounttext = customercountnumber1.getText();
			System.out.println("Showing Customer name: " + customercounttext);
			action.moveToElement(customercountnumber1).build().perform();
			Thread.sleep(1000);

			action.moveToElement(customercountnumber1).click(customercountnumber1).build().perform();
			Thread.sleep(2000);
			
			
			
			
			All_activities_pageobject.usetemplete.click();
			Thread.sleep(2000);
			
			All_activities_pageobject.templete1.click();
			
			
			Thread.sleep(1000);
			try {
				All_activities_pageobject.templete1cancel.click();

			} catch (Exception e) {
				// TODO: handle exception
			}
					
			All_activities_pageobject.sendbtn.click();
			
			Thread.sleep(3000);
			captureToastAndScreenshot("SMS sent successfully");
		} catch (Exception e) {
			All_activities_pageobject.Buycredits.click();
			Thread.sleep(2000);
			All_activities_pageobject.infookaybtn.click();
			testcase.log(Status.INFO, "SMS balance is low, clicked on buy credits and handled the popup");
		}
		
		
		
		
		

		
		
		
		
		
		
		
		
		

		All_activities_pageobject.closebtnallactivities.click();

		Thread.sleep(2000);

		if (productSelected) {

		    Thread.sleep(3000);
		    All_activities_pageobject.firstarrowcolumn.click();
		    testcase.log(Status.INFO, "Click on the first arrow to expand the product details");

		    Thread.sleep(2000);

		    action.moveToElement(All_activities_pageobject.productimage)
		          .click(All_activities_pageobject.productimage)
		          .build().perform();

		    testcase.log(Status.INFO, "Click on the product image to open the product details page");
		    Thread.sleep(2000);

		    if (All_activities_pageobject.imagepage.isDisplayed()) {
		        testcase.log(Status.PASS, "Product image came from all activities notes section");
		    } else {
		        testcase.log(Status.FAIL, "Product details page not opened");
		    }

		    String screenshotPath = captureScreenshot(driver, "Product_details_page");
		    testcase.pass("Product image page screenshot",
		            MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

		    All_activities_pageobject.closeimagepopup.click();

		    Thread.sleep(2000);
		    All_activities_pageobject.firstarrowcolumn.click();
		    testcase.log(Status.INFO, "Click on the first arrow to collapse the product details");

		} else {
		    testcase.log(Status.SKIP, "Product not selected/available, skipping product image verification.");
		}

	}
	
	
	
	public static void description_column() throws InterruptedException {
		PageFactory.initElements(driver, Add_job_pageobject.class);
		testcase = extents.createTest("Description column").assignCategory("Job Form Module");
		Thread.sleep(4000);
//		Add_job_pageobject.descrcolumnbtn.click();
		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.descrcolumnbtn));
		wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.descrcolumnbtn));
		Add_job_pageobject.descrcolumnbtn.click();
//		action.moveToElement(Add_job_pageobject.descrcolumnbtn).click(Add_job_pageobject.descrcolumnbtn).build().perform();
		
		
		List<String> uncheckedLabels = new ArrayList<>();
		Thread.sleep(2000);
		By allCheckboxes = By.cssSelector("div.parent_defltvew input[type='checkbox']");

		List<WebElement> inputs = driver.findElements(allCheckboxes);

		for (WebElement input : inputs) {
		    String value = input.getAttribute("value"); // e.g. perunit, netprice
		    String labelText = input.findElement(By.xpath("following-sibling::label[1]")).getText().trim();
		    boolean selected = input.isSelected();
		    if (!selected) {
		        uncheckedLabels.add(labelText);
		    }

//		    System.out.println(labelText + "  (" + value + ")  selected=" + selected);
		}
		
		
	//select the unchecked checkbox
	for (String text: uncheckedLabels) {
		//scroll
		
		
		WebElement label = driver.findElement(By.xpath("//label[normalize-space()='"+text+"']//preceding::input[1]"));
		javascript.executeScript("arguments[0].scrollIntoView(true);", label);
		
		label.click();
		
		Thread.sleep(3000);
		
		
		action.moveToElement(Add_job_pageobject.descrcolumnbtn).click(Add_job_pageobject.descrcolumnbtn).build().perform();
		
		
	}

//	String label=uncheckedLabels.get(0);
	
	action.moveToElement(Add_job_pageobject.secondcolumn).clickAndHold(Add_job_pageobject.secondcolumn).build().perform();
	action.moveToElement(Add_job_pageobject.firstcolumn).release(Add_job_pageobject.firstcolumn).build().perform();
	testcase.log(Status.INFO, "Drag and drop the description column to first column");
	
	
		
	
		

	}
	

//add task
	public static void Add_new_task() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Add_job_pageobject.class);
		testcase = extents.createTest("Add new task").assignCategory("Job Form Module");
		Thread.sleep(3000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.task));
			Add_job_pageobject.task.click();
			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.plustask));
			Add_job_pageobject.plustask.click();
			testcase.log(Status.INFO, "Click task plus button to open add task page");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.task));
			Add_job_pageobject.task.click();
			wait.until(ExpectedConditions.elementToBeClickable(Add_job_pageobject.plustask2));
			Add_job_pageobject.plustask2.click();
			testcase.log(Status.INFO, "Click task plus button to open add task page");

		}
		testcase.log(Status.INFO, "Click task plus button to open add task page");

		Thread.sleep(3000);
		Task_module.Add_task.add_task();

		Thread.sleep(2000);
		if (Add_job_pageobject.tasklist1.isDisplayed()) {
			System.out.println("New task added successfully***");
			testcase.log(Status.PASS, "New task added successfully: ");
		} else {
			testcase.log(Status.FAIL, "New task not added");
		}

	}

	private static Properties loadDateExpectations() {
		Properties props = new Properties();
		File file = new File("src\\main\\resources\\Existingdataes.properties");
		if (!file.exists()) {
			return props;
		}
		try (FileInputStream fis = new FileInputStream(file)) {
			props.load(fis);
		} catch (IOException e) {
			if (testcase != null) {
				testcase.log(Status.WARNING, "Unable to load expected job date values: " + e.getMessage());
			}
		}
		return props;
	}

	private static String normalize(String value) {
		return value == null ? "" : value.trim();
	}

	private static boolean isBlank(String value) {
		return normalize(value).isEmpty();
	}

	private static LocalDate parseToLocalDate(String value) {
		if (isBlank(value)) {
			return null;
		}
		for (DateTimeFormatter formatter : SUPPORTED_DATE_FORMATS) {
			try {
				return LocalDate.parse(value.trim(), formatter);
			} catch (DateTimeParseException ignore) {
			}
		}
		return null;
	}

	private static boolean datesMatch(String first, String second) {
		if (isBlank(first) && isBlank(second)) {
			return true;
		}
		LocalDate firstDate = parseToLocalDate(first);
		LocalDate secondDate = parseToLocalDate(second);
		if (firstDate != null && secondDate != null) {
			return firstDate.isEqual(secondDate);
		}
		return normalize(first).equalsIgnoreCase(normalize(second));
	}

	private static String trySelectingProductionDueDate() throws InterruptedException {
		String before = Add_job_pageobject.duedate.getAttribute("value");
		try {
			Add_job_pageobject.duedate.click();
			Thread.sleep(1000);
			try {
				Add_job_pageobject.selectcurrentdate.click();
			} catch (Throwable e) {
				Add_job_pageobject.selectedcurrentdate.click();
			}
			Thread.sleep(500);
		} catch (Exception e) {
			if (testcase != null) {
				testcase.log(Status.WARNING, "Unable to pick production due date: " + e.getMessage());
			}
		}
		String after = Add_job_pageobject.duedate.getAttribute("value");
		if (!normalize(after).equals(normalize(before)) && testcase != null) {
			testcase.log(Status.INFO, "Production due date picked from calendar => " + after);
		}
		return after;
	}

}
