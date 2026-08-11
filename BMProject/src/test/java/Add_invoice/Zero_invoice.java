package Add_invoice;

import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import Add_customer_scenario.Add_Customer_pageobject;
import Job_form.Add_job_pageobject;
import Job_form.Job_page_pageobject;

public class Zero_invoice extends Add_full_invoice_test {
	
	public static void zero_invoice_creation() throws InterruptedException {

		
		PageFactory.initElements(driver, Invoice_pageobject.class);
		testcase = extents.createTest("Add new Job from Global Three dot and Zero invoice creation");
		
		Invoice_pageobject.contact_Info.click();
		Thread.sleep(2000);
		
		testcase.pass("Contact info page is opened");
		testcase.info("Contact info page is opened and all the details are captured");
		String fristname = Invoice_pageobject.first_Name.getText();
		String lastname = Invoice_pageobject.last_Name.getText();
		String companyname = Invoice_pageobject.company_Name.getText();
		String zipcode = Invoice_pageobject.zipcode.getText();
		String address2 = Invoice_pageobject.Address2.getText();
		String address1 = Invoice_pageobject.Address1.getText();
		Select select= new Select(Invoice_pageobject.account_type);
		String accounttype = select.getFirstSelectedOption().getText();
		
		String currentwindow = driver.getWindowHandle();
		Invoice_pageobject.contact_Info.click();
		Thread.sleep(2000);
		Invoice_pageobject.globalthreedot.click();
		Thread.sleep(1000);
		testcase.info("Clicked on global three dot button and create new job option is selected");
		Invoice_pageobject.createnew_btn.click();
		Thread.sleep(1000);
		testcase.info("Clicked on create new button and add new job option is selected");
		Invoice_pageobject.add_newjob.click();
		Thread.sleep(2000);
		testcase.info("Clicked on add new job button and redirected to create job page");
		Set<String> allwindows = driver.getWindowHandles();
		for (String newwindow : allwindows) { 
			if (!newwindow.equals(currentwindow)) {
				driver.switchTo().window(newwindow);
			}
		}
		testcase.pass("Switched to new window which is create job page");
		Thread.sleep(2000);
		
		wait.until(ExpectedConditions.visibilityOf(Invoice_pageobject.create_Job_Text));
		
		String firstname2= Invoice_pageobject.first_Name.getText();
		String lastname2 = Invoice_pageobject.last_Name.getText();
		String companyname2 = Invoice_pageobject.company_Name.getText();
		String zipcode2 = Invoice_pageobject.zipcode.getText();
		String address22 = Invoice_pageobject.Address2.getText();
		String address12 = Invoice_pageobject.Address1.getText();
		Select select2= new Select(Invoice_pageobject.account_type);
		String accounttype2 = select2.getFirstSelectedOption().getText();
			
		if (fristname.equals(firstname2) && lastname.equals(lastname2) && companyname.equals(companyname2)
				&& zipcode.equals(zipcode2) && address2.equals(address22) && address1.equals(address12)
				&& accounttype.equals(accounttype2)) {
			testcase.pass("All the details are same in create job form");
			System.out.println("All the details are same in create job form");
		
		} else {
			testcase.fail("All the details are not same in create job form");
			System.err.println("All the details are not same in create job form");
		}

		Invoice_pageobject.showmorebtn.click();

Thread.sleep(2000);


Invoice_pageobject.deliverycostbox.click();
Invoice_pageobject.deliverycostbox.sendKeys(Keys.CONTROL + "a");
Invoice_pageobject.deliverycostbox.sendKeys(Keys.DELETE);
Thread.sleep(2000);
Invoice_pageobject.deliverycostbox.sendKeys("0");

Thread.sleep(2000);
Invoice_pageobject.deliverycostbox.click();
Invoice_pageobject.Listnetprice.click();
Thread.sleep(2000);
testcase.info("Entered zero value in delivery cost and clicked on list net price field to update the list price");
 String Listprice = Invoice_pageobject.Listnetprice.getAttribute("value");
		
		if(Listprice.equals("0.00")) {
            testcase.pass("List price is showing zero");
            System.out.println("List price is showing zero");
            }else {
            	testcase.fail("List price is not showing zero");
            	System.err.println("List price is not showing zero"+Listprice);
            }
	
		
		
		Invoice_pageobject.save_btn.click();
		
		testcase.info("Clicked on save button to save the job details and redirected to invoice page");
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Invoice_pageobject.jobstatus));
		wait.until(ExpectedConditions.elementToBeClickable(Invoice_pageobject.invoicepayment));

		
		Invoice_pageobject.invoicepayment.click();
		Thread.sleep(2000);
		
		
//		
//		if (Invoice_pageobject.plusinvoice.isEnabled()) {
//			testcase.fail("Invoice plus button is enabled");
//		} else {
//			testcase.pass("Invoice plus button is disabled");
//		}
//		
		
		
		
		Select select3 = new Select(Invoice_pageobject.jobstatus);
		select3.selectByVisibleText("Invoiced");
		
Invoice_pageobject.save_btn.click();
		
		
		Thread.sleep(3000);
		
		Invoice_pageobject.invoicepayment.click();
		
		Thread.sleep(2000);
		if (Invoice_pageobject.plusinvoice.isEnabled()) {
			testcase.pass("Invoice plus button is enabled");
			System.out.println("Invoice plus button is enabled");
		} else {
			testcase.fail("Invoice plus button is disabled");
			System.err.println("Invoice plus button is disabled");
		}
		
		Invoice_pageobject.plusinvoice.click();
		
		Thread.sleep(2000);
		
		Invoice_pageobject.createinvoice.click();
		Thread.sleep(2000);
	String invoicenumber=	Invoice_pageobject.invoicenobox.getAttribute("value");
		
		if(Invoice_pageobject.invoicenobox.getAttribute("value").isEmpty()) {
            testcase.fail("Invoice number is not generated");
            System.err.println("Invoice number is not generated");}
		else {
			testcase.pass("Invoice number is generated"+invoicenumber);
			System.out.println("Invoice number is generated" + invoicenumber);
		}
		
		driver.close();
		
		driver.switchTo().window(currentwindow);
	
		
	
	}
	

}
