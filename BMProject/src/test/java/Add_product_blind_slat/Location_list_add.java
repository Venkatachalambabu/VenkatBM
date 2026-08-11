package Add_product_blind_slat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Add_product.Add_product_pageobject;

import java.time.Duration;



public class Location_list_add extends Add_Fabric{

	private static final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	private static void waitForOverlaysToDisappear() {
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
			try {
				new org.openqa.selenium.interactions.Actions(driver).moveToElement(element).click().build().perform();
				return;
			} catch (Exception e2) {
				((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
			}
		}
	}

	private static void sendKeysWhenVisible(WebElement element, String text) {
		WebElement el = wait.until(ExpectedConditions.visibilityOf(element));
		el.clear();
		el.sendKeys(text);
	}

	public static void add_location_list() throws IOException, InterruptedException {
		File f=new File("src//main//resources//option and slat.properties");
		FileInputStream fis=new FileInputStream(f);
		Properties prop4 =new Properties();
		prop4.load(fis);

		String bg = "//*[text()=' " + formproperty().getProperty("locationlist") + "  ']";
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(bg)));
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		clickWithRetries(element);
		PageFactory.initElements(driver,Add_product_pageobject.class);
		clickWithRetries(Add_product_pageobject.linkoptionplus);
		waitForOverlaysToDisappear();
		clickWithRetries(Add_product_pageobject.addnewoption);
		waitForOverlaysToDisappear();
		sendKeysWhenVisible(Add_product_pageobject.locationname, prop4.getProperty("location"));

		String fabricnamestring =prop4.getProperty("location").replaceAll("[^0-9]", ""); 
		int nameInt = Integer.parseInt(fabricnamestring);
		nameInt++;
		String nameplus = prop4.getProperty("location").replaceAll("[0-9]", "") + String.format("%02d", nameInt);
		prop4.setProperty("location", nameplus);

		clickWithRetries(Add_product_pageobject.locationsave);
		FileOutputStream outputStream = new FileOutputStream(f);
		prop4.store(outputStream, prop4.getProperty(""));
		outputStream.close();
		 Thread.sleep(2000);
		 Add_product_pageobject.optionselectcheckbox.click();
			
			Add_product_pageobject.linkoption.click();
			Thread.sleep(2000);
			Add_product_pageobject.fieldsavebtn.click();

	}
	
	
	
	
	
	
	

	
}
