package Setting_Modules;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

import Add_invoice.Add_full_invoice_test;
import Appointment_Module.TestListener;

public class OrderFromMethods extends TestListener {

	static Actions ac = new Actions(driver);

	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static WebDriverWait wait;

	static String valueee;
	
// 	static String jobpageurl;
	
	static String QaValue="Quatationn";
	
	static String QaValue1="Invoicee";
	
	static String QaValue3="OrderConfirmationn";
	
	 static String currentTime;

	private static void ensureWait() {
		if (wait == null) {
			wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(20));
		}
	}

	private static void clickWhenClickable(WebElement element, String log) throws InterruptedException {
		ensureWait();

		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		testcase.log(Status.INFO, log);
	}

	private static void waitVisible(WebElement element) {
		ensureWait();
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	private static void waitForNewWindowAndSwitch(String urlSubstring) {
		ensureWait();
		wait.until(d -> d.getWindowHandles().size() > 1);
		Set<String> handles = driver.getWindowHandles();
		for (String h : handles) {
			driver.switchTo().window(h);
			if (driver.getCurrentUrl().contains(urlSubstring)) break;
		}
	}

	public static void Send_Quotation() throws InterruptedException, AWTException, IOException {
		PageFactory.initElements(driver, Order_From_Page_Object.class);
		testcase = extents.createTest("Send Quotation").assignCategory("Job Form Module");
		
		ensureWait();
		wait.until(d -> Order_From_Page_Object.click_Select_Report.isDisplayed());
		ac.moveToElement(Order_From_Page_Object.click_Select_Report).build().perform();
		testcase.log(Status.INFO, "Enter Select Report DropDown");
 		String jobpageurl = driver.getWindowHandle();
		 try {
			 
		ac.moveToElement(Order_From_Page_Object.quotation).click().build().perform();
		testcase.log(Status.INFO, "Enter the  Quotation");
		 }catch (Exception e) {
			 js.executeScript("arguments[0].click();", Order_From_Page_Object.quotation);
			 testcase.log(Status.INFO, "Enter the  Quotation");
		}
//		Set_The_value(QaValue, "Quotation");
		wait.until(d -> driver.getWindowHandles().size() > 1);
	 	
		
		String targetUrl = "reportName=Quotation";
		Set<String> allWindowsquo = driver.getWindowHandles();
		List<String> windowListQa = new ArrayList<>(allWindowsquo);
		for (String windowqa : windowListQa) {
			driver.switchTo().window(windowqa); // Switch to current window
			String currentUrl = driver.getCurrentUrl(); // Get current URL

			if (currentUrl.contains(targetUrl)) {
				testcase.log(Status.INFO, "Switched to window with URL: " + currentUrl);
				System.out.println("Switched to window with URL: " + currentUrl);
				break;
			}
		}
		
		 try {
				Email_Sent_temp();
			} catch (ElementNotInteractableException e) {
				
				
				driver.switchTo().window(jobpageurl);
				ensureWait();
		
				add_mail_address();
				Thread.sleep(2000);
				Set<String> allWindowsquo2 = driver.getWindowHandles();
				List<String> windowListQa2 = new ArrayList<>(allWindowsquo2);
				for (String windowqa2 : windowListQa2) {
					driver.switchTo().window(windowqa2);
				}
				
				driver.navigate().refresh();
				ensureWait();
				Thread.sleep(4000);
				
				Email_Sent_temp();
				
				
			}

	}
	public static void add_mail_address() throws InterruptedException, AWTException, IOException {
		
		
		
		PageFactory.initElements(driver, Order_From_Page_Object.class);
        ac.moveToElement(Order_From_Page_Object.settings).click().build().perform();
        testcase.log(Status.INFO, "Enter The Settings Module");
        ensureWait();
        Thread.sleep(2000);
        
		String targetUrl = "Settings";
		Set<String> allWindowsquo = driver.getWindowHandles();
		List<String> windowListQa = new ArrayList<>(allWindowsquo);
		for (String windowqa : windowListQa) {
			driver.switchTo().window(windowqa); // Switch to current window
			String currentUrl = driver.getCurrentUrl(); // Get current URL

			if (currentUrl.contains(targetUrl)) {
				testcase.log(Status.INFO, "Switched to window with URL: " + currentUrl);
				System.out.println("Switched to window with URL: " + currentUrl);
				break;
			}
        
		}
        
        
     Order_From_Page_Object.Emailtag.click();
     
        testcase.log(Status.INFO, "Enter The Email Tag Section");
        ensureWait();
        clickWhenClickable(Order_From_Page_Object.addemailbtn, "Enter The Add Email Tag Button");
        ensureWait();
        clickWhenClickable(Order_From_Page_Object.selectuser, "Enter The Select User Dropdown");
        ensureWait();
      WebElement selectuser=  driver.findElement(By.xpath("(//*[contains(@class, 'custom-panel')]//mat-option)[2]"));
          selectuser.click();
        testcase.log(Status.INFO, "Select The User from Dropdown");
        
        Thread.sleep(2000);
      ac.moveToElement(Order_From_Page_Object.selectuser).click().build().perform();
        
        ensureWait();
        Order_From_Page_Object.emialaddress.sendKeys("santhoshmanokaran@blindmatrix.com");
        testcase.log(Status.INFO, "Enter The Email Address");
        
        Order_From_Page_Object.displayname.sendKeys("Testing");
        
        testcase.log(Status.INFO, "Enter The Display Name");
        ensureWait();
        Order_From_Page_Object.Frommail.click();
        testcase.log(Status.INFO, "Enter The From Mail Checkbox");
        ensureWait();
        
        clickWhenClickable(Order_From_Page_Object.nextbtn, "Enter The Next Button");
        ensureWait();
        clickWhenClickable(Order_From_Page_Object.verfycancelbtn, "Enter The Verify Cancel Button");
        ensureWait();
        
        driver.close();
        Thread.sleep(2000);
        
	}
	
	
	
		public static void Send_Order_Confirmation() throws InterruptedException, AWTException, IOException {
			testcase = extents.createTest("Send order Confirmation").assignCategory("Job Form Module");
			PageFactory.initElements(driver, Order_From_Page_Object.class);
			
			ac.moveToElement(Order_From_Page_Object.click_Select_Report).build().perform();
			//  jobpageurl = driver.getCurrentUrl();
			 try {
			ac.moveToElement(Order_From_Page_Object.order_Confirmation).click().build().perform();
			 }catch (Exception e) {
				 js.executeScript("arguments[0].click();", Order_From_Page_Object.order_Confirmation);
			}
		
//			 Set_The_value(QaValue3, "Order Confirmation");
			ensureWait();
          Thread.sleep(4000);		 	
			String targetUrlcon = "reportName=Order%20Confirmation";
			Set<String> allWindowscon = driver.getWindowHandles();
			List<String> windowListcon = new ArrayList<>(allWindowscon);
			
			for (String windowconfirmation : windowListcon) {
				driver.switchTo().window(windowconfirmation); // Switch to current window
				String currentUrl = driver.getCurrentUrl(); // Get current URL
				if (currentUrl.contains(targetUrlcon)) {
					System.out.println("Switched to window with URL: " + currentUrl);
					break;
				}
			}
			Thread.sleep(4000);
			Email_Sent_temp();


		}
			

	
	
static String formattedTimesendemail;
	
	public static void Email_Sent_temp() throws InterruptedException, AWTException, IOException {
		PageFactory.initElements(driver, Order_From_Page_Object.class);
		
		System.out.println(driver.getCurrentUrl());
		ensureWait();
		Thread.sleep(2000);
		clickWhenClickable(Order_From_Page_Object.send_Email, "Enter the Send  Email DropDown");

	   
		clickWhenClickable(Order_From_Page_Object.pDF_formamt, "Enter the Quotation  Email PDF Format");
		
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
		waitVisible(Customized_Modules_Objects.emailfrom);
		 testcase.log(Status.INFO, "Enter the  Email Options Page");
		Customized_Modules_Objects.emailfrom.click();
		
		List<WebElement> allemail = driver.findElements(By.xpath("//*[contains(@class, 'custom-panel')]//mat-option"));
		allemail.get(allemail.size() - 1).click();
		 testcase.log(Status.INFO, "Select from mail id");
		 
		 
		
		 
		 

		clickWhenClickable(Customized_Modules_Objects.To_address, "Enter The To Email Adress");
		ensureWait();
		wait.until(d -> true); // placeholder pacing if needed
		try {
			WebElement cancel = driver
					.findElement(By.xpath("//*[@role='img' and @data-mat-icon-type='font'  and text()='cancel']  "));
			if (cancel.isDisplayed()) {
			// 	cancel.click();
				
		List <WebElement> emailid= driver.findElements(By.xpath("//*[@class='mat-chip-list-wrapper']//*[@class='mat-chip-ripple']"));
			for(WebElement Eachemailid:emailid) {
				ensureWait();
			String Valueemailid= Eachemailid.getText();
			System.out.println("EMAIL ID :::: "+Valueemailid);
		}
		
		Template();
		
				
			}
		} catch (Exception e) {
			System.out.println("Exceptionnnnn"+e.getMessage());
			To_Email();
			Template();
	} 
	 	String targetUrljob = "job/edit";
		Set<String> allWindowsjob = driver.getWindowHandles();
		List<String> windowList1 = new ArrayList<>(allWindowsjob);
		for (String windowj : windowList1) {
			driver.switchTo().window(windowj); // Switch to current window
			String currentUrl = driver.getCurrentUrl(); // Get current UR
			if (currentUrl.contains(targetUrljob)) {
				System.out.println("Switched to window with URL: " + currentUrl);
				break;
			}
		}

		
		js.executeScript("arguments[0].click();", Customized_Modules_Objects.Showmorebtn);

		
		testcase.log(Status.INFO, "Enter The Showmore button");
		clickWhenClickable(Customized_Modules_Objects.emailTab, "Enter The Email Section");
		ensureWait();
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//*[@class='iqContent']"), 0));
		List<WebElement> eamilsss = driver.findElements(By.xpath("//*[@class='iqContent']"));
		clickWhenClickable(eamilsss.get(0), "Open first email");
		ensureWait();
		List<WebElement> get_time_list = driver.findElements(By.xpath("//*[@class='email_profile']//div"));

		for (WebElement eachText : get_time_list) {
			String rawText = eachText.getText();
			Pattern pattern = Pattern.compile("\\b\\w{3}, \\w{3} \\d{1,2}, \\d{2}:\\d{2}");
			Matcher matcher = pattern.matcher(rawText);
			if (matcher.find()) {
				String extractedTime = matcher.group();
				System.out.println("Extracted Time: " + extractedTime);

				if (currentTime.trim().equalsIgnoreCase(extractedTime.trim())) {
					System.out.println(" Time Was Matched");

					testcase.log(Status.INFO, currentTime + " Time Was Matched " + extractedTime);
				} else {
					System.out.println(" Time Was Not Matched");
				}
			} else {
				
			}
		}
		Customized_Modules_Objects.Email_tab_close.click();
		testcase.log(Status.INFO, "Enter The Email Tab Close");
	
		

	}
	
	
	public static void Template() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
		ensureWait();
		Thread.sleep(3000);
		Customized_Modules_Objects.template.click();
		Thread.sleep(3000);
		 testcase.log(Status.INFO, "Click The Template Dropdown");
		 
		 WebElement selecttemplete=  driver.findElement(By.xpath("(//*[contains(@class, 'custom-panel')]//mat-option)[3]"));
		 selecttemplete.click();
		 
	
//
//		File ff = new File("src\\main\\resources\\Price_calcualtion\\Job_Page_Details.properties");
//		FileInputStream fiss = new FileInputStream(ff);
//		Properties prop2 = new Properties();
//		prop2.load(fiss);
//		
//		List<WebElement> template = driver.findElements(By.xpath("//*[@class='custom_selected']"));
//		ArrayList< String > newValue=new ArrayList<String>();
//		for(WebElement single:template) {
//			Thread.sleep(3000);
//			String tempaltes=single.getText();
//			newValue.add(tempaltes);
//			String value  =prop2.getProperty(QaValue);
//			String value1  =prop2.getProperty(QaValue1);
//			String value3  =prop2.getProperty(QaValue3);
//			if (tempaltes.trim().equalsIgnoreCase(value)) { 
//			driver.findElement(By.xpath("//*[text()=' Quotation ']")).click();	
//			testcase.log(Status.INFO, "Click on the Template dropdown and select Quotation");
//				break;
//			}else if  (tempaltes.trim().equalsIgnoreCase(value1)) {
//					driver.findElement(By.xpath("//*[text()=' Invoice ']")).click();	
//					testcase.log(Status.INFO, "Click on the Template dropdown and select Invoice");
//                    break;
//				}else if  (tempaltes.trim().equalsIgnoreCase(value3)) {
//						 driver.findElement(By.xpath("//*[text()=' Order Confirmation ']")).click();
//							testcase.log(Status.INFO, "Click on the Template dropdown and select Order Confirmation");
//						 break; 
//					 }
//					
//		}
//		
//		System.out.println("newValue"+newValue);
		 
		 
		 
		 
		 
		
		ensureWait();
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("E, MMM dd, HH:mm", Locale.ENGLISH);
		  currentTime = now.format(formatter);
		System.out.println("Current time: " + currentTime);
		testcase.log(Status.INFO, "Enter The Start the Time");
		ensureWait();

		try {
			Customized_Modules_Objects.sendemail_id.click();
			testcase.log(Status.INFO, "Click The Send Email id Button ");

		} catch (Exception e) {
			Thread.sleep(5000);
			js.executeScript("arguments[0].click();", Customized_Modules_Objects.sentbtn);
			testcase.log(Status.INFO, "Click The Send Email id Button ");

		}
		Thread.sleep(3000);
		WebElement tomail = driver.findElement(By.xpath("//*[@aria-label='To Address']/div/mat-chip/div"));
		String valueee = tomail.getText();
		
		testcase.log(Status.PASS, "Successfully clicked Send Email Email : " + valueee);
		ensureWait();
	

//		FileOutputStream outputStream2 = new FileOutputStream(ff);
//		prop2.store(outputStream2, prop2.getProperty(""));
//		outputStream2.close();
//		removeKeysFromProperties();
	}
	
	
	
	
	public static void Set_The_value(String key1, String value) throws IOException {
	    File fff = new File("src\\main\\resources\\Price_calcualtion\\Job_Page_Details.properties");

	    FileInputStream fisss = new FileInputStream(fff);
	    Properties prop3 = new Properties();
	    prop3.load(fisss);
	    fisss.close();
	    prop3.setProperty(key1, value); // Set key = value
	//     prop3.setProperty("Invoicee", value); // Optionally set another key with same value
	    FileOutputStream fos = new FileOutputStream(fff);
	    prop3.store(fos, "Updated " + key1 + " Values");
	    fos.close();

	    System.out.println("Properties updated successfully for key: " + key1);
	}
	
	

	
//	 public static void removeKeysFromProperties() throws IOException {
//		 
//		  File file = new File("src/main/resources/Price_calcualtion/Job_Page_Details.properties");
//
//	        Properties props = new Properties(); // empty properties
//	        FileOutputStream fos = new FileOutputStream(file);
//
//	        // This will clear the file
//	        props.store(fos, "Cleared all properties");
//
//	        fos.close();
//	        System.out.println("Properties file cleared successfully.");
//	        
//	    }
	
	
	
	public static void To_Email() throws InterruptedException, AWTException {
		valueee = "venkatachalam.b@blindmatrix.com";
		ensureWait();
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
		wait.until(ExpectedConditions.visibilityOf(Customized_Modules_Objects.To_address));
		// If a chip already exists, skip entering again
		List<WebElement> existingChips = driver.findElements(By.xpath("//*[@class='mat-chip-list-wrapper']//*[@class='mat-chip-ripple']"));
		if (existingChips != null && !existingChips.isEmpty()) {
			testcase.log(Status.INFO, "To email already present: " + existingChips.get(0).getText());
			return;
		}
      
		// Focus the field
		Customized_Modules_Objects.To_address.click();
		// Read current value (handles DOM/property differences)
		String current = Customized_Modules_Objects.To_address.getDomProperty("value");
		if (current == null) current = Customized_Modules_Objects.To_address.getAttribute("value");
		current = current == null ? "" : current.trim();

		if (current.isEmpty()) {
			// Type the email and press Enter to create the chip
			Customized_Modules_Objects.To_address.sendKeys(valueee);
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			testcase.log(Status.INFO, "Entered To email: " + valueee);
		} else {
			// If non-empty but no chip, force set via JS and Enter
			js.executeScript("arguments[0].value='" + valueee + "';", Customized_Modules_Objects.To_address);
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			testcase.log(Status.INFO, "Replaced To email with: " + valueee);
		}

		// Verify a chip is created; fallback one more time if needed
		Thread.sleep(5000);
	// 	wait.until(d -> driver.findElements(By.xpath("//*[@class='mat-chip-list-wrapper']//*[@class='mat-chip-ripple']")).size() >0);
	List<WebElement> chipsAfter = driver.findElements(By.xpath("//*[@class='mat-chip-list-wrapper']//*[@class='mat-chip-ripple']"));
		if (chipsAfter.isEmpty()) {
			Customized_Modules_Objects.To_address.sendKeys(valueee);
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
		
	}

	
	
	public static void Send_invoice() throws InterruptedException, AWTException, IOException {
		testcase = extents.createTest("Send Invoice").assignCategory("Job Form Module");
		PageFactory.initElements(driver, Order_From_Page_Object.class);
		
		try {
		ac.moveToElement(Order_From_Page_Object.click_Select_Report).build().perform();
		ac.moveToElement(Order_From_Page_Object.invoicee).click().build().perform();
		}catch (Exception e) {
			js.executeScript("arguments[0].click();", Order_From_Page_Object.click_Select_Report);
			js.executeScript("arguments[0].click();", Order_From_Page_Object.invoicee);

		}
		ensureWait();
		wait.until(d -> d.getWindowHandles().size() > 1);
		System.out.println("========="+driver.getCurrentUrl());
		
//		   Set_The_value(QaValue1, "Invoice");
		   
	
		   Thread.sleep(2000);
		String targetUrlinvoice = "reportName=Invoice";
		Set<String> allWindows = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(allWindows);
		for (String window : windowList) {
			driver.switchTo().window(window); // Switch to current window
			String currentUrl = driver.getCurrentUrl(); // Get current URL
			if (currentUrl.contains(targetUrlinvoice)) {
				testcase.log(Status.INFO, "Switched to window with URL: " + currentUrl);
				System.out.println("Switched to window with URL: " + currentUrl);
				break;
			}
		}
		
		Email_Sent_temp();
//		Note_Filed_Checked();


	}

}
