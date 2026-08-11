package Appointment_Module;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class New_Appointment_Page_Object {

	@FindBy(xpath ="//a[@class='mat-menu-trigger']")
    public static WebElement plusicon;

    @FindBy(xpath ="//li[text()='+ Appointment']")
    public static WebElement appointmentbtn;

    @FindBy(xpath ="//div[@class='e-title-text']")
    public static WebElement headingCheck;

    @FindBy(id="isPrivate")
    public static WebElement prvateradiobtn;

    @FindBy(id="isConfirm")
    public static WebElement confirmedRadiobtn;

    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@id='Last Name']")
    public static WebElement lastName;

    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@id='inputPassword']")
    public static WebElement jobsearchbox;

    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@id='Company Name']")
    public static WebElement companyName;

    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@id='First Name']")
    public static WebElement firstName;

    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']// textarea[@placeholder='Address1']")
    public static WebElement address1;

    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']// textarea[@placeholder='Address2']")
    public static WebElement address2;

    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@placeholder='Town / City']")
    public static WebElement townCity;

    @FindBy(xpath="(//*[@id='schedule_dialog_wrapper']//div[contains(@id, 'mat-select-value')])[3]")
    public static WebElement selectState ;


    @FindBy(xpath="//*[@placeholder='State / County']")
    public static WebElement selectState1 ;
  
    
    @FindBy(xpath ="//select[@id='created_by']")
    public static WebElement created_by;
    
    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@id='job_zipcodepostcode']")
    public static WebElement job_zipcodepostcode;

    @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@placeholder='Phone']")
    public static WebElement phone ;

   @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@placeholder='Mobile']")
   public static WebElement mobile ;

   @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@placeholder='Email']")
   public static WebElement email ;

    @FindBy(xpath="//*[text()='Role ']/following-sibling::div[1]")
    public static WebElement selectRole ;
    
    
    @FindBy(xpath="(//mat-option[@class='mat-option mat-focus-indicator ng-star-inserted']//span[@class='mat-option-text'])[1]")
    public static WebElement selectRole_Filed ;
    
    
    @FindBy(xpath="//*[text()='Source ']/following-sibling::div[1]")
    public static WebElement select_Source ;
    
    @FindBy(xpath="(//span[@class='mat-option-text'])[3]")
    public static WebElement select_Source__type ;
    
    @FindBy(xpath="//input[@placeholder='Search' and @aria-label='dropdown search']")
    public static WebElement selectRoleSearch ;

   @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@placeholder='CRE Test']")
   public static WebElement customerRef ;

   @FindBy(xpath = "//*[@id='schedule_dialog_wrapper']//input[@placeholder='ARE Test']")
   public static WebElement additionalRef;
   
   
   @FindBy(xpath="//*[@id='schedule_dialog_wrapper']//input[@placeholder='Customer Ref']")
   public static WebElement customerReff ;

   @FindBy(xpath = "//*[@id='schedule_dialog_wrapper']//input[@placeholder='Additional Ref']")
   public static WebElement additionalReff;


   @FindBy(xpath = "//*[@id='schedule_dialog_wrapper']//input[@placeholder='Status Notes']")
   public static WebElement statusNotes;

   @FindBy(xpath = "(//*[@id='schedule_dialog_wrapper']//input[@placeholder='Date & Time'])[1]")
   public static WebElement dateTime3;

    @FindBy(xpath = "(//*[@id='schedule_dialog_wrapper']//input[@placeholder='Date & Time'])[2]")
    public static WebElement dateTime4;

   @FindBy(xpath = "(//*[@id='schedule_dialog_wrapper']//input[@placeholder='dd-MM-yyyy'])[1]")
   public static WebElement date3;

    @FindBy(xpath = "(//*[@id='schedule_dialog_wrapper']//input[@placeholder='dd-MM-yyyy'])[2]")
    public static WebElement date4;

    @FindBy(xpath = "( //*[@id='schedule_dialog_wrapper']//input[@type='checkbox'])[3]")
    public static WebElement checkbox;
	
	@FindBy(id="appointmentType")
	public static WebElement appointmentType;
	
	@FindBy(xpath="//*[@id='employee']")
	public static WebElement stafftype;
	
	@FindBy(xpath="(//*[@id='schedule_dialog_wrapper']//div[contains(@id, 'mat-select-value')])[1]")
	public static WebElement searchdata;
	
	@FindBy(xpath = "(//*[text()='Jobs'])[2]")
	public static WebElement jobdrop;
	
	@FindBy(xpath = "//span[text()='Accounts']")
	public static WebElement accounts;
	
	@FindBy(xpath = "(//span[text()='Contacts'])[1]")
	public static WebElement contact;
	
	@FindBy(xpath = "//*[text()='Organisation Name ']")
	public static WebElement organisation;
	
	@FindBy(xpath = "//*[text()='Appointment type ']")
	public static WebElement Appointmenttypecontent;
	
	@FindBy(xpath="//select[@name='employee']")
	public static WebElement singleselect;
	
	@FindBy(xpath ="//*[@id='employee']")
	public static WebElement staff;
	
	@FindBy(xpath="(//input[@aria-label='multiselect-select-all']/following-sibling::div)")
	public static WebElement staffselectall;	
			
//	@FindBy(xpath="(//input[@aria-label='multiselect-select-all']/following-sibling::div)[2]")
    @FindBy(xpath="//*[text()='Staff ']/following::input[@aria-label='multiselect-select-all']")
	public static WebElement staffselectall2;

	@FindBy(xpath ="//*[text()='Staff ']/following::input[@aria-label='Venky']")
	public static WebElement Select_user;
	
	@FindBy(xpath="(//*[text()='Select All'])")
	public static WebElement staffselectalll;
	
	@FindBy(xpath="(//ul//div[text()='Select All'])[2]")
	public static WebElement staffselectalll2;
	
	@FindBy(xpath="//div[@id='schedule_dialog_wrapper']//textarea[@id='jobDescription']")
	public static WebElement jobDescription;
	
	
			

			@FindBy(xpath="(//label[@for='e-textlabel'])[1]")
			public static WebElement icons;
			
	@FindBy(xpath="//span[@class='withoutGrey']")
	public static WebElement productbox;
	
	
	 @FindBy(xpath="//button[@class='Newsavebtn greenbtn mr-2' and text()='Save']")
	// @FindBy(xpath="//*[@type='button' and text()='Save' and @class='e-control e-btn e-lib e-primary e-event-save e-flat Newsavebtn_Onchange' ]")
	public static WebElement Newsavebtn;
	
	
	@FindBy(xpath="(//i[@class='far fa-calendar-alt'])[2]")
	public static WebElement selectDateicon;
	
	@FindBy(xpath="//button[text()='Save & Assign']")
	public static WebElement save_Assign;
	
	
	@FindBy(id="startDate_input")
	public static WebElement startDate_input;
	
	
	@FindBy(xpath="//span[contains(@class, 'error-span') and contains(text(), 'unavailable ')]")
	public static WebElement appointmentSeductDate;
	
	@FindBy(xpath="//span[contains(@class, 'error-span') and contains(text(),"+"The appointment schedule does not fall within the staff's working"+")]")
	public static WebElement appointmentSeductDate2;
	
	@FindBy(id="startTime_input")
	public static WebElement startTime_input;
	
	@FindBy(id="endTime_input")
	public static WebElement endTime_input;
	
	@FindBy(xpath="//*[text()='Estimated Time for Job Time ']")
	public static WebElement jobtime_mm;
	
	@FindBy(xpath="//input[@name='jobtime_hh']")
	public static WebElement hours;
	
	
	@FindBy(xpath="//div[@class='flexwrite']//b[text()='To']")
	public static WebElement to;
	
	
	
	@FindBy(xpath="//input[@name='jobtime_mm']")
	public static WebElement minutes;
	
	@FindBy(xpath="//mat-select[@formcontrolname='app_cal_status']")
	public static WebElement appointment_Status;
	
	@FindBy(xpath="//*[text()='Appointment Status ']/following::div[@class='multiselect'][1]")
	public static WebElement appointment_Statuss;
	
	
	
	@FindBy(xpath="//*[text()='Appointment Status ']")
    public static WebElement Appointment_file_Text;
	
	
	
	@FindBy(xpath="//span[@class='mat-option-text']")
	    public static List< WebElement> Appointmentstatuscontent;
	 
	@FindBy(xpath="//*[@id='schedule_dialog_wrapper']/div[3]/button[2]")
	public static WebElement saveButton;
	//(//*[contains(@class,'e-event-save') and @type='button' and contains(text(),'Save')])[1]
	//   
	@FindBy(xpath="(//*[@class='e-control e-btn e-lib e-primary e-event-save e-flat Newsavebtn_Onchange' and @type='button' and text()='Save'])[1]")
	public static WebElement saveButtonn;
	
	@FindBy(xpath="//*[text()='Appointment Status ']")
	public static WebElement fileUpload;
	
	@FindBy(xpath="//*[text()='Upload Here ']")
	public static WebElement uploadHere;
	
	@FindBy(xpath="//p[contains(text(), 'has an appointment scheduled')]")
	public static WebElement InformationAlert;
	
	  //   @FindBy(xpath="//p/following-sibling::button[@type='button' and text()='Ok']")
	
	@FindBy(xpath="//*[@class='warning_foot']//button[text()='Ok']")
	public static WebElement btn1stpath;

	@FindBy(xpath="//*[@class=\"cdk-global-overlay-wrapper\"]//button[@type=\"button\" and text()='Ok']")
	public static WebElement btn2ndpath;
	
	@FindBy(xpath="//div[@class='customhover']")
	public static WebElement Alljobcontent;
	
	@FindBy(xpath="//input[@id='search_for']")
	public static WebElement findmyappointment; 
	   
	@FindBy(xpath="//a[contains(text(), 'TestAppointment')]")
	public static WebElement companynameclick;
	
	@FindBy(xpath="(//*[text()='Appointments'])[1]")
	public static WebElement alljobAppointment;
	    
	   
    @FindBy(xpath ="//button[text()=' Add Product ']")
    public static WebElement addProduct;

      // [216]
    @FindBy(xpath="(//a[@class='mat-tooltip-trigger dropdown-item gty ng-star-inserted'])")
    public static WebElement listofproducts;

    @FindBy(xpath="(//div[text()='Venky'])[1]")
	public static WebElement Selectstaffsingle;
    
    @FindBy(xpath="(//*[@class='inner_filter_search'])[2]//input[@placeholder='Search Staff']")
  	public static WebElement searchStafftextbox;
    
    @FindBy(xpath="//a[text()='All jobs']")
  	public static WebElement Alljobs;
    
    @FindBy(xpath="//mat-tab-group[@class='mat-tab-group job_gird_tab mat-primary']//*[text()='Default View']")
  	public static WebElement alljobs_Default_view;
    
    @FindBy(xpath="//a[@class='celldataClss' and contains(text(), 'FirstnameTest')]")
  	public static WebElement fullname;
   
    @FindBy(xpath="//div[@col-id='Job Ref No']//a[@class='celldataClss']")
  	public static WebElement jobrefnum;
   
    @FindBy(xpath="//input[@id='search_for' and @placeholder='Search for']")
  	public static WebElement searchbox;

    @FindBy(xpath="(//*[text()='Appointments'])[1]")
  	public static WebElement AppointmentsTab;
    
    @FindBy(xpath="(//button[@class='Newcancelbtn' and text()='Back'])[2]")
  	public static WebElement AppointmentsTab_close; 
    
    @FindBy(xpath="//button//i[@class='fa fa-plus pr-1']")
  	public static WebElement new_Appointment_Addaljobpage;
    
    @FindBy(xpath="(//input[@data-bs-toggle='tooltip' and @data-bs-placement='top' and @disabled='true'])[1]")
  	public static WebElement Appointmentsheading;

    @FindBy(xpath="(//div[@class='ag-cell-wrapper']//a[text()='FirstnameTest158'])")
	public static WebElement alljobfnameclicked; 
	    
	@FindBy (xpath="(//select[@id='employee'])[2]")
	public static WebElement staff_employee;	
	    
	@FindBy(xpath="//div[@class='e-title-text' and text()='New Appointment']")
	public static WebElement appoinmentHeading;
	
	@FindBy(xpath="//*[@id='app_view_drop']")
	public static WebElement appoinment_calendar_View;
	
	@FindBy(xpath="(//div[@id='userdefinedoptionsevent']//i[@class='fas fa-times'])[1]")
	public static WebElement apclose;

   @FindBy(xpath="//*[@id='account_manager']")
  	public static WebElement account_Manager;
    
   @FindBy(xpath="//*[@id='account_manager']")
 	public static WebElement AddAppointment_successfuly;
	
	

   @FindBy(xpath = "//*[text()='Success']/following-sibling::p[1]")
	public static WebElement Successmessage;
   
   // -------------------------------------------------------------------------------
   
   @FindBy(xpath = "//div[@class='form-check']//input[@id='appointmentCheckBox']")
  	public static WebElement appointmentCheckBox;
  
   @FindBy(xpath = "//div[@class='form-check']//input[@id='staffdefaultCheck']")
  	public static WebElement staffdefaultCheck;
   
   @FindBy(xpath = "//a[text()='Dashboard']]")
  	public static WebElement Dashboard;
   
    @FindBy(xpath = " //*[contains(text(),'All Day')]//div[@role='checkbox']")
 	public static WebElement alldayCheckbox;
 
   @FindBy(xpath = "//label[text()='Time :']/following-sibling::span[text()='All Day']")
 	public static WebElement allDayVerification;
   
   @FindBy(xpath = "//*[@id='schedule_dialog_wrapper']/div[3]/button[2]")
	public static WebElement copy_save_btn;
   
   @FindBy(xpath = "//label[text()='Description : ']/following::span[1]")
  	public static WebElement Description_forCopyAppointment;
   @FindBy(xpath = "//label[text()='Description : ']/following::span[1]")
 	public static WebElement Description_for_CalendarAppointment;
   
   @FindBy(xpath ="//button[@aria-label='Next' and @title='Next']")
 	public static WebElement Next_arrow;
   
   @FindBy(xpath =" (//button[text()='Show More'])[1]")
	public static WebElement Showmore_btn;
   
   
   @FindBy(xpath ="//*[text()='+  Add Appointment']")
	public static WebElement add_Appointment_btn ;
   
   
   @FindBy(xpath ="//*[@id='show']")
  	public static WebElement showProduct_btn ;
   
	@FindBy(xpath = "(//*[@id='sampleModal1']//*[text()='Width']//following::input[1])[2]")
	public static WebElement width;

	@FindBy(xpath = "(//*[@id='sampleModal1']//*[text()='Drop']//following::input[1])[2]")
	public static WebElement drop;
	
	@FindBy(xpath = "(//*[@id='sampleModal1']//*[text()='Supplier']/following::select[1])[2]")
	public static WebElement supplier;
	
	@FindBy(xpath = "//*[contains(@src,'calender-edit.png')]")
	public static WebElement Appointemnt_edit_icon;
	
	
	@FindBy(xpath = "//*[@id='employee']")
	public static WebElement Staft_dropdown_select;
	
	@FindBy(xpath = "//*[contains(text(), 'The appointment schedule ')]")
	public static WebElement Error_appointment_scheduled;
	
	@FindBy(xpath = "(//*[@id='schedule_dialog_wrapper']//input[@id='First Name']/ancestor::div[5]//span)[1]")
	public static WebElement Salutation ;
	
	@FindBy(xpath = "(//*[@class='contacts ng-star-inserted']//*[normalize-space()='Accounts'])[1]/following::p[1]")
	public static WebElement Accounts_data ;
	
	
}




