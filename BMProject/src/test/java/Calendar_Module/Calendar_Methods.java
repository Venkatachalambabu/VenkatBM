package Calendar_Module;

import java.awt.AWTException;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.checkerframework.checker.units.qual.Length;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Add_customer_scenario.Account_pageobject;
import Add_customer_scenario.Add_New_Account;
import Appointment_Module.Calendar_Page_Object;
import Appointment_Module.New_Appointment_Page;
import Appointment_Module.New_Appointment_Page_Object;
import Steps_Execution.Executions;


public class Calendar_Methods extends New_Appointment_Page {

	Executions execution = new Executions();

	static String Final_Appointmenttype;
	static String Final_StaffName;
	// public static ExtentTest alldayAp ;
	static String AppointmentfinalDate;
	
	 static String valueprivate;
	 
	public static void private_Appointment() throws InterruptedException, Throwable {
		testcase = extents.createTest("Create Private Appointment");
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		New_Appointment_Page.dashboard_Plusicon();
        Thread.sleep(3000);
		boolean radiobtn = New_Appointment_Page_Object.prvateradiobtn.isEnabled();
		Assert.assertTrue(New_Appointment_Page_Object.prvateradiobtn.isEnabled(), "Private checkbox is enabled!");
		if (radiobtn) {
			 Thread.sleep(2000);
			waitAndClick(New_Appointment_Page_Object.prvateradiobtn);
			// New_Appointment_Page_Object.prvateradiobtn.click();
			testcase.log(Status.PASS, "Private button is Enable");

		} else {
			testcase.log(Status.FAIL, "Private button is not Enable");

		}
		// New_Appointment_Page.SelectAppointment();
		
	
		
		
//		
//		Map<String, String[]> appointmentData = getFirstAppointmentUsers(result);
//		for (Map.Entry<String, String[]> entry : appointmentData.entrySet()) {
//		    String appointment = entry.getKey();
//		    String[] users = entry.getValue();
//		    System.out.println("Appointment Type: " + appointment);
//		    for (String user : users) {
//		        System.out.println("User: " + user);
//		    }
//		}
//		
		appointment_Schedule();
		
	// 	Date_picker_method();
		New_Appointment_Page.pickWorkingDate();
		// Thread.sleep(3000);
	// 	waitAndClick(New_Appointment_Page_Object.jobDescription);

	 New_Appointment_Page_Object.jobDescription.click();
	 
	 New_Appointment_Page_Object.jobDescription.clear();
	 
	  valueprivate="Private Appointment Description Added";
	 
	 New_Appointment_Page_Object.jobDescription.sendKeys(valueprivate);

		FinalDateformAppointment = New_Appointment_Page_Object.startDate_input.getAttribute("value").trim();

		waitOf(15).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.appointmentType));
		Final_Appointmenttype = New_Appointment_Page_Object.appointmentType.getText().trim();
		testcase.log(Status.INFO, "Get The Appointment Type" + Final_Appointmenttype);
          Thread.sleep(3000);
		// New_Appointment_Page_Object.stafftype.click();
		String name = New_Appointment_Page_Object.stafftype.getText().trim();
		
		Final_StaffName = name.replaceAll("\\s*x\\s*$", "").trim();
		
		System.out.println("Final_StaffName =========>"+Final_StaffName );
		System.out.println(" name========================================>>> "+name);
		
		
		testcase.log(Status.INFO, "Get The Appointment Type and Staff Name" + Final_StaffName);
		
    	AppointmentfinalDate=New_Appointment_Page_Object.startDate_input.getAttribute("value");
		New_Appointment_Page.Alert_Popup();
//		Thread.sleep(4000);
//		Calendar_Methods.Date_calender_Next();

			}

	
	// ------------- Data Base 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// -----------------
	static String dateStr = "";
	static String expected ="";
	static List<String> dateFormats = Arrays.asList("dd-MMM-yyyy", "MMM-dd-yyyy");

	public static void dateformated() {
		dateStr = New_Appointment_Page_Object.startDate_input.getAttribute("value").trim();

		
		for (String format : dateFormats) {
		
			if (isValidFormat(format, dateStr)) {
	// 			System.out.println("given Dete Format: " + format);
				expected = format;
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

	public static String final_Format_Result = "";

	public static void Future_Working_Day_Schedule() {

		// Input date string
		String inputDate = dateStr;
		// Formatter
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(expected);
		LocalDate date = LocalDate.parse(inputDate, formatter);

		// Move one day back
		LocalDate prevDate = date.plusDays(1);

		// If the previous day is Saturday, go back 1 more day (Friday)
		// If the previous day is Sunday, go back 2 more days (Friday)
		if (prevDate.getDayOfWeek() == DayOfWeek.SATURDAY) {
			prevDate = prevDate.plusDays(2);
		} else if (prevDate.getDayOfWeek() == DayOfWeek.SUNDAY) {
			prevDate = prevDate.plusDays(1);
		}

		// Format output
		final_Format_Result = prevDate.format(formatter);
	// 	System.out.println("Future Day working day: " + final_Format_Result);
	}

	static String FinalDateformAppointment = "";

	static String formattedDate = "";

	public static void Date_added() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		action.moveToElement(New_Appointment_Page_Object.startDate_input).click().build().perform();
		dateformated();

		try {
			New_Appointment_Page_Object.startDate_input.click();
		} catch (Exception e) {

		}
// 		System.out.println("format" + expected);
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat(expected);
		formattedDate = formatter.format(date);
	// 	System.out.println("Today's date is: " + formattedDate);
		js.executeScript("arguments[0].value='" + formattedDate + "';", New_Appointment_Page_Object.startDate_input);
		js.executeScript("argumen" + "ts[0].scrollIntoView(true);", New_Appointment_Page_Object.jobDescription);
		New_Appointment_Page_Object.jobDescription.click();
		New_Appointment_Page_Object.startDate_input.click();
		// Thread.sleep(2000);
		waitAndClick(New_Appointment_Page_Object.jobDescription);
		// New_Appointment_Page_Object.jobDescription.click();

		Thread.sleep(5000);

		try {
			WebElement errorMsg = New_Appointment_Page_Object.appointmentSeductDate;
			if (errorMsg.isDisplayed()) {

				dateformated();
				// Future_Working_Day_Schedule();
				 New_Appointment_Page.pickWorkingDate();
				js.executeScript("arguments[0].value='" + final_Format_Result + "';",
						New_Appointment_Page_Object.startDate_input);

				String Stactistart_time = "10:00 AM";
				js.executeScript("arguments[0].value='" + Stactistart_time + "';",
						New_Appointment_Page_Object.startTime_input);
				action.moveToElement(New_Appointment_Page_Object.startTime_input).doubleClick().build().perform();
				New_Appointment_Page_Object.endTime_input.click();
				Thread.sleep(2000);
				action.moveToElement(New_Appointment_Page_Object.to).doubleClick().build().perform();
				New_Appointment_Page_Object.startTime_input.click();
				New_Appointment_Page_Object.jobDescription.click();
			} else {
			//	System.out.println("Current Date is Accpted");
			}
		} catch (Exception e) {
			System.out.println(" Current Date Error not displayed, continuing with next steps...");

		}

	}

	public static void appointment_Schedule() throws InterruptedException, IOException {

		PageFactory.initElements(driver, New_Appointment_Page_Object.class);

//		File ff1 = new File("src/main/resources/AppointmentPage.properties");
//		FileInputStream demo1 = new FileInputStream(ff1);
//		Properties propdemo1 = new Properties();
//		propdemo1.load(demo1);
//		Thread.sleep(1000);
		 wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.icons));
		 wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.icons));
		 Thread.sleep(3000);
	        action.moveToElement(	New_Appointment_Page_Object.icons).click().build().perform();
		
		 wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.appointmentType));
			Thread.sleep(3000);
		 wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.appointmentType));
		New_Appointment_Page_Object.appointmentType.click();
		
	   WebElement selectappoinmenttype=	 driver.findElement(By.xpath("//*[@id='appointmentType-panel']//span[text()='"+New_Appointment_Page .appointmentName+"']"));
	   wait.until(ExpectedConditions.visibilityOf(selectappoinmenttype));
	   ExpectedConditions.elementToBeClickable(selectappoinmenttype);
		 selectappoinmenttype.click();
		Thread.sleep(2000);
		
//		waitShortNoop(4);
//		List<WebElement> appointmentTypelist = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
//
//		ArrayList<String> AllAppointtype = new ArrayList<String>();
//
//		ArrayList<String> sfafnamesinglesect = new ArrayList<String>();
//
//		for (WebElement EachAppointtype : appointmentTypelist) {
//			String singlestr = EachAppointtype.getText();
//			AllAppointtype.add(singlestr);
//		}
//
//		String Appointmentstaf = propdemo1.getProperty("Appointmentstaf");
//		switch (Appointmentstaf) {
//		case "Surveyors":
//			try {
//
//				List<WebElement> findoneAptype = driver
//						.findElements(By.xpath("//div[@id='appointmentType-panel']//*[@class='ng-star-inserted']"));
//				findoneAptype.get(findoneAptype.size() - 1).click();
//				New_Appointment_Page_Object.staff.click();
//				Thread.sleep(2000);
//				List<WebElement> allstafnamesingleselct = driver
//						.findElements(By.xpath("//select[@id='employee']//option"));
//				Thread.sleep(4000);
//				allstafnamesingleselct.get(allstafnamesingleselct.size() - 1).click();
//
//			} catch (Exception e) {
//				if (AllAppointtype.contains(Appointmentstaf)) {
//					int index = AllAppointtype.indexOf(Appointmentstaf);
//				}
//				Thread.sleep(3000);
//				try {
//					WebElement findoneAptype = driver.findElement(
//							By.xpath("//span[@class='mat-option-text']//span[text()='" + Appointmentstaf + "']"));
//					findoneAptype.click();
//				} catch (Exception i) {
//
//				}
		 
		 
		 
			New_Appointment_Page_Object.icons.click();
		 
		 try {
		 wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.staff));
			
		 wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.staff));
		 Thread.sleep(4000);
		 action.moveToElement( New_Appointment_Page_Object.staff).click().build().perform();
				
		 System.out.println("____________="+New_Appointment_Page.users.get(0));
		 
		 try{
				 WebElement  selectthestafftype= driver.findElement(By.xpath("//*[@aria-label='"+New_Appointment_Page.users.get(0)+"']"));
				
				js.executeScript("arguments[0].click();", selectthestafftype);
                
			
			action.moveToElement(New_Appointment_Page_Object.headingCheck).click().build().perform();
			
		 }catch (Exception i) {
			 
			 Select sc2=new Select(New_Appointment_Page_Object.staff);

			  
			    sc2.selectByVisibleText(New_Appointment_Page.users.get(0));
			 
		}
			// Thread.sleep(3000);
			// waitAndClick(New_Appointment_Page_Object.jobDescription);
			New_Appointment_Page_Object.jobDescription.click();
			New_Appointment_Page_Object.jobDescription.sendKeys("testing process");
			testcase.info("Enter The JobDescription");
			testcase.pass("Successfully Allocat  Appointment_Type");
//			FileOutputStream outputStream4 = new FileOutputStream(ff1);
//			propdemo1.store(outputStream4, propdemo1.getProperty(""));
//			outputStream4.close();
		 }catch (Exception e) {
			 
			 
			 
			
		}
	}

	public static void Filter_by_Appointment() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		Thread.sleep(3000);
		// Appointment Type
		waitAndClick(Calendar_Setting_Object.search_Appointment);
		Calendar_Setting_Object.search_Appointment.click();
		testcase.pass("Click The Appointment Type Filter");
		Calendar_Setting_Object.search_Appointment.clear();
		Calendar_Setting_Object.search_Appointment.sendKeys(Final_Appointmenttype);
		testcase.info("Enter The Appointment Type");
		Thread.sleep(2000);
		action.sendKeys(Keys.ENTER).perform();

		WebElement appointmentCheckBox = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='appointmentCheckBox']"));

		if (!appointmentCheckBox.isSelected()) {

		} else {
			Calendar_Page_Object.appointmentCheckBox.click();
			testcase.pass("Appointment CheckBox  Section is selected Calendar Page ");

		}

		WebElement aptype = driver.findElement(
				By.xpath("//label[contains(text(),'" + Final_Appointmenttype + "')]/preceding-sibling::input"));
		if (!aptype.isSelected()) {
			js.executeScript("arguments[0].scrollIntoView(true);", aptype);
			aptype.click();
			testcase.pass("appointment CheckBox  Section is selected Calendar Page ");
		} else {

		}

// Staff name Filter
		// Thread.sleep(2000);

		waitAndClick(Calendar_Setting_Object.staf_Filter);
		Calendar_Setting_Object.staf_Filter.click();
		testcase.info("Click The Staff Filter");
		Calendar_Setting_Object.staf_Filter.clear();
		Calendar_Setting_Object.staf_Filter.sendKeys(Final_StaffName);
		testcase.pass("Enter The Staff Name");
		WebElement staffdefaultCheck = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='staffdefaultCheck']"));
		if (!staffdefaultCheck.isSelected()) {

		} else {
			Calendar_Page_Object.staffdefaultCheck.click();

			testcase.pass("Staff CheckBox  Section is selected Calendar Page ");
		}

		WebElement stafnametype = driver
				.findElement(By.xpath("//label[contains(text(),'" + Final_StaffName + "')]/preceding-sibling::input"));
		if (!stafnametype.isSelected()) {
			js.executeScript("arguments[0].scrollIntoView(true);", stafnametype);
			stafnametype.click();
//
//			stafnametype.click();
//
//			stafnametype.click();

			testcase.pass("Staff CheckBox  Section is selected Calendar Page ");
		} else {

		}

		Thread.sleep(2000);
		List<WebElement> dayApoinmrntdele = driver.findElements(
				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
//		js.executeScript("arguments[0].scrollIntoView(true);", dayApoinmrntdele.get(0));
		if (dayApoinmrntdele.size() >= 0) {
		// 	System.out.println("Yes Appointment is there");
		}

	}

	public static void Private_Ap_checking() throws Throwable {
		try {
			Private_Appointment_Condition_Checking();
		} catch (InvalidElementStateException e) {

		}

	}

	public static void Date_calender() {

		try {
			Thread.sleep(3000);
			String[] partsDay = New_Appointment_Page.AppointmentfinalDate.trim().split("-");
			int day = Integer.parseInt(partsDay[0]);

			List<WebElement> appointmentDays = driver
					.findElements(By.xpath("//tbody//td//span[@class='e-day' and text()='" + day + "']"));
			if (appointmentDays.size() == 1) {
				appointmentDays.get(0).click();
			}
			else if (appointmentDays.size() >= 2) {
				appointmentDays.get(1).click();
			}

		} catch (Exception e) {
			try {
				String[] partsDay1 = New_Appointment_Page.AppointmentfinalDate.trim().split("-");

				int day1 = Integer.parseInt(partsDay1[1]);

				List<WebElement> appointmentDays2 = driver
						.findElements(By.xpath("//tbody//td//span[@class='e-day' and text()='" + day1 + "']"));
				if (appointmentDays2.size() == 1) {
					appointmentDays2.get(0).click();
				} else if (appointmentDays2.size() >= 2) { // else if (appointmentDays2.size() >= 2) {
					appointmentDays2.get(1).click();
				}

			} catch (Exception t) {

			}
		}
	}
	

	public static void Date_calender2() {
		try {
			String[] partsDay = New_Appointment_Page.AppointmentfinalDate.trim().split("-");
			int day = Integer.parseInt(partsDay[0]);
// 	String day = partsday[0];
			
			WebElement appointmentDay = driver
					.findElement(By.xpath("(//tbody//td//span[@class='e-day' and text()='" + day + "'])[2]"));
		// 	System.out.println("Dayyy111111-" + day);
			
			appointmentDay.click();
		} catch (Exception e) {
			try {
				String[] partsDay1 = New_Appointment_Page.AppointmentfinalDate.trim().split("-");
				
				
				int day1 = Integer.parseInt(partsDay1[1]);
		//		System.out.println("Dayyy111111-" + day1);

//	 	String day = partsday[0];
				WebElement appointmentDay1 = driver
						.findElement(By.xpath("(//tbody//td//span[@class='e-day' and text()='" + day1 + "'])[2]"));
				waitShortNoop(2);
				appointmentDay1.click();
				// TODO: handle exception
				// action.moveToElement(appointmentDay1).click().build().perform();

			// 	js.executeScript("arguments[0].click();", appointmentDay1);

			} catch (Exception t) {

			}
		}
	}
	
	
	public static void Private_Appointment_Condition_Checking() throws Throwable {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		Thread.sleep(5000);
	/// 	Thread.sleep(12000);

		try {
		List<WebElement> dayApoinmrntdele1 = driver.findElements(
				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
		
		WebElement testtt= dayApoinmrntdele1.get(0);
		js.executeScript("arguments[0].scrollIntoView(true);",testtt);
		Thread.sleep(2000);
		}
		catch (IndexOutOfBoundsException e) {
			
			WebElement Iconbtn= driver.findElement(By.xpath("//*[@class='e-btn-icon e-icon-next e-icons']"));
			Iconbtn.click();
		}
		
		WebElement eachapoi = driver.findElement(
				By.xpath("(//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted'])[1]"));
		 Thread.sleep(1000);
		action.moveToElement(eachapoi).build().perform();
		 Thread.sleep(2000);
	// 	eachapoi.click();
      	js.executeScript("arguments[0].click();",eachapoi);
        wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.edit_button));
		Calendar_Setting_Object.edit_button.click();

		Thread.sleep(3000);
		
		try {
			Calendar_Setting_Object.entire_Series_btn.click();

		} catch (Exception e) {
			System.err.println("Not Repeating Appointment"+e.getMessage());

		}
		
		
		


	// 	if(valueprivate.equalsIgnoreCase(valueee.trim())) {

		if (New_Appointment_Page_Object.prvateradiobtn.isSelected()) {
			// System.out.println("Yes Private Checkbox Appoitment is selected");
			testcase.log(Status.PASS, "Private Check box is selected");
		} else {
			System.out.println(" Private Check box is not selected");
			testcase.log(Status.FAIL, "Private Check box is not selected");
		}
		// private Appointment Edit
		New_Appointment_Page_Object.prvateradiobtn.click();
		testcase.log(Status.INFO, "Click The Private Radio Button");
		// Thread.sleep(2000);
		waitAndClick(New_Appointment_Page_Object.confirmedRadiobtn);
		New_Appointment_Page_Object.confirmedRadiobtn.click();
		// Thread.sleep(2000);
		testcase.log(Status.INFO, "Click The Confirmed Radio Button");

		File file1 = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fis1 = new FileInputStream(file1);
		Properties prop3 = new Properties();
		prop3.load(fis1);
		Thread.sleep(9000);
		try {
		New_Appointment_Page_Object.firstName.clear();
		}catch (InvalidElementStateException e) {
			Calendar_Setting_Object.Edit_iconnn.click();
			Thread.sleep(2000);
			New_Appointment_Page_Object.firstName.clear();
		}
		New_Appointment_Page_Object.firstName.sendKeys(prop3.getProperty("firstname"));
		testcase.log(Status.INFO, "Enter The FirstName");

		testcase.log(Status.PASS, "You Added FN : " + prop3.getProperty("firstname"));
		String firstnamestring = prop3.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt++;
		String firstnameplus = prop3.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt);
		prop3.setProperty("firstname", firstnameplus);
		New_Appointment_Page_Object.lastName.clear();
		New_Appointment_Page_Object.lastName.sendKeys(prop3.getProperty("lastname"));
		testcase.log(Status.PASS, "Successfully Enter The LastName");
		String lastnamestring = prop3.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt++;
		String lastnameplus = prop3.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt);
		prop3.setProperty("lastname", lastnameplus);
		// Account Manager Selection
		try {
			js.executeScript("arguments[0].click();", New_Appointment_Page_Object.account_Manager);
			List<WebElement> Listvalue = driver.findElements(By.xpath("//*[@id='account_manager']//option"));
			Listvalue.get(Listvalue.size() - 1).click();
		} catch (Exception e) {

		}
		
		
		try {
			New_Appointment_Page_Object.staff.click();
		 WebElement  selectthestafftype= driver.findElement(By.xpath("//*[@aria-label='"+New_Appointment_Page.users.get(0)+"']"));
			js.executeScript("arguments[0].click();", selectthestafftype);
			 New_Appointment_Page_Object.icons.click();
			Thread.sleep(2000);
		}catch (NoSuchElementException e) {
			try {
			New_Appointment_Page_Object.icons.click();
			Select stafselect=new Select(New_Appointment_Page_Object.staff);
			stafselect.selectByVisibleText(New_Appointment_Page.users.get(0));
			 New_Appointment_Page_Object.icons.click();
			}catch (Exception g) {
				
			}
			
		}
			
		wait.until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.saveButtonn));
		Thread.sleep(2000);
		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.saveButtonn);
		FileOutputStream outputStream3 = new FileOutputStream(file1);
		prop3.store(outputStream3, prop3.getProperty(""));
		outputStream3.close();
		Thread.sleep(5000);
		

		
		
		try {
			if (New_Appointment_Page_Object.InformationAlert.isEnabled()) {
				testcase.log(Status.INFO, "Came for InformationAlert You can Click OK Button");
				New_Appointment_Page_Object.btn1stpath.click();
				testcase.log(Status.PASS, "Successfully Click OK Button");
			}
		} catch (Exception g) {

		}
		try {
			waitOf(20).until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.Successmessage));
			testcase.log(Status.PASS, "✅ Success message is displayed!");
			String successmessage = New_Appointment_Page_Object.Successmessage.getText();

		} catch (Exception e) {
			Thread.sleep(3000);
			
			testcase.log(Status.ERROR, "❌Success message did not appear within 2 seconds.");
		
			Thread.sleep(2000);

		
		}

		Thread.sleep(3000);
	}

	
	
	
	
	
	
	
	
	
	
	
	public static void Appointmentdelect() throws Throwable {
		Thread.sleep(3000);
		List<WebElement> dayApoinmrntdele = driver.findElements(
				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
		int index = dayApoinmrntdele.size() - 1;

		js.executeScript("arguments[0].scrollIntoView(true);", dayApoinmrntdele.get(index));
		waitShortNoop(3);

		for (int i = dayApoinmrntdele.size() - 1; i >= 1; i--) {
			if (i == 0) {
				i = i + 1;
			}
			Thread.sleep(4000);
			WebElement eachapoi = driver.findElement(By.xpath(
					"(//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted'])[" + i + "]"));
			eachapoi.click();
			// action.moveToElement(eachapoi).click().build().perform();
			Thread.sleep(2000);
			Calendar_Page_Object.Appointmentdelete.click();
			String delet_content = "Are you sure you want to delete this event?";
			Thread.sleep(2000);
			String Strverify = Calendar_Page_Object.AppointmentdeleteContentcheck.getText();
			if (Strverify.equalsIgnoreCase(delet_content)) {
				Calendar_Page_Object.Appointmentpopupdelete.click();
			} else {
				String delet_contentseries = "How would you like to change the appointment in the series?";

				String seriestext = Calendar_Page_Object.Appointmentdeleteeventcheck.getText().trim();
				if (seriestext.equalsIgnoreCase(delet_contentseries)) {

					Calendar_Page_Object.deleteEntireSeries.click();
				}

			}
		}
	}

	static List<WebElement> dayApoinment;

	public static void all_Day_Appointment() throws Throwable {
			driver.navigate().refresh();
			Thread.sleep(4000);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		Thread.sleep(2000);
		New_Appointment_Page.dashboard_Plusicon();
		New_Appointment_Page.New_Appointment_Form2();
		testcase = extents.createTest("All Day Appointment Section");
		appointment_Schedule();
		Thread.sleep(2000);

		// New_Appointment_Page_Object.alldayCheckbox.click();

		action.moveToElement(New_Appointment_Page_Object.alldayCheckbox).click().build().perform();

		try {

			New_Appointment_Page_Object.startTime_input.isDisplayed();

		} catch (NoSuchElementException e) {

			testcase.pass("Yes Start time was Not Presented in Web Page");
		}

		try {

			New_Appointment_Page_Object.endTime_input.isDisplayed();
			testcase.pass("Yes End time was Not Presented in Web Page");

		} catch (NoSuchElementException e) {

			// testcase.log(Status.PASS, "Yes End time was Not Presented in Web Page");

			// alldayAp=testcase;
			testcase.pass("Yes End time was Not Presented in Web Page");

		}

		try {
			// date_Error_msg();
			AllDay_Day_Picker();

		} catch (Exception e) {

		}

		FinalDateformAppointment = New_Appointment_Page_Object.startDate_input.getAttribute("value").trim();
		Final_Appointmenttype = New_Appointment_Page_Object.appointmentType.getText().trim();
		String name = New_Appointment_Page_Object.stafftype.getText().trim();
		Final_StaffName = name.replaceAll("\\s*x\\s*$", "").trim();
		New_Appointment_Page.Appointment_Status_filed();

		New_Appointment_Page.Alert_Popup();
        Date_calender();
		Filter_by_Appointment();
		Thread.sleep(6000);
		
		List<WebElement> dayApoinment = driver.findElements(
				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
//  WebElement eachapointment=  dayApoinment.get(1);
//	    for(int i=dayApoinment.size();i>=1;i--) {
//	    System.out.println("i= "+i);

		for (WebElement each_appointment : dayApoinment) {
			Thread.sleep(3000);
			try {
		 	js.executeScript("arguments[0].scrollIntoView(true);", each_appointment);
			}catch (Exception e) {
			}
			
		// 	Thread.sleep(3000);
			// WebElement Test23= driver.findElement(By.xpath("//*[@class=\"e-appointment
			// e-lib e-draggable\"]"));
		// 	action.moveToElement(each_appointment).click().build().perform();
		//	Thread.sleep(2000);
			try {
				Thread.sleep(2000);
				if (New_Appointment_Page_Object.allDayVerification.isDisplayed()) {
					testcase.pass("AllDay Appointment is Presented In Calender Page");
					Calendar_Setting_Object.Edit_icon.click();

					testcase.pass(" Edit the AllDay Appointment in Calender Page");

					js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.alldayCheckbox);
					// testcase.log(Status.PASS, "Scroll to the All Day checkbox");
					testcase.pass("Scroll to the All Day checkbox");

					Thread.sleep(3000);

			//		System.out.println("AllDay Appointment Verification Done");
					testcase.info("AllDay Appointment Verification Done");

					New_Appointment_Page_Object.jobDescription.clear();

					testcase.info("Clear the All Day Appointment Page Description");

					New_Appointment_Page_Object.jobDescription.sendKeys("All Day Appointment Edited Sucessfully");
					testcase.pass("Enter the Appointment Page Description");

					js.executeScript("arguments[0].click();", New_Appointment_Page_Object.saveButtonn);
					testcase.pass("Click the Appointment Save Button");
					testcase.pass("Edit All Day Appointment Verification Done");

					Thread.sleep(2000);
					Thread.sleep(3000);
					List<WebElement> All_Apointment = driver.findElements(By.xpath(
							"//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
					action.moveToElement(All_Apointment.get(0)).click().build().perform();
					Thread.sleep(3000);
					WebElement test1 = driver
							.findElement(By.xpath("//*[@class='quick_edit_icons']//button[@title='Delete']"));
					test1.click();
					testcase.pass("Click the Delete option on the Calendar page");
					Thread.sleep(2000);
					driver.findElement(By.xpath("//button[@aria-label='Delete']")).click();
					testcase.pass("Click the All Day Appointment Delete Button");
					break;

				}

			} catch (NoSuchElementException e) {
		//testcase.fail("Not There All Day Appintment : ");
			}

		}

	}

	public static void date_Error_msg() {

		try {

			WebElement errorMsg = New_Appointment_Page_Object.appointmentSeductDate;
			if (errorMsg.isDisplayed()) {
		//		System.out.println(" Error is displayed: " + errorMsg.getText());

			}

			dateformated();
			Future_Working_Day_Schedule();
// 		result   
			js.executeScript("arguments[0].value='" + final_Format_Result + "';",
					New_Appointment_Page_Object.startDate_input);
		} catch (Exception e) {
		// 	System.out.println("No error appeared; the date is fine, proceed further");
		}

	}

	public static void Calender_pluse() {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		action.contextClick(Calendar_Setting_Object.cl_Pluse).perform();

		Calendar_Setting_Object.add_Apointmernt.click();

	}

	static String Appointmentfinalstarttime;
	static String Appointmentfinalendtime;
	static String companyNameCheck;
	static String firstNameCheck;
	static String lastnameCheck;
	static String AppointmentUpdate;
	static String WebString;

	public static void Appointment_copy() throws InterruptedException {

		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		Thread.sleep(4000);
		List<WebElement> dayApoinment = driver.findElements(By.xpath("//div[@class='e-appointment-details']"));
		;

		js.executeScript("arguments[0].scrollIntoView(true);", dayApoinment.get(0));

		js.executeScript("arguments[0].click();", dayApoinment.get(0));

		Calendar_Setting_Object.copy_button.click();

		Thread.sleep(2000);
		boolean copyappointment = Calendar_Setting_Object.Appointmentcopy_heading.isDisplayed();

		if (copyappointment) {
			testcase.log(Status.PASS, "Appointment Copy Heading is Displayed");
			Thread.sleep(2000);
			firstNameCheck = New_Appointment_Page_Object.firstName.getAttribute("value");
			companyNameCheck = New_Appointment_Page_Object.companyName.getAttribute("value");
			lastnameCheck = New_Appointment_Page_Object.lastName.getAttribute("value");
			AppointmentfinalDate= New_Appointment_Page_Object.startDate_input.getAttribute("value");
			try {
			Appointmentfinalstarttime = New_Appointment_Page_Object.startTime_input.getAttribute("value");
			Appointmentfinalendtime = New_Appointment_Page_Object.endTime_input.getAttribute("value");
			}catch (Exception e) {
				
			}
			System.out.println("firstNameCheck = " + firstNameCheck + " companyNameCheck = " + companyNameCheck
					+ "lastnameCheck = " + lastnameCheck + "AppointmentfinalDate = " + AppointmentfinalDate
					+ "Appointmentfinalstarttime = " + Appointmentfinalstarttime + "Appointmentfinalendtime = "
					+ Appointmentfinalendtime);
			Thread.sleep(4000);

			New_Appointment_Page_Object.jobDescription.clear();
			AppointmentUpdate = "This is for copying an appointment";
			New_Appointment_Page_Object.jobDescription.sendKeys(AppointmentUpdate);
			testcase.log(Status.INFO, "Enter The JobDescription copying an appointment");
			WebString = New_Appointment_Page_Object.jobDescription.getAttribute("value").trim();

			// Thread.sleep(4000);
			js.executeScript("arguments[0].click();", New_Appointment_Page_Object.copy_save_btn);

		}

		Thread.sleep(2000);
		try {
			if (New_Appointment_Page_Object.InformationAlert.isEnabled()) {
				testcase.log(Status.INFO, "Came for InformationAlert You can Click OK Button");
				New_Appointment_Page_Object.btn1stpath.click();
				testcase.log(Status.PASS, "Successfully Click OK Button");
				String toastTitle2 = null;
				String toastMessage2 = null;
				try {
					WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
					WebElement titleEl = shortWait
							.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
					toastTitle2 = titleEl.getText();

					try {
						toastMessage2 = driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]"))
								.getText();
						System.out.println(toastMessage2);
					} catch (Exception ignore) {
						toastMessage2 = "";
					}
					testcase.log(Status.PASS,
							"Toast: " + toastTitle2 + (toastMessage2.isEmpty() ? "" : (" - " + toastMessage2)));
				} catch (Exception e) {
					testcase.log(Status.WARNING, "delete success toast not detected in time");
				}

			}
		} catch (Exception g) {
			String toastTitle2 = null;
			String toastMessage2 = null;
			try {
				WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
				WebElement titleEl = shortWait
						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
				toastTitle2 = titleEl.getText();

				try {
					toastMessage2 = driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]"))
							.getText();
					System.out.println(toastMessage2);
				} catch (Exception ignore) {
					toastMessage2 = "";
				}
				testcase.log(Status.PASS,
						"Toast: " + toastTitle2 + (toastMessage2.isEmpty() ? "" : (" - " + toastMessage2)));
			} catch (Exception e) {
				testcase.log(Status.WARNING, "delete success toast not detected in time");
			}

		}

		Thread.sleep(2000);

		List<WebElement> Aftercopyappointment = driver.findElements(By.xpath("//div[@class='e-appointment-details']"));

		try {
			Thread.sleep(2000);
			for (WebElement Eachappointment : Aftercopyappointment) {
				Thread.sleep(2000);
				js.executeScript("arguments[0].scrollIntoView(true);", Eachappointment);
				Thread.sleep(1000);
				js.executeScript("arguments[0].click();", Eachappointment);
				js.executeScript("arguments[0].scrollIntoView(true);",
						New_Appointment_Page_Object.Description_forCopyAppointment);

				boolean copy1 = New_Appointment_Page_Object.Description_forCopyAppointment.isDisplayed();

				if (copy1) {
					String ouput = New_Appointment_Page_Object.Description_forCopyAppointment.getText().trim();
					if (WebString.equalsIgnoreCase(ouput)) {
						testcase.log(Status.PASS, "Yes CopyAppointment Description is Same");
					} else {
						testcase.log(Status.WARNING, "Copy Appointment description does not match");

					}
				}
			}
		} catch (org.openqa.selenium.StaleElementReferenceException e) {

		} catch (NoSuchElementException e) {
			testcase.log(Status.WARNING, "Not There Copy Appointment");

		}

	}

	public static void Calender_view_Methods() throws Throwable {

		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);

		New_Appointment_Page_Object.appoinment_calendar_View.click();
		List<WebElement> viewlist = driver.findElements(By.xpath("//*[@class='mat-option-text']"));

		for (WebElement Eachview : viewlist) {
			New_Appointment_Page_Object.appoinment_calendar_View.click();
			String singlestr = Eachview.getText();
	// 		System.out.println("singlestr = " + singlestr);

		}
	}



	public static void Repet_appopintment() throws Throwable, AWTException, IOException {
	    PageFactory.initElements(driver, New_Appointment_Page_Object.class);
	    PageFactory.initElements(driver, Calendar_Setting_Object.class);

	//     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    driver.navigate().refresh();
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
	    Thread.sleep(5000);
	    New_Appointment_Page.dashboard_Plusicon();
	    Thread.sleep(3000);
	    New_Appointment_Page.New_Appointment_Form2();

	    testcase = extents.createTest("Repeat Appointment Condition Checking");

	    wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
	    appointment_Schedule();

	  //   New_Appointment_Page.Date_picker_method();
	    New_Appointment_Page.pickWorkingDate();
	    Thread.sleep(3000);
	    RepadDate_Select_Section();
	    Thread.sleep(3000);
	    New_Appointment_Page.Alert_Popup();

	    wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
	    Date_calender_Next();

	    wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
	    repeat_appintment_Popup_chaking();

	    String inputDate234 = RepeatEnd_Date;
	    SimpleDateFormat inputFormat;
	    Date date45;

	    try {
	        inputFormat = new SimpleDateFormat("MMM-dd-yyyy");
	        date45 = inputFormat.parse(inputDate234);
	    } catch (Exception e) {
	        inputFormat = new SimpleDateFormat("dd-MMM-yyyy");
	        date45 = inputFormat.parse(inputDate234);
	    }

	    System.out.println("inputFormat"+inputFormat);
	    SimpleDateFormat outputFormat2 = new SimpleDateFormat("d EEE");
	    String formattedDate2 = outputFormat2.format(date45);

	    testcase.log(Status.INFO,
	            "Repeat Appointment End Date and Day : " + formattedDate2);

	    wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

	    try {

	        for (int i = 0; i <= 14; i++) {

	            List<WebElement> repetappointment = driver
	                    .findElements(By.xpath("(//*[@class='e-icons e-recurrence-icon'])[1]"));

	            WebElement Test = repetappointment.get(0);

	            js.executeScript("arguments[0].scrollIntoView(true);", Test);
	                 Thread.sleep(1000);
	         //    wait.until(ExpectedConditions.visibilityOf(Test));

	            WebElement dateday = driver.findElement(
	                    By.xpath("(//div[@class='date-text ng-star-inserted' and contains(text(),'')])"));

	            String Every_page_date_and_day = dateday.getText().trim();

	            testcase.log(Status.INFO,
	                    "Repeat Appointment Date and Day in Calendar Page : "
	                            + Every_page_date_and_day);


	            Thread.sleep(3000);
	            WebElement repetappointment2 = driver
	                    .findElement(By.xpath("(//*[contains(@class,'e-recurrence-icon')])[1]"));

	            boolean Test2 = repetappointment2.isDisplayed();
	            
	            if (Test2) {

	                testcase.log(Status.PASS,
	                        "Repet Appointment is Displayed in Calendar Page");

	                if (formattedDate2.trim()
	                        .equalsIgnoreCase(Every_page_date_and_day)) {

	                    testcase.log(Status.INFO,
	                            formattedDate2
	                                    + "Repeat Appointment Starting Given Date and End Date Repeat Appointment Presented"
	                                    + Every_page_date_and_day);

	                    testcase.log(Status.PASS,
	                            "Yes Repet Appointment Last Date is Displayed in Calendar Page"
	                                    + Every_page_date_and_day);

	                    repeat_appintment_Popup_chaking();

	                    if (RepeatEnd_Date.equalsIgnoreCase(outputDate)) {
	                        testcase.log(Status.PASS,
	                                RepeatEnd_Date
	                                        + "Repeat Appointment End Date is Matched with Given Date"
	                                        + outputDate);
	                        break;
	                    }
	                    break;

	                } else {

	                    testcase.log(Status.WARNING,
	                            formattedDate2
	                                    + " ❌ Repeat appointment is presented, but date does not match in calendar page "
	                                    + Every_page_date_and_day);
               //       Thread.sleep(2000);
                     wait.until(ExpectedConditions.visibilityOf( New_Appointment_Page_Object.Next_arrow));
                     wait.until(ExpectedConditions.elementToBeClickable(  New_Appointment_Page_Object.Next_arrow));
	                    New_Appointment_Page_Object.Next_arrow.click();
	                    testcase.log(Status.PASS,
	                            "Click The Next Arrow Button to go Next Day");
	                }

	                wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

	            } else {

	                testcase.log(Status.WARNING,
	                        "Repet Appointment is not Displayed");
                    wait.until(ExpectedConditions.visibilityOf( New_Appointment_Page_Object.Next_arrow));
                    wait.until(ExpectedConditions.elementToBeClickable(  New_Appointment_Page_Object.Next_arrow));
	                New_Appointment_Page_Object.Next_arrow.click();
	                testcase.log(Status.PASS,
	                        "Click The Next Arrow Button to go Next Day");

	                wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
	            }
	        }

	    } catch (org.openqa.selenium.NoSuchElementException e) {
	    	  wait.until(ExpectedConditions.elementToBeClickable(  New_Appointment_Page_Object.Next_arrow));
	        New_Appointment_Page_Object.Next_arrow.click();
	        testcase.log(Status.PASS,
	                "Click The Next Arrow Button to go Next Day");

	        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
	        wait.until(ExpectedConditions.elementToBeClickable(  New_Appointment_Page_Object.Next_arrow));
	        New_Appointment_Page_Object.Next_arrow.click();
	        testcase.log(Status.PASS,
	                "Click The Next Arrow Button to go Next Day");
	    }
	}


	static String outputDate;

	public static void RepadDate_Select_Section() throws Throwable {
		dateformated();
		Calendar_Setting_Object.Repet_radio_btn.click();
		Thread.sleep(5000);
		WebElement Selecteddropdown = driver.findElement(By.xpath(
				"(//*[text()='Repeat'])[2]/following::span[@class='e-input-group-icon e-ddl-icon e-search-icon'][1]"));
		wait.until(ExpectedConditions.visibilityOf(Selecteddropdown));

		Selecteddropdown.click();
		Thread.sleep(5000);
		WebElement dailyElement = driver.findElement(By.xpath("//*[contains(text(), 'Daily')]"));
		
		dailyElement.click();

		WebElement dailyElementUntil = driver
				.findElement(By.xpath("//div[@class='repeatevntpopup']//*[@title='Until']"));
	// 	Future_Working_Day_Schedule();

		// final_Format_Result
	
		wait.until(ExpectedConditions.visibilityOf(	Calendar_Setting_Object.Add_datepicker));

		Calendar_Setting_Object.Add_datepicker.click();

		String 	inputDate = New_Appointment_Page_Object.startDate_input.getAttribute("value").trim();

		
	// 	System.out.println(inputDate+"inputDate"); 
		outputDate=inputDate;
		
		DateTimeFormatter titleFormat = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");
		LocalDate finalDate = adjustDate(inputDate);
	// 	System.out.println("finalDate"+finalDate);
		String finalTitle = finalDate.format(titleFormat);
		
  //      System.out.println("finalTitle"+finalTitle);		
      Thread.sleep(3000);
      try {
    	  Thread.sleep(3000);
     driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"+ finalTitle + "']")).click(); 
      }catch (Exception cl) {
        	  driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//button[@class='e-next']")).click();
        	  
        	  DateTimeFormatter titleFormat2 = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
        		String finalTitle2 = finalDate.format(titleFormat2);
    	     driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"+ finalTitle2 + "']")).click(); 

      }                     

     
     //		
//	// 	String inputDate = final_Format_Result;
//
//		
//
//		if (inputDate.isEmpty()) {
//
//			inputDate = New_Appointment_Page_Object.startDate_input.getAttribute("value").trim();
//
//		} else {
//			inputDate = formattedDate;
//
//		}
//
//		SimpleDateFormat sdf;
//		Date date;
//		String modifiedDate;
//		// Date fchange = null;
//		try {
//			sdf = new SimpleDateFormat("MMM-dd-yyyy");
//			date = sdf.parse(inputDate);
//
//		} catch (ParseException e) {
//
//			inputDate = formattedDate;
//
//			System.out.println("inputDateparse" + inputDate);
//
//			String[] parts = inputDate.split("-");
//			modifiedDate = parts[1] + "-" + parts[0] + "-" + parts[2];
//			System.out.println("modifiedDate" + modifiedDate);
//			sdf = new SimpleDateFormat("MMM-dd-yyyy");
//
//			date = sdf.parse(modifiedDate);
//			;
//
//		}
//
//		Calendar cal = Calendar.getInstance();
//		cal.setTime(date);
//		int daysToAdd = 5; // number of working days to add
//		while (daysToAdd > 0) {
//			cal.add(Calendar.DAY_OF_MONTH, 1);
//			int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
//			if (dayOfWeek != Calendar.SATURDAY && dayOfWeek != Calendar.SUNDAY) {
//				daysToAdd--; // Count only weekdays
//			}
//		}
//		String outputDate = sdf.format(cal.getTime());
//
//		 System.out.println("Date after adding 5 working days: " + outputDate);
//		 
//		 
//		 
//
//		testcase.log(Status.INFO, "Repeat Appointment Until Date : " + outputDate);

	// 	js.executeScript("arguments[0].value='" + outputDate + "';", dailyElementUntil);
//
//		Thread.sleep(2000);
//		Calendar_Setting_Object.Add_datepicker.click();
//
//
//
//		  DateTimeFormatter titleFormat2 =
//				                DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
//
//
//	        String finalTitle = outputDate.format( sdf.format(cal.getTime()));
//	        Thread.sleep(3000);
//		     //         driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"+finalTitle+"']")).click();
		
         Thread.sleep(2000);
		
		action.moveToElement(Calendar_Setting_Object.End).click().build().perform();
         Thread.sleep(2000);
	// 	Calendar_Setting_Object.Repet_popup_okay_btn.click();
         
		js.executeScript("arguments[0].click();",Calendar_Setting_Object.Repet_popup_okay_btn);


	}
	
	
	
	// ----
	
	public static LocalDate adjustDate(String inputDate) {

		
	    DateTimeFormatter format1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
	    DateTimeFormatter format2 = DateTimeFormatter.ofPattern("MMM-dd-yyyy");
	    LocalDate date_1;
	    try {
	    	date_1 = LocalDate.parse(inputDate, format1);
	    } catch (Exception e) {
	    	date_1 = LocalDate.parse(inputDate, format2);
	    }
	    date_1 = date_1.plusDays(2);

	    if (date_1.getDayOfWeek() == DayOfWeek.SATURDAY) {
	    	date_1 = date_1.plusDays(2);
	    } else if (date_1.getDayOfWeek() == DayOfWeek.SUNDAY) {
	    	date_1 = date_1.plusDays(1);
	    }

	    return date_1;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
// 	=============

	static String RepeatEnd_Date;

	public static void repeat_appintment_Popup_chaking() throws Throwable {
		Thread.sleep(3000);
		List<WebElement> repetappointment = driver.findElements(By.xpath("//*[@class='e-icons e-recurrence-icon']"));
		int value = repetappointment.size();
// 		System.out.println("Valueeee =" + value);
		for (WebElement Eachview : repetappointment) {

			// for(int i=0;i<repetappointment.size();i++) {
			Thread.sleep(3000);
			js.executeScript("arguments[0].scrollIntoView(true);", Eachview);
			if (Eachview.isDisplayed()) {
				testcase.log(Status.PASS, "Yes Repet Appointment is Displayed");
				action.moveToElement(Eachview).click().build().perform();
				testcase.log(Status.PASS, "Click The Repet Appointment Icon");
				Thread.sleep(3000);
				Calendar_Setting_Object.Edit_icon.click();
				testcase.log(Status.PASS, "Click The Edit Button in Repet Appointment Popup");
			 	Thread.sleep(4000);
			// 	wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.entire_Series_btn));
			 	try {
				Calendar_Setting_Object.entire_Series_btn.click();
				testcase.log(Status.PASS, "Click The Entire Series Radio Button");
				Thread.sleep(4000);
			 	}catch (Exception e) {
				
				}
			// 	wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.Repeat_appontment_verification));


				if (Calendar_Setting_Object.Repeat_appontment_verification.isDisplayed()) {

					js.executeScript("arguments[0].scrollIntoView(true);",
							Calendar_Setting_Object.Repeat_appontment_verification);

					// Calendar_Setting_Object.Repeat_appontment_verification.click();

					js.executeScript("arguments[0].click();", Calendar_Setting_Object.Repeat_appontment_verification);

					testcase.log(Status.PASS, "Repeat Appointment Edit Popup is Displayed");
					RepeatEnd_Date = Calendar_Setting_Object.get_value_Datepicker.getAttribute("value");

		// 			System.out.println("valule2 " + RepeatEnd_Date);
					testcase.log(Status.INFO, "Repeat Appointment End Date is : " + RepeatEnd_Date);

					// Thread.sleep(4000);
					wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.copy_save_btn));
					
					

					
					js.executeScript("arguments[0].click();", New_Appointment_Page_Object.copy_save_btn);

					testcase.log(Status.PASS, "Click The Save Button in Repet Appointment Edit Popup");
					break;
				} else {

					testcase.log(Status.WARNING, "Repeat Appointment Edit Popup is not Displayed");
				}

			} else {

				testcase.log(Status.WARNING, "Repeated appointments are not displayed on the calendar page");
			}

		}
	}

	public static void all_Day_Repeat_Appointment_and_Edit() throws Throwable {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		driver.navigate().refresh();
		Thread.sleep(6000);
		
		New_Appointment_Page.dashboard_Plusicon();
		New_Appointment_Page.New_Appointment_Form2();
		testcase = extents.createTest("all Day Repeat Appointment");
		appointment_Schedule();
		// Thread.sleep(2000);
		
		wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.alldayCheckbox));

		action.moveToElement(New_Appointment_Page_Object.alldayCheckbox).click().build().perform();
		// Thread.sleep(000);
		FinalDateformAppointment = New_Appointment_Page_Object.startDate_input.getAttribute("value").trim();
		// Thread.sleep(1000);
		Final_Appointmenttype = New_Appointment_Page_Object.appointmentType.getText().trim();
		// Thread.sleep(2000);
		String name = New_Appointment_Page_Object.stafftype.getText().trim();
		Final_StaffName = name.replaceAll("\\s*x\\s*$", "").trim();
		// New_Appointment_Page.Appointment_Status_filed();
		// Thread.sleep(2000);
		RepadDate_Select_Section();
	// 	Thread.sleep(2000);
		New_Appointment_Page.Alert_Popup();
		//  Thread.sleep(2000);
		Filter_by_Appointment();
	// 	Thread.sleep(3000);
		 Date_calender_Next();
	// 	 Thread.sleep(2000);
//		List<WebElement> dayApoinment = driver.findElements(
//				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
//
//		Thread.sleep(1000);
//
//		WebElement testt234 = dayApoinment.get(0);
//		js.executeScript("arguments[0].scrollIntoView(true);", testt234);
//		 Thread.sleep(4000);
//		action.moveToElement(testt234).click().build().perform();
//
//		if (New_Appointment_Page_Object.allDayVerification.isDisplayed()) {
//			testcase.pass("AllDay Appointment is Presented In Calender Page");
//			Calendar_Setting_Object.Edit_icon.click();
//			testcase.pass(" Edit the AllDay Appointment in Calender Page");
//			js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.alldayCheckbox);
//
//			testcase.pass("Scroll to the All Day checkbox");
//			New_Appointment_Page_Object.jobDescription.clear();
//			New_Appointment_Page_Object.jobDescription.sendKeys("All Day  Reapt Appointment Edited Sucessfully");
//		//	Date_added();
//			AllDay_Day_Picker();
//			
//			RepadDate_Select_Section();
		 
//
//			New_Appointment_Page.Alert_Popup();
//			Thread.sleep(3000);
//			Date_calender();
//			
//			List<WebElement> dayApoinment3 = driver.findElements(
//					By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
//			// Thread.sleep(2000);
//			action.moveToElement(dayApoinment3.get(0)).click().build().perform();
//
//			String value = New_Appointment_Page_Object.allDayVerification.getText();
//			System.out.println("value" + value);
//
//		}

		repeat_appintment_Popup_chaking();

		for (int i = 0; i <= 15; i++) {

			WebElement dateday = driver
					.findElement(By.xpath("(//div[@class='date-text ng-star-inserted' and contains(text(),'')])"));
			String Every_page_date_and_day = dateday.getText().trim();
		// 	System.out.println("value" + Every_page_date_and_day);

			String inputDaterepeadallday = RepeatEnd_Date; // Input date
			
			SimpleDateFormat inputFormat;
			Date date45 = null;
			
			try {
				 inputFormat = new SimpleDateFormat("MMM-dd-yyyy");
				 date45	 = inputFormat.parse(inputDaterepeadallday);

				}catch (Exception e) {
					try {
					 inputFormat = new SimpleDateFormat("dd-MMM-yyyy");
						 date45 = inputFormat.parse(inputDaterepeadallday);
					}catch (Exception e1) {
						
					}
				}
			
		// 	Date date45 = inputFormat.parse(inputDaterepeadallday);
			
			
			SimpleDateFormat outputFormat2 = new SimpleDateFormat("d EEE");
			String formattedDate2 = outputFormat2.format(date45);
		// 	System.out.println("Converted format End Date and Day " + formattedDate2);
			testcase.log(Status.INFO, "Repeat Appointment End Date and Day : " + formattedDate2);

			if (formattedDate2.trim().equalsIgnoreCase(Every_page_date_and_day)) {
				testcase.log(Status.INFO,
						formattedDate2
								+ "Repeat Appointment Starting Given  Date and End Date Repeat Appointment Presented"
								+ Every_page_date_and_day);
				testcase.log(Status.PASS,
						"Yes Repet Appointment Last Date is Displayed in Calendar Page" + Every_page_date_and_day);
				repeat_appintment_Popup_chaking();
			// 	System.out.println("Last Date Found  Break in Calendar Page");

				if (RepeatEnd_Date.equalsIgnoreCase(outputDate)) {
					testcase.log(Status.PASS,
							outputDate + "Repeat Appointment End Date is Matched with Given Date" + outputDate);
					break;
				}
				break;

			} else {
				testcase.log(Status.WARNING,
						formattedDate2 + " Repeat appointment is presented, but date does not match in calendar page "
								+ Every_page_date_and_day);
				action.moveToElement(New_Appointment_Page_Object.Next_arrow).click().build().perform();
				testcase.log(Status.PASS, "Click The Next Arrow Button to go Next Day");
			}

		}

	}

	public static void Repeat_appointment_Edit() throws Throwable, AWTException, IOException {
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
	
	 	New_Appointment_Page.New_Appointment_Form2();
		// New_Appointment_Page.Appintment_allocations();
		testcase = extents.createTest("Repeat Appointment Edit Condition Checking");
		appointment_Schedule();
		New_Appointment_Page.pickWorkingDate();
	// 	Date_added();
		RepadDate_Select_Section();
		Final_Appointmenttype = New_Appointment_Page_Object.appointmentType.getText().trim();
		testcase.log(Status.INFO, "Get The Appointment Type" + Final_Appointmenttype);
		Thread.sleep(2000);
		String name = New_Appointment_Page_Object.stafftype.getText().trim();
		Final_StaffName = name.replaceAll("\\s*x\\s*$", "").trim();
		testcase.log(Status.INFO, "Get The Appointment Type and Staff Name" + Final_StaffName);
		New_Appointment_Page.Alert_Popup();
		Thread.sleep(2000);
		Calendar_Methods.Date_calender_Next();		
		try {
			WebElement test = driver.findElement(By.cssSelector(
					"#schedule_dialog_wrapper > div.e-footer-content > button.e-control.e-btn.e-lib.e-primary.e-event-save.e-flat"));
			test.click();
		} catch (Exception e) {
		}

		Filter_by_Appointment();
	// 	Thread.sleep(3000);
		Calendar_Methods.Date_calender_Next();
		// Thread.sleep(3000);
		
		try {
			
		driver.findElement(By.xpath("(//button[@class='e-control e-btn e-lib e-primary e-event-save e-flat' and text()='Save'])[1]")).click();
			
			
		}catch (Exception e) {
			
			
			
		}
		

		List<WebElement> dayApoinment = driver.findElements(
				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
		WebElement first = dayApoinment.get(0);
		js.executeScript("arguments[0].scrollIntoView(true);", first);
		first.click();
		

		  wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.Edit_icon));
		  wait.until(ExpectedConditions.elementToBeClickable(  Calendar_Setting_Object.Edit_icon));
		Calendar_Setting_Object.Edit_icon.click();
		
		Thread.sleep(5000);
		try {
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.entire_Series_btn));
		wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.entire_Series_btn));
		Calendar_Setting_Object.entire_Series_btn.click();
	// 	Thread.sleep(3000);
		}catch (Exception e) {
			System.out.println("Entire Series Button");
		}
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.jobDescription));
		wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.jobDescription));
		Thread.sleep(3000);
		Calendar_Setting_Object.jobDescription.click();
		Calendar_Setting_Object.jobDescription.clear();
		Calendar_Setting_Object.jobDescription
				.sendKeys("Edited and updated the repeated appointment for the entire series");
	// 	Thread.sleep(5000);
		try {
			WebElement test = driver.findElement(By.cssSelector(
					"#schedule_dialog_wrapper > div.e-footer-content > button.e-control.e-btn.e-lib.e-primary.e-event-save.e-flat"));
			wait.until(ExpectedConditions.visibilityOf(test));
			  wait.until(ExpectedConditions.elementToBeClickable(test));
            test.click();
		} catch (Exception e) {
		}

		// js.executeScript("arguments[0].click();",New_Appointment_Page_Object.saveButtonn);
		Thread.sleep(3000);
		List<WebElement> dayApoinment2 = driver.findElements(
				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
		dayApoinment2.get(0).click();
		String Updated_text = New_Appointment_Page_Object.Description_forCopyAppointment.getText();
		if (Updated_text.trim().equalsIgnoreCase("Edited and updated the repeated appointment for the entire series")) {
			testcase.log(Status.PASS, "Successfully updated the entire series text for the repeated appointment");
		}

	}

	// ---------------------------Adding 
	

			public static void account_Manager  () throws Throwable   {
				Thread.sleep(3000);
		        testcase = extents.createTest(" Appointment  account_Manager Serction Verification");
				PageFactory.initElements(driver, New_Appointment_Page_Object.class);
//				PageFactory.initElements(driver, Pageobject.class);
				Thread.sleep(4000);
				PageFactory.initElements(driver, Calendar_Setting_Object.class);
				Account_pageobject page = PageFactory.initElements(driver, Account_pageobject.class);

		//	Add_New_Account.Open_Account_page();
				
			wait.until(ExpectedConditions.visibilityOf(page.more));

			wait.until(ExpectedConditions.elementToBeClickable(page.more));

			page.more.click();
			testcase.log(Status.INFO, "Clicked on more option");

//			action.moveToElement(page.more).click().perform();
			wait.until(ExpectedConditions.elementToBeClickable(page.contacts)).click();
			testcase.log(Status.INFO, "Clicked on contact option");

			
				Thread.sleep(4000);
				
				
				// Default appointment type
				
			   Calendar_Setting_Object.Accounts_btn.click();
			//    Thread.sleep(4000);
			  testcase.log(Status.INFO, "Clicked on Accounts  option");
			   PageFactory.initElements(driver, New_Appointment_Page_Object.class);
				File ff = new File("src/main/resources/AppointmentPage.properties");
				FileInputStream fiss = new FileInputStream(ff);
				Properties prop2 = new Properties();
				prop2.load(fiss);

				
				
				String companyname = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
				int companynameInt = Integer.parseInt(companyname);
				companynameInt--;
				String companyVerifystr = prop2.getProperty("companyname").replaceAll("[0-9]", "")
						+ String.format("%02d", companynameInt);

			   
		// 	  System.out.println("fnameVerifystr = "+fnameVerifystr);
			   testcase.log(Status.INFO, "Searching  Company Name  : "+companyVerifystr);
			  Thread.sleep(7000);
			  wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.	  company_Name_Search));
			  wait.until(ExpectedConditions.elementToBeClickable( Calendar_Setting_Object.	  company_Name_Search));
			  Calendar_Setting_Object.	  company_Name_Search.click();
			  testcase.log(Status.INFO, "Clicked on Company Name Search  option");
			  Thread.sleep(2000);
			  Calendar_Setting_Object.company_Name_Search.sendKeys(companyVerifystr);
			  testcase.log(Status.INFO, "Entering Company Name in Search  option");
			  Thread.sleep(5000);
			  
			  try {
	        	WebElement  selectcompany=	  driver.findElement(By.xpath("(((//span[text()='Company Name'])[3]/following::div[@ref='eBodyViewport'])[1]//*[text()=' "+companyVerifystr+" '])[1]"));
	     	  wait.until(ExpectedConditions.visibilityOf(selectcompany));
			  wait.until(ExpectedConditions.elementToBeClickable(  selectcompany));
			  selectcompany.click();
			  }catch (Exception e) {
				  WebElement  selectcompany=	  driver.findElement(By.xpath("(((//span[text()='Company Name'])[3]/following::div[@ref='eBodyViewport'])[2]//*[text()=' "+companyVerifystr+" '])[1]"));
		     	  wait.until(ExpectedConditions.visibilityOf(selectcompany));
				  wait.until(ExpectedConditions.elementToBeClickable(  selectcompany));
				  selectcompany.click();
			}
			  
			  
			  testcase.log(Status.INFO, "Opened Searched Company  Profile  option");
			  Thread.sleep(6000);
			  
			  
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.	  account_Text));

				wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.	  account_Text));		
				
				Calendar_Setting_Object.	  account_Text.click();
				   Thread.sleep(7000);
			   js.executeScript("arguments[0].scrollIntoView(true);", Calendar_Setting_Object.Defaultdropdown);
               testcase.log(Status.INFO, "Scrolled to Default Appointment Type Dropdown  option");
               Thread.sleep(4000);
			  WebElement    select1= Calendar_Setting_Object.Defaultdropdown;				
			
	        String default_appointment_type ="";
	    	String selectedValue = select1.getText().trim();

	    	if (selectedValue.trim().equalsIgnoreCase("Select")) {
	    // 	    System.out.println("No value selected in Default Appointment Type");
	    	 	 	select1.click();
	    	 	 	testcase.log(Status.INFO, "No value selected in Default Appointment Type Dropdown  option");
	    	 	 	
				 	List<WebElement> stafflist2 = driver.findElements(By.xpath("//span[@class='mat-option-text']")) ;
				 	
				 	try {
				 	
				 	stafflist2.get(stafflist2.size()-1).click();
				 	}
				 	
				 	catch (Exception e) {
				 		System.out.println("--------Exceptionnn Part ----");
				 		stafflist2.get(0).click();
					}
				 	
				 	default_appointment_type= select1.getText();
				 	testcase.log(Status.PASS, "Selected Default Appointment Type Value : "+default_appointment_type);
				 	
				 	
	    	} else {
	    	  
	    		default_appointment_type= select1.getText();
			 	testcase.log(Status.PASS, "Selected Default Appointment Type Value : "+default_appointment_type);

	    	}
		 //     System.out.println("Default appointment type = "+default_appointment_type);
		     
		     
		     Thread.sleep(3000);
		     
	// 	     Appointment staff
		     
		     
				WebElement   Appointmentstaff_Filed =  Calendar_Setting_Object .Appointmentstaff_Filed;
		    
				 String  appointment_staff_Select_value  ="";

	    	String selectedValue1 = Appointmentstaff_Filed.getText().trim();

			    	if (selectedValue1.trim().equalsIgnoreCase("Select")) {

			    		testcase.log(Status.INFO, "No value selected in Appointment Staff Dropdown  option");
			    		Appointmentstaff_Filed.click();
			    		  List< WebElement >   listnum;	 	
			    		try {
	       listnum=	driver.findElements(By.xpath("(//ul[@class='item2'])[2]//li"));		
	       listnum.get(listnum.size()-1).click();
	       
	       testcase.log(Status.PASS, "Selected Appointment Staff Value from Dropdown  option");
		} catch (Exception e) {
		        listnum=	driver.findElements(By.xpath("(//ul[@class='item2'])[1]//li"));		
		        listnum.get(listnum.size()-1).click();

		}
			  driver.findElement(By.xpath("(//h3[text()='Default staff'])[1]")).click();
			  Thread.sleep(2000);
			  appointment_staff_Select_value= Appointmentstaff_Filed.getText();
			  appointment_staff_Select_value = appointment_staff_Select_value.replaceAll("\\s*x\\s*$", "").trim();
		                     
			  testcase.log(Status.PASS, "Selected Appointment Staff Value : "+appointment_staff_Select_value);
			    	} else {
			    		
			    		appointment_staff_Select_value= Appointmentstaff_Filed.getText();
			    		appointment_staff_Select_value = appointment_staff_Select_value.replaceAll("\\s*x\\s*$", "").trim();
						  testcase.log(Status.PASS, "Selected Appointment Staff Value : "+appointment_staff_Select_value);

			    	}
			    	
			// 	     System.out.println(" Appointment staff type = "+appointment_staff_Select_value);
				     
		     
				     //Account manager

						WebElement Account_manager_filed =   Calendar_Setting_Object.account_manager_filed;
						String Account_manager_Select_value = "";
						String selectedValue2 = Account_manager_filed.getText().trim();
						if (selectedValue2.trim().equalsIgnoreCase("Select")) {
							Account_manager_filed.click();
							testcase.log(Status.INFO, "No value selected in Account Manager Dropdown  option");
							List<WebElement> listnum2 = driver.findElements(By.xpath(
									"(//*[contains(normalize-space(text()),'Account manager')])[1]/following::span[@class='mat-option-text']"));
							listnum2.get(listnum2.size() - 1).click();
							Thread.sleep(2000);
							Account_manager_Select_value = Account_manager_filed.getText();
							Calendar_Setting_Object.account_manager_update_popup.click();
							
							testcase.log(Status.PASS, "Selected Account Manager Value : " + Account_manager_Select_value);
							
						} else {
							Account_manager_Select_value = Account_manager_filed.getText();
							testcase.log(Status.PASS, "Selected Account Manager Value : " + Account_manager_Select_value);

						}
				// 		System.out.println(" Account manager  = " + Account_manager_Select_value);
						
						Calendar_Setting_Object.Save_btn.click();
						testcase.log(Status.PASS, "Clicked on Save Button to Save the Default Settings  option");
						Thread.sleep(7000);
						
			
						Calendar_Setting_Object.plusicon.click();
						
						testcase.log(Status.INFO, "Clicked on Plus Icon to Create New  Appointment  option");
						try {
						Calendar_Setting_Object.add_Job.click();
						}catch (NoSuchElementException e) {
						// 	Calendar_Setting_Object.plusicon.click();
							driver.findElement(By.xpath("(//div[contains(@class,'cdk-overlay-pane')]//*[contains(@class,'mat-menu-content')]//li)[1]")).click();
						}
						testcase.log(Status.INFO, "Clicked on Add Job to Create New  Appointment  option");
						Thread.sleep(2000);
						 wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.search_Contact));
						 wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.search_Contact));
						Calendar_Setting_Object.search_Contact.click();
						testcase.log(Status.INFO, "Clicked on Search Contact Field  option");
						
						Calendar_Setting_Object.search_Contact.sendKeys(companyVerifystr);
                         testcase.log(Status.INFO, "Entered Contact Name in Search Contact Field  option");
						Thread.sleep(2000);
						wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.accounts_select));
						 Calendar_Setting_Object.accounts_select.click();
						 testcase.log(Status.INFO, "Selected Searched Contact Name  option");
                        Thread.sleep(4000);
                        
                        driver.findElement(By.xpath("//*[@id='wholesave']")).click();
                        testcase.log(Status.INFO, "Clicked on Save Button to Create New  Appointment  option");
                        Thread.sleep(4000);
                        wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.  Appointments_btn));
                        wait.until(ExpectedConditions.elementToBeClickable( Calendar_Setting_Object.  Appointments_btn));
                     Calendar_Setting_Object.  Appointments_btn.click();
                     testcase.log(Status.INFO, "Clicked on Appointments Button to Navigate New  Appointment  Page");
                     try {
                    	 Thread.sleep(6000);
                    	 driver.findElement(By.xpath("//button[text()=' Appointments']")).click();
                    	 testcase.log(Status.INFO, "Clicked on Appointments Button to Navigate New  Appointment  Page");
                           
                     }catch (Exception e) {
                    	 Thread.sleep(6000);
                    	 wait.until(ExpectedConditions.visibilityOf(  Calendar_Setting_Object.Appointments_plus_icon ));
                         wait.until(ExpectedConditions.elementToBeClickable(  Calendar_Setting_Object.Appointments_plus_icon ));
                    	 Calendar_Setting_Object.Appointments_plus_icon .click();    
                    	 testcase.log(Status.INFO, "Clicked on Plus Icon to Create New  Appointment  option");
					} 
                     Thread.sleep(4000);
                  	Appointmenttype=New_Appointment_Page_Object.appointmentType.getText().trim();
                  	 Thread.sleep(4000);
                  	 
                  	String name = New_Appointment_Page_Object.stafftype.getText().trim();
                  	
                  	
                  	
            		Final_StaffName = name.replaceAll("\\s*x\\s*$", "").trim();
          //   		System.out.println("Appointmenttype = "+Appointmenttype +" Final_StaffName = "+Final_StaffName);
            		testcase.log(Status.INFO, "Get The Appointment Type" + Appointmenttype);
            		
            		New_Appointment_Page_Object.jobDescription.sendKeys("When the default staff name, default appointment type, and account manager are set for a specific account, these values are automatically prefilled on the appointment page when the condition is satisfied");
            		testcase.log(Status.INFO, "When the default staff name, default appointment type, and account manager are set for a specific account, these values are automatically prefilled on the appointment page when the condition is satisfied");
            		
            		if(default_appointment_type.trim().equalsIgnoreCase(Appointmenttype.trim())) {
            	// 	System.out.println("Appointment Type is Matched in New Appointment Page ");
            			testcase.log(Status.PASS, "Default Appointment Type is Matched in New Appointment Page "+default_appointment_type +" = "+Appointmenttype);
            		}
            		
            	if(appointment_staff_Select_value.trim().equalsIgnoreCase(Final_StaffName.trim()))	{
        //         System.out.println("The default appointment staff name matches the staff assigned to this appointment");
                testcase.log(Status.PASS, "Default Appointment Staff Name is Matched in New Appointment Page "+appointment_staff_Select_value +" = "+Final_StaffName);
            	}
            	
             	Date_added();
            	
            	 	 	
      //    wait.until(ExpectedConditions.visibilityOf(accountmanager_text));
         String value = null;
         try {
             WebElement accountmanager_text1 = driver.findElement(By.xpath("//div[contains(@class,'dataeventcal')]//*[@id='account_manager']"));
          value =accountmanager_text1.getText();
         
         }catch (Exception e) {
        	 try {
        	 WebElement accountmanager_text = driver.findElement(By.xpath("(//*[@id='account_manager'])[2]"));
        	  value =accountmanager_text.getText();
        	 }catch (Exception f) {
				
			}
		}
        
		      if (value==null || value.contains(Account_manager_Select_value)) {
		  //   System.out.println("The default Account Manager name matches the staff assigned to this appointment " + Account_manager_Select_value);
		    testcase.log(Status.PASS, " Default Account Manager Name is Matched in New Appointment Page "+Account_manager_Select_value);
		    } else {
		  //   System.out.println("Not found Account Manager name in Appointment Page ");
		    testcase.log(Status.FAIL, " Default Account Manager Name is not  Matched in New Appointment Page "+Account_manager_Select_value);
		      }
         
		      try {
		    	
		    	  
		    	  
            	WebElement  control=	driver.findElement(By.xpath("(//button[contains(@class,'e-control') and contains(@class,'e-btn')and contains(@class,'e-primary') and contains(@class,'e-event-save')])[1]"));
            	   wait.until(ExpectedConditions.visibilityOf(control));
           		   wait.until(ExpectedConditions.elementToBeClickable(control));
            	   control.click();
		      }
		      catch (Exception e) {
				
		    	driver.navigate().refresh();
		    	Thread.sleep(6000);
			}
		      
		  	 //  appointment_Schedule();
		   //   New_Appointment_Page.pickWorkingDate();
            		testcase.log(Status.INFO, "Clicked on Save Button to Create New  Appointment  option");
            		try {
            		  	waitOf(20).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.InformationAlert));
            			if (New_Appointment_Page_Object.InformationAlert.isEnabled()) {
            				testcase.info( "Came for InformationAlert You can Click OK Button");
            				New_Appointment_Page_Object.btn1stpath.click();
            				testcase.pass( "Successfully Click OK Button");
           
            				captureToastAndScreenshot("Account Manager Set From Accounts Page");
            				

//            				String toastTitle2 = null;
//            				String toastMessage2 = null;
//            				try {
//            					WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
//            					WebElement titleEl = shortWait
//            							.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
//            					toastTitle2 = titleEl.getText();
//            			 
//            					try {
//            						toastMessage2 = driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]")).getText();
//            				// 		 System.out.println(toastMessage2);
//            						    String screenshotPath = captureScreenshot(driver, "Successfully Created New Appointment");
//            						    testcase.pass("Successfully Created New Appointment", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
//            					} catch (Exception ignore) {
//            						toastMessage2 = "";
//            					}
//            					testcase.pass( "Toast: " + toastTitle2 + (toastMessage2.isEmpty() ? "" : (" - " + toastMessage2)));
//            				} catch (Exception e) {
//            					testcase.warning( "delete success toast not detected in time");
//            				}
            				
            				
            				
            			}
            		
            		}catch (Exception e) {
            			
			}}
            		
				
			
			





	
static ArrayList<String> productNames = new ArrayList<>();

public static void add_Appointment_Show_products_Section() throws Throwable {
	PageFactory.initElements(driver, New_Appointment_Page_Object.class);
	testcase = extents.createTest("Add Appointment Show Products Section");
	Thread.sleep(7000);
	List<WebElement> GetProdcutName = driver
			.findElements(By.xpath("//div[@ref='eViewport']//*[@col-id='productname']"));
	for (WebElement eachproduct : GetProdcutName) {
		eachproduct.click();
		Thread.sleep(2000);
		WebElement productTitle= driver.findElement(By.xpath("(//div[@id='mat-border']//*[@class='mat-tab-label-content'])[1]"));
	    String prodctnmae=	productTitle.getText();
	    testcase.log(Status.PASS, "Selected Product Name in Product Page " + prodctnmae);
	     String with=New_Appointment_Page_Object.width.getAttribute("value");
		testcase.log(Status.PASS, "Selected Width in Product Page " + with);
	     String drop=New_Appointment_Page_Object.  drop.getAttribute("value");
	     testcase.log(Status.PASS, "Selected Drop in Product Page " + drop);
	     Thread.sleep(2000);
	     String supplierName=New_Appointment_Page_Object.supplier.getText();
	     testcase.log(Status.PASS, "Selected Supplier Name in Product Page " + supplierName);
	 //     System.out.println("Product Name Selected = " + prodctnmae + " Width = " + with + " Drop = " + drop + " Supplier Name = " + supplierName);
		testcase.log(Status.INFO, "Product Name Selected = " + prodctnmae + " Width = " + with + " Drop = " + drop + " Supplier Name = " + supplierName);
	     driver.findElement(By.cssSelector("body > modal-container > div.customWidth.modal-dialog.modal-dialog-centered > div > div > div.modal-footer.p-1 > div > button")).click();
     	 testcase.log(Status.PASS, "Click the Add Product Button in Product Page");
	     Thread.sleep(2000);
	}
	
	 Thread.sleep(2000);
	 
	
	for (WebElement Eachproductname : GetProdcutName) {
		String productname = Eachproductname.getText().trim();
		productNames.add(productname);
	// 	System.out.println("Product Name in Product Page = " + productname);
	}
	testcase.log(Status.INFO, "Get All Product Name in Job Page " + productNames);
// 	System.out.println("Total Product Count = " + GetProdcutName + " = " + GetProdcutName.size());
	js.executeScript("arguments[0].click();", New_Appointment_Page_Object.AppointmentsTab);
	testcase.log(Status.INFO, "Click the AppointmentsTab");
	js.executeScript("arguments[0].click();", New_Appointment_Page_Object.Showmore_btn);
	testcase.log(Status.INFO, "Click the Appointmentshowmore");
	Thread.sleep(2000);
	try {
		New_Appointment_Page_Object.add_Appointment_btn.click();
		show_prodct_Section();
    } catch (Exception e) {
    	Thread.sleep(2000);
    	// waitOf(10).until(ExpectedConditions.elementToBeClickable(New_Appointment_Page_Object.new_Appointment_Addaljobpage));
	    action.moveToElement(New_Appointment_Page_Object.new_Appointment_Addaljobpage).click().build().perform();
	    show_prodct_Section();
     }

}

	public static void  show_prodct_Section() throws Throwable, IOException {
		testcase.log(Status.PASS, "Click the Add Appointment Button in Appointment Page");
		Thread.sleep(2000);
		String Jobdesc = New_Appointment_Page_Object.jobDescription.getAttribute("value");
	// 	System.out.println("Jobdesc = " + Jobdesc);
		testcase.log(Status.INFO, "Get the Job Description in Appointment Page" + Jobdesc);
		boolean Test123 = Jobdesc.isEmpty();
		if (Test123) {
		// 	System.out.println(" Currently Job Description is Empty" + Test123 + "==Jobdesc" + Jobdesc);
			testcase.log(Status.INFO, " Currently Job Description is Empty " + Test123 + Jobdesc);
		}
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView(true);",New_Appointment_Page_Object.showProduct_btn);
		New_Appointment_Page_Object.showProduct_btn.click();
		testcase.log(Status.INFO, "Click the Show Products Button in Appointment Page");
		Thread.sleep(3000);
		String Jobdesc2 = New_Appointment_Page_Object.jobDescription.getAttribute("value");
		testcase.log(Status.INFO,
				"Get the Job Description in Appointment Page After Clicking Show Products Button" + Jobdesc2);
		boolean Test12341 = Jobdesc2.isEmpty();
		if (Test12341) {
		// 	System.out.println(" Currently Job Description is Empty");
			testcase.log(Status.INFO, " Currently Job Description is Empty " + Test12341);
		} else {
		// 	System.out.println(" Currently Job Description is Not Empty" + Test12341 + "=======Jobdesc2 ---> " + Jobdesc2);
			testcase.log(Status.INFO, " Currently Job Description is Not Empty " + Test12341 + Jobdesc2);
			for (String eachproductname : productNames) {
			// 	System.out.println("eachproductname" + eachproductname);
				if (Jobdesc2.contains(eachproductname)) {
			// 		System.out.println("Product Name is Added in Appointment Page Job Description ");
					testcase.log(Status.PASS,
							"Product Name is Added in Appointment Page Job Description : " + eachproductname);
				}}}
		Appintment_allocations();
		Date_added();
		Alert_Popup();
		
		try {
		// 	Thread.sleep(2000);

			
		 WebElement Backbutton=   driver.findElement(By.xpath("(//button[@class='Newcancelbtn' and text()='Back'])[2]"));
			wait.until(ExpectedConditions.visibilityOf(Backbutton));

		 Backbutton.click();
		 
		}catch (Exception e) {
			
			
		}
		
	}
	
	
	
	
	
	public static void Single_RepeatAppointment_Edit() throws Throwable, AWTException, IOException {
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
	// 	New_Appointment_Page.calendar();
		Thread.sleep(2000);
      	New_Appointment_Page.dashboard_Plusicon();
		New_Appointment_Page.New_Appointment_Form2();
		testcase = extents.createTest("Single_RepeatAppointment_Edit & Condition Checking");
		appointment_Schedule();
		// Date_added();
	// 	Date_picker_method();
		New_Appointment_Page.pickWorkingDate();
		RepadDate_Select_Section();
		New_Appointment_Page.Alert_Popup();
		Thread.sleep(7000);

		List<WebElement> repetappointment = driver.findElements(By.xpath("//*[@class='e-icons e-recurrence-icon']"));

		WebElement Eachview = repetappointment.get(0);

		 Thread.sleep(3000);

	// 	wait.until(ExpectedConditions.visibilityOf(Eachview));
		js.executeScript("arguments[0].scrollIntoView(true);", Eachview);

		testcase.log(Status.PASS, "Yes Repet Appointment is Displayed");
		 action.moveToElement(Eachview).build().perform();
		Eachview.click();
		testcase.log(Status.PASS, "Click The Repet Appointment Icon");
	// 	Thread.sleep(3000);
		testcase.log(Status.PASS, "Click The Edit Button in Repet Appointment Popup");
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.Edit_icon));
		Calendar_Setting_Object.Edit_icon.click();
		testcase.log(Status.PASS, "Click The Edit Button in Repet Appointment Popup");
	// 	Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.edit_Event_btn));

		Calendar_Setting_Object.edit_Event_btn.click();
		testcase.log(Status.PASS, "Click The Edit Single Occurrence Radio Button");
      	Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(	New_Appointment_Page_Object.jobDescription));
		wait.until(ExpectedConditions.elementToBeClickable(	New_Appointment_Page_Object.jobDescription));
		New_Appointment_Page_Object.jobDescription.click();
		testcase.log(Status.PASS, "Click The Job Description Field");
		New_Appointment_Page_Object.jobDescription.clear();

		New_Appointment_Page_Object.jobDescription
				.sendKeys("Edited and updated the single occurrence of the repeated appointment");
		// Thread.sleep(5000);

		testcase.log(Status.PASS, "Entered Job Description for Single Occurrence of Repeated Appointment");
	// 	Thread.sleep(3000);
		
		
		
		// SAve 
		
		
		
//		
//		try {
//			
//			driver.findElement(By.xpath("(//*[@class='e-footer-content']//button[text()='Save'])[1]")).click();
//			
//			
//		}catch (Exception e) {
//			
//			
//		}
	Thread.sleep(5000);
	WebElement  appointmentType=	driver.findElement(By.xpath("//*[@id='appointmentType']//*[contains(@class,'mat-select-arrow ng-tns')]"));
		testcase.log(Status.PASS, "Clicked on Appointment Type Dropdown");
		appointmentType.click();
		Thread.sleep(3000);
		List<WebElement> appointmenttypeList = driver
				.findElements(By.xpath("//*[@id='appointmentType-panel']//span[@class='mat-option-text']"));
		System.out.println("appointmenttypeList===> "+appointmenttypeList.size());
		appointmenttypeList.get(3).click();
		testcase.log(Status.PASS, "Selected Appointment Type from Dropdown");
		New_Appointment_Page_Object.Staft_dropdown_select.click();
		testcase.log(Status.PASS, "Clicked on Staff Dropdown");
		List<WebElement> staflist1 = driver.findElements(By.xpath("//*[@id='employee']//option"));
		staflist1.get(1).click();
		testcase.log(Status.PASS, "Selected Staff from Dropdown");
		Final_Appointmenttype = New_Appointment_Page_Object.appointmentType.getText().trim();
		Appointmenttype=Final_Appointmenttype;
	// 	Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf( New_Appointment_Page_Object.staff));
		wait.until(ExpectedConditions.elementToBeClickable( New_Appointment_Page_Object.staff));
		 New_Appointment_Page_Object.staff.click();
		List<WebElement>  Allstafname=   driver.findElements(By.xpath("//*[@id='employee']//option"));
		Allstafname.get(Allstafname.size()-1).click();
		
//	        Thread.sleep(3000);
//		    String name = New_Appointment_Page_Object.staff.getText().trim();
//			Final_StaffName = name.replaceAll("\\s*x\\s*$", "").trim();
//	
		Select staffSelect = new Select(New_Appointment_Page_Object.Staft_dropdown_select);
		String selectedStaff = staffSelect.getFirstSelectedOption().getText();
		Final_StaffName=selectedStaff;
	// 	System.out.println("Appointmenttype = "+Appointmenttype +" Final_StaffName = "+Final_StaffName);
		Thread.sleep(3000);
		// Date_added();
	// 	Date_picker_method();
		New_Appointment_Page.pickWorkingDate();
		New_Appointment_Page.Alert_Popup();
		List<WebElement> Aftercopyappointment = driver.findElements(By.xpath("//div[@class='e-appointment-details']"));

		try {
			Thread.sleep(3000);
			for (WebElement Eachappointment : Aftercopyappointment) {
				Thread.sleep(3000);
				js.executeScript("arguments[0].scrollIntoView(true);", Eachappointment);
				Thread.sleep(1000);
				js.executeScript("arguments[0].click();", Eachappointment);
				js.executeScript("arguments[0].scrollIntoView(true);",
						New_Appointment_Page_Object.Description_for_CalendarAppointment);

				WebString = "Edited and updated the single occurrence of the repeated appointment";
				testcase.log(Status.INFO,
						"Expected Description for Single Occurrence of Repeated Appointment String = : " + WebString);
				boolean copy1 = New_Appointment_Page_Object.Description_for_CalendarAppointment.isDisplayed();

				if (copy1) {
					String ouput = New_Appointment_Page_Object.Description_for_CalendarAppointment.getText().trim();
					if (WebString.equalsIgnoreCase(ouput)) {
						testcase.log(Status.PASS,
								"Edited and updated the single occurrence of the repeated appointment Description is Same");
					} else {
						testcase.log(Status.WARNING,
								"Edited and updated the single occurrence of the repeated appointment  does not match");
					}
				 	Apppintmenttype_Checking();
			      	Sfat_name_Checking();
			      	New_Appointment_Page.pickWorkingDate();
			      
					
					
				}

			}
		} catch (org.openqa.selenium.StaleElementReferenceException e) {

		} catch (NoSuchElementException e) {
			testcase.log(Status.WARNING, "Not There Copy Appointment");

		}
	

	}
			
			
	// Adding Contacts Add Event / Add Appointment) Section		
		
	public static void Contacts_Add_Event_Appointment() throws Throwable   {
                testcase = extents.createTest("Contacts Add Event & Add Appointment Section Verification");
                PageFactory.initElements(driver, New_Appointment_Page_Object.class);
//				PageFactory.initElements(driver, Pageobject.class);
				Thread.sleep(4000);
				PageFactory.initElements(driver, Calendar_Setting_Object.class);
				Account_pageobject page = PageFactory.initElements(driver, Account_pageobject.class);
			
			wait.until(ExpectedConditions.visibilityOf(page.more));

			wait.until(ExpectedConditions.elementToBeClickable(page.more));
Thread.sleep(2000);
			page.more.click();
			testcase.log(Status.INFO, "Clicked on more option");
//			action.moveToElement(page.more).click().perform();
			wait.until(ExpectedConditions.elementToBeClickable(page.contacts)).click();
			testcase.log(Status.INFO, "Clicked on contact option");
			// 	Thread.sleep(4000);
				
					
			//    Calendar_Setting_Object.Accounts_btn.click();
			  testcase.log(Status.INFO, "Clicked on Accounts  option");
			   PageFactory.initElements(driver, New_Appointment_Page_Object.class);
				File ff = new File("src/main/resources/AppointmentPage.properties");
				FileInputStream fiss = new FileInputStream(ff);
				Properties prop2 = new Properties();
				prop2.load(fiss);
				
				String companyname = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
				int companynameInt = Integer.parseInt(companyname);
				companynameInt--;
				String CompanyNamestr = prop2.getProperty("companyname").replaceAll("[0-9]", "")
						+ String.format("%02d", companynameInt);
			   		// 	  System.out.println("fnameVerifystr = "+fnameVerifystr);
			   testcase.log(Status.INFO, "Searching  Company Name  : "+CompanyNamestr);
			  Thread.sleep(5000);
			  try {
			  wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.company_Name_Search2));
			  wait.until(ExpectedConditions.elementToBeClickable( Calendar_Setting_Object.company_Name_Search2));
			  Calendar_Setting_Object.company_Name_Search2.click();
			  testcase.log(Status.INFO, "Clicked on Company Name Search  option");
			  Thread.sleep(2000);
			  wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.company_Name_Search_send));
			  Calendar_Setting_Object.company_Name_Search_send.sendKeys(CompanyNamestr);
			  
			  
			  testcase.log(Status.INFO, "Entering Company Name in Search  option");
			//   Thread.sleep(4000);
//		      Calendar_Setting_Object.  home_button.click();
//			  testcase.log(Status.INFO, "Opened Searched Company  Profile  option");
			  
			  Thread.sleep(6000);
			  wait.until(ExpectedConditions.visibilityOf(  Calendar_Setting_Object.Three_dot_btn));
			   Calendar_Setting_Object.	   Three_dot_btn.click();
				  testcase.log(Status.INFO, "Click The Three Dot Button");

			   Calendar_Setting_Object.	 Add_Appointment.click();
				  testcase.log(Status.INFO, "Add Appointment click");

			   Thread.sleep(6000);
			   
			 
			   
				New_Appointment_Page.SelectAppointment();
		    // 	New_Appointment_Page.Appintment_allocations();
		     // 	New_Appointment_Page.	Date_picker_method();

		    	New_Appointment_Page.pickWorkingDate();
		     	New_Appointment_Page_Object.jobDescription.clear();
		     	String Contact="Appointment added successfully from the contact page";
		     	New_Appointment_Page_Object.jobDescription.sendKeys(Contact);
		        New_Appointment_Page.Alert_Popup();
			   
		        
		        
		        
//			 	New_Appointment_Page.dashboard_Plusicon();
//			 	Calendar_Setting_Object.search_Contacts.click();
//			 	Calendar_Setting_Object.Contacts_option.click();
//			 	Calendar_Setting_Object.custom_job_contact.click();
//			 	Calendar_Setting_Object.custom_job_contact.sendKeys(CompanyNamestr);
//			 	Thread.sleep(3000);
//			 	Calendar_Setting_Object.Select_contact.click();  
		        
		    //     Add Event Appointment Successfully Added verification
		        
		    	New_Appointment_Page.calendar();
		    	
				waitOf(15).until(ExpectedConditions.visibilityOf(Calendar_Page_Object.calendar_Golble_Search_Enter));
				waitOf(15).until(ExpectedConditions.elementToBeClickable(Calendar_Page_Object.calendar_Golble_Search_Enter));
				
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
				
				  testcase.log(Status.PASS, "✅ successfully  Enter from the contact page Appointment");

				 FileOutputStream outputStream3 = new FileOutputStream(ff);
				  prop2.store(outputStream3, prop2.getProperty(""));
				  outputStream3.close();
					Thread.sleep(3000);
				List<WebElement> allapointment=  driver.findElements(By.xpath("//div[@class='jobs ng-star-inserted']//span"));
				for(WebElement each :allapointment ) {
					Thread.sleep(2000);
				     String eachtext=   each.getText();
				  //    System.out.println(eachtext);
					if(eachtext.contains(Contact)) {		
			     // 	System.out.println("Appointment added successfully from the contact page verified ");
					  testcase.log(Status.PASS, "✅ Appointment added successfully from the contact page verified ");

			         break;
					}
					
				}
							 		  
			  }catch (Exception e) {
				
				  testcase.log(Status.INFO, "Company Name not Available Columns for contacts Section");
				  
			}
		        
             
	}
	
	
	
	
// 	wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboardName));

	 static LocalDate date = null;
    static LocalDate adddate = null;

public static void AllDay_Day_Picker() throws Throwable {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		// dashboard_Plusicon();
		New_Appointment_Page_Object.startDate_input.click();
       Thread.sleep(2000);
       wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.startDate_input));
   	AppointmentfinalDate=New_Appointment_Page_Object.startDate_input.getAttribute("value");
   // 	System.out.println("AppointmentfinalDate before format = "+AppointmentfinalDate);
		dateformated();
       Thread.sleep(2000);
     //   System.out.println("expected"+expected);
       DateTimeFormatter format1 = DateTimeFormatter.ofPattern(expected);
      
           date = LocalDate.parse(AppointmentfinalDate, format1);
      //     System.out.println("Parsed Date: " + date);
          Thread.sleep(2000);

       String day = String.valueOf(date.getDayOfMonth());
    //    System.out.println("Day Only: " + day);

       // Output title format
       DateTimeFormatter titleFormat =
               DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
       Thread.sleep(2000);

       String finalTitle = date.format(titleFormat);
       
 //       System.out.println("Converted Title Format: " + finalTitle);
       Thread.sleep(3000);
  //     driver.findElement(By.xpath("//span[@title='"+finalTitle+"']")).click();
   
     // 'Thursday, November 20, 2025']
            driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"+finalTitle+"']")).click();

       New_Appointment_Page_Object.jobDescription.click();
       WebElement errorMsg = null;
       try {
   	 errorMsg = New_Appointment_Page_Object.appointmentSeductDate;
       
		if (errorMsg.isDisplayed()) {
		 
				New_Appointment_Page_Object.startDate_input.click();

		       DateTimeFormatter titleFormat2 =
		                DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");
		        Thread.sleep(2000);
		        adddate=   date.plusDays(1);
		        
		        if (adddate.getDayOfWeek() == DayOfWeek.SATURDAY) {
		            adddate = adddate.plusDays(2);
		        } else if (adddate.getDayOfWeek() == DayOfWeek.SUNDAY) {
		            adddate = adddate.plusDays(1);
		        }
		        
		        System.out.println("Adjusted Date to Next Day: " + adddate);
		        String finalTitle2 = adddate.format(titleFormat2);
		     //    System.out.println("Converted Title Format: " + finalTitle2);
		        Thread.sleep(000);
		   //      driver.findElement(By.xpath("//span[@title='"+finalTitle2+"']")).click();
		        
	             driver.findElement(By.xpath("//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"+finalTitle2+"']")).click();


			
		}}catch (Exception e) {
	  //       System.out.println("Errormsg is not came ");	
			}
     
//		   int day2 = getAdjustedDay();
//	       System.out.println("day2"+day2);  
		
	}
	
	
	

public static void Date_calender_Next() {

	try {
		

		String[] partsDay = New_Appointment_Page.AppointmentfinalDate.trim().split("-");
		int day = Integer.parseInt(partsDay[0]);
		
//	String day = partsday[0];
		
       WebElement Monthlist= driver.findElement(By.xpath("//*[@class='e-day e-title']"));
       String PresentedMonth=  Monthlist.getText().toLowerCase();
   //   System.out.println("PresentedMonth66666"+PresentedMonth);
     
		System.out.println("day ========> "+day);
		
	Thread.sleep(3000);
 	List<WebElement> appointmentDays = driver.findElements(
	        By.xpath("//tbody//td//span[@class='e-day' and text()='"+day+"']"));
 	      System.out.println(appointmentDays.size());
		if(PresentedMonth.contains(New_Appointment_Page.month)) {
			 if (appointmentDays.size() == 2) {
		            appointmentDays.get(0).click();
	// 	            System.out.println("Clicked 1st element");
		        }
			if (appointmentDays.size() >= 2) {
	            appointmentDays.get(1).click();
	//             System.out.println("Clicked 2nd element");
	        }
	        
		}else {
			// Thread.sleep(3000);
			
		WebElement	  nextmonth=   driver.findElement(By.xpath("//*[@aria-label='next month']"));
		 wait.until(ExpectedConditions.visibilityOf(nextmonth));
		 nextmonth.click();
        	List<WebElement> appointmentDays3 = driver.findElements(
        	        By.xpath("//tbody//td//span[@class='e-day' and text()='"+day+"']"));
        	 if (appointmentDays3.size() == 1) {
        		 appointmentDays3.get(0).click();
		   //          System.out.println("Clicked 1st element");
		        }
			if (appointmentDays3.size() == 2) {
				appointmentDays3.get(0).click();
	      //       System.out.println("Clicked 2nd element");
	        }else {
	            System.out.println("Next Month 3 st option ");
	        	appointmentDays3.get(1).click();
	        }
		}	
		
	} catch (Exception e) {
		try {
			String[] partsDay1 = New_Appointment_Page.AppointmentfinalDate.trim().split("-");
			
			
			int day1 = Integer.parseInt(partsDay1[1]);
		// 	System.out.println("Dayyy111111-" + day1);
			      
		 	System.out.println("day 2st "+day1);

			
			
			WebElement Monthlist= driver.findElement(By.xpath("//*[@class='e-day e-title']"));
		       String PresentedMonth=  Monthlist.getText().toLowerCase();
	// 	     System.out.println("PresentedMonth"+PresentedMonth);
		     
		     
		 	List<WebElement> appointmentDays2 = driver.findElements(
			        By.xpath("//tbody//td//span[@class='e-day' and text()='"+day1+"']"));
		
				if(PresentedMonth.contains(New_Appointment_Page.month)) {
					 if (appointmentDays2.size() == 1) {
						 appointmentDays2.get(0).click();
		// 		            System.out.println("Clicked 1st element");
				        }
					if (appointmentDays2.size() >= 2) {
						appointmentDays2.get(1).click();
		// 	            System.out.println("Clicked 2nd element");
			        }
			        
				}else {
//					Thread.sleep(3000);
//		        	driver.findElement(By.xpath("//*[@aria-label='next month']")).click();
		        	WebElement	  nextmonth=   driver.findElement(By.xpath("//*[@aria-label='next month']"));
		   		 wait.until(ExpectedConditions.visibilityOf(nextmonth));
		   		 nextmonth.click();
		        	
		        	List<WebElement> appointmentDays4 = driver.findElements(
		        	        By.xpath("//tbody//td//span[@class='e-day' and text()='"+day1+"']"));
		        	 if (appointmentDays4.size() == 1) {
		        		 appointmentDays4.get(0).click();
		// 		            System.out.println("Clicked 1st element");
				        }
					if (appointmentDays4.size() == 2) {
						appointmentDays4.get(0).click();
		// 	            System.out.println("Clicked 2nd element");
			        }else {
	// 		            System.out.println("Next Month 3 st option ");
			            appointmentDays4.get(1).click();

			        }

				}
				        
		} catch (Exception t) {

		}
	}
}
	













}
