package Rework_Scnarios;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

import Appointment_Module.New_Appointment_Page;
import Appointment_Module.New_Appointment_Page_Object;

public class Task extends Rework {

	public static void Task_with_Appointment_alljobpage() throws InterruptedException, IOException {
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		PageFactory.initElements(driver, Task_Object.class);
		File fff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fil = new FileInputStream(fff);
		Properties proptask = new Properties();
		proptask.load(fil);
		Thread.sleep(4000);
		New_Appointment_Page_Object.Alljobs.click();
		testcase.log(Status.INFO, "Started the AllJob Section");
		testcase.log(Status.PASS, "successfully clicked All jobs ");
		Thread.sleep(10000);
		New_Appointment_Page_Object.alljobs_Default_view.click();
		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.searchbox);
		String fnameVerify = proptask.getProperty("firstname").replaceAll("[^0-9]", "");
		int fnameVerifyInt = Integer.parseInt(fnameVerify);
		fnameVerifyInt--;
		String fnameVerifystr = proptask.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", fnameVerifyInt);
		New_Appointment_Page_Object.searchbox.sendKeys(fnameVerifystr);
		testcase.log(Status.INFO, "Search  for FirstName = " + fnameVerifystr);
		Thread.sleep(5000);
	// 	action.keyDown(Keys.BACK_SPACE).pause(400).keyUp(Keys.BACK_SPACE PACE).build().perform();
		WebElement myapoointmentfname = driver
				.findElement(By.xpath("(//div[@class='ag-cell-wrapper']//a[text()='" + fnameVerifystr + "'])"));
		js.executeScript("arguments[0].click();", myapoointmentfname);
		testcase.log(Status.PASS, "successfully clicked FirstName = " + fnameVerifystr);
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Open New window All Job Page");
		New_Appointment_Page.windowhandle();
		Thread.sleep(2000);
		String Str = New_Appointment_Page_Object.Appointmentsheading.getAttribute("value");
		Thread.sleep(2000);
		System.out.println(Str);
		try {
			all_Job_Verification_Task();
		} catch (Exception e) {
			
		}
		Thread.sleep(9000);
		action.moveToElement(Task_Object.show_more_btn).click().build().perform();
		Thread.sleep(5000);

		Task_Object.show_more_popup_close.click();

		System.out.println("show_more_popup_close");

		FileOutputStream outputStream4 = new FileOutputStream(fff);
		proptask.store(outputStream4, proptask.getProperty(""));
		outputStream4.close();
	}

	public static void Add_apinment_with_task() throws InterruptedException, IOException {
		testcase = extents.createTest("Task Integration");
		testcase.log(Status.INFO, "Create New Task");
		PageFactory.initElements(driver, Task_Object.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2));
		wait.until(ExpectedConditions.visibilityOf(Task_Object.plusicon));
		Thread.sleep(5000);
		Task_Object.plusicon.click();
		testcase.log(Status.PASS, "Click The plusicon Button ");
		Task_Object.tasks_button.click();
		testcase.log(Status.PASS, "Click The Tasks Button ");
		testcase.log(Status.PASS, "successfully Open Tasks Pop up ");
		Thread.sleep(4000);
		File fff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fil = new FileInputStream(fff);
		Properties proptask = new Properties();
		proptask.load(fil);
		Thread.sleep(4000);
		String fnameVerify = proptask.getProperty("firstname").replaceAll("[^0-9]", "");
		int fnameVerifyInt = Integer.parseInt(fnameVerify);
		fnameVerifyInt--;
		String fnameVerifystr = proptask.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", fnameVerifyInt);
		Task_Object.searchbox.sendKeys(fnameVerifystr);
		testcase.log(Status.INFO, "Search  for FirstName = " + fnameVerifystr);
	//	action.keyDown(Keys.BACK_SPACE).pause(400).keyUp(Keys.BACK_SPACE).build().perform();
	
		try {
			Thread.sleep(5000);
		action.moveToElement(Task_Object.Addjob_inTask_page).click().build().perform();
		
		}catch (Exception e) {
			action.moveToElement(Task_Object.Addjob_inTask_pagee).click().build().perform();

		}
		testcase.log(Status.PASS, "Click The Tasks Page Add Job/Contact Box ");
		Thread.sleep(4000);
		 Add_taskk();
		Thread.sleep(9000);
		Task_with_Appointment_alljobpage();
		FileOutputStream outputStream4 = new FileOutputStream(fff);
		proptask.store(outputStream4, proptask.getProperty(""));
		outputStream4.close();

	}

	public static void Add_taskk() throws InterruptedException {
		Thread.sleep(5000);
		js.executeScript("arguments[0].click();", Task_Object.taskdescription);
		Thread.sleep(2000);
		try {
			action.moveToElement(Task_Object.tasksubject).click().build().perform();
			testcase.log(Status.PASS, "Click The Task Subject Page");
			js.executeScript("arguments[0].value='Testing Task';", Task_Object.tasksubject);
			Task_Object.tasksubject.click();
	// 		Task_Object.tasksubject.clear();
			Task_Object.tasksubject.sendKeys("tasksubject");
			testcase.log(Status.PASS, "Enter The Task Subject");
			js.executeScript("arguments[0].click();", Task_Object.date);
		} catch (Exception e) {
			action.moveToElement(Task_Object.tasksubjectt).click().build().perform();
			testcase.log(Status.PASS, "Click The Task Subject Page");
			js.executeScript("arguments[0].value='Testing Task';", Task_Object.tasksubject);
			Task_Object.tasksubjectt.click();
		// 	Task_Object.tasksubjectt.clear();
			Task_Object.tasksubjectt.sendKeys("tasksubject");
			testcase.log(Status.PASS, "Enter The Task Subject");
			js.executeScript("arguments[0].click();", Task_Object.date);
		}
		try {
			Task_Object.date_Private.click();
		} catch (Exception e) {

		}
		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(2);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd");
		String day = futureDate.format(formatter);
		System.out.println("Current Day: " + day);
		try {
		WebElement fachdate = driver.findElement(
				By.xpath("(//section[@style='display: flex;']//span[@class='igx-calendar__date-content' and text()=' "
						+ day + " '])[1]"));
		Thread.sleep(4000);
		fachdate.click();
		}catch (Exception e) {
		
		}
		testcase.log(Status.PASS, "Click The Task page Date" + futureDate);
		try {
			action.moveToElement(Task_Object.add_Task_heading).click().build().perform();
		} catch (Exception e) {
			try {
			action.moveToElement(Task_Object.add_Task_headingg).click().build().perform();
			}catch (Exception d) {
				action.moveToElement(Task_Object.taskdescriptionn).click().build().perform();
			}
		}
		Thread.sleep(2000);
		testcase.log(Status.PASS, "Enter The Date Task page");
		try {
			action.moveToElement(Task_Object.time).click().build().perform();
		} catch (Exception e) {
			try {
			action.moveToElement(Task_Object.timee).click().build().perform();
			}catch (Exception k) {	
			}
			try {
				action.moveToElement(Task_Object.time_hours).click().build().perform();
			}catch (Exception n) {
			// 	action.moveToElement(Task_Object.time_hours).click().build().perform();
			}
		}
		testcase.log(Status.PASS, "Click The Time Task page");
		Thread.sleep(2000);
		try {
			action.moveToElement(Task_Object.time_add).click().build().perform();
		} catch (Exception e) {
			try {
		 	action.moveToElement(Task_Object.time_addd).click().build().perform();
			}catch (Exception u) {
			}
		}
		try {
			action.moveToElement(Task_Object.time_hours).click().build().perform();
		}catch (Exception e) {
		
		}
		Thread.sleep(2000);
		
		try {
		action.moveToElement(Task_Object.taskdescription).click().build().perform();
		}catch (Exception e) {
			action.moveToElement(Task_Object.taskdescriptionn).click().build().perform();
		}
		String datefach = Task_Object.date.getAttribute("value");
		System.out.println("datefach" + datefach);
		testcase.log(Status.PASS, "Enter The Time Task page");
		testcase.log(Status.INFO, "Get The Time Task page" + datefach);

		try {
		Task_Object.taskdescription.sendKeys("Testing Process");
		}catch (Exception e) {
			Task_Object.taskdescriptionn.sendKeys("Testing Process");
		}	
		testcase.log(Status.PASS, "Enter The Description Task page");

		if(Task_Object.staf_select.isDisplayed()) {
		Task_Object.staf_select.click();
		}else {
			Task_Object.staf_selectt.click();
		}
		
		testcase.log(Status.PASS, "Click The Staf filed Task page");
		ArrayList<String> staftname = new ArrayList<String>();
		List<WebElement> allstafname = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		for (WebElement Singlename : allstafname) {
			String Each_name = Singlename.getText();
			staftname.add(Each_name);
		}
		System.out.println("staftname" + staftname);

		testcase.log(Status.PASS, "Get The All  Staf Name in the Drop Down" + staftname);
		String name = staftname.get(staftname.size() - 1);
		System.out.println(name);
		WebElement stafnamee = driver.findElement(By.xpath("//span[text()='" + name + "']"));
		stafnamee.click();
		testcase.log(Status.PASS, "The selected Staff Name is " + name);

		WebElement createdBy = driver.findElement(By.xpath("//*[@name='createdBy']"));
		String Task_Objecttt = createdBy.getText();
		System.out.println(Task_Objecttt);

		testcase.log(Status.PASS, "Get The Created By Name is " + Task_Objecttt);
		try {
			action.moveToElement(Task_Object.add_Task_heading).click().build().perform();
		} catch (Exception e) {
		}
		Thread.sleep(3000);
		
		try {
		 action.moveToElement(Task_Object.description_search).click().build().perform();
		}catch (Exception e) {
					}
		if(Task_Object.save_button.isDisplayed()) {
		Task_Object.save_button.click();
		}else {
			Task_Object.save_buttonnn.click();
		}
		testcase.log(Status.PASS, "Click The Save Button");
		Thread.sleep(4000);
		action.moveToElement(Task_Object.tasks_dashbord).click().build().perform();
		testcase.log(Status.PASS, "Click The Tasks in Dashbord");
		Thread.sleep(3000);
		try {
			// js.executeScript("arguments[0].click();", Task_Object.description_search);
			Task_Object.description_search.click();
			Task_Object.description_search.sendKeys("Testing Process");

		} catch (Exception e) {

			action.moveToElement(Task_Object.description_search).click().build().perform();
			testcase.log(Status.PASS, "Description Search");
			Task_Object.description_search.sendKeys("Testing Process");
		}

		try {
			Task_Object.staf_search.click();

			testcase.log(Status.PASS, "Click The Staf Search");

			Task_Object.staf_search.sendKeys(name);
			testcase.log(Status.PASS, "The selected Staff Name is" + name);

		} catch (Exception g) {

		}
		Thread.sleep(5000);
		action.moveToElement(Task_Object.select_your_task).click().build().perform();

		Thread.sleep(5000);
		Task_Object.close_btns.click();
		testcase.log(Status.PASS, "CLose The Task Popup" + name);

	}

	public static void task_Section_Private() throws InterruptedException {
		PageFactory.initElements(driver, Task_Object.class);
		Thread.sleep(4000);
		Task_Object.plusicon.click();
		testcase.log(Status.PASS, "Click the Plusicon Button");
		Task_Object.tasks_button.click();
		testcase.log(Status.PASS, "Click the Task Button");
		Thread.sleep(5000);
		try {
			action.moveToElement(Task_Object.privatee_radio_button).click().build().perform();
			testcase.log(Status.PASS, "Click the Private Radio Button Task Page");
			Thread.sleep(2000);
			action.moveToElement(Task_Object.taskdescription).doubleClick().build().perform();

		} catch (Exception e) {

			js.executeScript("arguments[0].click();", Task_Object.privatee_radio_buttonn);
			Thread.sleep(2000);
			testcase.log(Status.PASS, "Click the Private Radio Button Task Page");
			js.executeScript("arguments[0].click();", Task_Object.taskdescription);
			// action.moveToElement(Task_Object
			// .taskdescription).doubleClick().build().perform();
		}
		Thread.sleep(4000);
		Add_taskk();

	}
	

	
	public static void all_Job_Verification_Task() throws InterruptedException {
		
		PageFactory.initElements(driver, Task_Object.class);
		Task_Object.tasks_Tab.click();
		Thread.sleep(5000);
		Task_Object.task_pluse_btn.click();
		action.moveToElement(Task_Object.tasksubjectt).click().build().perform();
		testcase.log(Status.PASS, "Click The Task Subject Page");
		js.executeScript("arguments[0].value='Testing Task';", Task_Object.tasksubject);
		Task_Object.tasksubjectt.click();
		Task_Object.tasksubjectt.sendKeys("tasksubject");
		testcase.log(Status.PASS, "Enter The Task Subject");
		js.executeScript("arguments[0].click();", Task_Object.date);
		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(2);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd");
		String day = futureDate.format(formatter);
		System.out.println("Current Day: " + day);
		try {
		WebElement fachdate = driver.findElement(
				By.xpath("(//section[@style='display: flex;']//span[@class='igx-calendar__date-content' and text()=' "
						+ day + " '])[1]"));
		Thread.sleep(4000);
		fachdate.click();
		}catch (Exception e) {	}
		action.moveToElement(Task_Object.time).click().build().perform();
		action.moveToElement(Task_Object.time_mm).click().build().perform();
		action.moveToElement(Task_Object.taskdescriptionn).click().build().perform();
		
		String datefach = Task_Object.date.getAttribute("value");
		System.out.println("datefach" + datefach);
		testcase.log(Status.PASS, "Enter The Time Task page");
		testcase.log(Status.INFO, "Get The Time Task page" + datefach);
		Task_Object.taskdescriptionn.sendKeys("Testing Process");
		testcase.log(Status.PASS, "Enter The Description Task page");
		Task_Object.staf_selectt.click();
		testcase.log(Status.PASS, "Click The Staf filed Task page");
		ArrayList<String> staftname = new ArrayList<String>();
		List<WebElement> allstafname = driver.findElements(By.xpath("//span[@class='mat-option-text']"));
		for (WebElement Singlename : allstafname) {
			String Each_name = Singlename.getText();
			staftname.add(Each_name);
		}
			testcase.log(Status.PASS, "Get The All  Staf Name in the Drop Down" + staftname);
			String name = staftname.get(staftname.size() - 1);
			System.out.println(name);
			WebElement stafnamee = driver.findElement(By.xpath("//span[text()='" + name + "']"));
			stafnamee.click();
			WebElement createdBy = driver.findElement(By.xpath("//*[@name='createdBy']"));
			String Task_Objecttt = createdBy.getText();
			System.out.println(Task_Objecttt);
			testcase.log(Status.PASS, "Get The Created By Name is " + Task_Objecttt);
			action.moveToElement(Task_Object.taskdescriptionn).click().build().perform();
			Task_Object.save_buttonn.click();
			testcase.log(Status.PASS, "Click The Save Button");
	}
	
	
	
	
	
}
