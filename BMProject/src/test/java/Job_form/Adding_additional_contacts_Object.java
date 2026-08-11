package Job_form;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Adding_additional_contacts_Object {

	@FindBy(xpath = "//button[text()='Contact Info']")
	public static WebElement contact_Info;

	@FindBy(xpath = "//a[@class='mat-menu-trigger']")
	public static WebElement plusicon;
	
	@FindBy(xpath = "//div[text()='First Name']")
	public static WebElement first_namefiled;

	@FindBy(xpath = "//*[text()='+ Job']")
	public static WebElement add_Job;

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

	@FindBy(xpath = "//*[@id='wholesave']")
	public static WebElement save_btn;

	@FindBy(xpath = "(//*[@class='new_jobform']//input[@data-bs-toggle='tooltip'])[2]")
	public static WebElement account_Ref;

	@FindBy(xpath = "(//*[text()='Account Type'])[2]/following::div[2]")
	public static WebElement account_type;

	@FindBy(xpath = "(//*[text()='Contact Info'])[2]")
	public static WebElement contact_Info1;

	@FindBy(xpath = "//*[@title='Add new contact']")
	public static WebElement add_plus_icon;

	@FindBy(xpath = "//*[@class='additional_contact text-truncate']")
	public static WebElement additional_contact;

	@FindBy(xpath = "//*[@id='job_zipcodepostcode']//preceding::i[1]")
	public static WebElement zipcode_search;

	@FindBy(xpath = "//*[@placeholder='Town / City']")
	public static WebElement town_City;

	@FindBy(xpath = "//*[@placeholder='State / County']")
	public static WebElement state_County;

	@FindBy(xpath = "//*[@placeholder='Phone']")
	public static WebElement job_Page_Phone;

	@FindBy(xpath = "//*[@placeholder='Email']")
	public static WebElement job_Page_Email;

	@FindBy(xpath = "//*[@placeholder='Mobile']")
	public static WebElement job_Page_Mobile;

	@FindBy(xpath = "(//*[text()='Account Type'])[2]/following::mat-select[contains(@class,'mat-select') and contains(@class,'fillselect')][1]")
	public static WebElement account_select;

	@FindBy(xpath = "//*[normalize-space(text())='Role']//following::mat-select[1]")
	public static WebElement Role;

	@FindBy(xpath = "//*[text()=' Add New Role']")
	public static WebElement add_New_Role;

	@FindBy(xpath = "//*[text()='Add Role Values ']")
	public static WebElement add_New_Role_Values;

	@FindBy(xpath = "//*[@title='Delete Status']")
	public static WebElement Delete_status;

	@FindBy(xpath = "//*[@title='Add Status']")
	public static WebElement Add_status;

	@FindBy(xpath = "//*[@id='addtext']")
	public static WebElement Add_text;

	@FindBy(xpath = "//button[ @class='Newsavebtn mr-3 greenbtn' and text()='Save']")
	public static WebElement Savebtn;

	@FindBy(xpath = " //*[@title='Set Default Status']")
	public static WebElement set_Default_Status;

	@FindBy(xpath = "(//*[@id='userdefinedoptionsroledynamicForm']//i[@class='fas fa-times'])[1]")
	public static WebElement add_Role_Popup_Close;

	@FindBy(xpath = "(//*[@id='userdefinedoptionsdynamicForm']//i[@class='fas fa-times'])[1]")
	public static WebElement add_Source_Popup_Close;

	@FindBy(xpath = "//*[normalize-space(text())='Source']//following::mat-select[1]")
	public static WebElement source;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[4]")
	public static WebElement selectsource;

	@FindBy(xpath = "  //*[text()=' Add New Source']")
	public static WebElement add_New_Source_Valuesbtn;

	@FindBy(xpath = "//*[text()='Add Source Values ']")
	public static WebElement add_New_Source_Values1;

	@FindBy(xpath = "//*[text()='Customer Ref']//following::input[1]")
	public static WebElement customer_Ref;
	
//	@FindBy(xpath = "//*[@placeholder='CRE Test']")
//	public static WebElement customer_Ref1;

	@FindBy(xpath = "//*[text()='Additional Ref']//following::input[1]")
	public static WebElement additional_Ref;
	
//	@FindBy(xpath = "//*[@placeholder='ARE Test']")
//	public static WebElement additional_Ref1;

	@FindBy(xpath = "//*[text()='Status Notes']//following::input[1]")
	public static WebElement status_Notes;

	@FindBy(xpath = "((//p[text()='Job Info']//following::div[@class='row cutsom_bk_info jobbkinfo'])[1]//select)[1]")
	public static WebElement created_By;

	@FindBy(xpath = "((//p[text()='Job Info']//following::div[@class='row cutsom_bk_info jobbkinfo'])[1]//select)[2]")
	public static WebElement account_manager;

	@FindBy(xpath = "//a[@class='mat-menu-trigger']//following::a[5]/a/p")
	public static WebElement login_User_Name;

	@FindBy(xpath = " (//*[@placeholder='Date & Time'])[1]")
	public static WebElement date_time;

	@FindBy(xpath = " (//*[@placeholder='Date & Time'])[2]")
	public static WebElement date_time2;

	@FindBy(xpath = "  (//*[@id='Dynamicform']//input[@placeholder='dd-MM-yyyy'])[1]")
	public static WebElement date3;

	@FindBy(xpath = "  (//*[@id='Dynamicform']//input[@placeholder='dd-MM-yyyy'])[2]")
	public static WebElement date4;

	@FindBy(xpath = "//*[@type='checkbox' and @class ='ng-untouched ng-pristine ng-valid ng-star-inserted']")
	public static WebElement checkbox;

	@FindBy(xpath = "//*[@type='checkbox' and @class='ng-pristine ng-valid ng-star-inserted ng-touched']")
	public static WebElement checkbox1;

	@FindBy(xpath = "//*[@id='Dynamicform']//div[@class='multiselect-dropdown']")
	public static WebElement multiselect;
	
	
	@FindBy(xpath = "(//*[text()='Created date']//following::igx-input-group[1])[1]/div[1]/div/input")
	public static WebElement created_Date;
	

	@FindBy(xpath = "//*[@id='organisation_name']")
	public static WebElement organisation_Name;
	
	
	
	@FindBy(xpath = "//select [@class='form-control ng-untouched ng-pristine ng-valid ng-star-inserted' and @placeholder='Select']")
	public static WebElement jobpageaccounttype;
	
	
	
	
	
	
	// ---------------------------------------------------
	
	@FindBy(xpath = "//label[text()='Job Ref No']//following::div[1]/div/input")
	public static WebElement job_Reference_Number;
	
	@FindBy(xpath = "//label[text()='Account Ref']//following::div[1]/div/input")
	public static WebElement account_Reference_Number;
	
	@FindBy(xpath = "//*[@class='row contactjobdynamic']//div[@class='new_jobform']//*[@data-bs-toggle='tooltip']")
	public static WebElement job_Page_Heading;
	
//	@FindBy(xpath = "//*[@class='fas fa-ellipsis-h']")
//	public static WebElement three_dot;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']")
	public static WebElement globalthreedot;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[2]")
	public static WebElement viewtag;
	
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[2]/div/button[1]")
	public static WebElement Account_Viewtag;
	
	
	
	@FindBy(xpath = "(//*[@class='left_aside']//following::li)[2]/div/p")
	public static WebElement Accountsidemenu;


	@FindBy(xpath = "(//*[@id='accinfo_title']//*[@placeholder='Account Ref'])[1]")
	public static WebElement account_Page_Account_Ref;

	
	@FindBy(xpath = "//p[text()='Account']")
	public static WebElement account_Section;


	@FindBy(xpath = "(//*[@placeholder='Company Name' and @id='Company Name' ])[1]")
	public static WebElement account_page_compaany_Name;
	
	
	@FindBy(xpath = "//div[@class='mat-tab-label-content' and text()='Accounts related to']")
	public static WebElement accounts_related_to;
	
	
	@FindBy(xpath = "//*[@col-id='acctRef' and @role='gridcell']//a")
	public static WebElement accounts_related_to_acctref;
	
	
	@FindBy(xpath = "//*[@col-id='compName' and @role='gridcell']//a")
	public static WebElement accounts_related_to_companyname;
	
	
	@FindBy(xpath = "(//*[@col-id='First Name' and @role='gridcell']//a)[2]")
	public static WebElement accounts_related_to_firstname;
	
	@FindBy(xpath = "(//*[@col-id='Last Name' and @role='gridcell']//a)[2]")
	public static WebElement accounts_related_to_lastname;
	
	

	
	@FindBy(xpath = "//*[@col-id='acctType'and @role='gridcell']//a")
	public static WebElement accounts_related_to_accounttype;
	
	
	
	@FindBy(xpath = "//div[@routerlinkactive='custom-active-class']//*[text()='Contacts']")
	public static WebElement contacts_Section;
	
	
	@FindBy(xpath = "(//*[@id='account_type'])[1]")
	public static WebElement account_Type_Dropdown;
	
	
	@FindBy(xpath="//*[@id='pricedet']/div/mat-tab-body[1]/div/div/div/button")
	public static WebElement showmorebtn;
	
	
	@FindBy(xpath="(//*[@id='drop_menu'])[1]")
	public static WebElement deliverycostbox;
	
	
	
	@FindBy(xpath="(//*[@name='deliverycostid'])[1]/div/div[2]")
	public static WebElement deliverycostarrowbtn;
	
	@FindBy(xpath="//*[@id='pricedet']//ejs-tooltip/i")
	public static WebElement specificvaticon;
	
	
	@FindBy(xpath="//*[@id='datessection']/mat-tab-header/div[2]/div/div/div[2]/div")
	public static WebElement appointments_tab;
	
	@FindBy(xpath="//*[@id='datessection']/div/mat-tab-body[2]/div/div/div/div/button")
	public static WebElement appointmentplusicon;
	
	@FindBy(xpath="//*[@id='formID2']/div/div[1]/div/div/p")
	public static WebElement appointment_1st_detail;
	
	@FindBy(xpath="//*[@id='formID2']/div/div[1]/div/div/span")
	public static WebElement appointment_2nd_detail;
	
	
	@FindBy(xpath="//*[@id='schedule_dialog_wrapper']/div[3]/button[3]")
	public static WebElement appointment_cancelbtn;
	

	
	@FindBy(xpath="//*[@id='input_Password']")
	public static WebElement searchadditionalcontact;
	
	@FindBy(xpath="//a[normalize-space(text())='Search all']")
	public static WebElement searchalltag;
	
	
	@FindBy(xpath="//span[normalize-space(text())='Contact info']//ancestor::div[1]/p[1]")
	public static WebElement selectadditionalcontact;
	
	@FindBy(xpath="//*[@id='headingOne0']/div/div/div[1]/div[1]/p")
	public static WebElement additionalcontact_details;
	
	
	@FindBy(xpath="//*[@id='headingOne0']/div/div/label/span[3]")
	public static WebElement additionalcontact_company;
	

	@FindBy(xpath="//*[@id='headingOne0']/div/div/label/span[4]")
	public static WebElement additionalcontact_email;
	
	
	@FindBy(xpath="//*[@id='headingOne0']")
	public static WebElement First_additionalcontact;
	
	@FindBy(xpath="//*[@id='headingOne1']")
	public static WebElement Second_additionalcontact;
	
	@FindBy(xpath="//*[@id='headingOne2']")
	public static WebElement Third_additionalcontact;
	
	@FindBy(xpath="//*[@id='headingOne1']/div/div/div[3]/label[1]/div/span")
	public static WebElement second_appointment_address;
	
	@FindBy(xpath="//*[@id='headingOne0']/div/div/div[3]/label[1]/div/span")
	public static WebElement first_appointment_address;
	
	@FindBy(xpath="//*[@id='headingOne1']/div/div/div[1]/div[1]/p")
	public static WebElement Second_additionalcontact_details;
	
	@FindBy(xpath="//*[@id='headingOne2']/div/div/div[1]/div[1]/p")
	public static WebElement Third_additionalcontact_details;
	
	@FindBy(xpath="//*[@title='Add new contact']")
	public static WebElement addcontact_plusbtn;
	
	@FindBy(xpath="//*[@id='headingOne2']/div/div/div[1]/div[2]/div/button/i")
	public static WebElement Third_contact_threedot;
	
	@FindBy(xpath="//*[@id='headingOne2']/div/div/div[1]/div[2]/div/div/button[4]/p")
	public static WebElement Third_contact_deletebtn;
	
	
	@FindBy(xpath="//*[@id='headingOne0']/div/div/label/span[2]")
	public static WebElement accountref_main;
	
	@FindBy(xpath="//*[@id='headingOne1']/div/div/div[1]/div[2]/div/div/button[1]")
	public static WebElement second_contact_viewbtn;
	
	@FindBy(xpath="//*[@id='headingOne1']/div/div/div[1]/div[2]/div/button/i")
	public static WebElement Second_contact_threedot;
	
	@FindBy(xpath="//*[@id='custform']/div/mat-tab-group/mat-tab-header/div[2]/div/div/div[2]/div")
	public static WebElement account_related_to;
	
	@FindBy(xpath="(//*[@col-id='Account Ref'])[2]/div/span")
	public static WebElement primaryaccount_ref_column;
	
	@FindBy(xpath="//*[@id='addNewContact']/div/div/div/span/i")
	public static WebElement editcontactclose;
	
	

}
