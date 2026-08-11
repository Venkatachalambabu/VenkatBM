package Rework_Scnarios;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Rework_Object {
	
	@FindBy(xpath="//div[@class='new_jobform']//input[@class='emptyspace ng-untouched ng-pristine ng-valid ng-star-inserted']")
	public static WebElement Accout_ref;
	
	@FindBy(xpath="(//select[@id='dynamicAboveSelect'])[1]")
	public static WebElement job_Status_Select;
	
	@FindBy(xpath="//*[@class='new_header']")
	public static WebElement edit_Job_Content;


	@FindBy(xpath="//div[@class='new_jobform dataInnerselect']//input")
	public static WebElement Job_Ref_No;

	@FindBy(xpath="(//select[@id='dynamicAboveSelect'])[1]//option")
	public static List <WebElement> selcted_all_value_get;

	@FindBy(xpath="(//div[@class='ag-pinned-left-header']//input[@type='checkbox'])[1]")
	public static WebElement checkbox;

	@FindBy(xpath="//div//button//i[@class='fas fa-ellipsis-h']")
	public static WebElement threedot;

	@FindBy(xpath="//button[text()='Rework']")
	public static WebElement rework_btn;

	@FindBy(xpath="//input[@name='netprice']")
	public static WebElement netprice_get;
	
	@FindBy(xpath="//select[@id='update']")
	public static WebElement reworkpopup;
	
	@FindBy(xpath="(//select[@id='dynamicAboveSelect'])[2]")
	public static WebElement order_status;
	
	@FindBy(xpath="//select[@id='update']//option")
	public static List <WebElement> rework_all_status;
	
	@FindBy(xpath="//select[@id='job']")
	public static WebElement updatejobstatus;
	
	@FindBy(xpath="//select[@id='job']//option")
	public static List <WebElement> all_updatejobstatus;
	
	@FindBy(xpath="//select[@id='rework_reason']")
	public static WebElement rework_reason;
	
	@FindBy(xpath="(//select[@id='rework_accepted by'])[2]")
	public static WebElement Rework_accepted_by;

	@FindBy(xpath="//textarea[@placeholder='Description']")
	public static WebElement rework_description;

	@FindBy(xpath="(//input[@aria-haspopup='dialog'])[15]")
	public static WebElement Rework_date;
	
	@FindBy(xpath="//div[@class='modal-footer']//button[@type='button' and  text()='Save' and @class='Newsavebtn greenbtn']")
	public static WebElement Save_btn;	
	
	@FindBy(xpath="//*[text()=' Update job status']")
	public static WebElement upstatus;
	
	@FindBy(xpath="(//input[@class='emptyspace ng-untouched ng-pristine ng-valid ng-star-inserted'])[1]")
	public static WebElement afAccout_ref;

	@FindBy(xpath="//div[@class='new_jobform dataInnerselect']//input")
	public static WebElement afJob_Ref_No;

	@FindBy(xpath="//input[@name='netprice']")
	public static WebElement afnetprice_get;

	@FindBy(xpath="//*[text()='Create']")
	public static WebElement create_btn;

	@FindBy(xpath="//td[text()='NET']/following-sibling::td//b")
	public static WebElement invoicenetprice;
	
	@FindBy(xpath="//button[text()='Invoice']")
	public static WebElement Create_newincoviceHeading;

	@FindBy(xpath="//*[text()='Invoice & Payments']")
	public static WebElement invoiceTab;

	@FindBy(xpath="//p[contains(@class, 'hyperLink')]")
	public static WebElement invoiceTabinvoiceno;
	
	@FindBy(xpath="//*[text()='Create new invoice']")
	public static WebElement created_invoice_heading;
	
	
	@FindBy(xpath="//button[@id='wholesave']")
	public static WebElement first_Save_btn;


	@FindBy(xpath="(//input[@class='emptyspace ng-untouched ng-pristine ng-valid ng-star-inserted'])[2]")
	public static WebElement first_Accout_ref;

	@FindBy(xpath="//div[@class='new_jobform dataInnerselect']//input")
	public static WebElement first_Job_Ref_No;

	@FindBy(xpath="//input[@name='netprice']")
	public static WebElement first_netprice_get;

	@FindBy(xpath="(//select[@id='dynamicAboveSelect'])[2]")
	public static WebElement first_order_status;
	
	
	@FindBy(xpath="//textarea[@placeholder='Description']")
	public static WebElement rework_description2;
	


	@FindBy(xpath="(//input[@aria-haspopup='dialog'])[16]")
	public static WebElement Rework_date2;		
	
			
	
}
