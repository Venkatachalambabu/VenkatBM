package DashBoard_Module;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Dashboard_Object {

	@FindBy(xpath = "//mat-select[@id='dash_select_focus']")
	public static WebElement dashboard_Views_section;
	
	@FindBy(xpath = "//select[@class='form-control']")
	public static WebElement dashboard_Views_section2;

	@FindBy(xpath = "//*[@id='dash_select_focus-panel']//i[@class='fas fa-plus']")
	public static WebElement add_dashboard;

	@FindBy(xpath = "//*[text()='Create dashboard']")
	public static WebElement create_Dashboard;

	@FindBy(xpath = "//*[@name='dashboardName']")
	public static WebElement dashboardName;

	@FindBy(xpath = "(//form[contains(@class,'ng-valid')]//button[contains(@class,'Newsavebtn') and (@type='submit' or not(@type))])[2]")
	public static WebElement createDashboard_Save;

	@FindBy(xpath = "(//input[@placeholder='Enter dashboard name here'])[1]")
	public static WebElement heading_verifaied;

	@FindBy(xpath = "//button[normalize-space(text())='Add Dashlet']")
	public static WebElement Add_Dashlet_button;

	@FindBy(xpath = "(//div[@class='modal-header']//h5[text()='Add Dashlet'])[1]")
	public static WebElement add_Dashlet_Popup;

	@FindBy(xpath = "//input[@id='Existing Dashlet']")
	public static WebElement existing_Dashlet;

	@FindBy(xpath = "//input[@id='Existing view']")
	public static WebElement existing_view;

	@FindBy(xpath = "//select[@class='form-control']")
	public static WebElement select_Existing_Dashlet;

	@FindBy(xpath = "//p[text()='Name Already Exist']")
	public static WebElement Create_Dashboard_Exist;

	@FindBy(xpath = "//*[@class='btn-group Link ng-star-inserted']")
	public static WebElement Link_savebutton;

	@FindBy(xpath = "//*[@id='dashName']")
	public static WebElement dashName_geting;

	@FindBy(xpath = "//*[text()='Next']")
	public static WebElement Next_button;
	
	
	
	// --- get the Value Path 
	
	
	@FindBy(xpath = "//input[@id='dashName']")
	public static WebElement getdashletName;
	
	@FindBy(xpath = "//*[@name='xAxisvalue']")
	public static WebElement xAxisvalueFiled;
	
	
	@FindBy(xpath = "//*[@id='group']")
	public static WebElement group1;
	
	// -----

	@FindBy(xpath = "//*[@class='dash_cancel']//button[text()='Save']")
	public static WebElement dash_Save;

	@FindBy(xpath = "(//*[@id='dash_select_focus']//div[1]//span)[1]")
	public static WebElement Sected_Heading;

	@FindBy(xpath = "//*[text()='Are you sure want to delete?']")
	public static WebElement delete_Popup;

	@FindBy(xpath = "//p[text()='Are you sure want to delete?']/following::button[text()='Ok']")
	public static WebElement delete_Button;

	@FindBy(xpath = "(//img[@src='assets/zoom_out_grey.png'])[1]")
	public static WebElement Graph_View;

	@FindBy(xpath = "(//i[@mattooltip='Edit'])[1]")
	public static WebElement Dashlet_Edit_icon;

	@FindBy(xpath = "(//i[@mattooltip='Edit'])[2]")
	public static WebElement Dashlet_Edit_icon2;

	@FindBy(xpath = "//*[@name='xAxisvalue']")
	public static WebElement aggregate_Fields;

	@FindBy(xpath = "//*[@type='radio' and @value='Custom']")
	public static WebElement custom_radio;

	@FindBy(xpath = "//*[text()='Aggregate Fields']")
	public static WebElement aggregate_Fields_text;

	@FindBy(xpath = "//*[contains(@class,'modal-content')]//following::*[text()='save']")
	public static WebElement save_button;

	@FindBy(xpath = "//*[@class='greenbtn ng-star-inserted Newsavebtn Newsavebtn_Onchange']")
	public static WebElement save_button33;

	@FindBy(xpath = "//*[@value='Automatic' and @type='radio']")
	public static WebElement automatic_radio;

	@FindBy(xpath = "//i[@class='tabContentHide fas fa-chevron-left ng-star-inserted']")
	public static WebElement Arrow_mark;

	@FindBy(xpath = "//a[text()='All jobs']")
	public static WebElement all_Jobs;

	@FindBy(xpath = "//div[text()='Default View']")
	public static WebElement default_view;

	@FindBy(xpath = "(//*[@id='dash_select_focus'])")
	public static WebElement Dropdown_seclect;
	
	
	@FindBy(xpath = "//span[text()='All jobs']")
	public static WebElement alljobss;
	
	
	

	@FindBy(xpath = "//*[text()='Add New Dashlet']")
	public static WebElement add_New_Dashlet;

	@FindBy(xpath = "//*[@id='dashName']")
	public static WebElement enter_Dashlet_Name;

	@FindBy(xpath = "(//*[@mattooltip='Delete'])[2]")
	public static WebElement dashlet_Name_Delete;

	@FindBy(xpath = "(//*[text()=' Add New Dashlet '])[2]")
	public static WebElement add_New_Button;

	// Filter Condition Added

	@FindBy(xpath = "(//i[@class='fa fa-plus filterbox'])")
	public static WebElement filter_Pluse;

	@FindBy(xpath = "//div[@aria-haspopup='listbox']")
	public static WebElement filte_list1;
	
	@FindBy(xpath = "(//*[@class='visual_box ng-star-inserted']//div[@aria-haspopup='listbox'])[2]")
	public static WebElement filte_list2;
	

	@FindBy(xpath = "(//*[contains(@id,'filtercon')])[2]")
	public static WebElement Select2;
	

	@FindBy(xpath = "(//*[contains(@id,'filtercon')])")
	public static WebElement Select1;
	

	@FindBy(xpath = "(//*[@name='modules'])[2]")
	public static WebElement Select3;

	@FindBy(xpath = "//*[normalize-space(text())='Select All']")
	public static WebElement select_All;

	@FindBy(xpath = "//*[text()='Filter conditions']")
	public static WebElement filterconditionstxt;

	@FindBy(xpath = "(//*[contains(@id,'filtercon1')])[2]")
	public static WebElement Select22;
	
	@FindBy(xpath = "(//*[@name='modules'])[4]")
	public static WebElement Select4;
	
	
	// Sales Dashboard
	
	
	@FindBy(xpath = "//*[@for='Existing view']")
	public static WebElement Existing_view;
	
	@FindBy(xpath = "//select[@class='form-control']")
	public static WebElement form_control;

	@FindBy(xpath = "(//*[text()='Add Dashlet'])[1]")
	public static WebElement dashlet_add;
	
	@FindBy(id = "group")
	public static WebElement grouping;
	
	@FindBy(xpath ="//input[@id='dashName'])")
	public static WebElement dashName_Enter;
	
	@FindBy(xpath ="//form[@id='dashletForm']//button[translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='save']")
	public static WebElement dashletForm;
	
	@FindBy(xpath ="//*[@class='btn-group Link ng-star-inserted']")
	public static WebElement linkButton;
	
	
	@FindBy(xpath = "(//i[@class='fa fa-plus filterbox'])")
	public static WebElement filter_Plusesalse;

	// ------------------
	
	
	@FindBy(xpath="//div[@class='modal-header align-items-center']//*[@class='modal-title']")
	public static WebElement getting_heading;

	@FindBy(xpath="//*[contains(text(),'Total Record')]")
	public static WebElement totalrecord;
	
	
	@FindBy(xpath="//*[contains(text(),'Total Record')]/following::label")
	public static WebElement totalrecordCont;
	
	
	
	
	
	
	
	
	
	
	
}
