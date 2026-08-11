package Add_product_blind_slat;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class New_Slat_formsetup extends login_the_page {
	
static 	Actions action=new Actions(driver);

    private static final org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15));

    private static void waitForOverlaysToDisappear() {
        try { wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(org.openqa.selenium.By.cssSelector(".cdk-overlay-backdrop"))); } catch (Exception ignore) {}
        try { wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(org.openqa.selenium.By.cssSelector("div.load"))); } catch (Exception ignore) {}
    }

    private static void clickWithRetries(org.openqa.selenium.WebElement element) {
        waitForOverlaysToDisappear();
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(element));
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(element));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            element.click();
            return;
        } catch (org.openqa.selenium.ElementClickInterceptedException e1) {
            try {
                new org.openqa.selenium.interactions.Actions(driver).moveToElement(element).click().build().perform();
                return;
            } catch (Exception e2) {
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            }
        }
    }

    private static void sendKeysWhenVisible(org.openqa.selenium.WebElement element, String text) {
        org.openqa.selenium.WebElement visible = wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(element));
        visible.clear();
        visible.sendKeys(text);
    }

    private static void selectByVisibleTextWhenReady(org.openqa.selenium.WebElement selectElement, String text) {
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(selectElement));
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(selectElement));
        new org.openqa.selenium.support.ui.Select(selectElement).selectByVisibleText(text);
    }

    private static void openAddFieldModalReliably() {
        int attempts = 0;
        while (attempts < 3) {
            clickWithRetries(Add_product_pageobject.addnewfieldbtn);
            try {
                waitForOverlaysToDisappear();
                wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(Add_product_pageobject.fieldname));
                return;
            } catch (Exception ignore) {
                attempts++;
                try { ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollBy(0,-200);"); } catch (Exception e) {}
            }
        }
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(Add_product_pageobject.fieldname));
    }

	public static Properties formproperty() throws IOException {

		File f = new File("src//main//resources//FormSetup.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop = new Properties();
		prop.load(fis);
		return prop;
	}

	public static void numericXfield() throws InterruptedException, IOException {
		testcase = extents.createTest("Add New field ");
		PageFactory.initElements(driver, Add_product_pageobject.class);
		Thread.sleep(2000);
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		try {
			Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("numericX"));
			Thread.sleep(1000);
		} catch (Throwable e) {

//			Thread.sleep(5000);
//			Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("numericX"));
//			Thread.sleep(1000);
		}

		Thread.sleep(1000);
//		testcase.log(Status.INFO, "Enter field name:"+formproperty().getProperty("numericX"));
//		Select select =new Select(Add_product_pageobject.fieldtype);
//		select.selectByVisibleText("Numeric X");
//
//		testcase.log(Status.INFO, "Select the field-"+	select.getFirstSelectedOption().getText());

		Add_product_pageobject.fieldtypemulti.click();

		Thread.sleep(3000);
		String supp = "//label[text()=' Numeric X ']";

		WebElement elementc = driver.findElement(By.xpath(supp));

		Actions actions = new Actions(driver);
		actions.moveToElement(elementc).click(elementc).build().perform();

		Thread.sleep(2000);
		Add_product_pageobject.fieldsavebtn.click();

//		
//		Thread.sleep(4000);
//		
//		try {
//			Actions actions=new Actions(driver);
//			actions.moveToElement(Add_product_pageobject.fieldsavebtn).click(Add_product_pageobject.fieldsavebtn).build().perform();
//			
//			testcase.log(Status.INFO, "Save the field");
//		} catch (ElementClickInterceptedException e) {
//			Thread.sleep(2000);
//			Add_product_pageobject.fieldsavebtn.click();
//		}catch (Throwable e) {
//			
//		}

		Thread.sleep(3000);

	}

	public static void numericYfield() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);

		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("numericY"));

		Thread.sleep(1000);
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("numericY"));

		Select select = new Select(Add_product_pageobject.fieldtype);
		select.selectByVisibleText("Numeric Y");
		testcase.log(Status.INFO, "Select the field-" + select.getFirstSelectedOption().getText());

		Add_product_pageobject.fieldsavebtn.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Save the field");

	}

	public static void price_group() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
		Thread.sleep(1000);
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("pricegroup"));

		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("pricegroup"));

		Thread.sleep(1000);
		Select select = new Select(Add_product_pageobject.fieldtype);
		select.selectByVisibleText("Pricing Group");
		testcase.log(Status.INFO, "Select the field-" + select.getFirstSelectedOption().getText());
		Thread.sleep(9000);
		Add_product_pageobject.fieldsavebtn.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Save the field");

	}

	public static void multi_list_field() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);

		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("multilist"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("multilist"));

		Thread.sleep(1000);
		Select select = new Select(Add_product_pageobject.fieldtype);
		select.selectByVisibleText("List");

		testcase.log(Status.INFO, "Select the field-" + select.getFirstSelectedOption().getText());

		Add_product_pageobject.fieldsavebtn.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Save the field");

	}

	public static void single_list_field() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);

		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("singlelist"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("singlelist"));

		Thread.sleep(1000);
		Select select = new Select(Add_product_pageobject.fieldtype);
		select.selectByVisibleText("List");

		testcase.log(Status.INFO, "Select the field-" + select.getFirstSelectedOption().getText());

		Add_product_pageobject.fieldsavebtn.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Save the field");

	}

	public static void text_field() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);

	//	Add_product_pageobject.addnewfieldbtn.click();
		Thread.sleep(2000);
		action.moveToElement(Add_product_pageobject.addnewfieldbtn).click().build().perform();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Click Add new button");

		Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("Text"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("Text"));
		Thread.sleep(1000);
		Select select = new Select(Add_product_pageobject.fieldtype);
		select.selectByVisibleText("Text");
		testcase.log(Status.INFO, "Select the field-" + select.getFirstSelectedOption().getText());

		Add_product_pageobject.fieldsavebtn.click();
		Thread.sleep(3000);
		testcase.log(Status.INFO, "Save the field");

	}

	public static void locationlist() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);

		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("locationlist"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("locationlist"));

		Thread.sleep(1000);
		Select select = new Select(Add_product_pageobject.fieldtype);
		select.selectByVisibleText("Location_List");
		testcase.log(Status.INFO, "Select the field-" + select.getFirstSelectedOption().getText());

		Add_product_pageobject.fieldsavebtn.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Save the field");

	}

	public static void numeric() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);

		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("numeric"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("numeric"));
		Thread.sleep(2000);
		Select select = new Select(Add_product_pageobject.fieldtype);
		select.selectByVisibleText("Numeric");
		testcase.log(Status.INFO, "Select the field-" + select.getFirstSelectedOption().getText());

		Add_product_pageobject.fieldsavebtn.click();
		testcase.log(Status.INFO, "Save the field");
		Thread.sleep(2000);

	}

	public static void Blind_slat_material() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
		Thread.sleep(3000);
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("slatmaterial"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("slatmaterial"));

		Thread.sleep(1000);
		Select select = new Select(Add_product_pageobject.fieldtype);
		select.selectByVisibleText(formproperty().getProperty("blindslat"));
		testcase.log(Status.INFO, "Select the field-" + select.getFirstSelectedOption().getText());

		Add_product_pageobject.fieldsavebtn.click();
		Thread.sleep(3000);
		testcase.log(Status.INFO, "Save the field");
	}

}
