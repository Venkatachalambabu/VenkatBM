package Job_form;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Set;

import javax.swing.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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
import Add_customer_scenario.Add_customer_info;
//import Appointment_Module.New_Appointment_Page_Object;
import Initilaizer.ConfigReader;
//import Add_customer_scenario.Contact_comparison_info_pageobject;
import Initilaizer.login_the_page;
import java.time.Duration;
import java.time.LocalDate;

public class Add_Job extends Add_customer_info {

	public static List<String> jobinfoshow = new ArrayList<String>();
	public static List<String> contactinfoinput = new ArrayList<String>();
	static JavascriptExecutor js = (JavascriptExecutor) driver;

	public static List<String> orderstatusestring = new ArrayList<>();

	// Local helper mirroring Add_customer_info.waitForLoaderToDisappear
	private static void waitForLoaderToDisappear(WebDriverWait wait) {
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
		} catch (Exception ignore) {
		}
		try {
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		} catch (Exception ignore) {
		}
	}

	// add job globally

	public static void open_the_Creat_job_page_from_contact_module() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Add_Customer_pageobject.class);

		Thread.sleep(3000);
		try {

			// wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.more));
			Add_Customer_pageobject.more.click();
			// wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.contacts));
			Thread.sleep(4000);
			Actions contactclick = new Actions(driver);
			contactclick.moveToElement(Add_Customer_pageobject.contacts).click(Add_Customer_pageobject.contacts).build()
					.perform();
			Thread.sleep(4000);
		} catch (Throwable e) {
			// TODO: handle exception
		}

		PageFactory.initElements(driver, Add_job_pageobject.class);

		testcase = extents.createTest("Open_the_Creat_job_page_from_contact_module").assignCategory("Job Form Module");

		Thread.sleep(3000);
		try {
			// wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.holder));
			Actions action5 = new Actions(driver);
			action5.moveToElement(Add_job_pageobject.holder).click(Add_job_pageobject.holder).build().perform();
			testcase.log(Status.INFO, "Click the three dot button");
		} catch (Throwable e) {
			Thread.sleep(3000);
			// wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.holder));
			Actions action5 = new Actions(driver);
			action5.moveToElement(Add_job_pageobject.holder).click(Add_job_pageobject.holder).build().perform();
			testcase.log(Status.INFO, "Click the three dot button");
		}

		Thread.sleep(2000);
		// wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.addjobbtn));
		Actions action4 = new Actions(driver);
		action4.moveToElement(Add_job_pageobject.addjobbtn).click(Add_job_pageobject.addjobbtn).perform();
		testcase.log(Status.INFO, "After click three dot Click add job field ");
		Thread.sleep(3000);

		try {
			// wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.chooseaccount));

			Select selectaccount = new Select(Add_job_pageobject.chooseaccount);
			selectaccount.selectByIndex(0);
			Thread.sleep(1000);
			// wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.accountproceed));

			Add_job_pageobject.accountproceed.click();
			Thread.sleep(1000);
			// wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.accountproceed));
			selectaccount.selectByIndex(1);
			Thread.sleep(1000);
			Add_job_pageobject.accountproceed.click();
			Thread.sleep(1000);
			selectaccount.selectByIndex(2);
			Thread.sleep(1000);
			Add_job_pageobject.accountproceed.click();
			Thread.sleep(1000);
			selectaccount.selectByIndex(3);
			Thread.sleep(1000);
			Add_job_pageobject.accountproceed.click();
			Thread.sleep(1000);
		} catch (Throwable e) {
			// TODO: handle exception
		}

		testcase.log(Status.INFO, "After click three dot Click add job field ");
		Thread.sleep(3000);

		String jobtitle = "Jobs";
		if (driver.getTitle().equals(jobtitle)) {
			testcase.log(Status.PASS, "switch to contact page to job page-job title: " + driver.getTitle());
		} else {
			testcase.log(Status.FAIL, "Job title not matched");
		}

		try {
			String jobheadings = "Create Job";
			if (Add_job_pageobject.jobpageheading.getText().equals(jobheadings)) {
				testcase.log(Status.PASS, "Successfully create job page viewed");
			} else {
				testcase.log(Status.FAIL, "create job not viewed");
			}
		} catch (Throwable e) {
			Select selectaccount = new Select(Add_job_pageobject.chooseaccount);
			selectaccount.selectByIndex(1);
			Thread.sleep(1000);
			// wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.accountproceed));

			Add_job_pageobject.accountproceed.click();
		}

		File f = new File("src//main//resources//Add_conatct2.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop4 = new Properties();
		prop4.load(fis);

		// Select selectlayout=new Select(Add_job_pageobject.chooselayout);
		// selectlayout.selectByVisibleText("Test");
		// log.info("select the layout 'test'.");
		//
		Thread.sleep(2000);
		//
		Thread.sleep(6000);

		// wait.until(ExpectedConditions.visibilityOf(Create_job_pageobject.companyname));

		PageFactory.initElements(driver, Create_job_pageobject.class);
		jobinfoshow.add(Create_job_pageobject.companyname.getAttribute("value"));

		jobinfoshow.add(Create_job_pageobject.salutation.getText() + " ");

		jobinfoshow.add(Create_job_pageobject.firstname.getAttribute("value"));
		jobinfoshow.add(Create_job_pageobject.lastname.getAttribute("value"));
		jobinfoshow.add(Create_job_pageobject.phone.getAttribute("value"));
		jobinfoshow.add(Create_job_pageobject.mobile.getAttribute("value"));
		jobinfoshow.add(Create_job_pageobject.email.getAttribute("value"));

		jobinfoshow.add(Create_job_pageobject.address1.getAttribute("value"));

		jobinfoshow.add(Create_job_pageobject.address2.getAttribute("value"));
		jobinfoshow.add(Create_job_pageobject.city.getAttribute("value"));

		try {
			jobinfoshow.add(Create_job_pageobject.state.getAttribute("value"));

		} catch (Throwable e) {
			jobinfoshow.add(Create_job_pageobject.selectstate.getText());
		}

		jobinfoshow.add(Create_job_pageobject.zipcode.getAttribute("value"));
		// Select select6 = new Select(Create_job_pageobject.country);
		// jobinfoshow.add(select6.getFirstSelectedOption().getText());

		testcase.log(Status.INFO, "get the infomation" + jobinfoshow);

		String companynamestring = prop4.getProperty("companyname").replaceAll("[^0-9]", "");
		int companynameInt = Integer.parseInt(companynamestring);
		companynameInt--;
		String companyname = prop4.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companynameInt);

		String firstnamestring = prop4.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt--;
		String firstname = prop4.getProperty("firstname").replaceAll("[0-9]", "") + String.format("%02d", firstnameInt);

		String lastnamestring = prop4.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt--;
		String lastname = prop4.getProperty("lastname").replaceAll("[0-9]", "") + String.format("%02d", lastnameInt);

		contactinfoinput.add((companyname.substring(0, 1).toUpperCase()) + ((companyname.substring(1))));
		contactinfoinput.add(propertyfile().getProperty("salutation"));
		contactinfoinput.add((firstname.substring(0, 1).toUpperCase()) + ((firstname.substring(1))));
		contactinfoinput.add((lastname.substring(0, 1).toUpperCase()) + ((lastname.substring(1))));
		contactinfoinput.add(propertyfile().getProperty("phoneno"));
		contactinfoinput.add(propertyfile().getProperty("mobileno"));
		contactinfoinput.add(propertyfile().getProperty("email"));

		contactinfoinput.add(propertyfile().getProperty("address1zip"));
		contactinfoinput.add(propertyfile().getProperty("address2zip"));
		contactinfoinput.add(propertyfile().getProperty("cityzip"));
		contactinfoinput.add(propertyfile().getProperty("state"));
		contactinfoinput.add(propertyfile().getProperty("zipcode"));
		// contactinfoinput.add(propertyfile().getProperty("country"));

		System.out.println(contactinfoinput);

		System.out.println(jobinfoshow);

		int x = contactinfoinput.size();

		for (int i = 0; i <= x - 1; i++) {
			if (contactinfoinput.get(i).equals(jobinfoshow.get(i))) {

				testcase.log(Status.PASS, contactinfoinput.get(i) + "----" + jobinfoshow.get(i));
			} else {

				testcase.log(Status.FAIL, "not matched" + contactinfoinput.get(i) + "----" + jobinfoshow.get(i));
			}
		}

		if ((Create_job_pageobject.firstname.getAttribute("value") + " "
				+ Create_job_pageobject.lastname.getAttribute("value") + "-"
				+ Create_job_pageobject.companyname.getAttribute("value"))
				.equals(Add_job_pageobject.jobpagetitle.getAttribute("value"))) {
			// testcase.log(Status.PASS,
			// "Company title matched with given details" +
			// Add_job_pageobject.jobpagetitle.getAttribute("value"));
		} else {
			// testcase.log(Status.FAIL, "Company title * not matched with given details"
			// + Add_job_pageobject.jobpagetitle.getAttribute("value"));
		}

		Thread.sleep(3000);

		// wait.until(ExpectedConditions.visibilityOf(Create_job_pageobject.salutation));

		PageFactory.initElements(driver, Create_job_pageobject.class);

		Thread.sleep(2000);

		js.executeScript("arguments[0].scrollIntoView(true);", Create_job_pageobject.salutation);

		Create_job_pageobject.salutation.click();
		Thread.sleep(4000);
		List<WebElement> Rolelist = driver
				.findElements(By.xpath("(//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option)"));
		Rolelist.get(Rolelist.size() - 1).click();

		Thread.sleep(2000);

		if (Create_job_pageobject.firstname.getAttribute("value").isEmpty()) {
			testcase.log(Status.INFO, "First name field is empty we should enter the first name");
			Create_job_pageobject.firstname.sendKeys("santhosh");
		} else {

			testcase.log(Status.SKIP, "First name field is *not empty");

		}

		if (Create_job_pageobject.lastname.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "last name field is empty we should enter the last name");
			Create_job_pageobject.lastname.sendKeys("santhosh");
		} else {

			testcase.log(Status.SKIP, "last name field is *not empty");
		}

		if (Create_job_pageobject.address1.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, " Address1 field is empty we should enter the address1");
			Create_job_pageobject.address1.sendKeys("sanfransic");
		} else {

			testcase.log(Status.SKIP, "Address1 field is not empty");
		}

		if (Create_job_pageobject.phone.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "Phone field is empty the photo no");
			Create_job_pageobject.phone.sendKeys("00101010");
		} else {

			testcase.log(Status.SKIP, "phone field is not empty");
		}

		if (Create_job_pageobject.address2.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "Address2 field is empty we should enter the address2");
			Create_job_pageobject.address2.sendKeys("united kingdom");
		} else {

			testcase.log(Status.SKIP, "Address2 field is not a empty");
		}
		if (Create_job_pageobject.mobile.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "Mobile field is empty we should enter the mobile no");
			Create_job_pageobject.mobile.sendKeys("97868");
		} else {

			testcase.log(Status.SKIP, "mobile field is not a empty");
		}

		if (Create_job_pageobject.email.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "Email fields is empty we should  enter the mail");
			Create_job_pageobject.email.sendKeys("santy@gmila.com");
		} else {

			testcase.log(Status.SKIP, "email fiels is *not empty");
		}

		if (Create_job_pageobject.city.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "Town/City field is empty enter the city");
			Create_job_pageobject.city.sendKeys("dertr");
		} else {

			testcase.log(Status.SKIP, "City field is *not empty");
		}

		if (Create_job_pageobject.zipcode.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "Zipcode is empty enter the zipcode");
			Create_job_pageobject.zipcode.sendKeys("Gu16 7h4");
			Thread.sleep(1000);

			// Create_job_pageobject.zipcodesearch.click();
			Thread.sleep(2000);
		} else {

			testcase.log(Status.SKIP, "Zipcode filed is *not empty");
		}

		if (Create_job_pageobject.source.getText().equals("Select")) {

			testcase.log(Status.INFO, "Zipcode is empty enter the zipcode");
			Create_job_pageobject.source.click();
			Create_job_pageobject.selectsource.click();

			Thread.sleep(2000);
		} else {

			testcase.log(Status.SKIP, "Source field show the desierd,selected value");
		}

		if (Create_job_pageobject.customerref.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "customeref filed is empty we should enter the cusomer ref");
			Create_job_pageobject.customerref.sendKeys("tn5656");
		} else {

			testcase.log(Status.SKIP, "customerref feild  is  Not empty");
		}

		if (Create_job_pageobject.additionalref.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "additionalref filed is empty  we should enter the additional ref");
			Create_job_pageobject.additionalref.sendKeys("sir123");
		} else {

			testcase.log(Status.SKIP, "additionalref feild  is  Not empty");
		}

		Thread.sleep(5000);

		try {
			Create_job_pageobject.account_Manager.click();
			List<WebElement> Listvalue = driver.findElements(By.xpath("//*[@id='account_manager']//option"));
			Listvalue.get(Listvalue.size() - 1).click();
			Create_job_pageobject.Save_Assign.click();

		} catch (Exception e) {

			Thread.sleep(7000);
		}
		Thread.sleep(3000);

		// Create_job_pageobject. number_job.sendKeys("9878745678");
		// Thread.sleep(5000);

		if (Create_job_pageobject.statusnotes.getAttribute("value").isEmpty()) {

			testcase.log(Status.INFO, "statusnotes filed is empty  we should enter the statusnotes");
			Create_job_pageobject.statusnotes.sendKeys("sirtmhtty");
		} else {

			testcase.log(Status.SKIP, "statusnotes feild  is  Not empty");
		}

		try {
			if (Create_job_pageobject.checkbox5.isSelected()) {

				testcase.log(Status.INFO, "checkbox5 is already selected");
			} else {

				testcase.log(Status.SKIP, "checkbox5 is not selected");
				Create_job_pageobject.checkbox5.click();

			}

			if (Create_job_pageobject.checkbox4.isSelected()) {

				testcase.log(Status.INFO, "checkbox4 is already selected");
			} else {

				testcase.log(Status.SKIP, "checkbox4 is not selected");
				Create_job_pageobject.checkbox4.click();

			}

		} catch (Throwable e) {
			testcase.log(Status.WARNING, "checkbox field is not there");
		}

		// String actualString = selct2.getFirstSelectedOption().getText();
		// List<WebElement> defaul = selct2.getOptions();
		// String deString = defaul.get(0).getText();
		//
		// if (actualString.equals(deString)) { //ORGANNISATION select issue commented
		// selct2.selectByIndex(0);
		// }
		// testcase.log(Status.INFO, "Select the organisation");

		Select selct3 = new Select(Create_job_pageobject.createdby);
		String actualString1 = selct3.getFirstSelectedOption().getText();
		List<WebElement> default1 = selct3.getOptions();
		String deString1 = default1.get(0).getText();
		testcase.log(Status.INFO, "createdby shown: " + actualString1);
		String jobrefno = Add_job_pageobject.jobrefno.getAttribute("value");
		if (jobrefno.isEmpty()) {

			testcase.log(Status.INFO, "jobrefno not created before save");
		} else {

		}

		// try {
		// Create_job_pageobject.multiline.sendKeys("Check the bug");
		//
		// } catch (NoSuchElementException e) {
		// // TODO: handle exception
		// }
		Thread.sleep(7000);
		Add_job_pageobject.savebtn.click();
		testcase.log(Status.INFO, "Click the hole save button");
		Thread.sleep(8000);
		// wait.until(ExpectedConditions.visibilityOf( Add_job_pageobject.jobrefno));

		String jobrefno2 = Add_job_pageobject.jobrefno.getAttribute("value");
		if (jobrefno2.isEmpty()) {
			testcase.log(Status.FAIL, "jobrefno not created");
		} else {

			testcase.log(Status.PASS, "jobref number generated after save the job jobrefno: " + jobrefno2);
		}

		// Add_job_pageobject.contactinfobtn.click();
		// Thread.sleep(2000);
		// Add_job_pageobject.contactinfobtn.click();
	}

	public static void move_account() throws InterruptedException {

		PageFactory.initElements(driver, Add_job_pageobject.class);
		Thread.sleep(5000);
		String oldwindow = driver.getWindowHandle();
		Add_job_pageobject.options.click();
		Thread.sleep(1000);
		Actions actions = new Actions(driver);
		actions.moveToElement(Add_job_pageobject.viewaccount).click(Add_job_pageobject.viewaccount).build().perform();
		Set<String> handle = driver.getWindowHandles();

		for (String newwindow : handle) {
			driver.switchTo().window(newwindow);
		}

		Thread.sleep(5000);
	}

	public static void job_date_validation() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_job_pageobject.class);

		// Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.dates));

		testcase = extents.createTest("Jobpage_date_validation & check invoice status")
				.assignCategory("Job Form Module");

		Add_job_pageobject.dates.click();
		Thread.sleep(3000);

		try {
			Actions dateaction = new Actions(driver);
			dateaction.moveToElement(Add_job_pageobject.datesshow).click(Add_job_pageobject.datesshow).build()
					.perform();

		} catch (Throwable e) {
			Add_job_pageobject.datesshow.click();
			// Thread.sleep(3000);
		}

		String invoiceno = Add_job_pageobject.invoiceno.getAttribute("value");
		if (invoiceno.isEmpty()) {

			testcase.log(Status.PASS, "invoice not created based on the job status");
		} else {

			testcase.log(Status.FAIL, "invoice number generated-invoice no: " + invoiceno);
		}

		// order date validation

		String orderdatebefore = Add_job_pageobject.orderdate.getAttribute("value");

		Select select5 = new Select(Add_job_pageobject.jobstatus);
		String jobstatus = select5.getFirstSelectedOption().getText();
		if (jobstatus.equalsIgnoreCase("Order")) {
			if (orderdatebefore.isEmpty()) {
				System.out.println("order date field is empty");
				testcase.log(Status.PASS, "order date field is empty");
			} else {
				String orderdate = Add_job_pageobject.orderdate.getAttribute("value");
				System.out.println("*order date create before order stage moved  Order date:" + orderdate);
				testcase.log(Status.FAIL, "*order date create before order stage moved  Order date:" + orderdate);
			}

		} else {

			testcase.log(Status.INFO, "job status not in order stage(" + jobstatus
					+ ") that why we change to order stage the create order date");
			Select select = new Select(Add_job_pageobject.jobstatus);

			try {
				String orderstatus = orderstatusestring.get(0);

				select.selectByVisibleText(orderstatus);
			} catch (Exception e) {
				select.selectByVisibleText("Agent Order");
			}

//			select.selectByVisibleText("Order");
			testcase.log(Status.INFO, "job status change to order");
			Thread.sleep(1000);
			String orderdateafter = Add_job_pageobject.orderdate.getAttribute("value");
			if (orderdateafter.isEmpty()) {
				testcase.log(Status.FAIL, "order date field is empty after order stage");
			} else {

				testcase.log(Status.PASS, "order date create after move to order stage" + orderdateafter);
			}
		}
		String orderdateafter = Add_job_pageobject.orderdate.getAttribute("value");

		DateFormat dateFormat = new SimpleDateFormat("MM-dd-yyyy");
		Date date = new Date();
		String currentdate = dateFormat.format(date);
//
//		if ((createddate == currentdate) && (orderdateafter == currentdate) && (invoicedateafter == currentdate)) {
//			testcase.log(Status.PASS, "Created date,order date&invoice date same" + createddate);
//		}
//		Add_job_pageobject.duedate.click();
//		// Thread.sleep(1000);
//		try {
//			Thread.sleep(2000);
//			Add_job_pageobject.selectcurrentdate.click();
//		} catch (Throwable e) {
//			Thread.sleep(2000);
//			Add_job_pageobject.selectedcurrentdate.click();

//		}
		String duedate = Add_job_pageobject.duedate.getAttribute("value");

		testcase.log(Status.INFO, "Due date selected " + duedate);

		File f2 = new File("src//main//resources//Price_calcualtion//Orderitemprice.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);

		String productduedate = prop4.getProperty("duedate");

		if (duedate.equals(productduedate)) {
			testcase.log(Status.PASS,
					"Due date matched with product due date " + productduedate + " & selected due date is " + duedate);
		} else {
			testcase.log(Status.FAIL, "Due date not matched with product due date " + productduedate
					+ " & selected due date is " + duedate);
		}

		// Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.orderdate));
		Add_job_pageobject.orderdate.click();
		Thread.sleep(1000);
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ENTER).perform();

//		Select select2 = new Select(Add_job_pageobject.orderstatus);

//		testcase.log(Status.INFO, "Order status change to Ordered-"+orderstatus);
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_job_pageobject.savebtn));
		Add_job_pageobject.savebtn.click();
		testcase.log(Status.INFO, "After change the job status ,Click the hole save button");

		Thread.sleep(4000);
		
		
		

	}

	// ----------------------------------------

	public static void job_status_orderstage() throws NumberFormatException, IOException, InterruptedException {
		// 1) Read JobStatus.properties and collect only stage=2 statuses
		File jobStatusFile = new File("src\\main\\resources\\SQL_Tables\\JobStatus.properties");

		Map<String, Integer> statusStageMap = new LinkedHashMap<String, Integer>();
		List<String> orderStatuses = new ArrayList<String>();

		BufferedReader br = new BufferedReader(new FileReader(jobStatusFile));
		try {
			String line;
			while ((line = br.readLine()) != null) {
				line = line.trim();
				if (line.isEmpty() || line.startsWith("#")) {
					continue;
				}

				int idx = line.indexOf('=');
				if (idx <= 0)
					continue;

				String name = line.substring(0, idx).trim(); // e.g. "Order"
				String stage = line.substring(idx + 1).trim(); // "1","2","3"

				int stageInt = Integer.parseInt(stage);
				statusStageMap.put(name, stageInt);

				if (stageInt == 2) { // <-- order stage
					orderStatuses.add(name.trim().replaceAll("_+", " "));
				}
			}
		} finally {
			br.close();
		}

//		System.out.println("Order-stage statuses: " + orderStatuses);

		// 2) Get Job Status dropdown and Order date input
		WebElement jobStatusElement = driver.findElement(By.xpath("(//*[@id='dynamicAboveSelect'])[1]")); // Job Status
																											// dropdown
		Select jobStatusSelect = new Select(jobStatusElement);

		WebElement orderDateInput = driver
				.findElement(By.xpath("//*[normalize-space(text())='Order date']//following::input[1]"));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		// 3) For each order-stage status: select it and check Order date is populated
		for (String orderStatus : orderStatuses) {

			// make sure status exists in UI
			boolean presentInUi = jobStatusSelect.getOptions().stream().map(WebElement::getText).map(String::trim)
					.anyMatch(t -> t.equals(orderStatus));

			if (!presentInUi) {
				System.out.println("Skipping (not in UI): " + orderStatus);
				continue;
			}

//		    System.out.println("Checking order status: " + orderStatus);

			// select status
			jobStatusSelect.selectByVisibleText(orderStatus);
			orderstatusestring.add(orderStatus);
			// wait for Order date to become non-empty

			try {
				wait.until(d -> {
					String val = orderDateInput.getAttribute("value");
					return val != null && !val.trim().isEmpty();
				});

				String dateValue = orderDateInput.getAttribute("value");
//		        System.out.println("✅ Order date set for '" + orderStatus + "': " + dateValue);
				testcase.log(Status.PASS, "Order date populated for status '" + orderStatus + "'");
			} catch (TimeoutException e) {
				String currentVal = orderDateInput.getAttribute("value");
//		        System.out.println("❌ Order date NOT set for '" + orderStatus + "', value='" + currentVal + "'");
				testcase.log(Status.FAIL, "Order date NOT populated for status '" + orderStatus + "'");
			}

			jobStatusSelect.selectByVisibleText("Lead"); // reset to non-order status");
			Thread.sleep(2000);

		}
		System.out.println("Checked order status: " + orderstatusestring);

	}

	public static void verifiled__Existing_contacts(ITestContext context) throws Exception {
		PageFactory.initElements(driver, Adding_additional_contacts_Object.class);
		testcase = extents.createTest("Verifiled__Existing_Contacts").assignCategory("Job Form Module");
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.plusicon)).click();
		testcase.log(Status.INFO, "Click the plus icon");

		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.add_Job)).click();
		testcase.log(Status.INFO, "Click the Add Job button");

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.create_Job_Text));

		String value = Adding_additional_contacts_Object.create_Job_Text.getText();

		if (value.trim().equalsIgnoreCase("Create Job")) {

			testcase.log(Status.PASS, "Created New Job");

		} else {

			testcase.log(Status.FAIL, " verifiled__Existing_contacts failed");
		}

		// File file = new File("src\\main\\resources\\Existingdataes.properties");
		// FileInputStream fis1 = new FileInputStream(file);
		//
		// Properties prop1 = new Properties();
		// prop1.load(fis1);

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
		Properties prop1 = new Properties();
		prop1.load(fisenv);

		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.search_Contact)).click();
		testcase.log(Status.INFO, "Click the search contact field");
		Adding_additional_contacts_Object.search_Contact.sendKeys(prop1.getProperty("companyname"));
		// Wait for one of the selectable contact options to be clickable

		Thread.sleep(2000);
		String screenshotPath = captureScreenshot(driver, "Contact Search");
		testcase.pass("Contact Search", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.select_the_contact1))
					.click();
			testcase.log(Status.INFO, "Select the existing contact");
		} catch (Exception e) {
			wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.select_the_contact))
					.click();
			testcase.log(Status.INFO, "Select the existing contact");

		}
Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.first_Name));

		// Check first name and last name fields and correct value set from propertyfile

		String job_Page_First_Name = Adding_additional_contacts_Object.first_Name.getAttribute("value");
		String job_Page_Last_Name = Adding_additional_contacts_Object.last_Name.getAttribute("value");

		if (job_Page_First_Name.isEmpty()) {
//			Adding_additional_contacts_Object.first_Name.clear();
			Adding_additional_contacts_Object.first_Name.sendKeys(Keys.CONTROL + "a");
			Adding_additional_contacts_Object.first_Name.sendKeys(Keys.DELETE);
			
			Adding_additional_contacts_Object.first_Name.sendKeys(prop1.getProperty("firstname"));
			job_Page_First_Name = prop1.getProperty("firstname");
			testcase.log(Status.INFO, "First name empty -> set default 'Firstname1'");
		} else {
			testcase.log(Status.INFO, "Get the first name:" + job_Page_First_Name);
		}

		if (job_Page_Last_Name.isEmpty()) {

//			Adding_additional_contacts_Object.last_Name.clear();
			Adding_additional_contacts_Object.last_Name.sendKeys(Keys.CONTROL + "a");
			Adding_additional_contacts_Object.last_Name.sendKeys(Keys.DELETE);
			Adding_additional_contacts_Object.last_Name.sendKeys(prop1.getProperty("lastname"));
			job_Page_Last_Name = prop1.getProperty("lastname");
			testcase.log(Status.INFO, "Last name empty -> set default 'lastname1'");
		} else {
			testcase.log(Status.INFO, "Get the last name:" + job_Page_Last_Name);
		}

		String job_Page_company_Name = Adding_additional_contacts_Object.company_Name.getAttribute("value");
		testcase.log(Status.INFO, "Get the company name:" + job_Page_company_Name);
		// wait.until(ExpectedConditions.attributeToBeNotEmpty(Adding_additional_contacts_Object.zipcode,
		// "value"));
		String job_Page_Zipcode = Adding_additional_contacts_Object.zipcode.getAttribute("value");
		testcase.log(Status.INFO, "Get the zipcode:" + job_Page_Zipcode);
		String job_Page_Address2 = Adding_additional_contacts_Object.Address2.getAttribute("value");
		testcase.log(Status.INFO, "Get the address2:" + job_Page_Address2);
		String job_Page_Address1 = Adding_additional_contacts_Object.Address1.getAttribute("value");
		testcase.log(Status.INFO, "Get the address1:" + job_Page_Address1);
		String job_Page_Account_Type = "";

		String allValues = Adding_additional_contacts_Object.account_type.getText();
		// Output: Domestic Contract Trade ECommerce Test
		// Split by space or newline
		String[] values = allValues.split("\\s+");
		// Loop or pick directly
		for (String val : values) {
			if (val.equalsIgnoreCase("Trade")) {
				job_Page_Account_Type = val;
				break;
			}
		}

		testcase.log(Status.INFO, "Get the Account Type:" + job_Page_Account_Type);

		if (prop1.getProperty("companyname").trim().equalsIgnoreCase(job_Page_company_Name)) {
			testcase.log(Status.PASS, "Successfully verified: CompanyName is the same as in the existing contact");
		}

		String FnameVerifystr = prop1.getProperty("firstname");

		// Compare First Name only if present and non-empty; else already reported
		if (job_Page_First_Name != null && !job_Page_First_Name.trim().isEmpty()) {
			if (FnameVerifystr.trim().equalsIgnoreCase(job_Page_First_Name.trim())) {
				testcase.log(Status.PASS,
						"Successfully verified: FirstName is the same as the in the existing contact");
			} else {
				testcase.log(Status.FAIL,
						"FirstName mismatch. Expected: " + FnameVerifystr + ", Actual: " + job_Page_First_Name);
			}
		}

		String lnameVerifystr = prop1.getProperty("lastname");

		// Compare Last Name only if present and non-empty; else already reported
		if (job_Page_Last_Name != null && !job_Page_Last_Name.trim().isEmpty()) {
			if (lnameVerifystr.trim().equalsIgnoreCase(job_Page_Last_Name.trim())) {
				testcase.log(Status.PASS, "Successfully verified: LastName is the same as the in the existing contact");
			} else {
				testcase.log(Status.FAIL,
						"LastName mismatch. Expected: " + lnameVerifystr + ", Actual: " + job_Page_Last_Name);
			}
		}

		if (propertyfile().getProperty("address1").trim().equalsIgnoreCase(job_Page_Address1.trim())) {
			testcase.log(Status.PASS, "Successfully verified: Address1 is the same as the in the existing contact");
		}
		if (propertyfile().getProperty("address2").trim().equalsIgnoreCase(job_Page_Address2.trim())) {
			testcase.log(Status.PASS, "Successfully verified: Address2 is the same as the in the existing contact");
		}

		if (propertyfile().getProperty("zipcode").equalsIgnoreCase(job_Page_Zipcode)) {
			testcase.log(Status.PASS, "Successfully verified: Zipcode is the same as the in the existing contact");
		}

		if (propertyfile().getProperty("contact_type").trim().equalsIgnoreCase(job_Page_Account_Type.trim())) {
			testcase.log(Status.PASS, "Successfully verified: Account Type is the same as the in the existing contact");

		}

		try {

			// wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.account_Manager));
			js.executeScript("arguments[0].click();", Adding_additional_contacts_Object.account_Manager);
			List<WebElement> Listvalue = driver.findElements(By.xpath("//*[@id='account_manager']//option"));
			Listvalue.get(Listvalue.size() - 1).click();

		} catch (Exception e) {
			// ignore
		}
		// Adding_additional_contacts_Object.save_btn.click();
		action.moveToElement(Adding_additional_contacts_Object.save_btn).build().perform();
		js.executeScript("arguments[0].click();", Adding_additional_contacts_Object.save_btn);
		testcase.log(Status.PASS, "Click the save button");

		// wait.until(driver ->
		// !Adding_additional_contacts_Object.account_Ref.getAttribute("value").trim().isEmpty());
		String AccountRef = Adding_additional_contacts_Object.account_Ref.getAttribute("value");
		testcase.log(Status.INFO, "Get the AccountRef:" + AccountRef);

		String jobref = Adding_additional_contacts_Object.job_Reference_Number.getAttribute("value");
		testcase.log(Status.INFO, "Get the AccountRef:" + jobref);

		// optional: wait for loaders/backdrops to clear if present
		// try {
		// wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
		// } catch (Exception ignore) {}
		// try { new WebDriverWait(driver, Duration.ofSeconds(10))
		// .until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		// } catch (Exception ignore) {}

	}

	static Actions action = new Actions(driver);
	static String formattedDate1 = "";
	static String formattedDateTime = "";

	public static void New_Job_Added(ITestContext context,String Jobfile) throws Exception {

		PageFactory.initElements(driver, Adding_additional_contacts_Object.class);
		testcase = extents.createTest("Add a job with New contact").assignCategory("Job Form Module");
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.plusicon)).click();
		testcase.log(Status.INFO, "Click the plus icon to add job");
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.add_Job)).click();
		testcase.log(Status.INFO, "Click the add job option");
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.create_Job_Text));
		String value = Adding_additional_contacts_Object.create_Job_Text.getText();
		
		if (value.trim().equalsIgnoreCase("Create Job")) {
			testcase.log(Status.PASS, "Successfully created New Job");
		} else {
			testcase.log(Status.FAIL, "Existing Job");
		}
		
		
		
		driver.navigate().refresh();
		Thread.sleep(4000);
		
		
		
		
		File file2 = new File(Jobfile);
		FileInputStream fis2 = new FileInputStream(file2);
		Properties prop2 = new Properties();
		prop2.load(fis2);
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.search_Contact)).click();
		testcase.log(Status.PASS, "Click the search contact field");
		String compaynamestring = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
		int compaynameInt = Integer.parseInt(compaynamestring);
		compaynameInt++;
		String compaynameplus = prop2.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", compaynameInt);

		// Adding_additional_contacts_Object.search_Contact.sendKeys(compaynameplus);

		// wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.search_Icon)).click();
		// testcase.log(Status.PASS, "Search with New company name");
		//

		String firstnamestring = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt++;
		String firstnameplus = prop2.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt);

		if (Adding_additional_contacts_Object.first_Name.isEnabled()) {
			Adding_additional_contacts_Object.first_Name.sendKeys(firstnameplus);

			testcase.log(Status.PASS, "First Name field is editable");
		} else {
			testcase.log(Status.FAIL, "First Name field is not editable");
		}

		String firstnamestring1 = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt1 = Integer.parseInt(firstnamestring1);
		firstnameInt1++;
		String firstnameplus2 = prop2.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt1 + 1);

		prop2.setProperty("firstname", firstnameplus2);

		System.out.println("firstnameplus2= " + firstnameplus2);

		String lastnamestring = prop2.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt++;
		String lastnameplus = prop2.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt);

		if (Adding_additional_contacts_Object.last_Name.isEnabled()) {
			Adding_additional_contacts_Object.last_Name.sendKeys(lastnameplus);

			testcase.log(Status.PASS, "Last Name field is editable");

		} else {
			testcase.log(Status.FAIL, "Last Name field is not editable");
		}

		String lastnamestring1 = prop2.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt1 = Integer.parseInt(lastnamestring1);
		lastnameInt1++;
		String lastnameplus2 = prop2.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt1 + 1);

		prop2.setProperty("lastname", lastnameplus2);

		System.out.println("lastname= " + lastnameplus2);

		if (Adding_additional_contacts_Object.company_Name.isEnabled()) {
			Adding_additional_contacts_Object.company_Name.sendKeys(compaynameplus);

			testcase.log(Status.PASS, "Company Name field is editable");
		} else {
			testcase.log(Status.FAIL, "Company Name field is not editable");
		}

		String companynamestring1 = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
		int companynameInt1 = Integer.parseInt(companynamestring1);
		companynameInt1++;
		String companynameplus2 = prop2.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companynameInt1 + 1);

		prop2.setProperty("companyname", companynameplus2);

		FileOutputStream outputStream2 = new FileOutputStream(file2);
		prop2.store(outputStream2, prop2.getProperty(""));
		outputStream2.close();
		String beforeAdress1 = Adding_additional_contacts_Object.Address1.getAttribute("value");
		testcase.log(Status.INFO, "Get the Address1 before entering pincode " + beforeAdress1);
		String beforeAdress2 = Adding_additional_contacts_Object.Address2.getAttribute("value");
		testcase.log(Status.INFO, "Get the Address2 before entering pincode " + beforeAdress2);
		String beforeCity = Adding_additional_contacts_Object.town_City.getAttribute("value");
		testcase.log(Status.INFO, "Get the City before entering pincode " + beforeCity);
	//	String beforestate_County = Adding_additional_contacts_Object.state_County.getAttribute("value");
	//	testcase.log(Status.INFO, "Get the state_County before entering pincode " + beforestate_County);

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.zipcode));

		if (Adding_additional_contacts_Object.zipcode.isEnabled()) {
			Adding_additional_contacts_Object.zipcode.sendKeys(propertyfile().getProperty("zipcode2"));

			testcase.log(Status.PASS, "Zipcode field is editable");
		} else {
			testcase.log(Status.FAIL, "Zipcode field is not editable");
		}

		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.zipcode_search)).click();
		testcase.log(Status.INFO, "Click the zipcode search icon");

//		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.Role));

//		js.executeScript("arguments[0].scrollIntoView(true);", Adding_additional_contacts_Object.Role);

//		Adding_additional_contacts_Object.Role.click();
//		Thread.sleep(2000);
//		// Select the last role from the list
//		
//		
//		
//		
//		
//		try {

//			js.executeScript("arguments[0].scrollIntoView(true);", Adding_additional_contacts_Object.selectsource);
//			Adding_additional_contacts_Object.selectsource.click();
//		} catch (Exception e) {
//			Adding_additional_contacts_Object.add_New_Role.click();
//			wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.add_New_Role_Values));
//			
//			Adding_additional_contacts_Object.Add_status.click();
//		    Thread.sleep(1000);
//			Adding_additional_contacts_Object.Add_text.sendKeys("Automation Role");
//			
//			Adding_additional_contacts_Object.Savebtn.click();
//			
//			testcase.log(Status.PASS, "Add new role and select the role");
//			
//			Thread.sleep(2000);
//			Adding_additional_contacts_Object.add_Role_Popup_Close.click();
//			
//			Thread.sleep(2000);
//			wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.Role));
//			Adding_additional_contacts_Object.Role.click();
//			Thread.sleep(2000);
//			Adding_additional_contacts_Object.selectsource.click();
//		}
//		

		Thread.sleep(2000);

		js.executeScript("arguments[0].click();", Adding_additional_contacts_Object.source);

		// wait for overlay and options to appear
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		By firstOptionLocator = By.xpath(
				"//*[contains(@class,'cdk-overlay-pane')]//mat-option[not(contains(@class,'mat-option-disabled'))][2]");

		WebElement firstOption = wait.until(ExpectedConditions.visibilityOfElementLocated(firstOptionLocator));

		// JS click to bypass any overlapping input
		js.executeScript("arguments[0].click();", firstOption);

//		String afterstate_County = Adding_additional_contacts_Object.state_County.getAttribute("value");
//		testcase.log(Status.INFO, "Get the state_County after entering " + afterstate_County);
		String afterAdress01 = Adding_additional_contacts_Object.Address1.getAttribute("value");
		testcase.log(Status.INFO, "Get the Address1 after entering " + afterAdress01);
		String afterAdress02 = Adding_additional_contacts_Object.Address2.getAttribute("value");
		testcase.log(Status.INFO, "Get the Address2 after entering " + afterAdress02);
		String afterCity03 = Adding_additional_contacts_Object.town_City.getAttribute("value");

		WebElement accunttypeselect = driver
				.findElement(By.xpath("//div[@class='companyprofiletab_inner']//*[normalize-space(text())='Account Type']//following::select[1]"));
		Thread.sleep(3000);

		try {
			Select Sc2 = new Select(accunttypeselect);
			Sc2.selectByVisibleText("Contract");
			testcase.log(Status.PASS, "Select the Account type");
			List<WebElement> alloption = Sc2.getAllSelectedOptions();
			for (WebElement Each : alloption) {
				String Value34 = Each.getText();
			}
		} catch (Exception e) {
			Select Sc2 = new Select(accunttypeselect);
			Sc2.selectByIndex(1);
			testcase.log(Status.PASS, "Select the Account type");
			List<WebElement> alloption = Sc2.getAllSelectedOptions();
			for (WebElement Each : alloption) {
				String Value34 = Each.getText();
			}
		}
		
		
		Select Sc3 = new Select(accunttypeselect);
		String accounttypevalue = Sc3.getFirstSelectedOption().getText();
	 System.out.println("accounttypevalue= " + accounttypevalue);
	 
	// Get ct_name from bm_customertype using ct_display_name
	 String ct_display_name = accounttypevalue;
	 String ct_name = "";
	 String ct_id = "";

	 String accountSql = "SELECT ct_name, ct_id FROM bm_customertype WHERE ct_display_name = '" + ct_display_name + "'";
	 ResultSet accountRs = statement(context).executeQuery(accountSql);
	 while (accountRs.next()) {
	     ct_name = accountRs.getString("ct_name").trim();
	     ct_id = accountRs.getString("ct_id") != null ? accountRs.getString("ct_id").trim() : "";
	 }
	 testcase.log(Status.INFO, "ct_display_name: " + ct_display_name + " | ct_name: " + ct_name + " | ct_id: " + ct_id);
	 
	 
	 
	 
	 
	 
		
		File f3 = new File("src\\main\\resources\\Price_calcualtion\\Orderitemprice.properties");
		FileInputStream fis3 = new FileInputStream(f3);
		Properties propacc= new Properties();
		propacc.load(fis3);
		
		propacc.setProperty("accounttype", accounttypevalue); 
		propacc.setProperty("ct_name", ct_name);
		propacc.setProperty("ct_id", ct_id);
		
		
		FileOutputStream outputStream3 = new FileOutputStream(f3);
		propacc.store(outputStream3, propacc.getProperty(""));
		outputStream3.close();
		
		
		
		
		

	//	Adding_additional_contacts_Object.state_County.sendKeys(propertyfile().getProperty("state"));
		Adding_additional_contacts_Object.job_Page_Phone.sendKeys("ereryreyg");

		Adding_additional_contacts_Object.job_Page_Phone.sendKeys(Keys.CONTROL + "a");
		Adding_additional_contacts_Object.job_Page_Phone.sendKeys(Keys.DELETE);

		if (propertyfile().getProperty("phoneno").matches("^[0-9()\\-]+$")) {
			Adding_additional_contacts_Object.job_Page_Phone.sendKeys(propertyfile().getProperty("phoneno"));
			testcase.log(Status.PASS, "Valid Phone Number accepted: " + propertyfile().getProperty("phoneno"));
		} else {
			testcase.log(Status.FAIL, "Invalid Phone number found: " + propertyfile().getProperty("phoneno"));
		}
		Adding_additional_contacts_Object.job_Page_Email.sendKeys("!@#$");

//		Adding_additional_contacts_Object.job_Page_Email.clear();
		Adding_additional_contacts_Object.job_Page_Email.sendKeys(Keys.CONTROL + "a");
		Adding_additional_contacts_Object.job_Page_Email.sendKeys(Keys.DELETE); 
		Adding_additional_contacts_Object.job_Page_Email.sendKeys(propertyfile().getProperty("email"));
		Adding_additional_contacts_Object.job_Page_Mobile.sendKeys("ereryreyg");
//		Adding_additional_contacts_Object.job_Page_Mobile.clear();
		Adding_additional_contacts_Object.job_Page_Mobile.sendKeys(Keys.CONTROL + "a");
		Adding_additional_contacts_Object.job_Page_Mobile.sendKeys(Keys.DELETE); 

		if (propertyfile().getProperty("mobileno").matches("^[0-9()\\-]+$")) {
			Adding_additional_contacts_Object.job_Page_Mobile.sendKeys(propertyfile().getProperty("alternatemobileno"));
			testcase.log(Status.PASS, "Valid Mobile Number accepted: " + propertyfile().getProperty("alternatemobileno"));
		} else {
			testcase.log(Status.FAIL, "Invalid Mobile number found: " + propertyfile().getProperty("alternatemobileno"));
		}

		try {
			List<WebElement> Rolelist = driver
					.findElements(By.xpath("(//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option)"));
			Rolelist.get(Rolelist.size() - 1).click();
		} catch (Exception e) {

		}

		try {
			List<WebElement> Rolelist1 = driver
					.findElements(By.xpath("(//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option)"));
			Rolelist1.get(Rolelist1.size() - 1).click();
		} catch (Exception e) {

			// TODO: handle exception
		}

		List<WebElement> info_Modules = driver.findElements(By.xpath("//*[@class='tab-title bg_title']"));
		for (WebElement modules : info_Modules) {
			String valuee = modules.getText();
			// System.out.println("info_Modules = " + valuee);
		}

		try {
			Adding_additional_contacts_Object.customer_Ref.sendKeys("Automaton CR-001");
			testcase.log(Status.PASS, "Enter the Customer Ref");

		} catch (NoSuchElementException e) {

			testcase.log(Status.WARNING, "Customer Ref field is not present");
		} catch (Exception e) {

		}

		try {
			Adding_additional_contacts_Object.additional_Ref.sendKeys("Automaton CR-001");
			testcase.log(Status.PASS, "Enter the Additional Ref");

		} catch (NoSuchElementException e) {
			testcase.log(Status.WARNING, "Additional Ref field is not present");
		} catch (Exception e) {

		}

		if (Adding_additional_contacts_Object.status_Notes.isEnabled()) {
			Adding_additional_contacts_Object.status_Notes.sendKeys(" Automation Testing");
			testcase.log(Status.PASS, "Enter the Status Notes");
		}

		try {
			js.executeScript("arguments[0].click();", Adding_additional_contacts_Object.account_Manager);
			List<WebElement> Listvalue = driver.findElements(By.xpath("//*[@id='account_manager']//option"));
			Listvalue.get(Listvalue.size() - 1).click();
			testcase.log(Status.PASS, "Select the Account Manager");
		} catch (Exception e) {

			testcase.log(Status.INFO, "Account Manager is not there");
		}

		String created_Value = Adding_additional_contacts_Object.created_By.getText();
		testcase.log(Status.INFO, "Created By User Name : " + created_Value);
		String login_User_value = Adding_additional_contacts_Object.login_User_Name.getText();
		testcase.log(Status.INFO, "Login User Name : " + login_User_value);
		if (created_Value.trim().equalsIgnoreCase(login_User_value.trim())) {

			testcase.log(Status.PASS, "Login user and Created By content match");
		} else {
			testcase.log(Status.FAIL, "Login user and Created By content Not matched");
		}

		File typeFile = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\contact_field_type.properties");
		Properties typeProps = new Properties();
		typeProps.load(new FileInputStream(typeFile));

		File customfield = new File("src\\main\\resources\\SQL_Tables\\Add_Job\\Job_All_Fields.properties");
		Properties customProps = new Properties();
		customProps.load(new FileInputStream(customfield));

		String env = ConfigReader.get("environment").toUpperCase();

		for (String fieldName : customProps.stringPropertyNames()) {

			String value2 = customProps.getProperty(fieldName); // e.g: "1#4"
			String[] split = value2.split("#");

			String fieldId = split[0];
			String conditionId = split[1];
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

//			String UifieldName = fieldName.replaceAll("_+", " ");
			String UifieldName = fieldName;

			WebElement label = driver.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

			js.executeScript("arguments[0].scrollIntoView(true);", label);

			handleField(UifieldName, fieldType, conditionId);

			System.out.println("✅ Completed: " + UifieldName);

		}

		try {

			String value12 = Adding_additional_contacts_Object.date_time.getAttribute("value");
			if (Adding_additional_contacts_Object.date_time.isEnabled()) {
				if (value12 == null || value12.trim().isEmpty()) {

					testcase.log(Status.INFO, " Date & Time field is empty (no pre-filled value)");
					Adding_additional_contacts_Object.date_time.click();
					testcase.log(Status.PASS, " Date & Time field is enabled");
					LocalDateTime now = LocalDateTime.now();
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");
					formattedDateTime = now.format(formatter);

					Adding_additional_contacts_Object.date_time.sendKeys(formattedDateTime);
					testcase.log(Status.PASS,
							" Date & Time field is filled with current date and time: " + formattedDateTime);
					wait.until(ExpectedConditions.attributeContains(Adding_additional_contacts_Object.date_time,
							"value", formattedDateTime.substring(0, 5)));

					testcase.log(Status.PASS, "Date & Time field is enabled");
				}
			} else {

				testcase.log(Status.FAIL, "Date & Time field is disabled");
			}

			if (Adding_additional_contacts_Object.date3.isEnabled()) {

				LocalDateTime now1 = LocalDateTime.now();
				DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				formattedDate1 = now1.format(formatter1);
				Adding_additional_contacts_Object.date3.click();
				testcase.log(Status.PASS, " Date & Time3 field is enabled");
				js.executeScript("arguments[0].value='" + formattedDate1 + "';",
						Adding_additional_contacts_Object.date3);
				testcase.log(Status.PASS, " Date & Time3 field is filled with current date: " + formattedDate1);

			} else {

				testcase.log(Status.FAIL, "Date & Time3 field is disabled");
			}

			if (Adding_additional_contacts_Object.date4.isEnabled()) {
				Adding_additional_contacts_Object.date4.click();
				testcase.log(Status.PASS, " Date & Time2 field is enabled");
				js.executeScript("arguments[0].value='" + formattedDate1 + "';",
						Adding_additional_contacts_Object.date4);
				testcase.log(Status.PASS, " Date & Time4 field is filled with current date: " + formattedDate1);
				Adding_additional_contacts_Object.date_time2.sendKeys(formattedDateTime);
				testcase.log(Status.PASS,
						" Date & Time2 field is filled with current date and time: " + formattedDateTime);

			} else {

				testcase.log(Status.FAIL, "Date & Time2 field is disabled");
			}

			try {

				if (Adding_additional_contacts_Object.checkbox.isSelected()) {
					testcase.log(Status.SKIP, "Checkbox is already selected ");
				} else {
					testcase.log(Status.PASS, "Checkbox is not selected --->clicking it now");
					Adding_additional_contacts_Object.checkbox.click();
					testcase.log(Status.PASS, "Checkbox is selected now");
				}
			} catch (Exception e) {
				if (Adding_additional_contacts_Object.checkbox1.isSelected()) {
					testcase.log(Status.INFO, "Checkbox is already selected ");
				} else {
					testcase.log(Status.FAIL, "Checkbox is not selected --->clicking it now");
					Adding_additional_contacts_Object.checkbox1.click();
					testcase.log(Status.PASS, "Checkbox is selected now");
				}
			}

			wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.multiselect)).click();
			testcase.log(Status.PASS, "Click the Multiselect dropdown");
			List<WebElement> multiselect = driver.findElements(By.xpath("(//ul[@class='item2'])[1]//li"));

			multiselect.get(multiselect.size() - 1).click();

		} catch (Exception e) {

			testcase.log(Status.INFO, "Date & Time field is not there");

		}

		wait.until(driver -> !driver.getTitle().isEmpty());
		String tiltilevalue = driver.getTitle();
		testcase.log(Status.INFO, "Job Before Save Title : " + tiltilevalue);
		String currentURL = driver.getCurrentUrl();
		testcase.log(Status.INFO, "Before Save URL : " + currentURL);

		if (currentURL.matches(".*\\d.*")) {
			testcase.log(Status.FAIL, "Expected URL This one : URL numbers Presented" + currentURL);

		} else {
			testcase.log(Status.PASS, "URL numbers Not Presented" + currentURL);
		}

		Thread.sleep(3000);
		Adding_additional_contacts_Object.save_btn.click();
		testcase.log(Status.PASS, "Click the Job Save button");

//		captureToastAndScreenshot("New job added successfully");


		
try {
	Thread.sleep(5000);
	wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.contact_Info));
} catch (Exception e) {
Thread.sleep(3000);
}
//		 Adding_additional_contacts_Object.contact_Info.click();
//		
//		 testcase.log(Status.PASS, "Click the Contact Info tab after job save");
//		
//		wait.until(driver -> !driver.getTitle().equalsIgnoreCase(tiltilevalue));
		String tiltilevalue1 = driver.getTitle();
		testcase.log(Status.INFO, "Job After Save Title : " + tiltilevalue1);

		String currentURL12 = driver.getCurrentUrl();
		testcase.log(Status.INFO, "After Save URL : " + currentURL12);

		if (!tiltilevalue.equalsIgnoreCase(tiltilevalue1)) {
			testcase.log(Status.PASS, "After Job Save Tiltile Saved");

		}
		if (!currentURL.equalsIgnoreCase(currentURL12)) {
			testcase.log(Status.PASS, "After Job Save URL Changed");
			testcase.log(Status.INFO, "Before Save URL : " + currentURL);
			testcase.log(Status.INFO, "After Save URL : " + currentURL12);

		}

//		if (currentURL12.matches(".*\\d.*")) {
//			testcase.log(Status.PASS, "Expected URL This one : URL numbers Presented" + currentURL12);
//		} else {
//			testcase.log(Status.FAIL, "URL numbers Not Presented" + currentURL12);
//		}

		// Created Date Verification

		LocalDateTime now1 = LocalDateTime.now();
		DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("MM-dd-yyyy");
		String formattedDate2 = now1.format(formatter2);

		LocalDateTime now2 = LocalDateTime.now();
		DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String formattedDate3 = now2.format(formatter3);

		String createddate = Adding_additional_contacts_Object.created_Date.getAttribute("value");

		if (createddate.trim().equalsIgnoreCase(formattedDate2.trim())
				|| createddate.trim().equalsIgnoreCase(formattedDate3.trim())) {

			testcase.log(Status.PASS, "Created date is match => " + createddate);

		} else {

			testcase.log(Status.FAIL, "Created date is not match => " + createddate);

		}

	}

	public static void multi_contact(ITestContext context) throws Exception {

		Thread.sleep(3000);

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
		Properties prop1 = new Properties();
		prop1.load(fisenv);

		PageFactory.initElements(driver, Adding_additional_contacts_Object.class);

		String companynamestring = prop1.getProperty("companyname").replaceAll("[^0-9]", "");
		int companynameInt = Integer.parseInt(companynamestring);
		companynameInt--;
		String companynameprop = prop1.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companynameInt);

		String firstnamestring = prop1.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt--;
		String Firstnameprop = prop1.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt);

		String lastnamestring = prop1.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt--;
		String Lastnameprop = prop1.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt);

		testcase = extents.createTest("Add multiple contacts to a job").assignCategory("Job Form Module");

		js.executeScript("arguments[0].scrollIntoView(true);", Adding_additional_contacts_Object.appointments_tab);
		Thread.sleep(500);
		js.executeScript("arguments[0].click();", Adding_additional_contacts_Object.appointments_tab);
		Thread.sleep(2000);
		Adding_additional_contacts_Object.appointmentplusicon.click();

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.appointment_1st_detail));
		String appointment_address1 = Adding_additional_contacts_Object.appointment_1st_detail.getText();
		System.out.println("First appointment address = " + appointment_address1);
//		String appointment_address2 = Adding_additional_contacts_Object.appointment_2nd_detail.getText();

		int indexapp = appointment_address1.indexOf(" ");

		String Firstnameapp = appointment_address1.substring(0, indexapp);
		String Lastnameapp = appointment_address1.substring(indexapp + 1);

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.appointment_cancelbtn));
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.appointment_cancelbtn));
		Adding_additional_contacts_Object.appointment_cancelbtn.click();

		wait.until(ExpectedConditions.invisibilityOf(Adding_additional_contacts_Object.appointment_cancelbtn));
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.contact_Info));
		Thread.sleep(2000);
		Adding_additional_contacts_Object.contact_Info.click();
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.additional_contact));
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.additional_contact));
		Thread.sleep(2000);

		Adding_additional_contacts_Object.additional_contact.click();

		Thread.sleep(2000);

		String customer_details_1 = Adding_additional_contacts_Object.additionalcontact_details.getText();

		System.out.println(customer_details_1 + "  +customer_details_1");

		int index = customer_details_1.indexOf(" ");

		String Firstname = customer_details_1.substring(0, index);
		String Lastname = customer_details_1.substring(index + 1);

		System.out.println(Firstname + " +Firstname");
		System.out.println(Lastname + "  +Lastname");

		
		String companyname = "";
		
		try {
			 companyname = Adding_additional_contacts_Object.additionalcontact_company.getText();
		} catch (Exception e) {
			WebElement companynameelement = driver.findElement(By.xpath(
					"//*[@id='headingOne0']/div/div/label/span[2]"));
			 companyname = companynameelement.getText();
		}

		System.out.println(companyname + "  +companyname");

		if (Firstname.trim().equalsIgnoreCase(Firstnameapp.trim())
				&& Lastname.trim().equalsIgnoreCase(Lastnameapp.trim())) {
			testcase.log(Status.PASS, "FirstName and LastName match with appointment address details");
			System.out.println("FirstName and LastName match with the existing contact");
		} else {
			testcase.log(Status.FAIL, "Not match FirstName and LastName with appointment address details");
			System.err.println(" +Firstname" + Firstnameprop + "Firstnameprop" + Lastname + "  +Lastname" + Lastnameprop
					+ "Lastnameprop" + companyname + "  +companyname" + companynameprop + "companynameprop");
		}

		Adding_additional_contacts_Object.searchadditionalcontact.click();
		Thread.sleep(2000);
		Adding_additional_contacts_Object.searchadditionalcontact.sendKeys(prop1.getProperty("firstname"));

		Thread.sleep(2000);
		Adding_additional_contacts_Object.searchalltag.click();

		Thread.sleep(2000);
	
		try {
			wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.selectadditionalcontact));
			wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.selectadditionalcontact));
			Adding_additional_contacts_Object.selectadditionalcontact.click(); 
			

		} catch (Exception e) {
			Thread.sleep(2000);
			Adding_additional_contacts_Object.selectadditionalcontact.click(); 
			
		}
		Thread.sleep(2000);
		if (Adding_additional_contacts_Object.Second_additionalcontact.isDisplayed()) {
			testcase.log(Status.PASS, "Second additional contact added successfully");
			System.out.println("Second additional contact added successfully");
			js.executeScript("arguments[0].setAttribute('style', arguments[1]);",
					Adding_additional_contacts_Object.Second_additionalcontact,
					"border: 3px solid red; background: yellow;");
//s
//			System.out.println(companyname1 + "  +companyname");
		} else {
		}
		
		String customer_details_2 = Adding_additional_contacts_Object.Second_additionalcontact_details.getText();

		int index1 = customer_details_2.indexOf(" ");

		String Firstname1 = customer_details_2.substring(0, index1);
		String Lastname1 = customer_details_2.substring(index1 + 1);

		System.out.println(Firstname1 + " +Firstname2");
		System.out.println(Lastname1 + "  +Lastname2");

		String color = (String) ((JavascriptExecutor) driver).executeScript(
				"return window.getComputedStyle(arguments[0]).color;",
				Adding_additional_contacts_Object.second_appointment_address);

//		System.out.println("Span text = " + Adding_additional_contacts_Object.second_appointment_addres.getText().trim());
		System.out.println("Span color = " + color);

		String color2 = (String) ((JavascriptExecutor) driver).executeScript(
				"return window.getComputedStyle(arguments[0]).color;",
				Adding_additional_contacts_Object.first_appointment_address);

		System.out.println("Span color 1st = " + color2);

		Adding_additional_contacts_Object.second_appointment_address.click();

		Thread.sleep(2000);

		Adding_additional_contacts_Object.save_btn.click();

		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.contact_Info));
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.contact_Info));
		Adding_additional_contacts_Object.contact_Info.click();
		String Accountref_main="";
		try {
			 Accountref_main = Adding_additional_contacts_Object.accountref_main.getText();
		} catch (Exception e) {
			WebElement accountref_main_element = driver
					.findElement(By.xpath("//*[@id='headingOne0']/div/div/label/span[1]"));

			Accountref_main = accountref_main_element.getText();
		}
		
		
		
		
//		String Accountref_main = Adding_additional_contacts_Object.accountref_main.getText();

		System.out.println(Accountref_main + "  +Accountref_main");

		Adding_additional_contacts_Object.Second_contact_threedot.click();

		Thread.sleep(2000);

		Adding_additional_contacts_Object.second_contact_viewbtn.click();

		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.account_related_to));
		Adding_additional_contacts_Object.account_related_to.click();
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.primaryaccount_ref_column));

		String Accountref_view = Adding_additional_contacts_Object.primaryaccount_ref_column.getText();
		System.out.println(Accountref_view + "  +Accountref_view");

		String account_ref_main = prop1.getProperty("accountref");

		if (Accountref_view.trim().equalsIgnoreCase(account_ref_main.trim())) {
			testcase.log(Status.PASS, "Account ref in main page match with expected value");
			System.out.println("Account ref in main page match with expected value");
		} else {
			testcase.log(Status.FAIL, "Account ref in main page not match with expected value");
			System.err.println(" +Accountref_main-" + Accountref_view + "  account_ref_main-" + account_ref_main);
		}

		WebElement added_accountref = driver
				.findElement(By.xpath("//*[@id='custform']//span[normalize-space(text())='" + Accountref_main + "']"));

		if (added_accountref.isDisplayed()) {
			testcase.log(Status.PASS, "Added account ref is displayed in the contact info page");

			testcase.log(Status.INFO,
					"<b>Account Related to</b> fuctionality is working fine as added account ref is displayed in the contact info page");
			System.out.println("Added account ref is displayed in the contact info page");
		} else {
			testcase.log(Status.FAIL, "Added account ref is not displayed in the contact info page");
			System.err.println(" +Accountref_main" + Accountref_main);
		}

		String color3 = (String) ((JavascriptExecutor) driver)
				.executeScript("return window.getComputedStyle(arguments[0]).color;", added_accountref);

		Adding_additional_contacts_Object.editcontactclose.click();

		Thread.sleep(2000);

		Adding_additional_contacts_Object.appointments_tab.click();
		Thread.sleep(2000);
		Adding_additional_contacts_Object.appointmentplusicon.click();

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.appointment_1st_detail));
		String appointment_address2 = Adding_additional_contacts_Object.appointment_1st_detail.getText();
		System.out.println("First appointment address = " + appointment_address1);
//		String appointment_address2 = Adding_additional_contacts_Object.appointment_2nd_detail.getText();

		int indexapp2 = appointment_address2.indexOf(" ");

		String Firstnameapp2 = appointment_address2.substring(0, indexapp2);
		String Lastnameapp2 = appointment_address2.substring(indexapp2 + 1);

		if (Firstname1.trim().equalsIgnoreCase(Firstnameapp2.trim())
				&& Lastname1.trim().equalsIgnoreCase(Lastnameapp2.trim())) {
			testcase.log(Status.PASS,
					"Second additional contact FirstName and LastName match with appointment address details");
			System.out.println("Second additional contact FirstName and LastName match with the existing contact");
		} else {
			testcase.log(Status.FAIL,
					"Not match Second additional contact FirstName and LastName with appointment address details");
			System.err.println(" +Firstname1" + Firstname1 + "Firstnameprop" + Lastname1 + "  +Lastname1" + Lastname1
					+ "Lastnameprop");
		}

		js.executeScript("arguments[0].setAttribute('style', arguments[1]);",
				Adding_additional_contacts_Object.appointment_2nd_detail, "border: 3px solid red; background: blue;");

		String appointmentAddress2 = Adding_additional_contacts_Object.appointment_2nd_detail.getText();

		String[] parts = appointmentAddress2.split(",");

		String Address1 = parts[0].trim();
		String Address2 = parts[1].trim();
		String state = parts[2].trim();
		String city = parts[3].trim();
		String zip = parts[4].trim();

//		System.out.println("Address1: " + Address1);
//		System.out.println("Address2: " + Address2);
//		System.out.println("State: " + state);
//		System.out.println("City: " + city);
//		System.out.println("Zip: " + zip);
//		

		String expectedAddress1 = prop1.getProperty("contactaddress1");
		String expectedAddress2 = prop1.getProperty("contactaddress2");
		String expectedState = prop1.getProperty("contactstate");
		String expectedCity = prop1.getProperty("contactcity");
		String expectedZip = prop1.getProperty("contactzipcode");

		if (Address1.equalsIgnoreCase(expectedAddress1)) {
			testcase.log(Status.PASS, "Appointment Address1 matches the expected value: " + Address1);
		} else {
			testcase.log(Status.FAIL,
					"Appointment Address1 does not match. Found: " + Address1 + ", Expected: " + expectedAddress1);
		}

		if (Address2.equalsIgnoreCase(expectedAddress2)) {
			testcase.log(Status.PASS, "Appointment Address2 matches the expected value: " + Address2);
		} else {
			testcase.log(Status.FAIL,
					"Appointment Address2 does not match. Found: " + Address2 + ", Expected: " + expectedAddress2);
		}
		if (state.equalsIgnoreCase(expectedState)) {
			testcase.log(Status.PASS, "Appointment State matches the expected value: " + state);
		} else {
			testcase.log(Status.FAIL,
					"Appointment State does not match. Found: " + state + ", Expected: " + expectedState);
		}
		if (city.equalsIgnoreCase(expectedCity)) {
			testcase.log(Status.PASS, "Appointment City matches the expected value: " + city);
		} else {
			testcase.log(Status.FAIL,
					"Appointment City does not match. Found: " + city + ", Expected: " + expectedCity);
		}
		if (zip.equalsIgnoreCase(expectedZip)) {
			testcase.log(Status.PASS, "Appointment Zipcode matches the expected value: " + zip);
		} else {
			testcase.log(Status.FAIL,
					"Appointment Zipcode does not match. Found: " + zip + ", Expected: " + expectedZip);
		}

		Adding_additional_contacts_Object.appointment_cancelbtn.click();
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.contact_Info));
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.contact_Info));
		Adding_additional_contacts_Object.contact_Info.click();

		Adding_additional_contacts_Object.addcontact_plusbtn.click();

		Thread.sleep(3000);

		New_contact_for_additional_contact(context);

		Thread.sleep(2000);

		Adding_additional_contacts_Object.searchadditionalcontact.click();
		Thread.sleep(2000);

		Adding_additional_contacts_Object.selectadditionalcontact.click();

		Thread.sleep(2000);

		if (Adding_additional_contacts_Object.Third_additionalcontact.isDisplayed()) {
			testcase.log(Status.PASS, "Third additional contact added successfully");
			System.out.println("Third additional contact added successfully");

//			String companyname1 = Adding_additional_contacts_Object.Second_additionalcontact_details.getText();
//
//			System.out.println(companyname1 + "  +companyname");
		} else {
		}

//		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].setAttribute('style', arguments[1]);",
				Adding_additional_contacts_Object.Third_additionalcontact,
				"border: 3px solid red; background: yellow;");

		String customer_details_3 = Adding_additional_contacts_Object.Third_additionalcontact_details.getText();

		int index3 = customer_details_3.indexOf(" ");

		String Firstname3 = customer_details_3.substring(0, index3);
		String Lastname3 = customer_details_3.substring(index3 + 1);

		System.out.println(Firstname3 + " +Firstname3");
		System.out.println(Firstname3 + "  +Lastname3");

		Actions action = new Actions(driver);
		action.moveToElement(Adding_additional_contacts_Object.Third_contact_threedot)
				.click(Adding_additional_contacts_Object.Third_contact_threedot).build().perform();
		Thread.sleep(2000);

		action.moveToElement(Adding_additional_contacts_Object.Third_contact_deletebtn).click().build().perform();

		try {

			if (Adding_additional_contacts_Object.Third_additionalcontact.isDisplayed()) {
				testcase.log(Status.FAIL, "Third additional contact not deleted successfully");
				System.out.println("Third additional contact not deleted successfully");
			}
		} catch (Exception e) {

			testcase.log(Status.PASS, "Third additional contact deleted successfully");
			System.out.println("Third additional contact deleted successfully");
		}

		Adding_additional_contacts_Object.save_btn.click();

		Thread.sleep(4000);

	}

	public static void handleField(String filedname, String type, String condition) throws InterruptedException {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		switch (type) {

		case "text":
			WebElement elementtext = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementtext);
			elementtext.clear();

			switch (condition) {
			case "5":
				elementtext.sendKeys("25");
				testcase.log(Status.INFO, "Entered percentage  value in " + filedname + " field");

				break;
			case "10":
				elementtext.sendKeys("12.35");
				testcase.log(Status.INFO, "Entered text value in " + filedname + " field");
				break;
			case "6":
				elementtext.sendKeys("www.blind.com");
				testcase.log(Status.INFO, "Entered decimal  value in " + filedname + " field");
				break;

			case "3":
				elementtext.sendKeys("test123");
				testcase.log(Status.INFO, "Entered URL  value in " + filedname + " field");
				break;

			case "4":
				elementtext.sendKeys("test@gmail.com");
				testcase.log(Status.INFO, "Entered email  value in " + filedname + " field");
				break;
			case "2":
				elementtext.sendKeys("9876543210");
				testcase.log(Status.INFO, "Entered phone number  value in " + filedname + " field");
				break;
			case "1":
				elementtext.sendKeys("AutomationText");
				testcase.log(Status.INFO, "Entered text  value in " + filedname + " field");
				break;

			default:
				elementtext.sendKeys("Automation text");
			}
			break;

		case "picklist":

			WebElement elementpicklist = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementpicklist);
			Select selectpicklist = new Select(elementpicklist);
			selectpicklist.selectByIndex(1);

			testcase.log(Status.INFO, "Selected picklist value in " + filedname + " field");

			break;

		case "radiobutton":
			WebElement elementradio = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementradio);
			elementradio.click();

			testcase.log(Status.INFO, "Selected radio button in " + filedname + " field");

			break;

		case "date":
			WebElement elementdate = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementdate);

			elementdate.click();
			Thread.sleep(2000);
			LocalDate tomorrow = LocalDate.now().plusDays(1);
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy", Locale.ENGLISH);
	        String formattedDate = tomorrow.format(formatter);
	        System.out.println(formattedDate);
	        String xpath = "//*[@aria-label='" + formattedDate + "']";
			
			WebElement selectdate = driver.findElement(By.xpath(xpath));
			selectdate.click();

			testcase.log(Status.INFO, "Selected date in " + filedname + " field");

			break;

		case "checkbox":
			WebElement elementcheckbox = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementcheckbox);
			elementcheckbox.click();

			testcase.log(Status.INFO, "Checked checkbox in " + filedname + " field");

			break;

		case "multiple_select":
			WebElement elementmultiselect = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
					+ "']//following::div[contains(@class,'multiselect')]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementmultiselect);
			elementmultiselect.click();
			Thread.sleep(2000);
			WebElement selectmultivalue = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
					+ "']//following::div[contains(@class,'multiselect')]/div[2]/ul[1]/li[1]"));
			selectmultivalue.click();
			Thread.sleep(2000);
			elementmultiselect.click();
			Thread.sleep(1000);
			elementmultiselect.click();

			testcase.log(Status.INFO, "Selected multiple select value in " + filedname + " field");

			break;

		case "multiline":

			WebElement elementmultiline = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::textarea[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementmultiline);
			elementmultiline.clear();
			elementmultiline.sendKeys("This is automation testing " + filedname);

			testcase.log(Status.INFO, "Entered multiline text in " + filedname + " field");

			break;

		default:
			System.out.println("⚠ Unknown Type → Just click");
			Thread.sleep(2000);
		}
	}

	

	public static void add_conatct_handleField(String filedname, String type, String condition) throws InterruptedException {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		switch (type) {

		case "text":
			WebElement elementtext = driver.findElement(By.xpath(
					"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementtext);
			elementtext.clear();

			switch (condition) {
			case "5":
				elementtext.sendKeys("25");
				testcase.log(Status.INFO, "Entered percentage  value in " + filedname + " field");

				break;
			case "10":
				elementtext.sendKeys("12.35");
				testcase.log(Status.INFO, "Entered text value in " + filedname + " field");
				break;
			case "4":
				elementtext.sendKeys("test@gmail.com");
				testcase.log(Status.INFO, "Entered email  value in " + filedname + " field");
				break;
			case "2":
				elementtext.sendKeys("9876543210");
				testcase.log(Status.INFO, "Entered phone number  value in " + filedname + " field");
				break;
			case "1":
				elementtext.sendKeys("AutomationText");
				testcase.log(Status.INFO, "Entered text  value in " + filedname + " field");
				break;
			default:
				elementtext.sendKeys("Automation text");
			}
			break;

		case "picklist":

			WebElement elementpicklist = driver.findElement(By.xpath(
					"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementpicklist);
			Select selectpicklist = new Select(elementpicklist);
			selectpicklist.selectByIndex(1);

			testcase.log(Status.INFO, "Selected picklist value in " + filedname + " field");

			break;

		case "radiobutton":
			WebElement elementradio = driver.findElement(By.xpath(
					"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementradio);
			elementradio.click();

			testcase.log(Status.INFO, "Selected radio button in " + filedname + " field");

			break;

		case "date":
			WebElement elementdate = driver.findElement(By.xpath(
					"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementdate);

			elementdate.click();
			Thread.sleep(2000);
			WebElement selectdate = driver.findElement(By.xpath(
					"//*[@class='igx-calendar__date igx-calendar__date--current igx-calendar__date--single ng-star-inserted']"));

			selectdate.click();

			testcase.log(Status.INFO, "Selected date in " + filedname + " field");

			break;

		case "checkbox":
			WebElement elementcheckbox = driver.findElement(By.xpath(
					"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementcheckbox);
			elementcheckbox.click();

			testcase.log(Status.INFO, "Checked checkbox in " + filedname + " field");

			break;

		case "multiple_select":
			WebElement elementmultiselect = driver
					.findElement(By.xpath("//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
							+ "']//following::div[contains(@class,'multiselect')]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementmultiselect);
			elementmultiselect.click();
			Thread.sleep(2000);
			WebElement selectmultivalue = driver
					.findElement(By.xpath("//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
							+ "']//following::div[contains(@class,'multiselect')]/div[2]/ul[1]/li[1]"));
			selectmultivalue.click();
			Thread.sleep(2000);
			elementmultiselect.click(); // close dropdown

			testcase.log(Status.INFO, "Selected multiple select value in " + filedname + " field");

			break;

		case "multiline":

			WebElement elementmultiline = driver
					.findElement(By.xpath("//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
							+ "']//following::textarea[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementmultiline);
			elementmultiline.clear();
			elementmultiline.sendKeys("This is automation testing" + filedname);

			testcase.log(Status.INFO, "Entered multiline text in " + filedname + " field");

			break;

		default:
			System.out.println("⚠ Unknown Type → Just click");
			Thread.sleep(2000);
		}
	}

	
	
	
	
	
	static String company_Name = "";
	static String Account_Ref = "";
	static String job_Page_Account_Type = "";
	static String job_page_Heading = "";
	static String job_Ref_Num = "";
//	static String first_Name = "";
//	static String last_Name = "";
	static String ac_allValues = "";

	public static void All_Job_Page_Verification() throws InterruptedException, IOException {

		String first_Name = "";
		String last_Name = "";

		PageFactory.initElements(driver, Adding_additional_contacts_Object.class);

		testcase = extents.createTest("All_Job_Page_Verification").assignCategory("Job Form Module");

		Adding_additional_contacts_Object page = new Adding_additional_contacts_Object();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.job_Reference_Number));
		job_Ref_Num = Adding_additional_contacts_Object.job_Reference_Number.getAttribute("value");

		testcase.log(Status.INFO, "Get the Job Ref Num:" + job_Ref_Num); 

		Thread.sleep(4000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.contact_Info)).click();
		} catch (Exception e) {
			Thread.sleep(4000);
			Adding_additional_contacts_Object.contact_Info.click();

		}

		testcase.log(Status.INFO, "Click the Contact Info button");

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.company_Name));
		// if (titile.contains(page.company_Name.getText().trim())) {
		// testcase.log(Status.PASS, "company name is present in titile");
		//
		// } else {
		// testcase.log(Status.FAIL, "company name is not present in titile");
		// }

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.job_Page_Heading));
		wait.until(ExpectedConditions.attributeToBeNotEmpty(Adding_additional_contacts_Object.job_Page_Heading, "value"));
		job_page_Heading = Adding_additional_contacts_Object.job_Page_Heading.getAttribute("value");
		testcase.log(Status.INFO, "Job Page Heading is :" + job_page_Heading);

		company_Name = Adding_additional_contacts_Object.company_Name.getAttribute("value").trim();
		testcase.log(Status.INFO, "Get the Company Name for job page " + company_Name);

		wait.until(driver -> !Adding_additional_contacts_Object.account_type.getText().trim().isEmpty());
		ac_allValues = Adding_additional_contacts_Object.account_type.getText();
		// Output: Domestic Contract Trade ECommerce Test
		String[] values = ac_allValues.split("\\s+");
		// Loop or pick directly
		for (String val : values) {
			if (val.equalsIgnoreCase(propertyfile().getProperty("contact_type"))) {
				job_Page_Account_Type = val;
				break;
			}
		}

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.first_Name));
		first_Name = Adding_additional_contacts_Object.first_Name.getAttribute("value").trim();
		testcase.log(Status.INFO, "Get the First Name for Job Page " + first_Name);
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.last_Name));
		last_Name = Adding_additional_contacts_Object.last_Name.getAttribute("value").trim();

		testcase.log(Status.INFO, "Get the Last Name for Job Page " + last_Name);

		job_Page_Account_Type = "";
		wait.until(driver -> !Adding_additional_contacts_Object.account_type.getText().trim().isEmpty());
		ac_allValues = Adding_additional_contacts_Object.account_type.getText();
		testcase.log(Status.INFO, "All Account Type Values from job page " + ac_allValues);

		testcase.log(Status.INFO, "Get the Account Type:" + job_Page_Account_Type);

		testcase.log(Status.INFO, "Get the Company Name for job page " + company_Name);

		if (job_page_Heading.contains(Adding_additional_contacts_Object.company_Name.getText().trim())
				&& job_page_Heading.contains(Adding_additional_contacts_Object.first_Name.getAttribute("value").trim())
				&& job_page_Heading.contains(Adding_additional_contacts_Object.last_Name.getAttribute("value").trim())) {
			testcase.log(Status.PASS,
					"company name and first name and last name is present in job page heading" + job_page_Heading);
		} else {
			testcase.log(Status.FAIL, "company name and first name and last name is not present in job page heading");
		}

		wait.until(ExpectedConditions.attributeToBeNotEmpty(Adding_additional_contacts_Object.account_Reference_Number, "value"));
		String Account_Ref = Adding_additional_contacts_Object.account_Ref.getAttribute("value");

		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.contact_Info)).click();
		testcase.log(Status.INFO, "Click the Contact Info button");

		Adding_additional_contacts_Object.showmorebtn.click();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.deliverycostbox));

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		// String deliverycostvalue =
		// Adding_additional_contacts_Object.deliverycostbox.getAttribute("value").trim();
		// if (deliverycostvalue.isEmpty()) {
		// testcase.log(Status.FAIL, "Delivery cost field is empty");
		// } else {
		// testcase.log(Status.PASS, "Delivery cost field is not empty and value is :" +
		// deliverycostvalue);
		// }
		// if(deliverycostvalue.equals("50.55") ) {
		// testcase.log(Status.PASS, "Delivery cost value is match :" +
		// deliverycostvalue);
		// } else {
		// testcase.log(Status.FAIL, "Delivery cost value is not match :" +
		// deliverycostvalue);
		// }

		Adding_additional_contacts_Object.deliverycostarrowbtn.click();
		Thread.sleep(2000);

		By deliveryCostOption = By.xpath(
				"(//div[contains(@class,'cdk-overlay-pane') or contains(@class,'ng-dropdown-panel')])/div/div/div/mat-option[2]/span/div/span[1]");

		String optionText = driver.findElement(deliveryCostOption).getText().substring(2).trim();
		if (optionText.equals("125.65")) {
			testcase.log(Status.PASS, "Delivery cost dropdown shows 125.65 option");
		} else {
			testcase.log(Status.FAIL, "Delivery cost dropdown does not show 125.65 option");
		}

//		By deliveryCostOption = By
//				.xpath("(//div[contains(@class,'cdk-overlay-pane') or contains(@class,'ng-dropdown-panel')])[last()]//*[normalize-space(text())='125.65']");
//		try {
//			wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryCostOption));
//			testcase.log(Status.PASS, "Delivery cost dropdown shows 125.65 option");
//		} catch (Exception e) {
//			testcase.log(Status.FAIL, "Delivery cost dropdown does not show 125.65 option");
//		}

		try {

			WebElement deliverycostselectedoption = driver.findElement(deliveryCostOption);
			deliverycostselectedoption.click();

		} catch (Exception e) {

			action.moveToElement(Adding_additional_contacts_Object.deliverycostarrowbtn).click().perform();
			Thread.sleep(1000);

		}
		
	try {
		Actions action = new Actions(driver);
		action.moveToElement(Adding_additional_contacts_Object.specificvaticon).click().build().perform();
		
		String screenshotPath = captureScreenshot(driver, "Specific_VAT_message");
		testcase.pass("Specific_VAT_message", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
	} catch (Exception e) {
		testcase.log(Status.WARNING, "Specific VAT icon is not clickable or not present");
	}
		
		
		
		
		
		
		PageFactory.initElements(driver, Job_page_pageobject.class);
		
	
		String jobformGstpercentValue = Job_page_pageobject.Gsttextbox.getAttribute("value").trim();
			testcase.log(Status.INFO, "Parsed GST percent: " + jobformGstpercentValue);
//			System.out.println(jobformGstpercentValue + "gst percent job form");
	
		
		float netpriceValue = 0f;
		try {
			netpriceValue = Float.parseFloat(Job_page_pageobject.netprice.getAttribute("value"));
			testcase.log(Status.INFO, "Parsed Net Price: " + netpriceValue);
//			System.out.println(netpriceValue + "net price job form");
		} catch (NumberFormatException e) {
			testcase.log(Status.WARNING,
					"Invalid Net Price: " + Job_page_pageobject.netprice.getAttribute("value"));
		}
		float vatpercent = 5.20f;
		
		float expectedGstAmount = netpriceValue * vatpercent / 100;
		expectedGstAmount = Math.round(expectedGstAmount * 100.0f) / 100.0f; // Round to 2 decimal places
		
		String gstcalculatedValue = String.format("%.2f", expectedGstAmount);
		
		if (gstcalculatedValue.equals(jobformGstpercentValue)) {
			testcase.log(Status.PASS, "GST percent value is correct: " + jobformGstpercentValue+ " calculated value: "+gstcalculatedValue);
//			System.out.println("GST percent value is correct: " + jobformGstpercentValue + " calculated value: "
//					+ gstcalculatedValue);
			testcase.log(Status.INFO, "GST calculation is correct based on Net Price and VAT percent");
		} else {
			testcase.log(Status.FAIL, "GST percent value is incorrect. Expected: " + gstcalculatedValue + ", Actual: "
					+ jobformGstpercentValue);
//			System.err.println("GST percent value is incorrect. Expected: " + gstcalculatedValue + ", Actual: "
//					+ jobformGstpercentValue);
			
		}
		

		Thread.sleep(1000);
		Adding_additional_contacts_Object.showmorebtn.click();
		Thread.sleep(2000);

		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.globalthreedot)).click();

		testcase.log(Status.INFO, "Click the three dot icon");

		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.viewtag)).click();
		testcase.log(Status.INFO, "Click the View  option");

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.Account_Viewtag));
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.Account_Viewtag)).click();

		String targetUrl = "contacts/customers";
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		Set<String> allWindows = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(allWindows);
		for (String window : windowList) {
			driver.switchTo().window(window);
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains(targetUrl)) {
				testcase.log(Status.INFO, "Switched to window with URL:" + currentUrl);
				break;
			}
		}
		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.Accountsidemenu));
		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.Accountsidemenu)).click();
		
		
		

		
wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.account_Page_Account_Ref));
//		wait.until(ExpectedConditions.attributeToBeNotEmpty(page.account_Page_Account_Ref, "value"));
		if (Adding_additional_contacts_Object.account_Page_Account_Ref.getAttribute("value").trim().equalsIgnoreCase(Account_Ref.trim())) {
			testcase.log(Status.PASS, "Account Ref is match in account page" + Account_Ref);
		} else {

			testcase.log(Status.FAIL, "Account Ref is not match in account page");
		}

		//
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.account_Type_Dropdown));
		String accounttype = Adding_additional_contacts_Object.account_Type_Dropdown.getText();

		if (accounttype.contains(job_Page_Account_Type.trim())) {
			testcase.log(Status.PASS,
					job_Page_Account_Type.trim() + "Account Type is match in account page" + accounttype);

		} else {
			testcase.log(Status.FAIL, "Account Type is not match in account page");
		}

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.accounts_related_to)).click();
			testcase.log(Status.PASS, "Click the Accounts Related to tab");
		} catch (Exception e) {
			Thread.sleep(2000);
			Adding_additional_contacts_Object.accounts_related_to.click();
			testcase.log(Status.PASS, "Click the Accounts Related to tab");
		}

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.accounts_related_to_acctref));
		if (Account_Ref.trim().equalsIgnoreCase(Adding_additional_contacts_Object.accounts_related_to_acctref.getText().trim())) {
			testcase.log(Status.PASS, Account_Ref.trim() + "Accounts_Related_to Ref Num is match in related to tab"
					+ Adding_additional_contacts_Object.accounts_related_to_acctref.getText().trim());

		} else {

			testcase.log(Status.FAIL, "Accounts_Related_to Ref Num is not match in related to tab");
		}

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.accounts_related_to_companyname));

		if (company_Name.trim().equalsIgnoreCase(Adding_additional_contacts_Object.accounts_related_to_companyname.getText().trim())) {
			testcase.log(Status.PASS,
					company_Name.trim() + "Accounts_Related_to Company Name is match in related to tab"
							+ Adding_additional_contacts_Object.accounts_related_to_companyname.getText().trim());

		} else {
			testcase.log(Status.FAIL, "Accounts_Related_to Company Name is not match in related to tab"
					+ company_Name.trim() + "<>" + Adding_additional_contacts_Object.accounts_related_to_companyname.getText().trim());
		}

		String accounts_related_to_accounttype = Adding_additional_contacts_Object.accounts_related_to_accounttype.getText();
		if (accounts_related_to_accounttype.contains(job_Page_Account_Type.trim())) {
			testcase.log(Status.PASS,
					job_Page_Account_Type.trim() + "Account section Accounts related to tab account type was Match"
							+ accounts_related_to_accounttype);

		} else {
			testcase.log(Status.FAIL, "Account section Accounts related to tab account type was not Match");
		}

		wait.until(ExpectedConditions.elementToBeClickable(Adding_additional_contacts_Object.contacts_Section)).click();
		testcase.log(Status.PASS, "Click the Contacts Section tab");
		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.accounts_related_to_firstname));
		if (Adding_additional_contacts_Object.accounts_related_to_firstname.getText().trim().equalsIgnoreCase(first_Name.trim())) {

			testcase.log(Status.PASS, "Accounts_Related_to First Name is match in Contacts Section"
					+ Adding_additional_contacts_Object.accounts_related_to_firstname.getText().trim());
		} else {

			testcase.log(Status.FAIL, "Accounts_Related_to First Name is not match in Contacts Section "
					+ first_Name.trim() + "<>" + Adding_additional_contacts_Object.accounts_related_to_firstname.getText().trim());

		}
		wait.until(ExpectedConditions.visibilityOf(Adding_additional_contacts_Object.accounts_related_to_lastname));
		if (Adding_additional_contacts_Object.accounts_related_to_lastname.getText().trim().equalsIgnoreCase(last_Name.trim())) {

			testcase.log(Status.PASS, "Accounts_Related_to Last Name is match in Contacts Section"
					+ Adding_additional_contacts_Object.accounts_related_to_lastname.getText().trim());

		} else {
			testcase.log(Status.FAIL, "Accounts_Related_to Last Name is not match in Contacts Section "
					+ last_Name.trim() + "<>" + Adding_additional_contacts_Object.accounts_related_to_lastname.getText().trim());
		}
		driver.close();
		String targetUrl1 = "job/edit";
		Set<String> allWindows1 = driver.getWindowHandles();
		List<String> windowList1 = new ArrayList<>(allWindows1);
		for (String window : windowList1) {
			driver.switchTo().window(window);
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains(targetUrl1)) {
				testcase.log(Status.INFO, "Switched to window with URL:" + currentUrl);
				break;
			}
		}

		String titile = driver.getTitle();
		// System.out.println("titile "+titile);

		testcase.log(Status.INFO, "Job Page Title is :" + titile);

		if (titile.contains(job_Ref_Num.trim())) {
			testcase.log(Status.PASS, "job ref num is present in titile");
			System.out.println("job ref num is present in titile" + job_Ref_Num);

		} else {
			testcase.log(Status.FAIL, "job ref num is not present in titile");
			System.out.println("job ref num is not present in titile" + job_Ref_Num);
		}
		if (titile.contains(Adding_additional_contacts_Object.company_Name.getText().trim())) {
			testcase.log(Status.PASS, "company name is present in titile");

		} else {
			testcase.log(Status.FAIL, "company name is not present in titile");
		}

	}

	public static void New_contact_for_additional_contact(ITestContext context) throws Exception {

		PageFactory.initElements(driver, Add_Customer_pageobject.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		Select select = new Select(Add_Customer_pageobject.chooselayout);
//		select.selectByVisibleText("Automation");

//	    wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));

		
		login_the_page.Conatcts_layout_details(context);
		
		
		
		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.addcustomerheading));

		if (Add_Customer_pageobject.addcustomerheading.isDisplayed()) {
			String heading = Add_Customer_pageobject.addcustomerheading.getText();

			testcase.log(Status.PASS, "Add Customer page is displayed successfully: " + heading);
		} else {

			testcase.log(Status.FAIL, "Add Customer page is not displayed ");
		}
		Thread.sleep(2000);
		Select select = new Select(Add_Customer_pageobject.chooselayout);
		select.selectByVisibleText(propertyfile().getProperty("layout"));
	
		
		
//		try {
//			Add_Customer_pageobject.salutation.click();
////			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.salutation)).click();
//			String salutation = "//*[text()='" + propertyfile().getProperty("salutation") + "']";
//			WebElement salutationselect = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(salutation)));
//			try {
//				js.executeScript("arguments[0].scrollIntoView(true);", salutation);
//				salutationselect.click();
//			} catch (StaleElementReferenceException e) {
//				for (int attempt = 0; attempt < 2; attempt++) {
//					try {
//						WebElement fresh = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(salutation)));
//						((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
//								fresh);
//						fresh.click();
//						break;
//					} catch (StaleElementReferenceException ignore) {
//						try {
//							Thread.sleep(200);
//						} catch (InterruptedException ie) {
//							Thread.currentThread().interrupt();
//						}
//					}
//				}
//			} catch (Exception e) {
		
		
		
		
//		Add_Customer_pageobject.salutation.click();
//		Thread.sleep(2000);
//		Add_Customer_pageobject.salutationsearch.click();
//
//		    Thread.sleep(2000);
//		    Add_Customer_pageobject.salutationsearch.sendKeys("M");
//		
//
//	Add_Customer_pageobject.selectsalutation.click();
//				
//				
				
//			}
//
//			testcase.log(Status.PASS, "Select salutation");
//		} catch (Exception e) {
//			// TODO: handle exception
//		}

		File f = new File("src//main//resources//Add_conatct2.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop4 = new Properties();
		prop4.load(fis);

		firstname = prop4.getProperty("firstnamemulti");
		lastname = prop4.getProperty("lastnamemulti");
		Add_Customer_pageobject.firstname.sendKeys(prop4.getProperty("firstnamemulti"));

		String firstnameplus = bumpTrailingNumber(prop4.getProperty("firstnamemulti"));

		prop4.setProperty("firstnamemulti", firstnameplus);

		testcase.log(Status.INFO, "Enter the first name");
		String firstname = Add_Customer_pageobject.firstname.getAttribute("value");
		if (firstname.toUpperCase().charAt(0) == firstname.charAt(0)) {
			testcase.log(Status.PASS, "Firstname Firstcharater change to upper case");
		} else {

			testcase.log(Status.PASS, "Firstname Firstcharater not change to upper case");
		}

		Add_Customer_pageobject.lastname.sendKeys(prop4.getProperty("lastnamemulti"));

		String lastnameplus = bumpTrailingNumber(prop4.getProperty("lastnamemulti"));
		prop4.setProperty("lastnamemulti", lastnameplus);
		testcase.log(Status.INFO, "Enter the last name");

		String lastname = Add_Customer_pageobject.lastname.getAttribute("value");
		if (lastname.toUpperCase().charAt(0) == lastname.charAt(0)) {

			testcase.log(Status.PASS, "lastname Firstcharater change to upper case");
		} else {

			testcase.log(Status.FAIL, "lastname Firstcharater not change to upper case");
		}
		Thread.sleep(3000);

		try {
			Add_Customer_pageobject.email.sendKeys("shalini");
		} catch (Exception e) {
			Add_Customer_pageobject.email2.sendKeys("shalini");
		}

		testcase.log(Status.INFO, "lastname Firstcharater not change to upper case");
		if (Add_Customer_pageobject.emailerr.isDisplayed()) {
			String actualemailerror = Add_Customer_pageobject.emailerr.getText();

			testcase.log(Status.PASS, "Enter invalid mail id error shown:" + actualemailerror);

		} else {
			testcase.log(Status.FAIL, "error message not shows");
		}
		
		Add_Customer_pageobject.email.sendKeys(Keys.CONTROL + "a");
		Add_Customer_pageobject.email.sendKeys(Keys.DELETE);
	//	Add_Customer_pageobject.email.clear();

		testcase.log(Status.INFO, "Clear the invalid mail ");
		Add_Customer_pageobject.email.sendKeys(propertyfile().getProperty("email"));

		testcase.log(Status.INFO, "Enter valid Mail id");

		Add_Customer_pageobject.phone.sendKeys("sds");

		testcase.log(Status.INFO, "Enter invalid text not a number enter to check error message showing or not");
		if (Add_Customer_pageobject.phoneerrormsg.isDisplayed()) {
			String text = Add_Customer_pageobject.phoneerrormsg.getText();

			testcase.log(Status.PASS, "ErroR showns: " + text);

		} else {

			testcase.log(Status.FAIL, "invalid error message not shows");
		}

		Add_Customer_pageobject.phone.sendKeys(Keys.CONTROL + "a");
		Add_Customer_pageobject.phone.sendKeys(Keys.DELETE);


		testcase.log(Status.INFO, "Clear the invalid text in phone text box");
		Add_Customer_pageobject.phone.sendKeys(propertyfile().getProperty("phoneno"));

		testcase.log(Status.INFO, "Enter valid phone number");

		Add_Customer_pageobject.mobile.sendKeys("sds");

		testcase.log(Status.INFO, "Enter invalid text not a number enter to check error message showing or not");

		if (Add_Customer_pageobject.mobileerrormsg.isDisplayed()) {
			String text = Add_Customer_pageobject.mobileerrormsg.getText();

			testcase.log(Status.PASS, " if enter alphapate in mobile field ErroR showns: " + text);

		} else {

			testcase.log(Status.FAIL, "invalid error message not shows");
		}


		Add_Customer_pageobject.mobile.sendKeys(Keys.CONTROL + "a");
		Add_Customer_pageobject.mobile.sendKeys(Keys.DELETE);


		testcase.log(Status.INFO, "Clear the invalid text in mobile text box");

		Add_Customer_pageobject.mobile.sendKeys(propertyfile().getProperty("alternatemobileno"));

		testcase.log(Status.INFO, "Enter the mobile nuber after clear invalid mobile number");

		String s = "yes";
		if (propertyfile().getProperty("default_contact").equals(s)) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.defcontact));
			Add_Customer_pageobject.defcontact.click();

			testcase.log(Status.INFO, "click the defcontact");
		} else {

			testcase.log(Status.INFO, "not click the defcontact");
		}

		if (Add_Customer_pageobject.defcontact.isSelected()) {

			testcase.log(Status.PASS, "Default contact selected succesfully");
		} else {

			testcase.log(Status.FAIL, "Default contact not able to click ");
		}

		try {
			if (Add_Customer_pageobject.companynamefield.isDisplayed()) {
//
//				new WebDriverWait(driver, Duration.ofSeconds(15)).until(drv -> {
//					WebElement el = Add_Customer_pageobject.companyname;
//					try {
//						boolean displayed = el.isDisplayed();
//						boolean enabled = el.isEnabled();
//						boolean interactable = isInteractable(drv, el);
//						return displayed && enabled && interactable;
//					} catch (Exception ignore) {
//						return false;
//
//					}
//				});
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
						Add_Customer_pageobject.companyname);

				Actions action = new Actions(driver);
				action.moveToElement(Add_Customer_pageobject.companyname).click(Add_Customer_pageobject.companyname)
						.build().perform();

				String compnayname = prop4.getProperty("companyname");
				Add_Customer_pageobject.companyname.clear();
				

				for (char c : compnayname.toCharArray()) {

					Add_Customer_pageobject.companyname.sendKeys(String.valueOf(c));
					Thread.sleep(150); // delay 150ms between characters
				}

				Thread.sleep(4000);
				wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.selectcompany));
				wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.selectcompany)).click();

			}
			testcase.log(Status.INFO, "Enter the company name");

		} catch (Exception e) {
			testcase.log(Status.INFO, "Company field not displayed");
		}

		Select addressselect = new Select(Add_Customer_pageobject.addresstype);
		List<WebElement> list2 = addressselect.getOptions();
		int size2 = list2.size();
		for (int i = 1; i <= size2 - 1; i++) {
			addressselect.selectByIndex(i);
		}

		testcase.log(Status.INFO, "Select Address Type");

		Add_Customer_pageobject.address1.sendKeys(propertyfile().getProperty("address1"));

		testcase.log(Status.INFO, "Enter the Address1 in text box");

		Add_Customer_pageobject.address2.sendKeys(propertyfile().getProperty("address2"));

		testcase.log(Status.INFO, "Enter the Address2 in text box");

		Add_Customer_pageobject.city.sendKeys(propertyfile().getProperty("city"));

		testcase.log(Status.INFO, "Enter the city in text box");
		Add_Customer_pageobject.zipcode.clear();
		Add_Customer_pageobject.zipcode.sendKeys(propertyfile().getProperty("zipcode"));

		waitForLoaderToDisappear(wait);
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.zipcodesearch)).click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Click zipcode search field");

		testcase.log(Status.INFO, "Click the state field");

		try {
			Add_Customer_pageobject.stateselect.click();
			Thread.sleep(2000);
//			Add_Customer_pageobject.statesearch.click();
//			Thread.sleep(1000);
//			Add_Customer_pageobject.statesearch.sendKeys(propertyfile().getProperty("state"));
//			Thread.sleep(2000);
			Add_Customer_pageobject.selectsource.click();
			Thread.sleep(2000);

		} catch (Throwable e) {

		}
		try {
			Add_Customer_pageobject.state.sendKeys(propertyfile().getProperty("state"));
		} catch (Throwable e) {

		}

		testcase.log(Status.INFO, "Enter the desierd state");

//		Add_Customer_pageobject.multipleselect.click();
//		Thread.sleep(1000);
//		Add_Customer_pageobject.selectmultipleselect.click();

		String verify = Add_Customer_pageobject.currency.getAttribute("value");

		testcase.log(Status.INFO, "currency shown; " + verify);

		// Add_Customer_pageobject.emailaddress.sendKeys("san@gmail");

		String env = ConfigReader.get("environment").toUpperCase();

		File typeFile = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\contact_field_type.properties");
		Properties typeProps = new Properties();
		typeProps.load(new FileInputStream(typeFile));

		File customfield = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\Contact_custom_fields.properties");
		Properties customProps = new Properties();
		customProps.load(new FileInputStream(customfield));

		for (String fieldName : customProps.stringPropertyNames()) {

			String value = customProps.getProperty(fieldName); // e.g: "1#4"
			String[] split = value.split("#");

			String fieldId = split[0];
			String conditionId = split[1];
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

//			String UifieldName = fieldName.replaceAll("_+", " ");
			String UifieldName = fieldName;

			WebElement label = driver.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

			js.executeScript("arguments[0].scrollIntoView(true);", label);

			add_conatct_handleField(UifieldName, fieldType, conditionId);
			Thread.sleep(1000);

		}

		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.savebtn)).click();
		testcase.log(Status.INFO, "Click the save button to save the customer information");

		captureToastAndScreenshot("New Customer Added successfully");

		FileOutputStream outputStream2 = new FileOutputStream(f);
		prop4.store(outputStream2, prop4.getProperty(""));
		outputStream2.close();

	}

	private static String bumpTrailingNumber(String s) {
		String base = s.replaceAll("\\d+$", "");
		String digits = s.substring(base.length());
		int n = digits.isEmpty() ? 0 : Integer.parseInt(digits);
		return base + String.format("%02d", n + 1);
	}

}
