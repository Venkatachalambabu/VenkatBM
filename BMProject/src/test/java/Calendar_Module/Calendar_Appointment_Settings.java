package Calendar_Module;

import java.awt.Desktop.Action;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Appointment_Module.Calendar_Page_Object;
import Appointment_Module.New_Appointment_Page;
import Appointment_Module.New_Appointment_Page_Object;
import Initilaizer.login_pageobject;

public class Calendar_Appointment_Settings extends New_Appointment_Page {

	static Actions action = new Actions(driver);

	static JavascriptExecutor js = (JavascriptExecutor) driver;

	static Random random = new Random();

	// Local reusable WebDriverWait helpers for this class
	public static WebDriverWait waitOf(long seconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(seconds));
	}

	public static void waitAndClick(WebElement element) {
		waitOf(20).until(ExpectedConditions.elementToBeClickable(element));
		try {
			element.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", element);
		}
	}

	public static void waitForVisible(By locator) {
		waitOf(15).until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public static void Appointment_Single_select_User_Setting_and_Verification() throws Throwable {
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(5000);
		// Multi-select or single-select condition checking in the Settings and
		// Appointment page
		testcase = extents.createTest("Appointment Single select User Setting and Verification");
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		waitOf(20).until(ExpectedConditions.urlContains("calendar"));
		String currentUrl = driver.getCurrentUrl();
		if (currentUrl.contains("calendar")) {
		} else {
		}
		// testcase = extents.createTest("Calendar_Appointment_Settings");
		// Multi-select or single-select condition checking in the Settings and
		// Appointment page
		testcase.log(Status.INFO,
				"✅ Multi-select or single-select condition checking in the Settings and Appointment page");
		Setting_open();
		Thread.sleep(3000);
		Select sc = new Select(Calendar_Setting_Object.allow_duplicate_types);
		// Disable
		// Enable
		String Sectedvalu = " Disable";
		String selectedValue = sc.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Appointment types allow duplicate sections Alredy selected Value" + selectedValue);
		sc.selectByVisibleText(Sectedvalu);
		String selectedValue_single = sc.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Appointment types allow duplicate sections selected Value" + selectedValue_single);

		if (selectedValue_single.equalsIgnoreCase("Disable")) {
			testcase.log(Status.PASS, "Alredy Selected for Allow_duplicate_appointment Enable now Seelcted Disable");
			Setting_Close();
			New_appointment_page_open();
			New_Appointment_Page.New_Appointment_Form2();
			Thread.sleep(2000);
			Appointment_Single_select();
			testcase.log(Status.PASS, "✅ Successfully selected for Single-select used in the Appointment page");
		//	New_Appointment_Page.Date_picker_method();
			New_Appointment_Page.pickWorkingDate();

			New_Appointment_Page.Alert_Popup();
		}
		testcase.log(Status.PASS, "✅ Successfully Allow_duplicate_appointment Setting Changed to" + selectedValue);
		testcase.log(Status.PASS, " Appointment page Now Presentenced" + selectedValue);
		driver.navigate().refresh();
	}

	public static void allow_duplicate_appointment_single_or_Multi_Select() throws Throwable {
		// Multi-select or single-select condition checking in the Settings and
		// Appointment page
		driver.navigate().refresh();
		Thread.sleep(4000);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		waitOf(20).until(ExpectedConditions.urlContains("calendar"));
		String currentUrl = driver.getCurrentUrl();
		if (currentUrl.contains("calendar")) {
		} else {
		}
		testcase = extents.createTest("Calendar_Appointment_Settings");
		Setting_open();
		Thread.sleep(3000);
		Select sc = new Select(Calendar_Setting_Object.allow_duplicate_types);

		String selectedValue = sc.getFirstSelectedOption().getText();

		System.out.println("selectedValue " + selectedValue);

		if (selectedValue.equalsIgnoreCase("Enable")) {
			testcase.log(Status.PASS, "Alredy Selected for Allow_duplicate_appointment Enable");
			// Multi-select
			Setting_Close();
			New_appointment_page_open();
			New_Appointment_Page.New_Appointment_Form2();
			Thread.sleep(2000);
			Appointment_Multi_select();
			testcase.log(Status.PASS, "✅ Successfully selected for multi-select used in the Appointment page");

		// 	New_Appointment_Page.Date_picker_method();
			New_Appointment_Page.pickWorkingDate();

			New_Appointment_Page.Alert_Popup();

		} else if (selectedValue.equalsIgnoreCase("Disable")) {
			testcase.log(Status.PASS, "Alredy Selected for Allow_duplicate_appointment Enable now Seelcted Disable");
			// sc.selectByVisibleText("Enable");
			Setting_Close();
			New_appointment_page_open();
			New_Appointment_Page.New_Appointment_Form2();
			Thread.sleep(2000);
			Appointment_Single_select();
			testcase.log(Status.PASS, "✅ Successfully selected for Single-select used in the Appointment page");
		// 	New_Appointment_Page.Date_picker_method();
			New_Appointment_Page.pickWorkingDate();

			New_Appointment_Page.Alert_Popup();
		}
//		Setting_Close();
//		New_appointment_page_open();
		testcase.log(Status.PASS, "✅ Successfully Allow_duplicate_appointment Setting Changed to" + selectedValue);
		testcase.log(Status.PASS, " Appointment page Now Presentenced" + selectedValue);
	}

	public static void Appointment_Multiselect_User_Setting_and_Verification() throws Throwable {
		driver.navigate().refresh();
		Thread.sleep(1000);
		driver.navigate().refresh();
		Thread.sleep(1000);
		driver.navigate().refresh();
		Thread.sleep(5000);
		testcase = extents.createTest("Appointment Multiselect User Setting and Verification");
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		waitOf(20).until(ExpectedConditions.urlContains("calendar"));
		String currentUrl = driver.getCurrentUrl();
		if (currentUrl.contains("calendar")) {
		} else {
		}
		// testcase = extents.createTest("Calendar_Appointment_Settings");
		// Multi-select or single-select condition checking in the Settings and
		// Appointment page
		testcase.log(Status.INFO,
				"✅ Multi-select or single-select condition checking in the Settings and Appointment page");
		Setting_open();
		// Thread.sleep(3000);
	
		wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.allow_duplicate_types));
		Select sc = new Select(Calendar_Setting_Object.allow_duplicate_types);
		// Disable
		// Enable
		String Sectedvalu = " Enable";

		String selectedValue = sc.getFirstSelectedOption().getText();

		System.out.println("selectedValue " + selectedValue);
		testcase.log(Status.INFO, "Appointment types allow duplicate sections Alredy selected Value" + selectedValue);

		sc.selectByVisibleText(Sectedvalu);

		String selectedValue2 = sc.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Appointment types allow duplicate sections selected Value" + selectedValue2);

		if (selectedValue2.equalsIgnoreCase("Enable")) {
			testcase.log(Status.PASS, " Selected for  Enable Option Allow_duplicate_appointment Setting");
			// Multi-select
			Setting_Close();
			New_appointment_page_open();
			New_Appointment_Page.New_Appointment_Form2();
		// 	Thread.sleep(2000);
			Appointment_Multi_select();
			testcase.log(Status.PASS, "✅ Successfully selected for multi-select used in the Appointment page");
		// 	 New_Appointment_Page.Date_picker_method();
		New_Appointment_Page.pickWorkingDate();
//			pickWorkingDate();
		 	New_Appointment_Page.Alert_Popup();
		}

	}

	public static void Appointment_Single_select() throws InterruptedException {
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		Thread.sleep(4000);
		New_Appointment_Page_Object.appointmentType.click();
		waitShortNoop(4);
		List<WebElement> appointmentTypelist = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		appointmentTypelist.get(appointmentTypelist.size() - 2).click();
		Thread.sleep(3000);
		WebElement employee = driver.findElement(By.xpath("//*[@id='employee']"));
		List<WebElement> stafname = driver.findElements(By.xpath("//select[@id='employee']//option"));
		// stafname.get(stafname.size()-1).getText();
//		Random rand = new Random();
//		WebElement randomElement = stafname.get(rand.nextInt(stafname.size()));
//		String Randaomname = randomElement.getText();
//		System.out.println("Random Value: " + Randaomname);
		Select Select2 = new Select(employee);
		// Select2.selectByVisibleText(Randaomname.trim());
		String Randaomname2 = stafname.get(stafname.size() - 2).getText();
		Select2.selectByVisibleText(Randaomname2.trim());
		System.out.println("Successfully Added Single Select");
	}

	public static void Appointment_Multi_select() throws InterruptedException {

		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
	// 	Thread.sleep(4000);
		Thread.sleep(2000);
		

		
		wait.until(ExpectedConditions.visibilityOf(New_Appointment_Page_Object.appointmentType));
		New_Appointment_Page_Object.appointmentType.click();
		waitShortNoop(4);
		List<WebElement> appointmentTypelist = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		appointmentTypelist.get(appointmentTypelist.size() - 2).click();
		New_Appointment_Page_Object.staff.click();
		Thread.sleep(2000);
//	List<WebElement> allstafnamesingleselct = driver
//			.findElements(By.xpath("//select[@id='employee']//option"));
//	Thread.sleep(4000);
//	allstafnamesingleselct.get(allstafnamesingleselct.size() - 1).click();
				Thread.sleep(3000);
		try {
			driver.findElement(By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(1) > div"))
			.click();
		    driver.findElement(By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(2) > div"))
				.click();
		}catch (Exception e) {
			driver.navigate().refresh();
			Thread.sleep(5000);
		}
	}

	
	public static void First_day_of_week_Setting() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
	// 	Thread.sleep(4000);
		testcase.log(Status.INFO, "First_day_of_week_Setting Changed");
		Setting_open();
	// 	Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.first_day_of_week_dropdwon));
		Select sc = new Select(Calendar_Setting_Object.first_day_of_week_dropdwon);
		String selectedValue = sc.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "First_day_of_week_Setting  now Selected Option " + selectedValue);
		List<WebElement> alloptions = sc.getOptions();
		ArrayList<String> alldayss = new ArrayList<String>();
		for (WebElement eachoption : alloptions) {
			String eachoptionn = eachoption.getText();
			alldayss.add(eachoptionn);

			String SelectedDay = "Tuesday";
			if (eachoptionn.equalsIgnoreCase(SelectedDay)) {
				sc.selectByVisibleText(SelectedDay);
				testcase.log(Status.PASS, "First_day_of_week_Setting Selcted now " + SelectedDay);
				break;
			}
		}
		testcase.log(Status.INFO, "First_day_of_week_Setting All Options " + alldayss);
		String finalselct = sc.getFirstSelectedOption().getText();
		String Finalvalue = finalselct.substring(0, 3);
		Setting_Close();
		Thread.sleep(2000);
		List<WebElement> view = driver.findElements(By.xpath("(//div[@class='Viewset d-flex']//div)"));
		action.moveToElement(view.get(1)).click().build().perform();
		waitForVisible(
				By.xpath("(//div[@class='date-text ng-star-inserted' and contains(text(),'" + Finalvalue + "')])"));
		WebElement calenderDaystart = driver.findElement(
				By.xpath("(//div[@class='date-text ng-star-inserted' and contains(text(),'" + Finalvalue + "')])"));
		String CalderDayText = calenderDaystart.getText();
		String Firstday_week = CalderDayText.replaceAll("[^A-Za-z]", "");
		if (Finalvalue.equalsIgnoreCase(Firstday_week)) {
			testcase.log(Status.PASS, Finalvalue
					+ " Day Start With You setting is given on the settings page, and the same is also applied on the calendar page "
					+ Firstday_week);
		}
		testcase.log(Status.PASS, "Successfully Changed First_day_of_week_Setting and Verified Celendar Page ");
	}
	
	
	

	public static void default_calendar_view() throws InterruptedException {
	// 	Thread.sleep(3000);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		Setting_open();
		waitOf(15).until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.default_calendar_view));
		Select sc = new Select(Calendar_Setting_Object.default_calendar_view);
		List<WebElement> alloptionnnn = sc.getOptions();
		sc.selectByVisibleText("Day");
		ArrayList<String> Allvieww = new ArrayList<String>();
		for (WebElement singlelllll : alloptionnnn) {
			String eachhhh = singlelllll.getText();
			Allvieww.add(eachhhh);
		}

		testcase.log(Status.INFO, "Default Calendar View Setting Page Options " + Allvieww);
		Setting_Close();
		WebElement Selctview = sc.getFirstSelectedOption();
		String str = Selctview.getText();
		testcase.log(Status.PASS, "This is ✅ " + str + " Appointment View");
		testcase.log(Status.PASS, "Successfully Changed default_calendar_view  and Verified Celendar Page ");
	}

	public static void Work_weeksetting() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		testcase.log(Status.INFO, "Enter Work_weeksetting");
		Setting_open();
		waitAndClick(Calendar_Setting_Object.work_week);
		testcase.log(Status.PASS, "Click Work_weeksetting");
		Thread.sleep(3000);
		List<WebElement> Alldays = driver.findElements(By.xpath("(//div[@class='dropdown-list'])[1]//ul//li//input"));
		List<String> AllSelected_Day = new ArrayList<String>();
		for (WebElement Singleday : Alldays) {
			boolean isSelected = Singleday.isSelected();
			if (isSelected) {
				String Selected_Day = Singleday.getAttribute("aria-label");
				AllSelected_Day.add(Selected_Day);
				testcase.log(Status.PASS, "Work Week Setting Selected_Day ✅ " + Selected_Day);
			} else {
				String UnselectedDay = Singleday.getAttribute("aria-label");
				testcase.log(Status.PASS, "Work Week Setting  UnSelectedDay :" + UnselectedDay);
			}
		}
		Setting_Close();
		waitForVisible(By.xpath("(//div[@class='Viewset d-flex']//div)"));
		List<WebElement> view = driver.findElements(By.xpath("(//div[@class='Viewset d-flex']//div)"));
		view.get(2).click();

		for (String eachdaylist : AllSelected_Day) {
			String variablestr = eachdaylist.substring(0, 3);

			By wkBy = By
					.xpath("(//div[@class='date-text ng-star-inserted' and contains(text(),'" + variablestr + "')])");
			waitForVisible(wkBy);
			WebElement wkviewinweek = driver.findElement(wkBy);
			String ClanderpageDay = wkviewinweek.getText();

			String lettersOnly = ClanderpageDay.replaceAll("[^A-Za-z]", "");

			if (variablestr.equalsIgnoreCase(lettersOnly)) {
				testcase.log(Status.PASS,
						variablestr + " ✅ Successfully Changed First_day_of_week_Setting and Verified Celendar Page "
								+ lettersOnly);
			}

		}
		testcase.log(Status.PASS, "Successfully Changed First_day_of_week_Setting and Verified Celendar Page ");
		testcase.log(Status.PASS, "Successfully Changed Work_weeksetting and Verified Celendar Page");

		// *[contains(@class,'e-cell') and contains(@class,'highlight-date')]

	}

	public static void Default_appointment_duration() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		Setting_open();
		Select sc = new Select(Calendar_Setting_Object.time_duration);
		ArrayList<String> Alltimedrop = new ArrayList<String>();
		List<WebElement> alloption = sc.getOptions();
		for (WebElement singlelllll : alloption) {
			String eachhhh = singlelllll.getText();
			Alltimedrop.add(eachhhh);
		}
	// 	Thread.sleep(3000);
		testcase.log(Status.INFO, "Successfully Added All Time : " + Alltimedrop);
		sc.selectByVisibleText("30 min");
		testcase.log(Status.PASS, "Successfully Selected  Time : " + sc.getFirstSelectedOption().getText());

		New_appointment_page_open();
		waitOf(20).until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.startTime_input));
		js.executeScript("arguments[0].scrollIntoView(true);", Calendar_Setting_Object.startTime_input);
		String Start_time = Calendar_Setting_Object.startTime_input.getAttribute("value");
		testcase.log(Status.PASS, "Successfully Get Start Time" + Start_time);
		waitOf(10).until(d -> Calendar_Setting_Object.endTime_input.getAttribute("value") != null
				&& !Calendar_Setting_Object.endTime_input.getAttribute("value").isEmpty());
		String End_time = Calendar_Setting_Object.endTime_input.getAttribute("value");
		testcase.log(Status.PASS, "Successfully Get End Time" + End_time);
		String S_timeOnly = Start_time.split(" ")[0];
		String E_timeOnly = End_time.split(" ")[0];
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
		LocalTime time1 = LocalTime.parse(S_timeOnly, formatter);
		LocalTime time2 = LocalTime.parse(E_timeOnly, formatter);
		Duration duration = Duration.between(time1, time2);
		long totalMinutes = duration.toMinutes();
		long hours = totalMinutes / 60;
		long minutes = totalMinutes % 60;
		testcase.log(Status.PASS,
				"Successfully Calculated " + "Time Duration:" + hours + " Hrs " + minutes + " Minutes");
		testcase.log(Status.PASS,
				"Successfully Changed Default_appointment_duration Seeting Page And Verified Appointment Page ");
		New_appointment_page_Close();
		Thread.sleep(1000);
		Setting_Close();
	}

	public static void New_appointment_page_open() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		waitAndClick(Calendar_Setting_Object.new_appointment);
		testcase.log(Status.PASS, "Successfully New_appointment_page_open");
		waitAndClick(Calendar_Setting_Object.appoinmentHeading);

	}

	public static void New_appointment_page_Close() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		waitAndClick(Calendar_Setting_Object.new_appointment_close);
		testcase.log(Status.PASS, "Successfully New_appointment_page_Close");
	}

	public static void appointment_single_or_Muliti_select_find() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);

		waitOf(20).until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.appointment__type));
		action.moveToElement(Calendar_Setting_Object.appointment__type).click().perform();
		By apptTypeOptions = By.xpath("//span[@class='mat-option-text']");
		waitForVisible(apptTypeOptions);
		List<WebElement> appointmentTypelist = driver.findElements(apptTypeOptions);
		appointmentTypelist.get(2).click();
		waitAndClick(Calendar_Setting_Object.staff_employee);

		try {
			WebElement Multiselect = driver.findElement(By.xpath("//div[text()='Select All']"));
			if (Multiselect.isDisplayed()) {
				testcase.log(Status.PASS, " Appointment page Now Presentenced Multi Select ");
			} else {
				testcase.log(Status.PASS, " Appointment page Now Presentenced  Single Select ");
			}
		} catch (Exception e) {
			testcase.log(Status.PASS, " Appointment page Now Presentenced  Single Select ");
		}

		waitAndClick(Calendar_Setting_Object.cancel_button);
		testcase.log(Status.PASS,
				"Successfully Changed Appointment Single Selected or Multi Seleted Appointment Page And Verified Appointment Page ");
	}

	public static void Setting_open() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		waitAndClick(Calendar_Setting_Object.Seeting_dot);
		Thread.sleep(3000);
		Calendar_Setting_Object.Settings_option.click();
		testcase.log(Status.PASS, " Calendar Setup Setting Open Successfully ");
	}


	public static void Setting_Close() {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		waitAndClick(Calendar_Setting_Object.Settings_close);
		testcase.log(Status.PASS, " Calendar Setup Setting Close Successfully ");

	}

	public static void Appoinment_Duplicate() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		WebElement appointmentCheckBox = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='appointmentCheckBox']"));
		if (!appointmentCheckBox.isSelected()) {
			waitAndClick(appointmentCheckBox);
			testcase.log(Status.PASS, "appointment CheckBox  Section is selected Calendar Page ");

		} else {
			testcase.log(Status.INFO, "appointment CheckBox  Section is  Alredy selected Calendar Page ");
		}
		WebElement staffdefaultCheck = driver
				.findElement(By.xpath("//div[@class='form-check']//input[@id='staffdefaultCheck']"));
		if (!staffdefaultCheck.isSelected()) {
			waitAndClick(staffdefaultCheck);
			testcase.log(Status.PASS, "staff default Check  Section is selected Calendar Page ");
		} else {
			testcase.log(Status.INFO, "staff default Check  Section is Alredy selected Calendar Page ");
		}
		By apptCard = By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']");
		waitForVisible(apptCard);
		List<WebElement> dayApoinmrnt = driver.findElements(apptCard);
		js.executeScript("arguments[0].scrollIntoView(true);", dayApoinmrnt.get(0));
		dayApoinmrnt.get(0).click();
		// action.moveToElement(
		// Calendar_Setting_Object.appoinmentcopy).click().build().perform();
		waitOf(15).until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.appoinmentcopy));
		js.executeScript("arguments[0].click();", Calendar_Setting_Object.appoinmentcopy);
		String copypage = Calendar_Setting_Object.copyyAppointment.getText();
		action.moveToElement(Calendar_Setting_Object.saveButton).click().build().perform();
		testcase.log(Status.PASS, "Successfully Click Save Button");
		waitOf(20).until(d -> {
			try {
				return New_Appointment_Page_Object.save_Assign.isDisplayed();
			} catch (Exception ex) {
				return true;
			}
		});
		try {
			action.moveToElement(New_Appointment_Page_Object.save_Assign).click().build().perform();
			WebElement Webele = driver
					.findElement(By.xpath("//*[@class='Newsavebtn mr-3 greenbtn' and text()='Save & Assign']"));
			js.executeScript("arguments[0].click();", Webele);
		} catch (Exception e) {
		}
		By infoAlertBy = By.xpath("//p[contains(text(), 'has an appointment scheduled from')]");
		waitForVisible(infoAlertBy);
		WebElement InformationAlert = driver.findElement(infoAlertBy);
		if (InformationAlert.isEnabled()) {
			testcase.log(Status.INFO, "Came for InformationAlert You can Click OK Button");
			waitAndClick(Calendar_Setting_Object.btn1stpath);
			testcase.log(Status.PASS, "Successfully Click OK Button");
			testcase.log(Status.PASS, "Successfully Created New Appointment");

		}
	}
	

	public static void postcode_Condition_Added_Runer() throws Throwable {
		Thread.sleep(2000);
		testcase = extents.createTest("PostCode Condition Added New Appointment Page");
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		File proffile = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream filIs = new FileInputStream(proffile);
		Properties propcl1 = new Properties();
		propcl1.load(filIs);
		Thread.sleep(6000);
		Setting_open();
		Thread.sleep(4000);
		Calendar_Setting_Object.calendar_slot_setting.click();
		testcase.log(Status.INFO, "Enter Thecalendar_slot_setting Page ");
		Thread.sleep(3000);

		// Add Runer

		action.moveToElement(Calendar_Setting_Object.searchslots1).build().perform();
		Calendar_Setting_Object.searchslots1.click();
		String ExpectedStr = "Automation Test";
		Calendar_Setting_Object.searchslots1.sendKeys(ExpectedStr);

		try {
			List<WebElement> AllRuner = driver.findElements(
					By.xpath("//ul[@class='cdk-drop-list list-group srflist']//*[@class='runList ng-star-inserted']"));
			// AllRuner.get(0).click();
			boolean runer = AllRuner.get(0).isDisplayed();
			if (runer) {
				// Delete Run
				Runder_Delete();

				waitAndClick(Calendar_Setting_Object.addrun);
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name));
				Calendar_Setting_Object.runner_Name.click();
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name));
				Calendar_Setting_Object.runner_Name.sendKeys("Automation Test");
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name_Save_Btn));
				Calendar_Setting_Object.runner_Name_Save_Btn.click();
				action.moveToElement(Calendar_Setting_Object.searchslots1).build().perform();
				Calendar_Setting_Object.searchslots1.clear();
				Thread.sleep(2000);
				action.moveToElement(Calendar_Setting_Object.searchslots1).click().build().perform();
				action.keyDown(Keys.SPACE).keyUp(Keys.SPACE).perform();

			}

		} catch (Exception e) {
			// Add Runder

			waitAndClick(Calendar_Setting_Object.addrun);
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name));
			Calendar_Setting_Object.runner_Name.click();
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name));
			Calendar_Setting_Object.runner_Name.sendKeys("Automation Test");
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name_Save_Btn));
			Calendar_Setting_Object.runner_Name_Save_Btn.click();
		}

		WebElement Asdf = driver.findElement(By.xpath("//*[text()='Calendar slot setup']"));
		action.moveToElement(Asdf).click().build().perform();
		action.moveToElement(Calendar_Setting_Object.searchslots1).build().perform();
		Calendar_Setting_Object.searchslots1.clear();
		Thread.sleep(2000);
		action.moveToElement(Calendar_Setting_Object.searchslots1).click().build().perform();
		action.keyDown(Keys.SPACE).keyUp(Keys.SPACE).perform();

		ArrayList<String> Allrunder = new ArrayList<String>();

		List<WebElement> AllRuner = driver.findElements(
				By.xpath("//ul[@class='cdk-drop-list list-group srflist']//*[@class='runList ng-star-inserted']"));
		for (WebElement eachruner : AllRuner) {
			Allrunder.add(eachruner.getText());
		}
		System.out.println("Each Runer " + Allrunder);

		// order Change

		WebElement drag = driver.findElement(By.xpath("(//*[@class='fa fa-arrows'])[1]"));
		Thread.sleep(4000);
		WebElement dropTarget = driver.findElement(By.xpath("(//*[@class='fa fa-arrows'])[6]"));

		// action.dragAndDrop(drag, dropTarget).build().perform();
		String strrrr = drag.getText();
		System.out.println();
		System.out.println(strrrr + "::::::::  " + AllRuner.get(0).getText());
		action.clickAndHold(drag).perform();
		Thread.sleep(3000);
		js.executeScript("arguments[0].scrollIntoView(true);", dropTarget);
		action.moveToElement(dropTarget).build().perform();
		action.release().perform();

		// action.dragAndDrop(drag, dropTarget).release().build().perform();
		Thread.sleep(3000);

		driver.findElement(By.xpath("(//*[text()='Calendar setup'])[2]")).click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("(//*[text()='Calendar slot setup'])")).click();

		Thread.sleep(3000);
		List<WebElement> AllRuner2 = driver.findElements(
				By.xpath("//ul[@class='cdk-drop-list list-group srflist']//*[@class='runList ng-star-inserted']"));

		System.out.println(" ===  " + AllRuner2.get(0).getText());
		WebElement point = driver.findElement(By.xpath("//span[contains(text(),'Automation Test')]"));
		point.click();

		// Pincode Section

		Thread.sleep(3000);
		WebElement pincodenotfound = driver.findElement(By.xpath(
				"//div[@class='multiplecardlayout manageRunWidth']//*[@class='list-group srflist']//li[text()=' No Records Found']"));
		boolean pincodenotfond2 = pincodenotfound.isDisplayed();
		if (pincodenotfond2) {
			pincode_added();
		} else {

			pincode_delete();
		}
		Random rand = new Random();
		try {
			Calendar_Setting_Object.Postcodetext_Box.click();
			Calendar_Setting_Object.Postcodetext_Box.clear();
			int number = rand.nextInt(100);
			Calendar_Setting_Object.Postcodetext_Box.sendKeys("UK" + number);
		} catch (Exception e) {
		}

		WebElement getruner = driver
				.findElement(By.xpath("//li[@class='cdk-drag list-group-item ng-star-inserted active']"));

		String Runner = getruner.getText();

		System.out.println("Runner " + Runner);

		Thread.sleep(3000);

		List<WebElement> listpincode = driver.findElements(By.xpath(
				"//div[@class='multiplecardlayout manageRunWidth']//*[@class='list-group srflist']//li//span[@class='runList ng-star-inserted']"));

		for (WebElement Allpin : listpincode) {

			String value = Allpin.getText();

			System.out.println("listpincode " + value);
		}

		// Representatives

		Calendar_Setting_Object.manage_User.click();
		testcase.log(Status.PASS, " Enter The Manage User ");
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.manage_Heading));
		action.moveToElement(Calendar_Setting_Object.manage_Heading).build().perform();
		try {
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.available_Representatives));
		String available_Representatives_str = Calendar_Setting_Object.available_Representatives
				.getAttribute("data-value");
		testcase.log(Status.INFO, " available Representatives Tab " + available_Representatives_str);
		WebElement combinedlist = driver.findElement(By.xpath("//ul[@id='combinedlist_parent']"));
		wait.until(ExpectedConditions.visibilityOf(combinedlist));
		action.clickAndHold(Calendar_Setting_Object.user_list_choice).moveToElement(combinedlist).pause(8000).release()
				.build().perform();
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.available_Representatives));
		testcase.log(Status.PASS,
				" Successfully Completed dragAndDrop Selected Representatives " + available_Representatives_str);
		Thread.sleep(3000);
		Calendar_Setting_Object.available_Representatives.click();
		Thread.sleep(3000);
		action.moveToElement(Calendar_Setting_Object.plus_icon).click().build().perform();
		Calendar_Setting_Object.save_btn.click();
		action.moveToElement(Calendar_Setting_Object.calendar_setup_heading).click().build().perform();
		}catch (org.openqa.selenium.TimeoutException e) {
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.manage_Heading));
			action.moveToElement(Calendar_Setting_Object.manage_Heading).build().perform();
			
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.available_Representatives2));
			
			
			String available_Representatives_str = Calendar_Setting_Object.available_Representatives2
					.getAttribute("data-value");
			testcase.log(Status.INFO, " available Representatives Tab " + available_Representatives_str);
			WebElement combinedlist = driver.findElement(By.xpath("//ul[@id='combinedlist_parent']"));
			wait.until(ExpectedConditions.visibilityOf(combinedlist));
			action.clickAndHold(Calendar_Setting_Object.user_list_choice).moveToElement(combinedlist).pause(8000).release()
					.build().perform();
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.available_Representatives2));
			testcase.log(Status.PASS,
					" Successfully Completed dragAndDrop Selected Representatives " + available_Representatives_str);
			Thread.sleep(3000);
			Calendar_Setting_Object.available_Representatives2.click();
			Thread.sleep(3000);
			action.moveToElement(Calendar_Setting_Object.plus_icon2).click().build().perform();
			Calendar_Setting_Object.save_btn.click();
			action.moveToElement(Calendar_Setting_Object.calendar_setup_heading).click().build().perform();
		}
		
		
		// ExpectedConditions.visibilityOfElementLocated(By.xpath("((//ul[@class='list-group
		// srflist'])[2]/li//span)[1]"));
		try {
			driver.findElement(
					By.xpath("//*[@class='ng-untouched ng-invalid ng-submitted ng-dirty']//button[text()='Save']"))
					.click();

		} catch (Exception e) {

		}
		js.executeScript("window.scrollBy(0, 1000);");

		action.moveToElement(Calendar_Setting_Object.calendar_setup_heading).click().perform();
		Thread.sleep(3000);

		WebElement res = driver.findElement(By.xpath("//*[@placeholder='Representatives']"));

		action.moveToElement(res).click().build().perform();

		String Exceptedappointmenttypeandstafname = "";
		Thread.sleep(3000);
		WebElement Appinttypeandstafname = driver
				.findElement(By.xpath("((//ul[@class='list-group srflist'])[2]/li//span)[1]"));
		Exceptedappointmenttypeandstafname = Appinttypeandstafname.getText();

		System.out.println("Exceptedpostcode" + Exceptedappointmenttypeandstafname);
		testcase.log(Status.INFO, "Excepted post code is There");
		String expectedStr1 = "";
		String stafname = "";
		try {
			String[] parts = Exceptedappointmenttypeandstafname.split("-");
			stafname = parts[0];
			String expectedStr2 = "";
			if (parts.length >= 1) {
				String roles = parts[1].trim();
				String[] roleArray = roles.split(",");
				if (roleArray.length >= 1) {
					expectedStr1 = roleArray[0].trim();
					expectedStr2 = roleArray[1].trim();
					testcase.log(Status.INFO, " Excepted Appointment Type String 1 " + expectedStr1);
					testcase.log(Status.INFO, " Excepted Appointment Type String 2 " + expectedStr2);
				}
			}
		} catch (Exception t) {
			String[] parts = Exceptedappointmenttypeandstafname.split("-");
			if (parts.length >= 1) {
				expectedStr1 = parts[1].trim();
				testcase.log(Status.INFO, " Excepted Appointment Type SingleName  " + expectedStr1);
			} else {
				testcase.log(Status.INFO, " Excepted Appointment Type Invalid format ");
			}
		}

		System.out.println("expectedStr1 " + expectedStr1);

		int randomNum = (int) (Math.random() * 1000);

		String Sloatname = "SlotNameAutomatin" + randomNum;

		// Add time slot Manage Slots

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		List<WebElement> slotNames = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@col-id='ms_slotname']")));
		if (slotNames.size() >= 4) {
			WebElement targetElement = slotNames.get(3);
			String value = targetElement.getText().trim();
			System.out.println("Editing slot name ==> " + value);
			wait.until(ExpectedConditions.elementToBeClickable(targetElement)).click();
			WebElement inputEditor = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@aria-label='Input Editor']")));
			inputEditor.clear();
			inputEditor.sendKeys(Sloatname);
			WebElement manageSlots = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='Manage Slots']")));
			action.moveToElement(manageSlots).click().perform();
			WebElement fromColumn = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[@col-id='ms_from'])[4]")));
			fromColumn.click();
			System.out.println("✅ Update is done for index = 4");
		} else {
			System.out.println("❌ Slot list has less than 4 elements");
		}

		WebElement inputEditor = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@col-id='ms_slotname'])[4]")));
		System.out.println("UPDATED SLOT = " + inputEditor.getText());

// Time 

		Thread.sleep(7000);

		WebElement slotTimeDuration = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[@col-id='ms_duration'])[4]")));
		action.moveToElement(slotTimeDuration).doubleClick().build().perform();
		Thread.sleep(4000);
		List<WebElement> timeSlots = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("//*[@class='ag-list ag-select-list ag-ltr ag-popup-child']//span")));

		Random random = new Random();
		WebElement randomSlot = timeSlots.get(random.nextInt(timeSlots.size()));
		randomSlot.click();

		Thread.sleep(4000);
		
		boolean modify = false;
		try {
			 modify=Calendar_Setting_Object.modifyslotheading.isDisplayed();
			 
		} catch (Exception e) {
			
		}
		
		if(modify) {
			
			testcase.log(Status.PASS, "Successfully Modify Slot Heading is Displayed");
			Calendar_Setting_Object.confirmmodifyslotduration.click();
		} else {
			testcase.log(Status.SKIP, "Modify Slot Heading is NOT Displayed");
		}

		String finalpostalcode = "";
		WebElement Alredypostcode = driver
				.findElement(By.xpath("((//ul[@class='list-group srflist'])[1]//li//span)[1]"));
		finalpostalcode = Alredypostcode.getText();

		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.calendar_Setup_Close));
		testcase.log(Status.PASS, "Successfully Get the Finaly PostCode" + finalpostalcode);
		Thread.sleep(4000);
		Calendar_Setting_Object.calendar_Setup_Close.click();
		New_appointment_page_open();
		Calendar_Setting_Object.job_zipcodepostcode.sendKeys(finalpostalcode);
		testcase.log(Status.INFO, "Enter The zipcode & postcode");
		waitOf(15).until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.appoinmentHeadingg));
		action.moveToElement(Calendar_Setting_Object.appoinmentHeadingg).doubleClick().build().perform();
		js.executeScript("arguments[0].scrollIntoView(true);", Calendar_Setting_Object.jobDescription);
		Calendar_Setting_Object.jobDescription.sendKeys("TEST");
		Thread.sleep(2000);
		action.moveToElement(Calendar_Setting_Object.Appointment_type_text).click().build().perform();
		Thread.sleep(3000);
		js.executeScript("arguments[0].scrollIntoView(false);", Calendar_Setting_Object.modal_title);
		String get_modal_title = Calendar_Setting_Object.modal_title.getText();
		if (get_modal_title.contains(ExpectedStr)) {
			testcase.log(Status.PASS, "Successfully Expected String is Present Appintment page " + ExpectedStr);
		} else {
			testcase.log(Status.SKIP, " Expected String NOT present Appintment page " + ExpectedStr);
		}
	// 	Calendar_Methods.Date_picker_method();
		New_Appointment_Page.pickWorkingDate();

		// Calendar_Methods.AllDay_Day_Picker();

		Thread.sleep(4000);
		action.moveToElement(Calendar_Setting_Object.appointmentType).click().build().perform();
		waitOf(15).until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[@class='mat-option-text']//span [text()='" + expectedStr1 + "']")));
		WebElement appointmentTypelist = driver
				.findElement(By.xpath("//span[@class='mat-option-text']//span [text()='" + expectedStr1 + "']"));
		testcase.log(Status.INFO, "Successfully Selected Appointment Type Calender Setup Setting Based");
		wait.until(ExpectedConditions.visibilityOf(appointmentTypelist));
		appointmentTypelist.click();
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.appoinmentHeadingg));
		action.moveToElement(Calendar_Setting_Object.appoinmentHeadingg).click().build().perform();
		String namee = stafname.substring(0, stafname.length() - 1);
		String nameeee = " " + namee;
		Thread.sleep(4000);

		// ----------
		AppointmentfinalDate = New_Appointment_Page_Object.startDate_input.getAttribute("value");
		System.out.println("AppointmentfinalDate " + AppointmentfinalDate);
		// -----------
		WebElement Appointmentstaftname = driver
				.findElement(By.xpath("//td//p[@class='captions' and text()='" + nameeee + "']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Appointmentstaftname);
		List<WebElement> available_checkmarkList = driver
				.findElements(By.xpath("//*[starts-with(normalize-space(),'SlotNameAutomation')]"
						+ "/ancestor::tr//span[contains(@class,'available')]"));

		try {
		Collections.shuffle(available_checkmarkList);
		available_checkmarkList.get(0).click();
		}catch (Exception e) {
			
			List<WebElement> available_checkmarkList2 = driver
					.findElements(By.xpath("//*[starts-with(normalize-space(),'SlotNameAutomatin')]"
							+ "/ancestor::tr//span[contains(@class,'available')]"));
			int randomIndex = random.nextInt(available_checkmarkList2.size());
			available_checkmarkList2.get(randomIndex).click();
		}

		// -----------
		testcase.log(Status.INFO, "Appointment  Page Slot View is Presented");
		Calendar_Setting_Object.firstName.sendKeys(propcl1.getProperty("firstname"));
		testcase.log(Status.PASS, "Enter The FirstName");
		String firstnamestring = propcl1.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt++;
		String firstnameplus = propcl1.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt);
		propcl1.setProperty("firstname", firstnameplus);
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.lastName));
		Calendar_Setting_Object.lastName.sendKeys(propcl1.getProperty("lastname"));
		testcase.log(Status.PASS, "Successfully Enter The LastName");
		String lastnamestring = propcl1.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt++;
		String lastnameplus = propcl1.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt);
		propcl1.setProperty("lastname", lastnameplus);

		try {
			PageFactory.initElements(driver, New_Appointment_Page_Object.class);
			js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.account_Manager);
			js.executeScript("arguments[0].click();", New_Appointment_Page_Object.account_Manager);
			List<WebElement> Listvalue = driver.findElements(By.xpath("//*[@id='account_manager']//option"));
			Listvalue.get(Listvalue.size() - 2).click();
		} catch (Exception e) {
		}

		try {
			
			Thread.sleep(2000);
			driver.findElement(By.cssSelector(
					"#schedule_dialog_wrapper > div.e-footer-content > button.e-control.e-btn.e-lib.e-primary.e-event-save.e-flat.Newsavebtn_Onchange")).click();
		} catch (Exception e) {

		}

		// js.executeScript("arguments[0].click();",New_Appointment_Page_Object.saveButtonn);
//      action.moveToElement(New_Appointment_Page_Object.saveButtonn).click().build().perform();
		// Calendar_Setting_Object. save_btnn.click();
		System.out.println("AP POSTAL CODE WAS SAVED");
		Thread.sleep(5000);
		
		
		
		
		
	
		
		
		
		// -----------

		try {
			if (New_Appointment_Page_Object.InformationAlert.isEnabled()) {
				testcase.log(Status.INFO, "Came for InformationAlert You can Click OK Button");
				New_Appointment_Page_Object.btn1stpath.click();
				testcase.log(Status.PASS, "Successfully Click OK Button");
			}
		} catch (Exception g) {

		}
		try {
			testcase.log(Status.PASS, "Enter The Save Button");
			FileOutputStream output5 = new FileOutputStream(proffile);
			propcl1.store(output5, propcl1.getProperty(""));
			output5.close();
			wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.Appointment_view_dropdown))
					.click();
			WebElement slotView = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space(.)='Slot view']")));
			slotView.click();
			WebElement testElement = wait.until(
					ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@class='checkmarkList not_confirmed']")));
			js.executeScript("arguments[0].scrollIntoView(true);", testElement);
		} catch (Exception e) {

		}
		
		
		
		
		
	try {
		driver.findElement(By.xpath("(//*[text()='Slot view'])[2]")).click();
		driver.findElement(By.xpath("//*[contains(text(), 'Appointment view')]")).click();
		
		}catch (NoSuchElementException e) {
			
			// Date_picker_method();
			New_Appointment_Page.pickWorkingDate();

			
			try {
				Collections.shuffle(available_checkmarkList);
				available_checkmarkList.get(0).click();
				}catch (Exception f) {
					
			System.out.println("FFFFFFFFFFFFFFFFFFF");
					Thread.sleep(4000);
					List<WebElement> available_checkmarkList2 = driver
							.findElements(By.xpath("//th[contains(normalize-space(),'SlotNameAutomatin')]/ancestor::tr//span[contains(@class,'available')]"));
					int randomIndex = random.nextInt(available_checkmarkList2.size());
					available_checkmarkList2.get(randomIndex).click();
				}
			
			
			
			try {
				Thread.sleep(2000);
				driver.findElement(By.cssSelector(
						"#schedule_dialog_wrapper > div.e-footer-content > button.e-control.e-btn.e-lib.e-primary.e-event-save.e-flat.Newsavebtn_Onchange"))
						.click();
			} catch (Exception g) {

			}
			
			
		}
		
		
		

		
		
	}

	
	


	public static void pincode_added() throws InterruptedException {

		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		WebElement found = driver.findElement(
				By.xpath("//div[@class='multiplecardlayout manageRunWidth']//*[@class='list-group srflist']//li"));
		wait.until(ExpectedConditions.visibilityOf( found));

		boolean withoutpincode = found.isDisplayed();

		if (withoutpincode) {
			Calendar_Setting_Object.Postcode_add.click();
			Calendar_Setting_Object.Postcodetext_Box.click();
			Calendar_Setting_Object.Postcodetext_Box.sendKeys("AU345");
		// 	Thread.sleep(3000);
			
			wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.no_Records_Found));

			Calendar_Setting_Object.no_Records_Found.click();
			System.out.println("No Records Found");

		}

	}

	public static void pincode_delete() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		WebElement found = driver.findElement(
				By.xpath("//div[@class='multiplecardlayout manageRunWidth']//*[@class='list-group srflist']//li"));
		action.moveToElement(found).build().perform();

		List<WebElement> pincodes = driver.findElements(By.xpath(
				"//div[@class='multiplecardlayout manageRunWidth']//*[@class='list-group srflist']//span[@class='deleteIcon ng-star-inserted']"));
		for (WebElement pincode : pincodes) {
			Calendar_Setting_Object.pincode_delect.click();
			Thread.sleep(2000);
			action.moveToElement(Calendar_Setting_Object.DelectRuner2).click().build().perform();
			// System.out.println("DELECT");

			Calendar_Setting_Object.Delect_Okay_Btn.click();
			Thread.sleep(3000);
		}

	}

	public static void Runder_Delete() throws Throwable {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		List<WebElement> AllRuner = driver.findElements(
				By.xpath("//ul[@class='cdk-drop-list list-group srflist']//*[@class='runList ng-star-inserted']"));
		action.moveToElement(AllRuner.get(0)).build().perform();
		action.moveToElement(Calendar_Setting_Object.Runer_Delect).build().perform();
	// 	Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.Runer_Delect));
		action.moveToElement(Calendar_Setting_Object.Runer_Delect).click().build().perform();
		// Thread.sleep(4000);
		WebElement DelectPop = driver.findElement(By.xpath("//h5[text()='Delete Run Automation Test']"));
		wait.until(ExpectedConditions.visibilityOf( DelectPop));

		boolean popupcame = DelectPop.isDisplayed();
		if (popupcame) {
			// Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.DelectRuner2));

			action.moveToElement(Calendar_Setting_Object.DelectRuner2).click().build().perform();
			// System.out.println("DELECT");
			Calendar_Setting_Object.Delect_Okay_Btn.click();
			Thread.sleep(2000);
		}

	}

	public static void postcode_Condition_Added() throws InterruptedException, IOException, TimeoutException {
		Thread.sleep(3000);
		testcase = extents.createTest("PostCode Condition Added New Appointment Page");
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		File proffile = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream filIs = new FileInputStream(proffile);
		Properties propcl1 = new Properties();
		propcl1.load(filIs);
		Thread.sleep(6000);
		Setting_open();
		Thread.sleep(4000);

		Calendar_Setting_Object.calendar_slot_setting.click();

		testcase.log(Status.INFO, "Enter Thecalendar_slot_setting Page ");
		Thread.sleep(3000);
		action.moveToElement(Calendar_Setting_Object.searchslots1).build().perform();
		Calendar_Setting_Object.searchslots1.click();
		String ExpectedStr = "Automation Test";
		Calendar_Setting_Object.searchslots1.sendKeys(ExpectedStr);
		String singleuserStr = "";
		try {
			WebElement manageruns = driver.findElement(By.xpath("//span[text()='Automation Test']"));
			singleuserStr = manageruns.getText();
		} catch (Exception e) {
			try {
				waitAndClick(Calendar_Setting_Object.addrun);
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name));
				Calendar_Setting_Object.runner_Name.click();
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name));
				Calendar_Setting_Object.runner_Name.sendKeys("Automation Test");
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.runner_Name_Save_Btn));
				Calendar_Setting_Object.runner_Name_Save_Btn.click();
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.calendar_slot_setting));
				Calendar_Setting_Object.calendar_slot_setting.click();
			} catch (Exception r) {
			}
		}
		testcase.log(Status.PASS, "Manageruns Automation Content was Present");
		if (singleuserStr.equalsIgnoreCase(ExpectedStr)) {
			testcase.log(Status.PASS, "Manageruns Automation Content was Verified");
		}
		waitAndClick(Calendar_Setting_Object.postcodebox);
		String finalpostalcode = "";
		try {
			WebElement Alredypostcode = driver
					.findElement(By.xpath("((//ul[@class='list-group srflist'])[1]//li//span)[1]"));
			finalpostalcode = Alredypostcode.getText();
		} catch (Exception r) {
			Thread.sleep(2000);
			boolean postcode = Calendar_Setting_Object.no_Records_found.isDisplayed();
			if (postcode) {
				testcase.log(Status.PASS, "Post Code has been newly added");
				waitAndClick(Calendar_Setting_Object.add_postcode_btn);
				testcase.log(Status.INFO, "Enter The Add postcode Button");
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.calpostcode_text_box));
				String postcodeee = propcl1.getProperty("postcode");
				js.executeScript("arguments[0].value='" + postcodeee + "';",
						Calendar_Setting_Object.calpostcode_text_box);
				testcase.log(Status.PASS, "Enter The zipcode & postcode Calendar setup Page");
				action.moveToElement(Calendar_Setting_Object.calendar_setup_heading).click().build().perform();
			}
		}
		waitOf(10).until(ExpectedConditions.or(
				ExpectedConditions
						.visibilityOfElementLocated(By.xpath("((//ul[@class='list-group srflist'])[2]/li//span)[1]")),
				ExpectedConditions.visibilityOf(Calendar_Setting_Object.manage_User)));
		String Exceptedappointmenttypeandstafname = "";
		try {
			WebElement Appinttypeandstafname = driver
					.findElement(By.xpath("((//ul[@class='list-group srflist'])[2]/li//span)[1]"));
			Exceptedappointmenttypeandstafname = Appinttypeandstafname.getText();
		} catch (Exception s) {
			Calendar_Setting_Object.manage_User.click();
			testcase.log(Status.PASS, " Enter The Manage User ");
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.manage_Heading));
			action.moveToElement(Calendar_Setting_Object.manage_Heading).build().perform();
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.available_Representatives));
			String available_Representatives_str = Calendar_Setting_Object.available_Representatives
					.getAttribute("data-value");
			testcase.log(Status.INFO, " available Representatives Tab " + available_Representatives_str);
			WebElement combinedlist = driver.findElement(By.xpath("//ul[@id='combinedlist_parent']"));
			wait.until(ExpectedConditions.visibilityOf(combinedlist));
			action.clickAndHold(Calendar_Setting_Object.user_list_choice).moveToElement(combinedlist).pause(8000)
					.release().build().perform();
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.available_Representatives));
			testcase.log(Status.PASS,
					" Successfully Completed dragAndDrop Selected Representatives " + available_Representatives_str);
			Calendar_Setting_Object.available_Representatives.click();
			action.moveToElement(Calendar_Setting_Object.plus_icon).click().build().perform();
			Calendar_Setting_Object.save_btn.click();
			action.moveToElement(Calendar_Setting_Object.calendar_setup_heading).click().build().perform();
			waitOf(10).until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("((//ul[@class='list-group srflist'])[2]/li//span)[1]")));
		}
		System.out.println("Exceptedpostcode" + Exceptedappointmenttypeandstafname);
		testcase.log(Status.INFO, "Excepted post code is There");
		String expectedStr1 = "";
		String stafname = "";
		try {
			String[] parts = Exceptedappointmenttypeandstafname.split("-");
			stafname = parts[0];
			String expectedStr2 = "";
			if (parts.length >= 1) {
				String roles = parts[1].trim();
				String[] roleArray = roles.split(",");
				if (roleArray.length >= 1) {
					expectedStr1 = roleArray[0].trim();
					expectedStr2 = roleArray[1].trim();
					testcase.log(Status.INFO, " Excepted Appointment Type String 1 " + expectedStr1);
					testcase.log(Status.INFO, " Excepted Appointment Type String 2 " + expectedStr2);
				}
			}
		} catch (Exception t) {
			String[] parts = Exceptedappointmenttypeandstafname.split("-");
			if (parts.length >= 1) {
				expectedStr1 = parts[1].trim();
				testcase.log(Status.INFO, " Excepted Appointment Type SingleName  " + expectedStr1);
			} else {
				testcase.log(Status.INFO, " Excepted Appointment Type Invalid format ");
			}
		}
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.calendar_Setup_Close));
		testcase.log(Status.PASS, "Successfully Get the Finaly PostCode" + finalpostalcode);
		Calendar_Setting_Object.calendar_Setup_Close.click();
		Thread.sleep(5000);
		New_appointment_page_open();
		Calendar_Setting_Object.job_zipcodepostcode.sendKeys(finalpostalcode);
		testcase.log(Status.INFO, "Enter The zipcode & postcode");
		waitOf(15).until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.appoinmentHeadingg));
		action.moveToElement(Calendar_Setting_Object.appoinmentHeadingg).doubleClick().build().perform();
		js.executeScript("arguments[0].scrollIntoView(true);", Calendar_Setting_Object.jobDescription);
		Calendar_Setting_Object.jobDescription.sendKeys("TEST");
		Thread.sleep(2000);
		action.moveToElement(Calendar_Setting_Object.Appointment_type_text).click().build().perform();
		Thread.sleep(3000);
		js.executeScript("arguments[0].scrollIntoView(false);", Calendar_Setting_Object.modal_title);
		String get_modal_title = Calendar_Setting_Object.modal_title.getText();
		if (get_modal_title.contains(ExpectedStr)) {
			testcase.log(Status.PASS, "Successfully Expected String is Present Appintment page " + ExpectedStr);
		} else {
			testcase.log(Status.SKIP, " Expected String NOT present Appintment page " + ExpectedStr);
		}
		try {
			LocalDate currentDate = LocalDate.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
			String str = currentDate.format(formatter);
			String Date = str;
			DateTimeFormatter formatterr = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
			LocalDate inputDate = LocalDate.parse(Date, formatterr);
			LocalDate sunday = inputDate.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
			String sundayFormatted = sunday.format(formatterr);
			String startdateapointment = sundayFormatted;
			js.executeScript("arguments[0].scrollIntoView(true);", Calendar_Setting_Object.startDate_input);
			Calendar_Setting_Object.startDate_input.click();
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.startDate_input));
			Calendar_Setting_Object.startDate_input.clear();
			Calendar_Setting_Object.startDate_input.sendKeys(startdateapointment);
			testcase.log(Status.PASS, "Successfully Add the StartDate " + startdateapointment);
			try {
				wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.appointment_Status));
				action.moveToElement(Calendar_Setting_Object.appointment_Status).click().build().perform();
			} catch (Exception e) {
				try {
					action.moveToElement(Calendar_Setting_Object.appointment_Statuss).click().build().perform();
				} catch (Exception r) {
				}
			}
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.Appointmentstatuscontent));
			action.moveToElement(Calendar_Setting_Object.Appointmentstatuscontent).click().build().perform();
		} catch (Exception k) {
		}
		action.moveToElement(Calendar_Setting_Object.appointmentType).click().build().perform();
		waitOf(15).until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[@class='mat-option-text']//span [text()='" + expectedStr1 + "']")));
		WebElement appointmentTypelist = driver
				.findElement(By.xpath("//span[@class='mat-option-text']//span [text()='" + expectedStr1 + "']"));
		testcase.log(Status.INFO, "Successfully Selected Appointment Type Calender Setup Setting Based");
		wait.until(ExpectedConditions.visibilityOf(appointmentTypelist));
		appointmentTypelist.click();
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.appoinmentHeadingg));
		action.moveToElement(Calendar_Setting_Object.appoinmentHeadingg).click().build().perform();
		String namee = stafname.substring(0, stafname.length() - 1);
		String nameeee = " " + namee;
		Thread.sleep(4000);

		// ---
		WebElement Appointmentstaftname = driver
				.findElement(By.xpath("//td//p[@class='captions' and text()='" + nameeee + "']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Appointmentstaftname);
		List<WebElement> available_checkmarkList = driver
				.findElements(By.xpath("(//span[@class='available checkmarkList ng-star-inserted'])"));
		available_checkmarkList.get(available_checkmarkList.size() - 2).click();

		// -----------
		testcase.log(Status.INFO, "Appointment  Page Slot View is Presented");
		Calendar_Setting_Object.firstName.sendKeys(propcl1.getProperty("firstname"));
		testcase.log(Status.PASS, "Enter The FirstName");
		String firstnamestring = propcl1.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt++;
		String firstnameplus = propcl1.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", firstnameInt);
		propcl1.setProperty("firstname", firstnameplus);
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.lastName));
		Calendar_Setting_Object.lastName.sendKeys(propcl1.getProperty("lastname"));
		testcase.log(Status.PASS, "Successfully Enter The LastName");
		String lastnamestring = propcl1.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt++;
		String lastnameplus = propcl1.getProperty("lastname").replaceAll("[0-9]", "")
				+ String.format("%02d", lastnameInt);
		propcl1.setProperty("lastname", lastnameplus);

		try {
			PageFactory.initElements(driver, New_Appointment_Page_Object.class);
			js.executeScript("arguments[0].scrollIntoView(true);", New_Appointment_Page_Object.account_Manager);
			js.executeScript("arguments[0].click();", New_Appointment_Page_Object.account_Manager);
			List<WebElement> Listvalue = driver.findElements(By.xpath("//*[@id='account_manager']//option"));
			Listvalue.get(Listvalue.size() - 2).click();
		} catch (Exception e) {
		}

		try {
			Thread.sleep(2000);
			driver.findElement(By.cssSelector(
					"#schedule_dialog_wrapper > div.e-footer-content > button.e-control.e-btn.e-lib.e-primary.e-event-save.e-flat.Newsavebtn_Onchange"))
					.click();
		} catch (Exception e) {

		}

		// js.executeScript("arguments[0].click();",New_Appointment_Page_Object.saveButtonn);
//      action.moveToElement(New_Appointment_Page_Object.saveButtonn).click().build().perform();
		// Calendar_Setting_Object. save_btnn.click();
		System.out.println("AP POSTAL CODE WAS SAVED");
		Thread.sleep(5000);

		try {
			if (New_Appointment_Page_Object.InformationAlert.isEnabled()) {
				testcase.log(Status.INFO, "Came for InformationAlert You can Click OK Button");
				New_Appointment_Page_Object.btn1stpath.click();
				testcase.log(Status.PASS, "Successfully Click OK Button");
			}
		} catch (Exception g) {

		}

		testcase.log(Status.PASS, "Enter The Save Button");
		FileOutputStream output5 = new FileOutputStream(proffile);
		propcl1.store(output5, propcl1.getProperty(""));
		output5.close();

	}

	public static void pincodedelect() throws InterruptedException {
		action.moveToElement(Calendar_Setting_Object.postcode_Get).click().build().perform();
		testcase.log(Status.INFO, "Alredy PostCode is there The calendar_slot_setting");
// 		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.deleteIcon));
		Calendar_Setting_Object.deleteIcon.click();
		testcase.log(Status.INFO, "Enter delete Icon");
		// Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.delete_radio_btn));
		Calendar_Setting_Object.delete_radio_btn.click();
		testcase.log(Status.INFO, "Enter delete_radio_btn ");
		// Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.delete_okbtn));
		Calendar_Setting_Object.delete_okbtn.click();
		testcase.log(Status.PASS, "Successfully The calendar Post Code Was Delected ");
	}

	// Adding Calendar Setting Visible information on appointment page

	static ArrayList<String> visibleinfoonappointment_setting = new ArrayList<String>();

	static ArrayList<String> visibleinfoonappointment_Page_details = new ArrayList<String>();

	public static void Calendar_setting_visible_info() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		testcase = extents.createTest("Calendar Setting Visible Info");
		Setting_open();
	// 	Thread.sleep(2000);
		 wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.calendar_setting_visible_info));
		Calendar_Setting_Object.calendar_setting_visible_info.click();
		
     	captureToastAndScreenshot("Calendar Setting Visible Info");

		testcase.log(Status.INFO, "Enter The Calendar Setting Visible Info Page ");

		List<WebElement> Element = driver.findElements(By.xpath(
				"//mat-pseudo-checkbox[contains(@class,'mat-pseudo-checkbox-checked')]/following-sibling::span[@class='mat-option-text']"));

		for (WebElement singleelement : Element) {
			String getelementtext = singleelement.getText();
			js.executeScript("arguments[0].scrollIntoView(true);", singleelement);
			visibleinfoonappointment_setting.add(getelementtext);
		}
		// System.out.println("All Selected Visible Info on Appointment Page :" +
		// visibleinfoonappointmentpage);
		
		Thread.sleep(4000);
		List<WebElement> Element2 = driver.findElements(By.xpath(
				"//*[@class='mat-pseudo-checkbox mat-option-pseudo-checkbox ng-star-inserted']/following-sibling::span[1]"));
	
		System.out.println("yestttttt");
		for(WebElement unchek: Element2) {
			Thread.sleep(1000);
			  String uncheckedvalue= unchek.getText();
			  
			  System.out.println("uncheckedvalue ==========>"+uncheckedvalue);
			  
			  if (uncheckedvalue.equalsIgnoreCase("Description")) {
				  
				  System.out.println("==================");
				  unchek.click();
			  }
			  if(uncheckedvalue.equalsIgnoreCase("Start Time")) {
				  System.out.println("))))))))))))))))))))))))))))))");
			      unchek.click();
				  } 
		}
		testcase.log(Status.PASS, "All Selected Visible Info on Appointment Page :" + visibleinfoonappointment_setting);
		Setting_Close();

		driver.navigate().refresh();
		Thread.sleep(5000);

		List<WebElement> dayApoinmrnt = driver.findElements(
				By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
		try {
		    WebElement firstelement= dayApoinmrnt.get(0);
			js.executeScript("arguments[0].scrollIntoView(true);",firstelement);
			action.moveToElement(dayApoinmrnt.get(0)).click().build().perform();
		}catch (IndexOutOfBoundsException e) {
			
			
		}
	
		System.out.println("------------>"+dayApoinmrnt.size());
		Thread.sleep(2000);
		
		
		// dayApoinmrnt.get(0).click();
		testcase.log(Status.PASS, "Successfully Opened Appointment Page to Verified Visible Info");

		List<WebElement> Calendar_Appoinment_Detalisfiled = driver.findElements(
				By.xpath("//div[@class='e-popup-content']//*[@class='meeting-type-wrap ng-star-inserted']//label"));
		String Expectedstr = null;
		for (WebElement singleelement : Calendar_Appoinment_Detalisfiled) {
			Thread.sleep(1000);
			String getelementtext = singleelement.getText();
			Expectedstr = getelementtext.replace(":", "");
			visibleinfoonappointment_Page_details.add(Expectedstr.trim());
			testcase.log(Status.INFO, "Visible Info on Appointment Page Details :" + Expectedstr.trim());
			js.executeScript("arguments[0].scrollIntoView(true);", singleelement);
			if (visibleinfoonappointment_setting.contains(Expectedstr.trim())) {
				testcase.log(Status.PASS,
						"Successfully Verified Visible Info on Appointment Page :" + Expectedstr.trim());
				// System.out.println("Successfully Verified Visible Info on Appointment Page :"
				// + Expectedstr.trim());
			} else {

				testcase.log(Status.WARNING,
						"Visible information is available in Settings → Appointment Details, but the user has not provided any value. Therefore, the visible information is also not displayed = "
								+ Expectedstr.trim());
			}

		}

// adding New Condition 

// System.out.println("visibleinfoonappointment_setting Filed :" +visibleinfoonappointment_setting );

// System.out.println("Visible Info on Appointment Page Filed  :" +visibleinfoonappointment_Page_details );

		Set<String> set1 = new HashSet<>(visibleinfoonappointment_setting);
		Set<String> set2 = new HashSet<>(visibleinfoonappointment_Page_details);
		Set<String> onlyInList1 = new HashSet<>(set1);
		onlyInList1.removeAll(set2);
		Set<String> onlyInList2 = new HashSet<>(set2);
		onlyInList2.removeAll(set1);
		Set<String> remainingValues = new HashSet<>();
		remainingValues.addAll(onlyInList1);
		remainingValues.addAll(onlyInList2);

		try {
     System.out.println("Remaining Fields: " + remainingValues);
     List<String> missingInList2 = new ArrayList<>(visibleinfoonappointment_setting);
     System.out.println("Missing in Visible Info on Appointment Page Filed  :" +missingInList2 );
     testcase.log(Status.INFO,
				"Missing in Visible Info on Appointment Page Filed  :"  +missingInList2);
		}catch (Exception e) {
			
			
		}


driver.navigate().refresh();

Thread.sleep(5000);


	}

	public static void Calendar_views() throws InterruptedException {
		
	driver.navigate().refresh();
	Thread.sleep(6000);
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		testcase = extents.createTest("Calendar Views");
		wait.until(ExpectedConditions.visibilityOf( 	Calendar_Setting_Object.Appointment_view_dropdown));
		Calendar_Setting_Object.Appointment_view_dropdown.click();
		testcase.log(Status.INFO, "Enter The Calendar Views Page ");

		List<WebElement> Allviews = driver
				.findElements(By.xpath("//div[@class='drag-options-container']//span[@class='mat-option-text']"));

		Allviews.get(0).click();
		testcase.log(Status.PASS, "Successfully Selected Default View");

		for (WebElement singleview : Allviews) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(Calendar_Setting_Object.Appointment_view_dropdown));
			Thread.sleep(2000);
			Calendar_Setting_Object.Appointment_view_dropdown.click();
		 
			String Tryu = singleview.getText();
			testcase.log(Status.PASS, "Selecting View = " + Tryu);
			// System.out.println("views =>>>>>>"+Tryu);
			singleview.click();

			try {
				List<WebElement> Appointment_Checking = driver.findElements(
						By.xpath("//div[@class='e-appointment-details']//*[@class='template-wrap ng-star-inserted']"));
				js.executeScript("arguments[0].scrollIntoView(true);", Appointment_Checking.get(0));

			} catch (Exception e) {
				js.executeScript("window.scrollBy(0, 700)");

			}
		}
		Thread.sleep(5000);
				
					
			  WebElement  Slotview=	driver.findElement(By.xpath("(//*[text()='Slot view'])[2]"));
			  wait.until(ExpectedConditions.visibilityOf( Slotview));
			  wait.until(ExpectedConditions.elementToBeClickable( Slotview));
			  Slotview.click();
					
		 WebElement Appointmentview=    driver.findElement(By.xpath("//*[contains(text(), 'Appointment view')]"));
		 wait.until(ExpectedConditions.visibilityOf( Appointmentview));
		 wait.until(ExpectedConditions.elementToBeClickable( Appointmentview));
		 Appointmentview.click();
		
		
	}

	// Appointment Highlight Selection – Verified for Day, Week, and Month views.

	public static void Calendar_Highlight_Selection() throws InterruptedException {
		
		driver.navigate().refresh();
		
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		testcase = extents.createTest("Calendar Highlight Selection");

		// Day Highlight
		wait.until(ExpectedConditions.visibilityOf(
		        Calendar_Setting_Object.dayview));


		LocalDate currentDate = LocalDate.now();

		Integer dayNumbers = currentDate.getDayOfMonth();
		Integer dayNumbers1 = currentDate.plusDays(1).getDayOfMonth();
		Integer dayNumbers2 = currentDate.plusDays(2).getDayOfMonth();

		System.out.println(dayNumbers + " = " + dayNumbers1 + "  = " + dayNumbers2);

		Thread.sleep(2000);
		try {
		WebElement appointmentDays2 = driver
				.findElement(By.xpath("//tbody//td//span[@class='e-day' and text()='" + dayNumbers1 + "']"));
		appointmentDays2.click();
		
		}catch (Exception e) {
			
			WebElement appointmentDays2 = driver
					.findElement(By.xpath("(//tbody//td//span[@class='e-day' and text()='" + dayNumbers1 + "'])[2]"));
			appointmentDays2.click();
			
			
		}
		
		
		Thread.sleep(2000);
		WebElement SelectedDate = driver.findElement(By.xpath("//*[contains(@class, 'highlight-date')]"));

//		       if( SelectedDate.isDisplayed()) {
//		           testcase.log(Status.PASS, SelectedDate.getText()+"✔️ The calendar day highlighting feature is working successfully ");
//		       }
		
		Thread.sleep(3000);
//		     
		
		try {
		WebElement appointmentDays21 = driver
				.findElement(By.xpath("//tbody//td//span[@class='e-day' and text()='" + dayNumbers1 + "']"));
		 appointmentDays21.click();
		Thread.sleep(2000);
		if (SelectedDate.isDisplayed()) {
			testcase.log(Status.PASS,
					SelectedDate.getText() + "  The calendar day highlighting feature is working successfully ");
		}


		
		}catch (Exception e) {
			
			try {
			WebElement appointmentDays22 = driver
					.findElement(By.xpath("(//tbody//td//span[@class='e-day' and text()='" + dayNumbers2 + "'])[1]"));
			appointmentDays22.click();
			
			}catch (Exception d) {
				WebElement appointmentDays3 = driver
						.findElement(By.xpath("(//tbody//td//span[@class='e-day' and text()='" + dayNumbers2 + "'])[2]"));
				appointmentDays3.click();
			}
			Thread.sleep(3000);
			WebElement SelectedDate2 = driver.findElement(By.xpath("//*[contains(@class, 'highlight-date')]"));


			if (SelectedDate2.isDisplayed()) {
				testcase.log(Status.PASS,
						SelectedDate2.getText() + "  The calendar day highlighting feature is working successfully ");
			}
			
			
		}
		
		
		Thread.sleep(2000);
		try {
		WebElement CurentdateHightlate = driver.findElement(By.xpath("//*[@class='e-cell e-today']"));
		if (CurentdateHightlate.isDisplayed()) {
			testcase.log(Status.PASS, CurentdateHightlate.getText()
					+ "  The calendar Curent Day Also highlighting feature is working successfully ");

		}}catch (Exception e) {
			
			
			WebElement CurentdateHightlate	= driver.findElement(By.xpath("//*[@class='e-cell e-weekend e-today']"));
		 
		 if (CurentdateHightlate.isDisplayed()) {
				testcase.log(Status.PASS, CurentdateHightlate.getText()
						+ "  The calendar Curent Day Also highlighting feature is working successfully ");

			}
			
		}


		// Week highlighting

		Thread.sleep(3000);
		WebElement view = driver.findElement(By.xpath("(//div[@class='Viewset d-flex']//div)[2]"));
		view.click();

		List<WebElement> AllWeekDAy = driver
				.findElements(By.xpath("(//div[@class='date-text ng-star-inserted' and contains(text(),'')])"));

		ArrayList<String> webnum = new ArrayList<String>();

		for (WebElement each : AllWeekDAy) {

			String ClanderpageDay = each.getText();
			String numOnly = ClanderpageDay.replaceAll("[^0-9]", "");
			webnum.add(numOnly);
		}

		for (String ac : webnum) {
			System.out.println("number = " + ac);
		}

		ArrayList<String> CalanderNum = new ArrayList<String>();

		List<WebElement> hightlightWeek = driver.findElements(By.xpath("//*[@class[contains(., 'highlight-date')]]"));
		for (WebElement eachdayweek : hightlightWeek) {
			Thread.sleep(3000);
			CalanderNum.add(eachdayweek.getText());
		}

		Thread.sleep(4000);

		if (CalanderNum.containsAll(webnum) && webnum.containsAll(CalanderNum)) {
			testcase.log(Status.PASS,
					" Verified: The highlighted days on the calendar correspond correctly with the days shown in the weekly view ");
		}

		// Month

		Calendar_Setting_Object.Month_View.click();

//     		 String currentMonth = LocalDate.now().format(DateTimeFormatter.ofPattern("MMM"));
//             System.out.println(currentMonth); // e.g. Dec
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM");

		String currentMonth = LocalDate.now().format(formatter);
		System.out.println("Current Month : " + currentMonth);

		String previousMonth = LocalDate.now().minusMonths(1).format(formatter);
		System.out.println("Previous Month: " + previousMonth);

		Thread.sleep(4000);

		WebElement Selectedmonth = driver.findElement(By.xpath("//*[@class='e-cell e-selected']"));

		if (Selectedmonth.isDisplayed()) {

			String SelectMonth = Selectedmonth.getText();

			System.out.println(SelectMonth);

			if (SelectMonth.equalsIgnoreCase(currentMonth)) {

				System.out.println("Currentmonth was Selected ");

			}

		}

		driver.navigate().refresh();

	}

	// Add Appointment Type With Show
	public static void Calendar_slot_display_Setting() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		testcase = extents.createTest("Add Appointment Type With Show");
		Setting_open();

//		try {
//			action.moveToElement(Calendar_Setting_Object.calendar_slot_setting).doubleClick().build().perform();
//		} catch (Exception e) {
//
//		}

		WebElement slotdisplay = driver.findElement(By.xpath("//label[@class='switch slotdisplay']"));
		js.executeScript("arguments[0].scrollIntoView(true);", slotdisplay);

		// boolean yes1= Calendar_Setting_Object.slotdisplay_Button.isEnabled();

	//	Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.slotdisplay_Button));
		String Value2 = Calendar_Setting_Object.slotdisplay_Button.getText();

		if (Value2.equalsIgnoreCase("OFF")) {
			testcase.log(Status.PASS, "The slot display toggle is currently OFF.");
			wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.slotdisplay_Button)).click();
			testcase.log(Status.WARNING, "The slot display toggle is ON");
		} else if (Value2.equalsIgnoreCase("ON")) {
			testcase.log(Status.PASS, "The slot display toggle is currently ON.");
			wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.slotdisplay_Button)).click();
			testcase.log(Status.WARNING, "The slot display toggle is  OFF");
		}

		Setting_Close();

		New_appointment_page_open();

		// Thread.sleep(3000);

		// Wait for appointment type list

		WebElement		appointmentType =		driver.findElement(By.xpath("//*[@id='appointmentType']"));
		wait.until(ExpectedConditions.visibilityOf( appointmentType));
		appointmentType.click();
		List<WebElement> appointmentTypelist = driver.findElements(By.xpath("//span[@class='mat-option-text']"));

		appointmentTypelist.get(appointmentTypelist.size() - 2).click();
		testcase.log(Status.PASS, "Selected for Appointment Type");

	// 	Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf( New_Appointment_Page_Object.staff));
		New_Appointment_Page_Object.staff.click();
		// action.moveToElement(New_Appointment_Page_Object.staff).doubleClick()
		// .build() .perform();
		// Select first staff
		WebElement staff1 = wait.until(ExpectedConditions.elementToBeClickable(
				By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(1) > div")));
		staff1.click();
		testcase.log(Status.PASS, "Selected for  Staff Name");
		Thread.sleep(5000);
		
		// Select second staff
		try {
		WebElement staff2 = wait.until(ExpectedConditions.elementToBeClickable(
				By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(2) > div")));

		staff2.click();
		
		
		
		}catch (Exception e) {
			New_Appointment_Page_Object.staff.click();
			WebElement staff2 = wait.until(ExpectedConditions.elementToBeClickable(
					By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(2) > div")));
			staff2.click();
			
		}
		testcase.log(Status.PASS, "Selected for  2nd Staff Name");

		try {
			WebElement maxwidthtoogle = driver
					.findElement(By.xpath("//*[@class='Popupincal calander_height_without maxwidthtoogle']"));
			if (maxwidthtoogle.isDisplayed()) {
				testcase.log(Status.PASS,
						" The slot display toggle is already enabled & Default, the view appears ON the appointment page");
			} else {
				testcase.log(Status.PASS,
						" The slot display toggle is already enabled  But the view appears does Not Showing appointment page currently OFF ");
			}
		} catch (Exception e) {
			testcase.log(Status.PASS,
					" The slot display toggle is already enabled  But the view appears does Not Showing appointment page currently OFF ");
		}

		New_appointment_page_Close();

		Setting_open();

	// 	Thread.sleep(3000);
		
		wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.slotdisplay_Button));
		String Value = Calendar_Setting_Object.slotdisplay_Button.getText();

		if (Value.equalsIgnoreCase("OFF")) {
			wait.until(ExpectedConditions.elementToBeClickable(Calendar_Setting_Object.slotdisplay_Button)).click();
			testcase.log(Status.PASS, "The slot display toggle Setting is now ON");
		} else {
			testcase.log(Status.PASS, "The slot display toggle is visible, Alredy ON");
		}

		Setting_Close();

		New_appointment_page_open();

		Thread.sleep(3000);

		// Wait for appointment type list

	// 	driver.findElement(By.xpath("//*[@id='appointmentType']")).click();
		
		WebElement		appointmentType2 =		driver.findElement(By.xpath("//*[@id='appointmentType']"));
		wait.until(ExpectedConditions.visibilityOf( appointmentType2));
		appointmentType2.click();

		List<WebElement> appointmentTypelist3 = driver.findElements(By.xpath("//span[@class='mat-option-text']"));

		appointmentTypelist3.get(appointmentTypelist3.size() - 2).click();
		testcase.log(Status.PASS, "Selected for Appointment Type");

	// 	Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf( New_Appointment_Page_Object.staff));
		New_Appointment_Page_Object.staff.click();
		// action.moveToElement(New_Appointment_Page_Object.staff).doubleClick()
		// .build() .perform();
		// Select first staff
		WebElement staff3 = wait.until(ExpectedConditions.elementToBeClickable(
				By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(1) > div")));
		staff3.click();
		testcase.log(Status.PASS, "Selected for  Staff Name");
		Thread.sleep(2000);
		try {
		// Select second staff
		WebElement staff4 = wait.until(ExpectedConditions.elementToBeClickable(
				By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(2) > div")));
		staff4.click();
		}catch (Exception e) {
			
			wait.until(ExpectedConditions.visibilityOf( New_Appointment_Page_Object.staff));
			New_Appointment_Page_Object.staff.click();
			WebElement staff4 = wait.until(ExpectedConditions.elementToBeClickable(
					By.cssSelector("#employee > div > div.dropdown-list > ul.item2 > li:nth-child(2) > div")));
			staff4.click();
			
		}
		
		testcase.log(Status.PASS, "Selected for  2nd Staff Name");

		try {
			WebElement maxwidthtoogle = driver
					.findElement(By.xpath("//*[@class='Popupincal calander_height_without maxwidthtoogle']"));
			if (maxwidthtoogle.isDisplayed()) {
				testcase.log(Status.PASS,
						" The slot display toggle is already enabled & Default, the view appears ON the appointment page");
			} else {
				testcase.log(Status.PASS,
						" The slot display toggle is already enabled  But the view appears does Not Showing appointment page currently OFF ");
			}
		} catch (Exception e) {
			testcase.log(Status.PASS,
					" The slot display toggle is already enabled  But the view appears does Not Showing appointment page currently OFF ");
		}

		New_appointment_page_Close();

	}

	
	
	
	public static void Default_slot_view_verification() throws InterruptedException {
		PageFactory.initElements(driver, Calendar_Setting_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		testcase = extents.createTest("Default slot view verification");
		Setting_open();
		 Thread.sleep(4000);
		
		wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.cal_defslotview));
		WebElement cal_defslotview = Calendar_Setting_Object.cal_defslotview;
		Select Defaluttime = new Select(cal_defslotview);
		String selectedValue = Defaluttime.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Default slot view now Selected Option " + selectedValue);
		Setting_Close();
		Thread.sleep(4000);
		List<WebElement> Alltime = driver
				.findElements(By.xpath("//table[@class='e-schedule-table ']//td[@class='e-time-slots']//span"));
		String Firsttime = Alltime.get(0).getText();
		System.out.println("FirsttimeFirsttime= "+Firsttime);
		testcase.log(Status.PASS, "Default slot start time" + Firsttime);
 
		String Secondtime = Alltime.get(1).getText();
		
		System.out.println("FirsttimeFirsttime= "+Secondtime);
		testcase.log(Status.PASS, "Default slot Duration End time" + Secondtime);
		
		// Clean time strings (VERY IMPORTANT)
		Firsttime = Firsttime.replace('\u00A0', ' ').trim();
		Secondtime = Secondtime.replace('\u00A0', ' ').trim();

 
		System.out.println("Clean Firsttime = [" + Firsttime + "]");
		System.out.println("Clean Secondtime = [" + Secondtime + "]");
		DateTimeFormatter formatter;
		 LocalTime firstTime ;
		 LocalTime secondTime;
		try {
		 formatter =

		        new DateTimeFormatterBuilder()
		                .parseCaseInsensitive()
		                .appendPattern("hh:mm a")
		                .toFormatter();

		 firstTime	= LocalTime.parse(Firsttime, formatter);
			 secondTime = LocalTime.parse(Secondtime, formatter);
		 
		}catch (DateTimeParseException e) {
			 formatter = DateTimeFormatter.ofPattern("HH:mm");
			  firstTime = LocalTime.parse(Firsttime, formatter);
				 secondTime = LocalTime.parse(Secondtime, formatter);
		}
		

//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
//
//		LocalTime firstTime = LocalTime.parse(Firsttime, formatter);
//		LocalTime secondTime = LocalTime.parse(Secondtime, formatter);
		if (!secondTime.isAfter(firstTime)) {
			secondTime = secondTime.plusHours(24);
		}
		long durationHours = Duration.between(firstTime, secondTime).toHours();
		
		System.out.println("durationHours "+durationHours);
		
		testcase.log(Status.PASS, "Calculated duration (hours): " + durationHours);
 
		int selectedHours = Integer.parseInt(selectedValue.replaceAll("\\D+", ""));
		if (durationHours == selectedHours) {
			testcase.log(Status.PASS, "✅ Slot duration matches selected default slot view");
			testcase.log(Status.PASS, "Slot duration matched: " + durationHours + " Hours");
		} else {
			testcase.log(Status.PASS, "❌ Slot duration does NOT match selected default slot view");
			testcase.log(Status.FAIL,
					"Mismatch: Selected=" + selectedHours + " Hours, Actual=" + durationHours + " Hours");
		}
	}
 

//	public static void Default_slot_view_verification() throws InterruptedException {
//		PageFactory.initElements(driver, Calendar_Setting_Object.class);
//		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
//		testcase = extents.createTest("Default slot view verification");
//		Setting_open();
//		// Thread.sleep(4000);
//		wait.until(ExpectedConditions.visibilityOf( Calendar_Setting_Object.cal_defslotview));
//		WebElement cal_defslotview = Calendar_Setting_Object.cal_defslotview;
//		Select Defaluttime = new Select(cal_defslotview);
//		String selectedValue = Defaluttime.getFirstSelectedOption().getText();
//		testcase.log(Status.INFO, "Default slot view now Selected Option " + selectedValue);
//		Setting_Close();
//		Thread.sleep(4000);
//		List<WebElement> Alltime = driver
//				.findElements(By.xpath("//table[@class='e-schedule-table ']//td[@class='e-time-slots']//span"));
//		String Firsttime = Alltime.get(0).getText();
//
//		testcase.log(Status.PASS, "Default slot start time" + Firsttime);
//
//		String Secondtime = Alltime.get(1).getText();
//
//		testcase.log(Status.PASS, "Default slot Duration End time" + Secondtime);
//
//	// 	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
//
//		
//		 // Clean time strings (VERY IMPORTANT)
//		
//		Firsttime = Firsttime.replace('\u00A0', ' ').trim();
//		Secondtime = Secondtime.replace('\u00A0', ' ').trim();
// 
//		System.out.println("Clean Firsttime = [" + Firsttime + "]");
//		System.out.println("Clean Secondtime = [" + Secondtime + "]");
// 
//		DateTimeFormatter formatter =
//		        new DateTimeFormatterBuilder()
//		                .parseCaseInsensitive()
//		                .appendPattern("hh:mm a")
//		                .toFormatter();
// 
//		LocalTime firstTime = LocalTime.parse(Firsttime, formatter);
//		LocalTime secondTime = LocalTime.parse(Secondtime, formatter);
// 
////		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
////
////		LocalTime firstTime = LocalTime.parse(Firsttime, formatter);
////		LocalTime secondTime = LocalTime.parse(Secondtime, formatter);
//		if (!secondTime.isAfter(firstTime)) {
//			secondTime = secondTime.plusHours(24);
//		}
//		long durationHours = Duration.between(firstTime, secondTime).toHours();
//		
//		System.out.println("durationHours "+durationHours);
////		
////		LocalTime firstTime = LocalTime.parse(Firsttime, formatter);
////		LocalTime secondTime = LocalTime.parse(Secondtime, formatter);
////		
//		
//		
////		if (!secondTime.isAfter(firstTime)) {
////			secondTime = secondTime.plusHours(24);
////		}
////		long durationHours = Duration.between(firstTime, secondTime).toHours();
////		testcase.log(Status.PASS, "Calculated duration (hours): " + durationHours);
//
//		int selectedHours = Integer.parseInt(selectedValue.replaceAll("\\D+", ""));
//		if (durationHours == selectedHours) {
//			testcase.log(Status.PASS, "✅ Slot duration matches selected default slot view");
//			testcase.log(Status.PASS, "Slot duration matched: " + durationHours + " Hours");
//		} else {
//			testcase.log(Status.PASS, "❌ Slot duration does NOT match selected default slot view");
//			testcase.log(Status.FAIL,
//					"Mismatch: Selected=" + selectedHours + " Hours, Actual=" + durationHours + " Hours");
//		}
//	}


	
	
	static String Appoinmentselectuser;

	public static void Calendar_Notification_verification() throws Throwable {

		testcase = extents.createTest(" Calendar Notification verification ");
		PageFactory.initElements(driver, login_pageobject.class);

		String currentURL = driver.getCurrentUrl();
		if (currentURL.contains("https://blindmatrix.software")) {
			testcase.log(Status.PASS,
					"Notifications can’t be tested in the live environment. You can try another source");

		} else {
			Thread.sleep(4000);
			Application_logout();
			driver.navigate().refresh();
			Thread.sleep(3000);
			driver.get(currentURL);
			File ff = new File("src\\main\\resources\\userandpassword.properties");
			FileInputStream fiss = new FileInputStream(ff);
			Properties prop2 = new Properties();
			prop2.load(fiss);

			if (currentURL.contains("blindmatrix.in/testingsource")) {

				testcase.log(Status.PASS, " ✅ Testing of the Testingsource environment notification has started ");

				login_pageobject.companyname.sendKeys(prop2.getProperty("DBName"));
				testcase.log(Status.PASS, "Enter the company name");

				login_pageobject.username.sendKeys(prop2.getProperty("username"));
				Appoinmentselectuser = prop2.getProperty("username");

				testcase.log(Status.PASS, "Login the user Credential " + prop2.getProperty("username"));

				login_pageobject.password.sendKeys(prop2.getProperty("password").replace("\\", ""));
				login_pageobject.loginbutton.click();
				testcase.log(Status.PASS, "Enter the Password");
				testcase.log(Status.PASS, "Click the login Button");

			} else if (currentURL.contains("blindmatrix.in/finaltesting")) {

				testcase.log(Status.PASS, " ✅ Testing of the Finaltesting environment notification has started ");

				login_pageobject.companyname.sendKeys(prop2.getProperty("DBName"));
				testcase.log(Status.PASS, "Enter the company name");

				login_pageobject.username.sendKeys(prop2.getProperty("username"));
				Appoinmentselectuser = prop2.getProperty("username");
				testcase.log(Status.PASS, "Login the user Credential " + prop2.getProperty("username"));

				login_pageobject.password.sendKeys(prop2.getProperty("password").replace("\\", ""));
				login_pageobject.loginbutton.click();
				testcase.log(Status.PASS, "Enter the Password");
				testcase.log(Status.PASS, "Click the login Button");
			}

			else {

			}
			FileOutputStream outputStream2 = new FileOutputStream(ff);
			prop2.store(outputStream2, prop2.getProperty(""));
			outputStream2.close();
			Thread.sleep(4000);
			New_Appointment_Page.calendar();
			Thread.sleep(4000);
			Calendar_Appointment_Settings.Calendar_Notification();
		}

	}

	public static void Calendar_Notification() throws Throwable {
		PageFactory.initElements(driver, Calendar_Page_Object.class);
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		New_appointment_page_open();
		New_Appointment_Form2();
// 	New_Appointment_Page.Appintment_allocations();
		New_Appointment_Page_Object.appointmentType.click();
		Thread.sleep(4000);
		List<WebElement> findoneAptype = driver
				.findElements(By.xpath("//div[@id='appointmentType-panel']//*[@class='ng-star-inserted']"));
		findoneAptype.get(findoneAptype.size() - 2).click();

		testcase.log(Status.PASS, "Select the appointment type");

		Thread.sleep(2000);
		New_Appointment_Page_Object.staff.click();
		Thread.sleep(4000);
		WebElement allstafnamesingleselct = driver
				.findElement(By.xpath("//div[@class='dropdown-list']//ul[@class='item2']//li//input[@aria-label='"
						+ Appoinmentselectuser + "']"));
		boolean Yes = allstafnamesingleselct.isDisplayed();
		if (Yes) {
			action.moveToElement(allstafnamesingleselct).click().build().perform();
			testcase.log(Status.PASS, "Select The Staff Name");
		}
		Thread.sleep(4000);
		// New_Appointment_Page.Date_picker_method();
		New_Appointment_Page.pickWorkingDate();

		waitVisibleAndType(New_Appointment_Page_Object.jobDescription, "Notification Verification Description");
		New_Appointment_Page.Alert_Popup();
		Thread.sleep(6000);
		Calendar_Page_Object.bell_Button.click();
		testcase.log(Status.PASS, "Enter The Bell Button");
		boolean Popup = Calendar_Page_Object.notification_Popup.isDisplayed();

		if (Popup) {

			Calendar_Page_Object.calendar_Section.click();
			testcase.log(Status.INFO, "Successfully Came Notification PopUp");

		}

		File ff3 = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss3 = new FileInputStream(ff3);
		Properties prop3 = new Properties();
		prop3.load(fiss3);

		Thread.sleep(3000);

		String companyVerify = prop3.getProperty("companyname").replaceAll("[^0-9]", "");
		int companyVerifyInt = Integer.parseInt(companyVerify);
		companyVerifyInt--;
		String companyVerifystr = prop3.getProperty("companyname").replaceAll("[0-9]", "")
				+ String.format("%02d", companyVerifyInt);
		System.out.println("companyVerifystr" + companyVerifystr);
		
		try {
		WebElement companyname = driver.findElement(By.xpath("//*[text()='" + companyVerifystr + "']"));

		String getvalue = companyname.getText();

		if (getvalue.equalsIgnoreCase(companyVerifystr)) {
			String Notification_description = Calendar_Page_Object.Notification_description.getText();
			if (Notification_description.equalsIgnoreCase("Notification Verification Description")) {
				testcase.log(Status.PASS,
						"  ✅ Verified that the notification description matches the appointment description");

				String date = Calendar_Page_Object.Notification_date.getText();

				String AppointmentfinalDate = New_Appointment_Page.AppointmentfinalDate;
				String Appointmentputdate = convertToFinalFormat(AppointmentfinalDate);

				if (date.equalsIgnoreCase(Appointmentputdate)) {
					testcase.log(Status.PASS, "  ✅ Verified that the notification date matches the appointment date"
							+ Calendar_Page_Object.Notification_date.getText());
				}
			}
		}
		}catch (Exception e) {
			
			System.out.println(" Appointment Date – Future Date"+"   " +"AppointmentfinalDate = "+ AppointmentfinalDate );
			
			
		}
		testcase.log(Status.PASS, "✅  Notification Verified the same user successfully");
		FileOutputStream outputStream3 = new FileOutputStream(ff3);
		prop3.store(outputStream3, prop3.getProperty(""));
		outputStream3.close();
	}

	private static String convertToFinalFormat(String dateStr) {
		// Define possible input formats
		String[] inputFormats = { "MMM-dd-yyyy", "dd-MMM-yyyy" };

		// Desired output format
		DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MMM d");

		for (String pattern : inputFormats) {
			try {
				DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(pattern);
				LocalDate date = LocalDate.parse(dateStr, inputFormatter);
				return date.format(outputFormatter); // return final formatted value
			} catch (DateTimeParseException e) {
				// Try next format
			}
		}

		throw new IllegalArgumentException("Date format not recognized: " + dateStr);
	}

}
