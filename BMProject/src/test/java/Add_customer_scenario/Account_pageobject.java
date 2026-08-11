package Add_customer_scenario;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Account_pageobject {

	@FindBy(xpath = "(//*[@class='nav-head']//following::a[contains(text(),'More')])[1]")
	public  WebElement more;
	
	@FindBy(xpath = "(//*[@class='nav-head']//following::a[contains(text(),'Contact')])[1]")
	public  WebElement contacts;
	
// 	@FindBy(xpath = "(//*[@id='dropdownMenuButton'])[2]")
	@FindBy(xpath = "(//*[@id='dropdownMenuButton'])[2]")
	public  WebElement addbtn;
	
	@FindBy(xpath = "(//div/a[contains(text(),'Contact')])[2]")
	public  WebElement customerbtn;
	
	@FindBy(xpath = "(//div/a[contains(text(),'Account')])[2]")
	public  WebElement accountbtn;
	

	@FindBy(xpath = "(//*[@id='dropdownMenuButton'])[2]//following::div[1]/a[2]")
	public  WebElement accountbtn2;
	
	@FindBy(xpath = "(//*[text()='Choose Account Type']//following::mat-form-field[1]//following::div[2])[1]")
	public  WebElement accounttype;
	
	@FindBy(xpath = "(//*[text()='Company Info']//following::div[normalize-space(text())='Account Ref']//following::input[1])[1]")
	public  WebElement accountref;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[3]")
	public  WebElement selectcontactcontract;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[2]")
	public  WebElement selectcontactdomestic;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[4]")
	public  WebElement selectcontacttrade;
	

	@FindBy(xpath = "//*[@id='contacttypemodel']/div/div/form/div[3]/button[1]")
	public  WebElement nextbtn;
	
	@FindBy(xpath = "//*[@placeholder='Mobile']")
	public  WebElement mobile;
	
	@FindBy(xpath = "(//*[normalize-space(.)='Company Info'])[1]/following::text()[normalize-space(.)='Email'][1]//following::input[1]")
	public  WebElement email;
	
	@FindBy(xpath = "(//*[@id='contactDynamicform']/div/div)[2]")
	public  WebElement emailerr;
	
	
	@FindBy(xpath = "(//*[normalize-space(.)='Company Info'])[1]/following::text()[normalize-space(.)='Phone'][1]//following::input[1]")
	public  WebElement phone;
	
	@FindBy(xpath = "(//*[@placeholder='Fax'])[1]")
	public  WebElement fax;
	
	@FindBy(xpath = "(//*[@id='Company Name'])[1]")
	public  WebElement accountcompanyname;
	
	@FindBy(xpath = "(//*[normalize-space(.)='Company Info'])[1]/following::text()[normalize-space(.)='Zipcode / Postcode'][1]//following::input[1]")
	public  WebElement accountzipcode;
	
	@FindBy(xpath = "(//*[@id='Zipcode / PostcodeClear'])[1]//following-sibling::span/i")
	public  WebElement accountzipcodesearch;
	
	@FindBy(xpath = "(//*[@id='customform']/div[2]/button[1])[1]")
	public  WebElement accountsave;
	
	
	@FindBy(xpath = "(//*[@id='customform']/div[2]/button[2])[1]")
	public  WebElement accountcancel; 
	
	@FindBy(xpath = "//select[@id='ref']")
	public  WebElement ref_select;
	
	@FindBy(xpath = "//*[text()='Off']")
	public  WebElement offbutton;
	
	@FindBy(xpath = "(//*[@id='ref']//option)[1]")
	public  WebElement ref_selectoption;
	
	@FindBy(xpath = "//*[@title='Accounts']/div/p")
	public  WebElement accountpage;
	
	@FindBy(xpath = "//*[@class='header']/div[1]/ul/li/span")
	public  WebElement accountheading;
	
	@FindBy(xpath = "(//*[@id='cont_company']//*[@col-id='Company Name'])[2]/div/span/span/a")
	public  WebElement companycolumn;
	
	@FindBy(xpath = "(//*[@id='cont_company']//*[@col-id='Account Ref'])[2]/div/span/span/a")
	public  WebElement Accountrefcolumn;
	
	@FindBy(xpath = "(//*[@row-id='0'])[2]/div[1]/div")
	public  WebElement Commonfirstcolumn;
	

	
	@FindBy(xpath = "(//*[text()='Company Info']//following::div[normalize-space(text())='Account Ref']//following::button[1])[1]")
	public  WebElement accounteditbutton;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public  WebElement accountsaveedit;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[2]")
	public  WebElement accountcanceledit;
	
	@FindBy(xpath = "(//*[text()='Company Info']/following::button[@type='submit'][1])[1]")
	public  WebElement editsavebtn;
	
	@FindBy(xpath = "(//*[normalize-space(text())='Company Info']//following::button[@class='Newcancelbtn'])[1]")
	public  WebElement editcancelbtn;
	
	
	@FindBy(xpath = "(//*[@class='header']/ul/li/span)[1]")
	public  WebElement afteraccounteditheading;
	
	@FindBy(xpath = "(//*[@class='header']/ul/li/span)[1]")
	public  WebElement Viewaccountbtn;
	
	
	@FindBy(xpath = "(//*[@row-id='0'])[3]/div[1]/div/span")
	public  WebElement threedot;
	
	@FindBy(xpath = "(//*[text()=' View Account'])[1]")
	public  WebElement viewaccountbtn;
	
	@FindBy(xpath = "(//*[normalize-space(text())='Pricing'])[1]")
	public  WebElement pricingtag;
	
	@FindBy(xpath = "//*[@name='contactpricing']")
	public  WebElement vatratecheckbox;
	
	@FindBy(xpath = "//*[@id='accordion']/div/app-contact-pricing/div/div[2]/div/form/div/div[1]/div/div[1]/div/label")
	public  WebElement specificvatlabel;
	
	@FindBy(xpath = "//*[@id='vatrate']")
	public  WebElement VatRatetext;
	
	@FindBy(xpath = "//*[@id='defdeliverycost']")
	public  WebElement  delevrycost;
	
	@FindBy(xpath = "(//*[normalize-space(text())='Account'])[1]")
	public  WebElement accounttag;
	
	@FindBy(xpath = "(//*[@class='left_aside']//following::li)[2]/div/p")
	public  WebElement Accountsidemenu;
	
	@FindBy(xpath = "(//*[@id='customform']//select[@id='account_type'])[1]")
	public  WebElement accounttypeselected;
	
	@FindBy(xpath = "(//*[normalize-space(.)='Company Info'])[1]/following::text()[normalize-space(.)='Address1'][1]//following::textarea[1]")
	public  WebElement Address1;
	
	@FindBy(xpath = "(//*[normalize-space(.)='Company Info'])[1]/following::text()[normalize-space(.)='Address2'][1]//following::textarea[1]")
	public  WebElement Address2;
	
	@FindBy(xpath = "(//*[normalize-space(.)='Company Info'])[1]/following::text()[normalize-space(.)='Town / City'][1]//following::input[1]")
	public  WebElement City;
	

	
	
	
}
