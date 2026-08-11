package Setting_Modules;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Customized_Modules_Objects {
	
	@FindBy(xpath="//a[@class='add d-none d-lg-block customsettting ng-star-inserted']")
	public static WebElement Setting_icon;
	
	@FindBy(xpath="//*[contains(@routerlink, 'customized-modules')]")
	public static WebElement modules;

	@FindBy(xpath="//*[@ref='centerContainer']//span//a[contains(text(), 'Automation Testing')]")
	public static WebElement automationLayoutName;
	
	@FindBy(xpath="//*[text()=' New Layout ']")
	public static WebElement layoutbutton;
	
	@FindBy(xpath="//*[@id='standardlayout']")
	public static WebElement selectlayout;
	
	@FindBy(xpath="//button[@class='greenbtn Newsavebtn Newsavebtn_Onchange' and text()='Next']")
	public static WebElement nextbutton;
	
	@FindBy(xpath="//*[@placeholder='Layout Name']")
	public static WebElement layout_name;
	
	@FindBy(xpath="//div[@class='modal-footer p-1']//button[text()=' Save ']")
	public static WebElement layout_save;
	
 //     (//span[text()='NO' and @title="NO" ])[2]
	@FindBy(xpath="(//*[@class='onoffswitch' and @style='cursor: pointer;']//label//span[text()='NO' and @title='NO'])[2]")
	public static WebElement layout_defalt_switch_automation;
			
	@FindBy(xpath="//*[contains(@style, 'border-left: 2px solid red')]")
	public static WebElement Mandatory_field;
	
	@FindBy(xpath="//div[@id='formelement']//*[contains(@style, 'border-left: 2px solid red')]//*[@class='dropdown-menu dropdown-menu-right show']//i")
	public static WebElement Mandatory_field_lockicon;

	@FindBy(xpath="//button[@type='submit' and text()=' Save ' and @class='Newsavebtn greenbtn ng-star-inserted']")
	public static WebElement Savebtn;
	
	
	@FindBy(xpath="//*[text()='Job Info']")
	public static WebElement Jobinfo_title;
	
	@FindBy(xpath="//*[text()=' Automation Testing  ']")
	public static WebElement automationlayouttext;
	
	@FindBy(xpath="//*[@class='modal-footer p-1']//button[@type=\"button\" and @data-dismiss=\"modal\" and @class=\"Newcancelbtn\" ]")
	public static WebElement Layout_cancel;
	
	@FindBy(xpath="//*[text()='ADD NEW SECTION']")
	public static WebElement add_new_section;
	
	@FindBy(xpath="//*[contains(text(), 'Additional Info')]")
	public static WebElement additional_filed_section;
	
	@FindBy(xpath="//label[@id='label']")
	public static WebElement new_fileds;
	
	@FindBy(xpath="//*[text()=' Percentage ']")
	public static WebElement filedd;
	
	@FindBy(xpath="//div[@id='week-4']")
	public static WebElement newfiledpath;
	
	@FindBy(xpath ="//a[@class='mat-menu-trigger']")
    public static WebElement plusicon;
	
	@FindBy(xpath ="//*[contains(text(), '+ Job')]")
    public static WebElement jobbutton;
	
	@FindBy(xpath ="//*[contains(text(), 'Additional Info')]//*[@class=\"fas fa-edit\"]")
    public static WebElement filed_edit;
	
	@FindBy(xpath ="//*[@id='description']")
    public static WebElement renameaddfiled;
	
	@FindBy(xpath ="//*[text()='Contact Info']")
    public static WebElement Contact_Info;

	@FindBy(xpath ="//*[@class=\"modal-footer\"]//button[@class=\"btn Newsavebtn greenbtn\"]")
    public static WebElement Saveeebtn;
	

	@FindBy(xpath ="//div[@id='week-4']//label[@class='ng-star-inserted']")
    public static WebElement gettextfiled;
	
	// -----------------------------------------Emails
	
	
	@FindBy(xpath ="//*[text()=' Emails ']")
    public static WebElement emailcontent;
	
	@FindBy(xpath ="//*[text()='User view']")
    public static WebElement userviewecontent;
	
	@FindBy(xpath ="//*[@class='btn-group float-right pr-3 add_all_activities_plus']")
    public static WebElement pluse_icon;
	
	@FindBy(xpath ="//*[text()='Add email']")
    public static WebElement Add_email_button;
	
	@FindBy(xpath ="//*[@id='from']")
    public static WebElement emailfrom;
	
	@FindBy(xpath ="//*[@aria-label='To Address']")
    public static WebElement To_address;
	
	@FindBy(xpath ="//*[@name='mailSubject']")
    public static WebElement emailsubject;
	
	@FindBy(xpath ="//*[@id='template']")
    public static WebElement template;
	
	@FindBy(xpath ="//*[@class='modal-footer justify-content-end']//button[text()='Send']")
    public static WebElement sendemail_id;
	
	
	@FindBy(xpath ="//button[text()='Send']")
    public static WebElement sentbtn;
	
	
	
	@FindBy(xpath ="(//*[normalize-space(text())='Show more' or normalize-space(text())='Show More'])[3]")
    public static WebElement Showmorebtn;
	
	@FindBy(xpath ="//*[@class='mat-tab-label-content' and text()='Email']")
    public static WebElement emailTab;
	
	@FindBy(xpath ="//*[@class='mat-tab-label-content' and text()='Notes']")
    public static WebElement notes_tab;
	
	

	@FindBy(xpath ="//*[@class='modal-header pt-2 pb-3']//i[@class='fas fa fa-times' and @aria-hidden='true']")
    public static WebElement Email_tab_close;
	
	
	
	

}
