package OnlineOrderingPortal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Add_customer_scenario.Account_pageobject;
import Initilaizer.ConfigReader;
import Initilaizer.login_the_page;
import Job_form.Order_page_pageobject;

public class New_Account extends login_the_page {
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static String companyname;
	public static String accountref;

	public static String Add_New_Account(ITestContext context) throws Exception {

		Account_pageobject page = PageFactory.initElements(driver, Account_pageobject.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);
		File propsFile = Paths.get("src", "main", "resources", "Add_conatct2.properties").toFile();
		Properties p = new Properties();
		try (FileInputStream in = new FileInputStream(propsFile)) {
			p.load(in);
		}

		// Optional: address/contact properties
		Properties addr = new Properties();
		try {
			File addrFile = Paths.get("src", "main", "resources", "add_contact.properties").toFile();
			try (FileInputStream in = new FileInputStream(addrFile)) {
				addr.load(in);
			}
		} catch (IOException ignore) {
		}
		companyname = p.getProperty("companyname");
		accountref = p.getProperty("accountref");
		String company = p.getProperty("companyname");

		try {
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		} catch (Exception ignore) {
		}

		new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> {
			WebElement el = page.accountcompanyname;
			try {
				// visible + enabled + not overlapped
				boolean displayed = el.isDisplayed();
				boolean enabled = el.isEnabled();
				boolean interactable = (Boolean) ((JavascriptExecutor) d).executeScript("const e=arguments[0];"
						+ "const r=e.getBoundingClientRect();"
						+ "const centerX=r.left + r.width/2, centerY=r.top + r.height/2;"
						+ "const topEl = document.elementFromPoint(centerX, centerY);"
						+ "return !!(e.offsetParent!==null && getComputedStyle(e).visibility!=='hidden' && topEl && (topEl===e || e.contains(topEl)));",
						el);
				return displayed && enabled && interactable;
			} catch (Exception ignore) {
				return false;
			}
		});

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
				page.accountcompanyname);
		page.accountcompanyname.click();

		page.accountcompanyname.sendKeys(company);
     	p.setProperty("companyname", bumpTrailingNumber(company));
		testcase.log(Status.INFO, "Entered company name: " + company);
		page.accountzipcode.sendKeys(p.getProperty("zipcode"));
		testcase.log(Status.INFO, "Entered zipcode: " + p.getProperty("zipcode"));
		wait.until(ExpectedConditions.elementToBeClickable(page.accountzipcodesearch)).click();
		testcase.log(Status.INFO, "Clicked on zipcode search button");
		// wait for search results state here...

		page.accountref.sendKeys(p.getProperty("accountref"));
		p.setProperty("accountref", bumpTrailingNumber(p.getProperty("accountref")));

//	wait.until(ExpectedConditions.elementToBeClickable(page.ref_select)).click();
//	wait.until(ExpectedConditions.elementToBeClickable(page.ref_selectoption)).click();

		// Fill remaining visible fields using labels as fallbacks where page object is
		// not defined
//	tryFillByLabel(wait, "Phone", addr.getProperty("phoneno", ""));
//	tryFillByLabel(wait, "Email", addr.getProperty("email", ""));
//	tryFillByLabel(wait, "Website", addr.getProperty("website", ""));

		// Address section
		scrollIntoViewByText("Address Info");
		tryFillByLabel(wait, "Address1", addr.getProperty("address1", ""));
		testcase.log(Status.INFO, "Entered address1: " + addr.getProperty("address1", ""));
		tryFillByLabel(wait, "Address2", addr.getProperty("address2", ""));
		testcase.log(Status.INFO, "Entered address2: " + addr.getProperty("address2", ""));
		tryFillByLabel(wait, "State / County", addr.getProperty("state", ""));
		testcase.log(Status.INFO, "Entered state: " + addr.getProperty("state", ""));
		// State may be a select; try to handle that
		tryFillByLabel(wait, "Town / City", addr.getProperty("city", ""));
		testcase.log(Status.INFO, "Entered city: " + addr.getProperty("city", ""));
		// Zip filled earlier; search already clicked

//	

		String env = ConfigReader.get("environment").toUpperCase();

		switch (env) {
		case "LIVE":

			break;

		case "TEST":
			File typeFile = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\contact_field_type.properties");
			Properties typeProps = new Properties();
			typeProps.load(new FileInputStream(typeFile));

			File customfield = new File(
					"src\\main\\resources\\SQL_Tables\\Add_contact\\Account_custom_fields.properties");
			Properties customProps = new Properties();
			customProps.load(new FileInputStream(customfield));

			for (String fieldName : customProps.stringPropertyNames()) {

				String value = customProps.getProperty(fieldName); // e.g: "1#4"
				String[] split = value.split("#");

				String fieldId = split[0];
				String conditionId = split[1];
				String fieldType = null;

				// ✅ Reverse lookup (find key using value)
				for (String key : typeProps.stringPropertyNames()) {
					if (typeProps.getProperty(key).trim().equals(fieldId)) {
						fieldType = key; // ✅ found field type
						break;
					}
				}

				System.out.println("Working: " + fieldName + "  | ID=" + fieldId + "  | Type=" + fieldType);

				if (fieldType == null) {
					System.out.println("❌ No matching field type found for ID: " + fieldId);
					continue;
				}

//				String UifieldName = fieldName.replaceAll("_+", " ");
				String UifieldName = fieldName;

				WebElement label = driver.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

				js.executeScript("arguments[0].scrollIntoView(true);", label);

				handleField(UifieldName, fieldType, conditionId);

//			System.out.println("✅ Completed: " + UifieldName);

			}

			break;

		case "LOCAL":

			break;

		default:
			throw new Exception("Invalid environment in config.properties");
		}

//

		// Save with robust click
		safeClick(wait, page.accountsave);
		testcase.log(Status.INFO, "Clicked on account save button");

		String toastTitle = null;
		String toastMessage = null;
		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement titleEl = shortWait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
			toastTitle = titleEl.getText();

			try {
				toastMessage = driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]")).getText();
				// System.out.println(toastMessage);
			} catch (Exception ignore) {
				toastMessage = "";
			}

			String screenshotPath = captureScreenshot(driver, "New Account added successfully");
			testcase.pass("New Account added successfully",
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

			testcase.log(Status.PASS, "Toast: " + toastTitle + (toastMessage.isEmpty() ? "" : (" - " + toastMessage)));
		} catch (Exception e) {
			testcase.log(Status.WARNING, "Success toast not detected in time");
		}

		// If an error toast appears (e.g., "Account ref already exists"), cancel;
		// otherwise continue
//	String toast = waitForErrorToastIfAny(2500L);
//	if (toast != null && toast.toLowerCase().contains("already exists")) {
//		try { ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", page.accountcancel); } catch (Exception ignore) {}
//		try { page.accountcancel.click(); } catch (Exception e) { ((JavascriptExecutor) driver).executeScript("arguments[0].click();", page.accountcancel); }
//	}

		try (FileOutputStream out = new FileOutputStream(propsFile)) {
			p.store(out, "Updated by Add_New_Account");
		}
		return company;

	}

	private static String bumpTrailingNumber(String s) {
		String base = s.replaceAll("\\d+$", "");
		String digits = s.substring(base.length());
		int n = digits.isEmpty() ? 0 : Integer.parseInt(digits);
		return base + String.format("%02d", n + 1);
	}

	private static void scrollIntoViewByText(String text) {
		try {
			WebElement el = driver.findElement(By.xpath("//*[normalize-space(text())='" + text + "']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
		} catch (Exception ignore) {
		}
	}

	private static void tryFillByLabel(WebDriverWait wait, String label, String value) {
		if (value == null || value.isEmpty())
			return;
		try {
			WebElement input = findEditableByLabel(label);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", input);
			wait.until(ExpectedConditions.visibilityOf(input));
			input.clear();
			input.sendKeys(value);
		} catch (Exception ignore) {
		}
	}

	private static WebElement findEditableByLabel(String label) {
		String xp = "//*[normalize-space(text())='" + label + "']/following::input[1]";
		try {
			return driver.findElement(By.xpath(xp));
		} catch (Exception e) {
			String xp2 = "//*[normalize-space(text())='" + label + "']/following::textarea[1]";
			return driver.findElement(By.xpath(xp2));
		}
	}
	

	public static void handleField(String filedname, String type , String condition) throws InterruptedException {


		PageFactory.initElements(driver, Order_page_pageobject.class);
		switch (type) {

		 case "text":
	            WebElement elementtext = driver.findElement(
	                By.xpath("(//*[@id='addNewCompany']//*[normalize-space(text())='" + filedname + "']//following::input[1])[1]"));
	            js.executeScript("arguments[0].scrollIntoView(true);", elementtext);
	            elementtext.click();
	            elementtext.clear();

	            switch(condition) {
	            case "5": elementtext.sendKeys("25");
	            testcase.log(Status.INFO, "Entered percentage  value in " + filedname + " field");
	            
	             break;
	            case "10": elementtext.sendKeys("12.35"); 
	            testcase.log(Status.INFO, "Entered text value in " + filedname + " field");
	            break;
	                case "4": elementtext.sendKeys("test@gmail.com"); 
	                testcase.log(Status.INFO, "Entered email  value in " + filedname + " field");
	                break;
	                case "2": elementtext.sendKeys("987654310"); 
	                testcase.log(Status.INFO, "Entered phone number  value in " + filedname + " field");
	                break;
	                case "1": elementtext.sendKeys("AutomationText"); 
	                testcase.log(Status.INFO, "Entered text  value in " + filedname + " field");
	                break;
	                default: elementtext.sendKeys("Automation text");
	            }
	            break;
			
		case "picklist":

			WebElement elementpicklist = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView(true);", elementpicklist);
			
			  if (filedname.equalsIgnoreCase("Account Type")) {
			        System.out.println("Skipping selection for: " + filedname);
			        testcase.log(Status.INFO, "Skipped picklist selection for " + filedname);
			        break; // ✅ important: stop case execution
			    }
			
			Select selectpicklist = new Select(elementpicklist);
			selectpicklist.selectByIndex(1);
			
	        testcase.log(Status.INFO, "Selected picklist value in " + filedname + " field");

			break;
			
		case "radiobutton":
			WebElement elementradio = driver.findElement(
					By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementradio);
			elementradio.click();

			testcase.log(Status.INFO, "Selected radio button in " + filedname + " field");

			break;
			
			
			
		case "date":
			WebElement elementdate = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementdate);
			
			elementdate.click();
			Thread.sleep(2000);
			WebElement selectdate = driver.findElement(By.xpath(
					"//*[@class='igx-calendar__date igx-calendar__date--current igx-calendar__date--single ng-star-inserted']"));
			
			
		    selectdate.click();
			

		    testcase.log(Status.INFO, "Selected date in " + filedname + " field");

			break;
			
			
		case "checkbox":
            WebElement elementcheckbox = driver.findElement(
                    By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
            js.executeScript("arguments[0].scrollIntoView(true);", elementcheckbox);
            elementcheckbox.click();

            testcase.log(Status.INFO, "Checked checkbox in " + filedname + " field");

            break;
			
		case "multiple_select" :
			WebElement elementmultiselect = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
					+ "']//following::div[contains(@class,'multiselect')]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementmultiselect);
			elementmultiselect.click();
			Thread.sleep(2000);
			WebElement selectmultivalue = driver.findElement(By.xpath("//*[normalize-space(text())='" + filedname
					+ "']//following::div[contains(@class,'multiselect')]/div[2]/ul[1]/li[1]"));
			selectmultivalue.click();
			Thread.sleep(2000);
			elementmultiselect.click(); // close dropdown

			testcase.log(Status.INFO, "Selected multiple select value in " + filedname + " field");

			break;
			
			
		case "multiline":
			
			WebElement elementmultiline = driver
					.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::textarea[1]"));
			js.executeScript("arguments[0].scrollIntoView(true);", elementmultiline);
			elementmultiline.clear();
			elementmultiline.sendKeys("This is automation testing" +filedname);

			testcase.log(Status.INFO, "Entered multiline text in " + filedname + " field");

			break;
			
			
	
		default:
			System.out.println("⚠ Unknown Type → Just click");
			Thread.sleep(2000);
		}
	}
	
	private static void safeClick(WebDriverWait wait, WebElement element) {

		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		return;

	}
	
}
