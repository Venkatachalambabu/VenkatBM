package Job_form;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.aventstack.extentreports.Status;

public class Pricing_account_discount extends Ordering_page2_new{
	
	public static void add_discount_for_pricinggroup() throws InterruptedException, IOException {
		testcase=extents.createTest("Add Discount for account and verify price calculation on Job Form");
		
		PageFactory.initElements(driver, Account_view_pageobject.class);
		
		File fpinfo = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
		FileInputStream fisprodcut = new FileInputStream(fpinfo);
		Properties propproductinfo = new Properties();
		propproductinfo.load(fisprodcut);
		
		
		
		File f2 = new File("src//main//resources//Price_calcualtion//Orderitemprice.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);

		String productname = propproductinfo.getProperty("productname");
		String currectwindow = driver.getWindowHandle();
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.globalthreedot));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.globalthreedot)).click();
		
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.viewtag));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.viewtag)).click();
		
		
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.Account_Viewtag));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.Account_Viewtag)).click();
		testcase.log(Status.INFO, "Clicked on Account View tag from three dot option");
		
		String targetUrl = "Contacts";
		wait.until(driver -> driver.getWindowHandles().size() > 1);
		Set<String> allWindows = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(allWindows);
		for (String window : windowList) {
			driver.switchTo().window(window);
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains(targetUrl)) {
				testcase.log(Status.INFO, "Switched to window with URL:" + currentUrl);
				break;
			}
		}
		
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.pricingtag));
		Account_view_pageobject.pricingtag.click();
		Thread.sleep(3000);
		testcase.log(Status.INFO, "Clicked on Pricing tag in Account View page");
		Account_view_pageobject.pricegroupdiscounttag.click();
		testcase.log(Status.INFO, "Clicked on Pricing Group / Materials Discount tag");
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.adddiscountbtn));
		
		Account_view_pageobject.adddiscountbtn.click();
		testcase.log(Status.INFO, "Clicked on Add Discount button");
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.pricegroupdiscountheading));
		String headingtext = Account_view_pageobject.pricegroupdiscountheading.getText();
		testcase.log(Status.INFO, "Price Group Discount popup showing: <span style='color:yellow;'>" + headingtext+ "</span></b>");

		
		
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.adddiscountpricegroup));
		Account_view_pageobject.adddiscountpricegroup.sendKeys("10");
		testcase.log(Status.INFO, "Entered discount percentage for Price Group: 10%");
		
//		
//		Account_view_pageobject.overridetoggle.click();
//		Thread.sleep(1000);
//		
		
		
		Account_view_pageobject.selectproduct.click();
		testcase.log(Status.INFO, "Clicked on Select Product dropdown");
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.searchproduct));
		Account_view_pageobject.searchproduct.click();
		Account_view_pageobject.searchproduct.sendKeys(productname);
		testcase.log(Status.INFO, "Entered product name in search box: " + productname);
		
		
		Thread.sleep(2000);
		Account_view_pageobject.selectproductoption.click();
		testcase.log(Status.INFO, "Selected product from product dropdown");
		Thread.sleep(2000);
		Account_view_pageobject.selectpricegroup.click();
		testcase.log(Status.INFO, "Clicked on Select Price Group dropdown");
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.selectpricegroupoption));
		Account_view_pageobject.selectpricegroupoption.click();
	testcase.log(Status.INFO, "Selected All Price Group option");
		
		Account_view_pageobject.adddiscountpricegroup.click();
	
		
		Account_view_pageobject.pricediscountsavebtn.click();
		testcase.log(Status.INFO, "Clicked on Price Discount Save button");
		Thread.sleep(2000);
		
		captureToastAndScreenshot("Price group discount added successfully");
		
		
		
		
		try {
			Account_view_pageobject.pricegroupdiscounttag.click();
		} catch (Exception e) {
			
			Account_view_pageobject.pricediscountcancelbtn.click();
			Thread.sleep(1000);
			
		}
		
		
		
		driver.switchTo().window(currectwindow);
		testcase.log(Status.INFO, "Switched back to Job Form window");
		Account_view_pageobject.productroller1.click();
		
		testcase.log(Status.INFO, "open order item to verify price after discount applied");
     	Thread.sleep(6000);
		
     	
     	
     	
     	
     	

		
		try {
            if (Account_view_pageobject.pricewarningpopup.isDisplayed()) {
                
                testcase.log(Status.INFO, "Price Warning Popup is displayed");
//                System.out.println("Price Warning Popup is displayed");
                Account_view_pageobject.pricewarningpopupupdatebtn.click();
                
                } 
            
		else {
			
			testcase.log(Status.INFO, "Price Warning Popup is not displayed");
			System.out.println("Price Warning Popup is not displayed");
	}
		}
             catch (Exception e) {
            	Thread.sleep(4000);
        		
            	
            	try {
            		if (Account_view_pageobject.pricewarningpopup.isDisplayed()) {
            			
            			testcase.log(Status.INFO, "Price Warning Popup is displayed");
//            			System.out.println("Price Warning Popup is displayed");
            			Account_view_pageobject.pricewarningpopupupdatebtn.click();
            			
            			} else {
            				
            				testcase.log(Status.INFO, "Price Warning Popup is not displayed");
            				System.out.println("Price Warning Popup is not displayed");
            		}
				} catch (Exception e2) {
					testcase.log(Status.INFO, "Price Warning Popup is not displayed");
					System.out.println("Price Warning Popup is not displayed");
				}
        		
        		
        		
        		
            }
		
		Thread.sleep(2000);
		
		Account_view_pageobject.productiontab.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Clicked on Production tab in Order Item");
		
		
		
		
		try {
			String price_table_cost = Account_view_pageobject.pricetablecost.getAttribute("value").substring(2);
			
//			System.out.println("Price Table Cost after discount applied: " + price_table_cost);
			
			testcase.log(Status.INFO, "Price Table Cost after discount applied: " + price_table_cost);
			
			
			String Old_price_table_cost = prop4.getProperty("pricetableprice");
			
			double old_price = Double.parseDouble(Old_price_table_cost);
			
			double new_price = Double.parseDouble(price_table_cost);
			
			double pricecaluclation=old_price-(old_price*0.10);
			pricecaluclation = Math.round(pricecaluclation * 100.0) / 100.0;
			String expected_price_table_cost = String.format("%.2f", pricecaluclation);
			
			if (expected_price_table_cost.equals(price_table_cost)) {
				System.out.println("Price Table Cost is correct after discount applied: " + price_table_cost);
				testcase.log(Status.PASS, "Price Table Cost is correct after discount applied: " + price_table_cost);
			} else {
				System.err.println("Price Table Cost is incorrect after discount applied. Expected: "
						+ expected_price_table_cost + ", Actual: " + price_table_cost);
				testcase.log(Status.FAIL, "Price Table Cost is incorrect after discount applied. Expected: "
						+ expected_price_table_cost + ", Actual: " + price_table_cost);
			}
			

		
		} catch (Exception e) {
			testcase.log(Status.WARNING, "Failed to retrieve Price Table Cost may be this is BOM product " + e.getMessage());
			System.err.println("Failed to retrieve Price Table Cost or Option Price: " + e.getMessage());
		
		}
		
		
		
		String optionandprice = getFirstNonZeroSellingOptionAndPrice();
		String optionName = "";
		String priceValue = "";
		if (!optionandprice.isEmpty()) {
		    String[] parts = optionandprice.split("\\|");
		     optionName = parts[0];
		     priceValue = parts[1];
		   
		}
		 System.out.println("Option=" + optionName + " Price=" + priceValue);
		Thread.sleep(1500);
		
		
		
		
		Account_view_pageobject.productcancelbtn.click();
		
		testcase.log(Status.INFO, "Closed the Order Item ");
		
		driver.switchTo().window(windowList.get(1));
		
		testcase.log(Status.INFO, "Switched to Account View window to add option discount");
		
		Thread.sleep(2000);
		
		
		Account_view_pageobject.optiondiscounttag.click();
		testcase.log(Status.INFO, "Clicked on Option Discount tag");
		
		
		
		
		try {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.adddiscountbtn));
			wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.adddiscountbtn));
			
			Account_view_pageobject.adddiscountbtn.click();
			testcase.log(Status.INFO, "Clicked on Add Discount button under Option Discount tag");
		} catch (Exception e) {
			Thread.sleep(12000);
			Account_view_pageobject.adddiscountbtn.click();
			testcase.log(Status.INFO, "Clicked on Add Discount button under Option Discount tag");
		}
		
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.optiondiscountheading));
		String heading = Account_view_pageobject.optiondiscountheading.getText();
		testcase.log(Status.INFO, "option discount popup showing: <span style='color:yellow;'>" + heading+ "</span></b>");
		
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.adddiscountoption));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.adddiscountoption));
		Account_view_pageobject.adddiscountoption.sendKeys("12");
		testcase.log(Status.INFO, "Entered discount percentage for Option: 12%");
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.optionname));
		Account_view_pageobject.optionname.click();
		
		testcase.log(Status.INFO, "Clicked on Option Name dropdown");
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.optionsearch));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.optionsearch));
		Account_view_pageobject.optionsearch.click();
		Account_view_pageobject.optionsearch.sendKeys(optionName);
		Thread.sleep(3000);
		testcase.log(Status.INFO, "Entered option name in search box: " + optionName);
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.optionselect));
		Account_view_pageobject.optionselect.click();
		Thread.sleep(2000);
		
		
		testcase.log(Status.INFO, "Selected option from option dropdown");
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.selectproductoptiondiscount));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.selectproductoptiondiscount));
		
		Account_view_pageobject.selectproductoptiondiscount.click();
		
		testcase.log(Status.INFO, "Clicked on Select Product dropdown in Option Discount popup");
		wait.until(ExpectedConditions.visibilityOf(Account_view_pageobject.searchproductoptiondiscount));
		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.searchproductoptiondiscount));
		Account_view_pageobject.searchproductoptiondiscount.click();
		
//		Account_view_pageobject.searchproductoptiondiscount.sendKeys(productname);
//		testcase.log(Status.INFO, "Entered product name in search box: " + productname);
		
		
		
		
		
		
		
		try {
			Account_view_pageobject.searchproductoptiondiscount.sendKeys(productname);
			testcase.log(Status.INFO, "Entered product name in search box: " + productname);
			Thread.sleep(2000);
			Account_view_pageobject.selectproductoptiondiscountoption.click();
		} catch (Exception e) {
			
			
			Account_view_pageobject.searchproductoptiondiscount.clear();
			Thread.sleep(2000);
			Account_view_pageobject.adddiscountoption.click();
			Thread.sleep(1000);
			Account_view_pageobject.optiondiscountsavebtn.click();
			Thread.sleep(1000);
			Account_view_pageobject.selectproductoptiondiscount.click();
			Thread.sleep(1000);
			Account_view_pageobject.selectproductoptiondiscountoption.click();
		}

//		wait.until(ExpectedConditions.elementToBeClickable(Account_view_pageobject.selectproductoptiondiscountoption));
//		Account_view_pageobject.selectproductoptiondiscountoption.click();
		testcase.log(Status.INFO, "Selected product from product dropdown in Option Discount popup");
		Account_view_pageobject.adddiscountoption.click();
		Thread.sleep(2000);
		Account_view_pageobject.optiondiscountsavebtn.click();
		testcase.log(Status.INFO, "Clicked on Option Discount Save button");
		Thread.sleep(2000);
		driver.close();
		driver.switchTo().window(currectwindow);
		testcase.log(Status.INFO, "Switched back to Job Form window");
		
		Account_view_pageobject.productroller1.click();
		Thread.sleep(4000);
		
		testcase.log(Status.INFO, "open order item to verify option price after discount applied");
		try {
            if (Account_view_pageobject.pricewarningpopup.isDisplayed()) {
                
                testcase.log(Status.INFO, "Price Warning Popup is displayed");
                System.out.println("Price Warning Popup is displayed");
                Account_view_pageobject.pricewarningpopupupdatebtn.click(); 
                
                } 
            
		else {
			
			testcase.log(Status.INFO, "Price Warning Popup is not displayed");
			System.out.println("Price Warning Popup is not displayed");
	}
		}
             catch (Exception e) {
            	
        		
        		
        		try {
        			Thread.sleep(2000);
            		
            		if (Account_view_pageobject.pricewarningpopup.isDisplayed()) {
            			
            			testcase.log(Status.INFO, "Price Warning Popup is displayed");
            			System.out.println("Price Warning Popup is displayed");
            			Account_view_pageobject.pricewarningpopupupdatebtn.click();
            			
            			} else {
            				
            				testcase.log(Status.INFO, "Price Warning Popup is not displayed");
            				System.out.println("Price Warning Popup is not displayed");
            		}
				} catch (Exception e2) {
					// TODO: handle exception
				}
        		
            }
		
		Thread.sleep(2000);
		
		Account_view_pageobject.productiontab.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Clicked on Production tab in Order Item");
		
		if (optionName.isEmpty()) {
			testcase.log(Status.WARNING, "No valid selling option with price found to verify option discount");
			System.out.println("No valid selling option with price found to verify option discount");
			Account_view_pageobject.productcancelbtn.click();
			testcase.log(Status.INFO, "Closed the Order Item ");
		}else {
			
		
		WebElement optionpriceelement = driver.findElement(
				By.xpath("//*[@id='heightchanges']//span[text()='" + optionName + "']/following::div[4]/input"));
		
		
		testcase.log(Status.INFO, "Located option price element for option: " + optionName); 
		
		String optionpriceafterdiscount = String.format(
		        "%.2f",
		        Double.parseDouble(optionpriceelement.getAttribute("value").substring(2))
		);
		
		

//		double price = Double.parseDouble(optionpriceafterdiscount);
//
//		optionpriceafterdiscount = String.format("%.2f", price);
		
//		System.out.println("Option Price after discount applied: " + optionpriceafterdiscount);
		
		testcase.log(Status.INFO, "Option Price after discount applied: " + optionpriceafterdiscount);
		
		double option_price = Double.parseDouble(priceValue);
		
//		double option_price_afterdiscount = Double.parseDouble(optionpriceafterdiscount);
		
		double option_price_caluclation=option_price-(option_price*0.12);
		option_price_caluclation = Math.round(option_price_caluclation * 100.0) / 100.0;
		String expected_option_price = String.format("%.2f", option_price_caluclation);
		if (expected_option_price.equals(optionpriceafterdiscount)) {
//			System.out.println("Option Price is correct after discount applied: " + optionpriceafterdiscount);
			testcase.log(Status.PASS, "Option Price is correct after discount applied: " + optionpriceafterdiscount);
		} else {
			System.err.println("Option Price is incorrect after discount applied. Expected: " + expected_option_price
					+ ", Actual: " + optionpriceafterdiscount);
			testcase.log(Status.FAIL, "Option Price is incorrect after discount applied. Expected: "
					+ expected_option_price + ", Actual: " + optionpriceafterdiscount);
		}
		
		Account_view_pageobject.productcancelbtn.click();
		testcase.log(Status.INFO, "Closed the Order Item ");
		}
		
		
		
		
	}
	
	
	public static String getFirstNonZeroSellingOptionAndPrice() {

	    List<WebElement> alloptions = driver.findElements(
	            By.xpath("//*[@id='heightchanges']/div[2]/div[1]/form/div/div/div[1]/span")
	    );

	    List<WebElement> allprices = driver.findElements(
	            By.xpath("//*[@id='heightchanges']/div[2]/div[1]/form/div/div/div[5]/input")
	    );

	    int size = Math.min(alloptions.size(), allprices.size());
	    if (size <= 1) return "";  

	    // skip index 0 => "Price table cost"
	    for (int i = 2; i < size; i++) {

	        String optionText = alloptions.get(i).getText() == null ? "" : alloptions.get(i).getText().trim();

	        String rawPrice = allprices.get(i).getAttribute("value");
	        rawPrice = (rawPrice == null) ? "" : rawPrice.trim();

	        if (rawPrice.isEmpty() || rawPrice.equals("-")) continue;

	        // "£ 551.23" -> "551.23"
	        String numeric = rawPrice.replaceAll("[^0-9.]", "");
	        if (numeric.isEmpty()) continue;

	        double val;
	        try {
	            val = Double.parseDouble(numeric);
	        } catch (Exception e) {
	            continue;
	        }

	        if (val > 0.0) {
	            // ✅ force 2 decimals: 551.23
	            String price2dp = String.format(java.util.Locale.US, "%.2f", val);

	            // ✅ return "OptionName|Price"
	            return optionText + "|" + price2dp;

	            // If you prefer "OptionName=Price" use:
	            // return optionText + "=" + price2dp;
	        }
	    }

	    return "";
	}

	
	
	private static final org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(
			driver, Duration.ofSeconds(20));

}
