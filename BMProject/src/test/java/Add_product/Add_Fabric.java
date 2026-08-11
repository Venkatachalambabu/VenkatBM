package Add_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

public class Add_Fabric extends New_Blindfabric_formsetup {

	public static List<String> beforelinkedfabric = new ArrayList<String>();
	public static List<String> afterlinkedfabric = new ArrayList<String>();

	static Actions ac = new Actions(driver);
	private static final WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(20));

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

	public static Properties prop4;
	public static String fabricString;
	public static String pricestring;

	public static Properties options() throws IOException {

		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop4 = new Properties();
		prop4.load(fis);
		return prop4;

	}

	public static void add_new_fabric() throws IOException, InterruptedException {
		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		prop4 = new Properties();
		prop4.load(fis);

		testcase = extents.createTest("Add New Fabric And link ");

		String substring = "//*[text()=' " + formproperty().getProperty("material") + "  ']";

		WebElement subelement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(substring)));
		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({block:'center'});", subelement);
		clickWithRetries(subelement);
		waitForOverlaysToDisappear();

		PageFactory.initElements(driver, Add_product_pageobject.class);
		Thread.sleep(2000);
		
		
		
		// ── Wait for fieldModal to open and linkoptionplus to be visible ──
		try {
		    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkoptionplus));
		} catch (Exception e) {
		    // Modal didn't open — click material again and retry
		    testcase.log(Status.INFO, "fieldModal did not open — retrying material click");
		    clickWithRetries(subelement);
		    waitForOverlaysToDisappear();
		    Thread.sleep(2000);
		    wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkoptionplus));
		}

		clickWithRetries(Add_product_pageobject.linkoptionplus);
		testcase.log(Status.INFO, "Click Plus button to open the existing option pop-up");
		waitForOverlaysToDisappear();

//		clickWithRetries(Add_product_pageobject.linkoptionplus);
//		testcase.log(Status.INFO, "Click Plus button to open the exixting option pop-up");
//		waitForOverlaysToDisappear();

		clickWithRetries(Add_product_pageobject.addnewoption);
		testcase.log(Status.INFO, "Click +Add New Option button");

		waitForOverlaysToDisappear();

		PageFactory.initElements(driver, Fabric_pageobject.class);

		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.fabricheading));
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.fabricname));

		wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.fabricname));
		Fabric_pageobject.fabricname.clear();
		Thread.sleep(300);

		fabricString = prop4.getProperty("fabricname");

		Fabric_pageobject.fabricname.sendKeys(prop4.getProperty("fabricname"));
		testcase.log(Status.INFO, "Entered fabric name: " + fabricString);

		String fabricnamestring = prop4.getProperty("fabricname").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(fabricnamestring);
		nameInt++;
		String nameplus = prop4.getProperty("fabricname").replaceAll("[0-9]", "") + String.format("%02d", nameInt);

		prop4.setProperty("fabricname", nameplus);
		testcase.log(Status.INFO, "enter the fabric name");
		wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.fabriccode));
		Fabric_pageobject.fabriccode.clear();
		Thread.sleep(300);
		Fabric_pageobject.fabriccode.sendKeys(prop4.getProperty("fabriccode"));

		String fabriccodestring = prop4.getProperty("fabriccode").replaceAll("[^0-9]", "");
		int codeInt = Integer.parseInt(fabriccodestring);
		codeInt++;
		String codeplus = prop4.getProperty("fabriccode").replaceAll("[0-9]", "") + String.format("%02d", codeInt);
		prop4.setProperty("fabriccode", codeplus);
		testcase.log(Status.INFO, "enter the fabric code");

		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.description));
		wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.description));
		Fabric_pageobject.description.clear();
		Thread.sleep(300);
		Fabric_pageobject.description.sendKeys(prop4.getProperty("fabricdescription"));
		testcase.log(Status.INFO, "enter the fabric description");

		clickWithRetries(Fabric_pageobject.supplier);
		wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.selectsupplier));
		clickWithRetries(Fabric_pageobject.selectsupplier);
		testcase.log(Status.INFO, "Select fabric supplier");

		clickWithRetries(Fabric_pageobject.addcolour);
		testcase.log(Status.INFO, "click add color button");

		FileOutputStream outputStream = new FileOutputStream(f);
		prop4.store(outputStream, prop4.getProperty(""));
		outputStream.close();
		waitForOverlaysToDisappear();

		if (Fabric_pageobject.colorheading.isDisplayed()) {
			testcase.log(Status.PASS, "Add color popup page opened");
		} else {
			testcase.log(Status.FAIL, "Add color popup page not opened");

		}
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.colourname));

		Fabric_pageobject.colourname.sendKeys(prop4.getProperty("colourname"));
		testcase.log(Status.INFO, "Enter the color name");
		String colorname = prop4.getProperty("colourname");

		String colornamestring = prop4.getProperty("colourname").replaceAll("[^0-9]", "");
		int colornameInt = Integer.parseInt(colornamestring);
		colornameInt++;
		String colornameplus = prop4.getProperty("colourname").replaceAll("[0-9]", "")
				+ String.format("%02d", colornameInt);

		prop4.setProperty("colourname", colornameplus);

		Fabric_pageobject.colourcode.sendKeys(prop4.getProperty("colourcode"));
		testcase.log(Status.INFO, "Enter the color code");
		String colourcodestring = prop4.getProperty("colourcode").replaceAll("[^0-9]", "");
		int colorcodeInt = Integer.parseInt(colourcodestring);
		colorcodeInt++;
		String colorcodeplus = prop4.getProperty("colourcode").replaceAll("[0-9]", "")
				+ String.format("%02d", colorcodeInt);

		prop4.setProperty("colourcode", colorcodeplus);

		Fabric_pageobject.customernotes.sendKeys(prop4.getProperty("customernotes"));
		testcase.log(Status.INFO, "Enter the customer notes");

		clickWithRetries(Fabric_pageobject.colorhasprice);
		testcase.log(Status.INFO, "Click color has price toggole button");
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.unitcost));
		Fabric_pageobject.unitcost.sendKeys(prop4.getProperty("colourunitcost"));
		testcase.log(Status.INFO, "Enter the unit cost");

		clickWithRetries(Fabric_pageobject.colorhasstock);
		testcase.log(Status.INFO, "Click color has stock toggole button");
		clickWithRetries(Fabric_pageobject.coloursavebtn);
		testcase.log(Status.INFO, "Click save to save the color");
		waitForOverlaysToDisappear();

		String color = "//*[text()=' " + colorname + " ']";
		WebElement elementc = driver.findElement(By.xpath(color));
		if (elementc.isDisplayed()) {
			testcase.log(Status.PASS, "Color successfully added");
		} else {
			testcase.log(Status.FAIL, "Color not displayed");

		}

		FileOutputStream outputStreamc = new FileOutputStream(f);
		prop4.store(outputStreamc, prop4.getProperty(""));
		outputStreamc.close();

		clickWithRetries(Fabric_pageobject.selectcheckbox);
		testcase.log(Status.INFO, "click the checkboe to select the color");
		Fabric_pageobject.savelinkarrow.click();
		Thread.sleep(1000);
		Actions actions = new Actions(driver);
		actions.moveToElement(Fabric_pageobject.linkandsave).click(Fabric_pageobject.linkandsave).build().perform();
//		Thread.sleep(3000);

		wait.until(ExpectedConditions.invisibilityOf(Fabric_pageobject.priceggroupplusbtn));

		clickWithRetries(Fabric_pageobject.priceggroupplusbtn);
		waitForOverlaysToDisappear();
		clickWithRetries(Fabric_pageobject.choosesupplier);
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.addsupplier));
		clickWithRetries(Fabric_pageobject.addsupplier);
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.addnewsupplier));

		clickWithRetries(Fabric_pageobject.addnewsupplier);
		waitForOverlaysToDisappear();

		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.suppliername));
		Fabric_pageobject.suppliername.sendKeys(prop4.getProperty("supplier"));
		wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.savesupplier));
		clickWithRetries(Fabric_pageobject.savesupplier);
		waitForOverlaysToDisappear();

		clickWithRetries(Fabric_pageobject.choosesupplier);
		waitForOverlaysToDisappear();
//		String supp="//*[text()='"+prop4.getProperty("supplier")+"']";
		String supp = "//*[normalize-space()='" + prop4.getProperty("supplier") + "']";

		WebElement element = driver.findElement(By.xpath(supp));
		element.click();

		String supplierstring = prop4.getProperty("supplier").replaceAll("[^0-9]", "");
		int supplierInt = Integer.parseInt(supplierstring);
		supplierInt++;
		String supplierplus = prop4.getProperty("supplier").replaceAll("[0-9]", "")
				+ String.format("%02d", supplierInt);

		prop4.setProperty("supplier", supplierplus);

		Fabric_pageobject.pricegroupname.sendKeys(prop4.getProperty("addpricegroup"));
		clickWithRetries(Fabric_pageobject.pricegroupsave);
		waitForOverlaysToDisappear();

		pricestring = prop4.getProperty("addpricegroup");

		clickWithRetries(Fabric_pageobject.selectpricegroup);
		waitForOverlaysToDisappear();
		String group = "//*[text()=' " + prop4.getProperty("addpricegroup") + " ']";

		WebElement element2 = driver.findElement(By.xpath(group));
		element2.click();

		String pricerstring = prop4.getProperty("addpricegroup").replaceAll("[^0-9]", "");
		int pricerInt = Integer.parseInt(pricerstring);
		pricerInt++;
		String priceplus = prop4.getProperty("addpricegroup").replaceAll("[0-9]", "")
				+ String.format("%02d", pricerInt);

		prop4.setProperty("addpricegroup", priceplus);

		waitForOverlaysToDisappear();

		new Actions(driver).sendKeys(Keys.TAB).build().perform();
		waitForOverlaysToDisappear();

		clickWithRetries(Fabric_pageobject.priceassignbtn);
		waitForOverlaysToDisappear();

		// new code added here for cancel and save
		clickWithRetries(Fabric_pageobject.cancelbtn);
		clickWithRetries(Fabric_pageobject.cancelEditbtn);

		FileOutputStream outputStream2 = new FileOutputStream(f);
		prop4.store(outputStream2, prop4.getProperty(""));
		outputStream2.close();

	}
	
	
	public static List<String> fabricOptionNamesList = new ArrayList<>();

	public static void storeFabricOptionNames() throws InterruptedException {

		Thread.sleep(2000);
	    // ── Check if the options panel is already open ──
	    By optionContainer = By.xpath(
	        "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div");

	    boolean isPanelOpen = false;
	    try {
	        List<WebElement> containers = driver.findElements(optionContainer);
	        isPanelOpen = !containers.isEmpty() && containers.get(0).isDisplayed();
	    } catch (Exception ignore) {}

	    if (!isPanelOpen) {
	        // Panel not open — click the toggle to expand
	        WebElement toggle = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[7]/div[2]/span/span[2]/span")));
	        try {
	            wait.until(ExpectedConditions.elementToBeClickable(toggle)).click();
	        } catch (Exception e) {
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
	        }
	        Thread.sleep(2000);
	        testcase.log(Status.INFO, "Single options panel was closed — clicked to expand");
	    } else {
	        testcase.log(Status.INFO, "Single options panel already open — no click needed");
	    }

	  
	    Thread.sleep(2000);
	    By allOptionAnchors = By.xpath(
	        "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div/div/div[1]/span/a");

	    List<WebElement> optionElements = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(allOptionAnchors));

	    fabricOptionNamesList.clear();
	    for (WebElement el : optionElements) {
	        String name = el.getText().trim();
	        if (!name.isEmpty()) {
	        	fabricOptionNamesList.add(name);
	            testcase.log(Status.INFO, "Stored single option name: " + name);
	        }
	    }

	    testcase.log(Status.PASS, "Total single options stored: " + fabricOptionNamesList.size()
	            + " → " + fabricOptionNamesList);
	}

	public static void Add_new_fabric_from_materials() throws InterruptedException, IOException {

		File f = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis = new FileInputStream(f);
		prop4 = new Properties();
		prop4.load(fis);
		Thread.sleep(2000);
		PageFactory.initElements(driver, Fabric_pageobject.class);
		waitForOverlaysToDisappear();
//		testcase = extents.createTest("Add New Fabric And link ");
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.materials));
		wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.materials)).click();

		testcase.log(Status.INFO, "Click material tag  to open the page");

		waitForOverlaysToDisappear();
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Add New Material']")));
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.addnewmaterials));
		Fabric_pageobject.addnewmaterials.click();
		testcase.log(Status.INFO, "Click Add new material button");

		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.fabricname));
		if (Fabric_pageobject.fabricheading.isDisplayed()) {
			testcase.log(Status.PASS, "Add fabric popup page opened");
		} else {
			testcase.log(Status.FAIL, "Add fabric popup page not opened");

		}

		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.fabricname));
		Fabric_pageobject.fabricname.sendKeys(prop4.getProperty("fabricname"));

		String fabricnamestring = prop4.getProperty("fabricname").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(fabricnamestring);
		nameInt++;
		String nameplus = prop4.getProperty("fabricname").replaceAll("[0-9]", "") + String.format("%02d", nameInt);

		prop4.setProperty("fabricname", nameplus);

		fabricString = prop4.getProperty("fabricname");

		testcase.log(Status.INFO, "enter the fabric name");

		Fabric_pageobject.fabriccode.sendKeys(prop4.getProperty("fabriccode"));

		String fabriccodestring = prop4.getProperty("fabriccode").replaceAll("[^0-9]", "");
		int codeInt = Integer.parseInt(fabriccodestring);
		codeInt++;
		String codeplus = prop4.getProperty("fabriccode").replaceAll("[0-9]", "") + String.format("%02d", codeInt);

		prop4.setProperty("fabriccode", codeplus);
		testcase.log(Status.INFO, "enter the fabric code");

		Fabric_pageobject.description.sendKeys(prop4.getProperty("fabricdescription"));
		testcase.log(Status.INFO, "enter the fabric description");

		Fabric_pageobject.supplier.click();
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.selectsupplier));
		wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.selectsupplier));
		Fabric_pageobject.selectsupplier.click();
		waitForOverlaysToDisappear();
		testcase.log(Status.INFO, "Select fabric supplier");

		FileOutputStream outputStream = new FileOutputStream(f);
		prop4.store(outputStream, prop4.getProperty(""));
		outputStream.close();
		Fabric_pageobject.addcolour.click();
		testcase.log(Status.INFO, "click add color button");

		waitForOverlaysToDisappear();

		if (Fabric_pageobject.colorheading.isDisplayed()) {
			testcase.log(Status.PASS, "Add color popup page opened");
		} else {
			testcase.log(Status.FAIL, "Add color popup page not opened");

		}
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.colourname));
		Fabric_pageobject.colourname.sendKeys(prop4.getProperty("colourname"));
		testcase.log(Status.INFO, "Enter the color name");
		String colorname = prop4.getProperty("colourname");

		String colornamestring = prop4.getProperty("colourname").replaceAll("[^0-9]", "");
		int colornameInt = Integer.parseInt(colornamestring);
		colornameInt++;
		String colornameplus = prop4.getProperty("colourname").replaceAll("[0-9]", "")
				+ String.format("%02d", colornameInt);

		prop4.setProperty("colourname", colornameplus);

		Fabric_pageobject.colourcode.sendKeys(prop4.getProperty("colourcode"));
		testcase.log(Status.INFO, "Enter the color code");
		String colourcodestring = prop4.getProperty("colourcode").replaceAll("[^0-9]", "");
		int colorcodeInt = Integer.parseInt(colourcodestring);
		colorcodeInt++;
		String colorcodeplus = prop4.getProperty("colourcode").replaceAll("[0-9]", "")
				+ String.format("%02d", colorcodeInt);

		prop4.setProperty("colourcode", colorcodeplus);

//		Fabric_pageobject.customernotes.sendKeys(prop4.getProperty("customernotes"));
//		testcase.log(Status.INFO, "Enter the customer notes");

		Fabric_pageobject.colorhasprice.click();
		waitForOverlaysToDisappear();
		testcase.log(Status.INFO, "Click color has price toggole button");

		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.unitcost));
		Fabric_pageobject.unitcost.sendKeys(prop4.getProperty("colourunitcost"));
		testcase.log(Status.INFO, "Enter the unit cost");
		waitForOverlaysToDisappear();

		Fabric_pageobject.colorhasstock.click();
		testcase.log(Status.INFO, "Click color has stock toggole button");
		Fabric_pageobject.coloursavebtn.click();
		testcase.log(Status.INFO, "Click save to save the color");
		waitForOverlaysToDisappear();

		String color = "//*[text()=' " + colorname + " ']";
		WebElement elementc = driver.findElement(By.xpath(color));
		if (elementc.isDisplayed()) {
			testcase.log(Status.PASS, "Color successfully added");
		} else {
			testcase.log(Status.FAIL, "Color not displayed");

		}

		FileOutputStream outputStreamc = new FileOutputStream(f);
		prop4.store(outputStreamc, prop4.getProperty(""));
		outputStreamc.close();

		clickWithRetries(Fabric_pageobject.selectcheckbox);
		testcase.log(Status.INFO, "Click checkbox to select the color");
		waitForOverlaysToDisappear();

		try {
			Thread.sleep(600);
		} catch (InterruptedException ie) {
			Thread.currentThread().interrupt();
		}
		try {
			Fabric_pageobject.savelinkarrow.click();
		} catch (Throwable e) {
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
					Fabric_pageobject.savelinkarrow);
		}
		try {
			Thread.sleep(700);
		} catch (InterruptedException ie) {
			Thread.currentThread().interrupt();
		}
		try {
			WebElement saveAndLink = driver.findElement(By.xpath(".//*[normalize-space(text())='Save & Link']"));
			((org.openqa.selenium.JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block:'center'});", saveAndLink);
			try {
				saveAndLink.click();
			} catch (Throwable e) {
				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", saveAndLink);
			}
		} catch (Throwable e) {
			try {
				Fabric_pageobject.linkandsave.click();
			} catch (Throwable e2) {
				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();",
						Fabric_pageobject.linkandsave);
			}
		}

//		new Actions(driver).moveToElement(Fabric_pageobject.savelinkarrow).click().build().perform();
//		System.out.println("testcase.log(Status.INFO, \"Click save arrow mark\")");
//		testcase.log(Status.INFO, "Click save arrow mark");
//		new Actions(driver).moveToElement(Fabric_pageobject.linkandsave).click(Fabric_pageobject.linkandsave).build().perform();
		waitForOverlaysToDisappear();
		testcase.log(Status.INFO, "Click link and save");
		clickWithRetries(Fabric_pageobject.priceggroupplusbtn);
		waitForOverlaysToDisappear();

		testcase.log(Status.INFO, "Add new price group");
		clickWithRetries(Fabric_pageobject.choosesupplier);
		testcase.log(Status.INFO, "click supplier button");
		clickWithRetries(Fabric_pageobject.addsupplier);
		testcase.log(Status.INFO, "Add new supplier");
		waitForOverlaysToDisappear();

		clickWithRetries(Fabric_pageobject.addnewsupplier);
		waitForOverlaysToDisappear();

		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.suppliername));

		Fabric_pageobject.suppliername.sendKeys(prop4.getProperty("supplier"));

		waitForOverlaysToDisappear();

		try {
			wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.savesupplier));
			wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.savesupplier)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			Fabric_pageobject.savesupplier.click();
		}

//		clickWithRetries(Fabric_pageobject.savesupplier);
		waitForOverlaysToDisappear();
		try {
			wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.choosesupplier));
			wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.choosesupplier)).click();
		} catch (Exception e) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.choosesupplier)).click();
		}

//		ac.moveToElement(Fabric_pageobject.choosesupplier).click().build().perform();
		// Fabric_pageobject.choosesupplier.click();

		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[text()=' " + prop4.getProperty("supplier") + " ']")));
		String supp = "//*[text()=' " + prop4.getProperty("supplier") + " ']";

		WebElement element = driver.findElement(By.xpath(supp));
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//*[text()=' " + prop4.getProperty("supplier") + " ']")));
		element.click();

		String supplierstring = prop4.getProperty("supplier").replaceAll("[^0-9]", "");
		int supplierInt = Integer.parseInt(supplierstring);
		supplierInt++;
		String supplierplus = prop4.getProperty("supplier").replaceAll("[0-9]", "")
				+ String.format("%02d", supplierInt);

		prop4.setProperty("supplier", supplierplus);

		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.pricegroupname));

		Fabric_pageobject.pricegroupname.sendKeys(prop4.getProperty("addpricegroup"));

		clickWithRetries(Fabric_pageobject.pricegroupsave);

		waitForOverlaysToDisappear();

		pricestring = prop4.getProperty("addpricegroup");

		waitForOverlaysToDisappear();

		clickWithRetries(Fabric_pageobject.selectpricegroup);
		waitForOverlaysToDisappear();
		String group = "//*[text()=' " + prop4.getProperty("addpricegroup") + " ']";

		WebElement element2 = driver.findElement(By.xpath(group));
		element2.click();

		String pricerstring = prop4.getProperty("addpricegroup").replaceAll("[^0-9]", "");
		int pricerInt = Integer.parseInt(pricerstring);
		pricerInt++;
		String priceplus = prop4.getProperty("addpricegroup").replaceAll("[0-9]", "")
				+ String.format("%02d", pricerInt);

		prop4.setProperty("addpricegroup", priceplus);

		waitForOverlaysToDisappear();

		new Actions(driver).sendKeys(Keys.TAB).build().perform();
		waitForOverlaysToDisappear();

		clickWithRetries(Fabric_pageobject.priceassignbtn);

		waitForOverlaysToDisappear();
		FileOutputStream outputStream2 = new FileOutputStream(f);
		prop4.store(outputStream2, prop4.getProperty(""));
		outputStream2.close();

	}

	public static void verify_and_link_the_fabric() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Fabric_pageobject.class);

		try {
			Fabric_pageobject.fieldandvaluetag.click();
		} catch (Throwable e) {
			// TODO: handle exception
		}
		waitForOverlaysToDisappear();

		String substring = "//*[text()=' " + formproperty().getProperty("material") + "  ']";

		WebElement subelement = driver.findElement(By.xpath(substring));

		Actions actions = new Actions(driver);

		actions.moveToElement(subelement).moveToElement(subelement, -65, 0).click().build().perform();
		waitForOverlaysToDisappear();

		try {
			String fabric = "//*[text()=' " + fabricString + "  ']";
			WebElement element = driver.findElement(By.xpath(fabric));

			if (element.isDisplayed()) {
				System.out.println("fabric linked successfully" + element.getText());
				Actions actions2 = new Actions(driver);
				actions2.moveToElement(element).click(element).build().perform();
				waitForOverlaysToDisappear();
				Fabric_pageobject.fabricclose.click();
			} else {
				System.out.println("fabric not linked");
			}

		} catch (Throwable e) {

		}

		try {
			String fabric = "//*[text()=' " + prop4.getProperty("fabricname") + "  ']";
			WebElement element = driver.findElement(By.xpath(fabric));

			if (element.isDisplayed()) {
				System.out.println("fabric linked successfully" + element.getText());
				Actions actions2 = new Actions(driver);
				actions2.moveToElement(element).click(element).build().perform();
				waitForOverlaysToDisappear();
				Fabric_pageobject.fabricclose.click();
			} else {
				System.out.println("fabric not linked");
			}

		} catch (Throwable e) {
			// TODO: handle exception
		}

		waitForOverlaysToDisappear();

		Fabric_pageobject.threedot.click();

		waitForOverlaysToDisappear();

//		

		try {
			wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.threedotuseexits));
			wait.until(ExpectedConditions.elementToBeClickable(Fabric_pageobject.threedotuseexits));
			Fabric_pageobject.threedotuseexits.click();
		} catch (Exception e) {
			Thread.sleep(2000);
			Actions actions2 = new Actions(driver);
			actions2.moveToElement(Fabric_pageobject.threedotuseexits).click(Fabric_pageobject.threedotuseexits).build()
					.perform();
		}

		waitForOverlaysToDisappear();

		wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.fabricsearch));

		Fabric_pageobject.fabricsearch.sendKeys("blind");

		waitForOverlaysToDisappear();
		Thread.sleep(4000);

		try {

			for (int i = 1; i <= 4; i++) {
				String check = "//*[@id='optionmyGrids']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[" + i
						+ "]/div[1]/div/div/div/div[2]/input";
				WebElement element2 = driver.findElement(By.xpath(check));
				element2.click();
			}

		} catch (Throwable e) {
			Thread.sleep(2000);
			waitForOverlaysToDisappear();
			Fabric_pageobject.fabricsearch.clear();

			waitForOverlaysToDisappear();
			Fabric_pageobject.fabricsearch.sendKeys("B");
			waitForOverlaysToDisappear();
			Thread.sleep(4000);
			for (int i = 1; i <= 4; i++) {
				String check = "//*[@id='optionmyGrids']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[" + i
						+ "]/div[1]/div/div/div/div[2]/input";
				WebElement element2 = driver.findElement(By.xpath(check));
				element2.click();
			}

		}

		try {

			for (int k = 2; k <= 5; k++) {

				String fabriccol = "(//*[@col-id='Fabric Name'])[" + k + "]";
				WebElement element3 = driver.findElement(By.xpath(fabriccol));
				String linkfabric = element3.getText();
				beforelinkedfabric.add(linkfabric);
			}
		} catch (Throwable e) {

		}

		System.out.println("before linked fabric" + beforelinkedfabric);

		Fabric_pageobject.linkfabric.click();

		Thread.sleep(2000);

		try {
			wait.until(ExpectedConditions.visibilityOf(Fabric_pageobject.selectpricegroup));
			Fabric_pageobject.selectpricegroup.click();
		} catch (Exception e) {
			Thread.sleep(2000);
			Fabric_pageobject.selectpricegroup.click();
		}

		waitForOverlaysToDisappear();

		String pricestring = options().getProperty("addpricegroup").replaceAll("[^0-9]", "");
		int priceInt = Integer.parseInt(pricestring);
		priceInt--;
		String priceplus = options().getProperty("addpricegroup").replaceAll("[0-9]", "")
				+ String.format("%02d", priceInt);
		String group = "//*[text()=' " + priceplus + " ']";
		System.out.println(group);

		WebElement element2 = driver.findElement(By.xpath(group));

		element2.click();

//		try {
//			String group="//*[text()=' "+pricestring+" ']";
//			
//			WebElement element2=driver.findElement(By.xpath(group));
//			element2.click();
//		} catch (Throwable e) {
//			// TODO: handle exception
//		}		

		waitForOverlaysToDisappear();

		Actions actions3 = new Actions(driver);
		actions3.sendKeys(Keys.TAB).build().perform();
		waitForOverlaysToDisappear();

		Fabric_pageobject.priceassignbtn.click();

		waitForOverlaysToDisappear();

		Thread.sleep(2000);

		try {
			for (int j = 2; j <= 7; j++) {

				String fabriccol = "(//*[@col-id='name'])[" + j + "]/span";
				WebElement element5 = driver.findElement(By.xpath(fabriccol));
				String linkfabric = element5.getText();
				afterlinkedfabric.add(linkfabric);
			}
		} catch (Throwable e) {

		}

		System.out.println("form page:   " + afterlinkedfabric);
//Collections.reverse(afterlinkedfabric);       

		try {
			int x = beforelinkedfabric.size();
			for (int i = 0; i <= x - 1; i++) {
				if (beforelinkedfabric.get(i).equals(afterlinkedfabric.get(i))) {
					System.out.println("matched" + beforelinkedfabric.get(i) + "----" + afterlinkedfabric.get(i));
//				testcase.log(Status.PASS, contactinfoinput.get(i) + "----" + contactinfo2.get(i));
				} else {
					System.out.println("not matched" + beforelinkedfabric.get(i) + "----" + afterlinkedfabric.get(i));
//				testcase.log(Status.FAIL, "not matched" + contactinfoinput.get(i) + "----" + contactinfo2.get(i));
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}

		System.out.println("aafter linked fabric:   " + afterlinkedfabric);

		Actions actions4 = new Actions(driver);

		actions4.moveToElement(subelement).moveToElement(subelement, -65, 0).click().build().perform();
		waitForOverlaysToDisappear();

	}
}
