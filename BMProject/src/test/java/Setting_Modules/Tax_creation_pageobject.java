package Setting_Modules;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Tax_creation_pageobject {

    // ── Navigation ─────────────────────────────────────────────────────────────

    @FindBy(xpath = "//*[@class='nav-head']/mat-toolbar-row/div/div[2]/a[2]/i")
    public static WebElement settings;

    @FindBy(xpath = "//*[@id='settingscroll']/div/div[2]/div/div/div[3]/div/div/a")
    public static WebElement invoicetax;

    @FindBy(xpath = "//*[@title='Invoice & TAX']")
    public static WebElement standardTaxTab;

    // ── Standard Tax List ───────────────────────────────────────────────────────

    @FindBy(xpath = "//*[@id='termsbtni']")
    public static WebElement addNewTaxRateBtn;

    @FindBy(xpath = "//*[@aria-label='Tax Display Name Filter Input']")
    public static WebElement searchTaxFilter;

    // Default toggle on first data row in the list
    @FindBy(xpath = "(//*[@col-id='isDefault'])[2]/app-taxtogglebtn/div/label/div")
    public static WebElement listDefaultToggle;

    // ── Add / Edit Modal ────────────────────────────────────────────────────────

    @FindBy(xpath = "//*[@id='invoiceandtaxform']/div[1]/div/h5")
    public static WebElement modalHeading;

    @FindBy(xpath = "//*[@name='tax_displayname']")
    public static WebElement taxDisplayName;

    @FindBy(xpath = "//*[@id='invoiceandtaxform']/div[2]/div/div[1]/div[2]/div/div")
    public static WebElement taxDisplayNameError;

    @FindBy(xpath = "//*[@name='taxValue']")
    public static WebElement taxPercentage;

    @FindBy(xpath = "//*[@id='invoiceandtaxform']/div[2]/div/div[2]/div[2]/div/div")
    public static WebElement taxPercentageError;

    @FindBy(xpath = "//*[@name='tax_description']")
    public static WebElement description;

    // Default toggle inside the modal (slider label div)
    @FindBy(xpath = "//*[@id='invoiceandtaxform']/div[2]/div/div[4]/div[2]/div/label/div")
    public static WebElement modalDefaultToggle;

    @FindBy(xpath = "//*[@id='invoiceandtaxform']//*[text()='Save']")
    public static WebElement saveBtn;

    @FindBy(xpath = "//*[@id='invoiceandtaxform']//*[@type='button']")
    public static WebElement cancelBtn;

    // ── Delete Confirmation Dialog ──────────────────────────────────────────────

    @FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
    public static WebElement deleteOkBtn;

    @FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[2]")
    public static WebElement deleteCancelBtn;

    // ── Toast / Success Message ─────────────────────────────────────────────────

    @FindBy(xpath = "(//*[text()='Success']/following-sibling::p)[1]")
    public static WebElement successMessage;
}
