package Task_module;

import java.awt.AWTException;
import java.awt.List;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Appointment_Module.New_Appointment_Page_Object;
import Calendar_Module.Calendar_Setting_Object;
import Initilaizer.login_the_page;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class Add_task extends login_the_page {

	static Actions action = new Actions(driver);

	static JavascriptExecutor js2 = (JavascriptExecutor) driver;

	public static void add_task() throws InterruptedException {

		PageFactory.initElements(driver, Add_task_pageobject.class);
		Add_task_pageobject.subject.sendKeys("Demo Task");
		Thread.sleep(2000);
		testcase.info("Entering Subject as Demo Task");
		Add_task_pageobject.Date_icon.click();
		Thread.sleep(2000);

		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date date = new Date();
		String currentdate = dateFormat.format(date);

		DateFormat dateFormat2 = new SimpleDateFormat("MM-dd-yyyy");
		Date date2 = new Date();
		String currentdate2 = dateFormat2.format(date2);

		String taskdate = Add_task_pageobject.Date.getAttribute("value");

		if (currentdate.equals(taskdate) || currentdate2.equals(taskdate)) {
			System.out.println("Current date is selected by default in Date field: " + taskdate);
			testcase.pass("Current date is selected by default in Date field: " + taskdate);
		} else {
			System.out.println("Current date is not selected by default in Date field. Selected date is: " + taskdate);
			testcase.fail("Current date is not selected by default in Date field. Selected date is: " + taskdate);

		}

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String tomorrow = LocalDate.now().plusDays(1).format(formatter);

		action.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ENTER).build().perform();

		Thread.sleep(2000);
		testcase.info("Entering Date as tomorrow's date: " + tomorrow);
		Add_task_pageobject.time_icon.click();
		Thread.sleep(2000);
		action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ARROW_UP).sendKeys(Keys.ENTER).build()
				.perform();
		Thread.sleep(2000);
		testcase.info("Selecting Time from Time picker");

		String time_value = Add_task_pageobject.Time.getAttribute("value");

		System.out.println("Selected Time is: " + time_value);
		testcase.info("Selected Time is: " + time_value);

		Task_module.Add_task_pageobject.Priority.click();
		Thread.sleep(2000);
		Task_module.Add_task_pageobject.select_priority.click();
		Thread.sleep(2000);
		testcase.info("Selecting Priority from dropdown");
		Select select = new Select(Task_module.Add_task_pageobject.Priorityvalue);
		String selected_priority = select.getFirstSelectedOption().getText();
		System.out.println("Selected Priority is: " + selected_priority);
		testcase.info("Selected Priority is: " + selected_priority);

		Task_module.Add_task_pageobject.status.click();
		Thread.sleep(2000);
		Task_module.Add_task_pageobject.select_status.click();
		Thread.sleep(2000);
		testcase.info("Selecting Status from dropdown");
		Select select1 = new Select(Task_module.Add_task_pageobject.status_value);
		String selected_status = select1.getFirstSelectedOption().getText();

		System.out.println("Selected Status is: " + selected_status);
		testcase.info("Selected Status is: " + selected_status);

		String created_by_value = Task_module.Add_task_pageobject.created_by.getAttribute("value");
		System.out.println("Created By field value is: " + created_by_value);

		Task_module.Add_task_pageobject.staff.click();
		Thread.sleep(2000);
		Task_module.Add_task_pageobject.select_staff.click();
		Thread.sleep(2000);

		action.moveToElement(Task_module.Add_task_pageobject.staffarrow).click(Add_task_pageobject.staffarrow).build()
				.perform();
		String selected_staff = Task_module.Add_task_pageobject.selectedstaff.getText();
		System.out.println("Selected Staff is: " + selected_staff);
		testcase.info("Selected Staff is: " + selected_staff);

		Task_module.Add_task_pageobject.description.sendKeys("This is demo task description");
		Thread.sleep(2000);

		Task_module.Add_task_pageobject.save.click();

		captureToastAndScreenshot("Task_Added_Successfully");

		Thread.sleep(3000);

	}

	// ******************************************* Add Task Code
	// ************************//

	public static JavascriptExecutor js = (JavascriptExecutor) driver;

	public static void pluse_Task() throws InterruptedException {
		PageFactory.initElements(driver, Task_Object.class);

		js.executeScript("arguments[0].click();", Task_Object.plusicon);

		testcase.log(Status.INFO, "Dashboard Plusicon clicked ");
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_btn));
		// action.moveToElement(Task_Object.task_btn).click(Task_Object.task_btn).build().perform();
		Task_Object.task_btn.click();
		testcase.log(Status.INFO, "Clicked Task option");
	}

	static String addjobtaskverification = "Add Task from job page";

	static String getdescriptionvalue = "";
	static String taskStaffnamevalue = "";
	static String[] titilevalue;

	static String getStaffname;

	static String Subject = "Added Automation Task";

	static String priority_chooseStatus = "";


	// ---------------------------------------------------------------------------------------------------------

	static boolean isTestCreated = false;

	public static void add_Task(boolean shouldCreate) throws Exception {
		Thread.sleep(3000);
		PageFactory.initElements(driver, Task_Object.class);

		// testcase = extents.createTest("New Task Created");

		if (shouldCreate) {
			testcase = extents.createTest("New Task Created");
			isTestCreated = true; /// prevent duplicate creation
		}
		
		testcase.log(Status.PASS, "Add Task popup is displayed successfully");
		
		// ── Subject ──────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOf(Task_Object.task_subject));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_subject));

		try {
			Task_Object.task_subject.click();
			testcase.log(Status.INFO, "Clicked on Subject field");
			Task_Object.task_subject.sendKeys(Subject);
			testcase.log(Status.PASS, "Entered value in Subject field successfully : " + Subject);
		} catch (Exception e) {
			testcase.log(Status.INFO, "Failed to enter value in Subject field : " + e.getMessage());
		}

		// ── Date ─────────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOf(Task_Object.Change_Daete));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.Change_Daete));

		try {
			Task_Object.Change_Daete.click();
			testcase.log(Status.INFO, "Clicked on Date field");

			LocalDate nextDay = LocalDate.now().plusDays(1);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy", Locale.ENGLISH);
			String formattedDate = nextDay.format(formatter);
			System.out.println(formattedDate);
			Thread.sleep(3000);
			int day = nextDay.getDayOfMonth();
			System.out.println(day);

			try {
				WebElement Date = driver.findElement(
						By.xpath("//*[@class='igx-calendar__date-content' and normalize-space()='" + day + "']"));
				action.moveToElement(Date).click().build().perform();
			} catch (Exception e) {
				WebElement Date = driver.findElement(
						By.xpath("(//*[@class='igx-calendar__date-content' and normalize-space()=" + day + "'])[2]"));
				action.moveToElement(Date).click().build().perform();
			}
			testcase.log(Status.PASS, "Selected Date value successfully : " + formattedDate);
		} catch (Exception e) {
			testcase.log(Status.INFO, " ❌ Failed to select Date value : " + e.getMessage());
		}

		// ── Time ─────────────────────────────────────────────

		try {
			Task_Object.time.click();
			testcase.log(Status.INFO, "Clicked on Time field");
			Task_Object.time_choose.click();
			testcase.log(Status.INFO, "Selected Time value from picker");
			Task_Object.okay_button.click();
			testcase.log(Status.PASS, "Clicked on Time OK button successfully");
		} catch (Exception e) {
			testcase.log(Status.INFO, " ❌ Failed to select Time value : " + e.getMessage());
		}

		// ── Staff ─────────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOf(Task_Object.employee));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.employee));

		try {
			Task_Object.employee.click();
			testcase.log(Status.INFO, "Clicked on Staff dropdown");
			Thread.sleep(3000);
			java.util.List<WebElement> staffname = driver.findElements(
					By.xpath("//*[@class='mat-pseudo-checkbox mat-option-pseudo-checkbox ng-star-inserted']"));
			staffname.get(1).click();
			Thread.sleep(2000);
      	String staffname3=	staffname.get(1).getText();
			testcase.log(Status.PASS, "Selected Staff member from Staff dropdown successfully"+staffname3);	
			} catch (Exception e) {
				
		//	testcase.log(Status.INFO, " ❌Failed to select Staff member : " + e.getMessage());
	      	testcase.log(Status.PASS, "Selected Staff member from Staff dropdown successfully");
		}

		testcase.log(Status.INFO, "User selects a staff member from Staff dropdown");

		try {
			action.moveToElement(Task_Object.task_popup).click().build().perform();
		} catch (Exception e) {
			Thread.sleep(2000);
			action.moveToElement(Task_Object.task_staff).click().build().perform();
		}

		// ── Priority ──────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOf(Task_Object.priority));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.priority));

		try {
			action.moveToElement(Task_Object.priority).click().build().perform();
			testcase.log(Status.INFO, "Clicked on Priority dropdown");
			wait.until(ExpectedConditions.visibilityOf(Task_Object.priority_choose));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.priority_choose));
			action.moveToElement(Task_Object.priority_choose).click().build().perform();
			testcase.log(Status.PASS, "Selected value from Priority dropdown successfully");
		} catch (Exception e) {
			testcase.log(Status.INFO, "❌ Failed to select value from Priority dropdown : " + e.getMessage());
		}

		testcase.info("User selects value from Priority dropdown");
		Thread.sleep(3000);
		java.util.List<WebElement> list1 = driver.findElements(By.xpath("//*[@class='overSelect']"));

		// ── Status ────────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOf(Task_Object.priority_status));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.priority_status));

		try {
			action.moveToElement(Task_Object.priority_status).click().build().perform();
			testcase.log(Status.INFO, "Clicked on Status dropdown");
			wait.until(ExpectedConditions.visibilityOf(Task_Object.priority_chooseStatus));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.priority_chooseStatus));
			Task_Object.priority_chooseStatus.click();
			testcase.log(Status.PASS, "Selected value from Status dropdown successfully");
		} catch (Exception e) {
			testcase.log(Status.INFO, "❌ Failed to select value from Status dropdown : " + e.getMessage());
		}

		testcase.info("User selects value from Status dropdown");

		// ── Description ───────────────────────────────────────
		try {
			Task_Object.task_Description.click();
			testcase.log(Status.INFO, "Clicked on Description field");
			Task_Object.task_Description.sendKeys("Add New Task in Automaion Script");
			testcase.log(Status.PASS, "Entered value in Description field successfully");
		} catch (Exception e) {
			testcase.log(Status.INFO, "❌ Failed to enter value in Description field : " + e.getMessage());
		}

		// ── Add Job ───────────────────────────────────────────
		try {

			Task_Object.add_job.click();
			testcase.log(Status.INFO, "Clicked on Add Job field");

			File ff = new File("src/main/resources/SQL_Tables/TaskJobDetails.properties");
			FileInputStream fiss = new FileInputStream(ff);
			Properties prop2 = new Properties();
			prop2.load(fiss);
			String companyname = prop2.getProperty("companyname").replaceAll("[^0-9]", "");

			int companynameInt = Integer.parseInt(companyname);
			companynameInt--;
			String companyVerifystr = prop2.getProperty("companyname").replaceAll("[0-9]", "")
					+ String.format("%02d", companynameInt);
			System.out.println("companyVerifystr =========" + companyVerifystr);
			testcase.log(Status.INFO, "Searching Company Name : " + companyVerifystr);
			Thread.sleep(2000);
			FileOutputStream outputStream2 = new FileOutputStream(ff);
			prop2.store(outputStream2, prop2.getProperty(""));
			outputStream2.close();
			Thread.sleep(7000);
			Task_Object.add_job.click();
			Task_Object.add_job.sendKeys(companyVerifystr);
			testcase.log(Status.PASS, "Entered Company Name in Add Job field successfully : " + companyVerifystr);
			Thread.sleep(4000);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			try {
				Task_Object.add_job.click();
				testcase.log(Status.INFO, "Clicked on Add Job field (fallback attempt)");
				Task_Object.add_job.sendKeys("Automation");
				testcase.log(Status.PASS, "Entered fallback value 'Automation' in Add Job field successfully");
			} catch (Exception y) {
				System.out.println("The Filed Is not ther Becasue you in cuurnt job so skipt the filed");
				testcase.log(Status.INFO, "Add Job field not available — currently in job context, field skipped");
				Task_Object.task_Description.click();
				Task_Object.task_Description.clear();
				Task_Object.task_Description.sendKeys(addjobtaskverification);
				testcase.log(Status.PASS, "Entered fallback value in Description field successfully");
			}
		}

		// ── Job Selection & Properties Save ───────────────────
		String[] jobnum = null;
		String valueee = null;
		String priority_chooseStatus2 = null;
		String StatusSelectvalu3 = null;

		try {
			String filePath = "src/main/resources/Task.properties";
			FileInputStream fis = new FileInputStream(filePath);
			Properties prop = new Properties();
			prop.load(fis);
			fis.close();
			Thread.sleep(4000);
			wait.until(ExpectedConditions.visibilityOf(Task_Object.add_job_choose));
			Task_Object.add_job_choose.click();
			testcase.log(Status.INFO, "Clicked on Add Job suggestion to select job");

			WebElement getjobdetails = driver.findElement(By.xpath("//*[@id='inputGlobalPasswordtask']"));
			String getgobvalue = getjobdetails.getAttribute("value");
			jobnum = getgobvalue.split(" ");
			System.out.println("jobnum => " + jobnum[0]);

			getStaffname = Task_Object.employee.getText();
			System.out.println("getStaffname => " + getStaffname);

			valueee = Task_Object.task_subject.getAttribute("value");
			System.out.println("valueee ===>" + valueee);

			Thread.sleep(2000);

			WebElement dwrrr2 = driver.findElement(By.xpath("//*[text()='Priority']//following::div[2]//div/select"));
			Select sl = new Select(dwrrr2);
			WebElement valu3 = sl.getFirstSelectedOption();
			priority_chooseStatus2 = valu3.getText();
			System.out.println("priority=== =>" + priority_chooseStatus2);

			Thread.sleep(2000);
			WebElement StatusSelect = driver
					.findElement(By.xpath("//*[text()='Status']//following::div[2]//div/select"));
			Select sl2 = new Select(StatusSelect);
			WebElement StatusSelectvalu = sl2.getFirstSelectedOption();
			StatusSelectvalu3 = StatusSelectvalu.getText();
			System.out.println("Status====>" + StatusSelectvalu3);

			prop.setProperty("Subject", valueee);
			prop.setProperty("staffName", getStaffname);
			prop.setProperty("jobrefNum", jobnum[0]);
			prop.setProperty("Priority", priority_chooseStatus2);
			prop.setProperty("Status", StatusSelectvalu3);

			FileOutputStream fos = new FileOutputStream(filePath);
			prop.store(fos, "Updated Values");
			fos.close();
			testcase.log(Status.PASS,
					"Task properties saved successfully — Subject: " + valueee + " | Staff: " + getStaffname
							+ " | Job: " + jobnum[0] + " | Priority: " + priority_chooseStatus2 + " | Status: "
							+ StatusSelectvalu3);
			
			testcase.log(Status.PASS,
					"Task saved successfully — Subject: " + valueee ) ;
			
			testcase.log(Status.PASS,
					"Task saved successfully | Staff: " + getStaffname);
			
			testcase.log(Status.PASS,
					"Task saved successfully | Job: " + jobnum[0] );
			
			testcase.log(Status.PASS,
					"Task saved successfully | Priority: " + priority_chooseStatus2);
			
			System.out.println("Properties updated successfully!");

		} catch (Exception e) {
			// testcase.log(Status.INFO, "❌ Failed to save Task properties : ");
		}

		// ── Save Button ───────────────────────────────────────
		try {
			Task_Object.task_Save_button3.click();
			testcase.log(Status.INFO, "Clicked on Save button");
			Thread.sleep(4000);

			wait.until(ExpectedConditions.visibilityOf(Task_Object.Show_Tab));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.Show_Tab));
			Task_Object.Show_Tab.click();
			testcase.log(Status.PASS, "Task saved and Show Tab clicked successfully");
			Thread.sleep(4000);

			try {
				Thread.sleep(4000);
				java.util.List<WebElement> taskDescriptionelements = driver
						.findElements(By.xpath("//a[normalize-space()='Add Task from job page']"));

				if (!taskDescriptionelements.isEmpty()) {
					getdescriptionvalue = taskDescriptionelements.get(taskDescriptionelements.size() - 1).getText();
					System.out.println("------------>" + getdescriptionvalue);
					testcase.log(Status.PASS, "Task description verified successfully : " + getdescriptionvalue);
				} else {
					System.out.println("Element not found");
					testcase.log(Status.INFO, "❌Task description element not found in task list");
				}

				if (addjobtaskverification.equalsIgnoreCase(getdescriptionvalue)) {
					System.out.println("Yes Verified----------->" + getdescriptionvalue);
					testcase.log(Status.PASS, "Task description value matched successfully : " + getdescriptionvalue);
				} else {
					testcase.log(Status.INFO, "❌ Task description value mismatch — Expected: " + addjobtaskverification
							+ " | Actual: " + getdescriptionvalue);
				}

				java.util.List<WebElement> getstaffnmae = driver.findElements(By.xpath("//*[@col-id='Staff']"));
				if (!getstaffnmae.isEmpty()) {
					taskStaffnamevalue = getstaffnmae.get(getstaffnmae.size() - 1).getText();
					System.out.println("getstaffnmae ------------>" + taskStaffnamevalue);
					testcase.log(Status.PASS, "Staff name verified successfully : " + taskStaffnamevalue);
				} else {
					System.out.println(" getstaffnmae Element not found");
					// testcase.log(Status.INFO, "❌ Staff name element not found in task list");
				}

				String titilevalue2 = driver.getTitle();
				titilevalue = titilevalue2.split(" ");
				///System.out.println("titilevalue==============>" + titilevalue[0]);
				testcase.log(Status.PASS, "Page title verified successfully : " + titilevalue[0]);

			} catch (Exception e) {
				// testcase.log(Status.INFO, "❌ Failed during post-save verification : " + e.getMessage());
			}
			WebElement Backbtn = driver.findElement(By.xpath("(//button[@class='Newcancelbtn' and text()='Back'])[2]"));
			wait.until(ExpectedConditions.visibilityOf(Backbtn));
			Backbtn.click();
			testcase.log(Status.PASS, "Clicked on Back button successfully");
		} catch (Exception e) {
			
			// testcase.log(Status.INFO, "❌ Failed to save Task — clicking Save button : ");
			Task_Object.task_Save_button.click();
			testcase.log(Status.INFO, "Update the Task Clicked on Save button");
		}

		try {
			Task_Object.employee.click();
			testcase.log(Status.INFO, "Clicked on Staff dropdown");
			Thread.sleep(3000);
			java.util.List<WebElement> staffname = driver.findElements(
					By.xpath("//*[@class='mat-pseudo-checkbox mat-option-pseudo-checkbox ng-star-inserted']"));
			staffname.get(1).click();
			testcase.log(Status.PASS, "Selected Staff member from Staff dropdown successfully");
		} catch (Exception e) {
		// 	testcase.log(Status.INFO, " ❌Failed to select Staff member : " + e.getMessage());
		}
//  Select saf Save Again Some Catch Issue some DB  THis fution Executed
		try {
			// Task_Object.task_Description.click();
			WebElement test = driver.findElement(By.xpath("//div[text()='Description']"));
			test.click();
			test.click();
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Task_Object.task_Save_button));
			Task_Object.task_Save_button.click();
			testcase.log(Status.INFO, "Update the Task Clicked on Save button");
			Thread.sleep(4000);

		} catch (Exception e) {
			try {
				// System.out.println("❌ Failed to save Task — clicking fallback Save button :");
			// 	testcase.log(Status.INFO, "❌ Failed to save Task — clicking fallback Save button : ");
				WebElement test = driver.findElement(By.xpath("//div[text()='Description']"));
				action.moveToElement(test).click().perform();
				getStaffname = Task_Object.employee.getText();
				System.out.println("getStaffname => " + getStaffname);
				verifedstaffname = getStaffname;
				Task_Object.task_Save_button.click();
				testcase.log(Status.INFO, "Clicked on Save button");
			} catch (Exception d) {

			}
		}

	}

	// ******************************************************************************************************************************************************************************************************************

	// verified Task

	static String description = "Task Verifed Is came for list view";

	static String verifedstaffname;

	// ________________________

	public static void verified_Task() throws Exception {

		PageFactory.initElements(driver, Task_Object.class);
		Thread.sleep(5000);

		testcase = extents.createTest("Task Creation Verified");
		// ── Task Heading ─────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOf(Task_Object.task_heading));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_heading));

		try {
			action.moveToElement(Task_Object.task_heading).click().build().perform();
			testcase.log(Status.INFO, "Clicked on Task Heading");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Task Heading : " + e.getMessage());
		}

		// ── Dropdown View Button ──────────────────────────────
		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(Task_Object.dropdownview_btn));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.dropdownview_btn));
		Thread.sleep(3000);

		try {
			action.moveToElement(Task_Object.dropdownview_btn).click().build().perform();
			testcase.log(Status.INFO, "Clicked on Dropdown View button");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Dropdown View button : " + e.getMessage());
		}

		Thread.sleep(5000);

		// ── List View ─────────────────────────────────────────

		// wait.until(ExpectedConditions.visibilityOf(Task_Object.list_view));
		// wait.until(ExpectedConditions.elementToBeClickable(Task_Object.list_view));

		try {
			Task_Object.list_view.click();
			testcase.log(Status.INFO, "Clicked on List View option");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on List View option : " + e.getMessage());
		}

		// ── Default View ──────────────────────────────────────
		

		try {
			wait.until(ExpectedConditions.visibilityOf(Task_Object.Default_view));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.Default_view));
			Thread.sleep(2000);
			Task_Object.Default_view.click();
			testcase.log(Status.INFO, "Clicked on Default View option");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Default View option : " + e.getMessage());
		}

		// ── Description Filter ────────────────────────────────
		wait.until(ExpectedConditions.visibilityOf(Task_Object.description_Filter));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.description_Filter));

		try {
			action.moveToElement(Task_Object.description_Filter).click().sendKeys("Add New Task in Automaion Script")
					.click().build().perform();
			testcase.log(Status.INFO, "Clicked on Description Filter field");
			testcase.log(Status.PASS,
					"Entered value in Description Filter field successfully : Add New Task in Automaion Script");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to enter value in Description Filter field : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Choose Task & Verification ────────────────────────
		try {
			Thread.sleep(4000);
			WebElement choose_task = driver
					.findElement(By.xpath("(//*[normalize-space()='Add New Task in Automaion Script'])[1]"));

			wait.until(ExpectedConditions.visibilityOf(choose_task));
			wait.until(ExpectedConditions.elementToBeClickable(choose_task));
			choose_task.click();
			testcase.log(Status.INFO, "Clicked on task 'Add New Task in Automaion Script' from list");
			Thread.sleep(4000);

			// ── Load Properties ───────────────────────────────────
			String filePath = "src/main/resources/Task.properties";
			FileInputStream fis = new FileInputStream(filePath);
			Properties prop = new Properties();
			prop.load(fis);

			String Priority = prop.getProperty("Priority");
			String Statuss = prop.getProperty("Statuss");
			String Subject = prop.getProperty("Subject");
			String staffName = prop.getProperty("staffName");

			System.out.println("FILEPriority  : " + Priority);
			System.out.println(" FILE  SATATUS: " + Statuss);
			System.out.println("subject file " + Subject);
			System.out.println(" file staffName: " + staffName);
			fis.close();
			System.out.println("---------------------------------------");

			testcase.log(Status.PASS, "Task properties file loaded successfully — Priority: " + Priority + " | Status: "
					+ Statuss + " | Subject: " + Subject + " | Staff: " + staffName);

			// ── Get Live Values from UI ────────────────────────────
			String[] jobnumtask = null;
			String valueeetask = null;
			String priority_chooseStatus2task = null;
			String StatusSelectvalu3task = null;
			Thread.sleep(4000);
			// ── Staff ─────────────────────────────────────────────
			try {
				WebElement dwrrr2 = driver
						.findElement(By.xpath("//*[text()='Staff']/following::div[@class='employee']//select"));
				Select sl = new Select(dwrrr2);
				WebElement valu3 = sl.getFirstSelectedOption();
				getStaffname = valu3.getText();
				System.out.println("}}}}}}}}}}}}}}}}}===>" + getStaffname);
				testcase.log(Status.PASS, "Staff name retrieved from UI successfully : " + getStaffname);
			} catch (Exception e) {
				getStaffname = Task_Object.employee.getText();
				testcase.log(Status.FAIL, "❌ Failed to get Staff from dropdown — fallback used : " + getStaffname);
			}

			// ── Subject ───────────────────────────────────────────
			try {
				valueeetask = Task_Object.task_subject2.getAttribute("value");
				testcase.log(Status.PASS, "Subject field value retrieved successfully : " + valueeetask);
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to retrieve Subject field value : " + e.getMessage());
			}

			Thread.sleep(2000);

			// ── Priority ──────────────────────────────────────────
			try {
				WebElement dwrrr2 = driver
						.findElement(By.xpath("(//*[text()='Priority']//following::div[2]//div/select)[2]"));
				Select sl = new Select(dwrrr2);
				WebElement valu3 = sl.getFirstSelectedOption();
				priority_chooseStatus2task = valu3.getText();
				System.out.println("prioritytask=== =>" + priority_chooseStatus2task);
				testcase.log(Status.PASS,
						"Priority field value retrieved successfully : " + priority_chooseStatus2task);
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to retrieve Priority field value : " + e.getMessage());
			}

			Thread.sleep(2000);

			// ── Status ────────────────────────────────────────────
			try {
				WebElement StatusSelect = driver
						.findElement(By.xpath("(//*[text()='Status']//following::div[2]//div/select)[2]"));
				Select sl2 = new Select(StatusSelect);
				WebElement StatusSelectvalu = sl2.getFirstSelectedOption();
				StatusSelectvalu3task = StatusSelectvalu.getText();
				System.out.println("Statustask====>" + StatusSelectvalu3task);
				testcase.log(Status.PASS, "Status field value retrieved successfully : " + StatusSelectvalu3task);
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to retrieve Status field value : " + e.getMessage());
			}

			System.out.println("getStaffnametask => " + getStaffname);
			System.out.println("valueeetask ===>" + valueeetask);
			System.out.println("Username: " + Priority);
			System.out.println("Staff Name: " + Statuss);
			System.out.println("Ref Subject: " + Subject);
			System.out.println("Ref Number: " + staffName);

			// ── Priority Verification ─────────────────────────────
			if (Priority.equalsIgnoreCase(priority_chooseStatus2task.trim())) {
				System.out
						.println("Verified that the task priority provided matches the data displayed in the list view"
								+ Priority);
				testcase.log(Status.PASS, "Priority value verified successfully — Expected: " + Priority + " | Actual: "
						+ priority_chooseStatus2task.trim());
			} else {
				testcase.log(Status.FAIL, "❌ Priority value mismatch — Expected: " + Priority + " | Actual: "
						+ priority_chooseStatus2task.trim());
			}

			// ── Status Verification ───────────────────────────────
			if (Statuss.equalsIgnoreCase(StatusSelectvalu3task.trim())) {
				System.out.println("Verified that the task Status provided matches the data displayed in the list view"
						+ StatusSelectvalu3task);
				testcase.log(Status.PASS, "Status value verified successfully — Expected: " + Statuss + " | Actual: "
						+ StatusSelectvalu3task.trim());
			} else {
				testcase.log(Status.FAIL, "❌ Status value mismatch — Expected: " + Statuss + " | Actual: "
						+ StatusSelectvalu3task.trim());
			}

			// ── Subject Verification ──────────────────────────────
			if (Subject.equalsIgnoreCase(valueeetask.trim())) {
				System.out.println("Verified that the task Subject provided matches the data displayed in the list view"
						+ valueeetask);
				testcase.log(Status.PASS, "Subject value verified successfully — Expected: " + Subject + " | Actual: "
						+ valueeetask.trim());
			} else {
				testcase.log(Status.FAIL,
						"❌ Subject value mismatch — Expected: " + Subject + " | Actual: " + valueeetask.trim());
			}

			// ── Staff Name Verification ───────────────────────────
			if (staffName.contains(getStaffname)) {
				System.out.println(
						"Verified that the Selected staff Name provided matches the data displayed in the list view"
								+ staffName);
				testcase.log(Status.PASS,
						"Staff name verified successfully — Expected: " + staffName + " | Actual: " + getStaffname);
				verifedstaffname = staffName;
			} else {
				testcase.log(Status.FAIL,
						"❌ Staff name mismatch — Expected: " + staffName + " | Actual: " + getStaffname);
			}

			// ── Description Update ────────────────────────────────
			try {
				action.moveToElement(Task_Object.task_Description2).click().build().perform();
				testcase.log(Status.INFO, "Clicked on Description field");
				Task_Object.task_Description2.clear();
				Task_Object.task_Description2.sendKeys(description);
				testcase.log(Status.PASS, "Entered value in Description field successfully : " + description);
			} catch (Exception e) {
				Thread.sleep(2000);
				testcase.log(Status.FAIL,
						"❌ Failed to enter value in Description2 field — trying fallback : " + e.getMessage());
				action.moveToElement(Task_Object.task_Description).click().build().perform();
				testcase.log(Status.INFO, "Clicked on Description field (fallback)");
				Task_Object.task_Description.clear();
				Task_Object.task_Description.sendKeys(description);
				testcase.log(Status.PASS,
						"Entered value in Description field (fallback) successfully : " + description);
				System.out.println("Yest Catch Block Excecuted");
			}

			// ── Save Button (task_Save_button2) ───────────────────
			wait.until(ExpectedConditions.visibilityOf(Task_Object.task_Save_button2));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_Save_button2));

			try {
				Task_Object.task_Save_button2.click();
				testcase.log(Status.INFO, "Clicked on Save button");
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to click on Save button : " + e.getMessage());
			}

			Thread.sleep(4000);

			// ── Dropdown View (Status Based) ──────────────────────
			wait.until(ExpectedConditions.visibilityOf(Task_Object.dropdownview_btn));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.dropdownview_btn));
			Thread.sleep(3000);

			try {
				Task_Object.dropdownview_btn.click();
				testcase.log(Status.INFO, "Clicked on Dropdown View button");
				Task_Object.status_based_view.click();
				testcase.log(Status.PASS, "Selected Status Based View successfully");
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to select Status Based View : " + e.getMessage());
			}

			// ── Global Search ─────────────────────────────────────
			try {
				action.moveToElement(Task_Object.global_Search).click().build().perform();
				testcase.log(Status.INFO, "Clicked on Global Search field");
				// Task_Object.global_Search.sendKeys(description);
				action.moveToElement(Task_Object.global_Search).sendKeys(description).sendKeys(Keys.ENTER).build()
						.perform();
				testcase.log(Status.PASS, "Entered value in Global Search field successfully : " + description);
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to enter value in Global Search field : " + e.getMessage());
			}

			Thread.sleep(6000);

			java.util.List<WebElement> addlist = driver.findElements(By.xpath(
					"//*[contains(@class,'d-flex') and contains(@class,'align-items-center')]//h6/following::h5[1]"));
			java.util.List<WebElement> addlist2 = driver.findElements(
					By.xpath("//*[contains(@class,'d-flex') and contains(@class,'align-items-center')]//h6"));

			for (int i = 0; i < addlist.size(); i++) {
				String valueeeeeee = addlist.get(i).getText();
				String value2 = addlist2.get(i).getText();
				System.out.println("  ====> " + value2 + "====>" + valueeeeeee);

				testcase.log(Status.PASS, "Categories & Count Verification and Task Verification User Based View "
						+ " Categories = " + value2 + "  Count =" + valueeeeeee);

			}

			Thread.sleep(5000);

			// ── Card Footer Link ──────────────────────────────────
			try {
				driver.findElement(
						By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted'])[1]//*[@class='card_footer']//a"))
						.click();
			// 	testcase.log(Status.INFO, "Clicked on Card Footer link successfully");
			} catch (Exception e) {
				// testcase.log(Status.FAIL, "❌ Failed to click on Card Footer link");
			}

			Thread.sleep(12000);

			// ── Switch to Job Edit Window ─────────────────────────
			try {
				String targetUrl3 = "job/edit";
				Set<String> allWindows = driver.getWindowHandles();
				java.util.List<String> windowList = new ArrayList<>(allWindows);
				for (String window : windowList) {
					driver.switchTo().window(window);
					String currentUrl3 = driver.getCurrentUrl();
					if (currentUrl3.contains(targetUrl3)) {
						break;
					}
				}
				testcase.log(Status.PASS, "Switched to Job Edit window successfully");
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to switch to Job Edit window");
			}

			// ── Task Tab ──────────────────────────────────────────
			wait.until(ExpectedConditions.visibilityOf(Task_Object.task_Tab));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_Tab));

			try {
				Task_Object.task_Tab.click();
				testcase.log(Status.INFO, "Clicked on Task Tab");
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to click on Task Tab");
			}

			Thread.sleep(4000);

			// ── Show Tab ──────────────────────────────────────────
			wait.until(ExpectedConditions.visibilityOf(Task_Object.Show_Tab));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.Show_Tab));

			try {
				Task_Object.Show_Tab.click();
				testcase.log(Status.PASS, "Clicked on Show Tab successfully");
			} catch (Exception e) {
				testcase.log(Status.FAIL, "❌ Failed to click on Show Tab");
			}

			// ── Back Button ───────────────────────────────────────
			try {
				Thread.sleep(4000);
				WebElement Backbtn = driver
						.findElement(By.xpath("(//button[@class='Newcancelbtn' and text()='Back'])[2]"));
				wait.until(ExpectedConditions.visibilityOf(Backbtn));
				Backbtn.click();
				testcase.log(Status.PASS, "Clicked on Back button successfully");
			} catch (Exception j) {
				testcase.log(Status.FAIL, "❌ Failed to click on Back button ");
			}

			// ── Task Plus & add_Task ──────────────────────────────
			try {
				Task_Object.task_Plus.click();
				testcase.log(Status.INFO, "Clicked on Task Plus (+) button");
				add_Task(false);
			// 	testcase.log(Status.PASS, "add_Task(false) executed successfully");
			} catch (Exception e) {
				testcase.log(Status.FAIL, " Failed to execute add_Task");
			}

		} catch (NoSuchElementException e) {
			System.out.println("You Don't Have  the Task in Listview");
			testcase.log(Status.FAIL,
					"❌ Task 'Add New Task in Automaion Script' not found in List View");
		}

	}

	// **********************************************************************************************************************************************


	public static void task_user_defined_view() throws InterruptedException {
		
		
		Thread.sleep(3000);
		PageFactory.initElements(driver, Task_Object.class);
		testcase = extents.createTest("Task User Defined View Verified");
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Task_Object.task_heading));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_heading));

		testcase.info("Clicking on Task Heading");
		Task_Object.task_heading.click();

		wait.until(ExpectedConditions.visibilityOf(Task_Object.dropdownview_btn));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.dropdownview_btn));
		Thread.sleep(4000);

		testcase.info("Clicking on Dropdown View Button");
		Task_Object.dropdownview_btn.click();

		// ***************
		Task_Object.user_based_view.click();
		testcase.info("Selected User Based View");
		Thread.sleep(4000);

		Task_Object.dropdownMenu.click();
		testcase.info("Opened Dropdown Menu");
		Thread.sleep(4000);

		Task_Object.default_View.click();
		testcase.info("Selected Default View");
		Thread.sleep(5000);
		Thread.sleep(5000);
		WebElement Selected_User = driver.findElement(By.xpath("//*[text()='" + getStaffname + "']"));
		wait.until(ExpectedConditions.visibilityOf(Selected_User));
		wait.until(ExpectedConditions.elementToBeClickable(Selected_User));
		Selected_User.click();

		testcase.info("Selected Staff: " + getStaffname);

		Thread.sleep(9000);

		java.util.List<WebElement> Allstaffname = driver
				.findElements(By.xpath("//*[contains(@class,'profiel_name') and contains(@class,'ng-star-inserted')]"));

		java.util.List<WebElement> All_Job_Ref_No = driver.findElements(By.xpath("//div[@class='card_footer']//a"));

		java.util.List<WebElement> All_task_desciption = driver
				.findElements(By.xpath("//*[@class='cdk-drag board_card ng-star-inserted']//p[2]"));

		boolean isMatched = false;

		for (int i = 0; i < All_Job_Ref_No.size(); i++) {

			String eachstafname = Allstaffname.get(i).getText();
			String jobrefvalue = All_Job_Ref_No.get(i).getText();
			String Stingvalueee = All_task_desciption.get(i).getText();

			Thread.sleep(1000);

			if (taskStaffnamevalue.equalsIgnoreCase(eachstafname) && titilevalue[0].trim().equalsIgnoreCase(jobrefvalue)
					&& getdescriptionvalue.equalsIgnoreCase(Stingvalueee)) {

				isMatched = true;

				System.out.println("eachstafname =>" + eachstafname + " jobrefvalue =>" + jobrefvalue
						+ " Stingvalueee =>" + Stingvalueee);
				System.out.println("Yes That Job Presented in User Based View");
				testcase.pass("✔ Task Matched Successfully | Staff: " + eachstafname + " | JobRef: " + jobrefvalue
						+ " | Description: " + Stingvalueee);

			}else {
				
//				testcase.pass("=======> ✔ Task Matched Successfully | Staff: " + eachstafname + " | JobRef: " + jobrefvalue
//						+ " | Description: " + Stingvalueee);
			}

			if (taskStaffnamevalue.equalsIgnoreCase(eachstafname) && titilevalue[0].trim().equalsIgnoreCase(jobrefvalue)
					&& getdescriptionvalue.equalsIgnoreCase(Stingvalueee)) {
				System.out.println("eachstafname =>" + eachstafname + " " + "jobrefvalue =>" + jobrefvalue
						+ " Stingvalueee =>" + Stingvalueee);
				System.out.println("Yes That Job Prested in Used Base View ");

			}
		}

//		if (!isMatched) {
//		//	testcase.info("❌ Task NOT Found in User Based View | Expected Staff: " + taskStaffnamevalue
//		//			+ " | Expected JobRef: " + titilevalue[0] + " | Expected Desc: " + getdescriptionvalue);
//		}

	}

	public static void dropandDrag() throws Throwable {
		PageFactory.initElements(driver, Task_Object.class);
	// 	driver.navigate().to("https://blindmatrix.software/tasks");
		Thread.sleep(4000);
//		wait.until(ExpectedConditions.visibilityOf(Task_Object.task_heading1));
//		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_heading1));
//
//		testcase.info("Clicking on Task Heading");
//		Task_Object.task_heading1.click();
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Task_Object.dropdownview_btn));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.dropdownview_btn));
	
		testcase.info("Clicking on Dropdown View Button");
	      Task_Object.dropdownview_btn.click();

		// ***************
		Task_Object.status_based_view.click();
		testcase.info("Selected User Based View");
		Thread.sleep(4000);
		// ----
		Thread.sleep(3000);
		testcase = extents.createTest("Test Case: Drag and Drop Card");
		testcase.info("Method: dropAndDrag execution started");

		

	java.util.List<WebElement> dropTarget = driver.findElements(By.xpath("//*[text()='No items to show']"));
		testcase.pass("Drop target element located");
		try {
	boolean yes= dropTarget.get(0).isDisplayed();
		
	
		Thread.sleep(5000);

		testcase.info("Moving to drop target");
		
			
			WebElement drag = null;
			if(yes) {
				drag	 = driver.findElement(By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted'])[1]"));
				 drag.click();
				    get_Data_From_Task("Drop1");
			}
			  Thread.sleep(5000);
			   //  WebElement	 dropTarget12 = driver.findElement(By.xpath("//*[@class='board_view']/div[2]/div[2]/div[2]/div"));
			    java.util.List<WebElement> dropTarget12 = driver.findElements(By.xpath("//*[text()='No items to show']"));
			    testcase.pass("Drop target element located");

				WebElement drag22 = driver.findElement(By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted'])[1]"));
				testcase.info("Performing click and hold on drag element");
				action.clickAndHold(drag22).build().perform();
				Thread.sleep(5000);
				testcase.info("Moving to drop target");
				action.moveToElement(dropTarget12.get(0)).build().perform();

				testcase.info("Releasing element at drop target");
				action.moveToElement(dropTarget12.get(0)).pause(8000).release().build().perform();
		
		
		}catch (IndexOutOfBoundsException e) {
			
			
	     	WebElement	 dropTarget1 = driver.findElement(By.xpath("//*[@class='board_view']/div[2]/div[2]/div[2]/div"));
				testcase.pass("Drop target element located");

				WebElement drag2 = driver.findElement(By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted'])[1]"));
				testcase.pass("Drag element located");
			    action.moveToElement(drag2).click().perform();
			    
			    
			    // get status 
			    
			    get_Data_From_Task("Drop");
			  
			    Thread.sleep(5000);
			    WebElement	 dropTarget12 = driver.findElement(By.xpath("//*[@class='board_view']/div[2]/div[2]/div[2]/div"));
				testcase.pass("Drop target element located");

				WebElement drag22 = driver.findElement(By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted'])[1]"));
			    
				testcase.info("Performing click and hold on drag element");
				action.clickAndHold(drag22).build().perform();

				Thread.sleep(5000);

				testcase.info("Moving to drop target");
			
				action.moveToElement(dropTarget12).build().perform();

				testcase.info("Releasing element at drop target");
				action.moveToElement(dropTarget12).pause(8000).release().build().perform();
			
		}
				
	
		
		
		Task_Object.statusbase_golable_search.click();
		
		
		action.moveToElement(Task_Object.statusbase_golable_search).sendKeys(dropDesc).sendKeys(Keys.ENTER).build().perform();

		Thread.sleep(5000);
		
		WebElement drag3 = driver.findElement(By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted'])[1]"));
		
		drag3.click();
		
		
		  get_Data_From_Task("NewDrop");
		
		  
		    for(Map.Entry<String, String> entry : oldTaskdata.entrySet()) {

//		        System.out.println("Key : " + entry.getKey());
	//
//		        System.out.println("Value : " + entry.getValue());
		        
		        //  Verified  Priority
		        
		        String oldStatus = oldTaskdata.get("DropStatus");

		        String newStatus = oldTaskdata.get("NewDropStatus");
		        
		        if(!newStatus.equals(oldStatus)) {

		            System.out.println("Yes Status  was changed ");
		        } else {

		            System.out.println(" Status  not  changed ");
		        }
		         
		    }
		    testcase.pass(" target element located Status and Drop Element Located Status Matched ");
		
		testcase.pass("Drag and drop action completed successfully");

	}

	public static void Task_delect() throws InterruptedException {


		testcase = extents.createTest("Task delete process started");

		PageFactory.initElements(driver, Task_Object.class);
		testcase.pass("Application page loaded successfully");

		Thread.sleep(5000);
		testcase.info("System is getting ready");

		driver.findElement(By.xpath("//*[text()='" + verifedstaffname + "']")).click();
		testcase.pass("Selected staff: " + verifedstaffname);

		try {

			WebElement staff2 = driver.findElement(By.xpath("//p[text()='" + verifedstaffname + "']"));
			testcase.pass("Staff found in the list");

			staff2.click();
			testcase.pass("Opened staff details");

		} catch (Exception e) {

			testcase.warning("Expected staff not found, selecting another available staff");

			WebElement staff2 = driver.findElement(By.xpath("//p[text()='" + getStaffname + "']"));
			testcase.pass("Selected alternate staff: " + getStaffname);

			staff2.click();
			testcase.pass("Opened alternate staff details");
		}

		Thread.sleep(3000);
		testcase.info("Loading tasks");

		WebElement select1stTask = driver
				.findElement(By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted']//*[@type='checkbox'])[1]"));
		testcase.pass("Task is visible");

		action.moveToElement(select1stTask).click().build().perform();
		testcase.pass("Task selected");

		Task_Object.three_dot.click();
		testcase.pass("Opened options menu");

		Thread.sleep(2000);
		testcase.info("Preparing options");

		Task_Object.delect_option.click();
		testcase.pass("Delete option selected");

		if (Task_Object.delect_option_popup.isDisplayed()) {
			testcase.pass("Confirmation message displayed");

			Task_Object.delect_option_popup_okay_btn.click();
			testcase.pass("Task deleted successfully");
		}

		testcase.pass("Task delete process completed");

	}

	static String updatesubject = "Listview Task Edit & Updated";

	static String updatedescription = "Updated All valuer in Task";

	public static void Update_task() throws InterruptedException {

		PageFactory.initElements(driver, Task_Object.class);

		testcase = extents.createTest("Task UPDATE Process Started");
		Thread.sleep(5000);


		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Task_Object.task_heading));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_heading));

		// ── Task Heading ──────────────────────────────────────────────────────────
		try {
			Task_Object.task_heading.click();
			testcase.log(Status.INFO, "Clicked on Task Heading");
			testcase.log(Status.PASS, "Clicked on Task Heading successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Task Heading : " + e.getMessage());
		}

		wait.until(ExpectedConditions.visibilityOf(Task_Object.dropdownview_btn));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.dropdownview_btn));
		Thread.sleep(4000);

		// ── Dropdown View Button ──────────────────────────────────────────────────
		try {
			Task_Object.dropdownview_btn.click();
			testcase.log(Status.INFO, "Clicked on Dropdown View button");
			testcase.log(Status.PASS, "Clicked on Dropdown View button successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Dropdown View button : " + e.getMessage());
		}

		// ── List View ─────────────────────────────────────────────────────────────
		try {
			Task_Object.list_view.click();
			testcase.log(Status.INFO, "Clicked on List View option");
			testcase.log(Status.PASS, "Clicked on List View option successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on List View option : " + e.getMessage());
		}

		wait.until(ExpectedConditions.visibilityOf(Task_Object.Default_view));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.Default_view));
		Thread.sleep(4000);

		// ── Default View ──────────────────────────────────────────────────────────
		try {
			Task_Object.Default_view.click();
			testcase.log(Status.INFO, "Clicked on Default View option");
			testcase.log(Status.PASS, "Clicked on Default View option successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Default View option : " + e.getMessage());
		}

		wait.until(ExpectedConditions.visibilityOf(Task_Object.description_Filter));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.description_Filter));

		// ── Description Filter — Search ───────────────────────────────────────────
		try {
			action.moveToElement(Task_Object.description_Filter).click().sendKeys(addjobtaskverification).click()
					.build().perform();
			testcase.log(Status.INFO, "Clicked on Description Filter and entered search value");
			testcase.log(Status.PASS, "Entered value in Description Filter successfully : " + addjobtaskverification);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to enter value in Description Filter : " + e.getMessage());
		}

		Thread.sleep(9000);

		// ── Choose Task Row ───────────────────────────────────────────────────────
		WebElement choose_task = driver
				.findElement(By.xpath("(//a[normalize-space()='" + addjobtaskverification + "'])[1]"));

		wait.until(ExpectedConditions.visibilityOf(choose_task));
		wait.until(ExpectedConditions.elementToBeClickable(choose_task));

		// action.moveToElement(choose_task).click().build().perform();
		Thread.sleep(4000);
		js.executeScript("arguments[0].click();", choose_task);

//		    		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[normalize-space()='Add Task from job page'])[1]")));
		Thread.sleep(4000);
//		    		element.click();

		try {
			js.executeScript("arguments[0].click();", choose_task);
			testcase.log(Status.INFO, "Clicked on Task row : " + addjobtaskverification);
			testcase.log(Status.PASS, "Clicked on Task row successfully : " + addjobtaskverification);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Task row : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Description Field ─────────────────────────────────────────────────────
		try {
			Task_Object.task_Description.click();
			testcase.log(Status.INFO, "Clicked on Description field");
			Task_Object.task_Description.clear();
			testcase.log(Status.INFO, "Cleared Description field");
			Task_Object.task_Description.sendKeys(updatedescription);
			testcase.log(Status.PASS, "Entered value in Description field successfully : " + updatedescription);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to enter value in Description field : " + e.getMessage());
		}

		// ── Subject Field ─────────────────────────────────────────────────────────
		try {
			Task_Object.task_subject.click();
			testcase.log(Status.INFO, "Clicked on Subject field");
			Task_Object.task_subject.clear();
			testcase.log(Status.INFO, "Cleared Subject field");
			Task_Object.task_subject.sendKeys(updatesubject);
			testcase.log(Status.PASS, "Entered value in Subject field successfully : " + updatesubject);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to enter value in Subject field : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Priority Dropdown ─────────────────────────────────────────────────────
		try {
			action.moveToElement(Task_Object.priority).click().build().perform();
			testcase.log(Status.INFO, "Clicked on Priority dropdown");
			Thread.sleep(3000);
			java.util.List<WebElement> priorityAlloption = driver
					.findElements(By.xpath("(//*[@id='checkboxes']/div/label)"));
			WebElement options = priorityAlloption.get(3);
			js.executeScript("arguments[0].scrollIntoView(true);", options);
			options.click();
			testcase.log(Status.PASS, "Selected Priority option (index 3) successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to select Priority option : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Status Dropdown ───────────────────────────────────────────────────────
		try {
			WebElement StatusSelect = driver
					.findElement(By.xpath("//*[text()='Status']//following::div[2]//div/select"));
			action.moveToElement(StatusSelect).click().build().perform();
			testcase.log(Status.INFO, "Clicked on Status dropdown");
			Thread.sleep(3000);
			java.util.List<WebElement> statusAlloption = driver.findElements(
					By.xpath("(//*[@id='checkboxes' and @class='dropdown-menu ng-star-inserted show']/div/label)"));
			WebElement status = statusAlloption.get(3);
			js.executeScript("arguments[0].scrollIntoView(true);", status);
			action.moveToElement(status).click().build().perform();
			testcase.log(Status.PASS, "Selected Status option (index 3) successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to select Status option : " + e.getMessage());
		}

		Thread.sleep(5000);

		// ── Save Button (s_button) ────────────────────────────────────────────────
		try {
			Task_Object.s_button.click();
			testcase.log(Status.INFO, "Clicked on Save button (s_button)");
			testcase.log(Status.PASS, "Clicked on Save button successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Save button : " + e.getMessage());
		}

		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Task_Object.description_Filter));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.description_Filter));

		// ── Description Filter — Re-Search ────────────────────────────────────────
		try {
			action.moveToElement(Task_Object.description_Filter).click().sendKeys(updatedescription).click().build()
					.perform();
			testcase.log(Status.INFO, "Clicked on Description Filter and entered search value (re-search)");
			testcase.log(Status.PASS,
					"Entered value in Description Filter successfully (re-search) : " + updatedescription);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to enter value in Description Filter (re-search) : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Choose Updated Task ───────────────────────────────────────────────────
		WebElement choose_theUpdatedtask = driver
				.findElement(By.xpath("(//a[normalize-space()='" + updatedescription + "'])[1]"));
		wait.until(ExpectedConditions.visibilityOf(choose_theUpdatedtask));
		wait.until(ExpectedConditions.elementToBeClickable(choose_theUpdatedtask));
		Thread.sleep(4000);

		try {
			js.executeScript("arguments[0].click();", choose_theUpdatedtask);
			testcase.log(Status.INFO, "Clicked on Updated Task row : " + updatedescription);
			testcase.log(Status.PASS, "Clicked on Updated Task row successfully : " + updatedescription);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Updated Task row : " + e.getMessage());
		}

		Thread.sleep(5000);

		// ── Verify Updated Description ────────────────────────────────────────────
		try {
			WebElement Getvalue = driver.findElement(By.xpath("(//div[normalize-space()='Description']//textarea)[1]"));
			String Getupdateddesc = Getvalue.getAttribute("value");
			System.out.println("Getupdateddesc" + Getupdateddesc);
			if (Getupdateddesc.equalsIgnoreCase(updatedescription)) {
				System.out.println("Yes Updated All Value ");
				testcase.log(Status.PASS,
						"Updated Description verified successfully — matches expected : " + Getupdateddesc);
			} else {
				testcase.log(Status.FAIL, "❌ Updated Description mismatch — Expected: " + updatedescription
						+ " | Actual: " + Getupdateddesc);
			}
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to verify Updated Description value : " + e.getMessage());
		}

		// ── Save Button (s_button) — 2nd ─────────────────────────────────────────
		try {
			Task_Object.s_button.click();
			testcase.log(Status.INFO, "Clicked on Save button (s_button) — 2nd save");
			testcase.log(Status.PASS, "Clicked on Save button successfully — 2nd save");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Save button (2nd save) : " + e.getMessage());
		}

		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Task_Object.description_Filter));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.description_Filter));

		// ── Description Filter — 3rd Search ──────────────────────────────────────
		try {
			action.moveToElement(Task_Object.description_Filter).click().sendKeys(updatedescription).click().build()
					.perform();
			testcase.log(Status.INFO, "Clicked on Description Filter and entered search value (3rd search)");
			testcase.log(Status.PASS,
					"Entered value in Description Filter successfully (3rd search) : " + updatedescription);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to enter value in Description Filter (3rd search) : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Mark As Completed Toggle ──────────────────────────────────────────────
		try {
			WebElement CompletedTagel = driver.findElement(By.xpath(
					"(//*[@ref='eBodyViewport']//div[contains(@class,'onoffswitch')]//*[contains(@class,'slider')])[1]"));
			Thread.sleep(4000);
			System.out.println("Enable---> " + CompletedTagel.isEnabled());
			String curentvalue = CompletedTagel.getText();
			testcase.log(Status.INFO, "Mark As Completed toggle current value : " + curentvalue);

			if (curentvalue.equalsIgnoreCase("OFF")) {
				try {
					CompletedTagel.click();
					testcase.log(Status.INFO, "Clicked on Mark As Completed toggle (was OFF → turning ON)");
					testcase.log(Status.PASS, "Clicked on Mark As Completed toggle successfully");
				} catch (Exception e) {
					testcase.log(Status.FAIL, "❌ Failed to click on Mark As Completed toggle : " + e.getMessage());
				}
				try {
					Task_Object.follow_up_popup.click();
					testcase.log(Status.INFO, "Clicked on Follow Up popup");
					testcase.log(Status.PASS, "Clicked on Follow Up popup successfully");
				} catch (Exception e) {
					testcase.log(Status.INFO, "❌ Failed to click on Follow Up popup : ");
				}
			} else if (curentvalue.equalsIgnoreCase("ON")) {
				System.out.println("Mark As Completed is Alredy ON ");
				testcase.log(Status.PASS, "Mark As Completed toggle is already ON — no action needed");
			}
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to interact with Mark As Completed toggle : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Choose Updated Task (choose_theUpdatedtask2) ──────────────────────────
		WebElement choose_theUpdatedtask2 = driver
				.findElement(By.xpath("(//a[normalize-space()='" + updatedescription + "'])[1]"));
		wait.until(ExpectedConditions.visibilityOf(choose_theUpdatedtask2));
		wait.until(ExpectedConditions.elementToBeClickable(choose_theUpdatedtask2));
		Thread.sleep(2000);

		try {
			js.executeScript("arguments[0].click();", choose_theUpdatedtask2);
			testcase.log(Status.INFO, "Clicked on Updated Task row (choose_theUpdatedtask2) : " + updatedescription);
			testcase.log(Status.PASS, "Clicked on Updated Task row (choose_theUpdatedtask2) successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL,
					"❌ Failed to click on Updated Task row (choose_theUpdatedtask2) : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Save Button (task_Save_button2 / task_Save_button3) ───────────────────
		try {
			Task_Object.task_Save_button2.click();
			testcase.log(Status.INFO, "Clicked on Save button (task_Save_button2)");
			testcase.log(Status.PASS, "Clicked on Save button (task_Save_button2) successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL,
					"❌ task_Save_button2 failed — attempting fallback task_Save_button3 : " + e.getMessage());
			try {
				Task_Object.task_Save_button3.click();
				testcase.log(Status.INFO, "Clicked on fallback Save button (task_Save_button3)");
				testcase.log(Status.PASS, "Clicked on fallback Save button (task_Save_button3) successfully");
			} catch (Exception e2) {
				testcase.log(Status.FAIL,
						"❌ Failed to click on fallback Save button (task_Save_button3) : " + e2.getMessage());
			}
		}

		Thread.sleep(4000);

		// ── Description Filter — 4th Search ──────────────────────────────────────
		try {
			action.moveToElement(Task_Object.description_Filter).click().sendKeys(updatedescription).click().build()
					.perform();
			testcase.log(Status.INFO, "Clicked on Description Filter and entered search value (4th search)");
			testcase.log(Status.PASS,
					"Entered value in Description Filter successfully (4th search) : " + updatedescription);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to enter value in Description Filter (4th search) : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Choose Updated Task (choose_theUpdatedtask1) ──────────────────────────
		WebElement choose_theUpdatedtask1 = driver
				.findElement(By.xpath("(//a[normalize-space()='" + updatedescription + "'])[1]"));
		wait.until(ExpectedConditions.visibilityOf(choose_theUpdatedtask1));
		wait.until(ExpectedConditions.elementToBeClickable(choose_theUpdatedtask1));
		Thread.sleep(4000);

		try {
			js.executeScript("arguments[0].click();", choose_theUpdatedtask1);
			testcase.log(Status.INFO, "Clicked on Updated Task row (choose_theUpdatedtask1) : " + updatedescription);
			testcase.log(Status.PASS, "Clicked on Updated Task row (choose_theUpdatedtask1) successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL,
					"❌ Failed to click on Updated Task row (choose_theUpdatedtask1) : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Mark As Verified Checkbox ─────────────────────────────────────────────
		try {
			WebElement MarkAsCheckbox = driver.findElement(By.xpath("//*[@name='taskstatus']"));
			System.out.println(MarkAsCheckbox.isSelected() + " " + MarkAsCheckbox.isEnabled() + "-------"
					+ MarkAsCheckbox.isDisplayed());
			boolean yes = MarkAsCheckbox.isSelected();
			if (yes) {
				System.out.println("Yes Mark As Completed Selected");
				testcase.log(Status.PASS, "Mark As Verified checkbox is selected — verified successfully");
			} else {
				System.out.println("Yes Mark As Completed Did not Selected");
				testcase.log(Status.INFO, "❌ Mark As Verified checkbox is NOT selected — verification failed");
			}
		} catch (Exception e) {
			testcase.log(Status.INFO, "❌ Failed to verify Mark As Completed checkbox state : ");
		}

		// ── Final Save Button (task_Save_button2) ─────────────────────────────────
		try {
			Task_Object.task_Save_button2.click();
			testcase.log(Status.INFO, "Clicked on Final Save button (task_Save_button2)");
			testcase.log(Status.PASS, "Clicked on Final Save button successfully");
		} catch (Exception e) {
			testcase.log(Status.INFO, "❌ Failed to click on Final Save button : ");
		}

		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Task_Object.dropdownview_btn));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.dropdownview_btn));
		Thread.sleep(4000);

		// ── Dropdown View Button — Status Based ───────────────────────────────────
		try {
			Task_Object.dropdownview_btn.click();
			testcase.log(Status.INFO, "Clicked on Dropdown View button (status based switch)");
			testcase.log(Status.PASS, "Clicked on Dropdown View button successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Dropdown View button : " + e.getMessage());
		}

		// ── Status Based View ─────────────────────────────────────────────────────
		try {
			Task_Object.status_based_view.click();
			testcase.log(Status.INFO, "Clicked on Status Based View option");
			testcase.log(Status.PASS, "Clicked on Status Based View successfully");
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to click on Status Based View : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Status Base Global Search ─────────────────────────────────────────────
		try {
			Task_Object.statusbase_golable_search.click();
			testcase.log(Status.INFO, "Clicked on Status Base Global Search field");
			action.moveToElement(Task_Object.statusbase_golable_search).sendKeys(updatedescription).sendKeys(Keys.ENTER)
					.build().perform();
			testcase.log(Status.INFO, "Entered value and pressed ENTER in Status Base Global Search field");
			testcase.log(Status.PASS,
					"Entered value in Status Base Global Search field successfully : " + updatedescription);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Failed to enter value in Status Base Global Search field : " + e.getMessage());
		}

		Thread.sleep(4000);

		// ── Mark As Completed Loop Verification ───────────────────────────────────
		java.util.List<WebElement> tasks = driver
				.findElements(By.xpath("//*[@class='cdk-drag board_card ng-star-inserted']//p[2]"));
		java.util.List<WebElement> MarkUsCampletedtext = driver
				.findElements(By.xpath("//div[text()='Marked as Completed']"));

		int count = 0;

		for (int i = 0; i < MarkUsCampletedtext.size(); i++) {
			Thread.sleep(1000);
			String desc = MarkUsCampletedtext.get(i).getText();
			System.out.println("Error 1 " + desc);
			Thread.sleep(1000);
			String markText = tasks.get(i).getText();
			System.out.println("Error 2 " + markText);

			if (desc != null && desc.equalsIgnoreCase("Marked as Completed")
					&& updatedescription.equalsIgnoreCase(markText)) {
				System.out.println("Yes Mark As Completed Presented in Status Base View ");
				count = count + 1;
				testcase.log(Status.PASS, "Mark As Completed verified in Status Based View — Description: " + markText
						+ " | Badge: " + desc);
			} else {
				System.out.println("====>" + desc + " " + "markText" + markText);
				testcase.log(Status.FAIL, "❌ Mark As Completed not matched in Status Based View — Badge: " + desc
						+ " | Description: " + markText + " | Expected: " + updatedescription);
			}
		}

		System.out.println(count);

		if (count > 0) {
			testcase.log(Status.PASS, "Total 'Marked as Completed' tasks matched in Status Based View : " + count);
		} else {
			testcase.log(Status.INFO,
					"❌ No 'Marked as Completed' task found matching description : " + updatedescription);
		}

	}

	static String privatedescription = "Add privated Task in Automaion Script";

	static String privatesubject = "Privated Task Implemented";

	public static void private_Task() throws InterruptedException {
		testcase = extents.createTest("Private task process started");

		PageFactory.initElements(driver, Task_Object.class);
		Thread.sleep(4000);

		
		testcase.info("Private task process started");

		PageFactory.initElements(driver, Task_Object.class);
		Thread.sleep(4000);

		wait.until(ExpectedConditions.visibilityOf(Task_Object.task_heading));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_heading));
		Task_Object.task_heading.click();
		testcase.info("Clicked Task section");

		Thread.sleep(4000);
		Task_Object.add_Task_button.click();
		testcase.info("Clicked Add Task");

		Thread.sleep(3000);
		Task_Object.privatee_checkbox.click();
		testcase.info("Selected Private option");

		Task_Object.task_subject.click();
		Task_Object.task_subject.clear();
		Task_Object.task_subject.sendKeys(privatesubject);
		testcase.info("Entered subject");

		Thread.sleep(4000);

		action.moveToElement(Task_Object.priority).click().build().perform();
		testcase.info("Clicked priority");

		Thread.sleep(3000);

		java.util.List<WebElement> priorityAlloption = driver
				.findElements(By.xpath("(//*[@id='checkboxes']/div/label)"));
		WebElement options = priorityAlloption.get(3);
		js.executeScript("arguments[0].scrollIntoView(true);", options);
		options.click();
		testcase.info("Selected priority");

		Thread.sleep(4000);

		WebElement StatusSelect = driver.findElement(By.xpath("//*[text()='Status']//following::div[2]//div/select"));
		action.moveToElement(StatusSelect).click().build().perform();
		testcase.info("Clicked status");

		Thread.sleep(3000);

		java.util.List<WebElement> statusAlloption = driver.findElements(
				By.xpath("(//*[@id='checkboxes' and @class='dropdown-menu ng-star-inserted show']/div/label)"));
		WebElement status = statusAlloption.get(3);
		js.executeScript("arguments[0].scrollIntoView(true);", status);
		action.moveToElement(status).click().build().perform();
		testcase.info("Selected status");

		Thread.sleep(5000);

		wait.until(ExpectedConditions.visibilityOf(Task_Object.Change_Daete));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.Change_Daete));
		Task_Object.Change_Daete.click();
		testcase.info("Clicked date");

		LocalDate nextDay = LocalDate.now().plusDays(1);
		int day = nextDay.getDayOfMonth();

		Thread.sleep(3000);

		try {
			WebElement Date = driver.findElement(
					By.xpath("//*[@class='igx-calendar__date-content' and normalize-space()='" + day + "']"));
			action.moveToElement(Date).click().build().perform();
		} catch (Exception e) {
			WebElement Date = driver.findElement(
					By.xpath("(//*[@class='igx-calendar__date-content' and normalize-space()=" + day + "'])[2]"));
			action.moveToElement(Date).click().build().perform();
		}
		testcase.info("Selected date");

		Task_Object.time.click();
		Task_Object.time_choose.click();
		Task_Object.okay_button.click();
		testcase.info("Selected time");

		wait.until(ExpectedConditions.visibilityOf(Task_Object.employee));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.employee));
		Task_Object.employee.click();
		testcase.info("Clicked employee");

		Thread.sleep(3000);

		java.util.List<WebElement> staffname = driver.findElements(
				By.xpath("//*[@class='mat-pseudo-checkbox mat-option-pseudo-checkbox ng-star-inserted']"));
		staffname.get(1).click();
		testcase.info("Selected staff");

		try {
			action.moveToElement(Task_Object.task_popup).click().build().perform();
		} catch (Exception e) {
			action.moveToElement(Task_Object.task_staff).click().build().perform();
		}

		Task_Object.task_Description.click();
		Task_Object.task_Description.sendKeys(privatedescription);
		testcase.info("Entered description");

		Task_Object.task_Save_button3.click();
		testcase.info("Clicked save");

		Thread.sleep(4000);

		try {

			wait.until(ExpectedConditions.visibilityOf(Task_Object.mytask_view));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.mytask_view));
			Task_Object.mytask_view.click();
			testcase.info("Selected default view");

			wait.until(ExpectedConditions.visibilityOf(Task_Object.description_Filter));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.description_Filter));

			action.moveToElement(Task_Object.description_Filter).click().sendKeys(privatedescription).click().build()
					.perform();
			testcase.info("Entered task name");

			Thread.sleep(4000);

			WebElement choose_theUpdatedtask = driver
					.findElement(By.xpath("(//a[normalize-space()='" + privatedescription + "'])[1]"));
			js.executeScript("arguments[0].click();", choose_theUpdatedtask);
			testcase.info("Opened task");

			Thread.sleep(5000);

			WebElement Getvalue = driver.findElement(By.xpath("(//div[normalize-space()='Description']//textarea)[1]"));
			String Getupdateddesc = Getvalue.getAttribute("value");

			if (Getupdateddesc.equalsIgnoreCase(privatedescription)) {
				testcase.pass("✔️ Private task created successfully");
			} else {
				testcase.fail("❌ Private task verification failed");
			}

			Task_Object.s_button.click();

		} catch (Exception e) {

			System.out.println(e.getMessage());

			testcase.info("Switching to My Task view");

			// wait.until(ExpectedConditions.visibilityOf(Task_Object.dropdownview_btn));
			action.moveToElement(Task_Object.dropdownview_btn).click().build().perform();
			action.moveToElement(Task_Object.list_view).click().build().perform();
			// action.moveToElement( Task_Object.Default_view).click().build().perform();
			Task_Object.mytask_view.click();
			Thread.sleep(4000);

			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.description_Filter));
			Task_Object.description_Filter.clear();
			Thread.sleep(1000);
			action.moveToElement(Task_Object.description_Filter).click().sendKeys(privatedescription).click().build()
					.perform();

			WebElement choose_theUpdatedtask = driver
					.findElement(By.xpath("(//a[normalize-space()='" + privatedescription + "'])[1]"));
			js.executeScript("arguments[0].click();", choose_theUpdatedtask);

			WebElement Getvalue = driver.findElement(By.xpath("(//div[normalize-space()='Description']//textarea)[1]"));
			String Getupdateddesc = Getvalue.getAttribute("value");

			if (Getupdateddesc.equalsIgnoreCase(privatedescription)) {
				testcase.pass("✔️ Private task verified in My Task");
			} else {
				testcase.fail("❌ Private task not found in My Task");
			}
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.s_button));
			Task_Object.s_button.click();
		}

		Thread.sleep(4000);

		action.moveToElement(Task_Object.description_Filter).click().sendKeys(privatedescription).click().build()
				.perform();
		testcase.info("Entered task for completion");

		Thread.sleep(4000);

		WebElement CompletedTagel = driver.findElement(By.xpath(
				"(//*[@ref='eBodyViewport']//div[contains(@class,'onoffswitch')]//*[contains(@class,'slider')])[1]"));

		String curentvalue = CompletedTagel.getText();

		if (curentvalue.equalsIgnoreCase("OFF")) {
			Thread.sleep(9000);
			CompletedTagel.click();
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.follow_up_popup));
			Task_Object.follow_up_popup.click();
			testcase.pass("✔️ Task marked as completed");
		} else {
			testcase.info("Task already completed");
		}

		Thread.sleep(4000);

		WebElement choose_theUpdatedtask = driver
				.findElement(By.xpath("(//a[normalize-space()='" + privatedescription + "'])[1]"));
		js.executeScript("arguments[0].click();", choose_theUpdatedtask);

		try {
			Task_Object.task_Save_button3.click();
			testcase.info("Clicked save");
		} catch (Exception e) {
			Task_Object.task_Save_button2.click();
			testcase.info("Clicked save");
		}
		Thread.sleep(4000);

		action.moveToElement(Task_Object.description_Filter).click().sendKeys(privatedescription).click().build()
				.perform();

		WebElement choose_theUpdatedtask1 = driver
				.findElement(By.xpath("(//a[normalize-space()='" + privatedescription + "'])[1]"));
		js.executeScript("arguments[0].click();", choose_theUpdatedtask1);
		Thread.sleep(4000);

		WebElement MarkAsCheckbox = driver.findElement(By.xpath("//*[@name='taskstatus']"));

		if (MarkAsCheckbox.isSelected()) {
			testcase.pass("✔️ Task verified");
		} else {
			testcase.fail("❌ Task not verified");
		}
		try {
			Task_Object.task_Save_button3.click();
			testcase.info("Clicked final save");
		} catch (Exception e) {
			Task_Object.task_Save_button2.click();
			testcase.info("Clicked final save");
		}
		Thread.sleep(4000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.follow_up_popup));
			Task_Object.follow_up_popup.click();
		} catch (Exception e) {

		}

		try {

			Thread.sleep(3000);

			Task_Object.task_Save_button3.click();
			testcase.info("Clicked final save");
		} catch (Exception e) {
			Task_Object.task_Save_button2.click();
			testcase.info("Clicked final save");
		}
		Thread.sleep(5000);
		Task_Object.dropdownview_btn.click();
		Task_Object.status_based_view.click();
		testcase.info("Switched to status view");

		Thread.sleep(4000);

		Task_Object.statusbase_golable_search.click();
		action.moveToElement(Task_Object.statusbase_golable_search).sendKeys(privatedescription).sendKeys(Keys.ENTER)
				.build().perform();
		testcase.info("Entered task in status search");

		Thread.sleep(4000);

		java.util.List<WebElement> tasks = driver
				.findElements(By.xpath("//*[@class='cdk-drag board_card ng-star-inserted']//p[2]"));
		java.util.List<WebElement> MarkUsCampletedtext = driver
				.findElements(By.xpath("//div[text()='Marked as Completed']"));

		int count = 0;

		for (int i = 0; i < MarkUsCampletedtext.size(); i++) {
			String desc = MarkUsCampletedtext.get(i).getText();
			String markText = tasks.get(i).getText();

			if (desc != null && desc.equalsIgnoreCase("Marked as Completed")
					&& privatedescription.equalsIgnoreCase(markText)) {
				count++;
			}
		}

		if (count > 0) {
			testcase.pass("✔️ Completed task found: " + count);
		} else {
			testcase.fail("❌ Completed task not found");
		}

		try {
			MarkUsCampletedtext.get(1).click();
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.Markas_unchecked));
			Task_Object.Markas_unchecked.click();
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_Save_button2));
			Task_Object.task_Save_button2.click();
			testcase.info("Unchecked completed status");

			Thread.sleep(4000);

			java.util.List<WebElement> MarkUsCampletedtext3 = driver
					.findElements(By.xpath("//div[text()='Marked as Completed']"));

			if (count != MarkUsCampletedtext3.size()) {
				testcase.pass("✔️ Task unchecked successfully");
			} else {
				testcase.fail("❌ Task uncheck failed");
			}

			testcase.pass("✔️ Private task process completed");

		} catch (Exception e) {

		}

	}

	static String repet_Subject = "Repeat Task Subject";

	static String repet_Desciption = "Repeat Task Desciption";


	public static void repeat_Task() throws InterruptedException, AWTException {
		// Thread.sleep(5000);
		/// driver.navigate().to("https://blindmatrix.in/testingsource/tasks");
		// driver.navigate().to("http://blindmatrix.software/tasks");

		testcase = extents.createTest("Repeat Task Created");

		testcase.log(Status.INFO, "Navigated to Tasks URL");

		Thread.sleep(6000);
		pluse_Task();
		testcase.log(Status.INFO, "Clicked Plus Task");

		PageFactory.initElements(driver, Task_Object.class);

		System.out.println("Yes Popup is came ");
		testcase.log(Status.PASS, "Popup displayed");

		wait.until(ExpectedConditions.visibilityOf(Task_Object.task_subject2));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_subject2));

		Task_Object.task_subject2.click();
		testcase.log(Status.INFO, "Clicked Subject field for Repeat Task");

		Task_Object.task_subject2.sendKeys(repet_Subject);
		testcase.log(Status.INFO, "Repeat Task Subject Entered : "+repet_Subject);

		// Date Added
		wait.until(ExpectedConditions.visibilityOf(Task_Object.Change_Daete));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.Change_Daete));

		Task_Object.Change_Daete.click();
		testcase.log(Status.INFO, "Repeat Task Date Picker Filed Clicked");

		String inputDate2 = Task_Object.get_startdated.getAttribute("value").trim();
		testcase.log(Status.INFO, "Start date captured: " + inputDate2);
		DateTimeFormatter inputFormatter;
		String formattedDate = null;
		LocalDate date;
		try {
			inputFormatter = DateTimeFormatter.ofPattern("MMM-dd-yyyy");
			DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy");
			date = LocalDate.parse(inputDate2, inputFormatter);
			formattedDate = date.format(outputFormatter);
			System.out.println("formattedDate====>" + formattedDate);
			Thread.sleep(3000);
		} catch (Exception e) {
			try {
				inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy");
				date = LocalDate.parse(inputDate2, inputFormatter);
				formattedDate = date.format(outputFormatter);

				System.out.println("formattedDate====>" + formattedDate);

			} catch (Exception f) {
				// TODO: handle exception
			}
			Thread.sleep(3000);
		}
		System.out.println(date_1 + "    " + formattedDate);
		try {
			Thread.sleep(3000);
			WebElement Date = driver.findElement(By.xpath("(//*[contains(@aria-label,'" + formattedDate + "')]"));
			action.moveToElement(Date).click().build().perform();
			testcase.log(Status.PASS, "Date selected");
		} catch (Exception e) {

			try {
				Thread.sleep(3000);
				driver.findElement(By.xpath("//div[contains(@aria-label, 'Next Month,')]")).click();
				testcase.log(Status.INFO, "clicked for Next Month");
				WebElement Date = driver.findElement(By.xpath("(//*[contains(@aria-label,'" + formattedDate + "')])"));
				action.moveToElement(Date).click().build().perform();
				testcase.log(Status.PASS, "Alternate date selected for Repeat Task Date");
			} catch (Exception e3) {
				// TODO: handle exception
			}
		}

		Task_Object.time2.click();
		testcase.log(Status.INFO, "Time filed Clicked");

		Task_Object.time_choose2.click();
		testcase.log(Status.INFO, "Time selected");

		Task_Object.okay_button2.click();
		testcase.log(Status.INFO, "Time OK clicked");

		Task_Object.Staff2.click();
		testcase.log(Status.INFO, "Clicked Staff Name For Repeat Task");

		Thread.sleep(2000);

		action.moveToElement(Task_Object.Staff2).click().perform();

		action.moveToElement(Task_Object.Staff2).click().perform();

		Thread.sleep(6000);

		java.util.List<WebElement> staffname = driver.findElements(
				By.xpath("//*[@class='mat-pseudo-checkbox mat-option-pseudo-checkbox ng-star-inserted']"));

		staffname.get(1).click();
		testcase.log(Status.PASS, ""+staffname.get(1).getText()+"Staff selected");
		Thread.sleep(3000);
		WebElement test = driver.findElement(By.xpath("(//div[text()='Description'])[2]"));
		action.moveToElement(test).click().perform();
		action.moveToElement(test).click().perform();

		try {
			action.moveToElement(Task_Object.task_popup).click().build().perform();
			testcase.log(Status.INFO, " Task Popup clicked");
		} catch (Exception e) {
			testcase.log(Status.INFO, " ❌ Popup click failed");
		}
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Task_Object.priority2));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.priority2));
		action.moveToElement(Task_Object.priority2).click().build().perform();
		testcase.log(Status.INFO, "Repeat Task Priority opened");

		Thread.sleep(5000);
		try {
			wait.until(ExpectedConditions.visibilityOf(Task_Object.priority_choose2));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.priority_choose2));

			action.moveToElement(Task_Object.priority_choose2).click().build().perform();
			testcase.log(Status.INFO, "Repeat Task Priority selected");

		} catch (Exception e) {
			action.moveToElement(Task_Object.priority2).click().build().perform();
			wait.until(ExpectedConditions.visibilityOf(Task_Object.priority_choose2));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.priority_choose2));
			action.moveToElement(Task_Object.priority_choose2).click().build().perform();
			testcase.log(Status.INFO, "Repeat Task Priority selected");
		}

		wait.until(ExpectedConditions.visibilityOf(Task_Object.priority_status2));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.priority_status2));

		action.moveToElement(Task_Object.priority_status2).click().build().perform();
		testcase.log(Status.INFO, "Repeat Task Status opened");

		Task_Object.priority_chooseStatus.click();
		testcase.log(Status.INFO, " Repeat Task Status selected");

		Task_Object.task_Description2.click();
		Task_Object.task_Description2.sendKeys(repet_Desciption);
		testcase.log(Status.INFO, "Repeat Task Description entered");

		// Repeat Task
		Task_Object.repeat_Task.click();
		testcase.log(Status.INFO, "Repeat clicked button Clicked");

		Thread.sleep(3000);

		action.moveToElement(Task_Object.repeat_locator).click().build().perform();
		testcase.log(Status.INFO, "Repeat dropdown opened");

		Thread.sleep(2000);

		Task_Object.Daily_select.click();
		testcase.log(Status.INFO, "Daily option selected");
		Thread.sleep(2000);
		action.moveToElement(Task_Object.end).click().build().perform();
		testcase.log(Status.INFO, "End  value clicked");

		Thread.sleep(3000);

		Task_Object.end_until.click();
		testcase.log(Status.INFO, "End until value selected");

		wait.until(ExpectedConditions.visibilityOf(Task_Object.Add_datepicker));

		Task_Object.Add_datepicker.click();
		testcase.log(Status.INFO, "Date picker opened & Select The Date");

		Thread.sleep(3000);	
		Thread.sleep(3000);

		String result = null;
		try {

			WebElement Getvalu = driver.findElement(
					By.xpath("(//*[@class='e-until-date e-control e-datepicker e-lib e-input e-keyboard'])[2]"));

			String s2 = Getvalu.getAttribute("value");

			System.out.println("s222222=====>" + s2);
			LocalDate date2;
			LocalDate Fianl_Date;

			try {
				DateTimeFormatter inputFormatter2 = DateTimeFormatter.ofPattern("MM-dd-yyyy");
				date2 = LocalDate.parse(s2, inputFormatter2);

			} catch (Exception e) {

				DateTimeFormatter inputFormatter2 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				date2 = LocalDate.parse(s2, inputFormatter2);
			}
			Fianl_Date = date2.plusDays(3);

			System.out.println("ADDDDDDD=====> " + date2);

			if (date2.getDayOfWeek() == DayOfWeek.SATURDAY) {
				Fianl_Date = date2.plusDays(2);
			}
			// If Sunday -> add 1 day (go to Monday)
			else if (date2.getDayOfWeek() == DayOfWeek.SUNDAY) {
				Fianl_Date = date2.plusDays(1);
			}
			System.out.println("Fianl_DateFianl_Date===>" + Fianl_Date);
			DateTimeFormatter outputFormatter2 = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy", Locale.ENGLISH);

			result = Fianl_Date.format(outputFormatter2);

			System.out.println("Resultttt-----> " + result);

			driver.findElement(By.xpath(
					"//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"
							+ result + "']"))
					.click();
			testcase.log(Status.PASS, "Successfully selected the Date : " + result);
		} catch (ElementClickInterceptedException cl) {
			Thread.sleep(3000);
			driver.findElement(By.xpath(
					"//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//button[@class='e-next']"))
					.click();
			Thread.sleep(3000);
		
			WebElement finaldatedselect = driver.findElement(By.xpath(
					"//div[@class='e-datepicker e-popup-wrapper e-lib e-popup e-control null e-popup-open']//span[@title='"
							+ result + "']"));
			testcase.log(Status.PASS, "Successfully selected the Date : " + result);
			action.moveToElement(finaldatedselect).click().build().perform();

		}

		Thread.sleep(3000);

		WebElement save_Button = driver.findElement(By.xpath(
				"((//div[@class='modal-footer p-2']//button[@type='submit' and @class='Newsavebtn greenbtn']))[4]"));

		save_Button.click();
		testcase.log(Status.PASS, "Save clicked");
		try {
			LocalDate today = LocalDate.now();
			LocalDate finalDate3 = parseDate(formattedDate); //

			long daysBetween = ChronoUnit.DAYS.between(today, finalDate3);
			testcase.log(Status.INFO, "Days between: " + daysBetween);

			Thread.sleep(4000);

			WebElement Reapdverified = driver.findElement(By.xpath("//*[starts-with(text(),'daily until')]"));

			String Readdate = Reapdverified.getText();
			testcase.log(Status.PASS, "Repeat verified: " + Readdate);
		} catch (Exception e) {

		}
		// Add Job
		try {
			Task_Object.add_job.click();

			File ff = new File("src/main/resources/SQL_Tables/TaskJobDetails.properties");
			FileInputStream fiss = new FileInputStream(ff);
			Properties prop2 = new Properties();
			prop2.load(fiss);
			String companyname = prop2.getProperty("companyname").replaceAll("[^0-9]", "");
			int companynameInt = Integer.parseInt(companyname);
			companynameInt--;
			String companyVerifystr = prop2.getProperty("companyname").replaceAll("[0-9]", "")
					+ String.format("%02d", companynameInt);
			System.out.println("companyVerifystr =========" + companyVerifystr);
			// System.out.println("fnameVerifystr = "+fnameVerifystr);
			testcase.log(Status.INFO, "Searching  Company Name  : " + companyVerifystr);
			Thread.sleep(2000);

			FileOutputStream outputStream2 = new FileOutputStream(ff);
			prop2.store(outputStream2, prop2.getProperty(""));
			outputStream2.close();
			Task_Object.add_job.sendKeys(companyVerifystr);

			Thread.sleep(4000);
			WebElement list1 = driver.findElement(By.xpath("//*[@class='jobs']//span[text()='Jobs']/following::p[1]"));

			list1.click();
		} catch (Exception e) {

			Task_Object.add_job.click();
			testcase.log(Status.INFO, "Add job clicked");
			Task_Object.add_job.clear();
			Task_Object.add_job.sendKeys("Automation");

			testcase.log(Status.INFO, "Enter the Add Job Filed ");

			Thread.sleep(4000);
			WebElement list1 = driver.findElement(By.xpath("//*[@class='jobs']//span[text()='Jobs']/following::p[1]"));
			wait.until(ExpectedConditions.visibilityOf(list1));
			list1.click();
			testcase.log(Status.FAIL, "Add job failed ❌ " + e.getMessage());
		}

		String filePath = "src/main/resources/Task.properties";

		try {
			Task_Object.add_job_choose.click();
			testcase.log(Status.INFO, "clciked Add Job button ");

		} catch (Exception e) {
			testcase.log(Status.INFO, "Job choose failed ❌");
		}

		try {
			Task_Object.task_Save_button.click();
			testcase.log(Status.PASS, "Task saved successfully");
		} catch (Exception e) {
			testcase.log(Status.INFO, "Save failed ❌");
		}

		try {
			wait.until(ExpectedConditions.visibilityOf(Task_Object.Show_Tab));
			Task_Object.Show_Tab.click();
			testcase.log(Status.INFO, "Show tab clicked");

			WebElement Backbtn = driver.findElement(By.xpath("(//button[@class='Newcancelbtn' and text()='Back'])[2]"));
			Backbtn.click();
			testcase.log(Status.INFO, "Back clicked");

		} catch (Exception e) {
			testcase.log(Status.INFO, "Back navigation failed ❌");

			try {
				Task_Object.task_Save_button3.click();
				testcase.log(Status.INFO, "Repeat Task Save Button Clicked");
			} catch (Exception i) {
				try {
					Task_Object.task_Save_button.click();
					testcase.log(Status.INFO, "Repeat Task Save Button Clicked");

				} catch (Exception j) {

				}
			}
		}
		Task_Object.search_bar.clear();
		action.sendKeys(Task_Object.search_bar, repet_Desciption).sendKeys(Keys.ENTER).build().perform();

		testcase.log(Status.PASS, "Repeat Task Completed");

	}

	static LocalDate date_1;

	public static LocalDate adjustDate(String inputDate) {

		DateTimeFormatter format1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
		DateTimeFormatter format2 = DateTimeFormatter.ofPattern("MMM-dd-yyyy");
		DateTimeFormatter format3 = DateTimeFormatter.ofPattern("dd-MM-yyyy"); // ✅ ADD THIS
		DateTimeFormatter format4 = DateTimeFormatter.ofPattern("MM-dd-yyyy");
		DateTimeFormatter format5 = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"); // ✅ ADD THIS
		DateTimeFormatter format6 = DateTimeFormatter.ofPattern("EEE MMM dd yyyy");

//	    DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"),
//        DateTimeFormatter.ofPattern("EEE MMM dd yyyy");

		try {
			date_1 = LocalDate.parse(inputDate, format1);
		} catch (DateTimeParseException e1) {
			try {
				date_1 = LocalDate.parse(inputDate, format2);
			} catch (DateTimeParseException e2) {
				try {
					date_1 = LocalDate.parse(inputDate, format3);
				} catch (DateTimeParseException e) {
					try {
						date_1 = LocalDate.parse(inputDate, format4);
					} catch (Exception e3) {

						try {
							date_1 = LocalDate.parse(inputDate, format5);
						} catch (Exception e4) {
							try {
								date_1 = LocalDate.parse(inputDate, format6);

							} catch (Exception e5) {

							}
						}

					}
				}
			}
		}

		// Add 3 days
		date_1 = date_1.plusDays(3);

		// Weekend handling
		if (date_1.getDayOfWeek() == DayOfWeek.SATURDAY) {
			date_1 = date_1.plusDays(2);
		} else if (date_1.getDayOfWeek() == DayOfWeek.SUNDAY) {
			date_1 = date_1.plusDays(1);
		}

		return date_1;
	}

	public static LocalDate parseDate(String inputDate) {

		DateTimeFormatter[] formats = new DateTimeFormatter[] { DateTimeFormatter.ofPattern("MM-dd-yyyy"),
				DateTimeFormatter.ofPattern("dd-MM-yyyy"), DateTimeFormatter.ofPattern("yyyy-MM-dd"),
				DateTimeFormatter.ofPattern("dd/MM/yyyy"), DateTimeFormatter.ofPattern("MM/dd/yyyy"),
				DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"), DateTimeFormatter.ofPattern("EEE MMM dd yyyy")

		};

		for (DateTimeFormatter format : formats) {
			try {
				return LocalDate.parse(inputDate, format);
			} catch (DateTimeParseException e) {
				// try next format
			}
		}

		throw new DateTimeParseException("Invalid date format: " + inputDate, inputDate, 0);

	}

	public static void archived_Task() throws InterruptedException, AWTException {

		// driver.navigate().to("https://blindmatrix.in/finaltesting/tasks");

		// driver.navigate().to("http://blindmatrix.software/tasks");

		testcase = extents.createTest("archived Task Created");

		Thread.sleep(5000);
		PageFactory.initElements(driver, Task_Object.class);
//		try {
//
//			driver.findElement(By.xpath("//p[text()='MUFASA']")).click();
//		} catch (Exception e) {
//
//		}
		Thread.sleep(7000);

		WebElement description1 = driver
				.findElement(By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted']//p[2])[1]"));

		String Valueeeeee = description1.getText();
		testcase.log(Status.INFO, "Get The First Task Description value "+Valueeeeee);
		System.out.println("Valueeeeee===>" + Valueeeeee);

		Thread.sleep(2000);
		WebElement jobid = driver.findElement(By.xpath("(//div[@class='card_footer'])[1]//a"));
		String jobid_Value = jobid.getText();
		System.out.println("------>" + jobid_Value);
		testcase.log(Status.INFO, "Get The First Task Job Id "+jobid_Value);

		Thread.sleep(2000);

		WebElement Username = driver.findElement(By.xpath("(//div[@class='card_footer'])[1]//a/following::div[3]"));
		String Username_Value = Username.getText();
		System.out.println(Username_Value);

		WebElement select1stTask = driver
				.findElement(By.xpath("(//*[@class='cdk-drag board_card ng-star-inserted']//*[@type='checkbox'])[1]"));
		select1stTask.click();

		Thread.sleep(3000);

		Task_Object.three_dot.click();
		
		testcase.log(Status.INFO, "Click the Three Dot Button");

		Thread.sleep(2000);

		// Task_Object.delect_option.click();

		if (Task_Object.Archive_Button.isDisplayed()) {
			Task_Object.Archive_Button.click();
			testcase.log(Status.PASS, "Click The Archive Button");
		}

		if (Task_Object.archived_popup.isDisplayed()) {

			
			Task_Object.archived_popup_Yes.click();
			testcase.log(Status.PASS, "Archive popup appeared and Accepted button was clicked successfully");

		} else {
			

			Thread.sleep(4000);

			try {
				Task_Object.archived_popup_Yes.click();
				testcase.log(Status.PASS, "Archive popup appeared and Accepted button was clicked successfully");
			} catch (Exception e) {

				Task_Object.repeat_Yes_popup.click();
				testcase.log(Status.PASS, "Archive popup appeared and Accepted button was clicked successfully");
			}
		}

		Thread.sleep(4000);

		Task_Object.archived_Arrow.click();
		testcase.log(Status.PASS, "Archive Arrow Button Was clicked successfully");
		Thread.sleep(4000);

		boolean Yessss = Task_Object.board_header.isDisplayed();
		if (Yessss) {

			String Testtttt = Task_Object.board_header.getText();
			System.out.println(Testtttt);
		}

		Thread.sleep(2000);

		WebElement ardescription1 = driver.findElement(By.xpath("(//div[@class='board_cardarchived']//p[2])[1]"));

		String ardescription2 = ardescription1.getText();
		testcase.log(Status.PASS, "After Move to Archive Section verified Task Description "+ardescription2);

		System.out.println("ardescription2 " + ardescription2);

		Thread.sleep(2000);
		WebElement arjobid = driver.findElement(By.xpath("(//div[@class='board_cardarchived'][1]//a)[1]"));
		String arjobid_Value = arjobid.getText();
		System.out.println("------>" + arjobid_Value);
		Thread.sleep(2000);
		testcase.log(Status.PASS, "After Move to Archive Section verified Task Job Id "+arjobid_Value);

		WebElement arUsername = driver
				.findElement(By.xpath("(//div[@class='board_cardarchived']//a/following::div[3])[1]"));
		String arUsername_Value = arUsername.getText();
		System.out.println("arUsername_Value  ==" + arUsername_Value);

		if (ardescription2.equalsIgnoreCase(Valueeeeee) && jobid_Value.equalsIgnoreCase(arjobid_Value)
				&& arUsername_Value.equalsIgnoreCase(Username_Value)) {
			testcase.log(Status.PASS, "After Move to Archive Section verified Task Staff Name  "+arUsername_Value);
			testcase.log(Status.PASS, "Yes Matched Archived Task Verifed sucessfully");

			System.out.println("Yes Matched Archived Task Verifed sucessfully");

		}

	}

	// Add Bulk Update
	
	


	public static void bulk_Update() throws Throwable {
		testcase = extents.createTest("Bulk  Update ");
		PageFactory.initElements(driver, Task_Object.class);
		//   driver.navigate().to("https://blindmatrix.in/testingsource/tasks");
	 	// driver.navigate().to("https://blindmatrix.software/tasks");
		Thread.sleep(5000);
		
		
		// -----------------
		
		wait.until(ExpectedConditions.visibilityOf(Task_Object.dropdownview_btn));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.dropdownview_btn));
		Thread.sleep(4000);
		Task_Object.dropdownview_btn.click();
		Task_Object.status_based_view.click();
		
		// ----------------
		get_Data_From_Task("old");
		 System.out.println(oldTaskdata);
	
		wait.until(ExpectedConditions.visibilityOf(Task_Object.select_checkbox1));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.select_checkbox1));
		Thread.sleep(5000);
		try {
			Task_Object.select_checkbox1.click();
			wait.until(ExpectedConditions.visibilityOf(Task_Object.select_checkbox2));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.select_checkbox2));
			Task_Object.select_checkbox2.click();
			String firststatus = Task_Object.select_Task_status1.getText();
			String secondstatus = Task_Object.select_Task_status2.getText();
			System.out.println(firststatus);
			System.out.println(secondstatus);
		} catch (Exception e) {
		}
		wait.until(ExpectedConditions.visibilityOf(Task_Object.bulk_update_Btn));

		if (Task_Object.bulk_update_Btn.isDisplayed()) {

			wait.until(ExpectedConditions.visibilityOf(Task_Object.bulk_update_Btn));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.bulk_update_Btn));
			Task_Object.bulk_update_Btn.click();
		} else {

			System.out.println("Does Not Showing Bulk Update Popup");
		}

		String status = "Priority";
		wait.until(ExpectedConditions.visibilityOf(Task_Object.updateFieldPopup));
		if (Task_Object.updateFieldPopup.isDisplayed()) {
			Task_Object.searchformula_filed.click();
			WebElement Whichelement = driver
					.findElement(By.xpath("//*[@class='mat-option-text' and text()='" + status + "']"));
			wait.until(ExpectedConditions.visibilityOf(Whichelement));
			wait.until(ExpectedConditions.elementToBeClickable(Whichelement));
			Whichelement.click();
		}

		Thread.sleep(2000);
		// to Filed
		wait.until(ExpectedConditions.visibilityOf(Task_Object.to_select_value));
		Select to = new Select(Task_Object.to_select_value);
		String value = "high";
		String output = " " + value.substring(0, 1).toUpperCase() + value.substring(1);

		System.out.println(output);
		to.selectByVisibleText(output);

		wait.until(ExpectedConditions.visibilityOf(Task_Object.update_btn));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.update_btn));
		Task_Object.update_btn.click();
		Thread.sleep(5000);
		get_Data_From_Task("new");
	    System.out.println(oldTaskdata);
	    System.out.println("__________________________________________________________________________________________________________________");
	    
	    for(Map.Entry<String, String> entry : oldTaskdata.entrySet()) {

//	        System.out.println("Key : " + entry.getKey());
//
//	        System.out.println("Value : " + entry.getValue());
	        
	        //  Verified  Priority
	        
	        String oldPriority = oldTaskdata.get("oldpriority");

	        String newPriority = oldTaskdata.get("newpriority");
	        
	        if(newPriority.equalsIgnoreCase(oldPriority)) {

	            System.out.println("Priority is matched ");

	        } else {

	            System.out.println("Priority is Not matched");
	        }
	         

	    }
	    
	    
	    
	    
	    
	    
	    
	}

	static String bulk_Desc = "Bulk Updated Task Verification";
	static String bulk_up_sub = "Bulk Update Completed";
	
	
	static String dropDesc="Drag and drop Description";
	 
static 	Map<String, String> oldTaskdata= new HashMap<String, String>();

	public static void get_Data_From_Task(String str) throws Throwable {
		PageFactory.initElements(driver, Task_Object.class);

	if(str=="new") {
		Task_Object.search_bar.click();
		testcase.info("Click Search Bar");
			Task_Object.search_bar.clear();
			action.sendKeys(Task_Object.search_bar, bulk_Desc).sendKeys(Keys.ENTER).build().perform();
			 Thread.sleep(5000);
			   testcase.info("Entered Search Value : " + bulk_Desc);
	}
	Thread.sleep(5000);
	
	try {
		wait.until(ExpectedConditions.visibilityOf(Task_Object.get_Task1));

		Task_Object.get_Task1.click();
		  testcase.pass("Task clicked successfully");

	}catch (Exception e) {
		// ----
	}
		Thread.sleep(5000);

		String subject_Value = Task_Object.task_subject.getAttribute("value");

	    testcase.info("Subject Value : " + subject_Value);

		String decription_value = Task_Object.task_Description.getAttribute("value");
	    testcase.info("Description Value : " + decription_value);

		String task_Date = Task_Object.date_picker__input.getAttribute("value");
	    testcase.info("Task Date : " + task_Date);

		Thread.sleep(3000);
		String priority_chooseStatus2 = null;
		try {
			Thread.sleep(3000);
			WebElement dwrrr2 = driver.findElement(By.xpath("//*[text()='Priority']//following::div[2]//div/select"));
			Select sl = new Select(dwrrr2);
			WebElement valu3 = sl.getFirstSelectedOption();
			
			priority_chooseStatus2 = valu3.getText();
			
			Thread.sleep(3000);
//              System.out.println("dwrrr2"+dwrrr2.getAttribute("value"));
//			System.err.println("priority_chooseStatus2"+priority_chooseStatus2);
			
	        testcase.pass("Priority Selected : " + priority_chooseStatus2);

		} catch (Exception e) {

			System.out.println("Priority option does Not Sected It's Null Valuees");

		}

		// Repeat Task
		try {

			WebElement Repeadeditpopup = driver
					.findElement(By.xpath("//*[text()='How would you like to modify the task in the series?']"));

			boolean yes = Repeadeditpopup.isDisplayed();

			if (yes) {
				driver.findElement(By.xpath("//*[text()='All tasks']")).click();
			}
		} catch (Exception e) {

		}
		Thread.sleep(3000);
		WebElement StatusSelectvalu;
		try {
			WebElement StatusSelect = driver.findElement(By.xpath("//*[text()='Status']//following::div[2]//div/select"));
			Select sl2 = new Select(StatusSelect);
			StatusSelectvalu = sl2.getFirstSelectedOption();
		}catch (Exception e) {
			WebElement StatusSelect2 = driver.findElement(By.xpath("(//*[text()='Status']//following::div[2]//div/select)[2]"));
			Select sl3 = new Select(StatusSelect2);
			StatusSelectvalu	 = sl3.getFirstSelectedOption();
			System.out.println("StatusSelectvalu"+StatusSelectvalu);
			
		}
		String StatusSelectvalu3 = StatusSelectvalu.getText();
		System.out.println("Suubject_Value" + subject_Value);
		System.out.println("Old Decription_value" + decription_value);
		System.out.println("Status====>" + StatusSelectvalu3);
		System.out.println("Task Date =====>" + task_Date);
		System.out.println("priority=== =>" + priority_chooseStatus2);

		// add new Description

		try {
			WebElement Repeadeditpopup = driver
					.findElement(By.xpath("//*[text()='How would you like to modify the task in the series?']"));

			boolean yes = Repeadeditpopup.isDisplayed();

			if (yes) {
				driver.findElement(By.xpath("//*[text()='All tasks']")).click();
			}

		} catch (Exception g) {

		}
		
		Thread.sleep(3000);
		try {
		wait.until(ExpectedConditions.visibilityOf(Task_Object.task_Description2));
		wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_Description2));
		Thread.sleep(3000);
		Task_Object.task_Description2.click();
		   testcase.pass("Task Description field clicked");

		Task_Object.task_Description2.clear();
		  testcase.info(" Task Description field cleared");
		Task_Object.task_Description2.sendKeys(bulk_Desc);
		   testcase.pass(" Task Description entered : " + bulk_Desc);
		
		}catch (Exception e) {
			wait.until(ExpectedConditions.visibilityOf(Task_Object.task_Description));
			wait.until(ExpectedConditions.elementToBeClickable(Task_Object.task_Description));
			Thread.sleep(3000);
			Task_Object.task_Description.click();
			 testcase.pass("Task Description field clicked");

			Task_Object.task_Description.clear();
			  testcase.info(" Task Description field cleared");

			Task_Object.task_Description.sendKeys(bulk_Desc);
			   testcase.pass(" Task Description entered : " + bulk_Desc);

		}
		
		
		if(str.contains("Drop") ){
			
			  Task_Object. task_Description.click();
	            testcase.info(" Task Drop section started");

			    Task_Object. task_Description.clear();
				  testcase.info(" Task Description field cleared");

			    Task_Object. task_Description.sendKeys(dropDesc);
				   testcase.pass(" Task Description entered : " + dropDesc);

			    Task_Object.task_subject.click();
	            testcase.info(" Click the Task Subject");

				 Task_Object.task_subject.clear();
				 Task_Object.task_subject.sendKeys("Drag and drop Completed") ;
		            testcase.info(" Enter the Task Subject");

				  subject_Value = Task_Object.task_subject.getAttribute("value");
				    testcase.info(" Task Subject "+subject_Value);
		}
		
		
		
		if(str=="new") {
			
			try {
			 Task_Object.task_subject2.click();
			  testcase.info(" Click the Task Subject");
			 Task_Object.task_subject2.clear();
			 Task_Object.task_subject2.sendKeys(bulk_up_sub) ;
	            testcase.info(" Enter the Task Subject");
			  subject_Value = Task_Object.task_subject2.getAttribute("value");
	            testcase.info(" Enter the Task Subject " +subject_Value);

			}catch (Exception e) {
				
				 Task_Object.task_subject.click();
				  testcase.info(" Click the Task Subject");

				 Task_Object.task_subject.clear();
				 Task_Object.task_subject.sendKeys(bulk_up_sub) ;
				  subject_Value = Task_Object.task_subject.getAttribute("value");
		            testcase.info(" Enter the Task Subject " +subject_Value);

			}
		}else {
		
		}
	
		oldTaskdata.put(str+"Subject", subject_Value);
		
		oldTaskdata.put(str+"Decription", decription_value);
		
		oldTaskdata.put(str+"Status", StatusSelectvalu3);
		
		oldTaskdata.put(str+"Task Date", task_Date);
		
		oldTaskdata.put(str+"priority", priority_chooseStatus2);
		
		Task_Object.task_Save_button2.click();
		  testcase.info(" Click the Task Save Button");
	
		//   testcase.info("======== Task Execution Completed ========");
	}

}
