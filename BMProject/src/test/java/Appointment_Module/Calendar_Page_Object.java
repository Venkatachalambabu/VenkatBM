package Appointment_Module;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Calendar_Page_Object {

    @FindBy(xpath="//a[text()='Calendar']")
	public static WebElement CalendarTap;
    
    @FindBy(xpath="//span[text()='Calendar']")
  	public static WebElement Calendar_hearding;
    
    @FindBy(xpath="//button[text()='Go']")
 	public static WebElement Appointment_Go_btn;
    
    @FindBy(xpath="//input[@placeholder='Search Staff']")
  	public static WebElement searchStafftextbox;
    
    @FindBy(xpath="//a[text()='Calendar']")
  	public static WebElement calendartext;
    
    @FindBy(xpath="//a[contains(@class, 'ng-star-inserted') and contains(text(),'Calendar')]")
  	public static WebElement calendartextttt;
    
    @FindBy(xpath="(//*[@class='form-check'])[2]//input[@class='form-check-input']")
  	public static WebElement filterbyStaff;
    
    @FindBy(xpath="//span[text()='Appointments']")
  	public static WebElement clout;
    
    @FindBy(xpath="//div[@class='collapse show']//input[@placeholder='Search Appointment']")
  	public static WebElement searchAppointment;
    
    @FindBy(xpath="//label[text()=' All Appointment ']")
  	public static WebElement searchAppointmentAll;
    
    @FindBy(xpath="//button[@title='Delete']")
  	public static WebElement Appointmentdelete;
    
    @FindBy(xpath="(//div[@class='e-dlg-content' and @id='scheduleQuickDialog_dialog-content'])")
	 public static WebElement AppointmentdeleteContentcheck; 
   
    @FindBy(xpath="(//div[@class='e-dlg-content' and @id='scheduleQuickDialog_dialog-content'])")
	 public static WebElement Appointmentdeleteeventcheck; 
    
 
    @FindBy(xpath="//*[@id='scheduleQuickDialog_title']")
 	 public static WebElement Appointmentdelete_single_Event; 
     
    
    @FindBy(xpath="//div[@id='scheduleQuickDialog']//button[text()='Delete']")
  	public static WebElement Appointmentpopupdelete;
    
    @FindBy(xpath=" //*[@aria-label='Entire series']")
  	public static WebElement deleteEntireSeries;
    
    @FindBy(xpath="//button[contains(text(), 'Delete event')]")
  	public static WebElement delete_Single_Event;
    
    @FindBy(xpath="//div[@class='mat-tooltip-trigger colorpatten']")
  	public static WebElement Calendar_Weekviewe;
    
    @FindBy(xpath="//div[@class='setting_btn ng-star-inserted']//div")
  	public static WebElement calendar_Golble_Search;
    
    
    @FindBy(xpath="//input[@placeholder='Search appointments']")
  	public static WebElement calendar_Golble_Search_Enter;
    
    @FindBy(xpath="(//*[@id='fntoride']//span)[1]")
          	public static WebElement Apclick;
    
    @FindBy(xpath="//input[@placeholder='Search appointments']")
  	public static WebElement calendar_Golble_Edit_close;
    
    @FindBy(xpath="//*[@id='app_view_drop']")
  	public static WebElement appointment_view_Multi_select;
    
    @FindBy(xpath="//*[contains(@id,'mat-select')]")
  	public static WebElement appointment_view_Multi_selectt;
   
    
    @FindBy(xpath="//div[@class='cdk-overlay-pane']//span//span")
  	public static WebElement appointment_view_Multi_select_option;
    
    
    
    // ---------------
    
    @FindBy(xpath = "//div[@class='form-check']//input[@id='appointmentCheckBox']")
  	public static WebElement appointmentCheckBox;
  
   @FindBy(xpath = "//div[@class='form-check']//input[@id='staffdefaultCheck']")
  	public static WebElement staffdefaultCheck;

   @FindBy(xpath = "//label[text()='Name : ']/following::span[1]")
  	public static WebElement get_Name;
    
   @FindBy(xpath = "//label[text()='Ref. No : ']/following::span[1]")
  	public static WebElement cl_Ref_no;
   
   
    @FindBy(xpath = "//label[text()='Description : ']/following::span[1]")
 	public static WebElement cl_Description;
   
   @FindBy(xpath = "//label[contains(text(),'Appointment Type')]/following::span[1]")
 	public static WebElement Cl_Appointment_Type;
  
   @FindBy(xpath ="//label[contains(text(),'Staff Name')]/following::span[1]")
	public static WebElement cl_Staff_name;
  
    @FindBy(xpath ="//label[contains(text(),'Appointment Date')]/following::span[1]")
  	public static WebElement cl_start_date;
   
    @FindBy(xpath ="//label[contains(text(),'Start Time')]/following::span[1]")
 	public static WebElement cl_start_time;
   
   @FindBy(xpath ="//label[contains(text(),'End Time :')]/following::span[1]")	
   public static WebElement cl_end_time;

 
	@FindBy(xpath="//div[@class='quick_edit_icons']//button[@title='Edit']")
   public static WebElement edit_button;

	@FindBy(xpath="//img[@src='assets/calender-edit.png']")
   public static WebElement Ap_edit_button;
	
	  @FindBy(xpath="//*[@class='fas fa-bell menuicon']")
	   public static WebElement bell_Button;
	  
	  @FindBy(xpath="//h4[text()='Notification']")
	   public static WebElement notification_Popup;
	  
	  @FindBy(xpath="//p[text()='Calendar']")
	  public static WebElement calendar_Section;
	  
	  @FindBy(xpath="//*[text()='Notification Verification Description']")
	  public static WebElement Notification_description;
	  
	  @FindBy(xpath="//*[normalize-space(text())='Notification Verification Description']/following::div[@class='rightcontent'][1]")
	  public static WebElement Notification_date;
	 
	
	
    
}
