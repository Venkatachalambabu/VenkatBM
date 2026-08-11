package Add_product_blind_slat;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Price_tabel extends New_Slat_formsetup {

	public static void Create_new_price_table() throws IOException, InterruptedException {

		PageFactory.initElements(driver, Price_table_pageobject.class);
		Thread.sleep(2000);

		File f = new File("src//main//resources//FormSetup.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop5 = new Properties();
		prop5.load(fis);

		String substring = "//*[text()=' " + prop5.getProperty("pricegroup") + "  ']";

		WebElement priceelement = driver.findElement(By.xpath(substring));

		Actions actions = new Actions(driver);

		actions.moveToElement(priceelement).moveToElement(priceelement, -80, 0).click().build().perform();

		Thread.sleep(4000);

		File f2 = new File("src//main//resources//option and slat.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);

		String pricerstring = prop4.getProperty("addpricegroup").replaceAll("[^0-9]", "");
		int pricerInt = Integer.parseInt(pricerstring);
		pricerInt--;
		String priceplus = prop4.getProperty("addpricegroup").replaceAll("[0-9]", "")
				+ String.format("%02d", pricerInt);
	

		String pricegroup = "//*[text()=' " + priceplus + "  ']";

		WebElement element2 = driver.findElement(By.xpath(pricegroup));
		element2.click();

		Thread.sleep(6000);

		int row = 4;
		int column = 4;

		for (int i = 1; i <= row; i++) {

			Price_table_pageobject.widthplus.click();

			Thread.sleep(1000);
			if (i <= row - 1) {
				Price_table_pageobject.dropplus.click();
				Thread.sleep(3000);
			}

			String widthrow = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[" + i + "]";
			WebElement widthrowelement = driver.findElement(By.xpath(widthrow));

			int value = i * 500;

			Actions action = new Actions(driver);
			action.doubleClick(widthrowelement).build().perform();
			action.sendKeys(Keys.BACK_SPACE).build().perform();
			action.sendKeys(widthrowelement, String.valueOf(value)).build().perform();
		

			Thread.sleep(3000);

			String dropcolumn = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[1]/div[" + (i + 1) + "]/div[2]";
			WebElement dropcolumnelement = driver.findElement(By.xpath(dropcolumn));

			Actions action2 = new Actions(driver);
			action2.doubleClick(dropcolumnelement).build().perform();
			Thread.sleep(3000);

			String dropcolumn2 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[1]/div[" + (i + 1) + "]/div[2]";
			WebElement dropcolumnelement2 = driver.findElement(By.xpath(dropcolumn2));

			action2.sendKeys(Keys.BACK_SPACE).build().perform();
			Thread.sleep(2000);
			action2.sendKeys(Keys.BACK_SPACE).build().perform();
			Thread.sleep(2000);
			
			String dropcolumn3 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[1]/div[" + (i + 1) + "]/div[2]";
			WebElement dropcolumnelement3 = driver.findElement(By.xpath(dropcolumn3));
			
			action2.sendKeys(dropcolumnelement3, String.valueOf(value)).build().perform();
			Thread.sleep(1000);

			action.sendKeys(Keys.ENTER).build().perform();
			Thread.sleep(3000);

//			// *[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[2]/div[1]
//			int value2 = i * 10;
//			int value3 = value2 * 2;
//			int value4 = value2 + 10;
//			
//			String row1 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[2]/div["+i+"]";
//			WebElement row1element2 = driver.findElement(By.xpath(row1));
//
//			Actions action3 = new Actions(driver);
//			action3.doubleClick(row1element2).build().perform();
//			Thread.sleep(1000);
//
//			String row2 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[2]/div["+i+"]";
//			WebElement row1element3 = driver.findElement(By.xpath(row2));
//			System.out.println(row2);
//			action3.sendKeys(Keys.BACK_SPACE).build().perform();
//			Thread.sleep(2000);
//			action3.sendKeys(row1element3, String.valueOf(value2)).build().perform();
//
//			Thread.sleep(3000);
//
//			if (i < 4) {
//
//				String column1 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div["+(i + 2)+"]/div[1]";
//				WebElement column1element1 = driver.findElement(By.xpath(column1));
//
//				Actions action4 = new Actions(driver);
//				action4.doubleClick(column1element1).build().perform();
//				Thread.sleep(1000);
//
//				String column2 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div["+(i + 2)+"]/div[1]";
//				System.out.println(column2);
//				WebElement column1element2 = driver.findElement(By.xpath(column2));
//				action4.sendKeys(Keys.BACK_SPACE).build().perform();
//				Thread.sleep(2000);
//				action4.sendKeys(column1element2, String.valueOf(value3)).build().perform();
//
//				Thread.sleep(3000);
//			}
//			
//			
//			
//			if (i < 4) {
//
//				String row4 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[3]/div["+(i+1)+"]";
//				WebElement row1element4 = driver.findElement(By.xpath(row4));
//
//				Actions action6 = new Actions(driver);
//				action6.doubleClick(row1element4).build().perform();
//				Thread.sleep(1000);
//
//				String row5 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[3]/div["+(i+1)+"]";
//				WebElement row1element5 = driver.findElement(By.xpath(row5));
//				System.out.println(row5);
//				action6.sendKeys(Keys.BACK_SPACE).build().perform();
//				Thread.sleep(2000);
//				action6.sendKeys(row1element5, String.valueOf(value3)).build().perform();
//
//				Thread.sleep(3000);
		
		
		}
			
			
			
			 for (int k = 1; k <= row; k++) {
		            for (int j = 1; j <= column; j++)
			
		            {
		            	String row4 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div["+(k+1)+"]/div["+j+"]";
		            	 double value2 = (k - 1) * column * 10 + j * 10;
		            	
		            	WebElement row1element4 = driver.findElement(By.xpath(row4));
		            	
		            					Actions action6 = new Actions(driver);
		            					action6.doubleClick(row1element4).build().perform();
		            					Thread.sleep(1000);
		            	
		            					String row5 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div["+(k+1)+"]/div["+j+"]";
		            					WebElement row1element5 = driver.findElement(By.xpath(row5));
		            				
		            					action6.sendKeys(Keys.BACK_SPACE).build().perform();
		            					Thread.sleep(2000);
		            					action6.sendKeys(Keys.BACK_SPACE).build().perform();
		            					Thread.sleep(2000);
		            					String row6 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div["+(k+1)+"]/div["+j+"]";
		            					WebElement row1element6 = driver.findElement(By.xpath(row6));
		            					action6.sendKeys(row1element6, String.valueOf(value2)).build().perform();
		            	
		            					Thread.sleep(3000);
		            }
		            }
//			
			
			
			 Price_table_pageobject.pricearrow.click();
			 
			 Thread.sleep(2000);
			 
			 Actions action = new Actions(driver);
				action.doubleClick( Price_table_pageobject.supplierdiscount).build().perform();
				action.sendKeys(Keys.BACK_SPACE).build().perform();
				action.sendKeys( Price_table_pageobject.supplierdiscount, "20").build().perform();
			 
				action.doubleClick( Price_table_pageobject.domesticmarkup).build().perform();
				action.sendKeys(Keys.BACK_SPACE).build().perform();
				action.sendKeys( Price_table_pageobject.domesticmarkup, "5").build().perform();
				 Thread.sleep(2000);

			 Select select =new Select(Price_table_pageobject.markupselect);
			 select.selectByIndex(2);
			 Thread.sleep(1000);
			 
Price_table_pageobject.pricetabelsave.click();

Thread.sleep(2000);


Price_table_pageobject.saveokbtn.click();

Thread.sleep(2000);
Actions actionpice = new Actions(driver);

actionpice.moveToElement(priceelement).moveToElement(priceelement, -80, 0).click().build().perform();
		}

	
}

