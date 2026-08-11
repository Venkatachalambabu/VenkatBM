package Add_customer_scenario;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
// removed unused Select import
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Initilaizer.ConfigReader;

// removed unused Status import

import Initilaizer.login_the_page;
import Job_form.Order_page_pageobject;

public class Add_New_Account extends login_the_page {

	static Actions action = new Actions(driver);
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static String createdAccountType = "";

	public static String companyname;
	public static String accountref;

	public static void Open_Account_page() throws IOException, InterruptedException {
		Account_pageobject page = PageFactory.initElements(driver, Account_pageobject.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		testcase = extents.createTest("Add_new_account");

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("headless_debug.png"));

		wait.until(ExpectedConditions.visibilityOf(page.more));

		wait.until(ExpectedConditions.elementToBeClickable(page.more));

		page.more.click();
		testcase.log(Status.INFO, "Clicked on more option");

		// action.moveToElement(page.more).click().perform();
		wait.until(ExpectedConditions.elementToBeClickable(page.contacts)).click();
		testcase.log(Status.INFO, "Clicked on contact option");
Thread.sleep(4000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.addbtn));
			wait.until(ExpectedConditions.elementToBeClickable(page.addbtn)).click();
			testcase.log(Status.INFO, "Clicked on add button");
		} catch (Exception e) {
			Thread.sleep(5000);
			page.addbtn.click();

			testcase.log(Status.INFO, "Clicked on add button"); 
		}
		// Open the Add Account menu robustly

		try {
			
			wait.until(ExpectedConditions.visibilityOf(page.accountbtn2));
			wait.until(ExpectedConditions.elementToBeClickable(page.accountbtn2)).click();
			
			
		} catch (Exception e) {
			wait.until(ExpectedConditions.visibilityOf(page.accountbtn));
			wait.until(ExpectedConditions.elementToBeClickable(page.accountbtn)).click();

		}
		testcase.log(Status.INFO, "Clicked on account button");

		
		try {
			wait.until(ExpectedConditions.visibilityOf(page.accounttype));
			clickAvoidingIntercept(wait, page.accounttype);
		} catch (Exception e) {
			Thread.sleep(2000);
			 page.accounttype.click();
		}
		
		

		try {
			wait.until(ExpectedConditions.visibilityOf(page.selectcontacttrade));
			wait.until(ExpectedConditions.elementToBeClickable(page.selectcontacttrade));

			clickAvoidingIntercept(wait, page.selectcontacttrade);

		} catch (Exception e) {
			wait.until(ExpectedConditions.visibilityOf(page.selectcontactdomestic));
			wait.until(ExpectedConditions.elementToBeClickable(page.selectcontactdomestic));

			clickAvoidingIntercept(wait, page.selectcontactdomestic);

		}

		clickAvoidingIntercept(wait, page.nextbtn);
		testcase.log(Status.INFO, "Selected account type and clicked on next button");
	}

	public static String Add_new_account(ITestContext context) throws Exception {

		
		
		
		
		Account_pageobject page = PageFactory.initElements(driver, Account_pageobject.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	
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

		// p.setProperty("companyname", bumpTrailingNumber(company));
		testcase.log(Status.INFO, "Entered company name: " + company);
		
		
		
		
		
		
		page.phone.sendKeys("8745612302");
		testcase.log(Status.INFO, "Entered phone number: " + "8745612302");
		page.email.sendKeys("blindmatrix@gamil.com");
		testcase.log(Status.INFO, "Entered email: " + "blindmatrix2gamil.com");
		
		

		// wait for search results state here...
        Thread.sleep(4000);
		page.accountref.sendKeys(p.getProperty("accountref"));
		p.setProperty("accountref", bumpTrailingNumber(p.getProperty("accountref")));

		

		
		page.accountzipcode.sendKeys(p.getProperty("zipcode"));
		testcase.log(Status.INFO, "Entered zipcode: " + p.getProperty("zipcode"));
		Thread.sleep(1000);
		wait.until(ExpectedConditions.elementToBeClickable(page.accountzipcodesearch)).click();
		testcase.log(Status.INFO, "Clicked on zipcode search button");

		String env = ConfigReader.get("environment").toUpperCase();

				

				File typeFile = new File(
						"src\\main\\resources\\SQL_Tables\\Add_contact\\contact_field_type.properties");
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

//					String UifieldName = fieldName.replaceAll("_+", " ");
					String UifieldName = fieldName;

					WebElement label = driver
							.findElement(By.xpath("//*[normalize-space(text())='" + UifieldName + "']"));

					js.executeScript("arguments[0].scrollIntoView(true);", label);
try {
	handleField(UifieldName, fieldType, conditionId);

} catch (Exception e) {
	// TODO: handle exception
}
					
					// System.out.println("✅ Completed: " + UifieldName);

				}

				

		
		Thread.sleep(2000);
		safeClick(wait, page.accountsave);
		testcase.log(Status.INFO, "Clicked on account save button");



		captureToastAndScreenshot("New Account added successfully");
		
	
		
		
	

		try (FileOutputStream out = new FileOutputStream(propsFile)) {
			p.store(out, "Updated by Add_New_Account");
		}
		return company;
	}

	public static void handleField(String filedname, String type, String condition) throws InterruptedException {

		PageFactory.initElements(driver, Order_page_pageobject.class);
		switch (type) {

			case "text":
				WebElement elementtext = driver
						.findElement(By.xpath("(//*[@id='addNewCompany']//*[normalize-space(text())='" + filedname
								+ "']//following::input[1])[1]"));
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
						elementtext.sendKeys("987654321");
						testcase.log(Status.INFO, "Entered phone number  value in " + filedname + " field");
						break;
					case "1":
						elementtext.sendKeys("AutomationText");
						testcase.log(Status.INFO, "Entered text  value in " + filedname + " field");
						break;
					case "6":
						elementtext.sendKeys("blindmatrix.com");
						testcase.log(Status.INFO, "Entered text  value in " + filedname + " field");
						break;
						
						
						
					default:
						elementtext.sendKeys("Automation text");
				}
				break;

			case "picklist":

				WebElement elementpicklist = driver
						.findElement(
								By.xpath("//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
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
				WebElement elementradio = driver
						.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementradio);
				elementradio.click();

				testcase.log(Status.INFO, "Selected radio button in " + filedname + " field");

				break;
				
				
			case "Currency":
				WebElement elementcurrency = driver
						.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::select[1]"));
				Select selectcurrency = new Select(elementcurrency);
				
				String currency=selectcurrency.getFirstSelectedOption().getText();
				
				testcase.log(Status.INFO, "Current currency selected in " + filedname + " field is: " + currency);

//				testcase.log(Status.INFO, "Selected radio button in " + filedname + " field");

				break;

			case "date":
				WebElement elementdate = driver
						.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementdate);

				elementdate.click();
				Thread.sleep(2000);
				WebElement selectdate=null;
				
				
				try {
					 selectdate = driver.findElement(By.xpath(
							"//*[@class='igx-calendar__date igx-calendar__date--current igx-calendar__date--single ng-star-inserted']"));

					selectdate.click();
				} catch (Exception e) {
					Actions actions = new Actions(driver);
					actions.sendKeys(Keys.ARROW_RIGHT).sendKeys(Keys.ENTER).perform();
				}
				
				
				

				testcase.log(Status.INFO, "Selected date in " + filedname + " field");

				break;

			case "checkbox":
				WebElement elementcheckbox = driver
						.findElement(By.xpath("//*[normalize-space(text())='" + filedname + "']//following::input[1]"));
				js.executeScript("arguments[0].scrollIntoView(true);", elementcheckbox);
				elementcheckbox.click();

				testcase.log(Status.INFO, "Checked checkbox in " + filedname + " field");

				break;

			case "multiple_select":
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
						.findElement(
								By.xpath("//*[normalize-space(text())='" + filedname + "']//following::textarea[1]"));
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

	private static void openAddAccountMenu(WebDriverWait wait, Account_pageobject page) {
		// Primary: use page objects with robust click
		try {
			wait.until(ExpectedConditions.visibilityOf(page.addbtn));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", page.addbtn);
			safeClick(wait, page.addbtn);
			wait.until(ExpectedConditions.visibilityOf(page.accountbtn));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
					page.accountbtn);
			safeClick(wait, page.accountbtn);
			return;
		} catch (Exception ignore) {

			wait.until(ExpectedConditions.visibilityOf(page.addbtn));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", page.addbtn);
			safeClick(wait, page.addbtn);
			wait.until(ExpectedConditions.visibilityOf(page.accountbtn2));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
					page.accountbtn2);
			safeClick(wait, page.accountbtn2);
			return;

		}

	}

	public static void Edit_Account(ITestContext context) throws Exception {

		Account_pageobject page = PageFactory.initElements(driver, Account_pageobject.class);
		testcase = extents.createTest("Edit_Account");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Actions action = new Actions(driver);

		page.accountpage.click();
		testcase.log(Status.INFO, "Clicked on account page");
		wait.until(ExpectedConditions.visibilityOf(page.accountheading));

		String heading = page.accountheading.getText();
		// System.out.println("Heading is: " + heading);
		if (heading.equals("Accounts")) {
			// System.out.println("On the correct page");
			testcase.log(Status.PASS, "On the correct page");

		} else {
			// System.out.println("Not on the correct page");
			testcase.log(Status.FAIL, "Not on the correct page");
		}

		String env = ConfigReader.get("environment").toUpperCase();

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

		//
		// File f2 = new File("src\\main\\resources\\Existingdataes.properties");
		// FileInputStream fis2 = new FileInputStream(f2);
		// Properties prop5 = new Properties();
		// prop5.load(fis2);
		//

		wait.until(ExpectedConditions.visibilityOf(page.companycolumn));
		wait.until(ExpectedConditions.elementToBeClickable(page.companycolumn));
		// Search for the company name
		String companyname = page.companycolumn.getText();
		// System.out.println("Company name found in list: " + companyname);
		if (companyname.equals(propenv.getProperty("companyname"))) {
			// System.out.println("Company name matches: " + companyname);
			testcase.log(Status.PASS, "Company name matches: " + companyname);

		} else {
			// System.out.println("Company name does not match. Expected: " +
			// prop5.getProperty("companyname")
			// + ", Found: " + companyname);
			testcase.log(Status.FAIL, "Company name does not match. Expected: " + propenv.getProperty("companyname")
					+ ", Found: " + companyname);
		}

		try {
			testcase.log(Status.INFO, "Clicked on company name");
			wait.until(ExpectedConditions.elementToBeClickable(page.companycolumn)).click();
		} catch (Exception e) {
			wait.until(ExpectedConditions.visibilityOf(page.Accountrefcolumn));
			wait.until(ExpectedConditions.elementToBeClickable(page.Accountrefcolumn)).click();
			testcase.log(Status.INFO, "Clicked on account ref column");
			try {
				wait.until(ExpectedConditions.elementToBeClickable(page.Commonfirstcolumn)).click();
				testcase.log(Status.INFO, "Clicked on company name");
			} catch (Exception e2) {
				Thread.sleep(2000);
				action.moveToElement(page.Commonfirstcolumn).click().perform();
				testcase.log(Status.INFO, "Clicked on company name");
			}
		}

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(page.Accountsidemenu));
		wait.until(ExpectedConditions.elementToBeClickable(page.Accountsidemenu)).click();
		
		
		
		
		
		
		
		
		
		
		try {
			wait.until(ExpectedConditions.visibilityOf(page.accountref));
			wait.until(ExpectedConditions.elementToBeClickable(page.accountref)).click();
			page.accountref.sendKeys("BM");
			testcase.log(Status.INFO, "Edited account ref");
		} catch (Exception e) {

			Thread.sleep(2000);
			action.moveToElement(page.accountref).click().sendKeys("BM").perform();
			testcase.log(Status.INFO, "Edited account ref");
		}

		wait.until(ExpectedConditions.visibilityOf(page.accounteditbutton));
		wait.until(ExpectedConditions.elementToBeClickable(page.accounteditbutton)).click();
		testcase.log(Status.INFO, "Clicked on account ref edit button");

		wait.until(ExpectedConditions.visibilityOf(page.accountref));
		String updatedAccountRef = page.accountref.getAttribute("value");

		propenv.setProperty("accountref", updatedAccountRef);

		testcase.log(Status.INFO, "Clicked on edit save button");
		try {

			wait.until(ExpectedConditions.visibilityOf(page.accountsaveedit));
			wait.until(ExpectedConditions.elementToBeClickable(page.accountsaveedit));
			page.accountsaveedit.click();
		} catch (Exception e) {
			Thread.sleep(2000);
			page.accountsaveedit.click();
		}

		
		captureToastAndScreenshot("Accout ref edited successfully");
		

		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop.cdk-overlay-backdrop-showing")));
		wait.until(ExpectedConditions.visibilityOf(page.accountcompanyname));
		Thread.sleep(2000);
		page.accountcompanyname.click();
		page.accountcompanyname.sendKeys(" Blind");
		testcase.log(Status.INFO, "Edited company name");

		String updatedCompanyName = page.accountcompanyname.getAttribute("value");
		propenv.setProperty("companyname", updatedCompanyName);

		String updatedCompanyName2 = page.accountcompanyname.getAttribute("value");
		if (updatedCompanyName2.equals(propenv.getProperty("companyname"))) {
			// System.out.println("Company name updated successfully: " +
			// updatedCompanyName2);
			testcase.log(Status.PASS, "Company name updated successfully: " + updatedCompanyName2);
		} else {
			// System.out.println("Company name update failed. Expected: " +
			// prop5.getProperty("companyname") + ", Found: "+ updatedCompanyName2);
			testcase.log(Status.FAIL, "Company name update failed. Expected: " + propenv.getProperty("companyname")
					+ ", Found: " + updatedCompanyName2);
		}

		String updatedAccountRef2 = page.accountref.getAttribute("value");
		if (updatedAccountRef2.equals(propenv.getProperty("accountref"))) {
			// System.out.println("Account ref updated successfully: " +
			// updatedAccountRef2);
			testcase.log(Status.PASS, "Account ref updated successfully: " + updatedAccountRef2);
		} else {
			// System.out.println("Account ref update failed. Expected: " +
			// prop5.getProperty("accountref") + ", Found: "
			// + updatedAccountRef2);
			testcase.log(Status.FAIL, "Account ref update failed. Expected: " + propenv.getProperty("accountref")
					+ ", Found: " + updatedAccountRef2);
		}

		wait.until(ExpectedConditions.visibilityOf(page.editsavebtn));
		wait.until(ExpectedConditions.elementToBeClickable(page.editsavebtn)).click();


		
		captureToastAndScreenshot("Accout ref edited successfully");

		
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(page.Accountsidemenu));
		wait.until(ExpectedConditions.elementToBeClickable(page.Accountsidemenu)).click();
		
		Thread.sleep(2000);
Select selectaccount = new Select(page.accounttypeselected);

		String Phone = page.phone.getAttribute("value");
		String Email = page.email.getAttribute("value");
		String Address1 = page.Address1.getAttribute("value");
		String Address2 = page.Address2.getAttribute("value");
		String Accouttype=selectaccount.getFirstSelectedOption().getText();
		
		String City = page.City.getAttribute("value");
		String Zipcode = page.accountzipcode.getAttribute("value");


		propenv.setProperty("accountphoneno", Phone);
		propenv.setProperty("accountemail", Email);
		propenv.setProperty("accountaddress1", Address1);
		propenv.setProperty("accountaddress2", Address2);
		propenv.setProperty("accountcity", City);
		propenv.setProperty("accountzipcode", Zipcode);
		propenv.setProperty("accounttype", Accouttype);
		
		
		
		
		
		
		
		
		// Save updated properties
		FileOutputStream outputStream3 = new FileOutputStream(fenv);
		propenv.store(outputStream3, propenv.getProperty(""));
		outputStream3.close();

		try {
			wait.until(ExpectedConditions.visibilityOf(page.afteraccounteditheading));
			wait.until(ExpectedConditions.elementToBeClickable(page.afteraccounteditheading));
			page.afteraccounteditheading.click();
		} catch (Exception e) {
			Thread.sleep(2000);
			action.moveToElement(page.afteraccounteditheading).click().perform();
		}

	}

	public static void Click_view_account_button() throws InterruptedException, IOException {
		Account_pageobject page = PageFactory.initElements(driver, Account_pageobject.class);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		testcase = extents.createTest("Click view account button and verify the company name and account ref");
		PageFactory.initElements(driver, Account_pageobject.class);
        Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(page.Commonfirstcolumn));

		wait.until(ExpectedConditions.visibilityOf(page.threedot));

		wait.until(ExpectedConditions.elementToBeClickable(page.threedot)).click();
		testcase.log(Status.INFO, "Clicked on three dot");

		wait.until(ExpectedConditions.visibilityOf(page.viewaccountbtn));
		wait.until(ExpectedConditions.elementToBeClickable(page.viewaccountbtn)).click();

		testcase.log(Status.INFO, "Clicked on view account button");

		// File f2 = new File("src\\main\\resources\\Existingdataes.properties");
		// FileInputStream fis2 = new FileInputStream(f2);
		// Properties prop5 = new Properties();
		// prop5.load(fis2);

		// Verify company name and account ref
		
		
		wait.until(ExpectedConditions.visibilityOf(page.Accountsidemenu));
		wait.until(ExpectedConditions.elementToBeClickable(page.Accountsidemenu)).click();
		
		Thread.sleep(2000);
		
		
		
		
		
		
		
		try {
			wait.until(ExpectedConditions.visibilityOf(page.accountcompanyname));
			wait.until(ExpectedConditions.visibilityOf(page.accountref));
			
		} catch (Exception e) {
			Thread.sleep(2000);
			
		}

		String actcompanyname = page.accountcompanyname.getAttribute("value");

		if (companyname.equals(actcompanyname)) {

			testcase.log(Status.PASS, "Company name matched: " + actcompanyname);
		} else {

			testcase.log(Status.FAIL, "Company name not matched exp: " + companyname + " act: " + actcompanyname);
		}

		String actaccountref = page.accountref.getAttribute("value");

		if (accountref.equalsIgnoreCase(actaccountref)) {

			testcase.log(Status.PASS, "Account ref matched: " + actaccountref);
		} else {

			testcase.log(Status.FAIL, "Account ref not matched exp: " + accountref + " act: " + actaccountref);
		}

		String screenshotPath = captureScreenshot(driver, "account view page");
		testcase.pass("Added account page", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());



		
       Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.pricingtag));
			wait.until(ExpectedConditions.elementToBeClickable(page.pricingtag)).click();
			testcase.log(Status.INFO, "Clicked on pricing tag");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(page.pricingtag));
			wait.until(ExpectedConditions.elementToBeClickable(page.pricingtag)).click();
			testcase.log(Status.INFO, "Clicked on pricing tag");		}
		
Thread.sleep(6000);
wait.until(ExpectedConditions.visibilityOf(page.specificvatlabel));
//Step 1: Click checkbox ONCE if not already selected
		wait.until(ExpectedConditions.visibilityOf(page.vatratecheckbox));
		if (!page.vatratecheckbox.isSelected()) {
		    js.executeScript("arguments[0].click();", page.vatratecheckbox);
		    Thread.sleep(3000);
		    testcase.log(Status.INFO, "Clicked vat rate checkbox");
		} else {
		    testcase.log(Status.INFO, "Vat rate checkbox already selected");
		}

		// Step 2: Wait for field to be enabled after checkbox selected
		wait.until(ExpectedConditions.elementToBeClickable(page.VatRatetext));
		Thread.sleep(500);

		// Step 3: Retry loop — only for value entry
		int maxAttempts = 5;
		boolean vatEntered = false;

		for (int attempt = 1; attempt <= maxAttempts; attempt++) {
		    try {
		        page.VatRatetext.click();
		        page.VatRatetext.clear();
		        Thread.sleep(300);
		        page.VatRatetext.sendKeys("5.2");
		        Thread.sleep(500);

		        // Check if value actually got entered
		        String enteredValue = page.VatRatetext.getAttribute("value");
		        if (enteredValue != null && !enteredValue.trim().isEmpty()) {
		            testcase.log(Status.PASS, "VAT rate entered: " + enteredValue + " | Attempt: " + attempt);
		            System.out.println("VAT rate entered: " + enteredValue + " on attempt " + attempt);
		            vatEntered = true;
		            break;
		        } else {
		            testcase.log(Status.INFO, "Attempt " + attempt + ": Value empty, retrying...");
		            Thread.sleep(500);
		        }
		    } catch (Exception e) {
		        testcase.log(Status.INFO, "Attempt " + attempt + ": Exception — ");
		        Thread.sleep(500);
		    }
		}

		if (!vatEntered) {
		    testcase.log(Status.FAIL, "VAT rate could not be entered after " + maxAttempts + " attempts");
		}
		Thread.sleep(4000);

		
		
//		wait.until(ExpectedConditions.visibilityOf(page.VatRatetext));
//		wait.until(ExpectedConditions.elementToBeClickable(page.VatRatetext)).click();
//		page.vatratecheckbox.sendKeys("20");
//
//		testcase.log(Status.INFO, "Entered vat rate");

		
		try {
			wait.until(ExpectedConditions.visibilityOf(page.delevrycost));
			wait.until(ExpectedConditions.elementToBeClickable(page.delevrycost));
			page.delevrycost.click();
			page.delevrycost.sendKeys("125.65");
		
			

		} catch (Exception e) {
			
			
			try {
				Thread.sleep(2000);
				page.delevrycost.click();
				page.delevrycost.sendKeys("125.65");
			} catch (Exception e2) {
				Thread.sleep(2000);
				page.delevrycost.click();
				page.delevrycost.sendKeys("125.65");
			}
		}
		Thread.sleep(1000);
		try {
			wait.until(ExpectedConditions.visibilityOf(page.pricingtag));
			wait.until(ExpectedConditions.elementToBeClickable(page.pricingtag)).click();
			testcase.log(Status.INFO, "Clicked on pricing tag");
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(page.pricingtag));
			wait.until(ExpectedConditions.elementToBeClickable(page.pricingtag)).click();
			testcase.log(Status.INFO, "Clicked on pricing tag");		}

		testcase.log(Status.INFO, "Entered delivery cost value in delivery cost text field ");

		Thread.sleep(2000);
		
		try {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.visibilityOf(page.accounttag));
			wait.until(ExpectedConditions.elementToBeClickable(page.accounttag)).click();
		} catch (Exception e) {
			Thread.sleep(5000);
			wait.until(ExpectedConditions.visibilityOf(page.accounttag));
			wait.until(ExpectedConditions.elementToBeClickable(page.accounttag)).click();
		}
	

		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.visibilityOf(page.editcancelbtn));
			wait.until(ExpectedConditions.elementToBeClickable(page.editcancelbtn)).click();
			testcase.log(Status.INFO, "Clicked on view account cancel button");
		} catch (Exception e) {
			Thread.sleep(2000);
			page.editcancelbtn.click();
		}

	}

	private static void clickAvoidingIntercept(WebDriverWait wait, WebElement element) {

		wait.until(ExpectedConditions.visibilityOf(element));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();

	}

	private static void safeClick(WebDriverWait wait, WebElement element) {

		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		return;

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

	private static void scrollIntoViewByText(String text) {
		try {
			WebElement el = driver.findElement(By.xpath("//*[normalize-space(text())='" + text + "']"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
		} catch (Exception ignore) {
		}
	}

	// Non-fatal: try to capture a toast/snackbar error message if it shows up
	private static String waitForErrorToastIfAny(long timeoutMs) {
		long end = System.currentTimeMillis() + timeoutMs;
		while (System.currentTimeMillis() < end) {
			try {
				// Common selectors: mat-snack-bar, toast, alert banners
				WebElement toast = null;
				try {
					toast = driver.findElement(
							By.cssSelector(".mat-snack-bar-container, .toast, .alert, .bm-toast, .bm-alert"));
				} catch (Exception ignore) {
				}
				if (toast != null && toast.isDisplayed()) {
					String text = toast.getText();
					if (text != null && !text.trim().isEmpty())
						return text.trim();
				}
				// Specific inline banner near dialog header (like screenshot)
				try {
					WebElement inline = driver.findElement(By.xpath(
							"(//div[contains(@class,'tab-footer') or contains(@class,'dialog') or contains(@class,'header')]/following::*[contains(.,'Error') or contains(.,'exists')])[1]"));
					if (inline != null && inline.isDisplayed()) {
						String text = inline.getText();
						if (text != null && !text.trim().isEmpty())
							return text.trim();
					}
				} catch (Exception ignore) {
				}
				Thread.sleep(200);
			} catch (InterruptedException ie) {
				Thread.currentThread().interrupt();
				break;
			}
		}
		return null;
	}

	private static String bumpTrailingNumber(String s) {
		String base = s.replaceAll("\\d+$", "");
		String digits = s.substring(base.length());
		int n = digits.isEmpty() ? 0 : Integer.parseInt(digits);
		return base + String.format("%02d", n + 1);
	}
}
