package Setting_Modules;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Order_From_Page_Object {
	
	@FindBy(xpath="//*[@id='dropdownMenuLink1']")
	public static WebElement click_Select_Report;
	

	
	@FindBy(xpath="//*[text()=' Quotation']")
	public static WebElement quotation;
	
	@FindBy(xpath="//*[@id='StiViewer_JsViewerMainPanel']/div[2]/div/table/tbody/tr/td[1]/table/tbody/tr/td[3]/div/table/tbody/tr/td[2]")
	public static WebElement send_Email;

	@FindBy(xpath="(//td[@class='stiJsViewerClearAllStyles' and text()='Adobe PDF'])[2]")
	public static WebElement pDF_formamt;


	@FindBy(xpath="//*[text()=' Invoice']")
	public static WebElement invoicee;
	
	@FindBy(xpath="//*[text()=' Order Confirmation']")
	public static WebElement order_Confirmation;
	
	
	@FindBy(xpath = "//*[@class='nav-head']/mat-toolbar-row/div/div[2]/a[2]/i")
	public static WebElement settings;
	
	@FindBy(xpath="//*[@id='settingscroll']/div/div[6]/div/div/div[2]/div/div/a")
	public static WebElement Emailtag;
	

	
	
	@FindBy(xpath="//*[@id='email_docmain']/div/div[2]/button")
	public static WebElement addemailbtn;
	
	@FindBy(xpath="//*[@id='contact_choose']")
	public static WebElement selectuser;
	
	@FindBy(xpath="//*[@id='email_setting_emailaddress']")
	public static WebElement emialaddress;
	
	@FindBy(xpath="//*[@id='email_setting_displayname']")
	public static WebElement displayname;
	
	@FindBy(xpath="//*[@id='multiemail-config']/div/div[2]/div[2]/div[3]/div[2]/div/div/div/div[3]/app-emaildomaintoggle/div/label")
	public static WebElement Frommail;
	
	@FindBy(xpath="//*[@id='emailsettingform']/div[3]/button[1]")
	public static WebElement nextbtn;
	
	@FindBy(xpath="//*[@id='verifyEmailModal']/div[3]/button[2]")
	public static WebElement verfycancelbtn;
	
	
}
