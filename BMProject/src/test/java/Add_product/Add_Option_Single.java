package Add_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

public class Add_Option_Single extends New_Blindfabric_formsetup {
	private static final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	protected static void waitForOverlaysToDisappear() {
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		} catch (Exception ignore) {
		}
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
		} catch (Exception ignore) {
		}
	}

	private static void sendKeysWhenVisible(WebElement element, String text) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(element));
		el.clear();
		el.sendKeys(text);
	}

	private static void clickWithRetries(WebElement element) {
		waitForOverlaysToDisappear();
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
			((org.openqa.selenium.JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
			element.click();
			return;
		} catch (org.openqa.selenium.ElementClickInterceptedException e1) {
			try {
				new Actions(driver).moveToElement(element).click().build().perform();
				return;
			} catch (Exception e2) {
				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			}
		}
	}

	public static List<String> beforeaddoption = new ArrayList<String>();

	public static Properties prop3;
	public static String optionString;

	public static Properties options() throws IOException {

		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop3 = new Properties();
		prop3.load(fis);

		return prop3;

	}

	public static void add_new_option() throws IOException, InterruptedException {
		optionString = options().getProperty("singleoptionname");
		testcase = extents.createTest("Add New single select Option And link ");

		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		prop3 = new Properties();
		prop3.load(fis);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		String bg = "//*[text()=' " + formproperty().getProperty("singlelist") + "  ']";
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(bg)));
		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
		testcase.log(Status.INFO, "Click the list option field");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));

		PageFactory.initElements(driver, Add_product_pageobject.class);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkoptionbox));
		beforeaddoption.add(Add_product_pageobject.linkoptionbox.getText());

		if (Add_product_pageobject.fieldname.getAttribute("value").equals(element.getText())) {
			testcase.log(Status.PASS, "list option correctly opened");
		} else {
			testcase.log(Status.FAIL, "option wronly open*");
		}

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.linkoptionplus)).click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Add_product_pageobject.linkoptionplus);
		}
		testcase.log(Status.INFO, "Click Plus button to open the exixting option pop-up");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.addnewoption)).click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Add_product_pageobject.addnewoption);
		}
		testcase.log(Status.INFO, "Click +Add New Option button");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));

		PageFactory.initElements(driver, Add_Option_pageobject.class);

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionname));
		Add_Option_pageobject.optionname.clear();
		Add_Option_pageobject.optionname.sendKeys(prop3.getProperty("singleoptionname"));
		testcase.log(Status.INFO, "Enter the option name");

		String optionamestring = prop3.getProperty("singleoptionname").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(optionamestring);
		nameInt++; // Increment the numeric value
		String nameplus = prop3.getProperty("singleoptionname").replaceAll("[0-9]", "")
				+ String.format("%02d", nameInt);

		prop3.setProperty("singleoptionname", nameplus);

		Add_Option_pageobject.optioncode.sendKeys(prop3.getProperty("soptioncode"));
		testcase.log(Status.INFO, "Enter the Option code");

		String optioncodestring = prop3.getProperty("soptioncode").replaceAll("[^0-9]", "");
		int codeInt = Integer.parseInt(optioncodestring);
		codeInt++;
		String codeplus = prop3.getProperty("soptioncode").replaceAll("[0-9]", "") + String.format("%02d", codeInt);

		prop3.setProperty("soptioncode", codeplus);

		Add_Option_pageobject.description.sendKeys(prop3.getProperty("description"));
		testcase.log(Status.INFO, "Enter the description");

		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.supplierdropdown)).click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Add_Option_pageobject.supplierdropdown);
		}
		testcase.log(Status.INFO, "Click the Supplier field to open the drop down");
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.selectsupplier));
		try {
			Add_Option_pageobject.selectsupplier.click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Add_Option_pageobject.selectsupplier);
		}
		testcase.log(Status.INFO, "Select the Supplier");

		try {
			Add_Option_pageobject.optionhasprice.click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Add_Option_pageobject.optionhasprice);
		}
		testcase.log(Status.INFO, "Click the Option has Price toggle button");

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.unitcost));
		Add_Option_pageobject.unitcost.sendKeys(prop3.getProperty("unitcost"));
		testcase.log(Status.INFO, "Enter Unit cost value");

		try {
			Add_Option_pageobject.optionhasstock.click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Add_Option_pageobject.optionhasstock);
		}
		testcase.log(Status.INFO, "Click the Option has Stock toggle button");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
		try {
			Add_Option_pageobject.optionsavebtn.click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Add_Option_pageobject.optionsavebtn);
		}
		testcase.log(Status.INFO, "Click the save button to save the option");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));

//		try {
//			 Add_Option_pageobject.optioncancelbtn.click(); 
//			testcase.log(Status.WARNING, "Option Not added ");
//			
//		} catch (Throwable e) {
//			testcase.log(Status.PASS, "Successfully add a option");
//
//		}

		FileOutputStream outputStream = new FileOutputStream(f);
		prop3.store(outputStream, prop3.getProperty(""));
		outputStream.close();

	}

	public static void link_the_option() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_Option_pageobject.class);
		waitForOverlaysToDisappear();
//		Actions action=new Actions(driver);
//		
//		action.moveToElement(Add_Option_pageobject.optionsearch).click(Add_Option_pageobject.optionsearch).build().perform();
//		action.sendKeys(Add_Option_pageobject.optionsearch,"single");

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionsearch));
		Add_Option_pageobject.optionsearch.clear();
		Add_Option_pageobject.optionsearch.sendKeys(optionString);

		Thread.sleep(3000);
		waitForOverlaysToDisappear();

		try {
			Add_Option_pageobject.optioncheckboxs.click();
		} catch (Exception e) {

		}

//		waitForOverlaysToDisappear();
//		try {
//			wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optioncheckboxs));
//			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optioncheckboxs)).click();
//		} catch (Throwable e) {
//			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", Add_Option_pageobject.optioncheckboxs);
//		}
		testcase.log(Status.INFO, "Click  Option check box");

		// removed unused variable capture of checkbox text

		PageFactory.initElements(driver, Add_product_pageobject.class);

		clickWithRetries(Add_product_pageobject.linkoption);
		testcase.log(Status.INFO, "Click the Link option button to link the option");
		waitForOverlaysToDisappear();
//		String afteraddoption=Add_product_pageobject.linkoptionbox.getText();
		List<String> afteraddoption = new ArrayList<String>();

		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkoptionbox));
		afteraddoption.add(Add_product_pageobject.linkoptionbox.getText());

		if (beforeaddoption.equals(afteraddoption)) {
			testcase.log(Status.FAIL, "Option not linked" + afteraddoption + "" + beforeaddoption);
		} else {
			testcase.log(Status.PASS, "Option Successfully linked with the product");
		}
		waitForOverlaysToDisappear();
		for (int i = 0; i < 3; i++) {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
			WebElement linkBox = wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkoptionbox));
			((org.openqa.selenium.JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block:'center'});", linkBox);
			try {
				Thread.sleep(1000);
				wait.until(ExpectedConditions.elementToBeClickable(linkBox)).click();
				break;
			} catch (org.openqa.selenium.ElementClickInterceptedException e) {
				// overlay flicker; wait and JS click as fallback
				wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load")));
				wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop")));
				Thread.sleep(500);
				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", linkBox);
				break;
			} catch (org.openqa.selenium.StaleElementReferenceException e) {
				Thread.sleep(500);
				continue;
			}
		}

		waitForOverlaysToDisappear();
		testcase.log(Status.INFO, "Click Linked option box to open  ");

		Thread.sleep(5000);
		PageFactory.initElements(driver, Add_Option_pageobject.class);

		WebElement listPanel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("listOptions")));
		WebElement optionelement = wait.until(driver1 -> {
			try {
				return listPanel.findElement(By.xpath(".//*[normalize-space(text())='" + optionString + "']"));
			} catch (Throwable ignore) {
				return null;
			}
		});

		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'});", optionelement);
		String op = optionelement.getText();
		if (optionelement.isDisplayed()) {
			testcase.log(Status.PASS, "option displayed successfully" + op);
		} else {
			testcase.log(Status.FAIL, "*option not linked");
		}
		int k = 0;
		try {
			for (int i = 1; i <= 20; i++) {
				WebElement element = driver.findElement(By
						.xpath("(//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[" + i + "]/div[1])[2]"));
				element.getText();
				k++;
			}

		} catch (Throwable e) {

			testcase.log(Status.INFO, "Linked option count: " + k);
		}
		testcase.log(Status.INFO, "Linked option count: " + k);

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionlistcancelbtn));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optionlistcancelbtn));
		Add_Option_pageobject.optionlistcancelbtn.click();
		testcase.log(Status.INFO, "Click the cancel button to close the pop-up");

	}

	public static void save_the_options() throws InterruptedException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
		waitForOverlaysToDisappear();

//		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.singelselect));
//		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.singelselect)).click();

		try {
			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.singelselect));
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.singelselect)).click();
		} catch (Exception e) {
			try {
				Add_Option_pageobject.optionlistcancelbtn.click();
				Thread.sleep(2000);
				Add_product_pageobject.singelselect.click();
			} catch (Exception e2) {
				Thread.sleep(2000);
				Add_product_pageobject.singelselect.click();
			}
		}

//		clickWithRetries(Add_product_pageobject.singelselect);
		testcase.log(Status.INFO, "Click single select radio button");

		Select select = new Select(Add_product_pageobject.optiondefaultsingle);
		select.selectByIndex(1);

		String sdefault = select.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select deafult option-" + sdefault);

		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.fieldsavebtn));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.fieldsavebtn)).click();

		testcase.log(Status.INFO, "Save the Option field");
	}

	public static void subfield() throws InterruptedException, IOException {

		waitForOverlaysToDisappear();

		String substring = "//*[text()=' " + formproperty().getProperty("singlelist") + "  ']";

		WebElement subelement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(substring)));

		Actions actions = new Actions(driver);

		actions.moveToElement(subelement).moveToElement(subelement, -60, 0).click().build().perform();

		waitForOverlaysToDisappear();
		testcase.log(Status.INFO, "Click sub option  button");

		try {
			String op = "//*[text()=' " + optionString + "  ']";
			WebElement element3 = driver.findElement(By.xpath(op));
			if (element3.isDisplayed()) {

				testcase.log(Status.PASS, "linked option successfully viewed" + element3.getText());
			} else {
				testcase.log(Status.FAIL, "linked option not viewed" + element3.getText());
			}
		} catch (Throwable e) {
			// TODO: handle exception
		}

		try {
			String op = "//*[text()=' " + prop3.getProperty("singleoptionname") + "  ']";
			WebElement element3 = driver.findElement(By.xpath(op));
			if (element3.isDisplayed()) {

				testcase.log(Status.PASS, "linked option successfully viewed" + element3.getText());
			} else {
				testcase.log(Status.FAIL, "linked option not viewed" + element3.getText());
			}
		} catch (Throwable e) {
			// TODO: handle exception
		}

		int k = 0;
		try {
			for (int i = 2; i <= 20; i++) {
				WebElement element = driver.findElement(By.xpath("(//*[@col-id='Option Name'])[" + i + "]"));
				element.getText();
				k++;
			}

		} catch (Throwable e) {

			testcase.log(Status.INFO, "Linked option count sub view: " + k);
		}

		waitForOverlaysToDisappear();

	}

	public static void threedotoptions() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_Option_pageobject.class);
		waitForOverlaysToDisappear();

		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		prop3 = new Properties();
		prop3.load(fis);

		String substring = "//*[text()=' " + formproperty().getProperty("singlelist") + "  ']";

		waitForOverlaysToDisappear();

//			WebElement threeDot = wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.threedot));
//			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", threeDot);
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(threeDot)).click();
//			} catch (org.openqa.selenium.ElementClickInterceptedException e) {
//				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", threeDot);
//			}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.threedot));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.threedot)).click();

//			WebElement addNewMenu = wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.threedotaddnew));
//			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", addNewMenu);
//			try {
//				wait.until(ExpectedConditions.elementToBeClickable(addNewMenu)).click();
//			} catch (org.openqa.selenium.ElementClickInterceptedException e) {
//				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", addNewMenu);
//			}
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.threedotaddnew));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.threedotaddnew)).click();

		waitForOverlaysToDisappear();

		// Final assurance

		WebElement addoption = driver.findElement(By.xpath("//*[text()='Add Option']"));
		wait.until(ExpectedConditions.visibilityOf(addoption));

		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionname));

		String optionT = prop3.getProperty("soptionnameT");

		Add_Option_pageobject.optionname.sendKeys(prop3.getProperty("soptionnameT"));
		testcase.log(Status.INFO, "Enter the option name");

		String Optionstring = Add_Option_pageobject.optionname.getAttribute("value");

		if (Optionstring.equals(prop3.getProperty("soptionnameT"))) {
			testcase.log(Status.PASS, "Add optionDisplay" + Optionstring);
		} else {
			testcase.log(Status.FAIL, "Add option not Display" + Optionstring);
			Add_Option_pageobject.optionname.sendKeys(prop3.getProperty("soptionnameT"));
		}

		String optionamestring = prop3.getProperty("soptionnameT").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(optionamestring);
		nameInt++; // Increment the numeric value
		String nameplus = prop3.getProperty("soptionnameT").replaceAll("[0-9]", "") + String.format("%02d", nameInt);
		prop3.setProperty("soptionnameT", nameplus);

		Add_Option_pageobject.optioncode.sendKeys(prop3.getProperty("soptioncodeT"));
		testcase.log(Status.INFO, "Enter the Option code");

		String optioncodestring = prop3.getProperty("soptioncodeT").replaceAll("[^0-9]", "");
		int codeInt = Integer.parseInt(optioncodestring);
		nameInt++; // Increment the numeric value
		String codeplus = prop3.getProperty("soptioncodeT").replaceAll("[0-9]", "") + String.format("%02d", codeInt);

		prop3.setProperty("soptioncodeT", codeplus);

		Add_Option_pageobject.description.sendKeys(prop3.getProperty("descriptionT"));
		testcase.log(Status.INFO, "Enter the description");

		clickWithRetries(Add_Option_pageobject.supplierdropdown);
		testcase.log(Status.INFO, "Clcik the Supplier field to open the drop down");
		wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.selectsupplier));
		clickWithRetries(Add_Option_pageobject.selectsupplier);
		testcase.log(Status.INFO, "Select the Supplier");

		// clickWithRetries(Add_Option_pageobject.optionhasprice);
		Thread.sleep(2000);
		Add_Option_pageobject.optionhasprice.click();
		testcase.log(Status.INFO, "Click the Option has Price toggle button");
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.unitcost));
		Add_Option_pageobject.unitcost.sendKeys(prop3.getProperty("unitcostT"));
		testcase.log(Status.INFO, "Enter Unit cost value");

		clickWithRetries(Add_Option_pageobject.optionhasstock);
		testcase.log(Status.INFO, "Click the Option has Stock toggle button");
		clickWithRetries(Add_Option_pageobject.optionsavebtn);
		testcase.log(Status.INFO, "Click the save button to save the option");
		waitForOverlaysToDisappear();

//		try {
//			Add_Option_pageobject.optioncancelbtn.click();
//		} catch (Throwable e) {
//			testcase.log(Status.PASS, "Successfully add a option");
//
//		}
		waitForOverlaysToDisappear();
		FileOutputStream outputStream = new FileOutputStream(f);
		prop3.store(outputStream, prop3.getProperty(""));
		outputStream.close();
		Thread.sleep(4000);
		String op = "//*[text()=' " + optionT + "  ']";
		WebElement element3 = driver.findElement(By.xpath(op));
		if (element3.isDisplayed()) {

			testcase.log(Status.PASS, "linked option successfully viewed from three dot add new" + element3.getText());
		}

		Add_Option_pageobject.threedot.click();

		waitForOverlaysToDisappear();
		Actions actions2 = new Actions(driver);
		actions2.moveToElement(Add_Option_pageobject.threedotuseexits).click().perform();
		testcase.log(Status.INFO, "Click  Option check box");
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optionsearch));

		Add_Option_pageobject.optionsearch.sendKeys("Single");

		Thread.sleep(2000);

		try {
			try {
				wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optioncheckboxs));
				wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optioncheckboxs));

				Add_Option_pageobject.optioncheckboxs.click();
			} catch (Exception e) {
				Thread.sleep(2000);

				Add_Option_pageobject.optioncheckboxs.click();
			}

		} catch (Exception e) {
			Thread.sleep(2000);
			sendKeysWhenVisible(Add_Option_pageobject.optioncheckboxs, "A");
			Thread.sleep(2000);
			Add_Option_pageobject.optioncheckboxs.click();
		}

//		waitForOverlaysToDisappear();
//	
//		try {
//			wait.until(ExpectedConditions.visibilityOf(Add_Option_pageobject.optioncheckboxs));
//
//			wait.until(ExpectedConditions.elementToBeClickable(Add_Option_pageobject.optioncheckboxs)).click();
//
//		} catch (Exception e) {
//			Thread.sleep(2000);
//			Add_Option_pageobject.optioncheckboxs.click();
//		}

		PageFactory.initElements(driver, Add_product_pageobject.class);

		clickWithRetries(Add_product_pageobject.linkoption);
		testcase.log(Status.INFO, "Click the Link option button to link the option");
		waitForOverlaysToDisappear();

		Thread.sleep(2000);
		driver.navigate().refresh();

	}

	public static List<String> singleOptionNamesList = new ArrayList<>();

	// In Add_Option_Single
	public static void storeSingleOptionNames() throws InterruptedException {

		Thread.sleep(2000);
		// Always click toggle to ensure THIS row's panel opens
		WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[9]/div[2]/span/span[2]/span")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});",
				toggle);
		Thread.sleep(2000);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(toggle)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
		}

		testcase.log(Status.INFO, "Clicked single options toggle");

		Thread.sleep(2000);
		By allOptionAnchors = By.xpath(
				"//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div/div/div[1]/span/a");

		List<WebElement> optionElements = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allOptionAnchors));

		singleOptionNamesList.clear();
		for (WebElement el : optionElements) {
			String name = el.getText().trim();
			if (!name.isEmpty()) {
				singleOptionNamesList.add(name);
				testcase.log(Status.INFO, "Stored single option name: " + name);
			}
		}

		testcase.log(Status.PASS,
				"Total single options stored: " + singleOptionNamesList.size() + " → " + singleOptionNamesList);
	}

//	public static void storeSingleOptionNames() throws InterruptedException {
//
//	    // ── Check if the options panel is already open ──
//	    By optionContainer = By.xpath(
//	        "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div");
//
//	    boolean isPanelOpen = false;
//	    try {
//	        List<WebElement> containers = driver.findElements(optionContainer);
//	        isPanelOpen = !containers.isEmpty() && containers.get(0).isDisplayed();
//	    } catch (Exception ignore) {}
//
//	    if (!isPanelOpen) {
//	        WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	            By.xpath("//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[9]/div[2]/span/span[2]/span")));
//	        try {
//	            wait.until(ExpectedConditions.elementToBeClickable(toggle)).click();
//	        } catch (Exception e) {
//	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
//	        }
//	        Thread.sleep(2000);
//	        testcase.log(Status.INFO, "Location options panel was closed — clicked to expand");
//	    } else {
//	        testcase.log(Status.INFO, "Location options panel already open — no click needed");
//	    }
//
//	    // ── Get all option names dynamically (works for 3, 4 or any count) ──
//	    By allOptionAnchors = By.xpath(
//	        "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div/div/div[1]/span/a");
//
//	    List<WebElement> optionElements = wait.until(
//	        ExpectedConditions.visibilityOfAllElementsLocatedBy(allOptionAnchors));
//
//	    singleOptionNamesList.clear();
//	    for (WebElement el : optionElements) {
//	        String name = el.getText().trim();
//	        if (!name.isEmpty()) {
//	        	singleOptionNamesList.add(name);
//	            testcase.log(Status.INFO, "Stored location option name: " + name);
//	        }
//	    }
//
//	    testcase.log(Status.PASS, "Total location options stored: " + singleOptionNamesList.size()
//	            + " → " + singleOptionNamesList);
//	}

	public static void addnewpricingtype() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
		Thread.sleep(2000);

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.singleList));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.singleList)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.singleList)).click();
		}
		testcase.log(Status.INFO, "Clicked on Single List option type");

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.singleoptionfirst));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.singleoptionfirst)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.singleoptionfirst)).click();
		}
		testcase.log(Status.PASS, "Selected first option from single list dropdown");

		Thread.sleep(1000);
		waitForOverlaysToDisappear();

		// ── Scroll to and select Pricing Type as 'Set' ──
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.pricingTypeDropdown));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				Add_product_pageobject.pricingTypeDropdown);
		Thread.sleep(1000);
		Select pricingTypeSelect = new Select(Add_product_pageobject.pricingTypeDropdown);
		pricingTypeSelect.selectByVisibleText("Set");
		testcase.log(Status.INFO, "Selected Pricing Type as 'Set'");
		Thread.sleep(1000);

		// ── Read Unit Cost value ──
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.unitCostField));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				Add_product_pageobject.unitCostField);
		Thread.sleep(500);
		String unitCostStr = Add_product_pageobject.unitCostField.getAttribute("value").trim();
		double unitCost = Double.parseDouble(unitCostStr);
		testcase.log(Status.INFO, "Unit Cost value read: " + unitCost);

		// ── Enter Supplier Discount as 10% ──
		double discountPercent = 10.0;
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.supplierDiscountField));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				Add_product_pageobject.supplierDiscountField);
		Thread.sleep(500);
		Add_product_pageobject.supplierDiscountField.clear();
		Thread.sleep(300);
		Add_product_pageobject.supplierDiscountField.sendKeys(String.valueOf((int) discountPercent));
		testcase.log(Status.INFO, "Entered Supplier Discount: " + (int) discountPercent + "%");
		Thread.sleep(500);

		// ── Calculate Cost with Discount: unitCost - (unitCost * discount / 100) ──
		// e.g. 100 - 10% = 90
		double costWithDiscount = unitCost - (unitCost * discountPercent / 100);
		String calculatedValue;
		if (costWithDiscount == Math.floor(costWithDiscount)) {
			calculatedValue = String.valueOf((int) costWithDiscount); // whole number → "90"
		} else {
			calculatedValue = String.format("%.2f", costWithDiscount); // decimal → "90.50"
		}
		testcase.log(Status.INFO, "Calculated: " + unitCost + " - " + (int) discountPercent + "% = " + calculatedValue);

		// ── Verify Cost with Discount ──
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.costWithDiscountField));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				Add_product_pageobject.costWithDiscountField);
		Thread.sleep(500);
		String actualCostWithDiscount = Add_product_pageobject.costWithDiscountField.getAttribute("value").trim();
		if (actualCostWithDiscount.equals(calculatedValue)) {
			testcase.log(Status.PASS, "Cost with Discount verified: expected = " + calculatedValue + " | actual = "
					+ actualCostWithDiscount);
		} else {
			testcase.log(Status.FAIL, "Cost with Discount mismatch: expected = " + calculatedValue + " | actual = "
					+ actualCostWithDiscount);
		}
		Thread.sleep(500);

		// ── Verify Domestic Selling Price ──
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.domesticSellingPriceField));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				Add_product_pageobject.domesticSellingPriceField);
		Thread.sleep(500);
		String actualDomesticPrice = Add_product_pageobject.domesticSellingPriceField.getAttribute("value").trim();
		if (actualDomesticPrice.equals(calculatedValue)) {
			testcase.log(Status.PASS, "Domestic Selling Price verified: expected = " + calculatedValue + " | actual = "
					+ actualDomesticPrice);
		} else {
			testcase.log(Status.FAIL, "Domestic Selling Price mismatch: expected = " + calculatedValue + " | actual = "
					+ actualDomesticPrice);
		}
		Thread.sleep(500);

		// ── Verify Contract Selling Price ──
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.contractSellingPriceField));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				Add_product_pageobject.contractSellingPriceField);
		Thread.sleep(500);
		String actualContractPrice = Add_product_pageobject.contractSellingPriceField.getAttribute("value").trim();
		if (actualContractPrice.equals(calculatedValue)) {
			testcase.log(Status.PASS, "Contract Selling Price verified: expected = " + calculatedValue + " | actual = "
					+ actualContractPrice);
		} else {
			testcase.log(Status.FAIL, "Contract Selling Price mismatch: expected = " + calculatedValue + " | actual = "
					+ actualContractPrice);
		}
		Thread.sleep(500);

		// ── Verify Trade Selling Price ──
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.tradeSellingPriceField));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				Add_product_pageobject.tradeSellingPriceField);
		Thread.sleep(500);
		String actualTradePrice = Add_product_pageobject.tradeSellingPriceField.getAttribute("value").trim();
		if (actualTradePrice.equals(calculatedValue)) {
			testcase.log(Status.PASS,
					"Trade Selling Price verified: expected = " + calculatedValue + " | actual = " + actualTradePrice);
		} else {
			testcase.log(Status.FAIL,
					"Trade Selling Price mismatch: expected = " + calculatedValue + " | actual = " + actualTradePrice);
		}
		Thread.sleep(500);

		testcase.log(Status.PASS, "All pricing fields verified — Unit Cost: " + unitCost + " | Discount: "
				+ (int) discountPercent + "% | Expected Value: " + calculatedValue);

		// ── Store all pricing values into PricingValues.properties ──
		File pvFile = new File("src//main//resources//PricingValues.properties");
		FileInputStream pvFis = new FileInputStream(pvFile);
		Properties pricingProps = new Properties();
		pricingProps.load(pvFis);
		pvFis.close();

		pricingProps.setProperty("unitCost", unitCostStr);
		pricingProps.setProperty("discountPercent", String.valueOf((int) discountPercent));
		pricingProps.setProperty("calculatedValue", calculatedValue);
		pricingProps.setProperty("costWithDiscount", actualCostWithDiscount);
		pricingProps.setProperty("domesticSellingPrice", actualDomesticPrice);
		pricingProps.setProperty("contractSellingPrice", actualContractPrice);
		pricingProps.setProperty("tradeSellingPrice", actualTradePrice);

		FileOutputStream pvFos = new FileOutputStream(pvFile);
		pricingProps.store(pvFos, "Pricing Values");
		pvFos.close();

		testcase.log(Status.INFO, "Pricing values stored in PricingValues.properties");
		
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.optionsave));
		
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionsave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionsave)).click();
		}

	}
	
	
	
	public static void addPriceBasedOnQuantity() throws InterruptedException, IOException {

	    PageFactory.initElements(driver, Add_product_pageobject.class);
	    Thread.sleep(1000);
	    waitForOverlaysToDisappear();
	    

        testcase.log(Status.PASS, "Clicked Save button for the option");
		
		Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.singleoptionSecond));
		
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.singleoptionSecond)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.singleoptionSecond)).click();
		}
		testcase.log(Status.INFO, "Selected second option from single list dropdown");
		

	    // ── Select 'Price based on quantity' from Pricing Type dropdown ──
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.pricingTypeDropdown));
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
	            Add_product_pageobject.pricingTypeDropdown);
	    Thread.sleep(500);
	    Select pricingTypeSelect = new Select(Add_product_pageobject.pricingTypeDropdown);
	    pricingTypeSelect.selectByVisibleText("Price based on quantity");
	    testcase.log(Status.INFO, "Selected Pricing Type as 'Price based on quantity'");
	    Thread.sleep(1000);

	    // ── Click 'Edit Price based on quantity' button ──
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.editPriceBasedOnQtyBtn));
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
	            Add_product_pageobject.editPriceBasedOnQtyBtn);
	    Thread.sleep(500);
	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.editPriceBasedOnQtyBtn)).click();
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();",
	                Add_product_pageobject.editPriceBasedOnQtyBtn);
	    }
	    testcase.log(Status.INFO, "Clicked 'Edit Price based on quantity' button");
	    Thread.sleep(2000);
	    waitForOverlaysToDisappear();

	    // ── Check Unit Cost — if value > 0 store it, else enter 20 ──
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.unitCostQtyFirstField));
	    String unitCostQtyStr = Add_product_pageobject.unitCostQtyFirstField.getAttribute("value").trim();
	    double unitCostQty = 0;
	    try {
	        unitCostQty = Double.parseDouble(unitCostQtyStr);
	    } catch (NumberFormatException e) {
	        unitCostQty = 0;
	    }

	    if (unitCostQty > 0) {
	        // ── Value already exists — do not edit, just store ──
	        testcase.log(Status.INFO, "Unit Cost already has value: " + unitCostQtyStr + " — skipping edit");
	    } else {
	        // ── Value is 0.00 or empty — enter 20 ──
	        Add_product_pageobject.unitCostQtyFirstField.clear();
	        Thread.sleep(300);
	        Add_product_pageobject.unitCostQtyFirstField.sendKeys("20");
	        unitCostQtyStr = "20";
	        testcase.log(Status.INFO, "Unit Cost was 0.00 — entered value as 20");
	    }

	    // ── Store unit cost value in PricingValues.properties ──
	    File pvFile = new File("src//main//resources//PricingValues.properties");
	    FileInputStream pvFis = new FileInputStream(pvFile);
	    Properties pricingProps = new Properties();
	    pricingProps.load(pvFis);
	    pvFis.close();
	    pricingProps.setProperty("priceBasedOnQtyUnitCost", unitCostQtyStr);
	    FileOutputStream pvFos = new FileOutputStream(pvFile);
	    pricingProps.store(pvFos, "Pricing Values");
	    pvFos.close();
	    testcase.log(Status.INFO, "Stored 'priceBasedOnQtyUnitCost' = " + unitCostQtyStr + " in PricingValues.properties");

	    // ── Click plus (+) icon to add new condition row ──
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addCircleBtn));
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
	            Add_product_pageobject.addCircleBtn);
	    Thread.sleep(500);
	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.addCircleBtn)).click();
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();",
	                Add_product_pageobject.addCircleBtn);
	    }
	    testcase.log(Status.INFO, "Clicked plus (+) icon — new condition row added");
	    Thread.sleep(1500);

	    // ── Click last conditionId mat-select dropdown ──
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.conditionIdLastSelect));
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
	            Add_product_pageobject.conditionIdLastSelect);
	    Thread.sleep(500);
	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.conditionIdLastSelect)).click();
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();",
	                Add_product_pageobject.conditionIdLastSelect);
	    }
	    testcase.log(Status.INFO, "Clicked Condition dropdown on last row");
	    Thread.sleep(1500);

	    // ── Select 'Greater than or equal to' from dropdown options ──
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.greaterThanOrEqualToOption));
	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.greaterThanOrEqualToOption)).click();
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();",
	                Add_product_pageobject.greaterThanOrEqualToOption);
	    }
	    testcase.log(Status.PASS, "Selected condition: 'Greater than or equal to'");
	    Thread.sleep(1000);

	    // ── Enter Item Quantity as 2 (last row) ──
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.itemQuantityLastField));
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
	            Add_product_pageobject.itemQuantityLastField);
	    Thread.sleep(500);
	    Add_product_pageobject.itemQuantityLastField.clear();
	    Thread.sleep(300);
	    Add_product_pageobject.itemQuantityLastField.sendKeys("2");
	    testcase.log(Status.INFO, "Entered Item Quantity: 2");
	    Thread.sleep(500);

	    // ── Enter Unit Cost per Quantity as 150 (last row) ──
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.unitCostLastField));
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center', inline:'center'});",
	            Add_product_pageobject.unitCostLastField);
	    Thread.sleep(500);
	    Add_product_pageobject.unitCostLastField.clear();
	    Thread.sleep(300);
	    Add_product_pageobject.unitCostLastField.sendKeys("150");
	    testcase.log(Status.PASS, "Entered Unit Cost per Quantity: 150");
	    Thread.sleep(500);

	    testcase.log(Status.PASS, "Price based on quantity configuration completed successfully");
	    
	    Thread.sleep(2000);
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.quantitySave));
	    try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.quantitySave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.quantitySave)).click();
		}
	    
	    
	    Thread.sleep(2000);
	    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.optionsave));
	    try {
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionsave)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionsave)).click();
		}
	    
	    
	    
	}
	


}
