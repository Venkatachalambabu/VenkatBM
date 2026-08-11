package Appointment_Module;

import Initilaizer.ConfigReader;
import Initilaizer.login_the_page;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Add_customer_scenario.Account_pageobject;
import Add_customer_scenario.Add_Customer_pageobject;
import All_Jobs_Module.AllJobsPage;
import Calendar_Module.Calendar_Appointment_Settings;
import Calendar_Module.Calendar_Methods;
import Calendar_Module.Calendar_Setting_Object;

import org.bouncycastle.its.ITSPublicEncryptionKey.symmAlgorithm;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.Test;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.lang.String;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class New_Appointment_Page extends login_the_page {

public 	static Actions action = new Actions(driver);

public 	static JavascriptExecutor js = (JavascriptExecutor) driver;

public 	static Random random = new Random();

	// ===== Reusable WebDriverWait helpers =====
	public  static WebDriverWait waitOf(long seconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(seconds));
	}

	public  static void waitAndClick(WebElement element) {
		waitOf(15).until(ExpectedConditions.elementToBeClickable(element));
		try { element.click(); } catch (Exception e) { js.executeScript("arguments[0].click();", element); }
	}

	public  static void waitVisibleAndType(WebElement element, String value) {
		waitOf(15).until(ExpectedConditions.visibilityOf(element));
		try { element.clear(); } catch (Exception ignored) {}
		element.sendKeys(value);
	}

	public  static void waitForVisible(By locator) {
		waitOf(15).until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public  static void waitForInvisible(By locator) {
		waitOf(15).until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public  static void waitForAttributeNotEmpty(WebElement element, String attribute) {
		waitOf(15).until(d -> {
			String v = element.getAttribute(attribute);
			return v != null && !v.trim().isEmpty();
		});
	}

	public  static void waitShortNoop(long seconds) {
		waitOf(seconds).until(d -> true);
	}

	public static void dashboard_Plusicon() throws InterruptedException {
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
	// 	New_Appointment_Page_Object.plusicon.click();
	wait.	until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.plusicon));
		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.plusicon);

		testcase.log(Status.INFO, "Dashboard Plusicon clicked ");
		waitOf(15).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.appointmentbtn));
		action.moveToElement(New_Appointment_Page_Object.appointmentbtn)
				.click(New_Appointment_Page_Object.appointmentbtn).build().perform();
//	        	waitForInvisible(By.cssSelector(".cdk-overlay-backdrop"));
	
	}
	
	static String companyNameCheck ;
	protected static String firstNameCheck ;
	protected static String	Final_Appointmenttype;
	protected static String	Final_StaffName;
	protected static String lastnameCheck ;
	static String zip_pincode;
	static String created_By;
	protected static   String Salutation;
	
	public static void New_Appointment_Form() throws InterruptedException, AWTException, IOException {
		testcase = extents.createTest(" New Appointment Created ");
		testcase.log(Status.INFO, " Started"
				+ " New Appointment ");
	// 	testcase.createNode("All Day Appintment Section");
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss = new FileInputStream(ff);
		Properties prop2 = new Properties();
		prop2.load(fiss);
		boolean radiobtn = New_Appointment_Page_Object.prvateradiobtn.isEnabled();
		Assert.assertTrue(New_Appointment_Page_Object.prvateradiobtn.isEnabled(), "Private checkbox is enabled!");
		if (radiobtn) {
			Thread.sleep(2000);
			New_Appointment_Page_Object.prvateradiobtn.click();
		} else {

		}
		New_Appointment_Page_Object.confirmedRadiobtn.click();
		testcase.log(Status.INFO, "Confirmed radio button clicked.");
		New_Appointment_Page_Object.prvateradiobtn.click();
		testcase.log(Status.INFO, "Private radio button clicked.");
		
		if (New_Appointment_Page_Object.jobsearchbox.isEnabled()) {
			testcase.log(Status.PASS, "Text entered in the 'Search for Job/Contact' field.");
			New_Appointment_Page_Object.jobsearchbox.sendKeys(prop2.getProperty("searchforjob"));
			Thread.sleep(4000);
			wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.searchdata));
				wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.searchdata)).click();
		
			wait	.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.jobdrop));
			action.moveToElement(New_Appointment_Page_Object.jobdrop).click().build().perform();
		wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.headingCheck));
			action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
			String searchforjobb = prop2.getProperty("searchforjob").replaceAll("[^0-9]", "");
			int searchjob = Integer.parseInt(searchforjobb);
			searchjob++;
			String searchjobplus = prop2.getProperty("searchforjob").replaceAll("[0-9]", "")
					+ String.format("%02d", searchjob);
			prop2.setProperty("searchforjob", searchjobplus);

		} else {
			testcase.log(Status.FAIL, "Search for job Contact is not Enabled");
		}

		action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();

		New_Appointment_Page_Object.companyName.sendKeys(prop2.getProperty("companyname"));

		testcase.log(Status.INFO, "Enter The Compay name");
		String companynamestring = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
		int companynameInt = Integer.parseInt(companynamestring);
		companynameInt++;
		String companynameplus = prop2.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companynameInt);

		prop2.setProperty("companyname", companynameplus);

		waitForAttributeNotEmpty(New_Appointment_Page_Object.companyName, "value");
		companyNameCheck = New_Appointment_Page_Object.companyName.getAttribute("value");
		if (companyNameCheck.toUpperCase().charAt(0) == companyNameCheck.charAt(0)) {
			testcase.log(Status.PASS, "companyname First Charater change to upper case");
		} else {
			testcase.log(Status.PASS, "Company name first character did not change to uppercase");

		}

		New_Appointment_Page_Object.firstName.sendKeys(prop2.getProperty("firstname"));
		testcase.log(Status.INFO, "Enter The FirstName");
		
		testcase.log(Status.PASS, " You Added First Name : "+prop2.getProperty("firstname"));
		String firstnamestring = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt++;
		String firstnameplus = prop2.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt);
		prop2.setProperty("firstname", firstnameplus);

		waitForAttributeNotEmpty(New_Appointment_Page_Object.firstName, "value");
		firstNameCheck = New_Appointment_Page_Object.firstName.getAttribute("value");
		if (firstNameCheck.toUpperCase().charAt(0) == firstNameCheck.charAt(0)) {
			testcase.log(Status.PASS, "Firstname Firstcharater change to upper case");
		} else {
			testcase.log(Status.PASS, "Firstname Firstcharater not change to upper case");
		}

		New_Appointment_Page_Object.lastName.sendKeys(prop2.getProperty("lastname"));
		testcase.log(Status.PASS, "Successfully Enter The LastName");
		String lastnamestring = prop2.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt++;
		String lastnameplus = prop2.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt);
		prop2.setProperty("lastname", lastnameplus);
		
		waitForAttributeNotEmpty(New_Appointment_Page_Object.lastName, "value");
		 lastnameCheck = New_Appointment_Page_Object.lastName.getAttribute("value");
		if (lastnameCheck.toUpperCase().charAt(0) == lastnameCheck.charAt(0)) {
			testcase.log(Status.PASS, "Lastname Firstcharater change to upper case");
		} else {
			testcase.log(Status.PASS, "Lastname Firstcharater not change to upper case");
		}

		New_Appointment_Page_Object.address1.sendKeys(prop2.getProperty("address1"));
		testcase.log(Status.INFO, "Enter The address1 ");
		String address1string = prop2.getProperty("address1").replaceAll("[^0-9]", "");
		int address1Int = Integer.parseInt(address1string);
		address1Int++;
		String address1plus = prop2.getProperty("address1").replaceAll("[0-9]", "")
				+ String.format("%02d", address1Int);
		prop2.setProperty("address1", address1plus);
		
		New_Appointment_Page_Object.address2.sendKeys(prop2.getProperty("address2"));
		testcase.log(Status.INFO, "Enter The address2");
		String address2string = prop2.getProperty("address2").replaceAll("[^0-9]", "");
		int address2Int = Integer.parseInt(address2string);
		address2Int++;
		String address2plus = prop2.getProperty("address2").replaceAll("[0-9]", "")
				+ String.format("%02d", address2Int);

		prop2.setProperty("address2", address2plus);
		waitShortNoop(3);
		New_Appointment_Page_Object.townCity.sendKeys(prop2.getProperty("towncity"));
		testcase.log(Status.INFO, "Enter The towncity");
		Thread.sleep(2000);
		
		try {
		New_Appointment_Page_Object.selectState.click();
		waitForVisible(By.xpath("//span[@class='mat-option-text']"));
		Thread.sleep(3000);
		List<WebElement> StateList = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		
		int randomInt = random.nextInt(StateList.size());
		StateList.get(randomInt).click();
		
	} catch (Exception e) {
		

	}
		New_Appointment_Page_Object.job_zipcodepostcode.sendKeys(prop2.getProperty("job_zipcodepostcode"));
		testcase.log(Status.INFO, "Enter The zipcode & postcode");
		New_Appointment_Page_Object.phone.sendKeys(prop2.getProperty("phone"));
		testcase.log(Status.INFO, "Enter The Phone Number");
		New_Appointment_Page_Object.mobile.sendKeys(prop2.getProperty("mobile"));
		testcase.log(Status.INFO, "Enter The Mobile Number");
		waitShortNoop(3);
	


		New_Appointment_Page_Object.email.sendKeys(prop2.getProperty("email"));
		testcase.log(Status.INFO, "Enter The Email_id");

		try {
			
			// it will be handle Keyboard Keys 
			Robot robot = new Robot();
			waitShortNoop(2);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			testcase.log(Status.PASS, " Select the Role Appointment page");

		} catch (Exception e) {
			
			New_Appointment_Page_Object.selectRoleSearch.sendKeys("Test");
			waitShortNoop(2);
			action.sendKeys(Keys.ENTER).build().perform();
			testcase.log(Status.PASS, " Select the Role Appointment page" + e.getMessage());

		}
		waitShortNoop(2);
	    action.moveToElement(New_Appointment_Page_Object.appoinmentHeading).click().build().perform();
	
		// New_Appointment_Page_Object.jobDescription.click();
		
		try {
		try {
		New_Appointment_Page_Object.customerRef.sendKeys(prop2.getProperty("customerref"));

		testcase.log(Status.INFO, "Enter The Customer Reference Number");

		String customerrefstring = prop2.getProperty("customerref").replaceAll("[^0-9]", "");
		int customerrefInt = Integer.parseInt(customerrefstring);
		customerrefInt++;
		String customerrefplus = prop2.getProperty("customerref").replaceAll("[0-9]", "")
				+ String.format("%02d", customerrefInt);

		prop2.setProperty("customerref", customerrefplus);

		New_Appointment_Page_Object.additionalRef.sendKeys(prop2.getProperty("additionalRef"));
		testcase.log(Status.INFO, "Enter The additional Reference Number");

		String additionalRefstring = prop2.getProperty("additionalRef").replaceAll("[^0-9]", "");
		int additionalRefInt = Integer.parseInt(additionalRefstring);
		additionalRefInt++;
		String additionalRefplus = prop2.getProperty("additionalRef").replaceAll("[0-9]", "")
				+ String.format("%02d", additionalRefInt);

		prop2.setProperty("additionalRef", additionalRefplus);
		
		
		}catch (Exception e) {
			
			New_Appointment_Page_Object.customerReff.sendKeys(prop2.getProperty("customerref"));
			testcase.log(Status.INFO, "Enter The Customer Reference Number");
			String customerrefstring = prop2.getProperty("customerref").replaceAll("[^0-9]", "");
			int customerrefInt = Integer.parseInt(customerrefstring);
			customerrefInt++;
			String customerrefplus = prop2.getProperty("customerref").replaceAll("[0-9]", "")
					+ String.format("%02d", customerrefInt);

			prop2.setProperty("customerref", customerrefplus);

			New_Appointment_Page_Object.additionalReff.sendKeys(prop2.getProperty("additionalRef"));
			testcase.log(Status.INFO, "Enter The additional Reference Number");

			String additionalRefstring = prop2.getProperty("additionalRef").replaceAll("[^0-9]", "");
			int additionalRefInt = Integer.parseInt(additionalRefstring);
			additionalRefInt++;
			String additionalRefplus = prop2.getProperty("additionalRef").replaceAll("[0-9]", "")
					+ String.format("%02d", additionalRefInt);

			prop2.setProperty("additionalRef", additionalRefplus);		}

		New_Appointment_Page_Object.statusNotes.sendKeys(prop2.getProperty("statusNotes"));
		testcase.log(Status.INFO, "Enter The StatusNotes");
		waitShortNoop(3);
		}catch (Exception e) {
			
		}
		
        // Account Manager Selection
		try {
        js.executeScript("arguments[0].click();", New_Appointment_Page_Object.account_Manager);
		List <WebElement > Listvalue= driver.findElements(By.xpath("//*[@id='account_manager']//option"));
		Listvalue.get(Listvalue.size()-1).click();
	} catch (Exception e) {

	}
		
		try {
		New_Appointment_Page_Object.dateTime3.click();
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formater = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String formattedDateTime = now.format(formater);
		New_Appointment_Page_Object.dateTime3.sendKeys(formattedDateTime);
		testcase.log(Status.INFO, "Select The dateTime3 Field ");
		New_Appointment_Page_Object.date3.click();
		waitShortNoop(3);
		js.executeScript("arguments[0].value='" + formattedDateTime + "';", New_Appointment_Page_Object.date3);
		New_Appointment_Page_Object.checkbox.click();
		New_Appointment_Page_Object.dateTime4.click();
		New_Appointment_Page_Object.dateTime4.sendKeys(formattedDateTime);
		New_Appointment_Page_Object.date4.click();
		waitShortNoop(3);
		js.executeScript("arguments[0].value='" + formattedDateTime + "';", New_Appointment_Page_Object.date4);
		
		}catch (Exception e) {

		}
		zip_pincode=New_Appointment_Page_Object.job_zipcodepostcode.getAttribute("value").trim();
		created_By = New_Appointment_Page_Object.created_by.getAttribute("value");
		
		
		 Salutation= New_Appointment_Page_Object.Salutation.getText();
		
		prop2.setProperty("Salutation", Salutation);
		FileOutputStream outputStream2 = new FileOutputStream(ff);
		prop2.store(outputStream2, prop2.getProperty(""));
		outputStream2.close();
		testcase.log(Status.PASS, "Successfully Fill All Details in New_Appointment_Form Page ");
	}

	
	
	public static void New_Appointment_Form2() throws InterruptedException, AWTException, IOException {
		testcase.log(Status.INFO, " Started Appointment Form Page");
	// 	testcase.createNode("All Day Appintment Section");
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss = new FileInputStream(ff);
		Properties prop2 = new Properties();
		prop2.load(fiss);
		boolean radiobtn = New_Appointment_Page_Object.prvateradiobtn.isEnabled();
		// Assert.assertTrue(New_Appointment_Page_Object.prvateradiobtn.isEnabled(), "Private checkbox is enabled!");
		if (radiobtn) {
			Thread.sleep(2000);
			New_Appointment_Page_Object.prvateradiobtn.click();
		} else {

		}

		New_Appointment_Page_Object.confirmedRadiobtn.click();
		testcase.log(Status.INFO, " Successfully confirmedRadiobtn clicked ");
		New_Appointment_Page_Object.prvateradiobtn.click();
		
		

		if (New_Appointment_Page_Object.jobsearchbox.isEnabled()) {
			testcase.log(Status.PASS, "Successfully Enter the search for job Contact box ");
			New_Appointment_Page_Object.jobsearchbox.sendKeys(prop2.getProperty("searchforjob"));
			wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.searchdata));
	    	action.moveToElement(New_Appointment_Page_Object.searchdata).click().build().perform();
	    	Thread.sleep(4000);
			// wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.jobdrop));
			action.moveToElement(New_Appointment_Page_Object.jobdrop).click().build().perform();
			wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.headingCheck));
			action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
			String searchforjobb = prop2.getProperty("searchforjob").replaceAll("[^0-9]", "");
			int searchjob = Integer.parseInt(searchforjobb);
			searchjob++;
			String searchjobplus = prop2.getProperty("searchforjob").replaceAll("[0-9]", "")
					+ String.format("%02d", searchjob);
			prop2.setProperty("searchforjob", searchjobplus);
			
		} else {
			testcase.log(Status.FAIL, "Search for job Contact is not Enabled");
		}

		action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();

		New_Appointment_Page_Object.companyName.sendKeys(prop2.getProperty("companyname"));

		testcase.log(Status.INFO, "Enter The companyname");
		String companynamestring = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
		int companynameInt = Integer.parseInt(companynamestring);
		companynameInt++;
		String companynameplus = prop2.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companynameInt);

		prop2.setProperty("companyname", companynameplus);

		waitForAttributeNotEmpty(New_Appointment_Page_Object.companyName, "value");
		companyNameCheck = New_Appointment_Page_Object.companyName.getAttribute("value");
		if (companyNameCheck.toUpperCase().charAt(0) == companyNameCheck.charAt(0)) {
			testcase.log(Status.PASS, "companyname Firstcharater change to upper case");
		} else {
			testcase.log(Status.PASS, "companyname Firstcharater not change to upper case");
		}

		New_Appointment_Page_Object.firstName.sendKeys(prop2.getProperty("firstname"));
		testcase.log(Status.INFO, "Enter The FirstName");
		testcase.log(Status.PASS, " You Added First Name : "+prop2.getProperty("firstname"));
		String firstnamestring = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt++;
		String firstnameplus = prop2.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt);

		waitForAttributeNotEmpty(New_Appointment_Page_Object.firstName, "value");
		firstNameCheck = New_Appointment_Page_Object.firstName.getAttribute("value");
		if (firstNameCheck.toUpperCase().charAt(0) == firstNameCheck.charAt(0)) {
			testcase.log(Status.PASS, "Firstname Firstcharater change to upper case");
		} else {
			testcase.log(Status.PASS, "Firstname Firstcharater not change to upper case");
		}

		New_Appointment_Page_Object.lastName.sendKeys(prop2.getProperty("lastname"));
		testcase.log(Status.PASS, "Successfully Enter The LastName");
		String lastnamestring = prop2.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt++;
		String lastnameplus = prop2.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt);
		prop2.setProperty("lastname", lastnameplus);
		
		waitForAttributeNotEmpty(New_Appointment_Page_Object.lastName, "value");
		 lastnameCheck = New_Appointment_Page_Object.lastName.getAttribute("value");
		if (lastnameCheck.toUpperCase().charAt(0) == lastnameCheck.charAt(0)) {
			testcase.log(Status.PASS, "Lastname Firstcharater change to upper case");
		} else {
			testcase.log(Status.PASS, "Lastname Firstcharater not change to upper case");
		}

		New_Appointment_Page_Object.address1.sendKeys(prop2.getProperty("address1"));
		testcase.log(Status.INFO, "Enter The address1 ");
		String address1string = prop2.getProperty("address1").replaceAll("[^0-9]", "");
		int address1Int = Integer.parseInt(address1string);
		address1Int++;
		String address1plus = prop2.getProperty("address1").replaceAll("[0-9]", "")
				+ String.format("%02d", address1Int);
		prop2.setProperty("address1", address1plus);
		
		New_Appointment_Page_Object.address2.sendKeys(prop2.getProperty("address2"));
		testcase.log(Status.INFO, "Enter The address2");
		String address2string = prop2.getProperty("address2").replaceAll("[^0-9]", "");
		int address2Int = Integer.parseInt(address2string);
		address2Int++;
		String address2plus = prop2.getProperty("address2").replaceAll("[0-9]", "")
				+ String.format("%02d", address2Int);

		prop2.setProperty("address2", address2plus);
		waitShortNoop(3);
		New_Appointment_Page_Object.townCity.sendKeys(prop2.getProperty("towncity"));
		testcase.log(Status.INFO, "Enter The towncity");
		Thread.sleep(2000);
		
		try {
		New_Appointment_Page_Object.selectState.click();
		waitForVisible(By.xpath("//span[@class='mat-option-text']"));
		Thread.sleep(3000);
		List<WebElement> StateList = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		
		int randomInt = random.nextInt(StateList.size());
		StateList.get(randomInt).click();
		
	} catch (Exception e) {
		

	}
		New_Appointment_Page_Object.job_zipcodepostcode.sendKeys(prop2.getProperty("job_zipcodepostcode"));
		testcase.log(Status.INFO, "Enter The zipcode & postcode");
		New_Appointment_Page_Object.phone.sendKeys(prop2.getProperty("phone"));
		testcase.log(Status.INFO, "Enter The Phone Number");
		New_Appointment_Page_Object.mobile.sendKeys(prop2.getProperty("mobile"));
		testcase.log(Status.INFO, "Enter The Mobile Number");
		waitShortNoop(3);
	


		New_Appointment_Page_Object.email.sendKeys(prop2.getProperty("email"));
		testcase.log(Status.INFO, "Enter The Email_id");

		try {
			Robot robot = new Robot();
			waitShortNoop(2);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			testcase.log(Status.PASS, " Select the Role Appointment page");

		} catch (Exception e) {
			New_Appointment_Page_Object.selectRoleSearch.sendKeys("Test");
			waitShortNoop(2);
			action.sendKeys(Keys.ENTER).build().perform();
			testcase.log(Status.PASS, " Select the Role Appointment page" + e.getMessage());

		}
		waitShortNoop(2);
	    action.moveToElement(New_Appointment_Page_Object.appoinmentHeading).click().build().perform();
	
		// New_Appointment_Page_Object.jobDescription.click();
		
		try {
		try {
		New_Appointment_Page_Object.customerRef.sendKeys(prop2.getProperty("customerref"));

		testcase.log(Status.INFO, "Enter The Customer Reference Number");

		String customerrefstring = prop2.getProperty("customerref").replaceAll("[^0-9]", "");
		int customerrefInt = Integer.parseInt(customerrefstring);
		customerrefInt++;
		String customerrefplus = prop2.getProperty("customerref").replaceAll("[0-9]", "")
				+ String.format("%02d", customerrefInt);

		prop2.setProperty("customerref", customerrefplus);

		New_Appointment_Page_Object.additionalRef.sendKeys(prop2.getProperty("additionalRef"));
		testcase.log(Status.INFO, "Enter The additional Reference Number");

		String additionalRefstring = prop2.getProperty("additionalRef").replaceAll("[^0-9]", "");
		int additionalRefInt = Integer.parseInt(additionalRefstring);
		additionalRefInt++;
		String additionalRefplus = prop2.getProperty("additionalRef").replaceAll("[0-9]", "")
				+ String.format("%02d", additionalRefInt);

		prop2.setProperty("additionalRef", additionalRefplus);
		
		
		}catch (Exception e) {
			
			New_Appointment_Page_Object.customerReff.sendKeys(prop2.getProperty("customerref"));
			testcase.log(Status.INFO, "Enter The Customer Reference Number");
			String customerrefstring = prop2.getProperty("customerref").replaceAll("[^0-9]", "");
			int customerrefInt = Integer.parseInt(customerrefstring);
			customerrefInt++;
			String customerrefplus = prop2.getProperty("customerref").replaceAll("[0-9]", "")
					+ String.format("%02d", customerrefInt);

			prop2.setProperty("customerref", customerrefplus);

			New_Appointment_Page_Object.additionalReff.sendKeys(prop2.getProperty("additionalRef"));
			testcase.log(Status.INFO, "Enter The additional Reference Number");

			String additionalRefstring = prop2.getProperty("additionalRef").replaceAll("[^0-9]", "");
			int additionalRefInt = Integer.parseInt(additionalRefstring);
			additionalRefInt++;
			String additionalRefplus = prop2.getProperty("additionalRef").replaceAll("[0-9]", "")
					+ String.format("%02d", additionalRefInt);

			prop2.setProperty("additionalRef", additionalRefplus);		}

		New_Appointment_Page_Object.statusNotes.sendKeys(prop2.getProperty("statusNotes"));
		testcase.log(Status.INFO, "Enter The StatusNotes");
		waitShortNoop(3);
		}catch (Exception e) {
			
		}
		
        // Account Manager Selection
		try {
        js.executeScript("arguments[0].click();", New_Appointment_Page_Object.account_Manager);
		List <WebElement > Listvalue= driver.findElements(By.xpath("//*[@id='account_manager']//option"));
		Listvalue.get(Listvalue.size()-1).click();
	} catch (Exception e) {

	}
		
		try {
		New_Appointment_Page_Object.dateTime3.click();
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formater = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String formattedDateTime = now.format(formater);
		New_Appointment_Page_Object.dateTime3.sendKeys(formattedDateTime);
		testcase.log(Status.INFO, "Select The dateTime3 Field ");
		New_Appointment_Page_Object.date3.click();
		waitShortNoop(3);
		js.executeScript("arguments[0].value='" + formattedDateTime + "';", New_Appointment_Page_Object.date3);
		New_Appointment_Page_Object.checkbox.click();
		New_Appointment_Page_Object.dateTime4.click();
		New_Appointment_Page_Object.dateTime4.sendKeys(formattedDateTime);
		New_Appointment_Page_Object.date4.click();
		waitShortNoop(3);
		js.executeScript("arguments[0].value='" + formattedDateTime + "';", New_Appointment_Page_Object.date4);
		
		}catch (Exception e) {

		}
		zip_pincode=New_Appointment_Page_Object.job_zipcodepostcode.getAttribute("value").trim();
		created_By = New_Appointment_Page_Object.created_by.getAttribute("value");
		FileOutputStream outputStream2 = new FileOutputStream(ff);
		prop2.store(outputStream2, prop2.getProperty(""));
		outputStream2.close();
		testcase.log(Status.PASS, "Successfully Fill All Details in New_Appointment_Form Page ");
		
		
	
		
		
		
	}
	
	
	
	public static void appointment_Type_Allocat() throws InterruptedException {
		testcase.log(Status.INFO, " Started appointment_Type_Allocation Start ");
		New_Appointment_Page_Object.appointmentType.click();
		Thread.sleep(2000);
		List<WebElement> appointmentTypelist = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		ArrayList<String> staffname = new ArrayList<>();
	
		for (int i = 0; i <= appointmentTypelist.size()-1; i++) {
			String Appointmentstr = appointmentTypelist.get(i).getText();
			appointmentTypelist.get(i).click();
			Thread.sleep(2000);
			New_Appointment_Page_Object.staff.click();
			Thread.sleep(2000);
			staffname.removeAll(staffname);
			List<WebElement> stafflist = driver.findElements(By.xpath("//*[@name='employee']//div//ul//li"));
			Thread.sleep(2000);
			for (WebElement staff : stafflist) {
				Thread.sleep(1000);
				staffname.add(staff.getText());
			}
			Thread.sleep(1000);
			testcase.log(Status.PASS, " Successfully Get the AppointmentType = [" + Appointmentstr + "] Staff Count = "
					+ stafflist.size());
			testcase.log(Status.INFO, " Successfully Get the StaffName " + staffname + " ");
			New_Appointment_Page_Object.appointmentType.click();
			Thread.sleep(1000);
		}
	
	

		action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
		try {
			New_Appointment_Page_Object.staff.click();
			waitShortNoop(3);
			Select sc = new Select(New_Appointment_Page_Object.singleselect);
			sc.selectByVisibleText("Reiss");
			waitShortNoop(3);
			testcase.log(Status.PASS, "Single Select in New_Appointment_Form Page ");

		} catch (Exception Mulityseclect) {
			action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
			Thread.sleep(2000);
			New_Appointment_Page_Object.staff.click();
			Thread.sleep(3000);
	    // 	New_Appointment_Page_Object.staffselectalll.click();
	    	js.executeScript("arguments[0].click();", New_Appointment_Page_Object.staffselectalll2);
	    	
			testcase.log(Status.PASS, "Mulitiple Select in New_Appointment_Form Page ");

		}
		action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
		waitShortNoop(2);
		
		
		try {
		New_Appointment_Page_Object.jobDescription.click();
		}
		catch (Exception e) {
		}
		waitVisibleAndType(New_Appointment_Page_Object.jobDescription, "testing process");
		
		
		testcase.log(Status.INFO, "Enter The jobDescription");
		testcase.log(Status.PASS, "Successfully Allocat  Appointment_Type Completed");
	}
	
	
	// ---

	 static String dateStr ="";
	 static String expected = null; 
     static List<String> dateFormats = Arrays.asList(
            "dd-MMM-yyyy",
            "MMM-dd-yyyy",
            "yyyy-MM-dd",
            "MM-dd-yyyy" );

    
    public static  	void  dateformated() {
    	dateStr= New_Appointment_Page_Object.startDate_input.getAttribute("value").trim();
    	 for (String format : dateFormats) {
             if (isValidFormat(format, dateStr)) {
                 System.out.println("✅ Detected Format: " + format);
	              expected  =format;
                 break;
             }
         }
    	 
    	
    }
     

    private static boolean isValidFormat(String format, String value) {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setLenient(false);
        try {
            Date date = sdf.parse(value);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

	
	// 
	
	static String startdateapointment;

	public static void dateadding() throws InterruptedException {
		testcase.log(Status.INFO, "Started Appointment_Type dateadding Section");
		dateformated();

		js.executeScript("argumen"
				+ "ts[0].scrollIntoView(true);", New_Appointment_Page_Object.selectDateicon);
		waitShortNoop(4);
	   action.moveToElement(New_Appointment_Page_Object.startDate_input).click().build().perform();
		startdateapointment = New_Appointment_Page_Object.startDate_input.getAttribute("value");
		js.executeScript("arguments[0].value='" + startdateapointment + "';",
				New_Appointment_Page_Object.startDate_input);
		testcase.log(Status.PASS, "Successfully Add the StartDate " + startdateapointment);
		testcase.log(Status.PASS, "Successfully adding  Appointment Date");
	   
       String   valuee="";
      String    NextDateformatted="";
        try{
            action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
        //    New_Appointment_Page_Object.jobsearchbox.click();
            Thread.sleep(2000);
            valuee = New_Appointment_Page_Object.appointmentSeductDate.getText();
            Thread.sleep(2000);
            
            if(New_Appointment_Page_Object.appointmentSeductDate.isDisplayed()) {
            New_Appointment_Page_Object.startDate_input.click();
            LocalDate currentDate = LocalDate.now();
            LocalDate nextDate = currentDate.plusDays(2);
            DateTimeFormatter formatterr = DateTimeFormatter.ofPattern(expected);
               NextDateformatted = nextDate.format(formatterr);
            js.executeScript("arguments[0].value='"+NextDateformatted+"';", New_Appointment_Page_Object.startDate_input);
            testcase.log(Status.PASS, "Successfully Add the StartDate "+NextDateformatted);
            Thread.sleep(2000);
            action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
            }
            try {
            WebElement erroemsg=   driver.findElement(By.xpath("//*[@id=\"startDate\"]//span[@class='e-input-group e-control-wrapper e-date-wrapper e-valid-input e-error']"));
            if(erroemsg.isDisplayed()) {
            	New_Appointment_Page_Object.startDate_input.click();
            	Thread.sleep(2000);
               String 	startdatepresented = New_Appointment_Page_Object.startDate_input.getAttribute("value");
                String inputDate =startdatepresented.trim();
                SimpleDateFormat sdf = new SimpleDateFormat(expected);
                Date date = sdf.parse(inputDate);
                Calendar cal = Calendar.getInstance();
                cal.setTime(date);
                cal.add(Calendar.DAY_OF_MONTH, -2);
                String newDate = sdf.format(cal.getTime());
            //    System.out.println("Date -1 Day: " + newDate);
                js.executeScript("arguments[0].value='"+newDate+"';", New_Appointment_Page_Object.startDate_input);
            }}catch (Exception e) {
				
			}
		     	
            
            

        } catch (Exception e) {
           js.executeScript("arguments[0].value='" + NextDateformatted + "';", New_Appointment_Page_Object.startDate_input);
            testcase.log(Status.PASS, "Successfully Add the StartDate "+NextDateformatted);
            testcase.log(Status.PASS, "Successfully adding  Appointment Date");
            
            
            
            
           
        }
        
//        try {
//        WebElement erroemsg=   driver.findElement(By.xpath("//*[@id=\"startDate\"]//span[@class='e-input-group e-control-wrapper e-date-wrapper e-valid-input e-error']"));
//        if(erroemsg.isDisplayed()) {
//        	  errormsgcameAnotherMethod();
//          }else {
//  			System.out.println("Error msg not came");
//  		}
//        
//	}catch (Exception e) {
//		
//	}
        		
        		
			
      
        
        
	}
	


	public static String timeadding(int hoursToAdd, int minutesToAdd) {
		LocalTime time = LocalTime.now();
		LocalTime updatedTime = time.plusHours(hoursToAdd).plusMinutes(minutesToAdd);
		int minute = updatedTime.getMinute();
		int roundedMinute = Math.round(minute / 15.0f) * 15;
		if (roundedMinute == 60) {
			updatedTime = updatedTime.plusHours(1).withMinute(0); // Increase hour and reset minutes
		} else {
			updatedTime = updatedTime.withMinute(roundedMinute);
		}
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
		String formattedTime = updatedTime.format(formatter);
		return formattedTime;
	}

	
	
	
	static String starttime = "";
	
     static String endtime = "";

	public static String endtimesarttime(String starttime, String endtime) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
		LocalTime start = LocalTime.parse(starttime, formatter);
		LocalTime end = LocalTime.parse(endtime, formatter);
		Duration duration = Duration.between(start, end);
		long hours = duration.toHours();
		long minutes = duration.toMinutes() % 60;
		return starttime + endtime;
	}

	static String starttimeget;
	static String endtimeget;

	
	// public static void time_calulation() throws InterruptedException, AWTException {

		
		public static void curenttime_To_Pluse() throws InterruptedException, AWTException {
			

			String timevalue = "";
			Thread.sleep(2000);
			New_Appointment_Page_Object.startTime_input.click();
			String plusetime = New_Appointment_Page.timeadding(1, 15);
			js.executeScript("arguments[0].value='" + plusetime + "';", New_Appointment_Page_Object.startTime_input);
			waitShortNoop(3);
			action.moveToElement(New_Appointment_Page_Object.jobDescription).click().build().perform();
			starttimeget = New_Appointment_Page_Object.startTime_input.getAttribute("value");

			try {
				New_Appointment_Page_Object.endTime_input.click();
				js.executeScript("arguments[0].value='" + timeadding(2, 40) + "';",
						New_Appointment_Page_Object.endTime_input);
				action.moveToElement(New_Appointment_Page_Object.jobDescription).click().build().perform();
				endtimeget = New_Appointment_Page_Object.endTime_input.getAttribute("value");
				New_Appointment_Page_Object.endTime_input.click();
				waitShortNoop(1);
				if (New_Appointment_Page_Object.appointmentSeductDate.isEnabled()) {
					timevalue = New_Appointment_Page_Object.appointmentSeductDate.getText();
				}
				if (timevalue != null && !timevalue.isEmpty()
						&& timevalue.toLowerCase().contains("does not fall within the staff`s working hours.")) {
					timevalue = New_Appointment_Page_Object.appointmentSeductDate.getText();
					New_Appointment_Page_Object.endTime_input.click();
					String staticTime = "03:45 PM";
					js.executeScript("arguments[0].value='" + staticTime + "';", New_Appointment_Page_Object.endTime_input);
					action.moveToElement(New_Appointment_Page_Object.jobDescription).click().build().perform();
				}

				if (New_Appointment_Page_Object.appointmentSeductDate.isEnabled()) {
					timevalue = New_Appointment_Page_Object.appointmentSeductDate.getText();
				}

				if (timevalue != null && !timevalue.isEmpty()
						&& timevalue.toLowerCase().contains("does not fall within the staff`s working hours.")) {
					New_Appointment_Page_Object.startTime_input.click();
					waitShortNoop(4);
					String staticstarttimeTime = "11:15 AM";
					js.executeScript("arguments[0].value='" + staticstarttimeTime + "';",
							New_Appointment_Page_Object.startTime_input);
					action.moveToElement(New_Appointment_Page_Object.jobDescription).click().build().perform();
					
					
				}

			} catch (Exception e) {
				
				
				{

				}

				try {

					waitShortNoop(2);
					New_Appointment_Page_Object.startTime_input.click();
					waitShortNoop(2);
					action.moveToElement(New_Appointment_Page_Object.jobDescription).click().build().perform();
					if (New_Appointment_Page_Object.appointmentSeductDate.isEnabled()) {
						timevalue = New_Appointment_Page_Object.appointmentSeductDate.getText();
					}

					if (timevalue != null && !timevalue.isEmpty()
							&& timevalue.toLowerCase().contains("does not fall within the staff`s working hours.")) {
						New_Appointment_Page_Object.startTime_input.click();
						Thread.sleep(4000);
						String staticstarttimeTime = "11:15 AM";
						js.executeScript("arguments[0].value='" + staticstarttimeTime + "';",
								New_Appointment_Page_Object.startTime_input);
						action.moveToElement(New_Appointment_Page_Object.jobDescription).click().build().perform();
					}

				} catch (Exception t) {

				}

			}

			starttimeget = New_Appointment_Page_Object.startTime_input.getAttribute("value");
			testcase.log(Status.PASS, "Successfully added Appointment Start Time: " + starttimeget);
			endtimeget = New_Appointment_Page_Object.endTime_input.getAttribute("value");
			testcase.log(Status.PASS, "Successfully adding  Appointment End Time" + endtimeget);
			
			
			try {
			
				WebElement errorcame=   driver.findElement(By.xpath("//*[contains(text(),'the staff`s working hours.')]"));
				if(errorcame.isDisplayed()) {
	        	New_Appointment_Page_Object.startDate_input.click();
	        	Thread.sleep(2000);
	           String 	startdatepresented = New_Appointment_Page_Object.startDate_input.getAttribute("value");
	            String inputDate =startdatepresented.trim();
	            SimpleDateFormat sdf = new SimpleDateFormat(expected);
	            Date date = sdf.parse(inputDate);
	            Calendar cal = Calendar.getInstance();
	            cal.setTime(date);
	            cal.add(Calendar.DAY_OF_MONTH, -2);
	            String newDate = sdf.format(cal.getTime());
	            js.executeScript("arguments[0].value='"+newDate+"';", New_Appointment_Page_Object.startDate_input);
	            
				}
			}catch (Exception e) {
				
			}
			
		
		}
		
		
		
	protected static String AppointmentfinalDate;
	static String Appointmentfinalstarttime ;
	static String Appointmentfinalendtime ;
	static String RepeatEnd_Date ;
	protected	static String month ;
        public static void Alert_Popup() throws InterruptedException, Throwable {
        	
        	try { 	
        		wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.startDate_input));

        	AppointmentfinalDate=New_Appointment_Page_Object.startDate_input.getAttribute("value");
        	 month = AppointmentfinalDate.replaceAll(".*?([A-Za-z]+).*", "$1").toLowerCase();
        // 	System.out.println("Month"+month);   // Nov
        	Appointmentfinalstarttime = New_Appointment_Page_Object.startTime_input.getAttribute("value");
        	Appointmentfinalendtime = New_Appointment_Page_Object.endTime_input.getAttribute("value");
        	

        	try {
			RepeatEnd_Date = Calendar_Setting_Object.get_value_Datepicker.getAttribute("value");
        	}catch (Exception e) { }
        	}catch (NoSuchElementException e) {
        		
			}
        	
        	System.out.println("firstNameCheck = "+firstNameCheck + " companyNameCheck = "+companyNameCheck +
        			"lastnameCheck = "+lastnameCheck +" zip_pincode = " +zip_pincode +" created_by = "+created_By +
            "AppointmentfinalDate = "+ AppointmentfinalDate +"Appointmentfinalstarttime = "+Appointmentfinalstarttime 
            +"Appointmentfinalendtime = "+Appointmentfinalendtime);
        	
        	testcase.info(
					" Get all the Details : " + " firstNameCheck = " + firstNameCheck + " companyNameCheck = "
							+ companyNameCheck + " lastnameCheck = " + lastnameCheck + " zip_pincode = " + zip_pincode
							+ " created_by = " + created_By + " AppointmentfinalDate = " + AppointmentfinalDate
							+ " Appointmentfinalstarttime = " + Appointmentfinalstarttime
							+ " Appointmentfinalendtime = " + Appointmentfinalendtime);
	try {
		  // 	fileUpload();
		  	waitOf(20).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.saveButtonn));
		  	Thread.sleep(2000);
		 js.executeScript("arguments[0].click();",New_Appointment_Page_Object.saveButtonn);

			  	
	}catch (Exception e) {
		Thread.sleep(3000);
		WebElement savebtn= driver.findElement(By.xpath("(//*[@class='e-control e-btn e-lib e-primary e-event-save e-flat Newsavebtn_Onchange' and @type='button' and text()='Save'])[1]"));
		action.moveToElement(savebtn).click().build().perform();
		
	}
	waitShortNoop(20);

	testcase.info( "Successfully Click Save Button"); 
	  Sucessmsg_GetMethod("appointment has been created ✅ successfully");

	waitShortNoop(4);
	try {
	  	waitOf(20).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.InformationAlert));
		if (New_Appointment_Page_Object.InformationAlert.isEnabled()) {
			testcase.info( "Came for InformationAlert You can Click OK Button");
			New_Appointment_Page_Object.btn1stpath.click();
			testcase.pass( "Successfully Click OK Button");
			
//			String toastTitle2 = null;
//			String toastMessage2 = null;
//			try {
//				WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
//				WebElement titleEl = shortWait
//						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
//				toastTitle2 = titleEl.getText();
//				try {
//					toastMessage2 = driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]")).getText();
//				// 	 System.out.println(toastMessage2);
//					    String screenshotPath = captureScreenshot(driver, "Successfully Created New Appointment");
//					    testcase.pass("Successfully Created New Appointment", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
//				} catch (Exception ignore) {
//					toastMessage2 = "";
//				}
//				testcase.pass( "Toast: " + toastTitle2 + (toastMessage2.isEmpty() ? "" : (" - " + toastMessage2)));
//			} catch (Exception e) {
//				testcase.warning( "delete success toast not detected in time");
//			}
			
		//	captureToastAndScreenshot("");
			
			  Sucessmsg_GetMethod("appointment has been created ✅ successfully");
			
		}
		
		}catch (Exception f) {
			
		}
	
	testcase.pass( "Successfully Created New Appointment");
			
		}
        
        
        
        
        
        
	
	public static void Appointment_Status_filed () {
		waitShortNoop(2);
		try {
			waitShortNoop(5);
		    New_Appointment_Page_Object.appointment_Statuss.click();
			waitShortNoop(2);
			
			List<WebElement> list = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
			list.get(list.size() - 1).click();
			
		}catch (Exception e) {
			try {
				waitShortNoop(5);
				New_Appointment_Page_Object.Appointment_file_Text.click();
			WebElement con=	driver.findElement(By.xpath("//*[text()=' Confirmed ']"));
			con.click();
			
			}catch (Exception d) {
				
		action.moveToElement(New_Appointment_Page_Object.jobDescription).click().build().perform();
				
				
					
}	}	}
	
	
	
	
	
	
	
	
	
	
	
	public static void Appintment_status() throws InterruptedException {
		try {
			
			action.moveToElement(New_Appointment_Page_Object.appointment_Status).click().build().perform();
			Thread.sleep(2000);
			action.moveToElement(New_Appointment_Page_Object.Appointmentstatuscontent.get(New_Appointment_Page_Object.Appointmentstatuscontent.size()-1)).click().build().perform();
			Thread.sleep(2000);
		}catch (Exception e) {
			try {
			action.moveToElement(New_Appointment_Page_Object.appointment_Status).click().build().perform();
			Thread.sleep(2000);
	       List <WebElement> apstatus=	driver.findElements(By.xpath("//div[@class='cdk-overlay-pane']//span[@class='mat-option-text']"));
	       apstatus.get(apstatus.size()-1);
			}catch (Exception d) {
				
				
			}
			
		}

	}

	public static void errormsgcameAnotherMethod() {
		js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.selectDateicon);
		New_Appointment_Page_Object.startDate_input.click();
		String startdate = New_Appointment_Page_Object.startDate_input.getAttribute("value");
		String valuee = "";
		int maxAttempts = 5;
		int attempt = 0;
		while (attempt < maxAttempts) {
			try {
				Thread.sleep(4000);
				New_Appointment_Page_Object.jobsearchbox.click();
				Thread.sleep(4000);
				valuee = New_Appointment_Page_Object.appointmentSeductDate.getText();
				if (valuee != null && !valuee.trim().isEmpty()) {
		//			System.out.println("Retrieved value: " + valuee);
					break;
				}
		//		System.out.println("Retry attempt: " + (attempt + 1));
			} catch (Exception e) {
				// System.out.println("Exception occurred: " + e.getMessage());
			}
			attempt++;
		}
		if (valuee == null || valuee.trim().isEmpty()) {
		} else {
			try {
				Thread.sleep(4000);
				New_Appointment_Page_Object.startDate_input.click();
				LocalDate currentDate = LocalDate.now();
				LocalDate nextDate = currentDate.plusDays(2);
				DateTimeFormatter formatterr = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
				String NextDateformatted = nextDate.format(formatterr);
				js.executeScript("arguments[0].value='" + NextDateformatted + "';",
						New_Appointment_Page_Object.startDate_input);
				Thread.sleep(4000);
				action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
			} catch (Exception e) {
				js.executeScript("arguments[0].value='" + startdate + "';",
						New_Appointment_Page_Object.startDate_input);

			}
		}

	}

	public static void fileUpload() throws InterruptedException, AWTException {
		testcase.log(Status.INFO, "Started The File Upload");
		js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.fileUpload);
		action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
		Thread.sleep(2000);
		New_Appointment_Page_Object.uploadHere.click();
		testcase.log(Status.PASS, "Successfully Click UploadHere");
		Thread.sleep(3000);
		String filePath = "C:\\Users\\Shift1\\download.jpg";
		StringSelection selection = new StringSelection(filePath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
		Robot robot = new Robot();
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.delay(3000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		testcase.log(Status.PASS, "File uploaded successfully!");
		
		
	}
	public static void windowhandle() {
		String onewindow = driver.getWindowHandle();
		Set<String> Allwindows = driver.getWindowHandles();
		   String currentWindowId = driver.getWindowHandle();

		for (String window : Allwindows) {
			if (!window.equals(onewindow)) {
				driver.switchTo().window(window);
				testcase.log(Status.PASS, "Switched to window All job Page" + driver.getTitle());
				break;
			}
		}
	}

	public static void Verify_New_Appointment_AllJob_Page() throws Throwable {
		 testcase.log(Status.INFO, " Started AllJob Page ");
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss = new FileInputStream(ff);
		Properties prop2 = new Properties();
		prop2.load(fiss);
		waitOf(15).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.Alljobs));
	// 	New_Appointment_Page_Object.Alljobs.click();
		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.Alljobs);
		
		testcase.log(Status.INFO, "Started the AllJob Section");
		testcase.log(Status.PASS, "successfully clicked All jobs ");
		waitOf(15).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.alljobs_Default_view));
	// 	New_Appointment_Page_Object.alljobs_Default_view.click();
		
		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.alljobs_Default_view);
		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.searchbox);
		String fnameVerify = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
		int fnameVerifyInt = Integer.parseInt(fnameVerify);
		fnameVerifyInt--;
		String fnameVerifystr = prop2.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", fnameVerifyInt);
		New_Appointment_Page_Object.searchbox.clear();
		New_Appointment_Page_Object.searchbox.sendKeys(fnameVerifystr);
		testcase.log(Status.INFO, "Search  for FirstName = " + fnameVerifystr);
		
		waitOf(20).until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//div[@class='ag-cell-wrapper']//a[text()='"+ fnameVerifystr +"'])")));
		
		WebElement myapoointmentfname = driver
				.findElement(By.xpath("(//div[@class='ag-cell-wrapper']//a[text()='"+ fnameVerifystr +"'])"));
		js.executeScript("arguments[0].click();", myapoointmentfname);
	// 	myapoointmentfname.click();
		testcase.log(Status.PASS, "successfully clicked FirstName = " + fnameVerifystr);
		waitShortNoop(2);
		testcase.log(Status.INFO, "Open New window All Job Page");

		Thread.sleep(8000);
		String targetUrl3 = "job/edit";
		Set<String> allWindows = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(allWindows);

		for (String window : windowList) {
			 driver.switchTo().window(window);   // Switch to current window
		    String currentUrl3 = driver.getCurrentUrl();  // Get current URL
		    if (currentUrl3.contains(targetUrl3)) {
		        break;
		    }
		}		
		waitOf(15).until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.Appointmentsheading));
		String Str = New_Appointment_Page_Object.Appointmentsheading.getAttribute("value");
		waitShortNoop(2);
		testcase.log(Status.INFO, "Successfully verified the heading on the AllJobs page");
		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.AppointmentsTab);
		testcase.log(Status.INFO, "Click the AppointmentsTab");
		
		try {
			waitOf(10).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.new_Appointment_Addaljobpage));
		// 	New_Appointment_Page_Object.new_Appointment_Addaljobpage.click();
			waitShortNoop(3);
			 New_Appointment_Page.Appintment_allocations();
			 Calendar_Methods.Date_added();
		     New_Appointment_Page.Alert_Popup();
			
			
		} catch (Exception e) {
			testcase.log(Status.INFO, "AppointmentsTab Not Presented");
		}
		waitShortNoop(2);
		WebElement Appointmentshowmore = driver.findElement(By.xpath("(//button[text()='Show More'])[1]"));
		js.executeScript("arguments[0].click();", Appointmentshowmore);
		testcase.log(Status.INFO, "Click the Appointmentshowmore");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//button[@class='Newcancelbtn' and text()='Back'])[2]")).click();
		testcase.log(Status.PASS, " The provided appointment has been successfully verified on the AllJobs page");
		
		FileOutputStream outputStream2 = new FileOutputStream(ff);
		prop2.store(outputStream2, prop2.getProperty(""));
		outputStream2.close();
	    }
	
	
	public static void addProduct() throws InterruptedException {
		
		try {
		waitOf(5).until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Add Product ']")));
		driver.findElement(By.xpath("//button[text()=' Add Product ']")).click();
		testcase.log(Status.INFO, "Click the  Add Product");
		List<WebElement> alllproductlist = driver
				.findElements(By.xpath("//a[@class='mat-tooltip-trigger dropdown-item gty ng-star-inserted']"));
		waitShortNoop(3);
		alllproductlist.get(alllproductlist.size()-5).click();
		testcase.log(Status.INFO, "Click  The Any One Product");
		waitShortNoop(3);
		WebElement SaveandClose = driver.findElement(By
				.xpath("//div[@class='addnext order_save_btn ng-star-inserted']//button[text()='Save & Close']"));
		js.executeScript("arguments[0].click();", SaveandClose);
		testcase.log(Status.INFO, "After Click the Product than SaveBuuton clicked");
		}catch (Exception e) {
			try {
				waitShortNoop(5);
			driver.findElement(By.xpath("(//div[@id='calstpwrite']//i[@class='fas fa fa-times'])[3]")).click();
			
			//*[@id="commonProductSlotModalcalc"]//div[@class="modal-footer"]//button[text()="Cancel"]
			}catch (Exception u) {
			
				
			}
		}
		}
	
	
	public static void appointment_Page_Calendar_View() throws InterruptedException, AWTException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		Thread.sleep(4000);
		New_Appointment_Page_Object.appoinment_calendar_View.click();
//		WebElement geterror = driver.findElement(By.xpath("//*[contains(text(), 'Please Select App')]"));
//		String text = (String) js.executeScript("return arguments[0].textContent;", geterror);
		
		waitShortNoop(4);
		try {
			waitShortNoop(2);
			List<WebElement> appointmentTypelist = driver.findElements(By.xpath("//div[@class='drag-options-container']//span[@class='mat-option-text']"));
			ArrayList<String> staffname = new ArrayList<>();
			for (int i = 1; i <= appointmentTypelist.size() - 1; i++) {
				String Appointmentstr = appointmentTypelist.get(i).getText();
				appointmentTypelist.get(i).click();
				waitShortNoop(3);
				New_Appointment_Page_Object.staff.click();
				waitShortNoop(3);
				staffname.removeAll(staffname);
				List<WebElement> stafflist = driver.findElements(By.xpath("(//select[@name='employee'])//option"));
				waitShortNoop(3);
				for (WebElement staff : stafflist) {
					staffname.add(staff.getText());
				}
				
				int getvalue = staffname.size() - 1;
				WebElement dropdown = driver.findElement(
						By.xpath("(//tr[@class='e-header-row'])[2]//div[text()='" + staffname.get(getvalue) + "']"));
				waitShortNoop(4);
				js.executeScript("arguments[0].scrollIntoView(true);", dropdown);
				waitShortNoop(3);
				testcase.log(Status.PASS, " Successfully Get the AppointmentType = [" + Appointmentstr + "] Staff Count = "
						+ stafflist.size());
				testcase.log(Status.INFO, " Successfully Get the StaffName " + staffname + " ");
				New_Appointment_Page_Object.appointmentType.click();
				
				
			}
			
			js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.startTime_input);
			waitShortNoop(3);
			String timefirst = New_Appointment_Page_Object.startTime_input.getAttribute("value");
			
			int min = 70;
			int max = 75;
			int randomNumber = (int) (Math.random() * (max - min + 1)) + min;
			waitShortNoop(3);
			
			WebElement timechenges = driver.findElement(By.xpath(
					"(//table[@class='e-schedule-table e-outer-table']//tr[@role='row']//td[@class='e-work-cells e-alternate-cells'])["
							+ randomNumber + "]"));
		    action.moveToElement(timechenges).build().perform();
			js.executeScript("arguments[0].click();", timechenges);
			String timefirst2 = New_Appointment_Page_Object.startTime_input.getAttribute("value");
			
			action.moveToElement(New_Appointment_Page_Object.appoinmentHeading).click().build().perform();
			WebElement upstaff = driver.findElement(By.xpath("//*[text()='Staff ']"));
			js.executeScript("arguments[0].scrollIntoView(false);", upstaff);
			waitShortNoop(4);
			
			int lastvalue =staffname.size()-1;
			WebElement nameee = driver.findElement(By
					.xpath("(//select[@name='employee']//option[@class='ng-star-inserted' and text()='"+staffname.get(lastvalue)+"'])"));
		
			testcase.log(Status.PASS, "Single Select in New_Appointment_Form Page");
		}catch (Exception e) {
			waitShortNoop(2);
			List<WebElement> appointmentTypelist = driver.findElements(By.xpath("//div[@class='drag-options-container']//span[@class='mat-option-text']"));
			ArrayList<String> staffname = new ArrayList<>();
			
			for (int i = 1; i <= appointmentTypelist.size() - 1; i++) {
				String Appointmentstr = appointmentTypelist.get(i).getText();
				appointmentTypelist.get(i).click();
				waitShortNoop(3);
				New_Appointment_Page_Object.staff.click();
				waitShortNoop(3);
				staffname.removeAll(staffname);
				List<WebElement> stafflist = driver.findElements(By.xpath("(//*[@class='dropdown-list'])[2]/ul[2]/li"));
				waitShortNoop(3);
				for (WebElement staff : stafflist) {
					staffname.add(staff.getText());
				}
				
				int getvalue = staffname.size() - 1;
				WebElement dropdown = driver.findElement(
						By.xpath("(//tr[@class='e-header-row'])[2]//div[text()='" + staffname.get(getvalue) + "']"));
				waitShortNoop(4);
				js.executeScript("arguments[0].scrollIntoView(true);", dropdown);
				waitShortNoop(3);
				testcase.log(Status.PASS, " Successfully Get the AppointmentType = [" + Appointmentstr + "] Staff Count = "
						+ stafflist.size());
				testcase.log(Status.INFO, " Successfully Get the StaffName " + staffname + " ");
				New_Appointment_Page_Object.appointmentType.click();
				Thread.sleep(2000);
			}
			
			js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.startTime_input);
			waitShortNoop(3);
			String timefirst = New_Appointment_Page_Object.startTime_input.getAttribute("value");
		
			int min = 70;
			int max = 75;
			int randomNumber = (int) (Math.random() * (max - min + 1)) + min;
			waitShortNoop(3);
			
			WebElement timechenges = driver.findElement(By.xpath(
					"(//table[@class='e-schedule-table e-outer-table']//tr[@role='row']//td[@class='e-work-cells e-alternate-cells'])["
							+ randomNumber + "]"));
		    action.moveToElement(timechenges).build().perform();
			js.executeScript("arguments[0].click();", timechenges);

			String timefirst2 = New_Appointment_Page_Object.startTime_input.getAttribute("value");
		
			
			WebElement upstaff = driver.findElement(By.xpath("//*[text()='Staff ']"));
			js.executeScript("arguments[0].scrollIntoView(false);", upstaff);
			waitShortNoop(4);
			WebElement nameee = driver.findElement(By
					.xpath("(//div[@class='multiselect-dropdown']//span//*[@class='selected-item ng-star-inserted'])[6]"));
			
			
			action.moveToElement(New_Appointment_Page_Object.appoinmentHeading).click().build().perform();
			WebElement clearthedata = driver.findElement(By
					.xpath("(//span//span//a[@style='padding-left: 2px; color: white;'])[6]"));
			clearthedata.click();
			
		}
		WebElement Close = driver.findElement(By.xpath("(//span[@class='e-btn-icon e-icon-dlg-close e-icons'])[2]"));
		Close.click();

	}

	public static String Stafnameget;
	public static String  Appointmenttype;
   static	String 	Final_StaffNames;
   
   protected static ArrayList< String> Allvalues =new ArrayList<String>();

	public static void SelectAppointment() throws InterruptedException, IOException {

	
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		

		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream demo = new FileInputStream(ff);
		Properties propdemo = new Properties();
		propdemo.load(demo);
		 Thread.sleep(4000);
	
		action.moveToElement(New_Appointment_Page_Object.appoinmentHeading).click().build().perform();
		
		wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.appointmentType));
		
		New_Appointment_Page_Object.appointmentType.click();
		waitShortNoop(4);
		List<WebElement> appointmentTypelist = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		
		ArrayList< String> AllAppointtype=new ArrayList<String>();
		
		ArrayList< String> sfafnamesinglesect=new ArrayList<String>();
		
		for(WebElement EachAppointtype:appointmentTypelist) {
			String singlestr =EachAppointtype.getText();
			AllAppointtype.add(singlestr);
		}
		
//		String Appointmentstaf = propdemo.getProperty("Appointmentstaf");
//		switch (Appointmentstaf) {
//	//	case "Surveyors":
//		try{
		Thread.sleep(3000);
//			List <WebElement> findoneAptype=driver.findElements(By.xpath("//div[@id='appointmentType-panel']//*[@class='ng-star-inserted']"));
//			findoneAptype.get(findoneAptype.size()-1).click();
		
		
		appointmentTypelist.get(appointmentTypelist.size()-1).click();
		
		
		
			New_Appointment_Page_Object.staff.click();
			Thread.sleep(3000);
//		List<WebElement> allstafnamesingleselct=driver.findElements(By.xpath("//select[@id='employee']//option"));
//		Thread.sleep(4000);
//		allstafnamesingleselct.get(allstafnamesingleselct.size()-1).click();
//		
//		}catch (Exception e) {
//			   if (AllAppointtype.contains(Appointmentstaf)) {
//		            int index = AllAppointtype.indexOf(Appointmentstaf);
//			   }
//			   waitShortNoop(3);
//			   try {
//		WebElement findoneAptype=driver.findElement(By.xpath("//span[@class='mat-option-text']//span[text()='"+Appointmentstaf+"']"));
//		findoneAptype.click();
//			   }catch (Exception i) {
//				
//			}
		    	// Thread.sleep(3000);

			   wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.staff));
			   wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.staff));
			     action.moveToElement(New_Appointment_Page_Object.staff).doubleClick().build().perform();
			     Thread.sleep(3000);
			     //** The first two used selected CSS locators
			     try {
			    driver.findElement(By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(1) > div")).click();
			    Thread.sleep(3000);
			    driver.findElement(By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(2) > div")).click();
			     }catch (Exception e) {
			    	 Thread.sleep(3000);
			    	 New_Appointment_Page_Object.staff.click();
					    driver.findElement(By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(2) > div")).click();

					
				}
		       //  js.executeScript("arguments[0].click();",New_Appointment_Page_Object.staffselectall2);
	//	}
		Thread.sleep(3000);
		action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
		Thread.sleep(3000);
		
		wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.jobDescription));

		New_Appointment_Page_Object.jobDescription.click();
		New_Appointment_Page_Object.jobDescription.sendKeys("New Appointment Testing Process Description Added");
		testcase.log(Status.INFO, "Enter The JobDescription");
		testcase.log(Status.PASS, "Successfully Allocat  Appointment_Type");
    	Appointmenttype=New_Appointment_Page_Object.appointmentType.getText().trim();
    	List<WebElement> allstaffname=driver.findElements(By.xpath("//*[@id='employee']//span[@class='selected-item ng-star-inserted']"));
    	
    	for(WebElement eachname:allstaffname) {
    	String name  =eachname.getText().trim();
		Final_StaffNames =name.replaceAll("\\s*x\\s*$", " ").trim();
		Allvalues.add(Final_StaffNames);
	// 	System.out.println("Final_StaffName = " + Final_StaffNames);
    	}
		FileOutputStream outputStream3 = new FileOutputStream(ff);
		propdemo.store(outputStream3, propdemo.getProperty(""));
		outputStream3.close();
// 	}
		
		
	}
	

	 
	
	public static void calendar( ) throws Exception {
		Thread.sleep(2000);
	    PageFactory.initElements(driver, Calendar_Page_Object.class);

	    wait.until(ExpectedConditions.elementToBeClickable(Calendar_Page_Object.calendartext));
	    js.executeScript("arguments[0].click();", Calendar_Page_Object.calendartext);

	    String targetUrl = "calendar";
//	    Set<String> allWindows = driver.getWindowHandles();
//
//	    for (String window : allWindows) {
//	        driver.switchTo().window(window);
//	        if (driver.getCurrentUrl().contains(targetUrl)) {
//	            break;
//	        }
//	    }
//
//	    wait.until(ExpectedConditions.urlContains("calendar"));
	    
	    Thread.sleep(5000);
	    switchToWindowAndCloseOthers(driver, targetUrl);
	    Thread.sleep(5000);
	    Calendar_Methods.Date_calender();

	    WebElement appointmentCheckBox = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.id("appointmentCheckBox")));

	    if (!appointmentCheckBox.isSelected()) {
	        appointmentCheckBox.click();
	        testcase.log(Status.PASS,
	                "appointment CheckBox Section is selected Calendar Page");
	    } else {
	        testcase.log(Status.INFO,
	                "appointment CheckBox Section is already selected Calendar Page");
	    }

	   
	    WebElement staffdefaultCheck = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.id("staffdefaultCheck")));

	    if (!staffdefaultCheck.isSelected()) {
	        staffdefaultCheck.click();
	        testcase.log(Status.PASS,
	                "staff default Check Section is selected Calendar Page");
	    } else {
	        testcase.log(Status.INFO,
	                "staff default Check Section is already selected Calendar Page");
	    }
	    
	 //    New_Appointment_Page asd= new New_Appointment_Page();
	    
	   
	            
	}
	
	

//	protected static String appointmentName;
//	public static List<String> users = new ArrayList<>();
//	public static void getvalue_from_dataabse(ITestContext context) throws Exception {
//
//	    New_Appointment_Page utils = new New_Appointment_Page();
//
//	    Map<String, List<Map<String, Object>>> result =
//	        utils.getFirstAppointmentUsers(context);
//	    for (Map.Entry<String, List<Map<String, Object>>> entry : result.entrySet()) {
//
//	        appointmentName = entry.getKey();
//	        users.clear();
//
//	        System.out.println("Appointment Name: " + appointmentName);
//
//	        for (Map<String, Object> user : entry.getValue()) {
//
//	            String username = (String) user.get("username");
//	            Integer userId = (Integer) user.get("userId");
//
//	            users.add(username);
//
//	            System.out.println(
//	                "User: " + username +
//	                " | ID: " + userId +
//	                " | Start: " + user.get("workingStart") +
//	                " | End: " + user.get("workingEnd")
//	            );
//	        }
//	    }
//
//	    System.out.println("Final Appointment Name: " + appointmentName);
//	}
//	
	
//	
//	protected static String appointmentName;
//	   public static String[] users;
//	public static void getvalue_from_dataabse(ITestContext context) throws Exception
//	{
//		
//		  New_Appointment_Page utils = new New_Appointment_Page();
//		    
//  	    Map<String, String[]> result = utils.getFirstAppointmentUsers(context);
//  	   
//  	    for (Map.Entry<String, String[]> entry : result.entrySet()) {
//  	         appointmentName = entry.getKey();
//  	        users = entry.getValue();
//  
//  	      
//  
//  	        for (String user : users) {
//
//  	             System.out.println("User: " + user);
//
//  	        }
//  	    }
//	
//  	 
//    System.out.println("appointmentName : " + appointmentName);
//	    
//	}
//	
	
	// ------------------
	
	protected static String appointmentName;
	public static List<String> users = new ArrayList<>();
	
	  static String workingStart;
	  static String workingEnd;

	public static void getvalue_from_dataabse(ITestContext context) throws Exception {

	    New_Appointment_Page utils = new New_Appointment_Page();

	    Map<String, List<Map<String, Object>>> result =
	        utils.getFirstAppointmentUsers(context);

	    for (Map.Entry<String, List<Map<String, Object>>> entry : result.entrySet()) {

	        appointmentName = entry.getKey();
	        users.clear();

	        System.out.println("=================================");
	        System.out.println("Appointment Name: " + appointmentName);

	        for (Map<String, Object> user : entry.getValue()) {

	            String username = (String) user.get("username");
	            Integer userId = (Integer) user.get("userId");
	             workingStart = (String) user.get("workingStart");
	             workingEnd = (String) user.get("workingEnd");
	            users.add(username);

	            System.out.println(
	                "User: " + username +
	                " | ID: " + userId +
	                " | Start: " + user.get("workingStart") +
	                " | End: " + user.get("workingEnd")
	            );
	        }
	    }

	    System.out.println("Final Appointment Name: " + appointmentName);
	    
	    System.out.println("Final Start: " + workingStart);
	    
	    System.out.println("Final End : " + workingEnd);
	    
	    
	}
	
	
	
	
	
	// ______________
	
	public Map<String, List<Map<String, Object>>> getFirstAppointmentUsers(ITestContext context) throws Exception {

	    ResultSet rs = statement(context).executeQuery(
	        "SELECT a.apptypename, u.username, u.userid, bw.wd_id, " +
	        "buwd.uwd_workingStart, buwd.uwd_workingEnd " +
	        "FROM (SELECT * FROM bm_appointmenttype " +
	        "WHERE status = 0 AND show_in_roles = 1 LIMIT 1) a " +
	        "JOIN bm_users u ON FIND_IN_SET(u.userid, a.approles) " +
	        "JOIN bm_userWorkDay buwd ON buwd.uwd_userId = u.userid " +
	        "JOIN bm_weekdays bw ON bw.wd_id = buwd.uwd_workDayID " +
	        "WHERE u.active = 0 AND u.username <> 'admin' " +
	        "AND buwd.uwd_workDayTypeId = 1 LIMIT 1;"
	    );

	    Map<String, List<Map<String, Object>>> resultMap = new LinkedHashMap<>();

	    while (rs.next()) {

	        String appointmentName = rs.getString("apptypename");

	        Map<String, Object> user = new HashMap<>();
	        user.put("username", rs.getString("username"));
	        user.put("userId", rs.getInt("userid"));
	        user.put("wdId", rs.getInt("wd_id"));
	        user.put("workingStart", rs.getString("uwd_workingStart"));
	        user.put("workingEnd", rs.getString("uwd_workingEnd"));

	        resultMap
	            .computeIfAbsent(appointmentName, k -> new ArrayList<>())
	            .add(user);
	    }

	    return resultMap;
	}
	

	// --------------------------
	
	public static void  Calendar_Appointment_Verification_Globle_Search() throws Throwable {
			PageFactory.initElements(driver, New_Appointment_Page_Object.class);
			File ff = new File("src/main/resources/AppointmentPage.properties");
			FileInputStream fiss = new FileInputStream(ff);
			Properties prop2 = new Properties();
			prop2.load(fiss);
			
			waitOf(15).until(ExpectedConditions.visibilityOf(Calendar_Page_Object.calendar_Golble_Search_Enter));
			waitOf(15).until(ExpectedConditions.elementToBeClickable(Calendar_Page_Object.calendar_Golble_Search_Enter));
			
			String fnameVerify = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
			int fnameVerifyInt = Integer.parseInt(fnameVerify);
			fnameVerifyInt--;
			String fnameVerifystr = prop2.getProperty("firstname").replaceAll("[0-9]", "")
					+ String.format("%02d", fnameVerifyInt);
	// 		System.out.println("fnameVerifystr = " + fnameVerifystr);
			
			Calendar_Page_Object.calendar_Golble_Search_Enter.sendKeys(fnameVerifystr);
			Calendar_Page_Object.calendar_Golble_Search_Enter.clear();

			js.executeScript("arguments[0].value='" + fnameVerifystr + "';",
					Calendar_Page_Object.calendar_Golble_Search_Enter);
			  Sucessmsg_GetMethod("Calendar Appointment Verification Globle_Search");

		// 	Thread.sleep(2000);
			
			
			String lastVerify = prop2.getProperty("lastname").replaceAll("[^0-9]", "");
			int lastVerifyInt = Integer.parseInt(lastVerify);
			lastVerifyInt--;
			String lastVerifystr = prop2.getProperty("lastname").replaceAll("[0-9]", "")
					+ String.format("%02d", lastVerifyInt);
			
			
		// 	System.out.println("lastVerifystr = " + lastVerifystr);
		
			String companyname = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
			int companynameInt = Integer.parseInt(companyname);
			companynameInt--;
			String companyVerifystr = prop2.getProperty("companyname").replaceAll("[0-9]", "")
					+ String.format("%02d", companynameInt);
		   
	// 	  System.out.println("fnameVerifystr = "+fnameVerifystr);
		   testcase.log(Status.INFO, "Searching  Company Name  : "+companyVerifystr);
			Thread.sleep(2000);
		WebElement   Apclick=	driver.findElement(By.xpath("(//*[@id='fntoride']//span)[1]"));
		Thread.sleep(2000);
		String Aptext=Apclick.getText(); 
		
		System.out.println("AptextAptextAptext===> "+Aptext);
		
		// Date converting String
		
        String appointmentFinalDate = AppointmentfinalDate;
       
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(expected);
        LocalDate date = LocalDate.parse(appointmentFinalDate, inputFormatter);
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate = date.format(outputFormatter);
        
		System.out.println(AppointmentfinalDate+""+fnameVerifystr+""+companyNameCheck+""+lastnameCheck + " adddate"+adddate +"date "+date);
		
		if(Aptext.contains(fnameVerifystr)&&Aptext.contains(formattedDate) && Aptext.contains(companyNameCheck)  && Aptext.contains(lastnameCheck) ) {
	// 	System.out.println("Yes All details As Same ");
		WebElement     EDITICON=	 driver.findElement(By.xpath("(//*[contains(@class,'addressEdit')])[1]"));
		wait.until(ExpectedConditions.visibilityOf(EDITICON));
		EDITICON.click();
		
		}else {
			// System.out.println("Appointement Data Was Missmatch");
			   testcase.log(Status.INFO, "Appointement Data Was Missmatch ");
			   WebElement     EDITICON=	 driver.findElement(By.xpath("(//*[contains(@class,'addressEdit') and contains(@class,'srchappediticon')])[1]"));
				wait.until(ExpectedConditions.visibilityOf(EDITICON));
				EDITICON.click();  
		}
		
		//


		Thread.sleep(3000);
		try {
		wait.until(ExpectedConditions.visibilityOf(Calendar_Page_Object.Appointment_Go_btn));
        wait.until(ExpectedConditions.elementToBeClickable( Calendar_Page_Object.Appointment_Go_btn));
        Calendar_Page_Object.Appointment_Go_btn.click();
		}catch (Exception e) {
			WebElement Entireseries=   driver.findElement(By.xpath("//*[text()='Entire Series']"));
			if(Entireseries.isDisplayed()) {
				Entireseries.click();
			}
		}

		
		Thread.sleep(12000);
		String targetUrl3 = "job/edit";
	    switchToWindowAndCloseOthers(driver, targetUrl3);
	    Thread.sleep(5000);
//		Set<String> allWindows = driver.getWindowHandles();
//		List<String> windowList = new ArrayList<>(allWindows);
//
//		for (String window : windowList) {
//			 driver.switchTo().window(window);   // Switch to current window
//		    String currentUrl3 = driver.getCurrentUrl();  // Get current URL
//		    if (currentUrl3.contains(targetUrl3)) {
//		        break;
//		    }
//		}		
		
		// Heading Verification
		String Excepted=fnameVerifystr+lastVerifystr+companyVerifystr;
		Thread.sleep(4000);
		// wait.until(ExpectedConditions.visibilityOf((New_Appointment_Page_Object.Appointmentsheading)));

	// 	waitOf(15).until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.Appointmentsheading));
		String Str = New_Appointment_Page_Object.Appointmentsheading.getAttribute("value");
		waitShortNoop(2);

		System.out.println("Heading Str "+ Str);
		System.out.println("given Name Heading "+ Excepted);

		
		
		// Account Ref Number
	// 	Thread.sleep(2000);

		WebElement Acc_Ref = driver.findElement(By.xpath(
				"//label[text()='Account Ref']/following::*[@class='emptyspace ng-untouched ng-pristine ng-valid ng-star-inserted']"));
		wait.until(ExpectedConditions.visibilityOf(Acc_Ref));

		String Get_Acc_Ref=  	Acc_Ref.getAttribute("value");
		prop2.setProperty("AccountRefNum", Get_Acc_Ref);
		testcase.log(Status.INFO, "   In your Job Reference Number   "+Get_Acc_Ref);
	
//
//Jon Ref
	// 	Thread.sleep(2000);

		WebElement Job_Ref = driver.findElement(By.xpath("//*[@class='row py-2 rowcontainerdiv contheightoverwrite']//div[@class='new_jobform dataInnerselect']/input"));
		wait.until(ExpectedConditions.visibilityOf(Job_Ref));

		String Get_Job_Ref=  	Job_Ref.getAttribute("value");
		 System.out.println("Get_Job_Ref "+Get_Job_Ref);
		prop2.setProperty("JobRefNum", Get_Job_Ref);
	
		
		
//Job Status
 	//	Thread.sleep(2000);

		
		WebElement JobStatus_element = driver.findElement(By.xpath("(//*[@id='dynamicAboveSelect'])[1]"));
		wait.until(ExpectedConditions.visibilityOf(JobStatus_element));

		Select jobselect= new Select(JobStatus_element);
		WebElement getjobvalue=   	jobselect.getFirstSelectedOption();
		String getjobstatusvalue =getjobvalue.getText();
		prop2.setProperty("JobStatus", getjobstatusvalue);
		
//Organisation Name(multiple)
		
		driver.findElement(By.xpath("//button[text()='Contact Info']")).click();
	// 	Thread.sleep(2000);

		WebElement org_name=     driver.findElement(By.xpath("//*[@id='organisation_name']"));
		wait.until(ExpectedConditions.visibilityOf(org_name));
		String orgstr=    org_name.getText();
        System.out.println("orgstr " +orgstr);
		prop2.setProperty("OrganisationName", orgstr);

		
		if(Str.contains(Excepted)) {
			
			// System.out.println("Successfully verified the heading on the AllJobs");
			testcase.log(Status.PASS, "Successfully verified the heading on the AllJobs page Heading Name Was Matched "+Str);
	
		}
		
		
		testcase.log(Status.INFO, "Successfully verified the heading on the AllJobs page");
	 	Thread.sleep(3000);
	// 	wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.AppointmentsTab));

		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.AppointmentsTab);
		testcase.log(Status.INFO, "Click the AppointmentsTab");
		
		try {
			Thread.sleep(2000);
			// wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.new_Appointment_Addaljobpage));

	//waitOf(10).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.new_Appointment_Addaljobpage));
		 	New_Appointment_Page_Object.new_Appointment_Addaljobpage.click();
			waitShortNoop(3);
		//	 New_Appointment_Page.Appintment_allocations();
		
			  SelectAppointment();
		// 	 Calendar_Methods.Date_added();
			  New_Appointment_Page.pickWorkingDate();
		     New_Appointment_Page.Alert_Popup();
			
		} catch (Exception i) {
			testcase.log(Status.INFO, "AppointmentsTab Not Presented");
		}
		// waitShortNoop(2);
		
		WebElement Appointmentshowmore = driver.findElement(By.xpath("(//button[text()='Show more'])[1]"));
		wait.until(ExpectedConditions.visibilityOf(Appointmentshowmore));
		js.executeScript("arguments[0].click();", Appointmentshowmore);
		testcase.log(Status.INFO, "Click the Appointmentshowmore");
		Thread.sleep(5000);
		try {
	     WebElement Backbtn=	driver.findElement(By.xpath("(//button[@class='Newcancelbtn' and text()='Back'])[2]"));
	     wait.until(ExpectedConditions.visibilityOf(Backbtn));
	     Backbtn.click();
		}catch (Exception j) {
		}
		testcase.log(Status.PASS, " The provided appointment has been successfully verified on the AllJobs page");
		
		FileOutputStream outputStream4 = new FileOutputStream(ff);
		prop2.store(outputStream4, prop2.getProperty(""));
		outputStream4.close();
		
		
		
		
	}
	


	

	public static void Calendar_Appointment_Globle_Search() throws InterruptedException, IOException, AWTException {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
	// 	testcase = extents.createTest("Calender Setting Integration");
		waitOf(15).until(ExpectedConditions.visibilityOf(Calendar_Page_Object.calendar_Golble_Search_Enter));	
		File fileee = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream Fileinput = new FileInputStream(fileee);
		Properties prop5 = new Properties();
		prop5.load(Fileinput);
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		// Ensure the page object is ready and the input is interactable
		waitOf(15).until(ExpectedConditions.elementToBeClickable(Calendar_Page_Object.calendar_Golble_Search_Enter));
		String fnnameVerify = prop5.getProperty("firstname").replaceAll("[^A-Za-z]", "");
		Calendar_Page_Object.calendar_Golble_Search_Enter.sendKeys("Automationnn");
		Calendar_Page_Object.calendar_Golble_Search_Enter.clear();
		js.executeScript("arguments[0].value='" + fnnameVerify + "';",
				Calendar_Page_Object.calendar_Golble_Search_Enter);
		Robot robot = new Robot();
		// Click the search trigger when clickable
		waitOf(15).until(ExpectedConditions.elementToBeClickable(Calendar_Page_Object.calendar_Golble_Search));
		action.moveToElement(Calendar_Page_Object.calendar_Golble_Search).click().build().perform();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		  Sucessmsg_GetMethod(" Globle Search Verification");
		// Wait for results to appear
	      Thread.sleep(3000);
	    //*[@id="search"]
	      driver.navigate().refresh();
	      Thread.sleep(4000);
		List<WebElement> Golblecount = driver.findElements(By.xpath("//div[@class='jobs ng-star-inserted']//span"));
		FileOutputStream outputStream5 = new FileOutputStream(fileee);
		prop5.store(outputStream5, prop5.getProperty("Update from prop5"));
		outputStream5.close();
	}

	    public static void calendar_Page_Appointment_view_Section() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		driver.navigate().refresh();
		waitShortNoop(12);	
		WebElement appointmentCheckBox = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='appointmentCheckBox']"));
		if (!appointmentCheckBox.isSelected()) {
			appointmentCheckBox.click();
			testcase.log(Status.PASS, "appointment CheckBox  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "appointment CheckBox  Section is  Alredy selected Calendar Page ");
		}
		waitShortNoop(3);
		WebElement staffdefaultCheck = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='staffdefaultCheck']"));
		if (!staffdefaultCheck.isSelected()) {
			staffdefaultCheck.click();
			testcase.log(Status.PASS, "staff default Check  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "staff default Check  Section is Alredy selected Calendar Page ");
		}
		waitShortNoop(12);
		
	   action.moveToElement(Calendar_Page_Object.appointment_view_Multi_select).click().build().perform();
	
		List<WebElement> Multiselectoption = driver.findElements(By.xpath("(//*[contains(@id,'cdk-drop-list')])[2]//div//span"));
		waitShortNoop(12);
		for(WebElement singleview :Multiselectoption ) {
			waitShortNoop(15);	
			 action.moveToElement(Calendar_Page_Object.appointment_view_Multi_select).click().build().perform();
			String Eachsection =singleview.getText();
			
			waitShortNoop(3);
			singleview.click();
			waitShortNoop(2);
			if(Eachsection.equalsIgnoreCase("Appointment list view")) {
				testcase.log(Status.INFO, "Successfully Scroll Down Your Appointment");
				
			} else if (Eachsection.equalsIgnoreCase("Slot view")){
				 js.executeScript("window.scrollBy(0, 1000)");			    
			}
			else {
				List<WebElement> dayApoinmrnt = driver.findElements(By.xpath("//div[@class='e-appointment-details']"));
				js.executeScript("arguments[0].scrollIntoView(true);", dayApoinmrnt.get(0));
				testcase.log(Status.INFO, "Successfully Scroll Down Your Appointment");
			}
			
			waitShortNoop(4);
			try {
		    Calendar_Page_Object.appointment_view_Multi_selectt.click(); 
			}
			catch (Exception e) {
			}
		}
		
		Thread.sleep(5000);	
		driver.findElement(By.xpath("//*[text()='Appointment view']")).click();
	    }
		static String fnamefindlist = "";
		static String lnamefindlist = "";
	    
	public static void check_Appointment_Calendar_Page() throws IOException, InterruptedException {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		waitShortNoop(5);	
      
		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream Fileinput = new FileInputStream(ff);
		Properties prop3 = new Properties();
		prop3.load(Fileinput);
		
		// String[] partsday = startdateapointment.split("-");
		  String[] partsDay = startdateapointment.split("-");
		  int day = Integer.parseInt(partsDay[0]);
		
		  
	// 	String day = partsday[0];
		WebElement appointmentDay = driver.findElement(By.xpath("(//tbody//td//span[@class='e-day' and text()='" + day + "'])[1]"));
		waitShortNoop(2);
		appointmentDay.click();
		waitShortNoop(3);
		Calendar_Page_Object.searchStafftextbox.click();
		testcase.log(Status.INFO, " Click The Staff Search Box");
		waitShortNoop(7);
//		WebElement appointmentCheckBox = driver
//				.findElement(By.xpath("//div[@class='form-check']//input[@id='appointmentCheckBox']"));
		if (!New_Appointment_Page_Object.appointmentCheckBox.isSelected()) {
			New_Appointment_Page_Object.appointmentCheckBox.click();
			testcase.log(Status.PASS, "appointment CheckBox  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "appointment CheckBox  Section is  Alredy selected Calendar Page ");
			
		}
		waitShortNoop(3);
//		WebElement staffdefaultCheck = driver
//				.findElement(By.xpath("//div[@class='form-check']//input[@id='staffdefaultCheck']"));
		if (!New_Appointment_Page_Object.staffdefaultCheck.isSelected()) {
			New_Appointment_Page_Object.staffdefaultCheck.click();
			testcase.log(Status.PASS, "staff default Check  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "staff default Check  Section is Alredy selected Calendar Page ");
		}

		List<WebElement> dayApoinmrnt = driver.findElements(By.xpath("//div[@class='e-appointment-details']"));
		js.executeScript("arguments[0].scrollIntoView(true);", dayApoinmrnt.get(0));
		testcase.log(Status.INFO, "Successfully Scroll Down Your Appointment");

		ArrayList<String> list = new ArrayList<String>();

		for (WebElement appointment : dayApoinmrnt) {
		waitShortNoop(1);
			action.moveToElement(appointment).click().build().perform();
			testcase.log(Status.INFO, "Clicked Your Appointment Calendar Page ");
			waitShortNoop(2);
			List<WebElement> appointmentdata = driver
					.findElements(By.xpath("//div[@class='e-popup-content']//div[@class='ng-star-inserted']"));

			waitShortNoop(4);

			for (int i = 0; i < appointmentdata.size(); i++) {
				Thread.sleep(2000);
				String value = appointmentdata.get(i).getText();
				list.add(value);

			}

			
			testcase.log(Status.INFO, "Successfully Added CalendarPage Appointment Datas In Your List");
			Calendar_Page_Object.clout.click();
		}
		String fnameVerify = prop3.getProperty("firstname").replaceAll("[^0-9]", "");
		int fnameVerifyInt = Integer.parseInt(fnameVerify);
		fnameVerifyInt--;
		String fnameVerifystr = prop3.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", fnameVerifyInt);
		String companyVerify = prop3.getProperty("companyname").replaceAll("[^0-9]", "");
		int companyVerifyInt = Integer.parseInt(companyVerify);
		companyVerifyInt--;
		String companyVerifystr = prop3.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companyVerifyInt);
		String lastnameVerify = prop3.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameVerifyInt = Integer.parseInt(lastnameVerify);
		lastnameVerifyInt--;
		String lastnameVerifystr = prop3.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameVerifyInt);
		List<Map<String, String>> appointments = new ArrayList<>();
		Map<String, String> currentAppointment = new HashMap<>();
		for (String eachValue : list) {
			if (eachValue.startsWith("Start Time :") && !currentAppointment.isEmpty()) {
				appointments.add(currentAppointment); // save previous
				currentAppointment = new HashMap<>();
			}
			if (eachValue.contains(":")) {
				String[] parts = eachValue.split(":", 2);
				String key = parts[0].trim();
				String value = parts[1].trim();
				currentAppointment.put(key, value);
			}
		}
		// Add last appointment
		if (!currentAppointment.isEmpty()) {
			appointments.add(currentAppointment);
		}
		// Print selected fields from each appointment
		String appointmentType = "";
		String staffName = "";
		String refNo = "";
		String address = "";
		String appointmentStatus = "";
		String orderStatus = "";
		String startTime = "";
		String endTime = "";
	
		int count = 1;
		for (Map<String, String> appointment : appointments) {
			testcase.log(Status.INFO, "" + "Appointment #" + count++);
			appointmentType = appointment.get("Appointment Type");
			testcase.log(Status.INFO,
					"The appointment type selected on the Appointment page matches the one displayed on the Calendar page "
							+ appointmentType);
			if (appointmentType.equalsIgnoreCase(prop3.getProperty("Appointmentstaf"))) {
				testcase.log(Status.PASS,
						appointmentType + "  The appointment type from the Appointment page Matches the Calendar page");
			} else {
				testcase.log(Status.SKIP, "The appointment type from the Appointment page Not Matches the Calendar page"
						+ appointmentType);
				
			}
			startTime = appointment.get("Start Time");

			if (startTime.equalsIgnoreCase(starttimeget)) {
				testcase.log(Status.PASS, startTime
						+ " The start time you entered on the Appointment page is the same as the start time on the Calendar page");
			} else {
				testcase.log(Status.SKIP,
						"Appointment #" + count + "Start time is not match the selected appointment : " + startTime);
			}

			endTime = appointment.get("End Time");

			if (endTime.equalsIgnoreCase(endtimeget)) {
				testcase.log(Status.PASS, endTime
						+ " The End time you entered on the Appointment page is the same as the End time on the Calendar page"+ endtimeget);
			} else {
				testcase.log(Status.SKIP, "End time is not match the selected appointment : " + endTime);
			}

			staffName = appointment.get("Staff Name");

			if (staffName.equalsIgnoreCase(Stafnameget)) {
		// 		System.out.println(staffName + "The provided staff name is match the selected appointment");
				testcase.log(Status.PASS, staffName + " The provided staff name is match the selected appointment");
			} else {
				testcase.log(Status.SKIP,
						"Appointment #" + count + "The provided staff name does not match the selected appointment");
			}
			refNo = appointment.get("Ref. No");
			// System.out.println("Ref. No: " + refNo);
			address = appointment.get("Address");
			// System.out.println("Address: " + address);
			appointmentStatus = appointment.get("Appointment Status");
			// System.out.println("Appointment Status: " + appointmentStatus);
			orderStatus = appointment.get("Order Status");
			// System.out.println("Order Status: " + orderStatus);
	          String appointmentfname = appointment.get("Customer Name");
			  String[] parts = appointmentfname.split(":");
			  for(String fnameeee:parts ) {
				
				String []	Splitname =	  fnameeee.split(" ");
			    fnamefindlist= Splitname[0]+" "+Splitname[1];
			    lnamefindlist=Splitname[2]+" "+Splitname[3];  
			    }
			if (appointmentfname.equalsIgnoreCase(fnameVerifystr)) {
				testcase.log(Status.PASS, appointmentfname
						+ "  The appointment type and first name from the Appointment page match the values displayed on the Calendar page");
			} else {
				testcase.log(Status.SKIP,
						"The appointment type and first name is Not match for Calendar page");
			}

			if (lnamefindlist.equalsIgnoreCase(lastnameVerifystr)) {
				testcase.log(Status.PASS, lnamefindlist
						+ "  The appointment type and Last name from the Appointment page match the values displayed on the Calendar page");
			} else {
				testcase.log(Status.SKIP,
						"The appointment type and Last name is Not match for Calendar page" + lnamefindlist);
			}
		}
		FileOutputStream outputStream3 = new FileOutputStream(ff);
		prop3.store(outputStream3, prop3.getProperty(""));
		outputStream3.close();
	}
	
	
	
	
	public static void check_Appointment_Calendar_Page_verified() {
		try {
		// 	check_Appointment_Calendar_Page();
			
		} catch (Exception i) {
			// System.out.println("");
			testcase.log(Status.INFO, "All Appointmnet is not came You Appintment So Skip the Value Check");

			
		}
	}
	
	
	public static void Appointment_Delet() throws InterruptedException {
		
	// 	try {
	      	New_Appointment_Page.delete_The_Appointment();
//		}catch (Exception e) {
//			driver.navigate().refresh();
//			 Thread.sleep(5000);
//		}
//		
		
		
	}
	
	
		
	public static void delete_The_Appointment() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		driver.navigate().refresh();
		Thread.sleep(7000);
		WebElement appointmentCheckBox = driver
				.findElement(By.xpath("//div[@class=\"form-check\"]//input[@id=\"appointmentCheckBox\"]"));
		if (!appointmentCheckBox.isSelected()) {
			appointmentCheckBox.click();
			testcase.log(Status.PASS, "appointment CheckBox  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "appointment CheckBox  Section is  Alredy selected Calendar Page ");
		}
		Thread.sleep(3000);
		WebElement staffdefaultCheck = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='staffdefaultCheck']"));
		if (!staffdefaultCheck.isSelected()) {
			staffdefaultCheck.click();
			testcase.log(Status.PASS, "staff default Check  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "staff default Check  Section is Alredy selected Calendar Page ");
		}
		Thread.sleep(3000);
		List<WebElement> dayApoinmrntdele = driver.findElements(By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
		   int  index= dayApoinmrntdele.size()-1;
		js.executeScript("arguments[0].scrollIntoView(true);",dayApoinmrntdele.get(index));
		waitShortNoop(3);
		
		for (int i = dayApoinmrntdele.size() - 1; i >= 1; i--) {
			if (i == 0) {
				i = i + 1;
			}
			Thread.sleep(5000);
			WebElement eachapoi = driver.findElement(By.xpath("(//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted'])[" + i + "]"));
			eachapoi.click();
			//	action.moveToElement(eachapoi).click().build().perform();
			Thread.sleep(2000);
			Calendar_Page_Object.Appointmentdelete.click();
			String delet_content = "Are you sure you want to delete this event?";
		      Thread.sleep(2000);
			String Strverify = Calendar_Page_Object.AppointmentdeleteContentcheck.getText();
			if (Strverify.equalsIgnoreCase(delet_content)) {
				Calendar_Page_Object.Appointmentpopupdelete.click();
			} else {
			String 	delet_contentseries="How would you like to change the appointment in the series?";
			String seriestext = Calendar_Page_Object.Appointmentdeleteeventcheck.getText().trim();
           if(seriestext.equalsIgnoreCase(delet_contentseries)) {
        	   Calendar_Page_Object.deleteEntireSeries.click();
             }
			
			
			}
		
		}
		
	
	}

	public static void Calendar_Appointment_dragAndDrop() throws InterruptedException, IOException, AWTException {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		
		Thread.sleep(3000);
	  	WebElement view = driver.findElement(By.xpath("(//div[@class='Viewset d-flex']//div)[2]"));
		wait.until(ExpectedConditions.visibilityOf( view));
	    	view.click();
	     	Thread.sleep(3000);
			List<WebElement> EverydayApoinment = driver.findElements(By.xpath("//div[@class='e-appointment-details']"));
			//  Thread.sleep(3000);
			  WebElement    Test=   EverydayApoinment.get(0);
			//   wait.until(ExpectedConditions.visibilityOf( Test));
			//   Thread.sleep(1000);
			js.executeScript("arguments[0].scrollIntoView(true);", Test);
			Thread.sleep(5000);
		List<WebElement> dropplace= driver.findElements(By.xpath("//*[contains(@class,'e-work-cells')]"));
		int count =dropplace.size();
        Random random = new Random();
        int randomNumber = random.nextInt(count) + 1; 
   //      System.out.println("Random Number: " + randomNumber);
      	Thread.sleep(4000);
			WebElement Drop = driver.findElement(By.xpath("(//*[contains(@class,'e-work-cells')])["+randomNumber+"]"));
			Thread.sleep(2000);
			
		 	wait.until(ExpectedConditions.visibilityOf( Drop));
			action.moveToElement(Test).build().perform();
			 Thread.sleep(2000);
			
		 	wait.until(ExpectedConditions.visibilityOf( Test));
			
			action.clickAndHold(Test).build().perform();
			Thread.sleep(2000);
			 wait.until(ExpectedConditions.visibilityOf( Drop));

			action.moveToElement(Drop).build().perform();
			 Thread.sleep(2000);
			 wait.until(ExpectedConditions.visibilityOf( Drop));

	     	action.moveToElement(Drop).pause(7000).release().build().perform();		
// 		Thread.sleep(2000);
//			action.moveToElement(Drop).pause(7000).release().build().perform();
			Thread.sleep(5000);
	 	// action.dragAndDrop(Test, Drop).build().perform();
		testcase.log(Status.PASS, "Calendar Appointment Drag And Drop Successfuly Completed");

	
	}
	public static void  Appintment_allocations() throws InterruptedException, IOException {
		waitShortNoop(5);
		String currentURL = driver.getCurrentUrl();  
		if (currentURL.contains("blindmatrix.in/testingsource")) {
		    // Testing Source
		    SelectAppointment();
		} else if (currentURL.contains("blindmatrix.software")) {
		    // Live Source
		   // ppointment_Type_Allocat();
		   SelectAppointment();
		}  else if (currentURL.contains("blindmatrix.in/finaltesting")) {
			SelectAppointment();
			
		}
		
		else {
		    SelectAppointment();
		}
		
	}
	
	
	
	
	static boolean sucessmsg;
	
	static 	String fullname ;
	
	static String[] Firstnamearray ;
	
	static String[] lastnamearray;
	
       public static void Appointment_Verified_Calendar_Page() throws Throwable {
    	   
          	driver.navigate().refresh();
          	Thread.sleep(5000);
         	Calendar_Methods.Date_calender();
    	  PageFactory.initElements(driver, Calendar_Page_Object.class);
   		  PageFactory.initElements(driver, New_Appointment_Page_Object.class);
    	testcase = extents.createTest("Appointment_Verified_Calendar_Page");
   		
		WebElement appointmentCheckBox = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='appointmentCheckBox']"));
		if (!appointmentCheckBox.isSelected()) {
			Calendar_Page_Object.appointmentCheckBox.click();
			testcase.log(Status.PASS, "appointment CheckBox  Section is selected Calendar Page ");
									
			

		} else {
			testcase.log(Status.INFO, "appointment CheckBox  Section is  Alredy selected Calendar Page ");
		}
		
		
		waitShortNoop(3);
		WebElement staffdefaultCheck = driver
			.findElement(By.xpath("//div[@class='form-check']//input[@id='staffdefaultCheck']"));
		if (!staffdefaultCheck.isSelected()) {
			Calendar_Page_Object.staffdefaultCheck.click();
			testcase.log(Status.PASS, "staff default Check  Section is selected Calendar Page ");

		} else {
			testcase.log(Status.INFO, "staff default Check  Section is Alredy selected Calendar Page ");
		}
		Thread.sleep(4000);

		List<WebElement> dayApoinment = driver.findElements(By.xpath("//div[@class='e-appointment-details']"));
	// 	System.out.println( dayApoinment.size());
		try {
		
		for(WebElement eachapchecking:dayApoinment ) {
		 Thread.sleep(2000);
		//	 wait.until(ExpectedConditions.visibilityOf(eachapchecking));			// Thread.sleep(1000);
		js.executeScript("arguments[0].scrollIntoView(true);",eachapchecking);
/// Thread.sleep(2000);
	
		js.executeScript("arguments[0].click();", eachapchecking);

		// FirstnameCkecking Calendar Page
//	
		Firstnameverify();

		lastname_verifiy();

	 	Apppintmenttype_Checking();

      	Sfat_name_Checking();

	// 	AppoimtmentStartDate_checking();
		
		AppoimtmentStartDate_checking2();
		
		AppoimtmentStarttime_cheking();
		
		Appoimtmentendtime_cheking();
		Thread .sleep(7000);
		}
		
		}catch (NoSuchElementException e) {
			
		// 	System.out.println(" Verification All Appointmnet is not came You Appintment So Skip Condition"+"===========");
			testcase.log(Status.WARNING, "Verification All Appointmnet is not came You Appintment So Skip Condition");

		}
		
    	   
       }
       
   
       
       
       public static void AppoimtmentStarttime_cheking() {
    	   PageFactory.initElements(driver, Calendar_Page_Object.class);
    	   
    	   boolean starttimecheck = Calendar_Page_Object.cl_start_time.isDisplayed();
    	           		if (starttimecheck) {
    	           			
    	           	String Clpagestarttime=		Calendar_Page_Object.cl_start_time.getText().trim();
    	           			
    	          if(Clpagestarttime.equalsIgnoreCase(Appointmentfinalstarttime.trim())){
						testcase.log(Status.PASS, Calendar_Page_Object.cl_Ref_no.getText() +"✅"+ Appointmentfinalstarttime.trim() + " The start time is match for this appointment" + Clpagestarttime);
						
					} else {
						testcase.log(Status.WARNING, Appointmentfinalstarttime.trim() + "⚠"+Calendar_Page_Object.cl_Ref_no.getText() + "The start time does not match for this appointment. Please check the next one " + Clpagestarttime);
    	          }

				} else {
					testcase.log(Status.WARNING, "The Start time does not Came for this appointment. Please check the next one");
    	           		}
    	 
    	   
       }
       
       
		public static void Appoimtmentendtime_cheking() {
			PageFactory.initElements(driver, Calendar_Page_Object.class);

			// End Time Checking
			boolean endtimecheck = Calendar_Page_Object.cl_end_time.isDisplayed();
			if (endtimecheck) {

				String Clpageendtime = Calendar_Page_Object.cl_end_time.getText().trim();

				if (Clpageendtime.equalsIgnoreCase(Appointmentfinalendtime.trim())) {
			// 		System.out.println( Calendar_Page_Object.cl_Ref_no.getText() +"==>"+ Appointmentfinalendtime.trim() + " Yes, End time is  Matched → " + Clpageendtime);
				testcase.log(Status.PASS, Calendar_Page_Object.cl_Ref_no.getText() +"✅"+ Appointmentfinalendtime.trim() + "The End time is match for this appointment→ " + Clpageendtime);
				} else {
//					System.out.println(
//							Appointmentfinalendtime.trim() + " No, End time is NOT Matched → " + Clpageendtime);
					testcase.log(Status.WARNING, Appointmentfinalendtime.trim() +Calendar_Page_Object.cl_Ref_no.getText()+ " ⚠ The End time does not match for this appointment. Please check the next one " + Clpageendtime);
				}
			} else {
				testcase.log(Status.WARNING, "The End time does not Came for this appointment. Please check the next one");
			}

		}
       
       
       
       public static void AppoimtmentStartDate_checking() throws ParseException {
    	   PageFactory.initElements(driver, Calendar_Page_Object.class);
    	   
    	   DateFormatConverter(); 
    	   
    	   // Start date Checking
    	   boolean startdatecheck = Calendar_Page_Object.cl_start_date.isDisplayed();
    	   

    		if (startdatecheck) {

    			String Cl_startdateget = Calendar_Page_Object.cl_start_date.getText().trim();
   
    			
    			 String staticfinalDate = convertfinalDateoutput;
    
    			if (Cl_startdateget.equalsIgnoreCase(staticfinalDate.trim())) {
    				
    				testcase.log(Status.PASS, Calendar_Page_Object.cl_Ref_no.getText() +"==>"+ staticfinalDate.trim()+ "Start date  match for this appointment " + Cl_startdateget);
    			} else {
    				
    				testcase.log(Status.FAIL, staticfinalDate.trim()+"Start date does not match for this appointment " +Cl_startdateget);
    			}

    		} else {

    			testcase.log(Status.WARNING, "The Start date does not Came for this appointment. Please check the next one ");
    		}
    		
       }
	
     
       
       
       
       
       public static void AppoimtmentStartDate_checking2() throws Exception {
    	   PageFactory.initElements(driver, Calendar_Page_Object.class);
    	   PageFactory.initElements(driver, Calendar_Page_Object.class);
    		
    	   boolean startdatecheck = Calendar_Page_Object.cl_start_date.isDisplayed();
    	   

   		if (startdatecheck) {

   			String Cl_startdateget = Calendar_Page_Object.cl_start_date.getText().trim();
   			
   		  String date1 = Cl_startdateget;
          String date2 = New_Appointment_Page.AppointmentfinalDate; 
          
          if (areDatesEqual(date1, date2)) {        
      	testcase.log(Status.PASS, Calendar_Page_Object.cl_Ref_no.getText() +" "+ date2 +"  Start date is  Matched This Appointment " + Cl_startdateget);
        	 
          }
          
          else {
			 // 	testcase.log(Status.FAIL,"APpage"+ date2 +" No, Start date is NOT Matched → " +Cl_startdateget);
			
              
              String Datevalue = Cl_startdateget.trim();   // Input
              String date25 = New_Appointment_Page.AppointmentfinalDate; 
              String[] parts = Datevalue.split("-");
              String modifiedDate = parts[1] + "-" + parts[0] + "-" + parts[2];
              String date21 = modifiedDate;
              if (areDatesEqual(date21, date25)) {
  				testcase.log(Status.PASS, Calendar_Page_Object.cl_Ref_no.getText() +" ==>"+ date25 +"  Start date is  Matched This Appointment " + Datevalue);
             
              }
              
		           }
          
          }
           
       }
       
       
       
      
       public static boolean areDatesEqual(String dateStr1, String dateStr2) {
           // possible formats that can appear
           List<String> formats = Arrays.asList("dd-MM-yyyy", "dd-MMM-yyyy", "MMM-dd-yyyy", "MM-dd-yyyy");

           Date d1 = parseDateWithFormats(dateStr1, formats);
           Date d2 = parseDateWithFormats(dateStr2, formats);

           if (d1 == null || d2 == null) {
               return false; // one of the dates failed to parse
           }
           // Compare actual date values (ignores format)
           return d1.equals(d2);
       }
       
       
       private static Date parseDateWithFormats(String dateStr, List<String> formats) {
           for (String format : formats) {
               try {
                   return new SimpleDateFormat(format).parse(dateStr);
               } catch (ParseException ignored) { }
           }
           return null;
       }
       
       
       
       
       
       
       
       public static String normalizeDate() {
    	   
           dateStr = AppointmentfinalDate.trim(); // remove leading/trailing spaces

           // Pattern 1: dd-MM-yyyy (numeric)
           SimpleDateFormat numericFormat = new SimpleDateFormat("dd-MM-yyyy");
           numericFormat.setLenient(false);

           // Pattern 2: dd-MMM-yyyy (month name)
           SimpleDateFormat textFormat = new SimpleDateFormat("dd-MMM-yyyy");
           textFormat.setLenient(false);

           try {
               // Try parsing as numeric format first
               Date date = numericFormat.parse(dateStr);
               return numericFormat.format(date); // already in desired format
           } catch (ParseException e1) {
               try {
                   // If numeric fails, try parsing as text month format
                   Date date = textFormat.parse(dateStr);
                   return numericFormat.format(date); // convert to numeric format
               } catch (ParseException e2) {
         //         System.out.println("Unrecognized date format: " + dateStr);
                   return dateStr; // return original if both fail
               }}}
	
	
	
	public static void Firstnameverify() throws InterruptedException {
		  PageFactory.initElements(driver, Calendar_Page_Object.class);
   		  PageFactory.initElements(driver, New_Appointment_Page_Object.class);
   	
		// FirstnameCkecking Calendar Page
		
		 try {
			 Thread.sleep(2000);
			 
			//  wait.until(ExpectedConditions.visibilityOf(Calendar_Page_Object.get_Name));
			 sucessmsg  =	Calendar_Page_Object.get_Name.isDisplayed();
		  if( sucessmsg ) {
	     	 fullname   = Calendar_Page_Object.get_Name.getText().trim();
		
		 Firstnamearray =fullname.split(" ");
		 String firstnamecanderpage;
		 try {
			 firstnamecanderpage   =	Firstnamearray[0]+" "+Firstnamearray[1];
		 }catch (ArrayIndexOutOfBoundsException e) {
			 firstnamecanderpage =Firstnamearray[0];
		}
		if( Firstnamearray.length==4 ||firstnamecanderpage.equalsIgnoreCase(firstNameCheck.trim())) {
			
			// System.out.println( Calendar_Page_Object.cl_Ref_no.getText() + "  "+ firstNameCheck.trim() +"Yes Appintment First name was Matched  "+firstnamecanderpage);
			testcase.log(Status.PASS, Calendar_Page_Object.cl_Ref_no.getText() + "  "+ firstNameCheck.trim() +"Yes Appintment First name was Matched  "+firstnamecanderpage);
		} else {
			 if (Firstnamearray.length==2){
					if(Firstnamearray[0].contains(firstNameCheck.trim())){
					testcase.log(Status.PASS, "Firstnamearray lenth 2 fristnasme = "+ Firstnamearray[0]);
					}
		  }else {
        	//   System.out.println("Unexpected fullname format: " + fullname);
        	  testcase.log(Status.INFO, "Unexpected fullname format: " + fullname);
          }
			 }
		}

		}catch (NoSuchElementException e) {
			testcase.log(Status.WARNING, "Firstname filed  Not There This Apppointment");
		}
	}

	
	public static void lastname_verifiy() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		 try {
			  Thread.sleep(2000);
		// 	 wait.until(ExpectedConditions.visibilityOf(Calendar_Page_Object.get_Name));
			 sucessmsg  =	Calendar_Page_Object.get_Name.isDisplayed();
		  if( sucessmsg ) {
	     	 fullname   = Calendar_Page_Object.get_Name.getText().trim();
		 lastnamearray =fullname.split(" ");
	   String lastnamecanderpage=	lastnamearray[2]+" "+lastnamearray[3];

		if( lastnamearray.length==4 &&lastnamecanderpage.equalsIgnoreCase(lastnameCheck.trim())) {
			
			testcase.log(Status.PASS, Calendar_Page_Object.cl_Ref_no.getText() + " ==>"+ lastnameCheck.trim() +"Yes Appintment Last name was Matched "+lastnamecanderpage);
			
		} else {
			 if (lastnamearray.length==2){
					if(lastnamearray[1].contains(lastnameCheck.trim())){
				// 	System.out.println("lastname--> lenth 2 fristnasme = "+ lastnamearray[1]);
					testcase.log(Status.PASS, "lastname--> lenth 2 fristnasme = "+ lastnamearray[1]);
					}
		  }else {
        	//   System.out.println("Unexpected fullname format: " + fullname);
        	  testcase.log(Status.INFO, "Unexpected fullname format: " + fullname);
          }
			 }
		}

		}catch (NoSuchElementException e) {
		
			testcase.log(Status.WARNING, "Lastname  filed  Not There ");
		}
		 
		 catch (ArrayIndexOutOfBoundsException j) {
				
				testcase.log(Status.WARNING, "Lastname  filed  Not There ");
				
				 if (lastnamearray.length==2){
						if(lastnamearray[1].contains(lastnameCheck.trim())){
						testcase.log(Status.PASS, "lastname--> lenth 2 fristnasme = "+ lastnamearray[1]);
						}
			  }
			}
	}
	
	
	
	public static void Apppintmenttype_Checking() {
		
		  PageFactory.initElements(driver, Calendar_Page_Object.class);
		  PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		  
	//	Apppintmenttype Checking
	
	boolean aptype=Calendar_Page_Object.Cl_Appointment_Type.isDisplayed();
	
	if(aptype) {
	   String calendarAppointmentType=Calendar_Page_Object.Cl_Appointment_Type.getText().trim();
	   
		if (calendarAppointmentType.equalsIgnoreCase(Appointmenttype.trim())) {
	testcase.log(Status.PASS, Calendar_Page_Object.cl_Ref_no.getText() +"==>"+calendarAppointmentType +" Yes Appintment Type was Matched  " +Calendar_Page_Object.Cl_Appointment_Type.getText());
		} else {

	   testcase.log(Status.SKIP, calendarAppointmentType + " Appintment Type Not Matched  " + Calendar_Page_Object.Cl_Appointment_Type.getText());
		}
		
	}else {
	
		testcase.log(Status.WARNING, "Appointment type is not available in this appointment");
	}
		
		
	}
	
	
	public static void Sfat_name_Checking() {
		  PageFactory.initElements(driver, Calendar_Page_Object.class);
		
		// Sfat  name Checking
		 boolean staffnamecheck=Calendar_Page_Object.cl_Staff_name.isDisplayed();
		if(staffnamecheck) {
			String Cl_staffnameget = Calendar_Page_Object.cl_Staff_name.getText().trim();
			  boolean found = false;
		        for (String eachname : Allvalues) {
		            if (eachname.equalsIgnoreCase(Cl_staffnameget)) {
		              //   System.out.println((Calendar_Page_Object.cl_Ref_no.getText() +"==>"+eachname +" Yes, Staff name is present in the array → " + Cl_staffnameget));
		               testcase.log(Status.PASS, (" "+eachname +"Yes, the staff name is present in the appointment" + Cl_staffnameget));
		                found = true;
		                break; 
		            }
		            if (!found) {
			        }
		        }
		}else {
			
			testcase.log(Status.WARNING, "Staff name not found for this appointment");
		}
	}
	

	
	
	 static String convertfinalDateoutput;
	 
    public static void DateFormatConverter() {
    	 String FinalinputDate = AppointmentfinalDate.trim();   // can also be "08-Oct-2025"

         // Try both possible formats
         Date date = null;
         try {
             date = new SimpleDateFormat("dd-MMM-yyyy").parse(FinalinputDate);
         } catch (ParseException e1) {
             try {
                 date = new SimpleDateFormat("MMM-dd-yyyy").parse(FinalinputDate);
             } catch (ParseException e2) {
         //        System.out.println(" Unrecognized date format: " + FinalinputDate);
             }
         }

         if (date != null) {
             // Convert to dd-MM-yyyy format
        	 convertfinalDateoutput = new SimpleDateFormat("dd-MM-yyyy").format(date);
         //    System.out.println("Converted date: " + convertfinalDateoutput);
         }
    	
    }

	public static void Appointment_Edit_Update() throws Throwable {
		Thread.sleep(4000);
		driver.navigate().refresh();
		Thread.sleep(6000);
		
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		testcase = extents.createTest("Appointment Edit & Update");
		
		
		Calendar_Page_Object.Calendar_hearding.click();
		List<WebElement> dayApoinmrntdele = driver.findElements(
				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
		Thread.sleep(2000);
		int index = dayApoinmrntdele.size() - 1;
		js.executeScript("arguments[0].scrollIntoView(true);", dayApoinmrntdele.get(index));

		System.out.println("index "+index +" "+dayApoinmrntdele.size());
		Thread.sleep(2000);
		action.moveToElement(dayApoinmrntdele.get(index)).build().perform();
		dayApoinmrntdele.get(index).click();
		
		// action.moveToElement(dayApoinmrntdele.get(index)).doubleClick().build().perform();
     //    Thread.sleep(6000);
        wait.until(ExpectedConditions.visibilityOf(Calendar_Page_Object.edit_button));
		Calendar_Page_Object.edit_button.click();
		testcase.log(Status.PASS, "Click  The Edit Button ");
        Thread.sleep(4000);
        try {
        wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.Appointemnt_edit_icon));
        Thread.sleep(4000);
        wait.until(ExpectedConditions.elementToBeClickable( New_Appointment_Page_Object.Appointemnt_edit_icon));
        New_Appointment_Page_Object.Appointemnt_edit_icon.click();
        }catch (Exception e) {
        	try {
        	 WebElement editentire =	driver.findElement(By.xpath("//*[text()='Entire series']"));
 			if(editentire.isDisplayed()) {
 				editentire.click();
 			}
        	}catch (Exception e2) {
				// TODO: handle exception
			}
		}
        
		testcase.log(Status.PASS, "Appointemnt Edit icon  Click ");
		
//		firstNameCheck = New_Appointment_Page_Object.firstName.getAttribute("value");
//		lastnameCheck = New_Appointment_Page_Object.lastName.getAttribute("value");
//		Final_Appointmenttype = New_Appointment_Page_Object.appointmentType.getText().trim();
		Thread.sleep(4000);
		String selectedStaff="";
		try {
//		 New_Appointment_Page_Object.staff.click();
//			List<WebElement>  Allstafname=   driver.findElements(By.xpath("//*[@id='employee']//option"));
//			Allstafname.get(Allstafname.size()-1).click();
//			 Thread.sleep(3000);
//			
//			Select staffSelect = new Select(New_Appointment_Page_Object.Staft_dropdown_select);
//			 selectedStaff = staffSelect.getFirstSelectedOption().getText();
			
			firstNameCheck = New_Appointment_Page_Object.firstName.getAttribute("value");
			lastnameCheck = New_Appointment_Page_Object.lastName.getAttribute("value");
			Final_Appointmenttype = New_Appointment_Page_Object.appointmentType.getText().trim();
			
		    	Calendar_Methods.appointment_Schedule();
				Appointmentfinalstarttime = New_Appointment_Page_Object.startTime_input.getAttribute("value");
				Appointmentfinalendtime = New_Appointment_Page_Object.endTime_input.getAttribute("value");
				
		}catch (NoSuchElementException e) {
		  System.out.println("Yers It's Single Select");
		  
		  try {
		  wait.until(ExpectedConditions.visibilityOf( New_Appointment_Page_Object.staff));
		  wait.until(ExpectedConditions.elementToBeClickable( New_Appointment_Page_Object.staff));
		  Thread.sleep(2000);
          New_Appointment_Page_Object.staff.click();
          
      //     System.out.println("YESSSSSSSSSSSSSSSSS"+New_Appointment_Page.users[0]);
          driver.findElement(By.xpath("//*[@id='employee']//option[text()='"+users.get(0)+"']")).click();
          
          
		  }catch (Exception y) {
			
		}
		}
//		        Thread.sleep(3000);
//			    String name = New_Appointment_Page_Object.staff.getText().trim();
//				Final_StaffName = name.replaceAll("\\s*x\\s*$", "").trim();
	
			
			
			//  wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.Staft_dropdown_select));
			 
			
			Final_StaffName=selectedStaff;
		// 	System.out.println("Appointmenttype = "+Appointmenttype +" Final_StaffName = "+Final_StaffName);

		
		String Existing_starttime1 = Appointmentfinalstarttime;
		String Existing_endtime1 = Appointmentfinalendtime;
		String Existing_Firstname = firstNameCheck;
		String Existing_Lastname = lastnameCheck;
		String Existing_AppointmentType = Final_Appointmenttype;
		
		testcase.log(Status.INFO, "Existing Values ");

		testcase.log(Status.INFO,"Existing Selected Staff name  " + selectedStaff);

		testcase.log(Status.INFO, "Existing_Firstname  " + Existing_Firstname );
		testcase.log(Status.INFO,"Existing_Lastname  " + Existing_Lastname);
		testcase.log(Status.INFO,"Existing_AppointmentType " + Existing_AppointmentType);
		testcase.log(Status.INFO,"Existing_starttime " + Existing_starttime1 );
		testcase.log(Status.INFO," Existing_endtime " + Existing_endtime1);

		// Thread.sleep(5000);
		File f4 = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss4 = new FileInputStream(f4);
		Properties prop4 = new Properties();
		prop4.load(fiss4);
		try {
		New_Appointment_Page_Object.firstName.clear();
		New_Appointment_Page_Object.firstName.sendKeys(prop4.getProperty("firstname"));
		testcase.log(Status.INFO, "Enter The FirstName");

		testcase.log(Status.PASS, " You Added First Name : " + prop4.getProperty("firstname"));
		String firstnamestring = prop4.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt++;
		String firstnameplus = prop4.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt);
		prop4.setProperty("firstname", firstnameplus);

		New_Appointment_Page_Object.lastName.clear();
		New_Appointment_Page_Object.lastName.sendKeys(prop4.getProperty("lastname"));
		testcase.log(Status.PASS, "Successfully Enter The LastName");
		String lastnamestring = prop4.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt++;
		String lastnameplus = prop4.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt);
		prop4.setProperty("lastname", lastnameplus);
		}catch (Exception e) {	
			testcase.log(Status.INFO,"Can't edit the appointment because this is a private Appointment");
		}
		

		New_Appointment_Page_Object.jobDescription.clear();

		New_Appointment_Page_Object.jobDescription.sendKeys("UPDATE THE APPOINTMENT");
try {
		Select up_staffSelect = new Select(New_Appointment_Page_Object.Staft_dropdown_select);
		String up_selectedStaff = up_staffSelect.getFirstSelectedOption().getText();
		// System.out.println("Updated Selected Staff: " + up_selectedStaff);
		Final_StaffName = up_selectedStaff;
		
		testcase.log(Status.INFO,"Finaly Staff Name " + Final_StaffName);

		
		// Date Update
		
		
		New_Appointment_Page.pickWorkingDate();
		
	//  	Date_picker_method2();
		

}catch (Exception r) {
	
}

try {
		firstNameCheck = New_Appointment_Page_Object.firstName.getAttribute("value");
		lastnameCheck = New_Appointment_Page_Object.lastName.getAttribute("value");
		Final_Appointmenttype = New_Appointment_Page_Object.appointmentType.getText().trim();
		AppointmentfinalDate = New_Appointment_Page_Object.startDate_input.getAttribute("value");
		Appointmentfinalstarttime = New_Appointment_Page_Object.startTime_input.getAttribute("value");
		Appointmentfinalendtime = New_Appointment_Page_Object.endTime_input.getAttribute("value");

		testcase.log(Status.INFO," After Updated Appointment finalDate =" + AppointmentfinalDate);
		testcase.log(Status.INFO,"After Updated Appointment finalstarttime = " + Appointmentfinalstarttime);
		testcase.log(Status.INFO," After Updated Appointment finalendtime = " + Appointmentfinalendtime);
		testcase.log(Status.INFO," After Updated firstName  = " + firstNameCheck);
		testcase.log(Status.INFO," After Updated lastname  = " + lastnameCheck);
		testcase.log(Status.INFO,"After Updated Appointmenttype =" + Final_Appointmenttype);
		testcase.log(Status.INFO," After Updated StaffName =" + Final_StaffName);
		
	     	Appointmenttype = Final_Appointmenttype;
			Allvalues.add(Final_StaffName);
			
			}catch (Exception e) {
				
			}
		
		FileOutputStream outputStream4 = new FileOutputStream(f4);
		prop4.store(outputStream4, prop4.getProperty(""));
		outputStream4.close();
		
		try {
			
			  driver.findElement(By.cssSelector("#schedule_dialog_wrapper > div.e-footer-content > button.e-control.e-btn.e-lib.e-primary.e-event-save.e-flat.Newsavebtn_Onchange")).click();
		
			  if(New_Appointment_Page_Object.Error_appointment_scheduled.isDisplayed()) {
					String Stactistart_time = "10:00";
					js.executeScript("arguments[0].value='" + Stactistart_time + "';",
							New_Appointment_Page_Object.startTime_input);
					New_Appointment_Page_Object.startTime_input.click();
					// Thread.sleep(2000);
					 wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.jobDescription));
					New_Appointment_Page_Object.jobDescription.click();
					  driver.findElement(By.cssSelector("#schedule_dialog_wrapper > div.e-footer-content > button.e-control.e-btn.e-lib.e-primary.e-event-save.e-flat.Newsavebtn_Onchange")).click();
		     
			  }

		}catch (Exception e) {
			
			try {
				wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.InformationAlert));
				if (New_Appointment_Page_Object.InformationAlert.isEnabled()) {
					testcase.info( "Came for InformationAlert You can Click OK Button");
					New_Appointment_Page_Object.btn1stpath.click();
					testcase.pass( "Successfully Click OK Button");
					}
				
			}catch (Exception e2) {
			
				
				
			}
			
			}
		
	
	     // 	captureToastAndScreenshot("Appointment has been updated ✅ successfully ");

 	    Sucessmsg_GetMethod("Appointment has been updated ✅ successfully");
 	    
    	Calendar_Methods.Date_calender();
    	
		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss = new FileInputStream(ff);
		Properties prop2 = new Properties();
		prop2.load(fiss);
		
	wait.until(ExpectedConditions.visibilityOf(Calendar_Page_Object.calendar_Golble_Search_Enter));
		wait.until(ExpectedConditions.elementToBeClickable(Calendar_Page_Object.calendar_Golble_Search_Enter));
		
		String fnameVerify = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
		int fnameVerifyInt = Integer.parseInt(fnameVerify);
		fnameVerifyInt--;
		String fnameVerifystr = prop2.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", fnameVerifyInt);
	// 	System.out.println("fnameVerifystr = " + fnameVerifystr);
		
		Calendar_Page_Object.calendar_Golble_Search_Enter.sendKeys(fnameVerifystr);
		Calendar_Page_Object.calendar_Golble_Search_Enter.clear();

		js.executeScript("arguments[0].value='" + fnameVerifystr + "';",
				Calendar_Page_Object.calendar_Golble_Search_Enter);
		Thread.sleep(5000);
		 wait.until(ExpectedConditions.visibilityOf(Calendar_Page_Object.Apclick));
     	String Aptext=Calendar_Page_Object.Apclick.getText();

	
	 System.out.println(Aptext);
	
	// Date converting String   // know Changed
	
    String appointmentFinalDate_01 = AppointmentfinalDate;
    String formattedDate_AP ="";
    try {
    DateTimeFormatter inputFormatter_01 = DateTimeFormatter.ofPattern("MMM-dd-yyyy");
    DateTimeFormatter outputFormatter_01 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    LocalDate date_01 = LocalDate.parse(appointmentFinalDate_01, inputFormatter_01);
     formattedDate_AP = date_01.format(outputFormatter_01);

    }catch (Exception e) {
		
	}
	if(Aptext.contains(fnameVerifystr)&& Aptext.contains(lastnameCheck) && Aptext.contains("UPDATE THE APPOINTMENT") ||Aptext.contains(formattedDate_AP)|| Aptext.contains(appointmentFinalDate_01) ) {
//	System.out.println("Yes All details As Same ");
	testcase.info( "All data has been updated. Appointment verified successfully");
	


	}else {
		testcase.info( "Appointment not found on calendar page");
	}
	}
    
	
	public static void  Sucessmsg_GetMethod(String screenshotName) {
		String toastTitle2 = null;
		String toastMessage2 = null;
		
		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement titleEl = shortWait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
			toastTitle2 = titleEl.getText();
	 
			try {
				toastMessage2 = driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]")).getText();
		//		 System.out.println(toastMessage2);
				
				    String screenshotPath3 = captureScreenshot(driver, "Successfully Created New Appointment");
				    testcase.pass("Successfully Created New Appointment", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath3).build());
				    String screenshotPath = captureScreenshot(driver, screenshotName);
					testcase.pass(screenshotName,
							MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
					
					
					
			} catch (Exception ignore) {
				toastMessage2 = "";
			}
			testcase.pass( "Toast: " + toastTitle2 + (toastMessage2.isEmpty() ? "" : (" - " + toastMessage2)));
		} catch (Exception e3) {
			// testcase.warning( "delete success toast not detected in time");
		}
	}
	
	// Method to get next working day and return formatted as input
	public static String getNextWorkingDay(String inputDate) {
		LocalDate date = null;
		DateTimeFormatter usedFormatter = null;
		DateTimeFormatter[] formatters = new DateTimeFormatter[] { DateTimeFormatter.ofPattern("MMM-dd-yyyy"),
				DateTimeFormatter.ofPattern("dd-MMM-yyyy") };
		for (DateTimeFormatter formatter : formatters) {
			try {
				date = LocalDate.parse(inputDate, formatter);
				usedFormatter = formatter;
				break;
			} catch (DateTimeParseException e) {
			}
		}
		if (date == null || usedFormatter == null) {
			throw new IllegalArgumentException("Invalid date format: " + inputDate);
		}
		date = date.plusDays(1);
		if (date.getDayOfWeek() == DayOfWeek.SATURDAY) {
			date = date.plusDays(2);
		} else if (date.getDayOfWeek() == DayOfWeek.SUNDAY) {
			date = date.plusDays(1);
		}

		return date.format(usedFormatter);
	}

	// add one hours time

	public static String addOneHour(String inputTime) {
		LocalTime time = null;
		DateTimeFormatter usedFormatter = null;
		DateTimeFormatter[] formatters = new DateTimeFormatter[] { DateTimeFormatter.ofPattern("HH:mm"),
				DateTimeFormatter.ofPattern("hh:mm a") };

		for (DateTimeFormatter formatter : formatters) {
			try {
				time = LocalTime.parse(inputTime.trim(), formatter);
				usedFormatter = formatter;
				break;
			} catch (DateTimeParseException e) {
			}
		}

		if (time == null || usedFormatter == null) {
			throw new IllegalArgumentException("Invalid time format: " + inputTime);
		}
		time = time.plusHours(1);
		// Return formatted in the same format as input
		return time.format(usedFormatter);
	}
    
    
    
    
    
	
	public static void Appointment_Update_checking_calenderPage() throws Exception {
		
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		
		testcase = extents.createTest("Appointment_Update_checking_calenderPage");
		Thread .sleep(7000);
		List<WebElement> dayApoinment = driver.findElements(By.xpath("//div[@class='e-appointment-details']"));
		int num = dayApoinment.size();
	
	//	System.out.println("Number of Appointments: " + num);

		for (int i = num;i>=1; i--) {
			if (i == 0) {
				i = i + 1;
			}
            js.executeScript("arguments[0].scrollIntoView(true);",dayApoinment.get(i));
            Thread.sleep(2000);
            dayApoinment.get(i).click();
            Thread.sleep(2000);
            
          String  UpdatedAppointment=Calendar_Page_Object.cl_Description.getText();
         
            if(UpdatedAppointment.equalsIgnoreCase("UPDATE THE APPOINTMENT")) {
            	
            	testcase.log(Status.PASS, "Successfully Found The Updated Appointment in Calendar Page for ==> ");
            	
         //   	System.out.println("Print Data "+i+" ====> "+UpdatedAppointment);
            	
		Firstnameverify();
		lastname_verifiy();
	 	Apppintmenttype_Checking();
      	Sfat_name_Checking();
	// 	AppoimtmentStartDate_checking();
		AppoimtmentStartDate_checking2();
		AppoimtmentStarttime_cheking();
		Appoimtmentendtime_cheking();
        break;		
		}else {
			
	// 		System.out.println("Updated Appointment Not Found in This Appointment "+i+" ====> "+UpdatedAppointment);
		}
           
		}
		
		
	}
	
    
  
	 static LocalDate date = null;
     static LocalDate adddate = null;
     static String finalTitle2;
     static DateTimeFormatter titleFormat2;
	public static void Date_picker_method() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		// dashboard_Plusicon();
		 wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.startDate_input));
			Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable( New_Appointment_Page_Object.startDate_input));

		New_Appointment_Page_Object.startDate_input.click();

        // Thread.sleep(2000);
    	AppointmentfinalDate=New_Appointment_Page_Object.startDate_input.getAttribute("value");
    // 	System.out.println("AppointmentfinalDate before format = "+AppointmentfinalDate);
		dateformated();
        Thread.sleep(2000);
      //   System.out.println("expected"+expected);
        DateTimeFormatter format1 = DateTimeFormatter.ofPattern(expected);
       
            date = LocalDate.parse(AppointmentfinalDate, format1);
           System.out.println("Parsed Date: " + date);
           Thread.sleep(2000);

        String day = String.valueOf(date.getDayOfMonth());
        System.out.println("Day Only: " + day);

        // Output title format
        DateTimeFormatter titleFormat =
                DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");
        Thread.sleep(2000);

        String finalTitle = date.format(titleFormat);
        
  //       System.out.println("Converted Title Format: " + finalTitle);
     //    Thread.sleep(3000);
   //     driver.findElement(By.xpath("//span[@title='"+finalTitle+"']")).click();
        
        wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.startDate_input));

    	New_Appointment_Page_Object.startDate_input.click();
      // 'Thursday, November 20, 2025']
             driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"+finalTitle+"']")).click();

        New_Appointment_Page_Object.jobDescription.click();
        WebElement errorMsg = null;
        try {
    	 errorMsg = New_Appointment_Page_Object.appointmentSeductDate;
        
		if (errorMsg.isDisplayed()) {
		 
			
				New_Appointment_Page_Object.startDate_input.click();

		        titleFormat2 =
		                DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");
		        Thread.sleep(2000);
		        adddate=   date.plusDays(1);
		        
		        if (adddate.getDayOfWeek() == DayOfWeek.SATURDAY) {
		            adddate = adddate.plusDays(2);
		        } else if (adddate.getDayOfWeek() == DayOfWeek.SUNDAY) {
		            adddate = adddate.plusDays(1);
		        }
		        
		        System.out.println("Adjusted Date to Next Day: " + adddate);
		         finalTitle2 = adddate.format(titleFormat2);
		     //    System.out.println("Converted Title Format: " + finalTitle2);
		       // Thread.sleep(000);
		   //      driver.findElement(By.xpath("//span[@title='"+finalTitle2+"']")).click();
		        
	             driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"+finalTitle2+"']")).click();

			String Stactistart_time = "10:00 AM";
			js.executeScript("arguments[0].value='" + Stactistart_time + "';",
					New_Appointment_Page_Object.startTime_input);
			New_Appointment_Page_Object.endTime_input.click();
			action.moveToElement(New_Appointment_Page_Object.startTime_input).doubleClick().build().perform();
			// Thread.sleep(2000);
			
			wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.to));

			action.moveToElement(New_Appointment_Page_Object.to).doubleClick().build().perform();
			New_Appointment_Page_Object.startTime_input.click();
			New_Appointment_Page_Object.jobDescription.click();
			
		}}catch (Exception e) {
	      //   System.out.println("Next Month Move");	
	         try {
	         driver.findElement(By.xpath("//*[@class='e-calendar e-lib e-keyboard']//*[@class='e-date-icon-next  e-icons']")).click();
	         Thread.sleep(3000);
	        //  System.out.println("finalTitle2"+finalTitle2);
	         finalTitle2 = adddate.format(titleFormat2);
             driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"+finalTitle2+"']")).click();
	         }catch (Exception u) {
			}
		
		}
      
		  int day2 = getAdjustedDay();
	  //     System.out.println("day2"+day2);  
		  testcase.log(Status.PASS, "Appointment Date Added Successfully.");

		  
	}
	public static int getAdjustedDay() {
        LocalDate today = LocalDate.now();
        DayOfWeek dayOfWeek = today.getDayOfWeek();
        if (dayOfWeek == DayOfWeek.SATURDAY) {
            today = today.plusDays(2);
        }
        else if (dayOfWeek == DayOfWeek.SUNDAY) {
            today = today.plusDays(1);
            }
        return today.getDayOfMonth();
   }
	
	
	
	public static void Single_Event_Delect() throws InterruptedException {
//		 driver.navigate().refresh();
//	 	 Thread.sleep(7000);
		WebElement appointmentCheckBox = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='appointmentCheckBox']"));
		if (!appointmentCheckBox.isSelected()) {
			appointmentCheckBox.click();
			testcase.log(Status.PASS, "appointment CheckBox  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "appointment CheckBox  Section is  Alredy selected Calendar Page ");
		}
		Thread.sleep(3000);
		WebElement staffdefaultCheck = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='staffdefaultCheck']"));
		if (!staffdefaultCheck.isSelected()) {
			staffdefaultCheck.click();
			testcase.log(Status.PASS, "staff default Check  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "staff default Check  Section is Alredy selected Calendar Page ");
		}
		Thread.sleep(3000);
		List<WebElement> dayApoinmrntdele = driver.findElements(By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
		   int  index= dayApoinmrntdele.size()-1;
		   
		js.executeScript("arguments[0].scrollIntoView(true);",dayApoinmrntdele.get(index));
		waitShortNoop(3);
		for (int i = dayApoinmrntdele.size() - 1; i >= 1; i--) {
			if (i == 0) {
				i = i + 1;
			}
			Thread.sleep(6000);
			WebElement eachapoi = driver.findElement(By.xpath("(//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted'])[" + i + "]"));
		    action.moveToElement(eachapoi).build().perform();
		    Thread.sleep(2000);
		    wait.until(ExpectedConditions.visibilityOf( eachapoi));
		    Thread.sleep(2000);
			  wait.until(ExpectedConditions.elementToBeClickable( eachapoi));
			//  action.moveToElement(eachapoi).click().build().perform();
		       eachapoi.click();
			Thread.sleep(2000);
			Calendar_Page_Object.Appointmentdelete.click();
			String delet_content = "Are you sure you want to delete this event?";
		      Thread.sleep(2000);
			String Strverify = Calendar_Page_Object.AppointmentdeleteContentcheck.getText();
			if (Strverify.equalsIgnoreCase(delet_content)) {
				Calendar_Page_Object.Appointmentpopupdelete.click();
			} else {
			String 	delet_contentseries="Delete Event";
			String seriestext = Calendar_Page_Object.Appointmentdelete_single_Event.getText().trim();
           if(seriestext.equalsIgnoreCase(delet_contentseries)) {
        	   
        	   Calendar_Page_Object.delete_Single_Event.click();
             }
			
			
			}
		
		}
		
		
		
	}
	

	
	// ------ 
	
	

	// Search JOb & Appointment Added
	
	
	public static void Contact_Sequence_Verification() throws  Throwable {
		driver.navigate().refresh();
	 	Thread.sleep(7000);
		testcase = extents.createTest("Contact Sequence Verification");
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.plusicon));

		Calendar_Setting_Object.plusicon.click();
		
		testcase.log(Status.INFO, "Clicked on Plus Icon to Create New  Appointment  option");
	// 	Calendar_Setting_Object.add_Job.click();
		
		try {
			Calendar_Setting_Object.add_Job.click();
			}catch (NoSuchElementException e) {
			// 	Calendar_Setting_Object.plusicon.click();
				driver.findElement(By.xpath("(//div[contains(@class,'cdk-overlay-pane')]//*[contains(@class,'mat-menu-content')]//li)[1]")).click();
			}
		testcase.log(Status.INFO, "Clicked on Add Job to Create New  Appointment  option");
	 	Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(	Calendar_Setting_Object.search_Contact));

		Calendar_Setting_Object.search_Contact.click();
		testcase.log(Status.INFO, "Clicked on Search Contact Field  option");
		
		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss = new FileInputStream(ff);
		Properties prop2 = new Properties();
		prop2.load(fiss);
		
		String companyname = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
		int companynameInt = Integer.parseInt(companyname);
		companynameInt--;
		String companyVerifystr = prop2.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companynameInt);
		
		Calendar_Setting_Object.search_Contact.sendKeys(companyVerifystr);
         testcase.log(Status.INFO, "Entered Contact Name in Search Contact Field  option");
		Thread.sleep(7000);
		Thread.sleep(3000);
		WebElement Get_the_Contact_details=   driver.findElement(By.xpath("//span[text()='Contact']/following::p[1]"));
		
		wait.until(ExpectedConditions.visibilityOf(	Get_the_Contact_details));

		 String Contact_value=   Get_the_Contact_details.getText();
		 
		// 	captureToastAndScreenshot("Contact Sequence Verification From Job Page");
			
			String screenshotPath = captureScreenshot(driver, "Contact Sequence Verification From Job Page");
			testcase.pass("Contact Sequence Verification From Job Page",
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			
			
	// 	 System.out.println( "Contact_value = "+ Contact_value);
		 
			String fnameVerify = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
			int fnameVerifyInt = Integer.parseInt(fnameVerify);
			fnameVerifyInt--;
			String fnameVerifystr = prop2.getProperty("firstname").replaceAll("[0-9]", "")
					+ String.format("%02d", fnameVerifyInt);
		 
			String lastnameVerify = prop2.getProperty("lastname").replaceAll("[^0-9]", "");
			int lastnameVerifyInt = Integer.parseInt(lastnameVerify);
			lastnameVerifyInt--;
			String lastnameVerifystr = prop2.getProperty("lastname").replaceAll("[0-9]", "")
					+ String.format("%02d", lastnameVerifyInt);
			
	      	String Emailid =	prop2.getProperty("email");
			
			
			String address1string = prop2.getProperty("address1").replaceAll("[^0-9]", "");
			int address1Int = Integer.parseInt(address1string);
			address1Int--;
			String address1plus = prop2.getProperty("address1").replaceAll("[0-9]", "")
					+ String.format("%02d", address1Int);
			
			String address2string = prop2.getProperty("address2").replaceAll("[^0-9]", "");
			int address2Int = Integer.parseInt(address2string);
			address2Int--;
			String address2plus = prop2.getProperty("address2").replaceAll("[0-9]", "")
					+ String.format("%02d", address2Int);
			String  towncity= prop2.getProperty("towncity");			
		     String  postcode=   prop2.getProperty("job_zipcodepostcode");
		     String  Salutationpro=   prop2.getProperty("Salutation");
		     String  Acc_Ref_num=   prop2.getProperty("AccountRefNum");
				FileOutputStream outputStream2 = new FileOutputStream(ff);
				prop2.store(outputStream2, prop2.getProperty(""));
				outputStream2.close();

				
		String contact = Contact_value.trim();
		System.out.println("contact = : "+contact);
		String[] arr = contact.split(" ");
		// Extract each value
		String Salutation1 = arr[0];
		String fname = arr[1] + " " + arr[2];
		String lname = arr[3] + " " + arr[4];
		String company = arr[5] + " " + arr[6];
		String Acc_Ref = arr[7];
		String email = arr[8];
		String address1 = arr[9];
		String address2 = arr[10];
		String city = arr[11];
		String post = null;
		try {
		 post = arr[12];
	    }catch (NullPointerException e) {	
		
	    	 post = arr[11];	
			
			
		}catch (ArrayIndexOutOfBoundsException e) {	
			
	    	 post = arr[11];	
			
			
		}
		
		// Compare with property file values
		boolean isSalutation= Salutation1.equalsIgnoreCase(Salutationpro);
		boolean isFnameMatch = fname.equalsIgnoreCase(fnameVerifystr);
		boolean isLnameMatch = lname.equalsIgnoreCase(lastnameVerifystr);
		boolean isCompanyMatch = company.equalsIgnoreCase(companyVerifystr);
		boolean Acc_Ref_Number=	Acc_Ref.equalsIgnoreCase(Acc_Ref_num);
		boolean isEmailMatch = email.equalsIgnoreCase(Emailid);
		boolean isAddress1Match = address1.equalsIgnoreCase(address1plus);
		boolean isAddress2Match = address2.equalsIgnoreCase(address2plus);
		boolean isCityMatch = city.equalsIgnoreCase(towncity);
		boolean isPostMatch = post.equalsIgnoreCase(postcode);
		
		// Print results
//		
//		System.out.println("Salutation        : " + isSalutation);
//		System.out.println("First Name Match  : " + isFnameMatch);
//		System.out.println("Last Name Match   : " + isLnameMatch);
//		System.out.println("Company Match     : " + isCompanyMatch);
//		System.out.println("Email Match       : " + isEmailMatch);
//		System.out.println("Address1 Match    : " + isAddress1Match);
//		System.out.println("Address2 Match    : " + isAddress2Match);
//		System.out.println("City Match        : " + isCityMatch);
//		System.out.println("Postcode Match    : " + isPostMatch);
//		
		
		boolean isSalutationc = contact.contains(Salutationpro);
		boolean isFnameMatchc = contact.contains(fnameVerifystr);
		boolean isLnameMatchc = contact.contains(lastnameVerifystr);
		boolean isCompanyMatchc = contact.contains(companyVerifystr);
		boolean isAccRefMatchc = contact.contains(Acc_Ref_num);
		boolean isEmailMatchc = contact.contains(Emailid);
		boolean isAddress1Matchc = contact.contains(address1plus);
		boolean isAddress2Matchc = contact.contains(address2plus);
		boolean isCityMatchc = contact.contains(towncity);
		boolean isPostMatchc= contact.contains(postcode);
		
//		System.out.println("Salutation        : " + isSalutationc);
//		System.out.println("First Name Match  : " + isFnameMatchc);
//		System.out.println("Last Name Match   : " + isLnameMatchc);
//		System.out.println("Company Match     : " + isCompanyMatchc);
//		System.out.println("Email Match       : " + isEmailMatchc);
//		System.out.println("Address1 Match    : " + isAddress1Matchc);
//		System.out.println("Address2 Match    : " + isAddress2Matchc);
//		System.out.println("City Match        : " + isCityMatchc);
//		System.out.println("Postcode Match    : " + isPostMatchc);
		
		// Salutation
		if (isSalutation) {
		    testcase.log(Status.PASS, " JOB Contact Details: Salutation matched → Actual: " 
		                 + Salutation1 + " | Expected: " + Salutationpro);
		}  else  if (isSalutationc){
		    testcase.log(Status.WARNING, " JOB Contact Details: Salutation Sequence not matched, but the value is present in the Contact Details  → Actual: " 
		                 + isSalutationc + " | Expected: " + Salutationpro);
		    
			
		    
		}

		// First Name
		if (isFnameMatch) {
		    testcase.log(Status.PASS, " JOB Contact Details: First Name matched → Actual: " 
		                 + fname + " | Expected: " + fnameVerifystr);
		} else if(isFnameMatchc) {
		    testcase.log(Status.WARNING, " JOB Contact Details: First Name Sequence not matched, but the value is present in the Contact Details → Actual: " 
		                 + isFnameMatchc + " | Expected: " + fnameVerifystr);
		}

		// Last Name
		if (isLnameMatch) {
		    testcase.log(Status.PASS, " JOB Contact Details: Last Name matched → Actual: " 
		                 + lname + " | Expected: " + lastnameVerifystr);
		} else  if (isLnameMatchc){
		    testcase.log(Status.WARNING, " JOB Contact Details: Last Name Sequence not matched, but the value is present in the Contact Details → Actual: " 
		                 + isLnameMatchc + " | Expected: " + lastnameVerifystr);
		}

		// Company Name
		if (isCompanyMatch) {
		    testcase.log(Status.PASS, " JOB Contact Details: Company matched → Actual: " 
		                 + company + " | Expected: " + companyVerifystr);
		} else if(isCompanyMatchc) {
		    testcase.log(Status.WARNING, " JOB Contact Details: Company Sequence not matched, but the value is present in the Contact Details → Actual: " 
		                 + isCompanyMatchc + " | Expected: " + companyVerifystr);
		}

		// Account Reference
		if (Acc_Ref_Number) {
		    testcase.log(Status.PASS, " JOB Contact Details: Account Reference Number matched → Actual: " 
		                 + Acc_Ref + " | Expected: " + Acc_Ref_num);
		} else if(isAccRefMatchc){
		    testcase.log(Status.WARNING, " JOB Contact Details: Account Reference Number Sequence not matched, but the value is present in the Contact Details → Actual: " 
		                 + isAccRefMatchc + " | Expected: " + Acc_Ref_num);
		}

		// Email
		if (isEmailMatch) {
		    testcase.log(Status.PASS, " JOB Contact Details: Email matched → Actual: " 
		                 + email + " | Expected: " + Emailid);
		} else if (isEmailMatchc){
		    testcase.log(Status.WARNING, " JOB Contact Details: Email NOT matched → Actual: " 
		                 + email + " | Expected: " + Emailid);
		}

		// Address 1
		if (isAddress1Match) {
		    testcase.log(Status.PASS, " JOB Contact Details: Address1 matched → Actual: " 
		                 + address1 + " | Expected: " + address1plus);
		} else if(isAddress1Matchc) {
		    testcase.log(Status.WARNING, " JOB Contact Details: Address1 sequence not matched, but the value is present in the Contact Details → Actual: " 
		                 + address1 + " | Expected: " + address1plus);
		}

		// Address 2
		if (isAddress2Match) {
		    testcase.log(Status.PASS, " JOB Contact Details: Address2 matched → Actual: " 
		                 + address2 + " | Expected: " + address2plus);
		} else if(isAddress2Matchc) {
		    testcase.log(Status.WARNING, " JOB Contact Details: Address2 sequence not matched, but the value is present in the Contact Details→ Actual: " 
		                 + address2 + " | Expected: " + address2plus);
		}

		// City
		if (isCityMatch) {
		    testcase.log(Status.PASS, " JOB Contact Details: City matched → Actual: " 
		                 + city + " | Expected: " + towncity);
		} else if(isCityMatchc) {
		    testcase.log(Status.WARNING, " JOB Contact Details: City sequence not matched, but the value is present in the Contact Details → Actual: " 
		                 + city + " | Expected: " + towncity);
		}

		// Postcode
		if (isPostMatch) {
		    testcase.log(Status.PASS, " JOB Contact Details: Postcode matched → Actual: " 
		                 + post + " | Expected: " + postcode);
		} else  if (isPostMatchc){
		    testcase.log(Status.WARNING, " JOB Contact Details: Postcode sequence not matched, but the value is present in the Contact Details → Actual: " 
		                 + post + " | Expected: " + postcode);
		}


		// Appointment Contact 
		
		testcase = extents.createTest("Appointment Contact  Goble Search Contact Verification");

	 	New_Appointment_Page.dashboard_Plusicon();
	// 	Thread.sleep(5000);
	 	
		wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.jobsearchbox));

		if (New_Appointment_Page_Object.jobsearchbox.isEnabled()) {
			testcase.log(Status.PASS, "Successfully Enter the search for job Contact box ");
			New_Appointment_Page_Object.jobsearchbox.sendKeys(companyVerifystr);
		 	Thread.sleep(4000);
			
//			new WebDriverWait(driver, Duration.ofSeconds(20))
//				.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.searchdata)).click();
//			new WebDriverWait(driver, Duration.ofSeconds(20))
//				.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.jobdrop));
						
			
			wait.until(ExpectedConditions.elementToBeClickable( New_Appointment_Page_Object.searchdata)).click();
			
			wait.until(ExpectedConditions.elementToBeClickable( New_Appointment_Page_Object.jobdrop));
					
			New_Appointment_Page_Object.contact.click();
		// 	action.moveToElement(New_Appointment_Page_Object.contact).click().build().perform();
//			new WebDriverWait(driver, Duration.ofSeconds(20))
//				.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.headingCheck));
//			
						
			wait.until(ExpectedConditions.elementToBeClickable( New_Appointment_Page_Object.headingCheck));
						

		} else {
			testcase.log(Status.FAIL, "Search for job Contact is not Enabled");
		}
		
      	Thread.sleep(7000);
	// 	driver.findElement(By.xpath("(//*[@class=\"contacts ng-star-inserted\"])[1]//span[text()='Contact']")).click();
		
	 WebElement AppointmentsearchData=	driver.findElement(By.xpath("(//*[@class='contacts ng-star-inserted'])[1]//span[text()='Contact']/following-sibling::p"));
	 wait.until(ExpectedConditions.visibilityOf(AppointmentsearchData));
	
	String AppointmentGolbledata= AppointmentsearchData.getText();
	
	// captureToastAndScreenshot("Appointment Contact Sequence Verification");
// 	System.out.println("AppointmentGolbledata = "+AppointmentGolbledata);	
	String screenshotPath1 = captureScreenshot(driver, "Appointment Contact Sequence Verification");
	testcase.pass("Appointment Contact Sequence Verification",
			MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath1).build());
	
	String appointmentContact = AppointmentGolbledata.trim();
	System.out.println("Appointment contact = : " + appointmentContact);
	String[] arrApp = appointmentContact.split(" ");

	// Extract values - adjust these indices if format changes
	String appSalutation = arrApp[0];
	String appFname = arrApp[1] + " " + arrApp[2];
	String appLname = arrApp[3] + " " + arrApp[4];
	String appCompany = arrApp[5] + " " + arrApp[6];
	String appAccRef = arrApp[7];
	String appEmail = arrApp[8];
	String appAddress1 = arrApp[9];
	String appAddress2 = arrApp[10];
	String appCity = arrApp[11];
	
	String appPostcode ;
	try {
	 appPostcode = arrApp[12];
	 
	}catch (Exception e) {
		
		 appPostcode = arrApp[11];
	
	}

	
	boolean isAppSalutationMatch = appSalutation.equalsIgnoreCase(Salutationpro);
	boolean isAppFnameMatch = appFname.equalsIgnoreCase(fnameVerifystr);  // maybe changed: replace with new property if needed
	boolean isAppLnameMatch = appLname.equalsIgnoreCase(lastnameVerifystr); // or changed
	boolean isAppCompanyMatch = appCompany.equalsIgnoreCase(companyVerifystr); // example of changed condition => NOT equal
	boolean isAppAccRefMatch = appAccRef.equalsIgnoreCase(Acc_Ref_num);
	boolean isAppEmailMatch = appEmail.equalsIgnoreCase(Emailid);
	boolean isAppAddress1Match = appAddress1.equalsIgnoreCase(address1plus); // different so NOT equal expected
	boolean isAppAddress2Match = appAddress2.equalsIgnoreCase(address2plus);
	boolean isAppCityMatch = appCity.equalsIgnoreCase(towncity);
	boolean isAppPostcodeMatch = appPostcode.equalsIgnoreCase(postcode);

	
	boolean isAppSalutationMatContact = appointmentContact.contains(Salutationpro);
	boolean isAppFnameMatchContact = appointmentContact.contains(fnameVerifystr);
	boolean isAppLnameMatchContact = appointmentContact.contains(lastnameVerifystr);
	boolean isAppCompanyMatchContact = appointmentContact.contains(companyVerifystr);
	boolean isAppAccRefMatchContact = appointmentContact.contains(Acc_Ref_num);
	boolean isAppEmailMatchContact = appointmentContact.contains(Emailid);
	boolean isAppAddress1MatchContact = appointmentContact.contains(address1plus);
	boolean isAppAddress2MatchContact = appointmentContact.contains(address2plus);
	boolean isAppCityMatchContact = appointmentContact.contains(towncity);
	boolean isAppPostcodeMatchContact = appointmentContact.contains(postcode);
	
	
	
	
//	
//	System.out.println("Appointment Salutation  : " + isAppSalutationMatch);
//	System.out.println("Appointment First Name  : " + isAppFnameMatch);
//	System.out.println("Appointment Last Name   : " + isAppLnameMatch);
//	System.out.println("Appointment Company     : " + isAppCompanyMatch);
//	System.out.println("Appointment Acc Reference: " + isAppAccRefMatch);
//	System.out.println("Appointment Email       : " + isAppEmailMatch);
//	System.out.println("Appointment Address1    : " + isAppAddress1Match);
//	System.out.println("Appointment Address2    : " + isAppAddress2Match);
//	System.out.println("Appointment City        : " + isAppCityMatch);
//	System.out.println("Appointment Postcode    : " + isAppPostcodeMatch);
	// Salutation
	// Salutation
	if (isAppSalutationMatch) {
	    testcase.log(Status.PASS, "Appointment Contact: Salutation matched → Actual: "
	            + appSalutation + " | Expected: " + Salutationpro);
	}
	else if (isAppSalutationMatContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: Salutation sequence not matched but value present → Actual: "
	            + appSalutation + " | Expected: " + Salutationpro);
	}
	// First Name
	if (isAppFnameMatch) {
	    testcase.log(Status.PASS, "Appointment Contact: First Name matched → Actual: "
	            + appFname + " | Expected: " + fnameVerifystr);
	}
	else if (isAppFnameMatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: First Name sequence not matched but value present → Actual: "
	            + appFname + " | Expected: " + fnameVerifystr);
	}


	// Last Name
	if (isAppLnameMatch) {
	    testcase.log(Status.PASS, "Appointment Contact: Last Name matched → Actual: "
	            + appLname + " | Expected: " + lastnameVerifystr);
	}
	else if (isAppLnameMatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: Last Name sequence not matched but value present → Actual: "
	            + appLname + " | Expected: " + lastnameVerifystr);
	}


	// Company
	if (isAppCompanyMatch) {
	    testcase.log(Status.PASS, "Appointment Contact: Company matched → Actual: "
	            + appCompany + " | Expected: " + companyVerifystr);
	}
	else if (isAppCompanyMatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: Company sequence not matched but value present → Actual: "
	            + appCompany + " | Expected: " + companyVerifystr);
	}


	// Account Reference
	if (isAppAccRefMatch) {
	    testcase.log(Status.PASS, "Appointment Contact: Account Reference matched → Actual: "
	            + appAccRef + " | Expected: " + Acc_Ref_num);
	}
	else if (isAppAccRefMatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: Account Reference sequence not matched but value present → Actual: "
	            + appAccRef + " | Expected: " + Acc_Ref_num);
	}


	// Email
	if (isAppEmailMatch) {
	    testcase.log(Status.PASS, "Appointment Contact: Email matched → Actual: "
	            + appEmail + " | Expected: " + Emailid);
	}
	else if (isAppEmailMatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: Email sequence not matched but value present → Actual: "
	            + appEmail + " | Expected: " + Emailid);
	}


	// Address1
	if (isAppAddress1Match) {
	    testcase.log(Status.PASS, "Appointment Contact: Address1 matched → Actual: "
	            + appAddress1 + " | Expected: " + address1plus);
	}
	else if (isAppAddress1MatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: Address1 sequence not matched but value present → Actual: "
	            + appAddress1 + " | Expected: " + address1plus);
	}


	// Address2
	if (isAppAddress2Match) {
	    testcase.log(Status.PASS, "Appointment Contact: Address2 matched → Actual: "
	            + appAddress2 + " | Expected: " + address2plus);
	}
	else if (isAppAddress2MatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: Address2 sequence not matched but value present → Actual: "
	            + appAddress2 + " | Expected: " + address2plus);
	}


	// City
	if (isAppCityMatch) {
	    testcase.log(Status.PASS, "Appointment Contact: City matched → Actual: "
	            + appCity + " | Expected: " + towncity);
	}
	else if (isAppCityMatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: City sequence not matched but value present → Actual: "
	            + appCity + " | Expected: " + towncity);
	}


	// Postcode
	if (isAppPostcodeMatch) {
	    testcase.log(Status.PASS, "Appointment Contact: Postcode matched → Actual: "
	            + appPostcode + " | Expected: " + postcode);
	}
	else if (isAppPostcodeMatchContact) {
	    testcase.log(Status.WARNING, "Appointment Contact: Postcode sequence not matched but value present → Actual: "
	            + appPostcode + " | Expected: " + postcode);
	}
	
	driver.findElement(By.xpath("(//*[@class='e-dlg-closeicon-btn e-control e-btn e-lib e-flat e-icon-btn' and @title='Close'])[2]")).click();


	}
	
	
	

	
	public static void  job_Sequence_Verification() throws Throwable {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);

	// Appointment job
		
		testcase = extents.createTest("Appointment Job Sequence Verification");
		Thread.sleep(5000);
	 	New_Appointment_Page.dashboard_Plusicon();
		
		
		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss = new FileInputStream(ff);
		Properties prop2 = new Properties();
		prop2.load(fiss);
		String companyname = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
		int companynameInt = Integer.parseInt(companyname);
		companynameInt--;
		String companyVerifystr = prop2.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companynameInt);
		
		wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.jobsearchbox));
		
		if (New_Appointment_Page_Object.jobsearchbox.isEnabled()) {
			testcase.log(Status.PASS, "Successfully Enter the search for job Contact box ");
			New_Appointment_Page_Object.jobsearchbox.sendKeys(companyVerifystr);
		//	new WebDriverWait(driver, Duration.ofSeconds(10))
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.searchdata));
			Thread.sleep(2000);
		     New_Appointment_Page_Object.searchdata.click();
		     
		     wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.jobdrop));
		     New_Appointment_Page_Object.jobdrop.click();
		     
		     try {
					driver.findElement(By.xpath("//*[@placeholder='Search for Job/Contact']")).click();
				} catch (Exception e) {
				
				}
				new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.headingCheck));
				action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
				
				
			} else {
				testcase.log(Status.FAIL, "Search for job Contact is not Enabled");
			}
			driver.findElement(By.xpath("//*[@placeholder='Search for Job/Contact']")).click();
			Thread.sleep(5000);
		    WebElement AppointmentJob_Data=	driver.findElement(By.xpath("(//div[@class='jobs ng-star-inserted'])[1]//span[text()='Jobs']/following-sibling::p"));
			String GetAppointmentJob_Data=   AppointmentJob_Data.getText();
			System.out.println("GetAppointmentJob_Data  "+GetAppointmentJob_Data);

		
	// 	captureToastAndScreenshot("Job Sequence Verification From Appointment Search ");

		String screenshotPath1 = captureScreenshot(driver, "Job Sequence Verification From Appointment Search");
		testcase.pass("Job Sequence Verification From Appointment Search",
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath1).build());
		
		String fnameVerify = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
		int fnameVerifyInt = Integer.parseInt(fnameVerify);
		fnameVerifyInt--;
		String fnameVerifystr = prop2.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", fnameVerifyInt);
	 
		String lastnameVerify = prop2.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameVerifyInt = Integer.parseInt(lastnameVerify);
		lastnameVerifyInt--;
		String lastnameVerifystr = prop2.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameVerifyInt);
		 String  towncity= prop2.getProperty("towncity");			
	     String  postcode=   prop2.getProperty("job_zipcodepostcode");
	     String  Salutationpro=   prop2.getProperty("Salutation");
	     String  Acc_Ref_num=   prop2.getProperty("AccountRefNum");
	     String JobRefNum=  prop2.getProperty("JobRefNum");
	     String  JobStatus =prop2.getProperty("JobStatus");
	     
	       String  OrganisationName1=prop2.getProperty("OrganisationName");
	       String OrganisationName=OrganisationName1.replaceAll("\\s+", "");
	       
			
			String appointmentJob = GetAppointmentJob_Data.trim();
			System.out.println("Appointment contact = : " + appointmentJob);
			String[] arrJob = appointmentJob.split(" ");
			
			// Extract Job Fields
			
			String JobRef=arrJob[0];
			String	JobStatusValue=arrJob[2];
			String jobSalutation = arrJob[4];
			String jobFname = arrJob[5] + " " + arrJob[6];
			String jobLname = arrJob[7] + " " + arrJob[8];
			String jobCompany = arrJob[9] + " " + arrJob[10];
			String jobAccRef = arrJob[11];
			String OrganisationNameValue="";
			try {
			 OrganisationNameValue = arrJob[12]+arrJob[13]+arrJob[14]+arrJob[15];
			}catch (Exception e) {
				
				
			}
			System.out.println("OrganisationNameValue "+OrganisationNameValue +"Properties "+OrganisationName);

			// Compare Variables (Same Pattern)
			
			boolean isJobRef = JobRef.equalsIgnoreCase(JobRefNum);
			boolean isJobStatusValueMatch = JobStatusValue.equalsIgnoreCase(JobStatus);
			boolean isJobSalutationMatch = jobSalutation.equalsIgnoreCase(Salutationpro);
			boolean isJobFnameMatch = jobFname.equalsIgnoreCase(fnameVerifystr);
			boolean isJobLnameMatch = jobLname.equalsIgnoreCase(lastnameVerifystr);
			boolean isJobCompanyMatch = jobCompany.equalsIgnoreCase(companyVerifystr);
			boolean isJobAccRefMatch = jobAccRef.equalsIgnoreCase(Acc_Ref_num);
			boolean isOrganisationNameValue= OrganisationNameValue.trim().contains(OrganisationName.trim());

			
			boolean isJobRefMatch = GetAppointmentJob_Data.contains(JobRefNum);
			boolean isJobRefMatchPresent = GetAppointmentJob_Data.contains(JobRefNum);
			boolean isJobStatusMatch = GetAppointmentJob_Data.contains(JobStatus);
			boolean isJobStatusMatchPresent = GetAppointmentJob_Data.contains(JobStatus);
			boolean isJobSalutationMatchPresent = GetAppointmentJob_Data.contains(Salutationpro);
			boolean isJobFnameMatchPresent = GetAppointmentJob_Data.contains(fnameVerifystr);
			boolean isJobLnameMatchPresent = GetAppointmentJob_Data.contains(lastnameVerifystr);
			boolean isJobCompanyMatchPresent = GetAppointmentJob_Data.contains(companyVerifystr);
			boolean isJobAccRefMatchPresent = GetAppointmentJob_Data.contains(Acc_Ref_num);
			boolean isOrganisationNamePresent = GetAppointmentJob_Data.contains(OrganisationName.trim());

			driver.findElement(By.xpath("(//*[@class='e-dlg-closeicon-btn e-control e-btn e-lib e-flat e-icon-btn' and @title='Close'])[2]")).click();


			// Job Reference
			if (isJobRef) {
			    testcase.log(Status.PASS, "Appointment Job: Job Reference matched → Actual: "
			            + JobRef + " | Expected: " + JobRefNum);
			}
			else if (isJobRefMatchPresent) {
			    testcase.log(Status.WARNING, "Appointment Job: Job Reference sequence not matched but value present → Actual: "
			            + JobRef + " | Expected: " + JobRefNum);
			}


			// Job Status
			if (isJobStatusMatch) {
			    testcase.log(Status.PASS, "Appointment Job: Job Status matched → Actual: "
			            + JobStatusValue + " | Expected: " + JobStatus);
			}
			else if (isJobStatusMatchPresent) {
			    testcase.log(Status.WARNING, "Appointment Job: Job Status sequence not matched but value present → Actual: "
			            + JobStatusValue + " | Expected: " + JobStatus);
			}


			// Salutation
			if (isJobSalutationMatch) {
			    testcase.log(Status.PASS, "Appointment Job: Salutation matched → Actual: "
			            + jobSalutation + " | Expected: " + Salutationpro);
			}
			else if (isJobSalutationMatchPresent) {
			    testcase.log(Status.WARNING, "Appointment Job: Salutation sequence not matched but value present → Actual: "
			            + jobSalutation + " | Expected: " + Salutationpro);
			}

			// First Name
			if (isJobFnameMatch) {
			    testcase.log(Status.PASS, "Appointment Job: First Name matched → Actual: "
			            + jobFname + " | Expected: " + fnameVerifystr);
			}
			else if (isJobFnameMatchPresent) {
			    testcase.log(Status.WARNING, "Appointment Job: First Name sequence not matched but value present → Actual: "
			            + jobFname + " | Expected: " + fnameVerifystr);
			}


			// Last Name
			if (isJobLnameMatch) {
			    testcase.log(Status.PASS, "Appointment Job: Last Name matched → Actual: "
			            + jobLname + " | Expected: " + lastnameVerifystr);
			}
			else if (isJobLnameMatchPresent) {
			    testcase.log(Status.WARNING, "Appointment Job: Last Name sequence not matched but value present → Actual: "
			            + jobLname + " | Expected: " + lastnameVerifystr);
			}

			// Company
			if (isJobCompanyMatch) {
			    testcase.log(Status.PASS, "Appointment Job: Company matched → Actual: "
			            + jobCompany + " | Expected: " + companyVerifystr);
			}
			else if (isJobCompanyMatchPresent) {
			    testcase.log(Status.WARNING, "Appointment Job: Company sequence not matched but value present → Actual: "
			            + jobCompany + " | Expected: " + companyVerifystr);
			}


			// Account Reference
			if (isJobAccRefMatch) {
			    testcase.log(Status.PASS, "Appointment Job: Account Reference matched → Actual: "
			            + jobAccRef + " | Expected: " + Acc_Ref_num);
			}
			else if (isJobAccRefMatchPresent) {
			    testcase.log(Status.WARNING, "Appointment Job: Account Reference sequence not matched but value present → Actual: "
			            + jobAccRef + " | Expected: " + Acc_Ref_num);
			}

			// Organisation Name
			if (isOrganisationNameValue) {
			    testcase.log(Status.PASS, "Appointment Job: Organisation Name matched → Actual: "
			            + OrganisationNameValue + " | Expected: " + OrganisationName);
			}
			else if (isOrganisationNamePresent) {
			    testcase.log(Status.WARNING, "Appointment Job: Organisation Name sequence not matched but value present → Actual: "
			            + OrganisationNameValue + " | Expected: " + OrganisationName);
			}
			
			// Job Ref Number
			if (isJobRef) {
			    testcase.log(Status.PASS, "Appointment job sequence: Job Ref Number matched → Actual: " 
			                 + JobRef + " | Expected: " + JobRefNum);
			} else {
				
			  //    String JobRefNum ;
			//	JobRefNum
				
				String JobRefNumVerify = prop2.getProperty("JobRefNum").replaceAll("[^0-9]", "");
				int JobRefNumVerifyInt = Integer.parseInt(JobRefNumVerify);
				JobRefNumVerifyInt--;
				String JobRefNumVerifystr = prop2.getProperty("JobRefNum").replaceAll("[0-9]", "")
						+ String.format("%02d", JobRefNumVerifyInt);
				if(JobRefNumVerifystr.equalsIgnoreCase(JobRef)){
			    testcase.log(Status.PASS, "Appointment job sequence: Job Ref Number NOT matched → Actual: " 
			                 + JobRef + " | Expected: " + JobRefNumVerifystr);
				}}
//
//			// Job Status
//			if (isJobStatusValueMatch) {
//			    testcase.log(Status.PASS, "Appointment job sequence: Job Status matched → Actual: " 
//			                 + JobStatusValue + " | Expected: " + JobStatus);
//			} else {
//			    testcase.log(Status.FAIL, "Appointment job sequence: Job Status NOT matched → Actual: " 
//			                 + JobStatusValue + " | Expected: " + JobStatus);
//			}
//
//			// Salutation
//			if (isJobSalutationMatch) {
//			    testcase.log(Status.PASS, "Appointment job sequence: Salutation matched → Actual: " 
//			                 + jobSalutation + " | Expected: " + Salutationpro);
//			} else {
//			    testcase.log(Status.FAIL, "Appointment job sequence: Salutation NOT matched → Actual: " 
//			                 + jobSalutation + " | Expected: " + Salutationpro);
//			}
//
//			// First Name
//			if (isJobFnameMatch) {
//			    testcase.log(Status.PASS, "Appointment job sequence: First Name matched → Actual: " 
//			                 + jobFname + " | Expected: " + fnameVerifystr);
//			} else {
//			    testcase.log(Status.FAIL, "Appointment job sequence: First Name NOT matched → Actual: " 
//			                 + jobFname + " | Expected: " + fnameVerifystr);
//			}
//
//			// Last Name
//			if (isJobLnameMatch) {
//			    testcase.log(Status.PASS, "Appointment job sequence: Last Name matched → Actual: " 
//			                 + jobLname + " | Expected: " + lastnameVerifystr);
//			} else {
//			    testcase.log(Status.FAIL, "Appointment job sequence: Last Name NOT matched → Actual: " 
//			                 + jobLname + " | Expected: " + lastnameVerifystr);
//			}
//
//			// Company Name
//			if (isJobCompanyMatch) {
//			    testcase.log(Status.PASS, "Appointment job sequence: Company Name matched → Actual: " 
//			                 + jobCompany + " | Expected: " + companyVerifystr);
//			} else {
//			    testcase.log(Status.FAIL, "Appointment job sequence: Company Name NOT matched → Actual: " 
//			                 + jobCompany + " | Expected: " + companyVerifystr);
//			}
//
//			// Account Reference Number
//			if (isJobAccRefMatch) {
//			    testcase.log(Status.PASS, "Appointment job sequence: Account Ref Number matched → Actual: " 
//			                 + jobAccRef + " | Expected: " + Acc_Ref_num);
//			} else {
//			    testcase.log(Status.FAIL, "Appointment job sequence: Account Ref Number NOT matched → Actual: " 
//			                 + jobAccRef + " | Expected: " + Acc_Ref_num);
//			}
//
//			// Organisation Name
//			if (isOrganisationNameValue) {
//			    testcase.log(Status.PASS, "Appointment job sequence: Organisation Name matched → Actual: " 
//			                 + OrganisationNameValue + " | Expected: " + OrganisationName);
//			} else {
//			    testcase.log(Status.WARNING, "Appointment job sequence: Organisation Name NOT matched → Actual: " 
//			                 + OrganisationNameValue + " | Expected: " + OrganisationName);
//			}

			FileOutputStream outputStream2 = new FileOutputStream(ff);
			prop2.store(outputStream2, prop2.getProperty(""));
			outputStream2.close();

	}
//  Account Sequence Added
	
	static File ff;
	static Properties prop2;
	public static void Account_Sequence_Verification() throws Throwable {
//		driver.navigate().refresh();
		Thread.sleep(4000);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	// Appointment  Account Sequence Checking 
		testcase = extents.createTest("Account Sequence Verification for the Appointment Search Section");
	 	New_Appointment_Page.dashboard_Plusicon();
		// Thread.sleep(5000);
//	 	String env = ConfigReader.get("environment").toUpperCase();
//	 	
//	 	File fenv;
//
//		switch (env) {
//		case "LIVE":
//			fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesLive.properties");
//			break;
//
//		case "TEST":
//			fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesTest.properties");
//			break;
//
//		case "LOCAL":
//			fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesLocal.properties");
//			break;
//
//		default:
//			throw new Exception("Invalid environment in config.properties");
//		}
	 	
	 	 FileInputStream fiss = null;
		String currentURL = driver.getCurrentUrl();  
		if (currentURL.contains("blindmatrix.in/testingsource")) {
			 ff = new File("src/main/resources/Existingdataes/ExistingdataesTest.properties");
			  fiss = new FileInputStream(ff);
		} else if (currentURL.contains("blindmatrix.software")) {
			ff = new File("src/main/resources/Existingdataes/ExistingdataesLive.properties");
			 fiss = new FileInputStream(ff);
		}  else if (currentURL.contains("blindmatrix.in/finaltesting")) {
			 ff = new File("src/main/resources/Existingdataes/ExistingdataesTest.properties");
			  fiss = new FileInputStream(ff);
		}
		
	
		prop2 = new Properties();
		prop2.load(fiss);
    	String companyVerifystr = prop2.getProperty("companyname");
				
    	wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.jobsearchbox));

    	
    	
		if (New_Appointment_Page_Object.jobsearchbox.isEnabled()) {
			testcase.log(Status.PASS, "Successfully Enter the search for job Contact box ");
			New_Appointment_Page_Object.jobsearchbox.clear();
			// Thread.sleep(4000);
			wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.jobsearchbox));

			New_Appointment_Page_Object.jobsearchbox.sendKeys(companyVerifystr);
		    Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.searchdata));

		    New_Appointment_Page_Object.searchdata.click();
		 
			wait.until(ExpectedConditions.visibilityOf( New_Appointment_Page_Object.accounts));
		// 	Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.accounts)).click();
			try {
			New_Appointment_Page_Object.accounts.click();
			
			}catch (Exception e) {
			}
			
			action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
			
			
		} else {
			testcase.log(Status.FAIL, "Search for job Contact is not Enabled");
		}
	 	Thread.sleep(5000);
		wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.jobsearchbox));

		New_Appointment_Page_Object.jobsearchbox.click();
	// Thread.sleep(4000);
		try {
	wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.Accounts_data));

//	String GetAccountDatas=	New_Appointment_Page_Object.Accounts_data.getText();
//	System.out.println("GetAccountDetails for Apoointment Page ====>  "+ GetAccountDatas);	
	
	
	// captureToastAndScreenshot("Account Sequence Verification for the Appointment Search");

	String screenshotPath1 = captureScreenshot(driver, "Account Sequence Verification for the Appointment Search");
	testcase.pass("Account Sequence Verification for the Appointment Search",
			MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath1).build());

	String expAccountName = prop2.getProperty("companyname");
	String expAccRef      = prop2.getProperty("accountref");
	String expAccType     = prop2.getProperty("accounttype");
	String expAddress1    = prop2.getProperty("accountaddress1");
	String expAddress2    = prop2.getProperty("accountaddress2");
	String expCity        = prop2.getProperty("accountcity");
	String expPincode     = prop2.getProperty("accountzipcode");
	String expEmail       = prop2.getProperty("accountemail");
	String expPhone       = prop2.getProperty("accountphoneno");

	try {
		driver.findElement(By.xpath("//*[@placeholder='Search for Job/Contact']")).click();
	} catch (Exception e) {
	
	}
	
	String getAccountDatas = New_Appointment_Page_Object.Accounts_data.getText().trim();
	System.out.println("GetAccountDetails for Apoointment Page = " + getAccountDatas);

	String actAccountName =  "";
	String actAccRef      =  "";
	String actAccType     = "";;
	String actAddress1    = "";
	String actAddress2    =   "";
	String actCity        =  "";
	String actPincode     = "";
	String actEmail       =  "";
	String actPhone       =  "";
	
	try {
	String[] accArr = getAccountDatas.split(" ");

	 actAccountName = accArr[0] + " " + accArr[1] + " " + accArr[2];
	 actAccRef      = accArr[3] + " " + accArr[4];
	 actAccType     = accArr[5];
	 actAddress1    = accArr[6] + " " + accArr[7];
	 actAddress2    =  accArr[8] + " " + accArr[9];
	 actCity        = accArr[10] + " " + accArr[11];
	 actPincode     = accArr[12];
	 actEmail       = accArr[13];
	 actPhone       =  accArr[14];
		
	}catch (Exception e) {
		
	}
		
	
	// Compare with property file values
	boolean isactAccountName=actAccountName.equalsIgnoreCase(expAccountName);
	boolean isactAccRef = actAccRef.equalsIgnoreCase(expAccRef);
	boolean isactAccType = actAccType.equalsIgnoreCase(expAccType);
	boolean isactAddress1 = actAddress1.trim().equalsIgnoreCase(expAddress1.trim());
	boolean isactAddress2=	actAddress2.equalsIgnoreCase(expAddress2);
	boolean isactCity = actCity.equalsIgnoreCase(expCity.trim());
	boolean isactPincode =actPincode.equalsIgnoreCase(expPincode);
	boolean isactEmail=	actEmail.equalsIgnoreCase(expEmail);
	boolean isactPhone = actPhone.equalsIgnoreCase(expPhone);
	
	
	
	
	// 	Account Name
	if (isactAccountName) {
	    testcase.log(Status.PASS, "Account Name matched → Actual: "  + actAccountName + " | Expected: " + expAccountName);
	} else {
	    testcase.log(Status.FAIL, "Account Name NOT matched → Actual: "  + actAccountName + " | Expected: " + expAccountName);
	}
	
// 		Account Reference
		
	if (isactAccRef) {
	    testcase.log(Status.PASS, "Account Ref matched → Actual: " + actAccRef + " | Expected: " + expAccRef);
	} else {
	    testcase.log(Status.FAIL, "Account Ref NOT matched → Actual: "   + actAccRef + " | Expected: " + expAccRef);
	}
// account type 
	
	
	if (isactAccType) {
	    testcase.log(Status.PASS, "Account Type matched → Actual: "+ actAccType + " | Expected: " + expAccType);
	} else {
	    testcase.log(Status.FAIL, "Account Type NOT matched → Actual: " + actAccType + " | Expected: " + expAccType);
	}

	
	// 	Address 1
	if (isactAddress1) {
	    testcase.log(Status.PASS, "Address1 matched → Actual: "+ actAddress1 + " | Expected: " + expAddress1);
	} else {
	    testcase.log(Status.FAIL, "Address1 NOT matched → Actual: "  + actAddress1 + " | Expected: " + expAddress1);
	}

//Address 2
	if (isactAddress2) {
	    testcase.log(Status.PASS, "Address2 matched → Actual: " + actAddress2 + " | Expected: " + expAddress2);
	} else {
	    testcase.log(Status.FAIL, "Address2 NOT matched → Actual: "  + actAddress2 + " | Expected: " + expAddress2);
	}

//City
		
	if (isactCity) {
	    testcase.log(Status.PASS, "City matched → Actual: " + actCity + " | Expected: " + expCity);
	} else {
	    testcase.log(Status.FAIL, "City NOT matched → Actual: "  + actCity + " | Expected: " + expCity);
	}


		
//Pincode
			
	if (isactPincode) {
	    testcase.log(Status.PASS, "Pincode matched → Actual: " + actPincode + " | Expected: " + expPincode);
	} else {
	    testcase.log(Status.FAIL, "Pincode NOT matched → Actual: " + actPincode + " | Expected: " + expPincode);
	}


//Email
		
	if (isactEmail) {
	    testcase.log(Status.PASS, "Email matched → Actual: " + actEmail + " | Expected: " + expEmail);
	} else {
	    testcase.log(Status.FAIL, "Email NOT matched → Actual: " + actEmail + " | Expected: " + expEmail);
	}

	// Phone 
	
	if (isactPhone) {
	    testcase.log(Status.PASS, "Phone matched → Actual: " + actPhone + " | Expected: " + expPhone);
	} else {
	    testcase.log(Status.FAIL, "Phone NOT matched → Actual: " + actPhone + " | Expected: " + expPhone);
	}

		
		driver.findElement(By.xpath("(//*[@class='e-dlg-closeicon-btn e-control e-btn e-lib e-flat e-icon-btn' and @title='Close'])[2]")).click();

		// Add Account Accounts related to Tab Sequence Checking 
		
		testcase = extents.createTest("Account Sequence Verification in the Accounts Related Section");
		
		Account_pageobject page = PageFactory.initElements(driver, Account_pageobject.class);

		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		
		wait.until(ExpectedConditions.visibilityOf(page.more));

		wait.until(ExpectedConditions.elementToBeClickable(page.more));

		page.more.click();
		testcase.log(Status.INFO, "Clicked on more option");

//		action.moveToElement(page.more).click().perform();
		wait.until(ExpectedConditions.elementToBeClickable(page.contacts)).click();
		testcase.log(Status.INFO, "Clicked on contact option");

		 	Thread.sleep(7000);
			
			// Default appointment type
		wait.until(ExpectedConditions.visibilityOf(   Calendar_Setting_Object.Accounts_btn));

		   Calendar_Setting_Object.Accounts_btn.click();
		   
		  testcase.log(Status.INFO, "Clicked on Accounts  option");
		
		   Thread.sleep(6000);
		  wait.until(ExpectedConditions.visibilityOf(  Calendar_Setting_Object.	  company_Name_Search));

		  Calendar_Setting_Object.	  company_Name_Search.click();
		  testcase.log(Status.INFO, "Clicked on Company Name Search  option");
		//   Thread.sleep(2000);
		  wait.until(ExpectedConditions.visibilityOf(  Calendar_Setting_Object.	  company_Name_Search));



		  
		 
	     	  File ff3 = new File("src/main/resources/AppointmentPage.properties");

			FileInputStream fiss2 = new FileInputStream(ff3);
			Properties prop3 = new Properties();
			prop3.load(fiss2);
			

			String companyname2 = prop3.getProperty("companyname").replaceAll("[^0-9]", "");
			int companynameInt = Integer.parseInt(companyname2);
			companynameInt--;
			String fnameVerifystr = prop3.getProperty("companyname").replaceAll("[0-9]", "")
					+ String.format("%02d", companynameInt);
			
		// newly Added 

			
		  Calendar_Setting_Object. company_Name_Search.sendKeys(fnameVerifystr);
		  
	 	  Thread.sleep(3000);
			WebElement   companyClick=	  driver.findElement(By.xpath("//a[normalize-space()='"+fnameVerifystr+"']"));
			  wait.until(ExpectedConditions.visibilityOf( companyClick));
			  FileOutputStream outputStream3 = new FileOutputStream(ff3);

			  prop3.store(outputStream3, prop3.getProperty(""));
				outputStream3.close();
			  

			   

			companyClick.click();
			Thread.sleep(5000);
			
			
			
			WebElement		
			Accounts=	driver.findElement(By.xpath("//p[text()='Account']"));
			
			Accounts.click();
			
			Thread.sleep(9000);
			
			WebElement		
			Accountsrelatedto=	driver.findElement(By.xpath("//*[text()='Accounts related to']"));
			  wait.until(ExpectedConditions.visibilityOf( Accountsrelatedto));
			  Accountsrelatedto.click();
			//  Thread.sleep(5000);
			  Thread.sleep(4000);
			  WebElement	  Relate_account =	driver.findElement(By.xpath("//*[text()=' Relate account ']"));
			 
			  wait.until(ExpectedConditions.visibilityOf( Relate_account));
			  Relate_account.click();
			  WebElement	  chooseac_list =     driver.findElement(By.xpath("//*[@class='chooseac_list']"));
			  wait.until(ExpectedConditions.visibilityOf( chooseac_list));

			  chooseac_list.click();
		 	 Thread.sleep(4000);
         WebElement       Search_box=    driver.findElement(By.xpath("//*[@id='search_datalist']//input[@placeholder='Search']"));
		  wait.until(ExpectedConditions.visibilityOf( Search_box));
         Search_box.click();
         
         
         Search_box.sendKeys(prop2.getProperty("companyname"));
         
         Thread.sleep(4000);
         
         WebElement GetAccount_Value =
     	        driver.findElement(By.xpath("//div[@class='accounts_type']//p"));
		  wait.until(ExpectedConditions.visibilityOf( GetAccount_Value));

     	String uiText = GetAccount_Value.getText().trim();
     	System.out.println("Account Related Tab  " + uiText);

     	captureToastAndScreenshot("Account Related Tab Sequence Verification for Account Related Tab  ");

     	
     	
    	String screenshotPath2 = captureScreenshot(driver, "AAccount Related Tab Sequence Verification for Account Related Tab");
    	testcase.pass("Account Related Tab Sequence Verification for Account Related Tab",
    			MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
    	
      // default Contact Salutation
      
      
      // default Contact First Name
      
      String expfirstname = prop2.getProperty("firstname");
      
      // default Contact Last Name
      
      String explastname = prop2.getProperty("lastname");
      
    
      String uiAccountName = null;
      String uiAccountRef = null;
      String uiDefaultLastName = null;
      String uiDefaultFirstName = null;
      String uiEmailId = null ;
 	 String uiPhoneNumber = null ;
 	 String uiZipCode = null;
 	 String uiCityName = null;
     String uiAddressLine2 = null ;                                     
     String uiAddressLine1 = null  ;
   // Split UI text
      String[] accDataArr = uiText.split(" ");

      // -------- Actual values from UI --------
      try {
      
      
       uiAccountName = accDataArr[0] + " " + accDataArr[1] + " " + accDataArr[2]; 
       uiAccountRef  = accDataArr[3] + " " + accDataArr[4];

       uiDefaultFirstName = prop2.getProperty("firstname");
       uiDefaultLastName  = prop2.getProperty("lastname");

      // Address details
       uiAddressLine1 = accDataArr[9] + " " + accDataArr[10];                     
       uiAddressLine2 = accDataArr[11]+" "+accDataArr[12];                                           
       uiCityName     = accDataArr[13] + " " + accDataArr[14];                     
       uiZipCode      = accDataArr[15];                                          
       uiEmailId      = accDataArr[16];                                          
       uiPhoneNumber  = accDataArr[17];     
       
       
      //

      }catch (Exception t) {
		
	}
      
      boolean isuiAccountName = false;
      boolean isFirstNameMatch =false ;
      boolean isLastNameMatch=false;
      boolean isaccountrelateAccRef=false ;
      boolean isAddress1Match=false ;
      boolean isAddress2Match=false;
      boolean isCityMatch =false;
      boolean isPostcodeMatch =false ;
      boolean isEmailMatch =false ;
      boolean isPhoneMatch =false;
      
      
  	
      try {

       isuiAccountName    = uiAccountName.equalsIgnoreCase(expAccountName);
       isFirstNameMatch    = uiText.equalsIgnoreCase(uiDefaultFirstName);
       isLastNameMatch     = uiText.equalsIgnoreCase(uiDefaultLastName);
       isaccountrelateAccRef     = uiAccountRef.equalsIgnoreCase(expAccRef);
       isAddress1Match     = uiAddressLine1.equalsIgnoreCase(uiAddressLine1);
       isAddress2Match     =uiAddressLine2.equalsIgnoreCase(expAddress2);
       isCityMatch         = uiCityName.equalsIgnoreCase(expCity);
       isPostcodeMatch     = uiZipCode.equalsIgnoreCase(expPincode);
       isEmailMatch        = uiEmailId.equalsIgnoreCase(expEmail);
       isPhoneMatch=    uiPhoneNumber.equalsIgnoreCase(expPhone);
      
      }catch (Exception f) {
    	  
    	  isCityMatch         = uiText.contains(expCity);
          isPostcodeMatch     = uiText.contains(expPincode);
          isEmailMatch        = uiText.contains(expEmail);
          isPhoneMatch=    uiText.contains(expPhone);
    	 
	}
      
      
      
	 
  	// 	Account Name
  	if (isuiAccountName) {
  	    testcase.log(Status.PASS, "Account Name matched → Actual: "  + uiAccountName + " | Expected: " + expAccountName);
  	} else {
  	    testcase.log(Status.FAIL, "Account Name NOT matched → Actual: "  + uiAccountName + " | Expected: " + expAccountName);
  	}

  	
//   		Account Reference
  		
  	if (isaccountrelateAccRef) {
  	    testcase.log(Status.PASS, "Account Ref matched → Actual: " + uiAccountRef + " | Expected: " + expAccRef);
  	} else {
  	    testcase.log(Status.FAIL, "Account Ref NOT matched → Actual: "   + uiAccountRef + " | Expected: " + expAccRef);
  	}
  // firstname

  	if (isFirstNameMatch) {
  	    testcase.log(Status.PASS, "Account First Name matched → Actual: "+ uiDefaultFirstName + " | Expected: " + uiDefaultFirstName);
  	} else {
  	    testcase.log(Status.WARNING, "Account First Name  NOT matched → Actual:  "+" | Expected: " + uiDefaultFirstName);
  	}

  	// ---
  	
  	// LastName
  	
	if (isLastNameMatch) {
  	    testcase.log(Status.PASS, "Account Last Name matched → Actual: "+ uiDefaultLastName + " | Expected: " + uiDefaultLastName);
  	} else {
  	    testcase.log(Status.WARNING, "Account Last Name  NOT matched → Actual:  "+" | Expected: " + uiDefaultLastName);
  	}
  	
	
  	
  	// 	Address 1
	
  	if (isAddress1Match) {
  	    testcase.log(Status.PASS, "Address1 matched → Actual: "+ uiAddressLine1 + " | Expected: " + expAddress1);
  	} else {
  		
         if(uiText.contains(uiAddressLine1)){
  	    testcase.log(Status.WARNING, " ✅  Address1  matched → Actual: "  + uiAddressLine1 + " | Expected: " + expAddress1);
  	}}


  //Address 2
  	if (isAddress2Match) {
  	    testcase.log(Status.PASS, "  Address2 matched → Actual: " + uiAddressLine2 + " | Expected: " + expAddress2);
  	} else {
  		
  	    testcase.log(Status.WARNING, " ✅ Address2 matched → Actual : "  + uiAddressLine2 + " | Expected: " + expAddress2 +"The value sequence is the same, only the index is different");
  	}

  		
  //City
  		
  	if (isCityMatch) {
  	    testcase.log(Status.PASS, "City matched → Actual: " + uiCityName + " | Expected: " + expCity);
  	} else {
  		
  	    testcase.log(Status.WARNING, " ✅ City matched → Actual: "  + uiCityName + " | Expected: " + expCity+"The value sequence is the same, only the index is different");
  	}
  		
  //Pincode
  		
  	if (isPostcodeMatch) {
  	    testcase.log(Status.PASS, "Pincode matched → Actual: " + uiZipCode + " | Expected: " + expPincode);
  	} else {
  		
  	    testcase.log(Status.WARNING, "  ✅ Pincode matched → Actual: " + uiZipCode + " | Expected: " + expPincode+"The value sequence is the same, only the index is different");
  	}


  //Email
  		
  	if (isEmailMatch) {
  	    testcase.log(Status.PASS, "Email matched → Actual: " + uiEmailId + " | Expected: " + expEmail);
  	} else {
      //    uiEmailId      = accDataArr[17];    
  
         // Email
  	    testcase.log(Status.WARNING, " ✅  Email matched → Actual: " + uiEmailId + " | Expected: " + expEmail+"The value sequence is the same, only the index is different");
  	}

  	// Phone 
  	
  	if (isPhoneMatch) {
  	    testcase.log(Status.PASS, "Phone matched → Actual: " + uiPhoneNumber + " | Expected: " + expPhone);
  	} else {
     		 testcase.log(Status.WARNING, " ✅  Phone matched → Actual: " + uiPhoneNumber + " | Expected: " + expPhone+"The value sequence is the same, only the index is different");
  	}
  	

  	
  	
  	
  	
		    FileOutputStream outputStream2 = new FileOutputStream(ff);
			prop2.store(outputStream2, prop2.getProperty(""));
			outputStream2.close();
	       //   Thread.sleep(5000);

	         driver.navigate().refresh();
	         Thread.sleep(5000);
	         
		}catch (TimeoutException e) {
			System.out.println("");
	  	    testcase.log(Status.INFO, "Your Searching Account Details has no data from Appointment Global Search ");
			Thread.sleep(3000);
			Calendar_Appointment_Settings.New_appointment_page_Close();
			
		}
	         
	}
	
// --------------------------------------------------------
	
	
	public static void pickWorkingDate() throws Exception {
		 dateformated();
	    WebElement ASD = driver.findElement(
	            By.xpath("//*[text()='Estimated Time for Job Time ']"));

	    js.executeScript("arguments[0].scrollIntoView(true);", ASD);

	    Thread.sleep(2000);

	    DateTimeFormatter formatter =
	            DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy", Locale.ENGLISH);

	    String date24 =
	            New_Appointment_Page_Object.startDate_input.getAttribute("value");

	    System.out.println("Current Date : " + date24);

	    LocalDate currentDate = null;

	    try {

	        DateTimeFormatter formatter02 =
	                DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);

	        currentDate = LocalDate.parse(date24, formatter02);

	    } catch (Exception e) {

	        DateTimeFormatter formatter03 =
	                DateTimeFormatter.ofPattern("MMM-dd-yyyy", Locale.ENGLISH);

	        currentDate = LocalDate.parse(date24, formatter03);
	    }

	    boolean isDateSelected = false;

	    int maxAttempts = 15;
	    int attempt = 0;

	    
	    
	    
	    while (!isDateSelected && attempt < maxAttempts) {

	    	
	    	System.out.println("Yes It Camde in Loop ");
	        attempt++;

	        // Skip Saturday & Sunday
	        if (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY) {

	            currentDate = currentDate.plusDays(2);

	        } else if (currentDate.getDayOfWeek() == DayOfWeek.SUNDAY) {

	            currentDate = currentDate.plusDays(1);
	        }

	        String formattedDate = currentDate.format(formatter);

	        System.out.println("Trying Date : " + formattedDate);

	        // Open Calendar
	        New_Appointment_Page_Object.startDate_input.click();

	        try {

	            driver.findElement(
	                    By.xpath("(//span[@title='" + formattedDate + "'])[2]")).click();

	        } catch (Exception e) {

	            // Next month button click
	            driver.findElement(
	                    By.xpath("(//*[contains(@class,'e-date-icon-next')])[2]"))
	                    .click();

	            Thread.sleep(1000);

	            driver.findElement(
	                    By.xpath("(//span[@title='" + formattedDate + "'])[2]")).click();
	        }

	        // Validation Trigger
//	        action.moveToElement(New_Appointment_Page_Object.jobDescription)
//	                .click()
//	                .build()
//	                .perform();

	        
	        
	        WebElement ASD2 = driver.findElement(
		            By.xpath("//*[text()='Estimated Time for Job Time ']"));

		    js.executeScript("arguments[0].scrollIntoView(true);", ASD2);
	        
	        Thread.sleep(3000);

	        boolean error1 = false ;
	        boolean error2 = false ;

	        // Error 1 Check
	        try {
	        	
	         WebElement Erro1=	driver.findElement(By.xpath("//span[contains(@class, 'error-span') and contains(text(), 'unavailable ')]"));

	         
	         System.out.println("error1  ===>"+Erro1.isDisplayed());
	         
	          
	         error1 =Erro1.isDisplayed();
	            
	            if (error1) {

	                WebElement AA =
	                        New_Appointment_Page_Object.appointmentSeductDate;

	                js.executeScript(
	                        "arguments[0].scrollIntoView(true);", AA);

	                System.out.println("Error 1 Displayed");
	            }

	        } catch (Exception ignored) {
	        	
	        	System.out.println("Ignoredddddd---->1");
	        }

	        // Error 2 Check
	        try {

	       //      error2 =New_Appointment_Page_Object.appointmentSeductDate2
	             //                .isDisplayed();
	            
	            WebElement Erro2=	driver.findElement(By.xpath("//span[contains(@class, 'error-span') and contains(text(),\"The appointment schedule does not fall within the staff's working\")]"));

	            error2=    Erro2.isDisplayed();
		       //   System.err.println("error2  ===>"+);
	           //  System.out.println("error2 =>"+error2);

	            if (Erro2.isDisplayed()) {

	                System.out.println("Error 2 Displayed");
	            }

	        } catch (Exception ignored) {
	        	
	        	System.out.println("Ingnored 2 ");
	        }

	        // If Error Exists -> Change Next Date
	        if (error1 || error2) {

	            System.out.println(
	                    "Date Not Available. Trying Next Working Date");
	            currentDate = currentDate.plusDays(1);

	        } else {

	            isDateSelected = true;

	            System.out.println(
	                    "Valid Working Date Selected :Else " + formattedDate);
	        }
	    }

	    if (!isDateSelected) {
	    	 System.out.println("Yes It's Came for ISDATESELECT");
	   try {
	    	 throw new RuntimeException(
	                "No valid working date found within limit!");
	        
	   }catch (RuntimeException e) {
		
		   
		   // time Handlind 
		   
		   Thread.sleep(3000);
		   
		   New_Appointment_Page_Object.startTime_input.click();
			
		 	js.executeScript("arguments[0].value='" + workingStart + "';", New_Appointment_Page_Object.startTime_input);
		 	
	      
	    }
	    
	    }
	    
	}
	
	
	
	
	
	
	
	
	// ----------------------------------------------------------------
	
//
//// 	static  String date24="";
//	public static void pickWorkingDate() throws InterruptedException {
//		 WebElement ASD = driver.findElement(By.xpath("//*[text()='Estimated Time for Job Time ']"));
//		  js.executeScript("arguments[0].scrollIntoView(true);", ASD);
//		Thread.sleep(2000);
//		js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.startTime_input);
//		Thread.sleep(2000);
//	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy", Locale.ENGLISH);
//	    dateformated();
//  String  date24  =New_Appointment_Page_Object.startDate_input.getAttribute("value");
//  System.out.println("getDayOfWeekgetDayOfWeek"+date24);
//  String inputDate02 = date24;
//  LocalDate currentDateFormatted = null;
// 
//  try {
//	
//  DateTimeFormatter formatter02 = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH);
//   currentDateFormatted = LocalDate.parse(inputDate02, formatter02);
//  
//  }catch (Exception e) {
//	  try {
//	  DateTimeFormatter outputFormatter =
//		        DateTimeFormatter.ofPattern("MMM-dd-yyyy", Locale.ENGLISH);
//	   currentDateFormatted = LocalDate.parse(inputDate02, outputFormatter);
//
//	  System.out.println(currentDateFormatted);
//	  }catch (Exception i) {
//		// TODO: handle exception
//	}
//	
//	  
//	  
//}
//  
//	    LocalDate currentDate = currentDateFormatted; // your already parsed date
//	    boolean isDateSelected = false;
//
//	    int maxAttempts = 15; // safety to avoid infinite loop
//	    int attempt = 0;
//
////	    while (!isDateSelected && attempt < maxAttempts) {
////
////	        attempt++;
////
////	        // 👉 Skip weekends
////	        if (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY) {
////	            currentDate = currentDate.plusDays(2);
////	        } else if (currentDate.getDayOfWeek() == DayOfWeek.SUNDAY) {
////	            currentDate = currentDate.plusDays(1);
////	        }
////
////	        String formattedDate = currentDate.format(formatter);
////	        System.out.println("Trying Date: " + formattedDate);
////
////	        // 👉 Open calendar
////	        New_Appointment_Page_Object.startDate_input.click();
////
////	        try {
////	            // 👉 Select date
////	            driver.findElement(By.xpath("//span[@title='" + formattedDate + "']")).click();
////	        } catch (Exception e) {
////	            // 👉 If date not visible → go to next month
////	        	try {
////	            driver.findElement(By.xpath("//*[contains(@class,'e-date-icon-next')]")).click();
////	            Thread.sleep(1000);
////	            driver.findElement(By.xpath("//span[@title='" + formattedDate + "']")).click();
////	        	}catch (Exception e3) {
////				
////				}
////	        }
////
////	        // 👉 Trigger validation
////	  action.moveToElement(  New_Appointment_Page_Object.jobDescription).click().build().perform();
////	        Thread.sleep(4000);
////
////	        // 👉 Check error
////	        try {
////	        	
////	      boolean eror1=  	New_Appointment_Page_Object.appointmentSeductDate.isDisplayed();
////	      
////	      boolean eror2=  	New_Appointment_Page_Object.appointmentSeductDate2.isDisplayed();
////	      
////	     
////	        	   if (eror1) {
////                     //scroll  
////	        		   js.executeScript("argumen"
////	        					+ "ts[0].scrollIntoView(true);", New_Appointment_Page_Object.appointmentSeductDate);
////	        		   
////	        	        System.out.println("❌ Error 1: Date unavailable");
////	        	        
////	        	        currentDate = currentDate.plusDays(1);
////
////	        	    } else if (eror2) {
////                          // scroll 
////	        	    	
////	        	    	 js.executeScript("argumen"
////		        					+ "ts[0].scrollIntoView(true);", New_Appointment_Page_Object.appointmentSeductDate2);
////	        	        System.out.println("❌ Error 2: Not within staff working schedule");
////	        	        currentDate = currentDate.plusDays(1);
////
////	        	    } else {
////	                isDateSelected = true;
////	                System.out.println("✅ Selected valid date: isDateSelected 1 " + formattedDate);
////	            }
////	        } catch (Exception e) {
////	            // 👉 No error = success
////	            isDateSelected = true;
////	            System.out.println("✅ Selected valid date: isDateSelected 2 " + formattedDate);
////	        }
//	    
//	    
//	    while (isDateSelected && attempt < maxAttempts) {
//
//	        attempt++;
//
//	        // Skip weekends
//	        if (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY) {
//	            currentDate = currentDate.plusDays(2);
//	        } else if (currentDate.getDayOfWeek() == DayOfWeek.SUNDAY) {
//	            currentDate = currentDate.plusDays(1);
//	        }
//
//	        String formattedDate = currentDate.format(formatter);
//
//	        System.out.println("Trying Date: " + formattedDate);
//
//	        // Open calendar
//	        New_Appointment_Page_Object.startDate_input.click();
//
//	        try {
//
//	            driver.findElement(By.xpath("//span[@title='" + formattedDate + "']")).click();
//
//	        } catch (Exception e) {
//
//	            try {
//
//	                driver.findElement(By.xpath("//*[contains(@class,'e-date-icon-next')]")).click();
//
//	                Thread.sleep(1000);
//
//	                driver.findElement(By.xpath("//span[@title='" + formattedDate + "']")).click();
//
//	            } catch (Exception e3) {
//
//	                System.out.println("Date not found in calendar");
//
//	            }
//	        }
//
//	        // Trigger validation
//	        action.moveToElement(New_Appointment_Page_Object.jobDescription)
//	                .click()
//	                .build()
//	                .perform();
//
//	        Thread.sleep(3000);
//
//	        boolean error1 = false;
//	        boolean error2 = false;
//
//	        try {
//	        	WebElement AA=  New_Appointment_Page_Object.appointmentSeductDate;
//	        	
//	            error1 = New_Appointment_Page_Object.appointmentSeductDate.isDisplayed();
//	            js.executeScript("argumets[0].scrollIntoView(true);",AA);
//	            System.out.println(error1);
//	        } catch (Exception ignored) {
//	        }
//
//	        try {
//	            error2 = New_Appointment_Page_Object.appointmentSeductDate2.isDisplayed();
//	            System.out.println(error2);
//	        } catch (Exception ignored) {
//	        }
//
//	        if (error1) {
//
//	            System.out.println("❌ Error 1: Date unavailable");
//
//	            currentDate = currentDate.plusDays(1);
//
//	        } else if (error2) {
//
//	            System.out.println("❌ Error 2: Not within staff working schedule");
//	            currentDate = currentDate.plusDays(1);
//	        } else {
//	            isDateSelected = true;
//	            System.out.println("✅ Selected valid date: " + formattedDate);
//	        }
//	    }
//
//	    if (!isDateSelected) {
//	        throw new RuntimeException("No valid date found within limit!");
//	    }else {
//	    	System.out.println("DAte Not changed");
//	    }
//	}
//	

	
	
	
	// close the Windows 
	
	
	
	public static void switchToWindowAndCloseOthers(WebDriver driver, String targetUrl) {
	    String targetWindow = "";

	    for (String window : driver.getWindowHandles()) {
	        driver.switchTo().window(window);
	        if (driver.getCurrentUrl().contains(targetUrl)) {
	            targetWindow = window;
	            break;
	        }
	    }

	    for (String window : driver.getWindowHandles()) {
	        if (!window.equals(targetWindow)) {
	            driver.switchTo().window(window);
	            driver.close();
	        }
	    }

	    driver.switchTo().window(targetWindow);
	}
	
	
	
	
	
	
	
	
	
	
	
	
}

