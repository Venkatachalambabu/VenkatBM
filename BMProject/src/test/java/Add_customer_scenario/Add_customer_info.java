package Add_customer_scenario;

import java.awt.AWTException;
//import java.awt.Robot;
//import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
//import java.security.PublicKey;
import java.util.List;
import java.util.Properties;
import java.util.Random;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Initilaizer.ConfigReader;

//import Add_Supplier_Scenario.Add_Customer_pageobject;

import Initilaizer.login_the_page;
import Job_form.Order_page_pageobject;
import Properties_main.Contact_random;

public class Add_customer_info extends login_the_page {

	public static String companyname;
	public static String firstname;
	public static String lastname;

	static Actions action = new Actions(driver);
	static JavascriptExecutor js = (JavascriptExecutor) driver;

	public static Properties propertyfile() throws IOException {

		// Contact_random.Contact_random_modify();

		File f = new File("src//main//resources//add_contact.properties");
		Properties prop = new Properties();
		try (FileInputStream fis = new FileInputStream(f)) {
			prop.load(fis);
		}
		return prop;

	}

	public static void Check_new_contacttype() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_Customer_pageobject.class);
		testcase = extents.createTest("Add new customer information");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		// wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.more));
		// waitForLoaderToDisappear(wait);
		// wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.more)).click();
		// Actions contactclick = new Actions(driver);
		// contactclick.moveToElement(Add_Customer_pageobject.contacts).click(Add_Customer_pageobject.contacts).build()
		// .perform();

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.addbtn));

		// wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.addbtn));
		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.addbtn)).click();

		// action.moveToElement(Add_Customer_pageobject.addbtn).click().build().perform();

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.customerbtn));
		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.customerbtn)).click();

		testcase.log(Status.PASS, "Click the next button to Open the Trade contact type customer Add Page ");
	}

	public static void Add_New_Customer_info(ITestContext context) throws Exception {
		PageFactory.initElements(driver, Add_Customer_pageobject.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		// Select select = new Select(Add_Customer_pageobject.chooselayout);
		// select.selectByVisibleText("Automation");

		// wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.addcustomerheading));

		if (Add_Customer_pageobject.addcustomerheading.isDisplayed()) {
			String heading = Add_Customer_pageobject.addcustomerheading.getText();

			testcase.log(Status.PASS, "Add Customer page is displayed successfully: " + heading);
		} else {

			testcase.log(Status.FAIL, "Add Customer page is not displayed ");
		}
		Thread.sleep(2000);
		Select select = new Select(Add_Customer_pageobject.chooselayout);
		select.selectByVisibleText(propertyfile().getProperty("layout"));

		// try {
		// Add_Customer_pageobject.salutation.click();
		//// wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.salutation)).click();
		// String salutation = "//*[text()='" + propertyfile().getProperty("salutation")
		// + " ']";
		// WebElement salutationselect =
		// wait.until(ExpectedConditions.elementToBeClickable(By.xpath(salutation)));
		// try {
		// js.executeScript("arguments[0].scrollIntoView(true);", salutation);
		// salutationselect.click();
		// } catch (StaleElementReferenceException e) {
		// for (int attempt = 0; attempt < 2; attempt++) {
		// try {
		// WebElement fresh =
		// wait.until(ExpectedConditions.elementToBeClickable(By.xpath(salutation)));
		// ((JavascriptExecutor)
		// driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
		// fresh);
		// fresh.click();
		// break;
		// } catch (StaleElementReferenceException ignore) {
		// try {
		// Thread.sleep(200);
		// } catch (InterruptedException ie) {
		// Thread.currentThread().interrupt();
		// }
		// }
		// }
		// } catch (Exception e) {

		// Add_Customer_pageobject.salutation.click();
		// Thread.sleep(2000);
		// Add_Customer_pageobject.salutationsearch.click();
		//
		// Thread.sleep(2000);
		// Add_Customer_pageobject.salutationsearch.sendKeys(propertyfile().getProperty("salutation"));
		//
		// action.moveToElement(Add_Customer_pageobject.selectsalutation).click().build().perform();

		// }
		//
		// testcase.log(Status.PASS, "Select salutation");
		//
		//
		//
		// } catch (Exception e) {
		// // TODO: handle exception
		// }

		File f = new File("src//main//resources//Add_conatct2.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop4 = new Properties();
		prop4.load(fis);

		firstname = prop4.getProperty("firstname");
		lastname = prop4.getProperty("lastname");
		Add_Customer_pageobject.firstname.sendKeys(prop4.getProperty("firstname"));

		String firstnameplus = bumpTrailingNumber(prop4.getProperty("firstname"));

		prop4.setProperty("firstname", firstnameplus);

		testcase.log(Status.INFO, "Enter the first name");
		String firstname = Add_Customer_pageobject.firstname.getAttribute("value");
		if (firstname.toUpperCase().charAt(0) == firstname.charAt(0)) {
			testcase.log(Status.PASS, "Firstname Firstcharater change to upper case");
		} else {

			testcase.log(Status.PASS, "Firstname Firstcharater not change to upper case");
		}

		Add_Customer_pageobject.lastname.sendKeys(prop4.getProperty("lastname"));

		String lastnameplus = bumpTrailingNumber(prop4.getProperty("lastname"));
		prop4.setProperty("lastname", lastnameplus);
		testcase.log(Status.INFO, "Enter the last name");

		String lastname = Add_Customer_pageobject.lastname.getAttribute("value");
		if (lastname.toUpperCase().charAt(0) == lastname.charAt(0)) {

			testcase.log(Status.PASS, "lastname Firstcharater change to upper case");
		} else {

			testcase.log(Status.FAIL, "lastname Firstcharater not change to upper case");
		}
		Thread.sleep(3000);

		try {
			Add_Customer_pageobject.email.sendKeys("shalini");
		} catch (Exception e) {
			Add_Customer_pageobject.email2.sendKeys("shalini");
		}

		testcase.log(Status.INFO, "lastname Firstcharater not change to upper case");
		if (Add_Customer_pageobject.emailerr.isDisplayed()) {
			String actualemailerror = Add_Customer_pageobject.emailerr.getText();

			testcase.log(Status.PASS, "Enter invalid mail id error shown:" + actualemailerror);

		} else {
			testcase.log(Status.FAIL, "error message not shows");
		}
		
		Add_Customer_pageobject.email.sendKeys(Keys.CONTROL + "a");
		Add_Customer_pageobject.email.sendKeys(Keys.DELETE);
	//	Add_Customer_pageobject.email.clear();

		testcase.log(Status.INFO, "Clear the invalid mail ");
		Add_Customer_pageobject.email.sendKeys(propertyfile().getProperty("email"));

		testcase.log(Status.INFO, "Enter valid Mail id");

		Add_Customer_pageobject.phone.sendKeys("sds");

		testcase.log(Status.INFO, "Enter invalid text not a number enter to check error message showing or not");
		if (Add_Customer_pageobject.phoneerrormsg.isDisplayed()) {
			String text = Add_Customer_pageobject.phoneerrormsg.getText();

			testcase.log(Status.PASS, "ErroR showns: " + text);

		} else {

			testcase.log(Status.FAIL, "invalid error message not shows");
		}
		Thread.sleep(2000);

		Add_Customer_pageobject.phone.sendKeys(Keys.CONTROL + "a");
		Add_Customer_pageobject.phone.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Clear the invalid text in phone text box");
		Add_Customer_pageobject.phone.sendKeys(propertyfile().getProperty("phoneno"));

		testcase.log(Status.INFO, "Enter valid phone number");

		Add_Customer_pageobject.mobile.sendKeys("sds");

		testcase.log(Status.INFO, "Enter invalid text not a number enter to check error message showing or not");

		if (Add_Customer_pageobject.mobileerrormsg.isDisplayed()) {
			String text = Add_Customer_pageobject.mobileerrormsg.getText();

			testcase.log(Status.PASS, " if enter alphapate in mobile field ErroR showns: " + text);

		} else {

			testcase.log(Status.FAIL, "invalid error message not shows");
		}



		Add_Customer_pageobject.mobile.sendKeys(Keys.CONTROL + "a");
		Add_Customer_pageobject.mobile.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Clear the invalid text in mobile text box");

		Add_Customer_pageobject.mobile.sendKeys(propertyfile().getProperty("mobileno"));

		testcase.log(Status.INFO, "Enter the mobile nuber after clear invalid mobile number");

		// String s = "yes";
		// if (propertyfile().getProperty("default_contact").equals(s)) {
		// Thread.sleep(3000);
		// wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.defcontact));
		// Add_Customer_pageobject.defcontact.click();
		//
		// testcase.log(Status.INFO, "click the defcontact");
		// } else {
		//
		// testcase.log(Status.INFO, "not click the defcontact");
		// }
		//
		// if (Add_Customer_pageobject.defcontact.isSelected()) {
		//
		// testcase.log(Status.PASS, "Default contact selected succesfully");
		// } else {
		//
		// testcase.log(Status.FAIL, "Default contact not able to click ");
		// }

		try {
		    if (Add_Customer_pageobject.companynamefield.isDisplayed()) {

		        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
		                Add_Customer_pageobject.companyname);

		        String compnayname = prop4.getProperty("companyname");
		        String selectedcompany = "";
		        int maxAttempts = 5;
		        int attempt = 0;

		        while (!selectedcompany.equals(compnayname) && attempt < maxAttempts) {
		            attempt++;
		            System.out.println("Company name selection attempt: " + attempt);

		            // If already has a wrong value, remove it first
		            try {
		                String currentValue = Add_Customer_pageobject.companyname.getAttribute("value");
		                if (currentValue != null && !currentValue.isEmpty()) {
		                    Add_Customer_pageobject.removecompany.click();
		                    Thread.sleep(2000);
		                }
		            } catch (Exception ignore) {}

		            // Clear and type company name character by character
		            Add_Customer_pageobject.companyname.clear();
		            Actions action = new Actions(driver);
		            action.moveToElement(Add_Customer_pageobject.companyname)
		                  .click(Add_Customer_pageobject.companyname)
		                  .build().perform();

		            for (char c : compnayname.toCharArray()) {
		                Add_Customer_pageobject.companyname.sendKeys(String.valueOf(c));
		                Thread.sleep(150);
		            }

		            Thread.sleep(4000);

		            // Find the correct suggestion from dropdown that exactly matches
		            boolean matched = false;
		            try {
		                List<WebElement> suggestions = driver.findElements(
		                    By.xpath("//*[@class='search_company']//following::p"));
		                for (WebElement suggestion : suggestions) {
		                    if (suggestion.getText().trim().equals(compnayname)) {
		                        suggestion.click();
		                        matched = true;
		                        break;
		                    }
		                }
		                if (!matched) {
		                    // fallback: click first suggestion
		                    wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.selectcompany));
		                    wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.selectcompany)).click();
		                }
		            } catch (Exception e2) {
		                System.err.println("Suggestion not found on attempt " + attempt);
		                continue;
		            }

		            Thread.sleep(4000);
		            selectedcompany = Add_Customer_pageobject.companyname.getAttribute("value");

		            if (selectedcompany.equals(compnayname)) {
		                testcase.log(Status.PASS, "Company name selected successfully: " + selectedcompany);
		                System.out.println("Company name selected successfully: " + selectedcompany);
		            } else {
		                testcase.log(Status.INFO, "Attempt " + attempt + " failed. Expected: "
		                        + compnayname + ", but got: " + selectedcompany);
		                System.err.println("Attempt " + attempt + " failed. Expected: "
		                        + compnayname + ", but got: " + selectedcompany);
		            }
		        }

		        if (!selectedcompany.equals(compnayname)) {
		            testcase.log(Status.FAIL, "Company name could not be matched after " + maxAttempts + " attempts.");
		        }
		    }
		    testcase.log(Status.INFO, "Enter the company name");

		} catch (Exception e) {
		    testcase.log(Status.INFO, "Company field not displayed");
		}

		Select addressselect = new Select(Add_Customer_pageobject.addresstype);
		List<WebElement> list2 = addressselect.getOptions();
		int size2 = list2.size();
		for (int i = 1; i <= size2 - 1; i++) {
			addressselect.selectByIndex(i);
		}

		testcase.log(Status.INFO, "Select Address Type");

		Add_Customer_pageobject.address1.sendKeys(propertyfile().getProperty("address1"));

		testcase.log(Status.INFO, "Enter the Address1 in text box");

		Add_Customer_pageobject.address2.sendKeys(propertyfile().getProperty("address2"));

		testcase.log(Status.INFO, "Enter the Address2 in text box");

		Add_Customer_pageobject.city.sendKeys(propertyfile().getProperty("city"));

		testcase.log(Status.INFO, "Enter the city in text box");
		Add_Customer_pageobject.zipcode.clear();
		Add_Customer_pageobject.zipcode.sendKeys(propertyfile().getProperty("zipcode"));

		waitForLoaderToDisappear(wait);
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.zipcodesearch)).click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Click zipcode search field");

		testcase.log(Status.INFO, "Click the state field");

		try {
			Add_Customer_pageobject.stateselect.click();
			Thread.sleep(2000);
			Add_Customer_pageobject.statesearch.click();
			Thread.sleep(1000);
			Add_Customer_pageobject.statesearch.sendKeys(propertyfile().getProperty("state"));
			Thread.sleep(2000);
			Add_Customer_pageobject.selectsource.click();
			Thread.sleep(2000);

		} catch (Throwable e) {

		}
		try {
			Add_Customer_pageobject.state.sendKeys(propertyfile().getProperty("state"));
		} catch (Throwable e) {

		}

		testcase.log(Status.INFO, "Enter the desierd state");

		// Add_Customer_pageobject.multipleselect.click();
		// Thread.sleep(1000);
		// Add_Customer_pageobject.selectmultipleselect.click();

		String verify = Add_Customer_pageobject.currency.getAttribute("value");

		testcase.log(Status.INFO, "currency shown; " + verify);

		// Add_Customer_pageobject.emailaddress.sendKeys("san@gmail");

		Thread.sleep(1000);
		String Address1 = Add_Customer_pageobject.address1.getAttribute("value");
		String Address2 = Add_Customer_pageobject.address2.getAttribute("value");
		String City = Add_Customer_pageobject.city.getAttribute("value");
		String Zipcode = Add_Customer_pageobject.zipcode.getAttribute("value");
		String Statecountry = "";
		try {
			Statecountry = Add_Customer_pageobject.state.getAttribute("value");

		} catch (Throwable e) {
			Statecountry = Add_Customer_pageobject.stateselectedvalue.getAttribute("value");

		}

		String env = ConfigReader.get("environment").toUpperCase();

		File typeFile = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\contact_field_type.properties");
		Properties typeProps = new Properties();
		typeProps.load(new FileInputStream(typeFile));

		File customfield = new File(
				"src\\main\\resources\\SQL_Tables\\Add_contact\\Contact_custom_fields.properties");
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

			// String UifieldName = fieldName.replaceAll("_+", " ");
			String UifieldName = fieldName;

			WebElement label = driver.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

			js.executeScript("arguments[0].scrollIntoView(true);", label);

			handleField(UifieldName, fieldType, conditionId);
			Thread.sleep(1000);

			// System.out.println("✅ Completed: " + UifieldName);

		}

		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.savebtn)).click();
		testcase.log(Status.INFO, "Click the save button to save the customer information");

		captureToastAndScreenshot("New Customer Added successfully");

		// String env = ConfigReader.get("environment").toUpperCase();

		File fenv;

		switch (env) {
			case "LIVE":
				fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesLive.properties");
				break;

			case "TEST":
				fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesTest.properties");
				break;

			case "LOCAL":
				fenv = new File("src\\main\\resources\\Existingdataes\\ExistingdataesLocal.properties");
				break;

			default:
				throw new Exception("Invalid environment in config.properties");
		}
		FileInputStream fisenv = new FileInputStream(fenv);
		Properties propenv = new Properties();
		propenv.load(fisenv);

		propenv.setProperty("companyname", prop4.getProperty("companyname"));
		propenv.setProperty("firstname", firstname);
		propenv.setProperty("lastname", lastname);
		propenv.setProperty("contactaddress1", Address1);
		propenv.setProperty("contactaddress2", Address2);
		propenv.setProperty("contactcity", City);
		propenv.setProperty("contactzipcode", Zipcode);
		propenv.setProperty("contactstate", Statecountry);

		FileOutputStream outputStreamenv = new FileOutputStream(fenv);
		propenv.store(outputStreamenv, propenv.getProperty(""));
		outputStreamenv.close();

		File f2 = new File("src\\main\\resources\\Existingdataes.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop5 = new Properties();
		prop5.load(fis2);

		prop5.setProperty("companyname", prop4.getProperty("companyname"));
		prop5.setProperty("firstname", firstname);
		prop5.setProperty("lastname", lastname);

		FileOutputStream outputStream3 = new FileOutputStream(f2);
		prop5.store(outputStream3, prop5.getProperty(""));
		outputStream3.close();

		FileOutputStream outputStream2 = new FileOutputStream(f);
		prop4.store(outputStream2, prop4.getProperty(""));
		outputStream2.close();

	}

	public static void conductsave() throws InterruptedException {
		PageFactory.initElements(driver, Add_Customer_pageobject.class);

		Add_Customer_pageobject.savebtn.click();
		Thread.sleep(2000);

	}

	public static void handleField(String filedname, String type, String condition) throws InterruptedException {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		switch (type) {

			case "text":
				WebElement elementtext = driver.findElement(By.xpath(
						"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
								+ "']//following::input[1]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementtext);
				elementtext.clear();

				switch (condition) {
					case "5":
						elementtext.sendKeys("25");
						testcase.log(Status.INFO, "Entered percentage  value in " + filedname + " field");

						break;
					case "10":
						elementtext.sendKeys("12.35");
						testcase.log(Status.INFO, "Entered text value in " + filedname + " field");
						break;
					case "4":
						elementtext.sendKeys("test@gmail.com");
						testcase.log(Status.INFO, "Entered email  value in " + filedname + " field");
						break;
					case "2":
						elementtext.sendKeys("9876543210");
						testcase.log(Status.INFO, "Entered phone number  value in " + filedname + " field");
						break;
					case "1":
						elementtext.sendKeys("AutomationText");
						testcase.log(Status.INFO, "Entered text  value in " + filedname + " field");
						break;
					default:
						elementtext.sendKeys("Automation text");
				}
				break;

			case "picklist":

				WebElement elementpicklist = driver.findElement(By.xpath(
						"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
								+ "']//following::select[1]"));
				Thread.sleep(2000);
				js.executeScript("arguments[0].scrollIntoView(true);", elementpicklist);
				Select selectpicklist = new Select(elementpicklist);
				selectpicklist.selectByIndex(1);

				testcase.log(Status.INFO, "Selected picklist value in " + filedname + " field");

				break;

			case "radiobutton":
				WebElement elementradio = driver.findElement(By.xpath(
						"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
								+ "']//following::input[1]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementradio);
				elementradio.click();

				testcase.log(Status.INFO, "Selected radio button in " + filedname + " field");

				break;

			case "date":
				WebElement elementdate = driver.findElement(By.xpath(
						"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
								+ "']//following::input[1]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementdate);

				elementdate.click();
				Thread.sleep(2000);
				WebElement selectdate = driver.findElement(By.xpath(
						"//*[@class='igx-calendar__date igx-calendar__date--current igx-calendar__date--single ng-star-inserted']"));

				selectdate.click();

				testcase.log(Status.INFO, "Selected date in " + filedname + " field");

				break;

			case "checkbox":
				WebElement elementcheckbox = driver.findElement(By.xpath(
						"//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
								+ "']//following::input[1]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementcheckbox);
				elementcheckbox.click();

				testcase.log(Status.INFO, "Checked checkbox in " + filedname + " field");

				break;

			case "multiple_select":
				WebElement elementmultiselect = driver
						.findElement(By.xpath("//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
								+ "']//following::div[contains(@class,'multiselect')]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementmultiselect);
				elementmultiselect.click();
				Thread.sleep(2000);
				WebElement selectmultivalue = driver
						.findElement(By.xpath("//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
								+ "']//following::div[contains(@class,'multiselect')]/div[2]/ul[1]/li[1]"));
				selectmultivalue.click();
				Thread.sleep(2000);
				elementmultiselect.click(); // close dropdown

				testcase.log(Status.INFO, "Selected multiple select value in " + filedname + " field");

				break;

			case "multiline":

				WebElement elementmultiline = driver
						.findElement(By.xpath("//*[@id='addNewContact']//*[normalize-space(text())='" + filedname
								+ "']//following::textarea[1]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementmultiline);
				elementmultiline.clear();
				elementmultiline.sendKeys("This is automation testing" + filedname);

				testcase.log(Status.INFO, "Entered multiline text in " + filedname + " field");

				break;

			default:
				System.out.println("⚠ Unknown Type → Just click");
				Thread.sleep(2000);
		}
	}

	// Add new contact without account
	public static void Add_New_Customer_info_without_account() throws InterruptedException, AWTException, IOException {
		PageFactory.initElements(driver, Add_Customer_pageobject.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		testcase = extents.createTest("Add new customer information without account");

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));

		try {
			wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.addbtn));

			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.addbtn)).click();
			testcase.log(Status.PASS, "Click the add button to open the new contact page");
		} catch (Exception e) {
			Thread.sleep(2000);
			Add_Customer_pageobject.addbtn.click();
		}

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.customerbtn));
		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.customerbtn)).click();

		testcase.log(Status.PASS, "Click the contact button to open the new contact page");

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.addcustomerheading));

		if (Add_Customer_pageobject.addcustomerheading.isDisplayed()) {
			String heading = Add_Customer_pageobject.addcustomerheading.getText();

			testcase.log(Status.PASS, "Add Customer page is displayed successfully: " + heading);
		} else {

			testcase.log(Status.FAIL, "Add Customer page is not displayed ");
		}

		File f = new File("src//main//resources//Add_conatct2.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop4 = new Properties();
		prop4.load(fis);
		firstname = prop4.getProperty("firstname");
		lastname = prop4.getProperty("lastname");
		Add_Customer_pageobject.firstname.sendKeys(prop4.getProperty("firstname") + "new");

		testcase.log(Status.INFO, "Enter the first name");
		String firstname = Add_Customer_pageobject.firstname.getAttribute("value");
		if (firstname.toUpperCase().charAt(0) == firstname.charAt(0)) {
			testcase.log(Status.PASS, "Firstname Firstcharater change to upper case");
		} else {

			testcase.log(Status.PASS, "Firstname Firstcharater not change to upper case");
		}

		Add_Customer_pageobject.lastname.sendKeys(prop4.getProperty("lastname") + "new");

		testcase.log(Status.INFO, "Enter the last name");

		Thread.sleep(2000);

		try {
			Add_Customer_pageobject.email.sendKeys("Auto");
		} catch (Exception e) {
			Add_Customer_pageobject.email2.sendKeys("Auto");
		}

		testcase.log(Status.INFO, "lastname Firstcharater not change to upper case");
		if (Add_Customer_pageobject.emailerr.isDisplayed()) {
			String actualemailerror = Add_Customer_pageobject.emailerr.getText();

			testcase.log(Status.PASS, "Enter invalid mail id error shown:" + actualemailerror);

		} else {
			testcase.log(Status.FAIL, "error message not shows");
		}
		Add_Customer_pageobject.email.clear();

		testcase.log(Status.INFO, "Clear the invalid mail ");
		Add_Customer_pageobject.email.sendKeys(propertyfile().getProperty("email"));

		testcase.log(Status.INFO, "Enter valid Mail id");


		Add_Customer_pageobject.phone.sendKeys("sds");

		testcase.log(Status.INFO, "Enter invalid text not a number enter to check error message showing or not");
		if (Add_Customer_pageobject.phoneerrormsg.isDisplayed()) {
			String text = Add_Customer_pageobject.phoneerrormsg.getText();

			testcase.log(Status.PASS, "ErroR showns: " + text);

		} else {

			testcase.log(Status.FAIL, "invalid error message not shows");
		}
		//Add_Customer_pageobject.phone.clear();
		Add_Customer_pageobject.phone.sendKeys(Keys.CONTROL + "a");
		Add_Customer_pageobject.phone.sendKeys(Keys.DELETE);


		testcase.log(Status.INFO, "Clear the invalid text in phone text box");
		Add_Customer_pageobject.phone.sendKeys(propertyfile().getProperty("phoneno"));

		testcase.log(Status.INFO, "Enter valid phone number");

		Add_Customer_pageobject.mobile.sendKeys("sds");

		testcase.log(Status.INFO, "Enter invalid text not a number enter to check error message showing or not");

		if (Add_Customer_pageobject.mobileerrormsg.isDisplayed()) {
			String text = Add_Customer_pageobject.mobileerrormsg.getText();

			testcase.log(Status.PASS, " if enter alphapate in mobile field ErroR showns: " + text);

		} else {

			testcase.log(Status.FAIL, "invalid error message not shows");
		}



		Add_Customer_pageobject.mobile.sendKeys(Keys.CONTROL + "a");
		Add_Customer_pageobject.mobile.sendKeys(Keys.DELETE);

		testcase.log(Status.INFO, "Clear the invalid text in mobile text box");

		Add_Customer_pageobject.mobile.sendKeys(propertyfile().getProperty("mobileno"));

		testcase.log(Status.INFO, "Enter the mobile nuber after clear invalid mobile number");

		String s = "yes";
		if (propertyfile().getProperty("default_contact").equals(s)) {
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.defcontact));
			Add_Customer_pageobject.defcontact.click();

			testcase.log(Status.INFO, "click the defcontact");
		} else {

			testcase.log(Status.INFO, "not click the defcontact");
		}

		if (Add_Customer_pageobject.defcontact.isSelected()) {

			testcase.log(Status.PASS, "Default contact selected succesfully");
		} else {

			testcase.log(Status.FAIL, "Default contact not able to click ");
		}

		Select addressselect = new Select(Add_Customer_pageobject.addresstype);
		List<WebElement> list2 = addressselect.getOptions();
		int size2 = list2.size();
		for (int i = 1; i <= size2 - 1; i++) {
			addressselect.selectByIndex(i);
		}

		testcase.log(Status.INFO, "Select Address Type");

		Add_Customer_pageobject.address1.sendKeys(propertyfile().getProperty("address1"));

		testcase.log(Status.INFO, "Enter the Address1 in text box");

		Add_Customer_pageobject.address2.sendKeys(propertyfile().getProperty("address2"));

		testcase.log(Status.INFO, "Enter the Address2 in text box");

		Add_Customer_pageobject.city.sendKeys(propertyfile().getProperty("city"));

		testcase.log(Status.INFO, "Enter the city in text box");
		Add_Customer_pageobject.zipcode.clear();
		Add_Customer_pageobject.zipcode.sendKeys(propertyfile().getProperty("zipcode"));

		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.zipcodesearch)).click();

		testcase.log(Status.INFO, "Click zipcode search field");

		testcase.log(Status.INFO, "Click the state field");

		try {
			Add_Customer_pageobject.stateselect.click();
			String statepath = "//*[text()='" + propertyfile().getProperty("state") + "']";
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath(statepath))).click();
		} catch (Throwable e) {

		}
		try {
			Add_Customer_pageobject.state.sendKeys(propertyfile().getProperty("state"));
		} catch (Throwable e) {
			// TODO: handle exception
		}
		testcase.log(Status.INFO, "Enter the desierd state");

		String verify = Add_Customer_pageobject.currency.getAttribute("value");

		testcase.log(Status.INFO, "currency shown; " + verify);

		File typeFile = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\contact_field_type.properties");
		Properties typeProps = new Properties();
		typeProps.load(new FileInputStream(typeFile));

		File customfield = new File(
				"src\\main\\resources\\SQL_Tables\\Add_contact\\Contact_custom_fields.properties");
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

			// String UifieldName = fieldName.replaceAll("_+", " ");
			String UifieldName = fieldName;

			WebElement label = driver.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

			js.executeScript("arguments[0].scrollIntoView(true);", label);

			handleField(UifieldName, fieldType, conditionId);
			Thread.sleep(1000);

			// System.out.println("✅ Completed: " + UifieldName);

		}

		try {
			waitForLoaderToDisappear(wait);
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.savebtn)).click();

		} catch (Exception e) {
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File("headless_debug.png"));

			Thread.sleep(2000);
		}

		captureToastAndScreenshot("Contact without account Added");

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));
		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.threedot));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.threedot)).click();
		testcase.log(Status.PASS, "click the three dot to view the contact");
		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.viewaccountbtn));

		// check view account button is disabled
		if (!Add_Customer_pageobject.viewaccountbtn.isEnabled()) {
			// System.out.println("View account button is disabled when add new contact
			// without account");
			testcase.log(Status.PASS, "View account button is disabled when add new contact without account");
		} else {
			// System.out.println("View account button is enabled when add new contact
			// without account");
			testcase.log(Status.FAIL, "View account button is enabled when add new contact without account");
		}

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));
		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.threedot));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.threedot)).click();

		action.moveToElement(Add_Customer_pageobject.threedot).click().build().perform();
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.threedotaddjob));

		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.threedotaddjob)).click();

		Thread.sleep(4000);

		if (Add_Customer_pageobject.chooseaccountpopup.isDisplayed()) {
			testcase.log(Status.PASS,
					"Choose account popup displayed when click add job from three dot of contact without account");
			System.out.println(
					"Choose account popup displayed when click add job from three dot of contact without account");

			Select selectaccount = new Select(Add_Customer_pageobject.chooseaccounttype);
			selectaccount.selectByIndex(1);

			testcase.log(Status.PASS, "Select account type in choose account popup");

			Add_Customer_pageobject.proceedbtn.click();

			Thread.sleep(3000);

			try {
				Add_Customer_pageobject.chooseaccounttypecancelbtn.click();
				Thread.sleep(2000);
				testcase.log(Status.PASS, "Click cancel button in choose account popup");
				System.out.println("Click cancel button in choose account popup");

			} catch (Exception e) {

			}

		} else {
			testcase.log(Status.FAIL,
					"Choose account popup not displayed when click add job from three dot of contact without account");
			System.err.println(
					"Choose account popup not displayed when click add job from three dot of contact without account");
		}

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));
		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.threedot));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.threedot)).click();

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.threedotdeletebtn));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.threedotdeletebtn)).click();

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.deleteokaybtn));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.deleteokaybtn)).click();

		// Capture delete success toast (usually ~2s) and persist key details

		String toastTitle2 = null;
		String toastMessage2 = null;
		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement titleEl = shortWait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
			toastTitle2 = titleEl.getText();

			try {
				toastMessage2 = driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]")).getText();
				System.out.println(toastMessage2);
			} catch (Exception ignore) {
				toastMessage2 = "";
			}
			String screenshotPath = captureScreenshot(driver, "Newly added contact without account deleted");
			testcase.pass("Newly added contact without account deleted",
					MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			testcase.log(Status.PASS,
					"Toast: " + toastTitle2 + (toastMessage2.isEmpty() ? "" : (" - " + toastMessage2)));
		} catch (Exception e) {
			testcase.log(Status.WARNING, "delete success toast not detected in time");
		}

		testcase.log(Status.PASS, "Newly added contact without account deleted successfully");

	}
	//global delete contact 
	
		public static void Global_delete_contact() throws InterruptedException, AWTException, IOException {
			PageFactory.initElements(driver, Add_Customer_pageobject.class);
		

			testcase = extents.createTest("Global delete contact");
			wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));
			
			
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.totalrecord)).click();
			
			Thread.sleep(2000);
			
			String totalrecordbefore = Add_Customer_pageobject.totalrecordcount.getText();
			totalrecordbefore = totalrecordbefore.replace(":", "").trim();
			
			int totalrecordbeforeint = Integer.parseInt(totalrecordbefore);
			
			testcase.log(Status.PASS, "Total record before deleting the contact: " + totalrecordbefore);
//			System.out.println("Total record before deleting the contact: " + totalrecordbefore);
			
			
//			WebElement checkbox = driver
//					.findElement(By.xpath("(//*[@ref='eCheckbox'])[9]"));
//			
//			checkbox.click();
			testcase.log(Status.PASS, "Select the contact to delete using global delete");
			
			for (int i = 9; i < 14; i++) {
				
				WebElement checkbox = driver
						.findElement(By.xpath("(//*[@ref='eCheckbox'])[" + i + "]"));
				
				checkbox.click();
				
				
			}
			
			
			Thread.sleep(2000);
			
			wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.globalthreedot));
			
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.globalthreedot)).click();
			
			testcase.log(Status.PASS, "click the three dot to delete the contact");
			
			wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.globaldelete));
			
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.globaldelete)).click();
			
			wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.deleteokaybtn));
			
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.deleteokaybtn)).click();
			
			Thread.sleep(1000);
			
			try {
				Add_Customer_pageobject.contactdeleteokaybtn.click();
			} catch (Exception e) {
				// TODO: handle exception
			}
			
			
			
			captureToastAndScreenshot("contact deleted using global delete");
			
			wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));
			
			wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.totalrecord));

			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.totalrecord)).click();
			
			
			Thread.sleep(2000);
			
			wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.totalrecord)).click();
			
			Thread.sleep(2000);
			
			String totalrecordafter = Add_Customer_pageobject.totalrecordcount.getText();
			totalrecordafter = totalrecordafter.replace(":", "").trim();
			int totalrecordafterint = Integer.parseInt(totalrecordafter);
			testcase.log(Status.PASS, "Total record after deleting the contact: " + totalrecordafter);
//			System.out.println("Total record after deleting the contact: " + totalrecordafter);
			
			
			if (totalrecordbeforeint > totalrecordafterint) {
				testcase.log(Status.PASS, "Total record count decreased by one after deleting the contact");
//				System.out.println("Total record count decreased by one after deleting the contact");
			} else {
				testcase.log(Status.FAIL, "Total record count did not decrease as expected after deleting the contact");
				System.err.println("Total record count did not decrease as expected after deleting the contact");
			}

		}

	

	private static String bumpTrailingNumber(String s) {
		String base = s.replaceAll("\\d+$", "");
		String digits = s.substring(base.length());
		int n = digits.isEmpty() ? 0 : Integer.parseInt(digits);
		return base + String.format("%02d", n + 1);
	}

	private static boolean isInteractable(org.openqa.selenium.WebDriver d, WebElement el) {
		return (Boolean) ((JavascriptExecutor) d).executeScript("const e=arguments[0];"
				+ "const r=e.getBoundingClientRect();" + "const centerX=r.left + r.width/2, centerY=r.top + r.height/2;"
				+ "const topEl = document.elementFromPoint(centerX, centerY);"
				+ "return !!(e.offsetParent!==null && getComputedStyle(e).visibility!=='hidden' && topEl && (topEl===e || e.contains(topEl)));",
				el);
	}

	private static void waitForLoaderToDisappear(WebDriverWait wait) {
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
		} catch (Exception ignore) {
		}
		try {
			new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		} catch (Exception ignore) {
		}
	}
}
