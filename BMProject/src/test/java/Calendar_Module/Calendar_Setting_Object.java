package Calendar_Module;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Calendar_Setting_Object {
	
	@FindBy (xpath="//li[@class='dropdown dropleft']//a/i[1]")
	public static WebElement Seeting_dot;	
	
	@FindBy (xpath="//ul[@class='dropdown-menu border-0 shadow show']//li[text()='Settings']")
	public static WebElement Settings_option;	
	
	@FindBy (xpath="(//div[@class='modal-content']//button[@class='close']//i)[2]")
	public static WebElement Settings_close;	
	
	@FindBy (xpath="(//div[@class='modal-content']//select[@id='cal_duplicatetype'])")
	public static WebElement allow_duplicate_types ;	

	@FindBy (xpath="//*[text()=' New appointment ']")
	public static WebElement new_appointment  ;	
	
	@FindBy (xpath="(//mat-select[@id='appointmentType'])")
	public static WebElement appointment__type;	

	@FindBy (xpath="(//mat-select[@id='appointmentType'])[1]")
	public static WebElement appointment__type1;	
	
	@FindBy (xpath="(//*[@id='employee'])")
	public static WebElement staff_employee;	
	
	@FindBy(id="employee")
	public static WebElement staff;	
	
	@FindBy (xpath="(//div[@class='e-footer-content']//button[text()='Cancel'])")
	public static WebElement cancel_button;	

	@FindBy (xpath="(//div[@class='modal-content']//select[@id='cal_fdayweek'])")
	public static WebElement first_day_of_week_dropdwon;	
	
	@FindBy (xpath="(//div//select[@id='cal_defview'])")
	public static WebElement default_calendar_view;	
	
	@FindBy (xpath="(//div[@class='modal-content']//select[@id='cal_defduar'])")
	public static WebElement time_duration;	
	
	@FindBy(xpath="(//input[@id='startTime_input'])")
	public static WebElement startTime_input;
		
	@FindBy(xpath="(//input[@id='endTime_input'])")
	public static WebElement endTime_input;
	
	@FindBy(xpath="(//div[@class='multiselect-dropdown']//span[@class='dropdown-multiselect__caret'])")
	public static WebElement work_week;
	
	@FindBy (xpath="//div[@id='schedule_dialog_wrapper_dialog-header']//*[@class='e-btn-icon e-icon-dlg-close e-icons']")
	public static WebElement new_appointment_close ;	

	@FindBy(xpath="//div[@id='schedule_dialog_wrapper']//textarea[@id='jobDescription']")
	public static WebElement jobDescription;
	
	@FindBy(xpath="//*[text()='Appointment type ']")
	public static WebElement Appointment_type_text;
	
	@FindBy(xpath="//div[@class='e-title-text' and text()='New Appointment']")
	public static WebElement appoinmentHeading;
	
	@FindBy(xpath="//div[@class='quick_edit_icons']//i[@class='far fa-copy']")
	public static WebElement appoinmentcopy;
	
	@FindBy(xpath="//*[@class='warning_foot']//button[text()='Ok']")
	public static WebElement btn1stpath;

	 @FindBy(xpath="(//*[@class='e-footer-content']//button[text()='Save'])[1]")
	 public static WebElement saveButton;
			
	 @FindBy(xpath="//p[contains(text(), 'has an appointment scheduled from')]")
	 public static WebElement InformationAlert;
	
	 @FindBy(xpath="//*[text()='Copy Appointment']")
	 public static WebElement copyyAppointment;
	
	 @FindBy(xpath="//*[text()='Calendar slot setup']")
	 public static WebElement calendar_slot_setting;
	 
	 @FindBy(xpath="(//div[@class='searchslots']//input[@aria-label='Search'])[1]")
	 public static WebElement searchslots1;
	
     @FindBy(xpath="//*[text()='Automation Test']")
	 public static WebElement  manage_Runs;
	
     @FindBy(xpath="(//ul//li[text()=' No Records Found'])[1]")
   	 public static WebElement  no_Records_found;
     
     @FindBy(xpath="//*[text()='Add Postcode ']")
   	 public static WebElement add_postcode_btn;
     
     @FindBy(xpath="//input[@id='job_zipcodepostcode']")
   	 public static WebElement calpostcode_text_box;
 
     @FindBy(xpath="(//*[@class='searchslots'])[1]")
   	 public static WebElement run_search;
   
     @FindBy(xpath="//ul//li[@class='list-group-item ng-star-inserted']")
   	 public static WebElement postcode_text;

     @FindBy(xpath="//*[text()='Manage User']")
   	 public static WebElement manage_User;
     
     @FindBy(xpath="//input[@placeholder='Postcode/Zipcode']")
   	 public static WebElement postcodebox;
	
     @FindBy(xpath="//input[@name='availablecol']")
   	 public static WebElement manage_Heading;
   
     @FindBy(xpath="(//span[@class='e-list-icon fa fa-plus'])[3]")
   	 public static WebElement plus_icon;
     
     @FindBy(xpath="(//span[@class='e-list-icon fa fa-plus'])[2]")
   	 public static WebElement plus_icon2;
     
     @FindBy(xpath="//div[@class='modal-footer']//button[text()='Save']")
   	 public static WebElement save_btn;
     
     @FindBy(xpath="((//ul[@role='presentation'])[1]//li)[3]")
   	 public static WebElement available_Representatives;
     ;
     
     @FindBy(xpath="((//ul[@role='presentation'])[1]//li)[2]")
   	 public static WebElement available_Representatives2;
     
     @FindBy(xpath="(//ul[@id='availablelist_parent']//li)[1]")
   	 public static WebElement user_list_choice;
     
     @FindBy(xpath="//h5[text()='Calendar setup']")
   	 public static WebElement calendar_setup_heading;
     
     @FindBy(xpath="((//ul[@class='list-group srflist'])[1]//span)[1]")
   	 public static WebElement postcode_Get;
    
     @FindBy(xpath="(//span[@aria-hidden='true']//i[@class='fas fa fa-times'])[3]")
   	 public static WebElement calendar_Setup_Close;
     
     @FindBy(xpath="//*[normalize-space(text())='Modify Slot Duration']")
     public static WebElement modifyslotheading;

     @FindBy(xpath="//*[@id='fourtyfive']/div[3]/button[1]")
     public static WebElement confirmmodifyslotduration;
     
     @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@id='job_zipcodepostcode']")
     public static WebElement job_zipcodepostcode;
     
 	@FindBy(xpath="//div[@class='e-title-text' and text()='New Appointment']")
 	public static WebElement appoinmentHeadingg;
 	
 	@FindBy (xpath="(//span[@class='modal_title mb-2 ng-star-inserted'])")
	public static WebElement modal_title;	
	
 	@FindBy(xpath="//*[@id='appointmentType']")
	public static WebElement appointmentType;
 	
 	@FindBy(xpath="(//span[@class='available checkmarkList ng-star-inserted'])[27]")
	public static WebElement available_checkmarkList;
 	
    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@id='First Name']")
    public static WebElement firstName;
    
    @FindBy(xpath="(//ul[@class='list-group srflist'])[1]//span[@class='deleteIcon ng-star-inserted']")
    public static WebElement deleteIcon;
    
    @FindBy(xpath="//ul[@class='cdk-drop-list list-group srflist']//span[@class='deleteIcon ng-star-inserted']")
    public static WebElement Runer_Delect;
    
    @FindBy(xpath="//span[text()='Delete']")
    public static WebElement DelectRuner2;
    
    @FindBy(xpath="//input[@type='radio' and @value='delete']")
    public static WebElement delete_radio_btn;
    
    @FindBy(xpath=" //div//button[@type='submit' and text()='Ok']")
    public static WebElement delete_okbtn;
    
    @FindBy(xpath="(//div[@class='e-footer-content'])//button[text()='Save']")
    public static WebElement save_btnn;
    
    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@id='Last Name']")
    public static WebElement lastName;
    
	@FindBy(xpath="(//input[@id='startDate_input'])[2]")
	public static WebElement startDate_input;
	
	@FindBy(xpath="//mat-select[@formcontrolname='app_cal_status']")
	public static WebElement appointment_Status;

	@FindBy(xpath="(//mat-select[@formcontrolname='app_cal_status'])[2]")
	public static WebElement appointment_Statuss;
    
	@FindBy(xpath="//*[text()=' Ready ']")
    public static WebElement Appointmentstatuscontent;
	
	
	@FindBy(xpath="//*[text()='Add Run ']")
    public static WebElement addrun;
	
	
	
	@FindBy(xpath="//*[@placeholder='Run Name']")
    public static WebElement runner_Name;
	

	@FindBy(xpath="(//div[@class='modal-content']//button[text()='Save'])[2]")
    public static WebElement runner_Name_Save_Btn;
	
	// -----------
	
	@FindBy(xpath="//*[@class='tab-footer p-2']//button[text()='Ok']")
    public static WebElement Delect_Okay_Btn;

	@FindBy(xpath="(//div[@class='Viewset d-flex']//div)")
    public static WebElement visibalityt;

	@FindBy(xpath="//*[@placeholder='Search Appointment']")
    public static WebElement search_Appointment;
	
	@FindBy(xpath="//*[@name='appointmentfilter']")
    public static WebElement appointmentfilter_checkbox;
	
	
	@FindBy(xpath="(//*[@class='inner_filter_search']//span//input)[2]")
    public static WebElement staf_Filter;

	
	@FindBy(xpath="//div[@class='quick_edit_icons']//button[@title='Edit']")
    public static WebElement edit_button;
	
	
	@FindBy(xpath="//*[contains(@src,'calender-edit.png')]")
    public static WebElement Edit_iconnn;
	
	
	@FindBy(xpath="//label[text()='Description : ']/following-sibling::span[1]")
    public static WebElement getthevaluefromdesc;
	
	@FindBy(xpath="(//tr//td[@class='e-work-cells e-work-hours' and @role='gridcell'])[4]")
    public static WebElement cl_Pluse;
	
	@FindBy(xpath="//li[@id='Add']")
    public static WebElement add_Apointmernt;
	
	@FindBy(xpath="//button[@title='Copy']")
    public static WebElement copy_button;
	
	
	@FindBy(xpath="//*[text()='Copy Appointment']")
    public static WebElement Appointmentcopy_heading;
	
	@FindBy(xpath="//*[@class='slider round customwidth']")
    public static WebElement Repet_radio_btn;
	
	@FindBy(xpath="//div[@class='repeatevntpopup']//*[contains(@class, 'Newsavebtn') and contains(text(), 'Ok')]")
    public static WebElement Repet_popup_okay_btn;
	
	@FindBy(xpath="(//*[@class='e-end-on-label' and text()='End'])[2]")
    public static WebElement End;
	
	@FindBy(xpath="//div[@class='repeatevntpopup']//*[@title='Until']/following-sibling::*[@aria-label='select']")
    public static WebElement Add_datepicker;
	
	
	//span[@class="e-input-group-icon e-date-icon e-icons" and @aria-label="select"]

	
	@FindBy(xpath="//*[@class='e-icons e-recurrence-icon']")
    public static WebElement Repeat_appintmernt;
	
	@FindBy(xpath="//*[@title='Edit']//*[@class='e-btn-icon e-icons e-edit-icon']")
    public static WebElement Edit_icon;
	
		
	@FindBy(xpath="//div[@id='scheduleQuickDialog']//*[text()='Entire series']")
    public static WebElement entire_Series_btn;
	
	@FindBy(xpath="//*[@aria-label='Edit event']")
    public static WebElement edit_Event_btn;
	
	
	@FindBy(xpath="//*[contains(@title, 'daily on') and contains(@title, 'until ')]")
    public static WebElement Repeat_appontment_verification;
	
	@FindBy(xpath="//div[@class='e-input-wrapper e-end-on-date']//input[contains(@name, 'ej2-datepicker') and @aria-live='assertive' and @title='Until']")
    public static WebElement get_value_Datepicker;
	
	@FindBy(xpath="//*[@class='time task']")
    public static WebElement calendar_setting_visible_info;

	
	@FindBy(xpath="//*[@id='app_view_drop']")
    public static WebElement Appointment_view_dropdown;

	@FindBy(xpath="//*[@class='fas fa-ellipsis-h']")
    public static WebElement threedot;
	

	@FindBy(xpath="//button[text()='View Account']")
    public static WebElement view_Account;
	
	@FindBy(xpath="(//div[contains(text(),'Default appointment type')])[1]")
    public static WebElement Default_appointment_type_filed;
	
	@FindBy(xpath="(//mat-select[@formcontrolname='default_staff_appointment'])[1]")
    public static WebElement Default_appointment_type_filed_select;
	
	@FindBy(xpath="(//mat-select[@name='toMake'and @formcontrolname='default_staff_appointment'])[1]")
    public static WebElement Defaultdropdown;
	
	
	
	@FindBy(xpath="//p[text()='Account']")
    public static WebElement account_Text;
	
	
	
	@FindBy(xpath="(//*[contains(text(),'Appointment staff')])[1]/following::*[@id='employee'][1]")
    public static WebElement Appointmentstaff_Filed;
	

	@FindBy(xpath="(//*[contains(normalize-space(text()), 'Account manager')])[1]/following::mat-select[1]")
    public static WebElement account_manager_filed;
	
	@FindBy(xpath="//div[@id='acc_manager_update_popoup']//*[@class='modal-footer']//button[text()='Ok']")
    public static WebElement account_manager_update_popup;
	
	
	@FindBy(xpath="(//*[@class='Newsavebtn greenbtn mr-2 Newsavebtn_Onchange ng-star-inserted'])[1]")
    public static WebElement Save_btn;
	
	@FindBy(xpath="//div[text()='Appointments']")
    public static WebElement Appointments_btn;
	
	@FindBy(xpath="(//*[@aria-hidden='true'and @class='fa fa-plus' ])[1]")
    public static WebElement Appointments_plus_icon;
	
	@FindBy(xpath="//p[text()='Accounts']")
    public static WebElement Accounts_btn;
	
	@FindBy(xpath="//*[@id='cont_company']//*[@aria-label='Company Name Filter Input']")
    public static WebElement company_Name_Search;
	
	@FindBy(xpath="(//div[@class='ag-header-cell ag-focus-managed']//input[@aria-label='Company Name Filter Input'])[3]")
    public static WebElement company_Name_Search2;
	
	@FindBy(xpath="(//input[@aria-label='Company Name Filter Input'])[3]")
    public static WebElement company_Name_Search_send;
	
	
	@FindBy(xpath="(//*[@ref='rightContainer']//*[@class='fas fa-ellipsis-v'])[1]")
    public static WebElement Three_dot_btn;
	
	@FindBy(xpath="//*[text()=' Add Appointment']")
    public static WebElement Add_Appointment;
	
	@FindBy(xpath="(//a[@href='home'])[2]")
    public static WebElement home_button;
	
	@FindBy(xpath = "//a[@class='mat-menu-trigger']")
	public static WebElement plusicon;
	
	@FindBy(xpath = "//*[text()='+ Job']")
	public static WebElement add_Job;
	
	@FindBy(xpath = "(//*[@id='inputPassword'])[1]")
	public static WebElement search_Contact;

	@FindBy(xpath = "(//*[@id='calSearch'])[1]")
	public static WebElement search_Icon;

	@FindBy(xpath = "(//*[@class='contacts mb-1 ng-star-inserted']//p)[1]")
	public static WebElement select_the_contact;
	
	@FindBy(xpath = "//span[text()='Accounts']/following-sibling::p")
	public static WebElement accounts_select;
	
	@FindBy(xpath = "//*[@id='searchdata']")
	public static WebElement search_Contacts;
	
	@FindBy(xpath = "//span[@class='mat-option-text']//*[text()='Contacts']")
	public static WebElement Contacts_option;
	
	@FindBy(xpath = "//div[@class='custom_drop']//*[@class='form-group inputclose']")
	public static WebElement custom_job_contact;
	
	@FindBy(xpath = "//*[@id='scheduleEditForm']/div[5]/div/span//following::p")
	public static WebElement Select_contact;
	
	
	@FindBy(xpath = "//i[@class='fas fa-calendar-day']")
	public static WebElement dayview;
	
	@FindBy(xpath = "//*[@aria-describedby='cdk-describedby-message-4']")
	public static WebElement Month_View;
	
	
	@FindBy(xpath = "//*[text()='Add Postcode ']")
	public static WebElement Postcode_add;
	
	@FindBy(xpath = "//*[@id='calpostcode']")
	public static WebElement Postcodetext_Box;
	
	@FindBy(xpath = "//div[@class='multiplecardlayout manageRunWidth']//*[@class='list-group srflist']//li")
	public static WebElement  no_Records_Found;
	
	@FindBy(xpath = "//div[@class='multiplecardlayout manageRunWidth']//*[@class='list-group srflist']//span[@class='deleteIcon ng-star-inserted']")
	public static WebElement  pincode_delect;
	
	@FindBy(xpath = "//label[@class='switch slotdisplay']//span[@title='ON']")
	public static WebElement slotdisplay_ON;
	
	@FindBy(xpath = "//label[@class='switch slotdisplay']//span[@title='OFF']")
	public static WebElement slotdisplay_Off;
	
	@FindBy(xpath = "//*[@class='slider round']")
	public static WebElement slotdisplay_Button;
	
	@FindBy(xpath = "//*[@id='cal_defslotview']")
	public static WebElement cal_defslotview;
	
	
	
	
}






