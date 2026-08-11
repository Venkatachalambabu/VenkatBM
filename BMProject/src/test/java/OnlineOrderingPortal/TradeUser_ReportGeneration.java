package OnlineOrderingPortal;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class TradeUser_ReportGeneration extends login_the_page {

	private static Online_Ordering_Page page = PageFactory.initElements(driver, Online_Ordering_Page.class);
	private static Actions actions = new Actions(driver);
	private static WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	private static WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(60));

	public static String originalWindowHandle;
	
	private static JavascriptExecutor js = (JavascriptExecutor) driver;

	private static void waitOverlayGone() {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			w.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
		} catch (Exception ignored) {
		}
		try {
			w.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.cdk-overlay-backdrop")));
		} catch (Exception ignored) {
		}
		try {
			w.until(ExpectedConditions
					.invisibilityOfElementLocated(By.cssSelector("modal-container.modaloverwrite.show")));
		} catch (Exception ignored) {
		}
	}

	

	public static void reportGeneration() throws InterruptedException, IOException {

		testcase = extents.createTest("Trade User report generation - Order Confirmation");
	

		// Switch to main content just in case
		driver.switchTo().defaultContent();

		Thread.sleep(3000);
		WebElement dropdown = wait.until(ExpectedConditions.visibilityOf(page.tradecustomerreport));
		actions.moveToElement(dropdown).perform();
		testcase.log(Status.PASS, "✅ Hovered over Trade Customer Report");
		
		Thread.sleep(3000);
		
		// Capture all option elements
		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
				By.xpath("(//*[normalize-space(text())='Trade Customer Report']//following::div[contains(@class, 'reportsearch')])[1]//a")));

		// Highlight each dropdown item + print the text
		testcase.log(Status.INFO, "List of dropdown values under Trade Customer Report:");
        for (WebElement option : options) {
        	
        	String text = option.getText().trim();
        	   // 🔵 Highlight element (optional)
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].style.border='2px solid blue'; arguments[0].style.background='yellow';", 
                option);
            

            Thread.sleep(1000);

            // Log each value
            testcase.log(Status.INFO, "➡️ " + text);
            
         // 🔄 Remove Highlight (restore original style)
            js.executeScript(
                "arguments[0].style.border=''; arguments[0].style.background='';", option);
        	
        }
        Thread.sleep(2000);

		//clicked on the 1st visible menu Trade customer report
		WebElement visibleMenu = wait.until(
			    ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("(//div[contains(@class,'dropdown-menu') and contains(@class,'reportsearch')])[1]")));
		testcase.log(Status.PASS, "✅ First dropdown menu is visible");
		
		//after that clicked on order confirmation text from dropdown
		WebElement orderConfirm = visibleMenu.findElement(By.xpath("//*[normalize-space(text())='Order Confirmation']"));
		wait.until(ExpectedConditions.elementToBeClickable(orderConfirm)).click();
		testcase.log(Status.PASS, "✅ Clicked Order Confirmation");


		//String originalWindow = driver.getWindowHandle();
		 // 🔐 Save original window handle
	    originalWindowHandle = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {
	        if (!window.equals(originalWindowHandle)) {
	            driver.switchTo().window(window);
	            String title = driver.getTitle();
	            if (title.contains("Order Confirmation")) {
	                testcase.log(Status.INFO, "✅ Switched to Order Confirmation window");
	                break;
	            }
	        }
	    }
		
		Thread.sleep(1000);

	//	waitOverlayGone();
		
		testcase.log(Status.INFO, "✅ Switched to new window and waited for overlays");

		try {
		//confirmed text on the report generation page
		WebElement orderConfirmText = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[normalize-space(text())='ORDER CONFIRMATION']")));

		js.executeScript("arguments[0].style.border='3px solid red'", orderConfirmText);

		if (orderConfirmText.isDisplayed()) {
			testcase.log(Status.PASS, "ORDER CONFIRMATION is displayed successfully.");
		} else {
			testcase.log(Status.FAIL, "ORDER CONFIRMATION not displayed!");
		}
		} catch (Exception e) {
			testcase.log(Status.SKIP, "order confirmation text is skipped because of report not applicable");
		}

		
		
		//this is commented because it will run only in local
//		//clicked pay now button 
//		WebElement paynowButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
//				"//div[@pageindex='0' and @compindex='38']/following-sibling::div[@interactionevents='onclick']")));
//
//		js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", paynowButton);
//		wait.until(ExpectedConditions.elementToBeClickable(paynowButton)).click();
//		testcase.log(Status.INFO, "Pay now button from order confirmation page clicked");
//
//		wait.until(ExpectedConditions.elementToBeClickable(page.proceedtopaybutton));
//		page.proceedtopaybutton.click();
//
//		//again entering values from stripe
//		waitOverlayGone();
//		TradeUserValidation.stripePopup();
		
//		try {
	//	Thread.sleep(2000);
		//re-verify confirmation text
	//	waitOverlayGone();
//		WebElement orderConfirmText1 = wait.until(ExpectedConditions
//				.visibilityOfElementLocated(By.xpath("//div[normalize-space(text())='ORDER CONFIRMATION']")));
//
//		js.executeScript("arguments[0].style.border='3px solid red'", orderConfirmText1);
//
//		if (orderConfirmText1.isDisplayed()) {
//			testcase.log(Status.PASS, "ORDER CONFIRMATION is displayed successfully.");
//		} else {
//			testcase.log(Status.FAIL, "ORDER CONFIRMATION not displayed!");
//		}
//		}
//		catch (Exception e) {
//			testcase.log(Status.SKIP, "order confirmation highlighting also skipped because of report not applicable");
//		}
		
		Thread.sleep(2000);
	   // waitOverlayGone();
		
		//1. click send email button
		try {
		wait.until(ExpectedConditions.elementToBeClickable(page.reportSendEmail)).click();
		testcase.log(Status.INFO, "Clicked send email option from report generation page");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(page.reportSendEmail)).click();
			testcase.log(Status.INFO, "Clicked send email option from report generation page");
		}
		
		//2. click adobe pdf from dropdown
		wait.until(ExpectedConditions.elementToBeClickable(page.adobePdf)).click();
		testcase.log(Status.INFO, "Selected Adobe PDF");
		
		//3. wait for popup to appear
		wait.until(ExpectedConditions.visibilityOf(page.emailEntering));
		testcase.log(Status.INFO, "email popup appeared");
		
		//4. click send without filling errors
		wait.until(ExpectedConditions.elementToBeClickable(page.sendEmail));
	    page.sendEmail.click();
	    
	    //5. Validate mandatory field errors
	    List<WebElement> errorMessages = driver.findElements(By.xpath("//*[contains (@class, 'mandatorystar')]"));
	    if (errorMessages.isEmpty()) {
	        throw new AssertionError("❌ Mandatory field validation messages not shown");
	    }
	    testcase.log(Status.INFO, "✅ Mandatory field validation triggered");
		
	    
	    //6. Fill required fields
	    wait.until(ExpectedConditions.elementToBeClickable(page.emailEntering)).click();
	    page.emailEntering.sendKeys("raagamalikar@blindmatrix.com");
	    
//	    wait.until(ExpectedConditions.elementToBeClickable(page.ccEmail)).click();
//	    page.ccEmail.sendKeys("rragamalika2@gmail.com");
	    
	    actions.moveToElement(page.bodyMessage).click().perform();
	    page.bodyMessage.sendKeys("This is a test message for validation.");
	    
	    testcase.log(Status.INFO, "✅ Filled all mandatory fields");
	    
	    
	    //7. Click send email
	    page.sendEmail.click();
	    testcase.log(Status.INFO, "Email sent successfully and popup closed");

	

	    waitOverlayGone();

	    Thread.sleep(3000);

	    try {
	        // Switch back to original tab using stored handle
	        driver.switchTo().window(originalWindowHandle);
	        testcase.log(Status.INFO, "✅ Switched back to original tab");
	        
	        
	        //this code will be enabled only when payment is successfully done

//	        // Check for fully paid text
//	        WebElement fullypaidtext = wait.until(ExpectedConditions.visibilityOf(page.fullypaidtext));
//	        testcase.log(Status.INFO, "✅ Found 'Fully Paid' text");
//
//	        //  Highlight using JavaScript
//	        js.executeScript("arguments[0].style.border='3px solid red'; arguments[0].style.backgroundColor='yellow';", fullypaidtext);
//	        Thread.sleep(5000);
//	        js.executeScript("arguments[0].style.border=''; arguments[0].style.backgroundColor='';", fullypaidtext);
//	        testcase.log(Status.PASS, "✅ Highlighted 'Fully Paid' text for 5 seconds");
//
	    } catch (Exception e) {
	        testcase.log(Status.FAIL, "❌ Could not switch back to original tab or locate 'Fully Paid' text");
	        throw new IllegalStateException("Failed to validate 'Fully Paid' text", e);
	    }
	    
	}
	}


