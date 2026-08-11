package All_Jobs_Module;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Initilaizer.login_the_page;

public class AllJobsPage extends login_the_page{

	
	@FindBy(xpath = "//*[normalize-space()='First Name']/following::*[@role='combobox'][1]//span[contains(@class,'mat-select-min-line')]")
	public WebElement firstnamesalutation;
	
	@FindBy(xpath = "//*[@id='First Name']")
	public WebElement firstnameValue;
	
	@FindBy(xpath = "//*[@id='Last Name']")
	public WebElement lastnameValue;
	
	@FindBy(xpath = "//*[normalize-space()='Account Type']/following::app-dynamic-field[@id='Dynamicform'][1]//select")
	public WebElement accountType;
	
	@FindBy(xpath = "//*[@placeholder='Mobile']")
	public WebElement mobileno;
	
	@FindBy(xpath = "//*[@id='Company Name']")
	public WebElement companyName;
	
	@FindBy(xpath = "//select[@id='organisation_name']")
	public WebElement organizationName;
	
	@FindBy(xpath = "//*[@placeholder='Address2']")
	public WebElement address2;
	
	@FindBy(xpath = "//*[@placeholder='Address1']")
	public WebElement address1;
	
	@FindBy(xpath = "//*[@placeholder='Email']")
	public WebElement email;
	
	@FindBy(xpath = "//*[text()='Account manager']//following::select[@id='account_manager']")
	public WebElement accountManager;
	
	
	@FindBy(xpath = "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//button[normalize-space()='Copy job']")
	public WebElement clickCopyjobbtn; 
	
	@FindBy(xpath = "//*[@class='modal-body copyjob']")
	public WebElement copyPopup;
	
	@FindBy(xpath = "//*[contains(@class,'copyjob_popup')]//*[text()='Ok']")
	public WebElement clickOkbtn;
	
	@FindBy(xpath = "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//button[normalize-space()='Delete job']")
	public WebElement clickdeletebtn;
	
	@FindBy(xpath = "//*[@class='sucess del']")
	public WebElement deletepopup;
	
	@FindBy(xpath = "//*[@class='sucess del']//*[text()='Ok']")
	public WebElement deleteokbtn;
	
	@FindBy(xpath = "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//button[normalize-space()='View jobs']")
	public WebElement viewjobs;
	
	@FindBy(xpath = "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//button[normalize-space()='Customer']")
	public WebElement clickCustomer;
	
	@FindBy(xpath = "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//button[normalize-space()='Add task']")
	public WebElement addTaskOption;
	
	@FindBy(xpath = "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//button[normalize-space()='Add event']")
	public WebElement addEvent;
	
	@FindBy(xpath = "//*[@id='mat-tab-content-0-1']/div/div[1]/div[1]/table/tbody")
	public WebElement appointmentList;
	
	@FindBy(xpath = "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//button[normalize-space()='Create job']")
	public WebElement createjob;
	
	@FindBy(xpath = "//*[contains(@class,'totalclass')]/label[normalize-space()='Total Record']")
	public WebElement totalrecord;
	
	@FindBy(xpath = "//*[@class='accordion']")
	public WebElement visibleDropdown;
	
	@FindBy(xpath = "//span[text()='Default View']/following::span[contains(@class,'fa-pen')][1]")
	public WebElement editView;
	
	@FindBy(xpath = "//*[contains(@class, 'customcolumnicongrp')]")
	public WebElement clickSidemenu;
	
	@FindBy(xpath = "//*[contains(@class,'dropdown-menu')]//button[normalize-space()='Reset Column Size']")
	public WebElement Resetcolumn;

	@FindBy(xpath = "//*[@id='customviewsection']")
	public WebElement dropdownView;
	
	@FindBy(xpath = "//*[@id='addviewform']//button[text()='Save']")
	public WebElement saveBtn;
	
	@FindBy(xpath = "//*[contains(@class,'Newaddbtn')][normalize-space()='Add View']")
	public WebElement addview;
	
	@FindBy(xpath = "//input[@formcontrolname='subView']")
	public WebElement subViewCheckbox;

	@FindBy(xpath = "//*[contains(@class,'form-check')]//following::input[@id='seperatetab']")
	public WebElement createseparateTab;
	
	@FindBy(xpath = "//input[@id='viewname']")
	public WebElement enterViewName;
	
	@FindBy(xpath = "(//input[@id='availablecol'])[1]")
	public WebElement mainAvailablesearch;
	
	@FindBy(xpath = "//input[@id='availablecol']/following::ul[contains(@class,'e-list-parent')][1]")
	public WebElement availablecontainer;
	
	@FindBy(xpath = "//*[@class='sucess del']//button[text()='Ok']")
	public WebElement clickdelOKbutton;
	
	@FindBy(xpath = "(//*[@id='accordionExample']//ul[contains(@class,'e-list-parent')]/li//span[contains(@class,'delete_icon')])[1]")
    public WebElement deletebutton;
	
	@FindBy(xpath = "//i[contains(@class,'fa-filter')]")
	public WebElement filter;
	
	@FindBy(xpath = "//*[@id='fill_search']")
	public WebElement filtersearch;
	
	@FindBy(xpath = "(//*[contains(@class, 'saveas_new dropup')]//button[normalize-space()='Save'])[1]")
	public WebElement filterSave1;
	
	@FindBy(xpath = "(//*[contains(@class, 'saveas_new dropup')]//button[normalize-space()='Save'])[2]")
	public WebElement filterSave2;
	
	@FindBy(xpath = "//button[text()='Apply filter']")
	public WebElement applyfilter;
	
	@FindBy(xpath = "//button[normalize-space()='Bulk update']")
	public WebElement bulkUpdate;
	
	@FindBy(xpath = "//*[@formcontrolname='updateField']")
	public WebElement bulkupdateselectDropdown;
	
	@FindBy(xpath = "//button[text()='Update']")
	public WebElement updatebtn;
	
	@FindBy(xpath = "//*[@class='footbtn_updatenotes']/button[text()='Proceed']")
	public WebElement proceedbtn;
	
	@FindBy(xpath = "//*[@class='footbtn_updatenotes']/button[text()='Cancel']")
	public WebElement cancelBtn;
	
	@FindBy(xpath = "//igx-date-picker[@formcontrolname='updateValue']//input[contains(@class,'igx-date-picker__input-date')]")
	public WebElement dateInput;
	
	@FindBy(xpath = "//button[text()='Clear']")
	public WebElement clearFilter;
	
	@FindBy(xpath = "//label[text()='Account Ref']//following::div[2]//input")
	public WebElement accountRefInput;
	
	@FindBy(xpath = "//label[normalize-space()='Created Date']/following::input[1]")
	public WebElement fromDateInput;
	
	@FindBy(xpath = "//label[normalize-space()='Created Date']/following::input[2]")
	public WebElement toDateInput;
	
	@FindBy(xpath = "//button[normalize-space()='Reports']")
	public WebElement reports;
	
	@FindBy(xpath = "//*[contains(@class, 'dropdown-menu-right show')]//a[normalize-space()='Order Confirmation']")
	public WebElement report1;
	
	@FindBy(xpath = "//*[contains(@class, 'dropdown-menu-right show')]//a[normalize-space()='Quotation']")
	public WebElement report2;
	
	@FindBy(xpath = "//*[contains(@class, 'dropdown-menu-right show')]//a[normalize-space()='Invoice']")
	public WebElement report3;
	
	@FindBy(xpath = "//*[contains(@class, 'dropdown-menu-right show')]//a[normalize-space()='Works Order']")
	public WebElement report4;
	
	@FindBy(xpath = "//*[text()='Send Email']")
	public WebElement sendemail;
	
	@FindBy(xpath = "(//td[text()='Adobe PDF'])[2]")
	public WebElement clickemailformat;
	
	@FindBy(xpath = "//input[@placeholder='Enter To Email...']")
	public WebElement enterToEmail;
	
	@FindBy(xpath = "//*[@id='message_rte-edit-view']")
	public WebElement enterSubject;
	
	@FindBy(xpath = "//button[text()='Send']")
	public WebElement clickSendEmail;
	
	@FindBy(xpath = "//input[@aria-label='Account Ref Filter Input']")
	public WebElement accountref;
	
	@FindBy(xpath = "//*[text()='Works order report']//following::button[text()='Generate Report']")
	public WebElement worksorderreport;
	
	@FindBy(xpath = "//*[contains(@class, 'dotbtn dropdown')]/i[contains(@class, 'fa-ellipsis')]")
	public WebElement globalThreedotExport;
	
	
	@FindBy(xpath = "//*[contains(@class, 'dropdown-menu')]//button[text()='Export']")
	public WebElement clickExport;
	
	@FindBy(xpath = "//input[@type='radio' and @id='current']/following::label[text()='Current view']")
	public WebElement currentview;
	
	@FindBy(xpath = "//label[text()='Current view']//following::button[text()='Export']")
	public WebElement exportCta;
	
	@FindBy(xpath = "//label[text()='All columns']//following::button[text()='Export']")
	public WebElement exportCta1;
	
	@FindBy(xpath = "//input[@type='radio' and @id='allcolumns']")
	public WebElement allcolumns;
	
	@FindBy(xpath = "//button[contains(@class,'Newaddbtn') and normalize-space()='Add Filter']")
	public WebElement addFilterInView;
	
	@FindBy(xpath = "//*[@aria-label='Options list']//following::span[text()='Job Ref No']")
	public WebElement selectedFilterInViews;
	
	@FindBy(xpath = "//div[@id='filterscroll']//ng-select")
	public WebElement clickFilterdropdown;
	
	@FindBy(xpath = "//*[contains(@class, 'wrap show')]//button[text()='Manage columns']")
	public WebElement manageColumns;
	
	@FindBy(xpath = "//*[contains(@class, 'saveas_newlayout')]//following::button[contains(@class,'dropdown-toggle-split')]")
	public WebElement saveAsNewdropdown;
	
	@FindBy(xpath = "//*[contains(@class, 'saveas_newlayout')]//a[text()='Save as new']")
	public WebElement saveAsNew;
	
	@FindBy(xpath = "//*[contains(@class, 'saveas_newlayout')]//button[text()='Save']")
	public WebElement savenewLayout;
	
	
	@FindBy(xpath = "//a[normalize-space()='All jobs']")
	public WebElement alljobs;
	
	@FindBy(xpath = "//*[@class='curcompanyname']")
	public WebElement dbname;
	
	@FindBy(xpath = "//input[@placeholder='Search for']")
	public WebElement searchInput;
	
	@FindBy(xpath = "(//*[contains(@class,'totalclass')]//label)[2]")
	public WebElement totalValue;
	
	@FindBy(xpath = "//label[normalize-space()='Job Ref No']/following::input[1]")
	public WebElement jobRefNoField;
	
	@FindBy(xpath = "//label[text()='Account Ref']//following::input[1]")
	public WebElement accountRefField;
	
	@FindBy(xpath = "//*[text()='Order Status']/following::select[1]")
	public WebElement orderStatusDropdown;
	
	@FindBy(xpath = "(//*[text()='Price Details']//following::button[text()='Show more'])[1]")
	public WebElement showMore;
	
	@FindBy(xpath = "//label[normalize-space()='Job Status']/following::select[1]")
	public WebElement jobStatusDropdown;
	
	@FindBy(xpath = "//*[@name='listnetprice']")
	public WebElement listNetPriceEle;
	
	@FindBy(xpath = "//*[@name='grosspricevalue']")
	public WebElement grossPriceEle;
	
	@FindBy(xpath = "//button[text()='Contact Info']")
	public WebElement contactInfoField;
	
	@FindBy(xpath = "(//div[contains(@class,'mat-tab-header-pagination-after')])[1]")
	public WebElement forwardarrow;
	
	@FindBy(xpath = "(//input[@aria-label='Job Ref No Filter Input'])[2]")
	public WebElement jobRefFilter;
	
	@FindBy(xpath = "//div[contains(@class,'ag-row-first')]//button[contains(@class,'dropdown-toggle')]")
	public WebElement clickThreeDot;
	
	@FindBy(xpath = "//button[@id='wholesave' and normalize-space(text())='Save']")
	public WebElement save;
	
	@FindBy(xpath = "(//*[@col-id='productname']//span/a)[1]")
	public WebElement productElement;
	
	@FindBy(xpath = "//span[contains(normalize-space(.),'Copy product only')]")
	public WebElement copyradiobtn;
	
	@FindBy(xpath = "//*[@name='deliverycostvalue']")
	public WebElement deliveryChargeElement;
	
	@FindBy(xpath = "//*[@name='netprice']")
	public WebElement netPriceElement;
	
	@FindBy(xpath = "//div[contains(@class,'mat-tab-label-content')][normalize-space()='Appointments']")
	public WebElement appointmentTab;
	
	@FindBy(xpath = "//input[@formcontrolname='viewname']")
	public WebElement viewNameInput;
	
	@FindBy(xpath = "//input[@type='checkbox' and @value='jobstatus']")
	public WebElement clickCheckboxJobStatus;
	
	@FindBy(xpath = "//select[contains(@id,'filtercon')]")
	public WebElement selectDropdown;
	
	@FindBy(xpath = "//mat-select[contains(@id,'filtercon')]")
	public WebElement selectValue;
	
	@FindBy(xpath = "//input[@type='checkbox' and @id='account-ref']")
	public WebElement clickCheckboxAccountref;
	
	@FindBy(xpath = "//input[@type='checkbox' and @id='created-date']")
	public WebElement clickCheckboxCreatedDate;
	
	@FindBy(xpath ="//label[contains(normalize-space(),'View Name')]")
	public WebElement clickoutsideInViews;
	
	@FindBy(xpath = "//input[@id='quickFilter']/following-sibling::span")
	public WebElement overallCheckbox;
	
	
	@FindBy(xpath = "//*[text()='Select field']")
	public WebElement clickOutside;
	
	@FindBy(xpath = "(//div[@role='gridcell' and @col-id='Job Status']//i[contains(@class,'fa-caret-down')])[1]")
	public WebElement dropdown1;
	
	@FindBy(xpath = "//*[text()='Works Order report']//following::button[text()='Generate report']")
	public WebElement generateReport;
	
	
	
	
	
}
