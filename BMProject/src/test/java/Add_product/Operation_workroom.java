package Add_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.aventstack.extentreports.Status;

public class Operation_workroom extends New_Blindfabric_formsetup{
	public static Properties prop4;
	private static final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	protected static void waitForOverlaysToDisappear() {
		try { wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop"))); } catch (Exception ignore) {}
		try { wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load"))); } catch (Exception ignore) {}
	}
	private static void clickWithRetries(WebElement element) {
		waitForOverlaysToDisappear();
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
			((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
			element.click();
			return;
		} catch (org.openqa.selenium.ElementClickInterceptedException e1) {
			try { new org.openqa.selenium.interactions.Actions(driver).moveToElement(element).click().build().perform(); return; } catch (Exception e2) {
				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			}
		}
	}
	private static void sendKeysWhenVisible(WebElement element, String text) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(element));
		el.clear();
		el.sendKeys(text);
	}
	
	
	public static void Add_new_process() throws InterruptedException, IOException {
		PageFactory.initElements(driver,Add_product_pageobject.class);
		File f=new File("src//main//resources//Operation_workroom.properties");
		FileInputStream fis=new FileInputStream(f);
		prop4=new Properties();
		prop4.load(fis);
		waitForOverlaysToDisappear();
		clickWithRetries(Add_product_pageobject.operation);
		clickWithRetries(Add_product_pageobject.addnewprocess);
		
		
		try {
			sendKeysWhenVisible(Add_product_pageobject.processname, prop4.getProperty("processname"));
		} catch (Exception e) {
			Thread.sleep(2000);
			Add_product_pageobject.processname.sendKeys(prop4.getProperty("processname"));
			
		}
		
		
		
		
		
		String processnamestring =prop4.getProperty("processname").replaceAll("[^0-9]", ""); 
		int nameInt = Integer.parseInt(processnamestring);
		nameInt++;
		String nameplus = prop4.getProperty("processname").replaceAll("[0-9]", "") + String.format("%02d", nameInt); 
	
		prop4.setProperty("processname", nameplus);
		
		
		
		
		sendKeysWhenVisible(Add_product_pageobject.processcode, prop4.getProperty("processcode"));
		
		
		String processcodestring =prop4.getProperty("processcode").replaceAll("[^0-9]", ""); 
		int codeInt = Integer.parseInt(processcodestring);
		codeInt++; 
		String codeplus = prop4.getProperty("processcode").replaceAll("[0-9]", "") + String.format("%02d", codeInt); 
	
		
		prop4.setProperty("processcode", codeplus);
		testcase.log(Status.INFO, "enter the process code");
		
		
		
		sendKeysWhenVisible(Add_product_pageobject.processload, prop4.getProperty("processload"));
		
		clickWithRetries(Add_product_pageobject.processhasetime);

		Thread.sleep(1000);
		
		try {
			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.costbasedon));
			Add_product_pageobject.costbasedon.click();
		} catch (Exception e) {
			clickWithRetries(Add_product_pageobject.costbasedon);
		}
		
		
		try {
			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.timeperproduct));
			Add_product_pageobject.timeperproduct.click();
		} catch (Exception e) {
			clickWithRetries(Add_product_pageobject.timeperproduct);
		}
	
		

		sendKeysWhenVisible(Add_product_pageobject.timetextbox, prop4.getProperty("time"));
		
		
		try {
			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.timeperiod));
			Add_product_pageobject.timeperiod.click();
		} catch (Exception e) {
			clickWithRetries(Add_product_pageobject.timeperiod);
		}
	
		
		try {
			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.selecttimeperiod));
			Add_product_pageobject.selecttimeperiod.click();
		} catch (Exception e) {
			clickWithRetries(Add_product_pageobject.selecttimeperiod);
		}
		
		
		//		
		//		Add_product_pageobject.pricehasecost.click();
		//		Thread.sleep(2000);
		//		Add_product_pageobject.pricehasecost.click();
		//		Thread.sleep(2000);
		sendKeysWhenVisible(Add_product_pageobject.cost, prop4.getProperty("cost"));
		
		
		try {
			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.processsave));
			Add_product_pageobject.processsave.click();
		} catch (Exception e) {
			clickWithRetries(Add_product_pageobject.processsave);
		}
		
		
		
		waitForOverlaysToDisappear();
		FileOutputStream outputStreamc = new FileOutputStream(f);
		 prop4.store(outputStreamc, prop4.getProperty(""));
		 outputStreamc.close();
		 
		 try {
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		 
		waitForOverlaysToDisappear();
		
		
		try {
			wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.fieldandvaluetag));
			Add_product_pageobject.fieldandvaluetag.click();
		} catch (Exception e) {
			clickWithRetries(Add_product_pageobject.fieldandvaluetag);
		}
		
		
	// 	js.executeScript("arguments[0].click();", Add_product_pageobject.fieldandvaluetag);
	
	}
	
	
	

	
}
