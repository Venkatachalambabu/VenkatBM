package Add_customer_scenario;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

public class Add_Customer_pageobject {
	
	@FindBy(xpath = "//*[@class='nav-head']/mat-toolbar-row/div/div[1]/div/a[8]")
	public static WebElement more;
	
	@FindBy(xpath = "//*[@class='nav-head']/mat-toolbar-row/div/div[1]/div/a[8]/div/a[4]")
	public static WebElement contacts;
	
	@FindBy(xpath = "(//*[@id='dropdownMenuButton'])[2]")
	public static WebElement addbtn;
	

	@FindBy(xpath = "//*[@class='search']")
	public static WebElement search;
	
	
	@FindBy(xpath = "(//div/a[contains(text(),'Contact')])[2]")
	public static WebElement customerbtn;
	
	@FindBy(xpath = "//*[text()=' Add New Contact']//following::select[@name='contactlayoutselect']")
	public static WebElement chooselayout;
	
	
	@FindBy(xpath = "//*[text()='Contact Type ']/following::mat-form-field[1]/div/div/div[1]/mat-select/div/div[1]")
	public static WebElement contacttypedefault;
	
	
	
	@FindBy(xpath = "//*[@id='addNewContact']/div/div/div/h5")
	public static WebElement addcustomerheading;
	
	@FindBy(xpath = "//*[@id='addNewContact']//*[text()='First Name']/following::mat-select[1][following::*[@placeholder='First Name']]/div/div[1]/span")
	public static WebElement salutation;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[3]")
	public static WebElement selectsalutation;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[1]")
	public static WebElement salutationsearch;
	
	@FindBy(xpath = "//*[@id='custform']/div[1]/div/div[2]/div[2]/div/div/div[2]/mat-form-field/div/div[1]/div/mat-select/div/div[1]")
	public static WebElement contacttypeshow;
	
	
	@FindBy(xpath = "//*[@id='addNewContact']//*[@placeholder='First Name']")
	public static WebElement firstname;
	
	@FindBy(xpath = "//*[@id='addNewContact']//*[@placeholder='Last Name']")
	public static WebElement lastname;
	
	@FindBy(xpath = "//*[@id='addNewContact']//*[@placeholder='Mobile']")
	public static WebElement mobile;
	
	@FindBy(xpath = "//*[text()=' Add New Contact']//following::*[normalize-space(text())='Email']//following::input[1]")
	public static WebElement email;
	
	@FindBy(xpath = "//*[@id='addNewContact']//*[@placeholder='Email']")
	public static WebElement email2;
	
	@FindBy(xpath = "//*[@class='contactview']//div[@class='error-msg ng-star-inserted']")
	public static WebElement emailerr;
	
	
	@FindBy(xpath = "//*[@id='addNewContact']//*[@placeholder='Phone']")
	public static WebElement phone;
	
	@FindBy(xpath = "(//*[@placeholder='Fax'])[1]")
	public static WebElement fax;
	
	@FindBy(xpath = "(//*[@class='contactview']//div[@class='error-msg ng-star-inserted'])[1]")
	public static WebElement phoneerrormsg;
	
	@FindBy(xpath = "(//*[@placeholder='Mobile']//following::div[1])[1]")
	public static WebElement mobileerrormsg;
	
	@FindBy(xpath = "//*[text()='Role']/following::mat-select[1]/div/div[1]")
	public static WebElement role;
	
	
	@FindBy(xpath = "//*[@class='cdk-overlay-pane']/div/div/footer/button")
	public static WebElement addnewrole;
	
	@FindBy(xpath = "//*[@id='userdefinedoptionsroledynamicForm']//following::div[@class='listaddtata']/div[1]/button")
	public static WebElement plusrole;
	
	@FindBy(xpath = "//*[@id='addtext']")
	public static WebElement addroletextbox;
	
	@FindBy(xpath = "(//*[@id='userdefinedoptionsroledynamicForm']//following::button[6])[1]")
	public static WebElement savenewrole;
	
	@FindBy(xpath = "//*[@id='userdefinedoptionsroledynamicForm']//div[1]/span/i")
	public static WebElement closeaddrole;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[4]")
	public static WebElement selectrole;
	

//	@FindBy(xpath = "//*[@id='addNewContact']//*[normalize-space(.)='Default Contact']/following::div[4]")
//	public static WebElement defcontact;
	
	@FindBy(xpath = "(//*[@id='addNewContact']//*[normalize-space(.)='Default Contact']/following::input[@type='checkbox'])[1]")
	public static WebElement defcontact;
 
	
	
	@FindBy(xpath = "//*[text()=' Add New Contact']//following::*[normalize-space(text())='Company Name']")
	public static WebElement companynamefield;
	
	
	@FindBy(xpath = "//*[text()='Company Name ']/following::input[1]")
	public static WebElement companyname;
	
	@FindBy(xpath = "//*[@id='Company Name']")
	public static WebElement accountcompanyname;
	
	@FindBy(xpath = "//*[@id='custform']/div[1]/div/div[4]/div[1]/div[1]/div/div[2]/div/div/div/div/div/span")
	public static WebElement suggestion;
	
	@FindBy(xpath = "//*[@class='search_company']//following::p[1]")
	public static WebElement selectcompany;
	
	@FindBy(xpath = "//*[@id='addContactComp']//following::i[1]")
	public static WebElement removecompany;
	
	@FindBy(xpath = "//*[text()=' Add New Contact']//following::*[normalize-space(text())='Address1']//following::textarea[1]")
	public static WebElement address1;
	
	//*[text()=' Add New Contact']//following::*[normalize-space(text())='Address1']//following::textarea[1]
	@FindBy(xpath = "//*[@id='address_type']")
	public static WebElement addresstype;
	
	
	@FindBy(xpath = "//*[text()=' Add New Contact']//following::*[normalize-space(text())='Address2']//following::textarea[1]")
	public static WebElement address2;
	
	@FindBy(xpath = "//*[text()=' Add New Contact']//following::*[normalize-space(text())='Town / City']//following::input[1]")
	public static WebElement city;
	
	@FindBy(xpath = "(//*[text()='Source']//following::mat-form-field[1]//following::div[3])[8]")
	public static WebElement source;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[3]")
	public static WebElement selectsource;
	
	@FindBy(xpath = "//*[text()=' Add New Contact']//following::*[normalize-space(text())='State / County']//following::input[1]")
	public static WebElement state;

	@FindBy(xpath = "//*[text()=' Add New Contact']//following::*[normalize-space(text())='State / County']//following::mat-select[1]/div/div[1]")
	public static WebElement stateselect;
	
	@FindBy(xpath = "(//*[text()='State / County'])[3]/following::mat-select[1]/div/div[1]/span/span")
	public static WebElement stateselectedvalue;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-pane']/div/div/div/mat-option[1]/span/ngx-mat-select-search/input")
	public static WebElement statesearch;
	

	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[42]")
	public static WebElement selectstate;
	
	@FindBy(xpath = "//*[@id='contact_zipcodepostcode']")
	public static WebElement zipcode;
	
	@FindBy(xpath = "//*[@id='contact_zipcodepostcode']/preceding::i[1]")
	public static WebElement zipcodesearch;
	
	
	@FindBy(xpath = "(//*[@id='contactDynamicform']/select)[3]")
	public static WebElement country;
	
	@FindBy(xpath = "//*[@id='addNewContact']/div/div/div/span/i")
	public static WebElement close;
	
	@FindBy(xpath = "//*[@placeholder='Currency']")
	public static WebElement currency;
	
	@FindBy(xpath = "//*[@id='custform']//*[@type='submit']")
	public static WebElement savebtn;
	
	@FindBy(xpath = "(//*[@name='ismarketingemails'])[1]")
	public static WebElement mailcheckboxyes;
	
	@FindBy(xpath = "(//*[@name='isdocumentreceived'])[1]")
	public static WebElement documentcheckbox;
	
	@FindBy(xpath = "(//*[@name='isdocumentreceived'])[2]")
	public static WebElement documentcheckbox2;
	
	@FindBy(xpath = "(//*[@name='isonlineportal'])[1]")
	public static WebElement onlinecheckbox;
	
	
	
	@FindBy(xpath = "//*[@id='yes1']/following::i")
	public static WebElement documentsetting;
	
	@FindBy(xpath = "//*[@id='dynamic0']")
	public static WebElement setting1;
	
	@FindBy(xpath = "//*[@id='dynamic1']")
	public static WebElement setting2;
	
	@FindBy(xpath = "//*[@id='dynamic2']")
	public static WebElement setting3;
	
	@FindBy(xpath = "//*[@id='dynamic3']")
	public static WebElement setting4;
	
	@FindBy(xpath = "//*[@id='dynamic4']")
	public static WebElement setting5;
	
	@FindBy(xpath = "//*[@id='dynamic5']")
	public static WebElement setting6;
	
	@FindBy(xpath = "//*[@placeholder='Enter Your Name']")
	public static WebElement username;
	
	@FindBy(xpath = "//*[@placeholder='Enter Your Password']")
	public static WebElement password;
	
	@FindBy(xpath = "//*[@placeholder='Enter Your Confirm Password']")
	public static WebElement confirmpassword;
	
	@FindBy(xpath = "//*[text()='Set Configure ']")
	public static WebElement setconfigure;
	
	@FindBy(xpath = "//*[@id='custform']/div[2]/button[2]")
	public static WebElement cancelbtn;
	
	//@FindBy(xpath = "//*[@placeholder='Email Address1']")
	//public static WebElement emailaddress;

	
	@FindBy(xpath = "(//*[@id='yes'])[1]")
	public static WebElement radiobtn;
	
	@FindBy(xpath = "(//*[@id='no'])[1]")
	public static WebElement radiobtn1;
	
	@FindBy(xpath = "(//*[@id='reminder']/igx-input-group/div[1]/igx-prefix/igx-icon)[2]")
	public static WebElement date1;
	
	@FindBy(xpath = "//*[@class='igx-calendar__body-row']/following::div[1]/following::igx-day-item[3]/span")
	public static WebElement selectdate1;
	

	
//	//@FindBy(xpath = "//*[@id='custform']/div[1]/div/div[6]/div/div[9]/div/div[2]/app-dynamic-field/input")
//	public static WebElement number;
	
	@FindBy(xpath = "(//*[@id='contactDynamicform']/input)[11]")
	public static WebElement singleline;
	
	@FindBy(xpath = "//*[text()='*Only number is allowed']")
	public static WebElement numbererrmsg;
	
	@FindBy(xpath = "(//*[text()='Date & Time1'])[1]/following::input[1]")
	public static WebElement datetime;
	

	@FindBy(xpath = "(//*[@class='e-input e-lib e-keyboard e-datetimepicker']/following::span[3])[1]")
	public static WebElement time;
	
	@FindBy(xpath = "(//*[@id='contactDynamicform']/select)[2]")
	public static WebElement dropdown;
	
	@FindBy(xpath = "(//*[@id='contactDynamicform']/textarea)[3]")
	public static WebElement multipleline;
	
	@FindBy(xpath = "//*[@id='contactDynamicform']/ng-multiselect-dropdown/div/div[1]/span")
	public static WebElement multipleselect;
	
	@FindBy(xpath = "//*[@id='contactDynamicform']/ng-multiselect-dropdown/div/div[2]/ul[2]/li[1]/div")
	public static WebElement selectmultipleselect;

	
	@FindBy(xpath = "//*[text()='Add New Source']")
	public static WebElement addnewsource;

	@FindBy(xpath = "(//*[@id='userdefinedoptionsdynamicForm']/div/div/div[2]/div[1]/div[2]/div/div[1]/button)[2]")
	public static WebElement addplusbtn;

	@FindBy(xpath = "//*[@id='addtext']")
	public static WebElement addnewtext;


	@FindBy(xpath = "//*[@id='userdefinedoptionsdynamicForm']/div/div/div[2]/div[2]/div/div[3]/div/button[1]")
	public static WebElement savenewsourcebtn;

	
	@FindBy(xpath = "//*[@id='userdefinedoptionsdynamicForm']/div/div/div[1]/span/i")
	public static WebElement closeaddsourcepage;

	@FindBy(xpath = "//*[@id='selectedoption']/option[6]")
	public static WebElement option6;

	@FindBy(xpath = "//*[@id='selectedoption']/option[5]")
	public static WebElement option5;

	

	@FindBy(xpath = "//*[@id='custform']/div[1]/div/div[4]/div[1]/div[1]/div/div[2]/div/div")
	public static WebElement companysuggetion;
	
	@FindBy(xpath = "//*[@id='custform']/div[1]/div/div[4]/div[1]/div[1]/div/div[2]/div/div/div/div/p[1]")
	public static WebElement companysuggselect;
	
	@FindBy(xpath = "//*[@class='alert-load ng-star-inserted']")
	public static WebElement newcompanytoast;

	@FindBy(xpath = "(//*[@row-id='0'])[2]/div[1]/div")
	public static WebElement Commonfirstcolumn;
	
	@FindBy(xpath = "(//*[@row-id='0'])[3]/div[1]/div/span")
	public static WebElement threedot;
	
	@FindBy(xpath = "(//*[text()=' View Account'])[1]")
	public static WebElement viewaccountbtn;
	
	@FindBy(xpath = "(//*[normalize-space(text())='Edit contact'])[1]")
	public static WebElement threedoteditbtn;
	
	@FindBy(xpath = "(//*[text()=' Delete'])[1]" )
	public static WebElement threedotdeletebtn;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public static WebElement deleteokaybtn;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div[3]/button[1]")
	public static WebElement contactdeleteokaybtn;
	
	
	@FindBy(xpath = "//*[@id='dropdownMenuButton1']")
	public static WebElement globalthreedot;
	
	@FindBy(xpath = "//*[@id='dropdownMenuButton1']/following::div[1]/button[3]")
	public static WebElement globaldelete;
	
	@FindBy(xpath = "(//*[normalize-space(text())='Total Record'])[1]")
	public static WebElement totalrecord;
	
	
	@FindBy(xpath = "(//*[normalize-space(text())='Total Record'])[1]/following::label[1]")
	public static WebElement totalrecordcount;
	
	@FindBy(xpath = "(//*[text()=' Add Job'])[1]")
	public static WebElement threedotaddjob;
	
	@FindBy(xpath = "//*[@id='contactmutilpePopupTwo']/div/div")
	public static WebElement chooseaccountpopup;
	
	
	@FindBy(xpath = "//*[@id='contactmutilpePopupTwo']/div/div/form/div[1]/div/div[2]/select")
	public static WebElement chooseaccounttype;
	
	@FindBy(xpath = "//*[@id='contactmutilpePopupTwo']/div/div/form/div[2]/button[1]")
	public static WebElement proceedbtn;
	
	@FindBy(xpath = "//*[@id='contactmutilpePopupTwo']/div/div/form/div[2]/button[2]")
	public static WebElement chooseaccounttypecancelbtn;
	
	
	
	
}
