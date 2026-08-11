package Task_module;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Task_Object {

	@FindBy(xpath = "//a[@class='mat-menu-trigger']")
	public static WebElement plusicon;

	@FindBy(xpath = "//li[text()='+ Task']")
	public static WebElement task_btn;

	@FindBy(xpath = "//H5[@class='modal-title' and text()='Add Task']")
	public static WebElement task_popup;

	@FindBy(xpath = "//label[text()='Staff']")
	public static WebElement task_staff;

	@FindBy(xpath = " (//*[@id='addtaskform']//input[@id='tasksubject' and @placeholder='Subject'])")
	public static WebElement task_subject;

	@FindBy(xpath = " ((//*[@id='addtaskform']//input[@id='tasksubject' and @placeholder='Subject']))[2]")
	public static WebElement task_subject2;

	@FindBy(xpath = "//*[normalize-space(text())='Date & Time']/following::*[@title='Change Date']")
	public static WebElement Change_Daete;

	@FindBy(xpath = "//*[@title='Choose Time']")
	public static WebElement time;

	@FindBy(xpath = " //div[@class='igx-time-picker__body']//span[text()='10']")
	public static WebElement time_choose;

	@FindBy(xpath = "//button[text()='ok']")
	public static WebElement okay_button;

	// @FindBy(xpath = "//*[text()='Staff']/following::div[@class='employee']")
	@FindBy(xpath = "//*[text()='Staff']/following::div[@class='employee']")
	public static WebElement employee;

	@FindBy(xpath = "//*[text()='Staff']/following::div[@class='employee']//select")
	public static WebElement employee2;

	@FindBy(xpath = "//*[text()='Staff']/following::div[@class='employee']")
	public static WebElement job_task_employee;

	@FindBy(xpath = "//*[@id='ddlelement']")
	public static WebElement priority;

	@FindBy(xpath = "(//*[@id='checkboxes']/div/label[2])[1]")
	public static WebElement priority_choose;

	@FindBy(xpath = " //*[@id='addtaskform']//*[@id='ddlelement1']")
	public static WebElement priority_status;

	@FindBy(xpath = "//*[@class='dropdown-menu ng-star-inserted show']//label[2]")
	public static WebElement priority_chooseStatus;

	@FindBy(xpath = "//div[normalize-space()='Description']/following::textarea[@id='taskdescription']")
	public static WebElement task_Description;

	@FindBy(xpath = "//form[@id='addtaskform']//*[@class='modal-footer']//input[@value='save']")
	public static WebElement task_Save_button;

	@FindBy(xpath = "(//form[@id='addtaskform']//*[@class='modal-footer']//input[@value='save'])[2]")
	public static WebElement task_Save_button3;

	@FindBy(xpath = "//*[@id='inputGlobalPasswordtask']")
	public static WebElement add_job;

	@FindBy(xpath = "//*[@class='jobs']//p[1]")
	public static WebElement add_job_choose;

	@FindBy(xpath = "(//form[@id='addtaskform']//i[@class='fas fa fa-times'])[3]")
	public static WebElement task_close;

	@FindBy(xpath = "//label[normalize-space()='Mark As Completed']/following::input[@value='save']")
	public static WebElement task_Save_button2;

	@FindBy(xpath = "(//*[@id='taskdescription'])[2]")
	public static WebElement task_Description2;

	//

	@FindBy(xpath = "//a[text()='Tasks']")
	public static WebElement task_heading;

	@FindBy(xpath = "(//a[text()='Tasks'])[1]")
	public static WebElement task_heading1;

	@FindBy(xpath = "//*[@id='dropdownview']")
	public static WebElement dropdownview_btn;

	@FindBy(xpath = "//a[normalize-space()='List view']")
	public static WebElement list_view;

	@FindBy(xpath = "//span[text()='My tasks']")
	public static WebElement mytask_view;

	@FindBy(xpath = "//span[text()='Default View']")
	public static WebElement Default_view;

	@FindBy(xpath = "//p[normalize-space()='User based view']")
	public static WebElement user_based_view;

	@FindBy(xpath = "//*[@aria-label='Description Filter Input']")
	public static WebElement description_Filter;

	@FindBy(xpath = "//a[normalize-space()='Status based view']")
	public static WebElement status_based_view;

	@FindBy(xpath = "//div[@class='board_view']//*[@placeholder='Search']")
	public static WebElement global_Search;

	@FindBy(xpath = "//div[text()='Tasks']")
	public static WebElement task_Tab;

	@FindBy(xpath = "(//*[text()='Show more'])[1]")
	public static WebElement Show_Tab;

	@FindBy(xpath = "(//*[@class='fa fa-plus'])[1]")
	public static WebElement task_Plus;

	@FindBy(xpath = "//*[@id='dropdownMenu1']")
	public static WebElement dropdownMenu;

	@FindBy(xpath = "//*[@id='dropdownMenu1']/following::span[normalize-space()='Default View']")
	public static WebElement default_View;

	// ______________

	@FindBy(xpath = "//*[@class='btn dotbtn dropdown-toggle']")
	public static WebElement three_dot;

	@FindBy(xpath = "//*[@x-placement='bottom-end']//button[text()='Delete']")
	public static WebElement delect_option;

	@FindBy(xpath = "//*[text()='Are you sure want to remove the tasks?']")
	public static WebElement delect_option_popup;

	@FindBy(xpath = "//button[text()='Archive']")
	public static WebElement Archive_Button;

	@FindBy(xpath = "//*[contains(text(),'Archived task ca')]")
	public static WebElement archived_popup;

	@FindBy(xpath = "//*[text()='Yes, Proceed']")
	public static WebElement archived_popup_Yes;

	@FindBy(xpath = "//*[text()='Only this task']")
	public static WebElement repeat_Yes_popup;

	@FindBy(xpath = "//*[@class='fa fa-chevron-left']")
	public static WebElement archived_Arrow;

	@FindBy(xpath = "//div[@class='board_header']//h6")
	public static WebElement board_header;

	@FindBy(xpath = "//*[contains(text(),'Are you sure want to remove the tasks?')]//following::button[1]")
	public static WebElement delect_option_popup_okay_btn;

	@FindBy(xpath = "(//label[normalize-space()='Mark As Completed']/following::div//input)[1]")
	public static WebElement s_button;

	@FindBy(xpath = "//p[text()='add task']")
	public static WebElement add_Task_button;

	@FindBy(xpath = "//*[@id='privatee']")
	public static WebElement privatee_checkbox;

	@FindBy(xpath = "//*[text()='Follow Up']")
	public static WebElement follow_up_popup;

	@FindBy(xpath = "//input[@type='text' and @placeholder='Search' and contains(@class,'input_box')]")
	public static WebElement statusbase_golable_search;

	@FindBy(xpath = "//input[@id='mark' and @name='taskstatus']")
	public static WebElement Markas_unchecked;

	@FindBy(xpath = "(//*[@class='slider round'])[2]")
	public static WebElement repeat_Task;

	@FindBy(xpath = "(//input[@label='repeat-element'])[2]")
	public static WebElement repeat_locator;

	@FindBy(xpath = "//*[text()='Daily']")
	public static WebElement Daily_select;

	@FindBy(xpath = "(//*[@title='End'])[2]")
	public static WebElement end;

	@FindBy(xpath = "//li[text()='Until']")
	public static WebElement end_until;

	@FindBy(xpath = "(//div[@class='modal-body']//*[@title='Until']/following-sibling::*[@aria-label='select'])[2]")
	public static WebElement Add_datepicker;

	// (//*[@class="e-until-date e-control e-datepicker e-lib e-input
	// e-keyboard"])[2]

	@FindBy(xpath = "(//*[@aria-haspopup='dialog'])[3]")
	public static WebElement get_startdated;

	@FindBy(xpath = "(//*[@title='Choose Time'])[2]")
	public static WebElement time2;

	@FindBy(xpath = " (//div[@class='igx-time-picker__body']//span[text()='10'])[2]")
	public static WebElement time_choose2;

	@FindBy(xpath = "(//button[text()='ok'])[2]")
	public static WebElement okay_button2;

	@FindBy(xpath = "(//*[text()='Staff']/following::div[@class='employee'])[2]")
	public static WebElement Staff2;

	@FindBy(xpath = "(//*[@id='ddlelement'])[2]")
	public static WebElement priority2;

	@FindBy(xpath = " (//*[@id='addtaskform']//*[@id='ddlelement1'])[2]")
	public static WebElement priority_status2;

	@FindBy(xpath = "((//div[.//label[text()='Priority']]//*[@id='checkboxes'])[3]//div/label)[2]")
	public static WebElement priority_choose2;

	@FindBy(xpath = "//*[contains(@class, 'form-control') and contains(@class, 'input_box')]")
	public static WebElement search_bar;

	// Task Bulk Update

	@FindBy(xpath = "(//*[@class='cdk-drag board_card ng-star-inserted']//*[@type='checkbox'])[1]")
	public static WebElement select_checkbox1;

	@FindBy(xpath = "(//*[@class='cdk-drag board_card ng-star-inserted'])[1]")
	public static WebElement get_Task1;

	@FindBy(xpath = "(//*[@class='cdk-drag board_card ng-star-inserted'])[2]")
	public static WebElement get_Task2;

	@FindBy(xpath = "(//*[@class='cdk-drag board_card ng-star-inserted']//*[@type='checkbox'])[2]")
	public static WebElement select_checkbox2;

	@FindBy(xpath = "(//*[@class='cdk-drag board_card ng-star-inserted']//*[@class='status_success ng-star-inserted'])[1]")
	public static WebElement select_Task_status1;

	@FindBy(xpath = "(//*[@class='cdk-drag board_card ng-star-inserted']//*[@class='status_success ng-star-inserted'])[2]")
	public static WebElement select_Task_status2;

	@FindBy(xpath = "//*[text()='Bulk update']")
	public static WebElement bulk_update_Btn;

	@FindBy(xpath = "(//div[@class='modal-header']//*[@id='updateFieldPopupLabel'])[2]")
	public static WebElement updateFieldPopup;

	@FindBy(xpath = "//*[@name='searchformula']")
	public static WebElement searchformula_filed;

	@FindBy(xpath = "//select[@formcontrolname='updateValue']")
	public static WebElement to_select_value;

	@FindBy(xpath = "//*[text()='Update']")
	public static WebElement update_btn;
	
	
	@FindBy(xpath = "//*[@class='igx-date-picker__input-date igx-input-group__input ng-star-inserted']")
	public static WebElement date_picker__input;
	
	
	

}
