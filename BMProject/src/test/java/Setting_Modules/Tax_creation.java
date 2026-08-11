package Setting_Modules;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class Tax_creation extends login_the_page {

    public static String createdTaxName;

    static JavascriptExecutor js = (JavascriptExecutor) driver;
    static WebDriverWait wait;

    private static void ensureWait() {
        if (wait == null) {
            wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(20));
        }
    }
    
    
    public static void standard_tax_full_flow() throws InterruptedException {
        navigate_to_tax_page();
        add_new_standard_tax();
        edit_standard_tax();
        toggle_default_status();
        delete_standard_tax();
    }
    public static int totaltaxBeforeAdd;
    // ─────────────────────────────────────────────────────────────────────────
    // 1. Navigate to Settings → Invoice & Tax
    // ─────────────────────────────────────────────────────────────────────────
    public static void navigate_to_tax_page() throws InterruptedException {
        PageFactory.initElements(driver, Tax_creation_pageobject.class);
        testcase = extents.createTest("Standard Tax Creation").assignCategory("Settings Module");
        ensureWait();
        Thread.sleep(3000);

        Actions actions = new Actions(driver);

        // Click the Settings icon (opens a new tab)
        actions.moveToElement(Tax_creation_pageobject.settings)
               .click(Tax_creation_pageobject.settings)
               .build().perform();
        Thread.sleep(3000);
        testcase.log(Status.INFO, "Clicked Settings icon");

        // Switch to the newly opened settings tab
        Set<String> allWindows = driver.getWindowHandles();
        Iterator<String> w = allWindows.iterator();
        while (w.hasNext()) {
            driver.switchTo().window(w.next());
        }
        Thread.sleep(3000);

        // Click Invoice & Tax menu item
        wait.until(ExpectedConditions.elementToBeClickable(Tax_creation_pageobject.invoicetax));
        actions.moveToElement(Tax_creation_pageobject.invoicetax)
               .click(Tax_creation_pageobject.invoicetax)
               .build().perform();
        Thread.sleep(2000);
        testcase.log(Status.INFO, "Clicked Invoice & Tax menu");

        // Verify page loaded
        try {
            wait.until(ExpectedConditions.visibilityOf(Tax_creation_pageobject.standardTaxTab));
            testcase.log(Status.PASS, "Invoice & Tax page opened successfully");
        } catch (Exception e) {
            testcase.log(Status.FAIL, "Invoice & Tax page did not load: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 2. Add New Standard Tax Rate
    // ─────────────────────────────────────────────────────────────────────────
    public static void add_new_standard_tax() throws InterruptedException {
        PageFactory.initElements(driver, Tax_creation_pageobject.class);
        ensureWait();

        List<WebElement> allToggles = driver.findElements(
        	    By.xpath("(//*[@col-id='tax_displayname'])/span")
        	);
        	totaltaxBeforeAdd = allToggles.size();
        	System.out.println("Total tax count before add: " + totaltaxBeforeAdd);
        	testcase.log(Status.INFO, "Total tax count before add: " + totaltaxBeforeAdd);
        
        
        
        // Generate a random unique tax name
        	int randomNum = new Random().nextInt(100);
        	createdTaxName = "AutomationTax" + randomNum;
        System.out.println("Generated tax name: " + createdTaxName);

        // Click "+ Add New Tax Rate" button
        wait.until(ExpectedConditions.elementToBeClickable(Tax_creation_pageobject.addNewTaxRateBtn));
        Tax_creation_pageobject.addNewTaxRateBtn.click();
        Thread.sleep(2000);
        testcase.log(Status.INFO, "Clicked '+ Add New Tax Rate' button");

        // Verify modal opened
        wait.until(ExpectedConditions.visibilityOf(Tax_creation_pageobject.modalHeading));
        String heading = Tax_creation_pageobject.modalHeading.getText();
        testcase.log(Status.INFO, "Modal opened: " + heading);

        // Enter Tax Display Name
        Tax_creation_pageobject.taxDisplayName.clear();
        Tax_creation_pageobject.taxDisplayName.sendKeys(createdTaxName);
        testcase.log(Status.INFO, "Entered Tax Display Name: " + createdTaxName);

        // Enter Tax Percentage
        Tax_creation_pageobject.taxPercentage.clear();
        Tax_creation_pageobject.taxPercentage.sendKeys("12.26");
        testcase.log(Status.INFO, "Entered Tax Percentage: 12.26");

        // Enter Description
        Tax_creation_pageobject.description.clear();
        Tax_creation_pageobject.description.sendKeys("Test purpose");
        testcase.log(Status.INFO, "Entered Description: Test purpose");

        // Toggle Default ON (use JS click to avoid overlay interception)
        js.executeScript("arguments[0].click();", Tax_creation_pageobject.modalDefaultToggle);
        Thread.sleep(500);
        testcase.log(Status.INFO, "Toggled Default to ON");

        // Click Save
        wait.until(ExpectedConditions.elementToBeClickable(Tax_creation_pageobject.saveBtn));
        Tax_creation_pageobject.saveBtn.click();
        testcase.log(Status.INFO, "Clicked Save button");

        // Verify success toast
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
            String msg = Tax_creation_pageobject.successMessage.getText();
            testcase.log(Status.PASS, "Tax created successfully! | Name: " + createdTaxName + " | Toast: " + msg);
            System.out.println("Tax created: " + createdTaxName + " | " + msg);
        } catch (Exception e) {
            testcase.log(Status.FAIL, "Success message did not appear after tax creation");
            System.out.println("Success message did not appear");
        }
        captureToastAndScreenshot("Tax_Created_" + createdTaxName);
        Thread.sleep(2000);
        
     

     // Type the created tax name into the search filter
     wait.until(ExpectedConditions.visibilityOf(Tax_creation_pageobject.searchTaxFilter));
     Tax_creation_pageobject.searchTaxFilter.clear();
     Tax_creation_pageobject.searchTaxFilter.sendKeys(createdTaxName);
     Thread.sleep(2000);
     testcase.log(Status.INFO, "Searching for created tax in list: " + createdTaxName);

     // Check if any row contains the created tax name
     try {
         List<WebElement> matchingRows = driver.findElements(By.xpath(
             "//*[@col-id='tax_displayname']//a[contains(text(),'" + createdTaxName + "')]"
         ));

         if (!matchingRows.isEmpty()) {
             String visibleName = matchingRows.get(0).getText().trim();
             testcase.log(Status.PASS, "✅ Created tax is visible in list | Name: " + visibleName);
             System.out.println("✅ Tax visible in list: " + visibleName);
         } else {
             testcase.log(Status.FAIL, "❌ Created tax NOT found in list after creation: " + createdTaxName);
             System.out.println("❌ Tax not visible in list: " + createdTaxName);
         }
     } catch (Exception e) {
         testcase.log(Status.FAIL, "❌ Exception while verifying tax in list: " + e.getMessage());
     }

     // Clear the filter after verification
//     Tax_creation_pageobject.searchTaxFilter.clear();
     Thread.sleep(1000);
        
        
        
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 3. Edit the Created Standard Tax
    // ─────────────────────────────────────────────────────────────────────────
    public static void edit_standard_tax() throws InterruptedException {
        PageFactory.initElements(driver, Tax_creation_pageobject.class);
        ensureWait();

        // ── Read & update taxpercentage from properties ────────────────────────
        String updatedPercentage = "12.26"; // fallback default
        try {
            File f = new File("src//main//resources//Price_calcualtion//Job_Setting_details.properties");
            FileInputStream fis = new FileInputStream(f);
            Properties prop = new Properties();
            prop.load(fis);
            fis.close();

            // Generate random 3-digit suffix after "12" → e.g. 12456
            int randomSuffix = new Random().nextInt(900) + 100; // 100–999
            updatedPercentage = "12." + randomSuffix;

            // Save updated value back to properties
            prop.setProperty("taxpercentage", updatedPercentage);
            FileOutputStream fos = new FileOutputStream(f);
            prop.store(fos, null);
            fos.close();

            testcase.log(Status.INFO, "Updated taxpercentage in properties: " + updatedPercentage);
            System.out.println("Updated taxpercentage: " + updatedPercentage);
        } catch (IOException e) {
            testcase.log(Status.INFO, "Properties read failed, using default percentage: " + updatedPercentage);
        }

        // Search for the created tax in the filter
        wait.until(ExpectedConditions.visibilityOf(Tax_creation_pageobject.searchTaxFilter));
        Tax_creation_pageobject.searchTaxFilter.clear();
        Tax_creation_pageobject.searchTaxFilter.sendKeys(createdTaxName);
        Thread.sleep(2000);
        testcase.log(Status.INFO, "Searched for tax: " + createdTaxName);

        // Click the edit icon on the matching row
        try {
            WebElement editIcon = driver.findElement(By.xpath(
                "//*[contains(text(),'" + createdTaxName + "')]" +
                "//ancestor::div[@role='row']" +
                "/following-sibling::div[contains(@col-id,'action')]" +
                "//*[contains(@class,'edit') or contains(@class,'pencil') or @title='Edit']"
            ));
            js.executeScript("arguments[0].click();", editIcon);
            testcase.log(Status.INFO, "Clicked edit icon for: " + createdTaxName);
        } catch (Exception e1) {
            try {
                WebElement taxCell = driver.findElement(By.xpath(
                    "//*[contains(text(),'" + createdTaxName + "')]"
                ));
                js.executeScript("arguments[0].click();", taxCell);
                testcase.log(Status.INFO, "Clicked tax name cell to open edit modal");
            } catch (Exception e2) {
                testcase.log(Status.FAIL, "Could not find edit trigger for: " + createdTaxName);
                return;
            }
        }
        Thread.sleep(2000);

        // Wait for modal
        wait.until(ExpectedConditions.visibilityOf(Tax_creation_pageobject.taxDisplayName));
        testcase.log(Status.INFO, "Edit modal opened");

        // Update Tax Display Name
        String editedName = createdTaxName + "edit";
        Tax_creation_pageobject.taxDisplayName.clear();
        Tax_creation_pageobject.taxDisplayName.sendKeys(editedName);
        testcase.log(Status.INFO, "Updated Tax Display Name to: " + editedName);

        // Update Tax Percentage with random 3-digit suffix after 12
        Tax_creation_pageobject.taxPercentage.clear();
        Tax_creation_pageobject.taxPercentage.sendKeys(updatedPercentage);
        testcase.log(Status.INFO, "Updated Tax Percentage to: " + updatedPercentage);

        // Click Save
        wait.until(ExpectedConditions.elementToBeClickable(Tax_creation_pageobject.saveBtn));
        Tax_creation_pageobject.saveBtn.click();
        testcase.log(Status.INFO, "Clicked Save for edit");

        captureToastAndScreenshot("Tax_Edited_" + editedName);
        createdTaxName = editedName;
        Thread.sleep(2000);

        // Clear filter
        Tax_creation_pageobject.searchTaxFilter.clear();
        Thread.sleep(1000);
    }
    // ─────────────────────────────────────────────────────────────────────────
    // 4. Delete the Created Standard Tax
    // ─────────────────────────────────────────────────────────────────────────
    public static void delete_standard_tax() throws InterruptedException { PageFactory.initElements(driver, Tax_creation_pageobject.class);
    ensureWait();

 // Get all delete buttons in the list
    List<WebElement> allDeleteBtns = driver.findElements(
        By.xpath("//*[@col-id='isDefault']/following::app-standardtaxcopydelete/label/span[2]")
    );
    int totalDeleteBtns = allDeleteBtns.size();
    testcase.log(Status.INFO, "Total delete buttons found: " + totalDeleteBtns);

    // Safety check
    if (totaltaxBeforeAdd == 0 || totaltaxBeforeAdd > totalDeleteBtns) {
        testcase.log(Status.INFO, "Delete skipped — index out of range: " + totaltaxBeforeAdd);
        return;
    }

    try {
        // Step 1: Get the target row and hover over it to reveal delete icon
        List<WebElement> allRows = driver.findElements(
            By.xpath("//div[@col-id='tax_displayname' and @role='gridcell']")
        );

        Actions actions = new Actions(driver);
        actions.moveToElement(allRows.get(totaltaxBeforeAdd - 1)).perform();
        Thread.sleep(800);
        testcase.log(Status.INFO, "Hovered over row at index: " + totaltaxBeforeAdd);

        // Step 2: Re-fetch delete buttons after hover (now visible)
        List<WebElement> deleteAfterHover = driver.findElements(
            By.xpath("//*[@col-id='isDefault']/following::app-standardtaxcopydelete/label/span[2]")
        );

        // Step 3: Move to delete button and click
        WebElement deleteBtn = deleteAfterHover.get(totaltaxBeforeAdd - 1);
        actions.moveToElement(deleteBtn).click().perform();
        testcase.log(Status.INFO, "Clicked delete button at index: " + totaltaxBeforeAdd);
        Thread.sleep(1500);

        // Step 4: Confirm OK in delete dialog
        wait.until(ExpectedConditions.elementToBeClickable(Tax_creation_pageobject.deleteOkBtn));
        Tax_creation_pageobject.deleteOkBtn.click();
        testcase.log(Status.INFO, "Clicked OK in delete confirmation");

        // Step 5: Verify success
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
            testcase.log(Status.PASS, "Previous tax deleted successfully at index: " + totaltaxBeforeAdd);
            System.out.println("Previous tax deleted at index: " + totaltaxBeforeAdd);
        } catch (Exception e) {
            testcase.log(Status.FAIL, "Delete success message did not appear");
        }
        
        captureToastAndScreenshot("Tax_Deleted_index_" + totaltaxBeforeAdd);

    } catch (Exception e) {
        testcase.log(Status.FAIL, "Could not delete at index " + totaltaxBeforeAdd + " | " + e.getMessage());
    }
     Thread.sleep(2000);
     
    }
    
    
    // ─────────────────────────────────────────────────────────────────────────
    // 5. Toggle Default Status on a Tax Row in the List
    // ─────────────────────────────────────────────────────────────────────────
    public static void toggle_default_status() throws InterruptedException { // Get all toggles after new tax is added
        List<WebElement> allToggles = driver.findElements(
                By.xpath("//app-taxtogglebtn/div/label/div")
            );
            int totalCount = allToggles.size();
            testcase.log(Status.INFO, "Total toggles after add: " + totalCount);
            System.out.println("Total toggles: " + totalCount + " | Clicking index: " + totaltaxBeforeAdd);

            // Click last-before toggle = index toggleCountBeforeAdd (1-based = total - 1)
            // Example: total=4 → click index 3 → 3rd toggle
            if (totaltaxBeforeAdd == 0 || totaltaxBeforeAdd > totalCount) {
                testcase.log(Status.INFO, "Toggle skipped — index out of range: " + totaltaxBeforeAdd);
                return;
            }

            try {
            	
            	
            	
                // 0-based: toggleCountBeforeAdd - 1 = last-before position
                WebElement targetToggle = allToggles.get(totaltaxBeforeAdd - 1);

                String beforeState = targetToggle.getAttribute("class");
                testcase.log(Status.INFO, "Toggle state before click: " + beforeState);

                js.executeScript("arguments[0].click();", targetToggle);
                captureToastAndScreenshot("Tax_Default_Toggle_Changed_index_" + totaltaxBeforeAdd);
                Thread.sleep(1500);

                // Re-fetch after click
                String afterState = driver.findElements(
                    By.xpath("//app-taxtogglebtn/div/label/div")
                ).get(totaltaxBeforeAdd - 1).getAttribute("class");

                testcase.log(Status.INFO, "Toggle state after click: " + afterState);

                if (!beforeState.equals(afterState)) {
                    testcase.log(Status.PASS, "Toggle switched successfully at index: " + totaltaxBeforeAdd);
                } else {
                    testcase.log(Status.INFO, "Toggle state unchanged at index: " + totaltaxBeforeAdd);
                }
                List<WebElement> allToggles2 = driver.findElements(
                        By.xpath("//app-taxtogglebtn/div/label/div")
                    );
                int totalCount2 = allToggles2.size();
                WebElement targetToggle2 = allToggles2.get(totalCount2 - 1);

             
             

                js.executeScript("arguments[0].click();", targetToggle2);
                captureToastAndScreenshot("Tax_Default_Toggle_Changed_newtax_" + totaltaxBeforeAdd);
                Thread.sleep(1500);
                
            } catch (Exception e) {
                testcase.log(Status.FAIL, "Could not click toggle at index " + totaltaxBeforeAdd + " | " + e.getMessage());
            }}
}
