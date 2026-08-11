package Add_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.ElementClickInterceptedException;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class New_Blindfabric_formsetup extends login_the_page {
	
    static  Actions  action = new Actions(driver); 

    
    static JavascriptExecutor js = (JavascriptExecutor) driver;

    protected static final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    @FunctionalInterface
    private interface ReAddAction {
        void run() throws InterruptedException, IOException;
    }

    private static void clickWhenClickable(WebElement element) {
    	wait.until(ExpectedConditions.visibilityOf(element));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    // removed jsClickWhenPresent; clickWithRetries provides JS fallback

    private static void sendKeysWhenVisible(WebElement element, String text) {
        WebElement visible = wait.until(ExpectedConditions.visibilityOf(element));
        visible.clear();
        visible.sendKeys(text);
    }

    private static void selectByVisibleTextWhenReady(WebElement selectElement, String text) {
        wait.until(ExpectedConditions.visibilityOf(selectElement));
        wait.until(ExpectedConditions.elementToBeClickable(selectElement));
        new Select(selectElement).selectByVisibleText(text);
    }

    private static void clickByXpathWhenClickable(String xpathExpression) throws InterruptedException {
    	Thread.sleep(1000); // brief pause to allow any animations to settle before finding element
        By locator = By.xpath(xpathExpression);
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.click();
    }

    protected static void waitForOverlaysToDisappear() {
        try { wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop"))); } catch (Exception ignore) {}
        try { wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load"))); } catch (Exception ignore) {}
    }

    private static void clickWithRetries(WebElement element) {
        waitForOverlaysToDisappear();
        try {
        	wait.until(ExpectedConditions.visibilityOf(element));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            element.click();
            return;
        } catch (ElementClickInterceptedException e1) {
            // try Actions click
            try {
                new Actions(driver).moveToElement(element).click().build().perform();
                return;
            } catch (Exception e2) {
                // fallback to JS click
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            }
        }
    }

    private static boolean waitForFieldByText(String fieldName, long timeoutMs) {
        long end = System.currentTimeMillis() + timeoutMs;
        By[] candidates = new By[] {
            By.xpath("//td[normalize-space(text())='"+fieldName+"']"),
            By.xpath("//div[normalize-space(text())='"+fieldName+"']"),
            By.xpath("//a[normalize-space(text())='"+fieldName+"']"),
            By.xpath("(//div[contains(@class,'ag-center-cols-container') or contains(@class,'grid') or contains(@class,'table')])[1]//*[normalize-space(text())='"+fieldName+"']")
        };
        while (System.currentTimeMillis() < end) {
            try {
                for (By locator : candidates) {
                    java.util.List<WebElement> els = driver.findElements(locator);
                    for (WebElement el : els) {
                        if (el.isDisplayed()) {
                            return true;
                        }
                    }
                }
            } catch (Exception ignore) {}
            try { Thread.sleep(250); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); break; }
        }
        return false;
    }

    private static void ensureFieldVisibleOrReAdd(String fieldName, ReAddAction reAdd) throws InterruptedException, IOException {
        waitForOverlaysToDisappear();
        try { ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0);"); } catch (Exception ignore) {}
        if (!waitForFieldByText(fieldName, 5000)) {
            reAdd.run();
            waitForOverlaysToDisappear();
            if (!waitForFieldByText(fieldName, 8000)) {
                throw new RuntimeException("Field not visible after re-adding: " + fieldName);
            }
        }
    }

    // Ensure the Add New Field modal is open by waiting for fieldname; retry clicking if needed
    private static void openAddFieldModalReliably() {
        int attempts = 0;
        while (attempts < 3) {
            clickWithRetries(Add_product_pageobject.addnewfieldbtn);
            try {
                waitForOverlaysToDisappear();
                wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.fieldname));
                return; // modal open
            } catch (Exception ignore) {
                attempts++;
                // small scroll to top and retry
                try { ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-200);"); } catch (Exception e) {}
            }
        }
        // final hard wait for late modal if it was opening
        wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.fieldname));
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
		PageFactory.initElements(driver,Add_product_pageobject.class);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		try {
			sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("numericX"));
		} catch (Throwable e) {

//			Thread.sleep(5000);
//			Add_product_pageobject.fieldname.sendKeys(formproperty().getProperty("numericX"));
//			Thread.sleep(1000);
		}

		// wait handled by helper

		clickWhenClickable(Add_product_pageobject.fieldtypemulti);
		String supp = "//label[text()=' Numeric X ']"; 

        clickByXpathWhenClickable(supp);
        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("numericX");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            clickByXpathWhenClickable(supp);
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });



	}

	public static void numericYfield() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Add_product_pageobject.class);

		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");
		sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("numericY"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("numericY"));
		selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Numeric Y");
		testcase.log(Status.INFO, "Select the field-" + new Select(Add_product_pageobject.fieldtype).getFirstSelectedOption().getText());
        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("numericY");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Numeric Y");
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });
		testcase.log(Status.INFO, "Save the field");

	}

	public static void price_group() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
		// removed fixed wait; using selectByVisibleTextWhenReady
	//	Add_product_pageobject.addnewfieldbtn.click();
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");
		sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("pricegroup"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("pricegroup"));
		selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Pricing Group");
		testcase.log(Status.INFO, "Select the field-" + new Select(Add_product_pageobject.fieldtype).getFirstSelectedOption().getText());
        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("pricegroup");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Pricing Group");
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });
		testcase.log(Status.INFO, "Save the field");

	}

	public static void multi_list_field() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);

	//	Add_product_pageobject.addnewfieldbtn.click();
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");

		sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("multilist"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("multilist"));

		selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "List");

		testcase.log(Status.INFO, "Select the field-" + new Select(Add_product_pageobject.fieldtype).getFirstSelectedOption().getText());

        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("multilist");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "List");
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });
		testcase.log(Status.INFO, "Save the field");

	}

	public static void single_list_field() throws InterruptedException, IOException {
		
		PageFactory.initElements(driver, Add_product_pageobject.class);
		 
	
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");
		sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("singlelist"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("singlelist"));

		selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "List");
		testcase.log(Status.INFO, "Select the field-" + new Select(Add_product_pageobject.fieldtype).getFirstSelectedOption().getText());
        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("singlelist");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "List");
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });
		testcase.log(Status.INFO, "Save the field");

	}

	public static void text_field() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
		// removed fixed wait; relying on waits in helpers
	// 	Add_product_pageobject.addnewfieldbtn.click();
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");
		sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("Text"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("Text"));
		selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Text");
		testcase.log(Status.INFO, "Select the field-" + new Select(Add_product_pageobject.fieldtype).getFirstSelectedOption().getText());
        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("Text");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Text");
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });
		testcase.log(Status.INFO, "Save the field");

	}

	public static void locationlist() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Add_product_pageobject.class);
		//Add_product_pageobject.addnewfieldbtn.click();
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");
		sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("locationlist"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("locationlist"));
		selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Location_List");
		testcase.log(Status.INFO, "Select the field-" + new Select(Add_product_pageobject.fieldtype).getFirstSelectedOption().getText());
        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("locationlist");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Location_List");
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });
		testcase.log(Status.INFO, "Save the field");

	}

	public static void numeric() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
	//	Add_product_pageobject.addnewfieldbtn.click();
		
//		clickWithRetries(Add_product_pageobject.addnewfieldbtn);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		
		testcase.log(Status.INFO, "Click Add new button");
		
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.fieldname));
		sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("numeric"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("numeric"));
		selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Numeric");
		testcase.log(Status.INFO, "Select the field-" + new Select(Add_product_pageobject.fieldtype).getFirstSelectedOption().getText());
        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("numeric");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, "Numeric");
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });
		testcase.log(Status.INFO, "Save the field");

	}

	public static void Blind_fabric_material() throws InterruptedException, IOException {

		PageFactory.initElements(driver, Add_product_pageobject.class);
		// removed fixed wait; relying on waits in helpers
	// 	Add_product_pageobject.addnewfieldbtn.click();
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewfieldbtn));
		openAddFieldModalReliably();
		testcase.log(Status.INFO, "Click Add new button");
		sendKeysWhenVisible(Add_product_pageobject.fieldname, formproperty().getProperty("material"));
		testcase.log(Status.INFO, "Enter field name:" + formproperty().getProperty("material"));
		selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, formproperty().getProperty("blindfabric"));
		testcase.log(Status.INFO, "Select the field-" + new Select(Add_product_pageobject.fieldtype).getFirstSelectedOption().getText());
        waitForOverlaysToDisappear();
        clickWithRetries(Add_product_pageobject.fieldsavebtn);
        final String field = formproperty().getProperty("material");
        final String type = formproperty().getProperty("blindfabric");
        ensureFieldVisibleOrReAdd(field, () -> {
            openAddFieldModalReliably();
            sendKeysWhenVisible(Add_product_pageobject.fieldname, field);
            selectByVisibleTextWhenReady(Add_product_pageobject.fieldtype, type);
            waitForOverlaysToDisappear();
            clickWithRetries(Add_product_pageobject.fieldsavebtn);
        });
		testcase.log(Status.INFO, "Save the field");
		
	}

}
