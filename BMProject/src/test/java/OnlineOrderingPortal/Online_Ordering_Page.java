package OnlineOrderingPortal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Add_customer_scenario.Add_New_Account;
import Add_customer_scenario.Add_customer_info;
import Initilaizer.login_the_page;
import Properties_main.Contact_random;

public class Online_Ordering_Page extends login_the_page{


	//locators
	@FindBy(xpath = "//*[@class='nav-head']/mat-toolbar-row/div/div[2]/a[2]/i")
	public WebElement settings;
	
	@FindBy(xpath = "//a[contains(normalize-space(text()), 'Trade User Setup')]")
	public WebElement tradeUserSetupLink;
	
	
	@FindBy(xpath = "//a[contains(normalize-space(text()), 'Online Ordering Setup')]")
	public WebElement onlineorderingLink;
	
	@FindBy(xpath = "//input[@aria-label='Login Name Filter Input']")
	public  WebElement loginSearch;
	
	@FindBy(xpath = "//button[contains(@class, 'Newaddbtn') and contains(@class, 'addtrade')]")
	public WebElement addTradeUser;
	
	@FindBy(id="addContactComp")
	public  WebElement clickCompany;
	
	
	@FindBy(xpath = "//button[text()=' Add new company']")
    public  WebElement addCompanyName;
	
	
	@FindBy(id="addfirstnameComp")
	public  WebElement clickFirstname;
	
	@FindBy(xpath = "//button[text()=' Add user']")
    public WebElement addUser;
	
	
	@FindBy(xpath = "//input[@formcontrolname='lastname']")
	public  WebElement lastname;
	
	@FindBy(id="logg")
	public  WebElement loginId;
	
	@FindBy(xpath = "//input[@formcontrolname='password']")
	public  WebElement password;
	
	@FindBy(xpath = "//input[@formcontrolname='confirmpassword']")
	public WebElement confirmPassword;
	
	@FindBy(xpath = "//button[contains(@class,'greenbtn') and text()='save']")
	public  WebElement save;
	
	
	@FindBy(xpath = "//input[@formcontrolname='user_name']")
	public WebElement onlineUsername;
	
	@FindBy(xpath = "//input[@formcontrolname='password']")
	public WebElement onlinePassword;

	@FindBy(xpath = "//button[normalize-space()='LOGIN']")
	public  WebElement onlineLogin;
	
	@FindBy(xpath = "//*[contains(@class,'add') and contains(@class,'d-none')]//i[contains(@class,'fa-plus')]")
	public  WebElement plusicon;
	
		
	@FindBy(xpath = "//input[contains(@class,'contactjobDynamic')]")
	public WebElement inputField;
	
	@FindBy(xpath = "//button[.//span[normalize-space()='Add product']]")
	public  WebElement addProduct;
	
	@FindBy(xpath = "//input[@placeholder='Search Product']")
	public WebElement searchProduct;
	
	@FindBy(id = "subgrid2")
	public WebElement supplierDropdown;
	
	@FindBy(xpath = "//label[normalize-space(text())='Width']/following::input[@name='ordertext5'][1]")
	public WebElement width;
	
	@FindBy(xpath = "//label[normalize-space(text())='Drop']/following::input[@name='ordertext6'][1]")
	public  WebElement drop;
	
	@FindBy(xpath = "//input[@id='comboGrid7020']/following-sibling::span[contains(@class,'suffix_downarrow')]")
	public   WebElement fabricDropdown;
  

	@FindBy(xpath = "//td[@field='optionname']//span[normalize-space(text())='fabricname71']")
	public  WebElement fabricOption;
	
	@FindBy(xpath = "//*[normalize-space(text())='price01']/following::span[contains(@class,'suffix_downarrow')][1]")
	public WebElement price01;
	
	@FindBy(xpath = "//tr[td[@field='optionname']//span[normalize-space(text())='price sup option']]//td[@field='optionname']//span")
	public  WebElement optionName;
	
	@FindBy(xpath = "//tr[td[@field='optionname']//span[normalize-space(text())='price sup option']]//td[@field='optionname']//span")	
	public WebElement optionNameRetry;
	
	@FindBy(xpath = "//span[normalize-space(text())='price sup option']")
	public WebElement optionNameJS;
	
	@FindBy(xpath = "//div[contains(@class,'fullPanel')]//button[contains(@class,'saveButton') and normalize-space(text())='Ok']")
	public WebElement okButton;
	
//	@FindBy(xpath = "(//div[contains(@class,'fullPanel')]//button[normalize-space(text())='Ok'])[last()]")
//	public static WebElement okButtonRetry;
//	
//	@FindBy(xpath = "//div[contains(@class,'fullPanel')]//button[contains(@class,'saveButton') and normalize-space(text())='Ok']")
//	public static WebElement okButtonJS;
	
	@FindBy(xpath = "//button[text()='Billing Address']")
	public static  WebElement billingaddress;
	
	@FindBy(id = "Last Name")
	public WebElement lastnameBilling;
	
	@FindBy(id="Company Name")
	public WebElement companynameBilling;
	
	@FindBy(id="First Name")
	public WebElement firstnameBilling;
	
	@FindBy(id="job_zipcodepostcode")
	public WebElement zipcodeBilling;
	
	@FindBy(xpath="//mat-select[.//span[normalize-space(text())='Mr & Mrs']]")
	public WebElement salutationBillingaddress;
	
	@FindBy(xpath = "//textarea[@placeholder='Address1']")
	public WebElement address1Billing;
	
	@FindBy(xpath = "//textarea[@placeholder='Address2']")
	public WebElement address2Billing;
	
	@FindBy(xpath = "//input[@placeholder='Town / City']")
	public WebElement cityBilling;
	
	@FindBy(xpath = "//input[@placeholder='State / County']")
	public WebElement stateBilling;
	
	@FindBy(xpath = "//input[@placeholder='Phone']")
	public WebElement phoneBilling;
	
	
	@FindBy(xpath = "//input[@placeholder='Mobile']")
	public WebElement mobileBilling;
	
	@FindBy(xpath = "//input[@placeholder='Email']")
	public WebElement emailBilling;
	
	
	
	@FindBy(xpath="//*[@name='overridevalue']")   // Discount %
	public WebElement tradeDiscountInput;
	
//	@FindBy(xpath = "(//*[text()='Account Type'])[2]/following::select[1]")
//	public  WebElement accountTypeC;
	
	@FindBy(xpath = "//*[text()='Trade Price']")
	public WebElement tradeprice;
	
	@FindBy(xpath = "//span[normalize-space(text())='Delivery Charge']/ancestor::div[contains(@class,'row')]//input[@name='deliverycostvalue']")
	public  WebElement deliverycharge;
	
	@FindBy(xpath = "//*[normalize-space(text())='Net Price']/ancestor::div[contains(@class,'row')]//input[@name='netprice']")
	public WebElement netprice;
	
	@FindBy(xpath = "(//input[@type='text' and @disabled][@name='vatvalue'])[1]")
	public  WebElement gst;
	
	
//	// for final testing
//	@FindBy(xpath = "//*[@name='vatvalue']")
//	public  WebElement mswt;
//	
	@FindBy(xpath = "//a[text()='Default View']")
	public  WebElement defaultview;
	
//	@FindBy(xpath = "(//div[contains(@class,'ag-body-horizontal-scroll-viewport')])[3]")
//	public static WebElement slidebar;

	@FindBy(xpath = "(//input[@aria-label='Job Ref No Filter Input'])[2]")
	public  WebElement jobRefFilterInput;
	
	
	@FindBy(xpath = "//a[text()='Dashboard']")
	public  WebElement dashboardLink;

	@FindBy(xpath = "(//*[normalize-space(text())='All jobs'])[1]")
	public  WebElement allJobsLink;
	

	

	@FindBy(xpath = "//*[text()='Color']//following::span[1]")
	public  WebElement colorDropdown;


	@FindBy(xpath = "//tr[td[@field='optionname']//span[normalize-space(text())='colorname68']]//td[@field='optionname']//span")
	public  WebElement colorOption68;
	
	@FindBy(xpath = "//*[text()='sub field1']//following::span[1]")
	public  WebElement subfieldoption;
	
	@FindBy(xpath = "//td[@field='optionname']//span[normalize-space(text())='sub1']")
	public  WebElement sub1option;
	
	@FindBy(xpath = "//div[contains(@class,'fullPanel')]//button[contains(@class,'saveButton') and normalize-space(text())='Ok']")
	public  WebElement subfieldokButton;
	
	@FindBy(xpath = "//*[text()='Text Field']//following::textarea")
	public  WebElement textareafield;
	
	@FindBy(xpath = "(//*[text()='Location List']//following::input[@type=\"text\"])[1]")
	public  WebElement locationClick;
	
	
	@FindBy(xpath = "//label[normalize-space(text())='Location List']//following::button[normalize-space(text())='north67'][1]")
	public  WebElement locationLst;
	
	@FindBy(xpath = "(//*[text()='Numeric Field']//following::input[@type='text'])[1]")
	public  WebElement numericField;
	
	@FindBy(xpath = "//*[normalize-space(text())='All jobs']")
	public  WebElement jobs;
	
	@FindBy(xpath = "//*[@id='pills-tab']/li[2]/a")
	public  WebElement unsubmitted;
	
	@FindBy(xpath = "(//div[@col-id='First Name']//a)[1]")
    public  WebElement unsubmitlatestcheckbox;
	
	@FindBy(xpath = "//button[text()='Submit']")
	public  WebElement submittedWait;
	
	@FindBy(xpath = "(//*[normalize-space(text())='Job Ref No']/following::input)[1]")
	public  WebElement jobrefernceInputKey;
	
	@FindBy(xpath = "//*[normalize-space(text())='Gross Price']/following::input[@name='grosspricevalue'][1]")
	public  WebElement grossprice;
	
	@FindBy(xpath = "(//*[text()='Pay now'])[1]")
	public  WebElement paynow;
	
	@FindBy(xpath = "//label[normalize-space(text())='Pay full amount']/following::input[1]")
	public  WebElement payfullamount;
	
	@FindBy(xpath = "//span[normalize-space(text())='Total']/following-sibling::span[@class='paymentvalue']")
	public  WebElement totalamount;
	
	@FindBy(xpath = "//span[normalize-space(text())='Surcharge']/following-sibling::span[@class='paymentvalue']")
	public  WebElement surchargeamount;
	
	@FindBy(xpath = "//span[normalize-space(text())='To pay']/following-sibling::span[@class='paymentvalue']")
	public  WebElement topayamount;
	
	@FindBy(xpath = "//button[normalize-space(text())='Proceed to Pay']")
	public  WebElement proceedbutton;
	
	@FindBy(xpath = "//div[contains(@class, 'emailInput input')]//input[@id='email']")
	public  WebElement emailvalue;
	
	@FindBy(xpath = "//div[contains(@class, 'cardNumberInput')]//input[@id='card_number']")
	public  WebElement cardvalue;
	
	@FindBy(xpath = "//div[contains(@class, 'cardExpiresInput')]//input[@placeholder='MM / YY']")
	public  WebElement expiryvalue;
	
	@FindBy(xpath = "//div[contains (@class, 'cardCVCInput')]//input[@placeholder='CVC']")
	public  WebElement cvv;
	
	@FindBy(xpath = "//button[@id='submitButton']//span//span")
	public  WebElement payamountbutton;
	
	@FindBy(xpath = "(//div[contains(@class,'ag-row-pinned')]//div[@col-id='netprice']//a)[1]")
	public  WebElement netpriceList;
	
	@FindBy(xpath = "//label[normalize-space(text())='Part payment']//following::div//input[@placeholder='Enter amount']")
	public  WebElement partpayment;
	
	@FindBy(xpath = "//label[normalize-space(text())='Part payment']")
	public  WebElement radiopartpayment;
	
	@FindBy(xpath = "//*[normalize-space(text())='Trade Customer Report']")
	public  WebElement tradecustomerreport;
	
	@FindBy(xpath = "//button[text()='Proceed to pay']")
	public  WebElement proceedtopaybutton;
	
	@FindBy(xpath = "//*[text()='Send Email']")
	public  WebElement reportSendEmail;
	
	@FindBy(xpath = "(//*[text()='Adobe PDF'])[2]")
	public  WebElement adobePdf;
	
	@FindBy(xpath = "//input[contains(@placeholder, 'Enter To Email')]")
	public  WebElement emailEntering;
	
	@FindBy(xpath = "//input[contains(@placeholder, 'Enter Cc Email')]")
	public  WebElement ccEmail;
	
	@FindBy(xpath = "//div[@id='message_rte-edit-view']")
    public  WebElement bodyMessage;
	
	@FindBy(xpath = "//*[text()='Send']")
	public  WebElement sendEmail;
	
	
	@FindBy(xpath = "//div[contains (@class, 'fullypaid')]//span")
	public  WebElement fullypaidtext;
	
	@FindBy(xpath = "(//i[contains(@class,'fa-ellipsis-v')]/parent::button)[2]")
    public  WebElement threedot;
	
	
	@FindBy(xpath = "//a[.//i[contains(@class,'fa-clone')] and normalize-space(text())='Copy']")
	public  WebElement copyproduct;
	
	@FindBy(xpath = "(//div[contains(@class,'ag-checkbox-input-wrapper')]//input[contains(@class,'ag-checkbox-input')])[19]")
	public WebElement selectproducts;
	
	@FindBy(xpath = "//button[contains(@class,'btndots')]")
	public WebElement globalthreedots;
	
	@FindBy(xpath = "//button[contains(@class,'dropdown-item') and normalize-space(text())='Copy']")
	public WebElement globalCopy;
	
	@FindBy(xpath = "//button[contains(@class,'dropdown-item') and normalize-space(text())='Paste']")
	public WebElement globalPaste;
	
	@FindBy(xpath = "//div[@role='tab']//div[contains(@class,'mat-tab-label-content') and normalize-space(text())='Notes']")
	public WebElement notes;
	
	@FindBy(xpath = "//div[@class='addbtn']//button")
	public WebElement addnotes;
	
	@FindBy(xpath = "//*[contains(@placeholder,'Description')]")
	public WebElement descriptionField;
	
	@FindBy(xpath = "//label[normalize-space(text())='Attachment']/following::input[@type='file'][1]")
	public WebElement upload;
	
	@FindBy(xpath = "//button[normalize-space(text())='Show More']")
	public WebElement showmore;
	
	@FindBy(xpath = "(//button[contains(@class,'Newcancelbtn') and normalize-space(text())='Back'])[3]")
	public WebElement notesbackbutton;
	
	
	@FindBy(xpath = "//div[@role='gridcell' and @col-id='productname']//a[contains(normalize-space(text()),'Blind fabric')]")
	public WebElement descriptionLink;
	
	@FindBy(xpath ="(//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[1]/div)[1]/div[1]/div[1]/div[2]/div[2]/input")
	public WebElement checkbox;
	
	@FindBy(xpath = "(//*[contains(@class, 'dropdown-menu')]/a[3]/i)[1]")
	public WebElement deleteproduct;
	
	@FindBy(xpath = "//*[@class='sucess del']//div[@class='warning_foot']//button[1]")
	public WebElement okbuttonDelete;
	
	
	@FindBy(xpath = "//*[@id='threeDotDropDown']")
	public WebElement globaldelthreedot;
	
	@FindBy(xpath = "//*[contains(@class, 'dropdown-menu')]//button[text()='Delete']")
	public WebElement globalproductdel;
	
	@FindBy(xpath = "//mat-tab-body[contains(@class,'mat-tab-body-active')]//p[contains(@class,'totalclass')]//label")
	public WebElement totalrecord;
	
	@FindBy(xpath = "(//*[contains (@class, 'ag-cell')]//div//span//app-jobsactionbtn//button)[1]")
	public WebElement clickthreedotcopyjob;
	
	@FindBy(xpath = "(//*[contains(@class, 'dropdown-menu')]//button[normalize-space(text())='Copy job'])[1]")
	public WebElement copyjob;
	
	@FindBy(xpath = "(//span[@class='ag-cell-value']//app-jobsactionbtn)[last()]")
	public WebElement lastElementUnsubmit;
	
	@FindBy(xpath = "(//*[contains(@class, 'dropdown-menu')]//button[normalize-space(text())='Delete Job'])[last()]")
	public WebElement deleteoption;
	
	
	@FindBy(xpath = "//*[@id='submitJobConfirmation']//div[3]//button[text()='Yes, submit ']")
	public WebElement submitPopup;
	
	@FindBy(xpath = "//*[@class='icon_para']//p[text()='Online Ordering Setup']")
	public WebElement onlineorderingsetup;
	
	@FindBy(xpath = "//*[text()='Create new job']//following::div[2][contains(@class, 'slider round')]")
	public WebElement newjobtoggle;
	
	@FindBy(xpath = "//*[text()='Dashlet']//following::div[2][contains(@class, 'slider round')]")
	public WebElement dashlettoggle;
	
	@FindBy(xpath = "//*[@formcontrolname='oos_dashboardview']//div//div[contains(@class, 'mat-select-value')]")
	public WebElement dashletoptions;
	
	@FindBy(xpath = "//div[contains(@class, 'mat-select-panel') and @role='listbox']")
	public WebElement dashletdropdown;
	
	@FindBy(xpath = "//div[contains(@class,'mat-select-panel') and @role='listbox']//following::span[text()='Sales Dashboard']")
	public WebElement dropdownitem1;
	
	@FindBy(xpath = "//div[contains(@class,'mat-select-panel') and @role='listbox']//following::span[text()='Manufacturing Dashboard']")
	public WebElement dropdownitem2;
	
	@FindBy(xpath = "//*[text()='Global customer discount']//following::div[4]//select//option[1]")
	public WebElement globaldiscountpercentage;
	
	@FindBy(xpath = "//*[text()='Global customer discount']//following::span//input[@formcontrolname='oos_discountvalue']")
	public WebElement globaldiscountvalue;
	
	@FindBy(xpath = "//*[@id='dash_select_focus']//div[2]//div[contains(@class, 'mat-select-arrow')]")
	public WebElement dashletList;
	
	@FindBy(xpath = "//*[text()='Submitted jobs']//following::div[6][contains(@class, 'mat-select')]")
	public WebElement submittedDropdown;
	
	@FindBy(xpath = "//div[contains(@class,'mat-select-panel') and @role='listbox']//following::span[text()='Archived jobs']")
	public WebElement subDropdownlists;
	
	@FindBy(xpath = "//mat-select[@formcontrolname='oos_submittedjobview']")
	public WebElement submittedOptions;
	
	@FindBy(xpath = "//*[@formcontrolname='oos_unsubmittedjobview']")
	public WebElement unsubmittedOptions;
	
	@FindBy(xpath = "//*[@formcontrolname='oos_datesoptionview']")
	public WebElement showDatesDropdown;
	
	@FindBy(xpath = "//*[@formcontrolname='oos_notesoptionview']")
	public WebElement notesDropdown;
	
	@FindBy(xpath = "//*[normalize-space(text())='Session time out']//following::div[2]")
	public WebElement sessionDropdown;
	
	@FindBy(xpath = "//mat-select[@formcontrolname='tradecustomerChecked']")
	public WebElement tradeCustomerDropdown;
	
	@FindBy(xpath = "//*[@formcontrolname='endcustomerChecked']")
	public WebElement endcustomerDropdown;
	
	@FindBy(xpath = "//div[@role='tab']//div[normalize-space(text())='Dates']")
	public WebElement datesTab;
	
	@FindBy(xpath = "//*[@class='editarrow']//i[contains(@class, 'fa-pencil-alt')]")
	public WebElement editOnlinePayment;
	
	@FindBy(xpath = "//*[@id='Last Name']")
	public WebElement lastnameField;
	
	@FindBy(xpath = "//*[@id='First Name']")
	public WebElement firstnameField;
	
	@FindBy(xpath = "//button[text()='Contact Info']")
	public WebElement contactInfofield;
	
	@FindBy(xpath = "//button[@id='wholesave']")
	public static WebElement mainsave;
	
	@FindBy(xpath = "//button[@id='threeDotDropDown']")
	public WebElement threedotjobs;
	
	@FindBy(xpath = "//button[contains(normalize-space(text()),'View')]")
	public WebElement viewjobs;
	
	@FindBy(xpath = "//button[contains(normalize-space(text()),'Account')]")
	public WebElement viewaccount;
	
	@FindBy(xpath = "//p[normalize-space(text())='Job History']")
	public WebElement jobhistory;
	
	@FindBy(xpath = "//p[normalize-space(text())='Job History']//following::li[text()='Submitted job']")
	public WebElement submitJobs;
	
	@FindBy(xpath = "//*[@id='submitted_job']//following::input[@aria-label='Job Ref No Filter Input']")
	public WebElement jobreffilter;
	
	@FindBy(xpath = "(//*[contains(@class, 'commonbuttndrop')]//i[contains(@class, 'fa-ellipsis')])[1]")
	public WebElement clickSubmitThreedot;
	
	@FindBy(xpath = "(//div[contains(@class,'dropdown-menu')][normalize-space()='Copy job'])[1]")
	public WebElement clickCopyJobsSubmitted;
	
	@FindBy(xpath = "//a[normalize-space(text())='All jobs']")
	public WebElement clickAllJobs;
	
	@FindBy(xpath = "//p[contains(@class,'additional_contact')]")
	public static WebElement additionalContact;
	
	@FindBy(xpath = "//button[contains(@class, 'add_plus_btn')]")
	public static WebElement addplusbuttonaddition;
	
	@FindBy(xpath = "//a[normalize-space()='End customer address']")
	public static WebElement endcustomeraddress;
	
	@FindBy(xpath = "//*[@id='custform']//input[@placeholder='Title']")
	public static WebElement title;
	
	@FindBy(xpath = "//*[@id='custform']//input[@placeholder='Company Name']")
	public static WebElement companyname;
	
	
	@FindBy(xpath = "//*[@id='custform']//input[@id='First Name']")
	public static WebElement firstname;
	
	
	@FindBy(xpath = "//*[@id='custform']//input[@placeholder='Surname']")
	public static WebElement surname;
	
	@FindBy(xpath = "//*[@id='custform']//button[text()='Save']")
	public static WebElement savebtnEndCustomer;
	
	@FindBy(xpath = "//input[@placeholder='Add additional contact']")
	public static WebElement searchField;
	
	@FindBy(xpath = "//a[normalize-space()='Alternative customer address']")
	public static WebElement alternateAddress;
	
	@FindBy(xpath = "//label[text()='Show fields']")
	public static WebElement showfields;
	
	
}
