package Add_Product_tax;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Product_tax_pageobject {
	@FindBy(xpath = "//*[@class='nav-head']/mat-toolbar-row/div/div[2]/a[2]/i")
	public static WebElement settings;
	
	@FindBy(xpath = "//*[@id='settingscroll']/div/div[2]/div/div/div[3]/div/div/a")
	public static WebElement invoicetax;
	
	
	
	@FindBy(xpath = "//*[@title='Invoice & TAX']")
	public static WebElement standardtax;
	
	

	@FindBy(xpath = "//*[@id='termsbtni']")
	public static WebElement addnewtaxrate;
	
	

	@FindBy(xpath = "//*[@name='tax_displayname']")
	public static WebElement taxdispalayname;
	
	@FindBy(xpath = "//*[@id='invoiceandtaxform']/div[2]/div/div[1]/div[2]/div/div")
	public static WebElement taxdispalaynameerrormsg;

	@FindBy(xpath = "//*[@name='taxValue']")
	public static WebElement taxpercentage;
	

	@FindBy(xpath = "//*[@id='invoiceandtaxform']/div[2]/div/div[2]/div[2]/div/div")
	public static WebElement taxpercentageerrormsg;
	

	@FindBy(xpath = "//*[@name='tax_description']")
	public static WebElement desciption;
	
	

	@FindBy(xpath = "//*[@id='invoiceandtaxform']//*[text()='Save']")
	public static WebElement savebtn;
	
	

	@FindBy(xpath = "//*[@id='invoiceandtaxform']//*[@type='button']")
	public static WebElement cancelbutton;
	
	

	@FindBy(xpath = "//*[@id='invoiceandtaxform']/div[2]/div/div[4]/div[2]/div/label/div")
	public static WebElement defaultbtn;
	
	
	@FindBy(xpath = "//*[@id='invoiceandtaxform']/div[1]/div/h5")
	public static WebElement addheading;
	
	
	@FindBy(xpath = "//*[text()=' VAT 2 ']//ancestor::div[1]//following-sibling::div[3]/app-button-renderer/label/span[2]/i")
	public static WebElement deleteicon;
	
	@FindBy(xpath = "//*[text()=' VAT 2 ']//ancestor::div[1]//following-sibling::div[3]")
	public static WebElement deletecopy;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public static WebElement deletewarningokbtn;
	
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[2]")
	public static WebElement deletewarningcancelbtn;
	
	
	@FindBy(xpath = "//*[@id='settingscroll']/div/div[1]/div/div/div[3]/div/div/a")
	public static WebElement compnayprofile;
	
	@FindBy(xpath = "//*[@name='defaultsalestax']")
	public static WebElement defaultsalestax;
	
	
	@FindBy(xpath = "(//*[@id='CompanyProfiles']//*[@type='button'])[1]")
	public static WebElement savecompanyprofile;
	
	@FindBy(xpath = "//*[@id='selectProductcustom']")
	public static WebElement searchfield;
	
	@FindBy(xpath = "//*[@id='dropdownMenuLink']")
	public static WebElement selectproduct;
	
	@FindBy(xpath = "//*[@class='dropdown-menu innercont show']/div[2]/a[1]")
	public static WebElement selectnewproduct;
	
	
	@FindBy(xpath = "//*[@id='vatpercent']")
	public static WebElement salestax;
	
	
	
	@FindBy(xpath = "//*[@id='settingscroll']/div/div[1]/div/div/div[3]/div/div/a")
	public static WebElement copmanyprofile;
	
	@FindBy(xpath = "//*[@name='defaultsalestax']")
	public static WebElement defaultdsalestax;
	
	
	@FindBy(xpath = "(//*[@id='CompanyProfiles']//*[@type='button'])[1]")
	public static WebElement taxsavebtn;

	
	@FindBy(xpath = "(//*[@col-id='isDefault'])[2]/app-taxtogglebtn/div/label/div")
	public static WebElement standardtaxdefault;
	
	
	
	@FindBy(xpath = "//*[@aria-label='Tax Display Name Filter Input']")
	public static WebElement Searchtax;
	
	@FindBy(xpath = "//div[@col-id='tax_displayname']//a[contains(text(), 'Standard')]")
	public static WebElement standardtaxdisplay;
	
	@FindBy(xpath = "(//*[text()='Success']/following-sibling::p)[1]")
	public static WebElement Successmessage;
}
