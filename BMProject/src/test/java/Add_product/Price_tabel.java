package Add_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

public class Price_tabel extends New_Blindfabric_formsetup {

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

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		actions.moveToElement(priceelement).moveToElement(priceelement, -80, 0).click().build().perform();

		Thread.sleep(4000);

		File f2 = new File("src//main//resources//option and fabric.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);

		String pricerstring = prop4.getProperty("addpricegroup").replaceAll("[^0-9]", "");
		int pricerInt = Integer.parseInt(pricerstring) - 1;
		// pricerInt--;
		String priceplus = prop4.getProperty("addpricegroup").replaceAll("[0-9]", "")
				+ String.format("%02d", pricerInt);

		String pricegroup = "//*[text()=' " + priceplus + "  ']";

//		WebElement element2 = driver.findElement(By.xpath(pricegroup));
//		element2.click();

		WebElement element2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(pricegroup)));
		element2.click();

//		Thread.sleep(6000);

		int row = 4;
		int column = 4;

		for (int i = 1; i <= row; i++) {

			// Price_table_pageobject.widthplus.click();
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.widthplus));

			try {
				wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.widthplus)).click();
			}

			Thread.sleep(1000);
			if (i <= row - 1) {

				Thread.sleep(2000);
				wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.dropplus));
				try {
					wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.dropplus)).click();
				} catch (Exception e) {
					Thread.sleep(1000);
					wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.dropplus)).click();
				}

				// Price_table_pageobject.dropplus.click();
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
				String row4 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[" + (k + 1) + "]/div["
						+ j + "]";
				double value2 = (k - 1) * column * 10 + j * 10;

				WebElement row1element4 = driver.findElement(By.xpath(row4));

				Actions action6 = new Actions(driver);
				action6.doubleClick(row1element4).build().perform();
				Thread.sleep(1000);

				String row5 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[" + (k + 1) + "]/div["
						+ j + "]";
				WebElement row1element5 = driver.findElement(By.xpath(row5));

				action6.sendKeys(Keys.BACK_SPACE).build().perform();
				Thread.sleep(2000);
				action6.sendKeys(Keys.BACK_SPACE).build().perform();
				Thread.sleep(2000);
				String row6 = "//*[@id='pricegroup0']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[" + (k + 1) + "]/div["
						+ j + "]";
				WebElement row1element6 = driver.findElement(By.xpath(row6));
				action6.sendKeys(row1element6, String.valueOf(value2)).build().perform();

				Thread.sleep(3000);
			}
		}

		// Price_table_pageobject.pricearrow.click();

		Thread.sleep(2000);

		Actions action = new Actions(driver);
		action.doubleClick(Price_table_pageobject.supplierdiscount).build().perform();
		action.sendKeys(Keys.BACK_SPACE).build().perform();
		action.sendKeys(Price_table_pageobject.supplierdiscount, "20").build().perform();

		action.doubleClick(Price_table_pageobject.domesticmarkup).build().perform();
		action.sendKeys(Keys.BACK_SPACE).build().perform();
		action.sendKeys(Price_table_pageobject.domesticmarkup, "5").build().perform();
		Thread.sleep(2000);

		Select select = new Select(Price_table_pageobject.markupselect);
		select.selectByIndex(1);
		Thread.sleep(1000);

		wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.pricetabelsave)).click();
		wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.saveokbtn)).click();

//		Price_table_pageobject.pricetabelsave.click();
//
//		Thread.sleep(2000);
//
//		Price_table_pageobject.saveokbtn.click();

		Thread.sleep(2000);
		Actions actionpice = new Actions(driver);

		actionpice.moveToElement(priceelement).moveToElement(priceelement, -80, 0).click().build().perform();
	}

	public static void recipeSetup() throws InterruptedException, IOException {

		testcase = extents.createTest("Recipe Setup - Link Options and Configure Fields");
		PageFactory.initElements(driver, Price_table_pageobject.class);
		Thread.sleep(2000);

		Add_Fabric.storeFabricOptionNames();
		Thread.sleep(1000);
		Add_Option_Multi.storeAlltheOptionNames();
		Thread.sleep(1000);
		Add_Option_Single.storeSingleOptionNames();

		waitForOverlaysToDisappear();

		String[] checkboxXpaths = {
				"//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[7]/div[1]/div/div/div/div[2]",
				"//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[8]/div[1]/div/div/div/div[2]",
				"//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[9]/div[1]/div/div/div/div[2]" };

		for (int i = 0; i < checkboxXpaths.length; i++) {
			waitForOverlaysToDisappear();
			WebElement checkbox = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(checkboxXpaths[i])));
			Thread.sleep(1000);
			try {
				wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
			} catch (Exception e) {
				Thread.sleep(1000);
				((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
			}
			Thread.sleep(500);
			testcase.log(Status.INFO, "Clicked checkbox " + (i + 1) + " of 3 in recipe setup");
		}

		testcase.log(Status.PASS, "All 3 recipe setup checkboxes clicked");

		Thread.sleep(2000);
		// ── Click Create New Recipe button ──
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.recipeButton)).click();
		testcase.log(Status.INFO, "Clicked Create New Recipe button");

		// ── Click Yes on the confirmation popup ──
		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.okbtn));
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.okbtn)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.okbtn)).click();
		}
		testcase.log(Status.INFO, "Clicked Yes — add all sub fields and options to recipe");

		// ── Create New Recipe modal — enter name ──

		waitForOverlaysToDisappear();

		File rf = new File("src//main//resources//FormSetup.properties");
		FileInputStream rfis = new FileInputStream(rf);
		Properties recipeProp = new Properties();
		recipeProp.load(rfis);
		rfis.close();

		String currentRecipeName = recipeProp.getProperty("recipename");

		Thread.sleep(1000);
		wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.recipeName));
		wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.recipeName));
		Price_table_pageobject.recipeName.clear();
		Thread.sleep(300);
		Price_table_pageobject.recipeName.sendKeys(currentRecipeName);
		testcase.log(Status.INFO, "Entered recipe name: " + currentRecipeName);

		// ── Click Done ──
		waitForOverlaysToDisappear();
		wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.recipeDoneBtn)).click();
		testcase.log(Status.PASS, "Recipe created successfully: " + currentRecipeName);

		// ── Increment for next run ──
		String digits = currentRecipeName.replaceAll("[^0-9]", "");
		String letters = currentRecipeName.replaceAll("[0-9]", "");
		int num = Integer.parseInt(digits);
		num++;
		String nextRecipeName = letters + String.format("%03d", num);
		recipeProp.setProperty("recipename", nextRecipeName);

		FileOutputStream rfos = new FileOutputStream(rf);
		recipeProp.store(rfos, recipeProp.getProperty(""));
		rfos.close();

		Thread.sleep(2000);
		// ── Open dropdown for the specific recipe just created ──
		waitForOverlaysToDisappear();

		// Target the exact row using the recipe name from properties
		String recipeRowXpath = "//*[@col-id='recipename' and contains(normalize-space(.), '" + currentRecipeName
				+ "')]//span[@ref='eContracted']//span";

		WebElement recipeToggle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(recipeRowXpath)));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				recipeToggle);

		Thread.sleep(1000);

		try {
			wait.until(ExpectedConditions.elementToBeClickable(recipeToggle)).click();
		} catch (Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", recipeToggle);
		}

		testcase.log(Status.INFO, "Opened dropdown for recipe: " + currentRecipeName);

		Thread.sleep(2000);
		// ── Scroll the recipe detail grid into view ──
		WebElement recipeGrid = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
				"//*[@id='checklistgrid']/div/div[2]/div[2]/div[3]/div[4]/div/app-receipe-detail/div/div/div[1]/ag-grid-angular/div/div[2]/div[2]/div[3]")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});",
				recipeGrid);

		Thread.sleep(2000);

		// ── Collect all recipe option names dynamically (works for 8, 9 or any count)
		// ──
		By recipeItemsBy = By.xpath(
				"//*[@id='checklistgrid']/div/div[2]/div[2]/div[3]/div[4]/div/app-receipe-detail/div/div/div[1]/ag-grid-angular/div/div[2]/div[2]/div[3]/div[2]/div/div/div/div[2]");

		List<WebElement> recipeElements = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(recipeItemsBy));

		List<String> recipeOptionNames = new ArrayList<>();
		for (WebElement el : recipeElements) {
			String name = el.getText().trim();
			if (!name.isEmpty()) {
				recipeOptionNames.add(name);
			}
		}
		testcase.log(Status.INFO, "Recipe options found: " + recipeOptionNames);

		// ── Build combined list of all previously stored option names ──
		List<String> allStoredNames = new ArrayList<>();
		allStoredNames.addAll(Add_Option_Multi.optionNamesList);
		allStoredNames.addAll(Add_Option_Single.singleOptionNamesList);
		allStoredNames.addAll(Add_Fabric.beforelinkedfabric);
		// add more lists here if needed

		testcase.log(Status.INFO, "All stored option names: " + allStoredNames);

		// ── Compare — check only stored names exist in recipe, extra recipe items
		// ignored ──
		boolean allMatched = true;

		for (String storedName : allStoredNames) {
			boolean matched = recipeOptionNames.stream()
					.anyMatch(recipe -> recipe.trim().toLowerCase().contains(storedName.trim().toLowerCase()));
			if (matched) {
				testcase.log(Status.PASS, "Found in recipe: '" + storedName + "'");
			} else {
				testcase.log(Status.FAIL, "Missing from recipe: '" + storedName + "'");
				allMatched = false;
			}
		}

		if (allMatched) {
			testcase.log(Status.PASS,
					"All " + allStoredNames.size() + " stored option names are present in the recipe");
		} else {
			testcase.log(Status.FAIL, "One or more stored option names are missing from the recipe");
		}

		Thread.sleep(2000);
		WebElement fieldsAndValues = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[@title='Fields and Values']")));

		try {
			wait.until(ExpectedConditions.elementToBeClickable(fieldsAndValues)).click();
		} catch (Exception e) {
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(fieldsAndValues)).click();
		}

	}

	public static String previousUnit = null;
	public static String selectedUnit = null;
	
	public static void clickUnitType() throws InterruptedException {

	    Thread.sleep(2000);

	    // ── Step 1: Click "Fields and Values Table View" tab ──
	    wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.fieldsandvaluestable));
	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.fieldsandvaluestable)).click();
	    } catch (Exception e) {
	        Thread.sleep(1000);
	        wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.fieldsandvaluestable)).click();
	    }

	    Thread.sleep(2000);
	    waitForOverlaysToDisappear();

	    // ── Step 2: Click "Unit Type" link in the grid to open the Unit Type modal ──
	    WebElement unitTypeLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("(//*[@col-id='fieldName']//a[normalize-space()='Unit Type'])[1]")));

	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block:'center', inline:'center'});", unitTypeLink);
	    Thread.sleep(1000);

	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(unitTypeLink)).click();
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", unitTypeLink);
	    }

	    testcase.log(Status.INFO, "Clicked Unit Type link — modal should be open");
	    Thread.sleep(2000);
	    waitForOverlaysToDisappear();

	    // ── Step 3: Find which unit is currently selected ──
	    String[] units = {"mm", "cm", "m", "Inches"};
	    String currentlySelected = null;

	    for (String unit : units) {
	        String checkboxXpath = "(//div[@role='row' and .//div[@col-id='name' and normalize-space()='"
	                + unit + "']]//input[@type='checkbox'])[1]";
	        try {
	            WebElement checkbox = wait.until(
	                    ExpectedConditions.presenceOfElementLocated(By.xpath(checkboxXpath)));
	            if (checkbox.isSelected()) {
	                currentlySelected = unit;
	                previousUnit = unit;
	                testcase.log(Status.INFO, "Currently selected unit: '" + unit + "'");
	                break;
	            }
	        } catch (Exception ignored) {
	            // this unit's checkbox not found or not selected — continue to next
	        }
	    }

	    // ── Step 4: Build list of alternatives (exclude currently selected) ──
	    List<String> alternatives = new ArrayList<>();
	    for (String unit : units) {
	        if (!unit.equals(currentlySelected)) {
	            alternatives.add(unit);
	        }
	    }

	    // ── Step 5: Randomly pick one alternative ──
	    java.util.Random random = new java.util.Random();
	    String unitToSelect = alternatives.get(random.nextInt(alternatives.size()));
	    selectedUnit = unitToSelect;

	    testcase.log(Status.INFO, "Previously selected unit: '" + previousUnit + "'");
	    testcase.log(Status.INFO, "Randomly selected alternate unit: '" + selectedUnit + "'");

	    // ── Step 6: Click the randomly chosen unit checkbox via JS ──
	    String newCheckboxXpath = "(//div[@role='row' and .//div[@col-id='name' and normalize-space()='"
	            + unitToSelect + "']]//input[@type='checkbox'])[1]";

	    WebElement newCheckbox = wait.until(
	            ExpectedConditions.presenceOfElementLocated(By.xpath(newCheckboxXpath)));

	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", newCheckbox);

	    testcase.log(Status.PASS, "Switched unit from '" + previousUnit + "' → '" + selectedUnit + "'");

	    Thread.sleep(1500);

	    // ── Step 7: Save ──
	    wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.unitTypeSave));
	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.unitTypeSave)).click();
	    } catch (Exception e) {
	        Thread.sleep(1000);
	        wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.unitTypeSave)).click();
	    }

	    testcase.log(Status.PASS, "Unit Type saved successfully");
	}

//	public static void clickUnitType() throws InterruptedException {
//
////	    Thread.sleep(2000);
////
////	    wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.unitType));
////	    try {
////	        wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.unitType)).click();
////	    } catch (Exception e) {
////	        Thread.sleep(1000);
////	        wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.unitType)).click();
////	    }
//
//	    Thread.sleep(2000);
//        wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.fieldsandvaluestable));
//	    try {
//	        wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.fieldsandvaluestable)).click();
//	    } catch (Exception e) {
//	        Thread.sleep(1000);
//	        wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.fieldsandvaluestable)).click();
//	    }
//
//	    Thread.sleep(2000);
//
//	    String[] units = {"mm", "cm", "m", "Inches"};
//
//	    // ── Step 1: Find which unit is currently selected ──
//	    String currentlySelected = null;
//
//	    for (String unit : units) {
//	        String checkboxXpath = "(//div[@role='row' and .//div[@col-id='name' and normalize-space()='"
//	                + unit + "']]//input[@type='checkbox'])[1]";
//
//	        WebElement checkbox = wait.until(
//	                ExpectedConditions.presenceOfElementLocated(By.xpath(checkboxXpath)));
//
//	        if (checkbox.isSelected()) {
//	            currentlySelected = unit;
//	            previousUnit = unit; // ── Store previous unit ──
//	            testcase.log(Status.INFO, "Currently selected unit: " + unit);
//	            break;
//	        }
//	    }
//
//	    // ── Step 2: Build list of alternative units (exclude currently selected) ──
//	    List<String> alternatives = new ArrayList<>();
//	    for (String unit : units) {
//	        if (!unit.equals(currentlySelected)) {
//	            alternatives.add(unit);
//	        }
//	    }
//
//	    // ── Step 3: Randomly pick one from alternatives ──
//	    java.util.Random random = new java.util.Random();
//	    String unitToSelect = alternatives.get(random.nextInt(alternatives.size()));
//
//	    // ── Store randomly selected unit for future calculation ──
//	    selectedUnit = unitToSelect;
//
//	    testcase.log(Status.INFO, "Previously selected unit: '" + previousUnit + "'");
//	    testcase.log(Status.INFO, "Randomly selected alternate unit: '" + selectedUnit + "'");
//
//	    // ── Step 4: Click the randomly chosen unit checkbox ──
//	    String newCheckboxXpath = "(//div[@role='row' and .//div[@col-id='name' and normalize-space()='"
//	            + unitToSelect + "']]//input[@type='checkbox'])[1]";
//
//	    WebElement newCheckbox = wait.until(
//	            ExpectedConditions.presenceOfElementLocated(By.xpath(newCheckboxXpath)));
//
//	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", newCheckbox);
//
//	    testcase.log(Status.PASS, "Switched unit from '" + previousUnit + "' → '" + selectedUnit + "'");
//
//	    Thread.sleep(1500);
//	    wait.until(ExpectedConditions.visibilityOf(Price_table_pageobject.unitTypeSave));
//	    
//	    try {
//			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.unitTypeSave)).click();
//		} catch (Exception e) {
//			Thread.sleep(1000);
//			wait.until(ExpectedConditions.elementToBeClickable(Price_table_pageobject.unitTypeSave)).click();
//		}
//	    
//	    
//	}
	

}
