package Add_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;



public class Location_list_add extends Add_Fabric{

	private static final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	protected static void waitForOverlaysToDisappear() {
		try { wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop"))); } catch (Exception ignore) {}
		try { wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load"))); } catch (Exception ignore) {}
	}

	private static void clickWithRetries(WebElement element) {
		waitForOverlaysToDisappear();
	    wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
			element.click();
			return;
		
	}

	private static void sendKeysWhenVisible(WebElement element, String text) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(element));
		el.clear();
		el.sendKeys(text);
	}

	// Fallback: click the first visible row checkbox within the Existing Locations modal
	private static void clickFirstLocationCheckboxInModal() {
		waitForOverlaysToDisappear();
		By modalLocator = By.xpath("//div[contains(@class,'modal-content') or contains(@class,'dialog')]//div[contains(@class,'ag-root')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(modalLocator));
		By firstRowCheckbox = By.xpath("(//div[contains(@class,'ag-center-cols-container')]//div[@role='row' and @row-index>='0']//input[@type='checkbox'])[1]");
		WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(firstRowCheckbox));
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", box);
		try { wait.until(ExpectedConditions.elementToBeClickable(box)).click(); }
		catch (Throwable e) { ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", box); }
	}
	
	public static void add_location_list() throws IOException, InterruptedException {
		File f=new File("src//main//resources//option and fabric.properties");
		FileInputStream fis=new FileInputStream(f);
		Properties prop4 =new Properties();
		prop4.load(fis);
		
	//	String bg = "//*[text()=' " + formproperty().getProperty("locationlist") + "  ']";
		String bg = "//*[normalize-space()='" + formproperty().getProperty("locationlist") + "']";
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(bg))); 
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		
		
		Thread.sleep(1000);
		try {
		//	clickWithRetries(element);
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		} catch (Exception e) {
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
			
		}
		
		
		PageFactory.initElements(driver,Add_product_pageobject.class);
	   
	   
	   
	   try {
		   wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.linkoptionplus));
		   wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.linkoptionplus)).click();
		   
	} catch (Exception e) {
		Thread.sleep(2000);
		Add_product_pageobject.linkoptionplus.click();
	}
	   
	   
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.addnewoption));
		
		clickWithRetries(Add_product_pageobject.addnewoption);
		waitForOverlaysToDisappear();
		sendKeysWhenVisible(Add_product_pageobject.locationname, prop4.getProperty("location"));
		
		String fabricnamestring =prop4.getProperty("location").replaceAll("[^0-9]", ""); 
		int nameInt = Integer.parseInt(fabricnamestring);
		nameInt++; // Increment the numeric value
		String nameplus = prop4.getProperty("location").replaceAll("[0-9]", "") + String.format("%02d", nameInt); 
		
		prop4.setProperty("location", nameplus);
		
		clickWithRetries(Add_product_pageobject.locationsave);
	
		FileOutputStream outputStream = new FileOutputStream(f);
		 prop4.store(outputStream, prop4.getProperty(""));
		 outputStream.close();
	
		 
		
		 try {
			 wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.optionselectcheckbox));
			 wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.optionselectcheckbox)).click();
		} catch (Exception e) {
			 Thread.sleep(2000);
			 Add_product_pageobject.optionselectcheckbox.click();
		}
		 
		
			
			Add_product_pageobject.linkoption.click();
			
			
			
			
			
			try {
				wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.fieldsavebtn));
				wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.fieldsavebtn)).click();
			} catch (Exception e) {
				Thread.sleep(4000);
				Add_product_pageobject.fieldsavebtn.click();
				
			}
			
//			
	}
	
	
	
	
	
	
	

	
}
