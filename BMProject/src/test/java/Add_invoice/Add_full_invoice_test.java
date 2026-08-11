package Add_invoice;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.github.dockerjava.api.model.Driver;

import Initilaizer.login_the_page;
import Job_form.Account_view_pageobject;
import Job_form.Add_job_pageobject;
import Job_form.Order_page_pageobject;

public class Add_full_invoice_test extends login_the_page {

	public static void create_full_invoice() throws InterruptedException, IOException {
		testcase = extents.createTest("Create Full Invoice").assignCategory("Job Form Module");

		// Initialize Page Objects
		PageFactory.initElements(driver, splitinvoice_pageobject.class);
		PageFactory.initElements(driver, Add_job_pageobject.class);

		PageFactory.initElements(driver, Account_view_pageobject.class);
		
		
		String currectwindow = driver.getWindowHandle();
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.globalthreedot));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.globalthreedot)).click();
		
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.viewtag));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.viewtag)).click();
		
		
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.Account_Viewtag));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.Account_Viewtag)).click();
		testcase.log(Status.INFO, "Clicked on Account View tag from three dot option");
		
		String targetUrl = "Contacts";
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
		
Thread.sleep(3000);
		
		Account_view_pageobject.paymentinfotag.click();
		Thread.sleep(2000);
		
		
		Account_view_pageobject.invoiceduedate.click();
		Thread.sleep(1000);

		Account_view_pageobject.invoiceduedate.sendKeys("5");
		Thread.sleep(3000);
		
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.invoiceduedatecondition));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.invoiceduedatecondition));
		Select invoiceduedate = new Select(Account_view_pageobject.invoiceduedatecondition);
		
		invoiceduedate.selectByIndex(2);
		Thread.sleep(2000);
		Account_view_pageobject.invoiceduedatedescription.sendKeys("Net Due 5 Days");
		Thread.sleep(2000);
		Account_view_pageobject.addcreditsbox.sendKeys("100");
		Thread.sleep(2000);
		
		Actions actions = new Actions(driver);
		actions.moveToElement(Account_view_pageobject.addcreditplusbtn).click(Account_view_pageobject.addcreditplusbtn).build().perform();
		
		
		Thread.sleep(2000);
		
		String creditlimit= Account_view_pageobject.creditlimitvalue.getAttribute("value");
		String availablecredit= Account_view_pageobject.creditavailablevalue.getAttribute("value");
		
		if(creditlimit.equals("100.00") && availablecredit.equals("100.00")) {
            testcase.log(Status.PASS, "Credit Limit and Available Credit updated correctly. Credit Limit: "+creditlimit+", Available Credit: "+availablecredit);
          } else {
        	              testcase.log(Status.FAIL, "Credit Limit or Available Credit not updated as expected. Credit Limit: "+creditlimit+", Available Credit: "+availablecredit);
          }
		
//		driver.close();//temporarily close the window
		
		
		
		
		driver.switchTo().window(currectwindow);
		
		driver.navigate().refresh();
		Thread.sleep(4000);
		
//		Alert alert = driver.switchTo().alert();
//		alert.accept(); 
//		Thread.sleep(6000);
		
		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.showmorepricedetails));

		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.showmorepricedetails));
		splitinvoice_pageobject.showmorepricedetails.click();
		
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", splitinvoice_pageobject.creditlimit);
		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.creditlimit));
		Thread.sleep(2000);
		String creditlimitjob = splitinvoice_pageobject.creditlimit.getText().substring(2);
		String availablecreditjob = splitinvoice_pageobject.creditavailable.getText().substring(2);
		
		if (creditlimitjob.equals("100.00") && availablecreditjob.equals("100.00")) {
			testcase.log(Status.PASS, "Credit Limit and Available Credit in Job matched Account View. Credit Limit: "
					+ creditlimitjob + ", Available Credit: " + availablecreditjob);
		} else {
			testcase.log(Status.FAIL,
					"Credit Limit or Available Credit in Job did not match Account View. Credit Limit: "
							+ creditlimitjob + ", Available Credit: " + availablecreditjob);
		}
		
		
		
		
		
		
		
		
		// Fetch initial invoice number and gross price
		String invoicenopre = splitinvoice_pageobject.invoicenobox.getAttribute("value");
		String Totalgross = splitinvoice_pageobject.grossprice.getAttribute("value");

		// Select 'Invoiced' in job status

		String currentjobstatus = new Select(Add_job_pageobject.jobstatus).getFirstSelectedOption().getText();

//		System.out.println("Current Job Status: " + currentjobstatus);
		Select select = new Select(Add_job_pageobject.jobstatus);
		select.selectByVisibleText("Invoiced");
		testcase.log(Status.INFO, "Selected Invoiced from the job status dropdown.");
		// Wait and Click Full Invoice Button

		Thread.sleep(2000);

		try {
			if (Add_job_pageobject.jobsavewarningpopup.isDisplayed()) {
				testcase.log(Status.INFO, "Job Save Warning popup is displayed");

				Add_job_pageobject.jobsavewarningsavebtn.click();
				testcase.log(Status.INFO, "Clicked on Job Save Warning popup Save button");
			} else {
				testcase.log(Status.INFO, "Job Save Warning popup is not displayed");
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		Thread.sleep(3000);
		splitinvoice_pageobject.cancelinvoicepopup.click();

		Thread.sleep(2000);

		String nowjobstatus = new Select(Add_job_pageobject.jobstatus).getFirstSelectedOption().getText();

//		System.out.println("Now Job Status: " + nowjobstatus);

		if (nowjobstatus.equals(currentjobstatus)) {
			testcase.log(Status.PASS,
					"Job status remained unchanged after cancelling invoice creation and stayed as: " + nowjobstatus);
		} else {
			testcase.log(Status.FAIL, "Job status changed unexpectedly after cancelling invoice creation. Before: "
					+ currentjobstatus + ", After: " + nowjobstatus);
		}

		select.selectByVisibleText("Invoiced");
		testcase.log(Status.INFO, "Select Invoiced from job status dropdown");

		Thread.sleep(2000);

		try {

			if (Add_job_pageobject.jobsavewarningpopup.isDisplayed()) {
				testcase.log(Status.INFO, "Job Save Warning popup is displayed");

				Add_job_pageobject.jobsavewarningsavebtn.click();
				testcase.log(Status.INFO, "Clicked on Job Save Warning popup Save button");
			} else {
				testcase.log(Status.INFO, "The Job Save Warning popup was not displayed.");
			}

		} catch (Exception e) {
			testcase.log(Status.INFO, "Job Save Warning popup is not displayed");
		}

		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.fullinvoicebutton)).click();
		testcase.log(Status.INFO, "Clicked the Full Invoice button.");
		// Wait for total invoice amount text to appear and be non-empty
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.totalinvoiceamount));
		String totalinvoiceamount = splitinvoice_pageobject.totalinvoiceamount.getText();
		testcase.log(Status.INFO, "Fetched the total invoice amount:" + totalinvoiceamount);
		if (totalinvoiceamount == null || totalinvoiceamount.trim().isEmpty()) {
			new WebDriverWait(driver, Duration.ofSeconds(5)).until(d -> {
				String t = splitinvoice_pageobject.totalinvoiceamount.getText();
				return t != null && !t.trim().isEmpty();
			});
			totalinvoiceamount = splitinvoice_pageobject.totalinvoiceamount.getText();
			testcase.log(Status.INFO, "Waited for total invoice amount to be populated: " + totalinvoiceamount);
		}
		

		String rawDate = splitinvoice_pageobject.paymentduedate.getAttribute("placeholder");
		
		String paymentduedatevalue = splitinvoice_pageobject.paymentduedate.getAttribute("value");
		
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(rawDate);

		LocalDate dateAfter5Days = LocalDate.now().plusDays(5);
		String formattedDate = dateAfter5Days.format(formatter);
		
		
		
		
		if (paymentduedatevalue.equals(formattedDate)) {
			testcase.log(Status.PASS, "Payment Due Date is correctly set to 5 days from today: " + paymentduedatevalue);
System.out.println("Expected Payment Due Date: " + formattedDate+", Actual: " + paymentduedatevalue);
		} else {
			testcase.log(Status.FAIL,
					"Payment Due Date is incorrect. Expected: " + formattedDate + ", Actual: " + paymentduedatevalue);
System.err.println("Expected Payment Due Date: " + formattedDate+", Actual: " + paymentduedatevalue);
		}
		
		
		
//		System.out.println("Raw Date: " + rawDate);

		// Click Create Invoice Button
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.createinvoice)).click();
		testcase.log(Status.INFO, "Clicked the Create Invoice button.");

		captureToastAndScreenshot("Full_Invoice_Created_Successfully");

		// Wait for the invoice number to change from the previous value
		String invoicenoafter = new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> {
			String v = splitinvoice_pageobject.invoicenobox.getAttribute("value");
			return (v != null && !v.trim().isEmpty() && !v.equals(invoicenopre)) ? v : null;
		});

		testcase.log(Status.INFO, "A new invoice number was created:" + invoicenoafter);

		// Check for null values correctly
		if (invoicenopre == null || invoicenopre.isEmpty()) {
//			System.out.println("Invoice number before is null or empty");
			testcase.log(Status.INFO, "The invoice number before creation was null or empty.");
		} else {
//			System.out.println("Invoice number before exists - INVOICE");
			testcase.log(Status.WARNING, "The invoice number after creation exists.");
		}

		if (invoicenoafter == null || invoicenoafter.isEmpty()) {
//			System.out.println("Invoice number after is null or empty");
			testcase.log(Status.WARNING, "The invoice number before creation was null or empty.");
		} else {
//	        System.out.println("Invoice number after exists - INVOICE");
			testcase.log(Status.PASS, "The invoice number after creation exists.");
		}

		// Add payment
		Thread.sleep(2000);
		
		
		
	driver.switchTo().window(windowList.get(1));
		
	driver.navigate().refresh();
	
	Thread.sleep(4000);
	
	String invoiceowedamount = Account_view_pageobject.invoiceowedvalue.getText()
	        .replaceAll("[^0-9.]", "").trim();
	
	String fullinvoiceamount=totalinvoiceamount.substring(2);
	
	if(invoiceowedamount.equals(fullinvoiceamount)) {
		testcase.log(Status.PASS,
				"Invoice Owed Amount in Account View matches Full Invoice Amount: " + invoiceowedamount);
		System.out.println("Invoice Owed Amount: " + invoiceowedamount + ", Full Invoice Amount: " + fullinvoiceamount);
	} else {
		testcase.log(Status.FAIL,
				"Invoice Owed Amount in Account View does not match Full Invoice Amount. Invoice Owed: "
						+ invoiceowedamount + ", Full Invoice: " + fullinvoiceamount);
		System.err.println("Invoice Owed Amount: " + invoiceowedamount + ", Full Invoice Amount: " + fullinvoiceamount);
	}
	
	String availablecredit2= Account_view_pageobject.creditavailablevalue.getAttribute("value");
//	double  availablecreditdouble=Double.parseDouble(availablecredit2);
	
	double  invoiceowedamountdouble=Double.parseDouble(invoiceowedamount);
	double  availablecreditcal=100-invoiceowedamountdouble;
	availablecreditcal=Math.round(availablecreditcal*100.0)/100.0;
	String availablecreditcalstr=String.format("%.2f", availablecreditcal);
	
	if(availablecredit2.equals(availablecreditcalstr)) {
		testcase.log(Status.PASS,
				"Available Credit in Account View is correctly updated after invoice creation: " + availablecredit2);
		System.out.println(
				"Available Credit: " + availablecredit2 + ", Calculated Available Credit: " + availablecreditcalstr);
	} else {
		testcase.log(Status.FAIL,
				"Available Credit in Account View is incorrect after invoice creation. Available Credit: "
						+ availablecredit2 + ", Calculated Available Credit: " + availablecreditcalstr);
		System.err.println(
				"Available Credit: " + availablecredit2 + ", Calculated Available Credit: " + availablecreditcalstr);
	}
		
		
		
	String paymentstatus= Account_view_pageobject.paymentstatus1st.getText();
		System.out.println("Payment Status: " + paymentstatus);
		
		String invoicenumberaccount= Account_view_pageobject.invoicenumber1st.getText();
		System.out.println("Invoice Number: " + invoicenumberaccount);
		
if(invoicenumberaccount.equals(invoicenoafter)) {
	testcase.log(Status.PASS, "Invoice Number in Account View matches created Invoice Number: " + invoicenumberaccount);
	System.out.println("Invoice Number in Account View matches created Invoice Number: " + invoicenumberaccount);
}else {
	testcase.log(Status.FAIL, "Invoice Number in Account View does not match created Invoice Number. Account View: "
			+ invoicenumberaccount + ", Created: " + invoicenoafter);
	System.err.println("Invoice Number in Account View does not match created Invoice Number. Account View: "
			+ invoicenumberaccount + ", Created: " + invoicenoafter);
}
		
		
		
	
		
		driver.switchTo().window(currectwindow);
		
		
		
		
		
		

		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.invoicepayment));

		splitinvoice_pageobject.invoicepayment.click();
		testcase.log(Status.INFO, "Clicked the Invoice & Payment tab.");
		Thread.sleep(2000);
		String invoicenumber = splitinvoice_pageobject.invoicenumbertable.getText();
		String invoicetotalamount = splitinvoice_pageobject.invoicetotalamounttable.getText();
		String invoicedate = splitinvoice_pageobject.invoicedatetable.getText();

		if (invoicenumber.equals(invoicenoafter)) {

			testcase.log(Status.PASS,
					"The invoice number in the table matches the created invoice number:" + invoicenumber);
		} else {
			testcase.log(Status.FAIL, "Invoice number in the table does not match created invoice number. Table: "
					+ invoicenumber + ", Created: " + invoicenoafter);

		}
		if (invoicetotalamount.equals(totalinvoiceamount)) {

			testcase.log(Status.PASS,
					"The invoice total amount in the table matches the created invoice amount:" + invoicetotalamount);
		} else {
			testcase.log(Status.FAIL,
					"The Invoice total amount in the table does not match created invoice amount. Table: "
							+ invoicetotalamount + ", Created: " + totalinvoiceamount);

		}

		DateFormat dateFormat = new SimpleDateFormat(rawDate);
		Date date = new Date();
		String currentdate = dateFormat.format(date);

	

		
		if (invoicedate.equals(currentdate)) {
			testcase.log(Status.PASS, "The invoice date in the table matches the current date:" + invoicedate);

		} else {
			testcase.log(Status.FAIL, "Invoice date in table does not match current date. Table: " + invoicedate
					+ ", Current: " + currentdate);

		}

		splitinvoice_pageobject.Addpaymentbutton.click();
		testcase.log(Status.INFO, "Clicked the Add Payment button");
		Thread.sleep(2000);

		Select select1 = new Select(splitinvoice_pageobject.invoicenopayment);
		select1.selectByVisibleText(invoicenumber);

		String outstandingamount = splitinvoice_pageobject.paymentoutstanding.getAttribute("value");

		invoicetotalamount = invoicetotalamount.replaceAll("[^0-9.]", "");

		if (outstandingamount.equals(invoicetotalamount)) {
			testcase.log(Status.PASS, "The Outstanding amount matches the invoice total amount: " + outstandingamount);

		} else {
			testcase.log(Status.FAIL, "The Outstanding amount does not match the invoice total amount. Outstanding: "
					+ outstandingamount + ", Invoice Total: " + invoicetotalamount);

		}

		Select paymenttype = new Select(splitinvoice_pageobject.paymenttype);
		paymenttype.selectByIndex(1);
		Thread.sleep(1000);
		String selectedpaymenttype = paymenttype.getFirstSelectedOption().getText();

		testcase.log(Status.INFO, "Selected the payment type as:" + selectedpaymenttype);

		Select paymentmethod = new Select(splitinvoice_pageobject.paymentmethod);
		paymentmethod.selectByIndex(1);
		Thread.sleep(1000);
		String selectedpaymentmethod = paymentmethod.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Selected the Payment method as: " + selectedpaymentmethod);

		String paymentamountvalue = splitinvoice_pageobject.paymentamount.getAttribute("value");
		if (paymentamountvalue.equals(invoicetotalamount)) {
			testcase.log(Status.PASS, "Display Payment amount matches invoice total amount: " + paymentamountvalue);

		} else {
			testcase.log(Status.FAIL, "Payment amount does not match invoice total amount. Payment Amount: "
					+ paymentamountvalue + ", Invoice Total: " + invoicetotalamount);

		}

		double totalpaymentamountint = Double.parseDouble(paymentamountvalue);
		double paymentamountintnew = totalpaymentamountint / 2;

//		paymentamountintnew = Math.round(paymentamountintnew * 100.0) / 100.0;         #payment amount already in 2 decimal form so no need to round it again
		
		String paymentamountmodify = String.format("%.2f", paymentamountintnew);
//		String paymentamountmodify = String.valueOf(paymentamountintnew);
		splitinvoice_pageobject.paymentamount.clear();

		splitinvoice_pageobject.paymentamount.sendKeys(paymentamountmodify);

		testcase.log(Status.INFO, "Modified the Payment amount to: " + paymentamountmodify);

		Select paymentuser = new Select(splitinvoice_pageobject.paymentuser);
		String paymentusername = paymentuser.getFirstSelectedOption().getText();

		if (paymentusername.equals("admin")) {
			testcase.log(Status.PASS, "The Payment user matches the logged in user: " + paymentusername);

		} else {
			testcase.log(Status.FAIL, "Payment user does not match logged in user. Payment User: " + paymentusername
					+ ", Logged In User: " + "admin");

		}

		String paymentdate = splitinvoice_pageobject.paymentdate.getAttribute("value");

		if (paymentdate.equals(currentdate)) {
			testcase.log(Status.PASS, "Payment date matches current date: " + paymentdate);

		} else {
			testcase.log(Status.FAIL, "Payment date does not match current date. Payment Date: " + paymentdate
					+ ", Current Date: " + currentdate);

		}

		splitinvoice_pageobject.notes.sendKeys("Payment completed by automation script.");

		testcase.log(Status.INFO, "Entered notes for the payment.");

		splitinvoice_pageobject.savepayment.click();

		testcase.log(Status.INFO, "Clicked on Save Payment button");

		captureToastAndScreenshot("Payment_Added_Successfully");

		Thread.sleep(2000);
		
		
		
		driver.switchTo().window(windowList.get(1));
		driver.navigate().refresh();
		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.invoiceowedvalue));
		
		String invoiceowedamountafterpayment = Account_view_pageobject.invoiceowedvalue.getText().substring(1);
		
//		double invoiceowedamountafterpaymentdouble=Double.parseDouble(invoiceowedamountafterpayment);
		
		double paidamount=Double.parseDouble(paymentamountmodify);
		double expectedowedamount=invoiceowedamountdouble - paidamount;
		
		String expectedowedamountstr=String.format("%.2f", expectedowedamount);
		
		if (invoiceowedamountafterpayment.equals(expectedowedamountstr)) {
			testcase.log(Status.PASS, "Invoice Owed Amount in Account View is correctly updated after payment: "
					+ invoiceowedamountafterpayment);
			System.out.println("Invoice Owed Amount after Payment: " + invoiceowedamountafterpayment + ", Expected: "
					+ expectedowedamountstr);
		} else {
			testcase.log(Status.FAIL, "Invoice Owed Amount in Account View is incorrect after payment. Invoice Owed: "
					+ invoiceowedamountafterpayment + ", Expected: " + expectedowedamountstr);
			System.err.println("Invoice Owed Amount after Payment: " + invoiceowedamountafterpayment + ", Expected: "
					+ expectedowedamountstr);
		}
		
		String availablecredit3= Account_view_pageobject.creditavailablevalue.getAttribute("value");
		
		double  availablecreditcal2=100-expectedowedamount;
		availablecreditcal2=Math.round(availablecreditcal2*100.0)/100.0;
		String availablecreditcalstr2=String.format("%.2f", availablecreditcal2);
		
		if (availablecredit3.equals(availablecreditcalstr2)) {
			testcase.log(Status.PASS,
					"Available Credit in Account View is correctly updated after payment: " + availablecredit3);
			System.out.println("Available Credit: " + availablecredit3 + ", Calculated Available Credit: "
					+ availablecreditcalstr2);
		} else {
			testcase.log(Status.FAIL, "Available Credit in Account View is incorrect after payment. Available Credit: "
					+ availablecredit3 + ", Calculated Available Credit: " + availablecreditcalstr2);
			System.err.println("Available Credit: " + availablecredit3 + ", Calculated Available Credit: "
					+ availablecreditcalstr2);
		}
		
		String paymentstatusafter= Account_view_pageobject.paymentstatus1st.getText();
		System.out.println("Payment Status after Payment: " + paymentstatusafter);
		
		
		
		Account_view_pageobject.batchpaymentbtn.click();
		
		Thread.sleep(2000);
		
	wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.batchpaymentheading));
	if(Account_view_pageobject.batchpaymentheading.isDisplayed()) {
		String batchpaymentheading= Account_view_pageobject.batchpaymentheading.getText();
		testcase.log(Status.PASS, "Batch Payment popup is displayed with heading: " + batchpaymentheading);
	} else {
		testcase.log(Status.FAIL, "Batch Payment popup is not displayed when expected.");
	}
	
	if(Account_view_pageobject.batchpaymentapplybtn.isEnabled()) {
		
		testcase.log(Status.FAIL, "Batch Payment Apply button is enabled, but it should be disabled by default.");
		System.err.println("Batch Payment Apply button is enabled, but it should be disabled by default.");
	} else {
		testcase.log(Status.PASS, "Batch Payment Apply button is disabled by default.");
		
	}
	
	
	Account_view_pageobject.batchpaymentcheckbox.click();
	
	Thread.sleep(2000);
	
	if(Account_view_pageobject.batchpaymentapplybtn.isEnabled()) {

		testcase.log(Status.PASS, "Batch Payment Apply button is enabled after selecting invoice.");
	} else {
		testcase.log(Status.FAIL, "Batch Payment Apply button is not enabled after selecting invoice.");
		System.err.println("Batch Payment Apply button is not enabled after selecting invoice.");
	}

	String batchpaymentamount= Account_view_pageobject.selectedjobamount.getAttribute("value");
if(batchpaymentamount.equals(invoiceowedamountafterpayment)) {
	testcase.log(Status.PASS, "Batch Payment amount matches added payment amount: " + batchpaymentamount);
	System.out
			.println("Batch Payment amount: " + batchpaymentamount + ", Added Payment Amount: " + invoiceowedamountafterpayment);
} else {
	testcase.log(Status.FAIL, "Batch Payment amount does not match added payment amount. Batch Payment: "
			+ batchpaymentamount + ", Added Payment: " + paymentamountmodify);
	System.err
			.println("Batch Payment amount: " + batchpaymentamount + ", Added Payment Amount: " + invoiceowedamountafterpayment);
}


Account_view_pageobject.batchpaymentapplybtn.click();

Thread.sleep(2000);
wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.addpaymentheading));
if(Account_view_pageobject.addpaymentheading.isDisplayed()) {
	String addpaymentheading = Account_view_pageobject.addpaymentheading.getText();
	testcase.log(Status.PASS, "Add Payment popup is displayed with heading: " + addpaymentheading);
} else {
	testcase.log(Status.FAIL, "Add Payment popup is not displayed when expected.");
}
		
String paymentforinvoice= Account_view_pageobject.paymentfor.getText();

if(paymentforinvoice.equals(invoicenoafter)) {
	testcase.log(Status.PASS, "Payment For field matches created Invoice Number: " + paymentforinvoice);
	System.out.println("Payment For field matches created Invoice Number: " + paymentforinvoice);
}else {
	testcase.log(Status.FAIL, "Payment For field does not match created Invoice Number. Payment For: "
			+ paymentforinvoice + ", Created: " + invoicenoafter);
	System.err.println("Payment For field does not match created Invoice Number. Payment For: " + paymentforinvoice
			+ ", Created: " + invoicenoafter);
}

Account_view_pageobject.paymenttype.click();
Thread.sleep(1000);

actions.moveToElement(Account_view_pageobject.selectpaymenttype).click().build().perform();

wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.paymentmethod));
wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.paymentmethod));
Account_view_pageobject.paymentmethod.click();

Thread.sleep(1000);
actions.moveToElement(Account_view_pageobject.selectpaymentmethod).click().build().perform();

Thread.sleep(2000);
Account_view_pageobject.notes.sendKeys("Payment added via Batch Payment.");

Account_view_pageobject.savepaymentbtn.click();






		
		
		
		driver.switchTo().window(currectwindow);
		Thread.sleep(1000);
		
		
		driver.navigate().refresh();
		Thread.sleep(4000);
		
		splitinvoice_pageobject.showmorepricedetails.click();
		
		Thread.sleep(2000);
		
		js.executeScript("arguments[0].scrollIntoView(true);", splitinvoice_pageobject.totalpaidbox);
		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.totalpaidbox));
		
		Thread.sleep(2000);
		String totallypaidafterbatchpayment = splitinvoice_pageobject.totalpaidbox.getAttribute("value");
		
		
		if(totallypaidafterbatchpayment.equals(invoiceowedamount)) {
			testcase.log(Status.PASS, "Payment add correctly from Batch payment" + totallypaidafterbatchpayment);
		}else {
			testcase.log(Status.FAIL, "Payment Not add correctly from Batch payment" + totallypaidafterbatchpayment);
System.out.println("Payment Not add correctly from Batch payment"+totallypaidafterbatchpayment);
		}
		
		
String outstandingafterbatchpayment = splitinvoice_pageobject.outstandingbox.getAttribute("value");
		
		
		if(outstandingafterbatchpayment.equals("0.00")) {
			testcase.log(Status.PASS, "Payment add correctly from Batch payment based on outstanding amount" + totallypaidafterbatchpayment);
		}else {
			testcase.log(Status.FAIL, "Payment Not add correctly from Batch payment based on outstanding amount" + totallypaidafterbatchpayment);
System.out.println("Payment Not add correctly from Batch payment based on outstanding amount"+totallypaidafterbatchpayment);
		}
		
		
		driver.switchTo().window(windowList.get(1));
		
		driver.navigate().refresh();
		
		
		Thread.sleep(4000);
	
		
		actions.moveToElement(Account_view_pageobject.threedot).click().build().perform();
		
		Thread.sleep(2000);
		
		
		actions.moveToElement(Account_view_pageobject.delete).click(Account_view_pageobject.delete).build().perform();
	Thread.sleep(2000);
	
	Account_view_pageobject.deleteokaybtn.click();
	
	Thread.sleep(2000);
	
	driver.close();
	
	
	driver.switchTo().window(currectwindow);
	Thread.sleep(1000);
	
	
	driver.navigate().refresh();
	Thread.sleep(4000);
	
	wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.invoicepayment));

	splitinvoice_pageobject.invoicepayment.click();
	testcase.log(Status.INFO, "Clicked the Invoice & Payment tab.");
	Thread.sleep(2000);
		
		
		
		// check alart message visible or not
		WebElement alertmessage = driver.findElement(By.xpath(
				"//*[normalize-space(text())='Enable the toggle to make any price-related changes even after invoicing and payment allocation.']"));

		if (alertmessage.isDisplayed()) {
			testcase.log(Status.PASS, "Alert message is displayed when expected.");
			System.out.println("Alert message is displayed: " + alertmessage.getText());
		} else {
			testcase.log(Status.FAIL, "Alert message is not displayed when expected.");
		}

		String paymenttypetable = splitinvoice_pageobject.paymenttypetable.getText();
		if (paymenttypetable.equals(selectedpaymenttype)) {

			testcase.log(Status.PASS, "Payment type in table matches selected payment type: " + paymenttypetable);
		} else {
			testcase.log(Status.FAIL, "Payment type in table does not match selected payment type. Table: "
					+ paymenttypetable + ", Selected: " + selectedpaymenttype);

		}

		String paymentamounttable = splitinvoice_pageobject.secondpaymentamounttable.getText();

		paymentamounttable = paymentamounttable.replaceAll("[^0-9.]", "");
		paymentamountmodify = paymentamountmodify.replaceAll("[^0-9.]", "");

		if (paymentamounttable.equals(paymentamountmodify)) {

			testcase.log(Status.PASS, "Payment amount in table matches entered payment amount: " + paymentamounttable);
		} else {
			testcase.log(Status.FAIL, "Payment amount in table does not match entered payment amount. Table: "
					+ paymentamounttable + ", Entered: " + paymentamountmodify);

		}

		String paymentdatetable = splitinvoice_pageobject.paymentdatetable.getText();

		if (paymentdatetable.equals(currentdate)) {
			testcase.log(Status.PASS, "Payment date in table matches current date: " + paymentdatetable);

		} else {
			testcase.log(Status.FAIL, "Payment date in table does not match current date. Table: " + paymentdatetable
					+ ", Current: " + currentdate);
		}

		splitinvoice_pageobject.paymenttypetable.click();

		Thread.sleep(2000);

		double currectoutstandingamount = totalpaymentamountint - paymentamountintnew;

		String afteraddedoutstanding = splitinvoice_pageobject.paymentoutstanding.getAttribute("value");
		String afteraddpayment = splitinvoice_pageobject.paymentamount.getAttribute("value");

		afteraddpayment = afteraddpayment.replaceAll("[^0-9.]", "");

//	int afteraddpaymentint = Integer.parseInt(afteraddpayment);
		double afteraddpaymentint = Double.parseDouble(afteraddpayment);

		if (afteraddpaymentint == paymentamountintnew) {
			testcase.log(Status.PASS, "Outstanding amount after payment is correct: " + afteraddpaymentint);

		} else {
			testcase.log(Status.FAIL, "Outstanding amount after payment is incorrect. Expected: " + paymentamountintnew
					+ ", Actual: " + afteraddpaymentint);

		}

		splitinvoice_pageobject.paymentamount.clear();

//	int paymentamountnew=currectoutstandingamount/2;
		double paymentamountnew = currectoutstandingamount / 2;
		paymentamountnew = Math.round(paymentamountnew * 100.0) / 100.0;
		String paymentamountnewstr = String.format("%.2f", paymentamountnew);
//		String paymentamountnewstr = String.valueOf(paymentamountnew);
		splitinvoice_pageobject.paymentamount.sendKeys(paymentamountnewstr);

		Thread.sleep(2000);

		splitinvoice_pageobject.saveeditpayment.click();

		captureToastAndScreenshot("Payment_Updated_Successfully_After_Edit");
		Thread.sleep(2000);
		double finaloutstandingamount = totalpaymentamountint - paymentamountnew;
		finaloutstandingamount = Math.round(finaloutstandingamount * 100.0) / 100.0;

//		System.out.println("Final Outstanding Amount: " + finaloutstandingamount);

		String paymentamountafteredit = splitinvoice_pageobject.secondpaymentamounttable.getText();
		paymentamountafteredit = paymentamountafteredit.replaceAll("[^0-9.]", "");

		if (paymentamountafteredit.equals(paymentamountnewstr)) {
			testcase.log(Status.PASS, "Payment amount after edit is correct: " + paymentamountafteredit);

		} else {
			testcase.log(Status.FAIL, "Payment amount after edit is incorrect. Expected: " + paymentamountnewstr
					+ ", Actual: " + paymentamountafteredit);

		}

		splitinvoice_pageobject.showmore.click();

		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.addpaymentinvoiceinfo));
		splitinvoice_pageobject.addpaymentinvoiceinfo.click();

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.paymentoutstanding));
		String finaloutstandingamountstr = String.format("%.2f", finaloutstandingamount);
//		String finaloutstandingamountstr = String.valueOf(finaloutstandingamount);
		String finaloutstandingamounttable = splitinvoice_pageobject.paymentoutstanding.getAttribute("value");
		if (finaloutstandingamounttable.equals(finaloutstandingamountstr)) {
			testcase.log(Status.PASS, "Final Outstanding amount is correct: " + finaloutstandingamounttable);

		} else {
			testcase.log(Status.FAIL, "Final Outstanding amount is incorrect. Expected: " + finaloutstandingamountstr
					+ ", Actual: " + finaloutstandingamounttable);

		}

		double addpaymnet2 = finaloutstandingamount / 2;
		addpaymnet2 = Math.round(addpaymnet2 * 100.0) / 100.0;
		String addpaymnet2str = String.format("%.2f", addpaymnet2);
//		String addpaymnet2str = String.valueOf(addpaymnet2);

		splitinvoice_pageobject.paymentamount.clear();
		splitinvoice_pageobject.paymentamount.sendKeys(addpaymnet2str);
		splitinvoice_pageobject.savepayment.click();

		captureToastAndScreenshot("Second_Payment_Added_Successfully_from_invoice_popup");
		Thread.sleep(2000);

		WebElement secontpayment = driver
				.findElement(By.xpath("(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[3])[3]"));
		String secontpaymentstr = secontpayment.getText();
		secontpaymentstr = secontpaymentstr.replaceAll("[^0-9.]", "");
		if (secontpaymentstr.equals(addpaymnet2str)) {
			testcase.log(Status.PASS, "Second Payment amount is correct: " + secontpaymentstr);

		} else {
			testcase.log(Status.FAIL, "Second Payment amount is incorrect. Expected: " + addpaymnet2str + ", Actual: "
					+ secontpaymentstr);

		}

		splitinvoice_pageobject.firstinvoicetablethreedot.click();

		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.invoicetableaddpayment));
		splitinvoice_pageobject.invoicetableaddpayment.click();
		testcase.log(Status.INFO, "Clicked on Add Payment button from 3 dot menu");

		Thread.sleep(2000);
		String outstandingamountnew = splitinvoice_pageobject.paymentoutstanding.getAttribute("value");
		outstandingamountnew = outstandingamountnew.replaceAll("[^0-9.]", "");

		double finalpayment = (finaloutstandingamount - addpaymnet2);
		finalpayment = Math.round(finalpayment * 100.0) / 100.0;
		
		String finalpaymentstr = String.format("%.2f", finalpayment);
//		String finalpaymentstr = String.valueOf(finalpayment);

		if (outstandingamountnew.equals(finalpaymentstr)) {
			testcase.log(Status.PASS, "Outstanding amount before final payment is correct: " + outstandingamountnew);

		} else {
			testcase.log(Status.FAIL, "Outstanding amount before final payment is incorrect. Expected: "
					+ finalpaymentstr + ", Actual: " + outstandingamountnew);

		}

		splitinvoice_pageobject.paymentamount.clear();

		String finaloutstandingamountstr2 = String.format("%.2f", finaloutstandingamount - addpaymnet2);
		
		System.out.println("Final Outstanding Amount to pay: " + finaloutstandingamountstr2);
		splitinvoice_pageobject.paymentamount.sendKeys(finaloutstandingamountstr2);
Thread.sleep(1000);
		splitinvoice_pageobject.savepayment.click();
		testcase.log(Status.INFO, "Final payment added to clear outstanding amount");
		Thread.sleep(1000);

		captureToastAndScreenshot("Payment_Added_Successfully_from_invoice_popup");

		Thread.sleep(2000);

		Thread.sleep(2000);

		String forthpayment = splitinvoice_pageobject.forthpaymentamounttable.getText();
		forthpayment = forthpayment.replaceAll("[^0-9.]", "");
		double forthpaymentdouble = Double.parseDouble(forthpayment);

		String thirdpayment = splitinvoice_pageobject.thirdpaymentamounttable.getText();
		thirdpayment = thirdpayment.replaceAll("[^0-9.]", "");
		double thirdpaymentdouble = Double.parseDouble(thirdpayment);

		String secondpayment = splitinvoice_pageobject.secondpaymentamounttable.getText();
		secondpayment = secondpayment.replaceAll("[^0-9.]", "");
		double secondpaymentdouble = Double.parseDouble(secondpayment);

		double totalpaidamount = forthpaymentdouble + thirdpaymentdouble + secondpaymentdouble;
		totalpaidamount = Math.round(totalpaidamount * 100.0) / 100.0;

		if (totalpaidamount == totalpaymentamountint) {
			testcase.log(Status.PASS, "Total paid amount matches invoice total amount: " + totalpaidamount);

		} else {
			testcase.log(Status.FAIL, "Total paid amount does not match invoice total amount. Paid: " + totalpaidamount
					+ ", Invoice Total: " + totalpaymentamountint);

		}

		splitinvoice_pageobject.pricedetails.click();

		Thread.sleep(2000);

		splitinvoice_pageobject.showmorepricedetails.click();
		Thread.sleep(2000);

//		JavascriptExecutor js = (JavascriptExecutor) driver;
		
	
		js.executeScript("arguments[0].scrollIntoView(true);", splitinvoice_pageobject.totalpaidbox);
		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.totalpaidbox));
		String totallypaid = splitinvoice_pageobject.totalpaidbox.getAttribute("value");
		totallypaid = totallypaid.replaceAll("[^0-9.]", "");
		double totallypaiddouble = Double.parseDouble(totallypaid);

		if (totallypaiddouble == totalpaidamount) {
			testcase.log(Status.PASS,
					"Total paid amount in price details matches invoice total amount: " + totallypaiddouble);

		} else {
			testcase.log(Status.FAIL, "Total paid amount in price details does not match invoice total amount. Paid: "
					+ totallypaiddouble + ", Invoice Total: " + totalpaidamount);

		}

		String finaloutstandingamountcheck = splitinvoice_pageobject.outstandingbox.getAttribute("value");

		if (finaloutstandingamountcheck.equals("0.00")) {
			testcase.log(Status.PASS, "Final Outstanding amount is zero as expected: " + finaloutstandingamountcheck);

		} else {
			testcase.log(Status.FAIL, "Final Outstanding amount is not zero. Actual: " + finaloutstandingamountcheck);

		}

		Thread.sleep(2000);

		splitinvoice_pageobject.invoicepayment.click();

		Thread.sleep(2000);
		splitinvoice_pageobject.finalinvoicetablethreedot.click();

		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.finalpaymentdelete));
		splitinvoice_pageobject.finalpaymentdelete.click();
		testcase.log(Status.INFO, "Clicked on Delete button for final payment to check outstanding amount increase");
		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.deletepaymentconfirm));
		splitinvoice_pageobject.deletepaymentconfirm.click();

		Thread.sleep(1000);

		captureToastAndScreenshot("Payment_Delete_Successfully");

		Thread.sleep(2000);
		testcase.log(Status.INFO, "Deleted final payment to check outstanding amount increase");

		splitinvoice_pageobject.pricedetails.click();

		Thread.sleep(2000);
		splitinvoice_pageobject.showmorepricedetails.click();

		Thread.sleep(2000);

		js.executeScript("arguments[0].scrollIntoView(true);", splitinvoice_pageobject.outstandingbox);
		String outstandingafterdelete = splitinvoice_pageobject.outstandingbox.getAttribute("value");
		outstandingafterdelete = outstandingafterdelete.replaceAll("[^0-9.]", "");
		double outstandingafterdeletedouble = Double.parseDouble(outstandingafterdelete);
		if (outstandingafterdeletedouble == addpaymnet2) {
			testcase.log(Status.PASS,
					"Outstanding amount after deleting final payment is correct: " + outstandingafterdelete);

		} else {
			testcase.log(Status.WARNING, "Outstanding amount after deleting final payment is incorrect. Expected: "
					+ addpaymnet2 + ", Actual: " + outstandingafterdelete);

		}

		String screenshotPath = captureScreenshot(driver, "After Payment Outstanding Amount");
		testcase.pass("After Payment Outstanding Amount",
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

		splitinvoice_pageobject.invoicepayment.click();

		Thread.sleep(2000);

		splitinvoice_pageobject.firstinvoicetablethreedot.click();

		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.invoicedelete));
		splitinvoice_pageobject.invoicedelete.click();

		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.deleteinvoiceconfirm));
		splitinvoice_pageobject.deleteinvoiceconfirm.click();

		testcase.log(Status.INFO, "Deleted the created invoice to reset state");

		captureToastAndScreenshot("Invoice_Deleted_Successfully");
		Thread.sleep(2000);

		String invoicenumberfinal = splitinvoice_pageobject.invoicenobox.getAttribute("value");

		if (invoicenumberfinal.equals(null) || invoicenumberfinal.isEmpty()) {
			testcase.log(Status.PASS,
					"Invoice number after deletion matches initial invoice number: " + invoicenumberfinal);

		} else {
			testcase.log(Status.FAIL, "Invoice number after deletion does not match initial invoice number. Initial: "
					+ invoicenopre + ", After Deletion: " + invoicenumberfinal);

		}

		splitinvoice_pageobject.wholejobssave.click();

		testcase.log(Status.INFO, "Saved the job after invoice deletion to reset state");

		Thread.sleep(3000);

	}

	public static void splitInvoiceCreation() throws InterruptedException {

		testcase = extents.createTest("Create Split Invoice");

		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.invoicepayment));

		splitinvoice_pageobject.invoicepayment.click();
		testcase.log(Status.INFO, "Clicked on Invoice & Payment tab again to create the split invoice next");
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.invioceplus));
		splitinvoice_pageobject.invioceplus.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Navigated to Split Invoice creation for next test case");
		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.splitinvoicebutton));
		splitinvoice_pageobject.splitinvoicebutton.click();
		testcase.log(Status.INFO, "Selected Split Invoice option for next test case");

		splitinvoice_pageobject.totalradiobutton.click();

		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.selectinvoicetype));
		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.selectinvoicetype));
		Select selectsplit = new Select(splitinvoice_pageobject.selectinvoicetype);
		selectsplit.selectByVisibleText("Fixed");

		testcase.log(Status.INFO, "Selected Fixed invoice type for next test case");

		String grossamount = splitinvoice_pageobject.totalinvoiceamountsplit.getText();
		grossamount = grossamount.replaceAll("[^0-9.]", "");
		System.out.println("Available Gross Amount: " + grossamount);
		testcase.log(Status.INFO, "Available Gross Amount for next split invoice: " + grossamount);
		double grossamountdouble = Double.parseDouble(grossamount);
		double splitinvoiceamount = grossamountdouble / 2;
		splitinvoiceamount = Math.round(splitinvoiceamount * 100.0) / 100.0;
		
		String splitinvoiceamountstr = String.format("%.2f", splitinvoiceamount);
//		String splitinvoiceamountstr = String.valueOf(splitinvoiceamount);
		splitinvoice_pageobject.enterinvoicetypeamount.sendKeys(splitinvoiceamountstr);
		testcase.log(Status.INFO, "Entered Split Invoice amount for next test case: " + splitinvoiceamountstr);

		Thread.sleep(2000);

		try {
			splitinvoice_pageobject.allocatedamount.click();
			Thread.sleep(2000);
		} catch (Exception e) {
			// TODO: handle exception
		}

		splitinvoice_pageobject.createinvoice.click();
		testcase.log(Status.INFO, "Created first split invoice for next test case");

		captureToastAndScreenshot("1st_Split_Invoice_Created_Successfully");

		Thread.sleep(2000);

		String invoicenumberafterfirstsplit = splitinvoice_pageobject.invoicenobox.getAttribute("value");
//		System.out.println("First Split Invoice Number: " + invoicenumberafterfirstsplit);
		testcase.log(Status.INFO, "First Split Invoice Number for next test case: " + invoicenumberafterfirstsplit);

		// check invoice not equal null or empty
		if (invoicenumberafterfirstsplit == null || invoicenumberafterfirstsplit.isEmpty()) {
			System.out.println("First Split Invoice number is null or empty");
			testcase.log(Status.FAIL, "First Split Invoice number is null or empty for next test case");
		} else {
			System.out.println("First Split Invoice number exists - INVOICE");
			testcase.log(Status.PASS, "First Split Invoice number exists - INVOICE for next test case");
		}

		Thread.sleep(2000);

		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.invoicepayment));
		splitinvoice_pageobject.invoicepayment.click();
		testcase.log(Status.INFO, "Clicked on Invoice & Payment tabto create split invoice next");
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.invioceplus));
		splitinvoice_pageobject.invioceplus.click();
		Thread.sleep(2000);

		testcase.log(Status.INFO, "Navigated to Split Invoice creation for next test case");

		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.splitinvoicebutton));

		String balanceamount = splitinvoice_pageobject.totalinvoiceamountsplit.getText();
		balanceamount = balanceamount.replaceAll("[^0-9.]", "");
//		System.out.println("Balance Amount for second split invoice: " + balanceamount);
		testcase.log(Status.INFO, "Balance Amount for second split invoice: " + balanceamount);

		splitinvoice_pageobject.enterinvoicetypeamount.sendKeys(balanceamount);
		testcase.log(Status.INFO, "Entered Split Invoice amount for second split invoice: " + balanceamount);

		Thread.sleep(2000);

		try {
			splitinvoice_pageobject.allocatedamount.click();
			Thread.sleep(2000);
		} catch (Exception e) {
			// TODO: handle exception
		}

		splitinvoice_pageobject.createinvoice.click();
		testcase.log(Status.INFO, "Created the second split invoice for the next test case");

		captureToastAndScreenshot("2nd_Split_Invoice_Created_Successfully");

		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(splitinvoice_pageobject.invoicepayment));

		String invoicenumberaftersecondsplit = splitinvoice_pageobject.invoicenobox.getAttribute("value");
//		System.out.println("Second Split Invoice Number: " + invoicenumberaftersecondsplit);
		testcase.log(Status.INFO,
				"The second split invoice number for the next test case is :" + invoicenumberaftersecondsplit);

		// check invoice not equal to firts split invoice
		if (invoicenumberaftersecondsplit.equals(invoicenumberafterfirstsplit)) {
			System.out.println("Second Split Invoice number matches First Split Invoice number");
			testcase.log(Status.FAIL,
					"The second split invoice number is different from the first split invoice number");
		} else {
			System.out.println("Second Split Invoice number is different from First Split Invoice number - INVOICE");
			testcase.log(Status.PASS,
					"Second Split Invoice number is different from First Split Invoice number - INVOICE for next test case"
							+ invoicenumberaftersecondsplit);
		}

		String[] parts = invoicenumberaftersecondsplit.split("\\|");
		String first = parts[0].trim();
		String second = parts[1].trim();

		int num1 = Integer.parseInt(first.replaceAll("\\D+", ""));
		int num2 = Integer.parseInt(second.replaceAll("\\D+", ""));

		int last2First = num1 % 100;
		int last2Second = num2 % 100;

		if (last2Second > last2First) {
//            System.out.println("Second > First (by last 2 digits)");
			testcase.log(Status.PASS, "The second split invoice number is greater than the first invoice number"
					+ "First invoice: " + first + ", Second invoice: " + second + " ");
		} else {
//            System.out.println("Second <= First (by last 2 digits)");
			testcase.log(Status.FAIL, "Second Split Invoice number is not greater than First Split Invoice number"
					+ "First invoice: " + first + ", Second invoice: " + second + " ");
		}

		splitinvoice_pageobject.invoicepayment.click();

		testcase.log(Status.INFO, "Clicked the Invoice & Payment tab to add payments to split invoices");

		Thread.sleep(2000);
		// Payment for second split invoice

		WebElement secondinvoicepaymentrow = driver
				.findElement(By.xpath("//*[@class='NewinvoiceTable']//p[normalize-space(text())='" + second + "']"));

		secondinvoicepaymentrow.click();
		testcase.log(Status.INFO, "Selected the second split invoice row to add a payment");

		wait.until(ExpectedConditions.visibilityOf(splitinvoice_pageobject.addpaymentinvoiceinfosplit));
		splitinvoice_pageobject.addpaymentinvoiceinfosplit.click();

		testcase.log(Status.INFO, "Clicked the Add Payment button for the second split invoice");
		Thread.sleep(2000);

		splitinvoice_pageobject.savepayment.click();

		testcase.log(Status.INFO, "Saved the payment with default values for the second split invoice.");

		captureToastAndScreenshot("Payment_Added_Successfully_for_Second_Split_Invoice");

		Thread.sleep(2000);

		try {
			splitinvoice_pageobject.invoicepaymentpopupclose.click();
		} catch (Exception e) {
			System.out.println("Invoice & Payment popup already closed.");
		}

	}

}
