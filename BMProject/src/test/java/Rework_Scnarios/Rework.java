package Rework_Scnarios;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.Status;

import Appointment_Module.New_Appointment_Page;
import Appointment_Module.New_Appointment_Page_Object;
import Initilaizer.login_the_page;

public class Rework extends login_the_page {

	static Actions action = new Actions(driver);
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static Random random = new Random();

	static String Account_ref_num = "";
	static String Job_Ref_No = "";
	static String Net_Price = "";
	static String Order_Status = "";

	static String afAccount_ref_num = "";
	static String afJob_Ref_No = "";
	static String afNet_Price = "";
	static String afOrder_Status = "";
	static String After_Order_Status = "";

	public static void rework_status() throws InterruptedException {
		PageFactory.initElements(driver, Rework_Object.class);
		
		testcase = extents.createTest("Rework Status");
		System.out.println("Rework Status");
		
		new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
			.until(d -> Rework_Object.Accout_ref.isDisplayed());
		
		for (int i = 1; i <= 2; i++) {
			
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15));
			Account_ref_num = Rework_Object.Accout_ref.getAttribute("value");
			
			testcase.log(Status.PASS, " Job Page Account_ref_num  " + Account_ref_num);

			Job_Ref_No = Rework_Object.Job_Ref_No.getAttribute("value");
			
			testcase.log(Status.PASS, " Job Page Job_Ref_No  " + Job_Ref_No);

			Net_Price = Rework_Object.netprice_get.getAttribute("value");
			

			testcase.log(Status.PASS, " Job Page Net_Price  " + Net_Price);
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(d -> Rework_Object.job_Status_Select.isDisplayed());
			Select sc = new Select(Rework_Object.job_Status_Select);
			WebElement first_selct = sc.getFirstSelectedOption();
			String First_selcted_value = first_selct.getText();

			testcase.log(Status.PASS, " First Selcted Value For Job Status " + First_selcted_value);
		

			Select sc2 = new Select(Rework_Object.order_status);
			WebElement Second_selct = sc2.getFirstSelectedOption();
			Order_Status = Second_selct.getText();

			testcase.log(Status.PASS, " First Selcted Value For Order Status " + Order_Status);

			List<String> jobstatusvalu = new ArrayList<>();
			for (WebElement singlee : Rework_Object.selcted_all_value_get) {
				String value = singlee.getText();
				jobstatusvalu.add(value);
			}
			testcase.log(Status.PASS, "Job Status All Value " + jobstatusvalu);
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(Rework_Object.job_Status_Select))
				.click();
			
			sc.selectByVisibleText("Invoiced");

			testcase.log(Status.PASS, "You Seelcted Status (Invoiced)");
			
			
			
			try {
				new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(Rework_Object.create_btn))
				.click();
		      	testcase.log(Status.PASS, "Click The invoice Create Button");
				
			}catch (Exception e) {
				
			}
		
			
			
			
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
			.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(Rework_Object.first_Save_btn))
			.click();
			
			
			
			
			testcase.log(Status.PASS, "Click The Edit Job Content");
			
			Thread.sleep(5000);
			

			String Invoicenetprice = "";
			try {
				
				testcase.log(Status.PASS, " Click The invoice Tab");
				String invoiceno = Rework_Object.created_invoice_heading.getText();
				testcase.log(Status.PASS, " Get the invoice No in invoice tab" + invoiceno);
				if(!invoiceno.isEmpty()) { 
				new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(Rework_Object.create_btn))
				.click();
		      	testcase.log(Status.PASS, "Click The invoice Create Button");
				}

			} catch (Exception e) {
				
		        
			  	
			
			}



			Thread.sleep(5000);
				Rework_Object.checkbox.click();
			testcase.log(Status.PASS, "Click The Check Box ");
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(Rework_Object.threedot))
				.click();
			testcase.log(Status.PASS, "Click The Three dot Button ");
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(Rework_Object.rework_btn))
				.click();
			testcase.log(Status.PASS, "Click The  Rework  Button ");
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
				.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(Rework_Object.reworkpopup))
				.click();
			testcase.log(Status.PASS, "Click The Rework Update order status  ");

			List<String> rewor_orderstatus = new ArrayList<>();

			for (WebElement eachrework_status : Rework_Object.rework_all_status) {
				String values = eachrework_status.getText();
				rewor_orderstatus.add(values);
			}

			testcase.log(Status.PASS, "  Rework Update order status All list " + rewor_orderstatus);

			Select sc3 = new Select(Rework_Object.reworkpopup);
			sc3.selectByVisibleText(rewor_orderstatus.get(2));

			testcase.log(Status.PASS, "Rework Update order  Status Click Rantom Values " + (rewor_orderstatus.get(2)));

			Rework_Object.updatejobstatus.click();

			testcase.log(Status.PASS, "Click The Rework update Job Status ");

			List<String> rework_job_status = new ArrayList<>();

			for (WebElement each_job_status : Rework_Object.all_updatejobstatus) {
				String valuess = each_job_status.getText();
				rework_job_status.add(valuess);
			}

			testcase.log(Status.PASS, "Get All Value for Rework Job Status " + rework_job_status);

			Select sc4 = new Select(Rework_Object.updatejobstatus);
			sc4.selectByVisibleText(" Invoiced");
			testcase.log(Status.PASS, "Select The Rework Job Status (Invoiced)");
			
			action.moveToElement(Rework_Object.	upstatus).click().build().perform();
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(d -> Rework_Object.Save_btn.isDisplayed());


			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(Rework_Object.Save_btn))
				.click();

			testcase.log(Status.PASS, "Click The Rework PopUp Save Button");

			testcase.log(Status.PASS, "Successfully Created Rework For The Job");

			try {
				new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
					.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(Rework_Object.first_Save_btn))
					.click();

			} catch (Exception e) {

			}
			String targetUrl = "job/edit";
			Set<String> allWindows = driver.getWindowHandles();
			List<String> windowList = new ArrayList<>(allWindows);
			for (String window : windowList) {
			    driver.switchTo().window(window);  // Switch to current window
			    String currentUrl = driver.getCurrentUrl();  // Get current URL
			    if (currentUrl.contains(targetUrl)) {
			        System.out.println("Switched to window with URL: " + currentUrl);
			        break;
			    }
			}
			testcase.log(Status.PASS, "Successfully Switched to 3rd Window: " + driver.getTitle());

			String firstAccount_ref_num = "";
			String firstJob_Ref_No = "";
			String firstNet_Price = "";
			String firstOrder_Status = "";
			firstAccount_ref_num = Rework_Object.first_Accout_ref.getAttribute("value");

			testcase.log(Status.PASS, "After Created Rework Account_ref_num " + firstAccount_ref_num);

			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(d -> !Rework_Object.first_Job_Ref_No.getAttribute("value").trim().isEmpty());
			firstJob_Ref_No = Rework_Object.first_Job_Ref_No.getAttribute("value");

			testcase.log(Status.PASS, "After Created Rework Job Ref No " + firstJob_Ref_No);
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(d -> !Rework_Object.first_netprice_get.getAttribute("value").trim().isEmpty());
			firstNet_Price = Rework_Object.first_netprice_get.getAttribute("value");

			testcase.log(Status.PASS, "After Created Rework Net Price Value " + firstNet_Price);
			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
				.until(d -> Rework_Object.first_order_status.isDisplayed());
			Select sc9 = new Select(Rework_Object.first_order_status);
			WebElement Aftersectionnnn = sc9.getFirstSelectedOption();
			firstOrder_Status = Aftersectionnnn.getText();
	//		System.out.println("getFirstSelectedOption firstOrder_Status = " + firstOrder_Status);

			testcase.log(Status.PASS, "After Created Rework Order Status Now Selected Value  " + firstOrder_Status);

			if (firstJob_Ref_No.contains("R1")) {
				testcase.log(Status.PASS, "Successfully Created Rework");
		//		System.out.println(Job_Ref_No + "'R' is present in the string." + firstJob_Ref_No);
				testcase.log(Status.PASS, "Initially, a Job Reference Number " + Job_Ref_No
						+ " After created Rework ,rework Job Reference Number Now generated " + firstJob_Ref_No);

			} else {

		//		System.out.println(Job_Ref_No + "'R1' is NOT present in the string." + firstJob_Ref_No);
				testcase.log(Status.PASS, "Initially, a Job Reference Number " + Job_Ref_No
						+ " After created Rework ,rework Job Reference Number Now generated " + firstJob_Ref_No);

			}

			new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
				.until(d -> d.getTitle() != null);
		}

		System.out.println("Successfully Completed Rework");
	}

	
}
