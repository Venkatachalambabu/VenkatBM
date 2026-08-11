package Setting_Modules;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDateTime;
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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;

import Appointment_Module.New_Appointment_Page_Object;
import Appointment_Module.TestListener;

public class EmailChecking extends TestListener {
	static Actions action = new Actions(driver);
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static ArrayList<String> Values = new ArrayList<String>();
	public static void email_senter() throws InterruptedException, IOException {
		testcase = extents.createTest("Email_setting");
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
		testcase = extents.createTest("Email Checking Modules");
		Customized_Modules_Objects.Setting_icon.click();
		testcase.log(Status.INFO, "Enter the Setting icon clicked ");
		String targetUrl = "settings";
		Set<String> allWindows = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(allWindows);
		for (String window : windowList) {
			driver.switchTo().window(window);
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains(targetUrl)) {
				System.out.println("Switched to window with URL: " + currentUrl);
				testcase.log(Status.INFO, "Switched to window with URL:" + currentUrl);
				break;
			}
		}
		testcase.log(Status.INFO, "Successfuly Switch to windows Setting Page");
		Customized_Modules_Objects.emailcontent.click();
		testcase.log(Status.INFO, "Enter the Setting Emails");
		Thread.sleep(4000);
		List<WebElement> emails = driver.findElements(By.xpath("//*[@col-id='email' and @role='gridcell']//span//a"));
		if (emails.get(0).isDisplayed()) {

		} else {

			Customized_Modules_Objects.userviewecontent.click();
		}

		String Email_ID;

		for (WebElement eachemail : emails) {
			Email_ID = eachemail.getText();
			Values.add(Email_ID);
			System.out.println(Email_ID);

		}
		System.out.println(Values);
		testcase.log(Status.INFO, "Get the Email ID: "+Values);
		testcase.log(Status.INFO, " Started AllJob Page ");
		PageFactory.initElements(driver, New_Appointment_Page_Object.class);
		File ff = new File("src/main/resources/AppointmentPage.properties");
		FileInputStream fiss = new FileInputStream(ff);
		Properties prop2 = new Properties();
		prop2.load(fiss);
		Thread.sleep(4000);
		New_Appointment_Page_Object.Alljobs.click();
		testcase.log(Status.INFO, "Started the AllJob Section");
		testcase.log(Status.PASS, "successfully clicked All jobs ");
		Thread.sleep(8000);
		New_Appointment_Page_Object.alljobs_Default_view.click();
		js.executeScript("arguments[0].click();", New_Appointment_Page_Object.searchbox);
		String fnameVerify = prop2.getProperty("firstname").replaceAll("[^0-9]", "");
		int fnameVerifyInt = Integer.parseInt(fnameVerify);
		fnameVerifyInt--;
		String fnameVerifystr = prop2.getProperty("firstname").replaceAll("[0-9]", "")
				+ String.format("%02d", fnameVerifyInt);
		New_Appointment_Page_Object.searchbox.sendKeys(fnameVerifystr);
		testcase.log(Status.INFO, "Search  for FirstName = " + fnameVerifystr);
		Thread.sleep(3000);
		try {
			WebElement myapoointmentfname = driver
					.findElement(By.xpath("(//div[@class='ag-cell-wrapper']//a[text()='" + fnameVerifystr + "'])"));
			js.executeScript("arguments[0].scrollIntoView(true);", myapoointmentfname);
			Thread.sleep(3000);
			js.executeScript("arguments[0].click();", myapoointmentfname);
		} catch (Exception e) {
			Thread.sleep(4000);
			action.moveToElement(New_Appointment_Page_Object.fullname).doubleClick().build().perform();
		}
		testcase.log(Status.PASS, "successfully clicked FirstName = " + fnameVerifystr);
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Open New window All Job Page");

	}

	public static void alljobpageemailverified() throws InterruptedException, AWTException {
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
		String targetUrl = "job/edit";
		Set<String> allWindows = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(allWindows);
		for (String window : windowList) {
			driver.switchTo().window(window);
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains(targetUrl)) {
				System.out.println("Switched to window with URL: " + currentUrl);
				testcase.log(Status.INFO, "Switched to window with URL:" + currentUrl);
				break;
			}
		}

		Thread.sleep(3000);
		action.moveToElement(Customized_Modules_Objects.pluse_icon).click().build().perform();
		testcase.log(Status.INFO, "Enter The Pluse Icon Job Page");
		Thread.sleep(3000);
		Customized_Modules_Objects.Add_email_button.click();
		testcase.log(Status.INFO, "Enter The Add email Section");
		Thread.sleep(3000);
		Customized_Modules_Objects.emailfrom.click();
		WebElement fromemail = driver
				.findElement(By.xpath("//*[@class='custom_selected' and text()=' " + Values.get(0) + " ']"));
		fromemail.click();
		Customized_Modules_Objects.To_address.click();
		try {
			WebElement cancel = driver
					.findElement(By.xpath("//*[@role='img' and @data-mat-icon-type='font'  and text()='cancel']  "));
			if (cancel.isDisplayed()) {
				cancel.click();
			}
		} catch (Exception e) {

		}
		Thread.sleep(5000);
		String valueee = "venkatachalam.b@blindmatrix.com";
		js.executeScript("arguments[0].value='" + valueee + "';", Customized_Modules_Objects.To_address);
		testcase.log(Status.INFO, "Enter The To email ID");
		Thread.sleep(5000);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(5000);
		Customized_Modules_Objects.To_address.sendKeys(valueee);
		Robot robott = new Robot();
		robott.keyPress(KeyEvent.VK_ENTER);
		robott.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(3000);
		Customized_Modules_Objects.emailsubject.sendKeys("Automation Email Trigger");
		Customized_Modules_Objects.template.click();
		Random re = new Random();
		List<WebElement> template = driver.findElements(By.xpath("//*[@class='custom_selected']"));
		int aa = re.nextInt(template.size());
		template.get(aa).click();
		Thread.sleep(7000);
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("E, MMM dd, HH:mm", Locale.ENGLISH);
        String currentTime = now.format(formatter);
        System.out.println("Current time: " + currentTime);
        testcase.log(Status.INFO, "Enter The Start the Time");
	 	Customized_Modules_Objects.sendemail_id.click();
	 	testcase.log(Status.PASS, "Successfully clicked Send Email Email : "+valueee);
		Thread.sleep(3000);
		Customized_Modules_Objects.Showmorebtn.click();
		testcase.log(Status.INFO, "Enter The Showmore button");
		Customized_Modules_Objects.emailTab.click();
		testcase.log(Status.INFO, "Enter The Email Section");
		Thread.sleep(3000);
		List<WebElement> eamilsss = driver.findElements(By.xpath("//*[@class='iqContent']"));
		eamilsss.get(0).click();
		Thread.sleep(3000);
		List<WebElement> get_time_list =driver.findElements(By.xpath("//*[@class='email_profile']//div"));
		
		for (WebElement eachText : get_time_list) {
		    String rawText = eachText.getText();
		    Pattern pattern = Pattern.compile("\\b\\w{3}, \\w{3} \\d{1,2}, \\d{2}:\\d{2}");
		    Matcher matcher = pattern.matcher(rawText);

		    if (matcher.find()) {
		        String extractedTime = matcher.group();  
		        System.out.println("Extracted Time: " + extractedTime);

		        if (currentTime.trim().equalsIgnoreCase(extractedTime.trim())) {
		            System.out.println(" Time Was Matched");
		            
		        	testcase.log(Status.INFO, currentTime+" Time Was Matched " +extractedTime );
		        } else {
		            System.out.println(" Time Was Not Matched");
		        }
		    } else {
		        System.out.println("No valid time format found in text.");
		    }
	}
		Customized_Modules_Objects.	Email_tab_close.click();
		testcase.log(Status.INFO, "Enter The Email Tab Close");
	}

}
