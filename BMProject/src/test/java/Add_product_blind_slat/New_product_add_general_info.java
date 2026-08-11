package Add_product_blind_slat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;
import java.util.HashSet;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class New_product_add_general_info extends login_the_page {
	
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static final long DEFAULT_WAIT_SECONDS = 30;

	public static void open_setting() throws InterruptedException {
		PageFactory.initElements(driver, Add_product_pageobject.class);
		testcase = extents.createTest("open setting page& Create new product(Blind Slat");
		Actions actions = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(DEFAULT_WAIT_SECONDS));
		Thread.sleep(2000);
		Set<String> beforeHandles = new HashSet<>(driver.getWindowHandles());
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.settings));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.settings)).click();
		String newHandle = switchToNewSettingsTab(wait, beforeHandles);
		// switched to settings tab reliably
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.productcol));
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.productcol)).click();
		waitForLoaderToDisappear(wait);
	}

	private static String switchToNewSettingsTab(WebDriverWait wait, Set<String> beforeHandles) {
		wait.until(d -> d.getWindowHandles().size() > beforeHandles.size());
		Set<String> after = new HashSet<>(driver.getWindowHandles());
		after.removeAll(beforeHandles);
		if (!after.isEmpty()) {
			String handle = after.iterator().next();
			driver.switchTo().window(handle);
			return handle;
		}
		// Fallback: iterate to find a window where product column becomes visible
		for (String h : driver.getWindowHandles()) {
			try {
				driver.switchTo().window(h);
				wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.productcol));
				return h;
			} catch (Exception ignore) {}
		}
		// As a final fallback, stay on current
		return driver.getWindowHandle();
	}

	private static void waitForLoaderToDisappear(WebDriverWait wait) {
		try { wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load"))); } catch (Exception ignore) {}
		try { new WebDriverWait(driver, java.time.Duration.ofSeconds(10))
			.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".cdk-overlay-backdrop"))); } catch (Exception ignore) {}
	}
	
	public static void Create_new_slat_product() throws InterruptedException, IOException {
		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(DEFAULT_WAIT_SECONDS));
		waitForLoaderToDisappear(wait);
		File f = new File("src//main//resources//Productname.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop2 = new Properties();
		prop2.load(fis);
		String productname = prop2.getProperty("blindslatproductname");
		PageFactory.initElements(driver, Add_product_pageobject.class);
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.addproductbtn));
		try { Add_product_pageobject.addproductbtn.click(); } catch (Exception e) { js.executeScript("arguments[0].click();", Add_product_pageobject.addproductbtn); }
		testcase.log(Status.INFO, "Click Add New product button");
		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.productname));
		Add_product_pageobject.productname.clear();
		Add_product_pageobject.productname.sendKeys(prop2.getProperty("blindslatproductname"));
		testcase.log(Status.INFO, "Enter the  product name");
		String productnamenumber = prop2.getProperty("blindslatproductname").replaceAll("[^0-9]", "");
		int nameInt = Integer.parseInt(productnamenumber);
		nameInt++;
		String nameplus = prop2.getProperty("blindslatproductname").replaceAll("[0-9]", "") + String.format("%02d", nameInt);
		prop2.setProperty("blindslatproductname", nameplus);
		Add_product_pageobject.productcode.clear();
		Add_product_pageobject.productcode.sendKeys(prop2.getProperty("blindslatproductcode"));
		testcase.log(Status.INFO, "Enter the product code");
		String productdcodenumer = prop2.getProperty("blindslatproductcode").replaceAll("[^0-9]", "");
		int codeint = Integer.parseInt(productdcodenumer);
		codeint++;
		String codeplus = prop2.getProperty("blindslatproductcode").replaceAll("[0-9]", "") + String.format("%02d", codeint);
		prop2.setProperty("blindslatproductcode", codeplus);
		Add_product_pageobject.productdescription.clear();
		Add_product_pageobject.productdescription.sendKeys(prop2.getProperty("productdescription"));
		testcase.log(Status.INFO, "Enter the product description");
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.productcategory));
		Add_product_pageobject.productcategory.click();
		new WebDriverWait(driver, java.time.Duration.ofSeconds(DEFAULT_WAIT_SECONDS))
			.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[text()='" + prop2.getProperty("2") + "'])[2]")));
		String procat = "(//*[text()='" + prop2.getProperty("2") + "'])[2]";
		WebElement selectproduct = driver.findElement(By.xpath(procat));
		selectproduct.click();
		testcase.log(Status.INFO, "Select the product category");
		Select select = new Select(Add_product_pageobject.costpricecomes);
		select.selectByIndex(0);
		String CPC = select.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select the Cost Price comes from-" + CPC);
		Select select2 = new Select(Add_product_pageobject.sellingpricecomes);
		select2.selectByIndex(0);
		String SPC = select2.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select the Selling Price comes from-" + SPC);
		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.elementToBeClickable(Add_product_pageobject.newproductsavebtn)).click();
		testcase.log(Status.INFO, "Save the product");
		waitForLoaderToDisappear(wait);
		wait.until(ExpectedConditions.visibilityOf(Add_product_pageobject.heading));
		String Heading = Add_product_pageobject.heading.getText();
		if (Heading.equals(productname)) {
			testcase.log(Status.PASS, "Successfully product created  " + Heading);
		} else {
			testcase.log(Status.FAIL, "product not properly created code changed");
			Add_product_pageobject.productcode.clear();
			Add_product_pageobject.productcode.sendKeys(codeplus);
			try { Add_product_pageobject.newproductsavebtn.click(); } catch (Exception e2) { js.executeScript("arguments[0].click();", Add_product_pageobject.newproductsavebtn); }
			waitForLoaderToDisappear(wait);
			String productdcodenumernew = codeplus.replaceAll("[^0-9]", "");
			int codeintnew = Integer.parseInt(productdcodenumernew);
			codeintnew++;
			String codeplusnew = codeplus.replaceAll("[0-9]", "") + String.format("%02d", codeintnew);
			prop2.setProperty("blindslatproductcode", codeplusnew);
		}
		FileOutputStream outputStream = new FileOutputStream(f);
		prop2.store(outputStream, prop2.getProperty(""));
		outputStream.close();
	}
}
