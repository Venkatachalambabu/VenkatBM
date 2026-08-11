package Add_Product_tax;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;
import Steps_Execution.Executions;

public class Add_product_tax_and_edit extends login_the_page {

	public static String taxdisplay;
	public static String taxpercentage;
	public static String description;
	public static String standardtaxdisplay;


	public static void go_setting_page() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Product_tax_pageobject.class);
		Thread.sleep(5000);
		testcase = extents.createTest("Add standard tax and check the funtions");

		File f = new File("src//main//resources//Add_tax.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);

		taxdisplay = prop2.getProperty("Taxdisplayname");
		standardtaxdisplay = prop2.getProperty("Standardtax");
		taxpercentage = prop2.getProperty("taxpercentage");
		description = prop2.getProperty("description");

		Actions actions = new Actions(driver);
		String oldwindow = driver.getWindowHandle();
		actions.moveToElement(Product_tax_pageobject.settings).click(Product_tax_pageobject.settings).build().perform();
		Thread.sleep(3000);
		testcase.log(Status.INFO, "Open setting page");
		Set<String> Allwindows = driver.getWindowHandles();
		Iterator<String> W = Allwindows.iterator();

		while (W.hasNext()) {
			String newwindow = W.next();
			driver.switchTo().window(newwindow);

		}
		Thread.sleep(5000);

		actions.moveToElement(Product_tax_pageobject.invoicetax).click(Product_tax_pageobject.invoicetax).build()
				.perform();
		Thread.sleep(2000);

		if (Product_tax_pageobject.standardtax.isDisplayed()) {
			testcase.log(Status.PASS, "invoice & Tax page opened without error");
		} else {
			testcase.log(Status.PASS, "invoice & Tax page Not opened ");
		}

	}

	public static void add_new_product_tax() throws InterruptedException, IOException {

		File f = new File("src//main//resources//Add_tax.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);

		PageFactory.initElements(driver, Product_tax_pageobject.class);

		Product_tax_pageobject.addnewtaxrate.click();
		Thread.sleep(3000);
		testcase.log(Status.INFO, "Click add new tax rate button");

		if (Product_tax_pageobject.addheading.isDisplayed()) {
			testcase.log(Status.PASS,
					"Add standard page open succesfully->Heading-" + Product_tax_pageobject.addheading.getText());
		} else {
			testcase.log(Status.FAIL, "Not able to add standard tax");

		}

		Product_tax_pageobject.taxdispalayname.sendKeys(prop2.getProperty("Taxdisplayname"));
		testcase.log(Status.INFO, "Add new tax");

		String productnamenumber = prop2.getProperty("Taxdisplayname").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(productnamenumber);
		nameInt++;
		String nameplus = prop2.getProperty("Taxdisplayname").replaceAll("[0-9]", "") + String.format("%02d", nameInt);
		System.out.println(nameplus);
		prop2.setProperty("Taxdisplayname", nameplus);

		Product_tax_pageobject.taxpercentage.sendKeys(prop2.getProperty("taxpercentage"));
		testcase.log(Status.INFO, "Enter tax percentage");
		Product_tax_pageobject.desciption.sendKeys(prop2.getProperty("description"));
		testcase.log(Status.INFO, "Enter Description");
		Product_tax_pageobject.savebtn.click();
		testcase.log(Status.INFO, "Click the save button");
		Thread.sleep(1000);

		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));

			testcase.log(Status.PASS, "✅ Success message is displayed!");
			String successmessage = Product_tax_pageobject.Successmessage.getText();

			System.out.println("✅ Success message is displayed!-----" + successmessage);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Success message did not appear within 2 seconds.");
			System.out.println("❌ Success message did not appear within 2 seconds.");
		}
		Thread.sleep(3000);
		FileOutputStream outputStream = new FileOutputStream(f);
		prop2.store(outputStream, prop2.getProperty(""));
		outputStream.close();

	}

	public static void Add_new_standardtax() throws IOException, InterruptedException {
		File f = new File("src//main//resources//Add_tax.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);
		testcase.log(Status.INFO, "Add The default standard tax");
		PageFactory.initElements(driver, Product_tax_pageobject.class);

		Product_tax_pageobject.addnewtaxrate.click();
		testcase.log(Status.INFO, "Click add new tax rate button");

		Thread.sleep(3000);
		Product_tax_pageobject.taxdispalayname.sendKeys(prop2.getProperty("Standardtax"));
		testcase.log(Status.INFO, "Enter tax standard tax");
		Product_tax_pageobject.taxpercentage.sendKeys(prop2.getProperty("Standardpercentage"));
		testcase.log(Status.INFO, "Enter tax standard percentage");
		Product_tax_pageobject.desciption.sendKeys(prop2.getProperty("Standarddescription"));
		testcase.log(Status.INFO, "Enter standard description");
		Product_tax_pageobject.defaultbtn.click();
		testcase.log(Status.INFO, "Click default toggle button");
		Product_tax_pageobject.savebtn.click();
		testcase.log(Status.INFO, "Click Save button");

		Thread.sleep(1000);

		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));

			testcase.log(Status.PASS, "✅ Success message is displayed!");
			String successmessage = Product_tax_pageobject.Successmessage.getText();

			System.out.println("✅ Success message is displayed!-----" + successmessage);
		} catch (Exception e) {
			testcase.log(Status.FAIL, "❌ Success message did not appear within 2 seconds.");
			System.out.println("❌ Success message did not appear within 2 seconds.");
		}

		Thread.sleep(3000);
	}

	public static void check_standard_tax_availablity() throws IOException, InterruptedException {
		PageFactory.initElements(driver, Product_tax_pageobject.class);
		File f = new File("src//main//resources//Add_tax.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);
		testcase.log(Status.INFO, "Check the defualt testing standard tax availablity");

		Product_tax_pageobject.Searchtax.sendKeys("Standard");
		testcase.log(Status.INFO, "Enter the standard in tax display name search box");
		Thread.sleep(3000);
		testcase.log(Status.INFO, "Check standard display tax showing or not");
		try {
			if (Product_tax_pageobject.standardtaxdisplay.isDisplayed()) {

				System.out.println("Already standard tax added or availble");

				testcase.log(Status.INFO, "Already standard tax added or available");

			}
		} catch (NoSuchElementException e) {
			testcase.log(Status.INFO, "standard display tax Not avialable ");

			Add_new_standardtax();
			testcase.log(Status.INFO, "standard display tax Not avialable ");
			System.out.println("Succesfully added new standard displayed tax");

		}

	}

	public static void if_default_is_on_while_adding_then_it_should_shows_in_views_after_add_tax()
			throws InterruptedException {
		Thread.sleep(1000);
		testcase.log(Status.INFO, "Check default is on while adding then it should in views after add tax");
		String addedvat = "//*[text()=' " + standardtaxdisplay + " ']";
		WebElement selectproduct = driver.findElement(By.xpath(addedvat));

		if (selectproduct.isDisplayed()) {
			System.out.println("successfully standard tax added");
			testcase.log(Status.PASS, "successfully standard tax added it's displayed");

		} else {
			System.out.println("####Vat not added");
			testcase.log(Status.FAIL, "####Vat not added error");
		}

		String defaulttoggle = "//*[text()=' " + standardtaxdisplay
				+ " ']//ancestor::div[1]//following-sibling::div[2]/app-taxtogglebtn/div/label/div";
		WebElement defaulttogglebtn = driver.findElement(By.xpath(defaulttoggle));

		if (defaulttogglebtn.isEnabled()) {
			System.out.println("Toggle button enabled");
			testcase.log(Status.PASS, "Toggle button enabled");

		} else {
			System.out.println("###Toggle button is not enabled");
			testcase.log(Status.FAIL, "###Toggle button is not enabled");

		}
		Thread.sleep(1000);

	}

	public static void check_mandatory_is_working_or_not_while_adding() throws InterruptedException {
		PageFactory.initElements(driver, Product_tax_pageobject.class);
		Thread.sleep(6000);
		testcase.log(Status.INFO, "check mandatory is working or not while adding");
		try {
			Actions action = new Actions(driver);
			action.moveToElement(Product_tax_pageobject.addnewtaxrate).click(Product_tax_pageobject.addnewtaxrate)
					.build().perform();
		} catch (Throwable e) {
			Product_tax_pageobject.addnewtaxrate.click();
		}

		Thread.sleep(2000);

		Product_tax_pageobject.savebtn.click();

		Thread.sleep(1000);

		if (Product_tax_pageobject.taxdispalaynameerrormsg.isDisplayed()) {
			String taxdispalaynameerrormsg = Product_tax_pageobject.taxdispalaynameerrormsg.getText();
			testcase.log(Status.PASS, "Successfully error msg came in tax display name:" + taxdispalaynameerrormsg);
			System.out.println("Successfully error msg came:" + taxdispalaynameerrormsg);
		} else {
			testcase.log(Status.FAIL, "****Successfully error msg not came");
			System.out.println("****Successfully error msg not came");
		}

		if (Product_tax_pageobject.taxpercentageerrormsg.isDisplayed()) {
			String taxpercentageerrormsg = Product_tax_pageobject.taxpercentageerrormsg.getText();
			testcase.log(Status.PASS, "taxpercentageerrormsg Successfully error msg came:" + taxpercentageerrormsg);
			System.out.println("taxpercentageerrormsg Successfully error msg came:" + taxpercentageerrormsg);
		} else {
			System.out.println("****Successfully error msg not came");
			testcase.log(Status.FAIL, "****Successfully error msg not came");
		}

		Product_tax_pageobject.cancelbutton.click();
		testcase.log(Status.PASS, "Error message successfully checked");
		Thread.sleep(1000);
	}

	public static void set_the_default_tax_in_company_settings() throws InterruptedException {
		PageFactory.initElements(driver, Product_tax_pageobject.class);
		String oldwindow = driver.getWindowHandle();
		Product_tax_pageobject.settings.click();

		Thread.sleep(3000);
		Set<String> Allwindows = driver.getWindowHandles();
		Iterator<String> W = Allwindows.iterator();

		while (W.hasNext()) {
			String newwindow = W.next();
			driver.switchTo().window(newwindow);

		}

		Thread.sleep(1000);

		Product_tax_pageobject.compnayprofile.click();
		Thread.sleep(2000);

		Select taxselect = new Select(Product_tax_pageobject.defaultsalestax);
		taxselect.selectByVisibleText("Standard Tax");
		Thread.sleep(2000);
		Product_tax_pageobject.savecompanyprofile.click();

	}

	public static void go_and_check_in_order_form() throws InterruptedException {

		Thread.sleep(2000);

		driver.navigate().to("https://curtainmatrix.co.uk/finaltesting/job/edit/573");

		PageFactory.initElements(driver, Product_tax_pageobject.class);

		try {
			Actions actions = new Actions(driver);
			actions.moveToElement(Product_tax_pageobject.selectproduct).build().perform();
			Thread.sleep(1000);
			actions.moveToElement(Product_tax_pageobject.searchfield)
					.sendKeys(Product_tax_pageobject.searchfield, "Rollers -Blind Fabrics(Automation Don't Modify)")
					.build().perform();
			actions.moveToElement(Product_tax_pageobject.selectnewproduct)
					.click(Product_tax_pageobject.selectnewproduct).build().perform();

		} catch (Throwable e) {
			Thread.sleep(1000);
			Actions actions = new Actions(driver);
			actions.moveToElement(Product_tax_pageobject.selectproduct).build().perform();
			Thread.sleep(2000);
			actions.moveToElement(Product_tax_pageobject.searchfield)
					.sendKeys(Product_tax_pageobject.searchfield, "Rollers -Blind Fabrics(Automation Don't Modify)")
					.build().perform();
			actions.moveToElement(Product_tax_pageobject.selectnewproduct)
					.click(Product_tax_pageobject.selectnewproduct).build().perform();

		}

		Thread.sleep(3000);

		Select select = new Select(Product_tax_pageobject.salestax);
		String salestax = select.getFirstSelectedOption().getText();

		System.out.println(salestax);

	}

	public static void copy_the_tax_through_copy_icon_from_row_in_views_and_it_should_comes_with_original_tax_vales()
			throws InterruptedException, IOException {
		Thread.sleep(2000);
		String oldwindow = driver.getWindowHandle();
		driver.navigate().to("https://curtainmatrix.co.uk/finaltesting/settings/company-settings/invoice_tax");

		Thread.sleep(3000);
		try {
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (NoAlertPresentException ignore) {

		}

		Thread.sleep(3000);

		Set<String> Allwindows = driver.getWindowHandles();
		Iterator<String> W = Allwindows.iterator();

		while (W.hasNext()) {
			String newwindow = W.next();
			driver.switchTo().window(newwindow);

		}

		String copyelementxpath = "//*[text()=' " + taxdisplay + " ']//ancestor::div[1]//following-sibling::div[3]";

		String copyiconxpath = "//*[text()=' " + taxdisplay
				+ " ']//ancestor::div[1]//following-sibling::div[3]/app-standardtaxcopydelete/label/span[1]/i";

		WebElement copyelement = driver.findElement(By.xpath(copyelementxpath));
		WebElement copyicon = driver.findElement(By.xpath(copyiconxpath));

		Actions action = new Actions(driver);
		action.moveToElement(copyelement).moveToElement(copyicon).click(copyicon).build().perform();

		Thread.sleep(2000);
		PageFactory.initElements(driver, Product_tax_pageobject.class);

		String x = Product_tax_pageobject.taxpercentage.getAttribute("value"); // for decimal remove

		Assert.assertEquals(taxdisplay, Product_tax_pageobject.taxdispalayname.getAttribute("value"),
				"Correct Dispaly tax show");
		Assert.assertEquals(taxpercentage, x.replaceAll("\\.\\d+$", ""), "Correct Tax percentage show");
		Assert.assertEquals(description, Product_tax_pageobject.desciption.getAttribute("value"),
				"Correct Tax percentage show");

	}

	public static void delete_the_tax_through_delete_icon_from_row_in_views() throws InterruptedException {
		Thread.sleep(3000);

		String deleteelementxpath = "//*[text()=' " + taxdisplay + " ']//ancestor::div[1]//following-sibling::div[3]";

		String deleteiconxpath = "//*[text()=' " + taxdisplay
				+ " ']//ancestor::div[1]//following-sibling::div[3]/app-standardtaxcopydelete/label/span[2]/i";

		WebElement deleteelement = driver.findElement(By.xpath(deleteelementxpath));
		WebElement deleteicon = driver.findElement(By.xpath(deleteiconxpath));

		Actions action = new Actions(driver);
		action.moveToElement(deleteelement).moveToElement(deleteicon).click(deleteicon).build().perform();

		Thread.sleep(2000);

		PageFactory.initElements(driver, Product_tax_pageobject.class);

		try {
			Product_tax_pageobject.deletewarningokbtn.click();
			Thread.sleep(2000);
		} catch (Throwable e) {

			Actions action2 = new Actions(driver);
			action2.moveToElement(deleteelement).moveToElement(deleteicon).click(deleteicon).build().perform();
			Product_tax_pageobject.deletewarningokbtn.click();

			Thread.sleep(1000);
			
	

		}
		
		
		
		
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));

			testcase.log(Status.PASS, "✅ Delete Success message is displayed!");
			
			WebElement Messageelement=driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]"));
			
			
			String successmessage = Messageelement.getText();

			System.out.println("✅ Delete Success message is displayed!-----" + successmessage);
		} catch (Exception e1) {
			testcase.log(Status.FAIL, "❌ Delete Success message did not appear within 2 seconds.");
			System.out.println("❌ Success message did not appear within 2 seconds.");
		}
		Thread.sleep(2000);

		try {
			String addedvat = "//*[text()=' " + taxdisplay + " ']";
			WebElement selectproduct = driver.findElement(By.xpath(addedvat));

		} catch (Throwable e) {
			System.out.println("successfully deleted");
		}

		Thread.sleep(2000);

	}

}
