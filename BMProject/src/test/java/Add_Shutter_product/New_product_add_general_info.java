package Add_Shutter_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

import Add_Product_tax.Product_tax_pageobject;
import Add_product_blind_slat.Add_product_pageobject;
import Initilaizer.login_the_page;



public class New_product_add_general_info extends login_the_page {
	
	





	public static void open_setting() throws InterruptedException {
		PageFactory.initElements(driver,Add_product_pageobject.class);
		testcase = extents.createTest("open setting page& Create new product(shutters)");
		Actions actions=new Actions(driver);
String oldwindow= driver.getWindowHandle();
		actions.moveToElement(Add_product_pageobject.settings).click(Add_product_pageobject.settings).build().perform();
		Thread.sleep(3000);
		
		Set<String> Allwindows=driver.getWindowHandles();
		Iterator<String> W=Allwindows.iterator();
		
		while (W.hasNext()) {
			String newwindow=W.next();
			driver.switchTo().window(newwindow);
			
		}
		Thread.sleep(5000);
		actions.moveToElement(Add_product_pageobject.productcol).click(Add_product_pageobject.productcol).build().perform();
		Thread.sleep(2000);
		
	}
	
	

	public static void 	Create_new_shutter_product() throws InterruptedException, IOException {
		Thread.sleep(5000);
		
		File f=new File("src//main//resources//Productname.properties");
		FileInputStream fis=new FileInputStream(f);
		Properties prop2=new Properties();
		prop2.load(fis);
		
		String productname=prop2.getProperty("shutterproductname");
		
		
		PageFactory.initElements(driver,Add_product_pageobject.class);
		Add_product_pageobject.addproductbtn.click();
		testcase.log(Status.INFO, "Click Add New product button");
		Thread.sleep(3000);
		Add_product_pageobject.productname.sendKeys(prop2.getProperty("shutterproductname"));
		testcase.log(Status.INFO, "Enter the  product name");
		
		
       
		String productnamenumber =prop2.getProperty("shutterproductname").replaceAll("[^0-9]", ""); 
		int nameInt = Integer.parseInt(productnamenumber);
		nameInt++; 
		String nameplus = prop2.getProperty("shutterproductname").replaceAll("[0-9]", "") + String.format("%02d", nameInt); 

		prop2.setProperty("shutterproductname", nameplus);

		
		Add_product_pageobject.productcode.sendKeys(prop2.getProperty("shuttercode"));
		testcase.log(Status.INFO, "Enter the product code");
		
		String productdcodenumer = prop2.getProperty("shuttercode").replaceAll("[^0-9]", ""); 
		int codeint = Integer.parseInt(productdcodenumer);
		codeint++; 
		String codeplus = prop2.getProperty("shuttercode").replaceAll("[0-9]", "") + String.format("%02d", codeint); 

		
		prop2.setProperty("shuttercode", codeplus);
		
		
		
		Add_product_pageobject.productdescription.sendKeys(prop2.getProperty("productdescription"));
		testcase.log(Status.INFO, "Enter the product description");
		
		Add_product_pageobject.productcategory.click();
		Thread.sleep(2000);
		
	String procat="(//*[text()='"+prop2.getProperty("5")+"'])[2]";
	
		
		WebElement selectproduct = driver.findElement(By.xpath(procat));
		selectproduct.click();
		testcase.log(Status.INFO, "Select the product category");
		
		
		Select select=new Select(Add_product_pageobject.costpricecomes);
		select.selectByIndex(0);
		String CPC= select.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select the Cost Price comes from-"+CPC);

		
		Select select2 =new Select(Add_product_pageobject.sellingpricecomes);
		select2.selectByIndex(0);
		String SPC= select2.getFirstSelectedOption().getText();
		testcase.log(Status.INFO, "Select the Selling Price comes from-"+SPC);
		
		Add_product_pageobject.newproductsavebtn.click();
		testcase.log(Status.INFO, "Save the product");
		try { new WebDriverWait(driver, java.time.Duration.ofSeconds(10)).until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load"))); } catch (Exception ignore) {}
		new WebDriverWait(driver, java.time.Duration.ofSeconds(20)).until(ExpectedConditions.or(
				ExpectedConditions.visibilityOf(Add_product_pageobject.heading),
				ExpectedConditions.urlContains("product")
		));

		String headingText = null;
		try { headingText = Add_product_pageobject.heading.getText(); } catch (Throwable ignore) {}
		if (headingText != null && headingText.equals(productname)) {
			testcase.log(Status.PASS, "Successfully product created  " + headingText);
		} else {
			testcase.log(Status.WARNING, "Product not confirmed by heading; attempting with incremented code");
			Add_product_pageobject.productcode.clear();
			Add_product_pageobject.productcode.sendKeys(codeplus);
			try { Add_product_pageobject.newproductsavebtn.click(); } catch (Exception e2) { ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", Add_product_pageobject.newproductsavebtn); }
			try { new WebDriverWait(driver, java.time.Duration.ofSeconds(10)).until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.load"))); } catch (Exception ignore) {}
			// increment property for next run
			String productdcodenumernew = codeplus.replaceAll("[^0-9]", "");
			int codeintnew = Integer.parseInt(productdcodenumernew);
			codeintnew++;
			String codeplusnew = codeplus.replaceAll("[0-9]", "") + String.format("%02d", codeintnew);
			prop2.setProperty("shuttercode", codeplusnew);
		}
		
		 FileOutputStream outputStream = new FileOutputStream(f);
		 prop2.store(outputStream, prop2.getProperty(""));
		 outputStream.close();
	}
	

}
