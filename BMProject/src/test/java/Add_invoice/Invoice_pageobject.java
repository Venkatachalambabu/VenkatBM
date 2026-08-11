package Add_invoice;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Invoice_pageobject {
	
	@FindBy(xpath="//*[@id='threeDotDropDown']")
	public static WebElement globalthreedot;
	
	@FindBy(xpath = "//*[@id='threeDotDropDown']//following::div[1]/div[1]")
	public static WebElement createnew_btn;
	
	@FindBy(xpath = "//*[@id='threeDotDropDown']//following::div[1]/div[1]/div/button[1]")
	public static WebElement add_newjob;
	
	@FindBy(xpath = "//button[text()='Contact Info']")
	public static WebElement contact_Info;

	@FindBy(xpath = "//a[@class='mat-menu-trigger']")
	public static WebElement plusicon;
	
	@FindBy(xpath = "//div[text()='First Name']")
	public static WebElement first_namefiled;



	@FindBy(xpath = "//*[text()='Create Job']")
	public static WebElement create_Job_Text;

	@FindBy(xpath = "(//*[@id='inputPassword'])[1]")
	public static WebElement search_Contact;

	@FindBy(xpath = "(//*[@id='calSearch'])[1]")
	public static WebElement search_Icon;

	@FindBy(xpath = "(//*[@class='contacts mb-1 ng-star-inserted']//p)[1]")
	public static WebElement select_the_contact;

	@FindBy(xpath = "(//*[@class='contacts mb-1 ng-star-inserted']//p)[2]")
	public static WebElement select_the_contact1;

	@FindBy(xpath = "//*[@placeholder='First Name']")
	public static WebElement first_Name;

	@FindBy(xpath = "(//*[@id='Dynamicform']//*[contains(@id,'mat-select-')])[3]")
	public static WebElement first_Name_select;

	@FindBy(xpath = "//*[@placeholder='Last Name']")
	public static WebElement last_Name;

	@FindBy(xpath = "//*[@placeholder='Company Name']")
	public static WebElement company_Name;

	@FindBy(xpath = "//*[@placeholder='Zipcode / Postcode']")
	public static WebElement zipcode;

	@FindBy(xpath = "//*[@placeholder='Address2']")
	public static WebElement Address2;

	@FindBy(xpath = "//*[@placeholder='Address1']")
	public static WebElement Address1;

	@FindBy(xpath = "//*[@id='account_manager']")
	public static WebElement account_Manager;
	
	@FindBy(xpath = "//div[@class='companyprofiletab_inner']//*[normalize-space(text())='Account Type']//following::select[1]")
	public static WebElement account_type;
	
	@FindBy(xpath = "//*[@id='account_type']//following::span[1]")
	public static WebElement account_type_select;
	
	

	@FindBy(xpath = "//*[@id='wholesave']")
	public static WebElement save_btn;
	
	
	@FindBy(xpath = "(//*[@id='dynamicAboveSelect'])[1]")
	public static WebElement jobstatus;
	
	@FindBy(xpath="(//*[@name='listnetprice'])[1]")
	public static WebElement Listnetprice;
	
	@FindBy(xpath="(//*[@id='drop_menu'])[1]")
	public static WebElement deliverycostbox;
	
	
	@FindBy(xpath="//*[@id='pricedet']/div/mat-tab-body[1]/div/div/div/button")
	public static WebElement showmorebtn;
	
	
	@FindBy(xpath = "//*[@id='pricedet']/mat-tab-header/div[2]/div/div/div[2]/div")
	public static WebElement invoicepayment;
	
	@FindBy(xpath = "//*[@id='pricedet']/div/mat-tab-body[2]/div/div/div[2]/button[3]")
	public static WebElement plusinvoice;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[3]//*[text()='Create']")
	public static WebElement createinvoice;
	
	@FindBy(xpath = "(//*[text()='Invoice No']/following::input[1])[1]")
	public static WebElement invoicenobox;
	
	
}
