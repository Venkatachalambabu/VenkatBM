package Appointment;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.aventstack.extentreports.Status;

import Job_form.Add_Job;

public class Add_new_appointment_from_job extends Add_Job {

	public static void Add_New_appointment_from_job_page() throws InterruptedException {

		PageFactory.initElements(driver, Add_Appointment_pageobject.class);
		
		testcase=extents.createTest("Add Appointment from job page");
		
		Add_Appointment_pageobject.jobappointmenttag.click();
		Thread.sleep(2000);
		try {
			Add_Appointment_pageobject.jobappointmentplus.click();
		} catch (NoSuchElementException e) {
			Add_Appointment_pageobject.jobappointmentplus2.click();
		}
		testcase.log(Status.INFO, "Click Add appointment tag on job page");
		Thread.sleep(2000);

	}

	public static void New_appointmentpage() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Add_Appointment_pageobject.class);
		
		
		
		
		Appointment.Add_Appointment_pageobject.confirmbtn.click();

		testcase.log(Status.INFO, "Click the confirm checkbox");
		Thread.sleep(1000);


		Add_Appointment_pageobject.startdate.click();
		Thread.sleep(1000);

		testcase.log(Status.INFO, "select the starting date");
		Actions action6 = new Actions(driver);
		action6.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ENTER).perform();
		Thread.sleep(1000);
		Thread.sleep(1000);

		testcase.log(Status.INFO, "select the starting date");
		Thread.sleep(1000);
		String startdate = Add_Appointment_pageobject.startdate.getAttribute("value");
		String enddate = Add_Appointment_pageobject.enddate.getAttribute("value");

		if (startdate.equalsIgnoreCase(enddate)) {

			testcase.log(Status.PASS, "end date changed as per start date");
		} else {
			testcase.log(Status.FAIL, "end date *not* changed as per start date");
		}

		Add_Appointment_pageobject.starttime.click();
		Thread.sleep(1000);
		Actions action7 = new Actions(driver);
		action7.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
		Thread.sleep(1000);

		testcase.log(Status.INFO, "select the start time");
		String starttime = Add_Appointment_pageobject.starttime.getAttribute("value");
		String endtime = Add_Appointment_pageobject.endtime.getAttribute("value");

		if (starttime != endtime) {
			testcase.log(Status.PASS, "end time changed as per start time");
		} else {

			testcase.log(Status.FAIL, "end time *not* changed as per start time");
		}

		System.out.println(starttime + endtime);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mm a");

		// Parse the time strings to LocalTime
		LocalTime time1 = LocalTime.parse(endtime, formatter);
		LocalTime time2 = LocalTime.parse(starttime, formatter);

		// Calculate the difference between the two times
		Duration duration = Duration.between(time2, time1);

		// Get the hours and minutes from the duration
		long hours = duration.toHours();
		long minutes = duration.toMinutes() % 60;

		// Print the result
		System.out.println("Time difference: " + hours + " hours and " + minutes + " minutes");

		String estimatehrs = Add_Appointment_pageobject.estimatehrs.getAttribute("value");
		String estimatemins = Add_Appointment_pageobject.estimatemins.getAttribute("value");

		long estimatehrsl = Long.parseLong(estimatehrs);
		long estimateminsl = Long.parseLong(estimatemins);

		if (estimatehrsl == hours && estimateminsl == minutes) {
			System.out.println("estimation time hours and mins currectly calculated:" + estimatehrsl + ":" + estimateminsl);
		
			testcase.log(Status.PASS, "estimation time hours and mins currectly calculated:" + estimatehrsl + ":" + estimateminsl);
		
		} else {
			System.out.println("estimation time hours and mins wrongly showing" + estimatehrsl + ":" + estimateminsl);
			testcase.log(Status.FAIL, "estimation time hours and mins wrongly showing" + estimatehrsl + ":" + estimateminsl);

		}

		Add_Appointment_pageobject.appointmenttype.click();
		Thread.sleep(1000);
		Add_Appointment_pageobject.selectapptype.click();

		testcase.log(Status.INFO, "select the appointment type");
		Thread.sleep(2000);

		

		try {
			Select select1 = new Select(Add_Appointment_pageobject.staffdrop);
			select1.selectByIndex(1);
			Thread.sleep(1000);
			testcase.log(Status.PASS, "select the staff");
		} catch (Throwable e) {
			testcase.log(Status.FAIL, "single select is enabled");
			Add_Appointment_pageobject.staffdrop.click();
			Add_Appointment_pageobject.selectstaffdrop.click();
			Thread.sleep(1000);
			testcase.log(Status.PASS, "select the staff");
		}

		Thread.sleep(3000);

		try {

			if (Add_Appointment_pageobject.useralert.isDisplayed()) {
				String alert = Add_Appointment_pageobject.useralert.getText();
				System.out.println("message : " + alert);

				Add_Appointment_pageobject.startdate.click();
				Thread.sleep(1000);

				testcase.log(Status.INFO, "select the starting date");
				Actions action9 = new Actions(driver);
				action9.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ENTER).perform();
				Thread.sleep(1000);
			}

		} catch (NoSuchElementException e) {
			// TODO: handle exception
		}

		Thread.sleep(1000);
		Add_Appointment_pageobject.traveltimehrs.sendKeys("04");

		testcase.log(Status.INFO, "enter the travel time hours");
		Add_Appointment_pageobject.traveltimemins.sendKeys("49");

		testcase.log(Status.INFO, "enter the travel time mins");
		Thread.sleep(1000);

		Add_Appointment_pageobject.appointmentstatus.click();

		testcase.log(Status.INFO, "click appointment status box");
		Thread.sleep(1000);
		Add_Appointment_pageobject.selectappstatus.click();

		testcase.log(Status.INFO, "select appointment status ");

		LocalFileDetector detector = new LocalFileDetector();
		String path = new File("src//main//resources//1624277123242 (1).png").getAbsolutePath();
		File file = detector.getLocalFile(path);

		Add_Appointment_pageobject.upload.sendKeys(file.getAbsolutePath());
		Thread.sleep(1000);
		
		
		File f = new File("src//main//resources//Add_conatct2.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop4 = new Properties();
		prop4.load(fis);
		
		Add_Appointment_pageobject.descriptionbox.sendKeys(prop4.getProperty("decription"));
		Thread.sleep(3000);
		
		
		
		String decriptionstring = prop4.getProperty("decription").replaceAll("[^0-9]", "");
		int decriptionInt = Integer.parseInt(decriptionstring);
		decriptionInt++;
		String decriptionplus = prop4.getProperty("decription").replaceAll("[0-9]", "") + String.format("%02d", decriptionInt);
//		System.out.println(firstnameplus);
		prop4.setProperty("decription", decriptionplus);
		
		testcase.log(Status.INFO, "Enter the desccription");

		Add_Appointment_pageobject.savebtn.click();

		// Add_Appointment_pageobject.cancelbtn.click();
		Thread.sleep(2000);

		
		
		
		try {

			Add_Appointment_pageobject.infopopupokay.click();
			Thread.sleep(2000);

		} catch (Throwable e2) {
//			
		}
	
	
		testcase.log(Status.INFO, "click the save button");

		FileOutputStream outputStream2 = new FileOutputStream(f);
		prop4.store(outputStream2,prop4.getProperty(""));
		outputStream2.close();
		
	
		
		
		
		
		
		Add_Appointment_pageobject.showmore.click();
		Thread.sleep(2000);
		
		
		
		String dstring = prop4.getProperty("decription").replaceAll("[^0-9]", "");
		int dInt = Integer.parseInt(dstring);
		dInt--;
		String description = prop4.getProperty("decription").replaceAll("[0-9]", "") + String.format("%02d", dInt);

	
		WebElement descriptionelement=driver.findElement(By.xpath("(//*[text()=' "+description+" '])[2]"));
		
	String des=	descriptionelement.getText();

	System.out.println(des);
	
	Assert.assertEquals(des, description);

	Add_Appointment_pageobject.appointmentlistback.click();
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}

}
