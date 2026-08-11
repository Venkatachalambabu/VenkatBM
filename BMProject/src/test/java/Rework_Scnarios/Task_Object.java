package Rework_Scnarios;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Task_Object {

	@FindBy(xpath = "//*[text()='Tasks']")
	public static WebElement tasks_dashbord;

	@FindBy(xpath = "//*[text()='+ Task']")
	public static WebElement tasks_button;

	@FindBy(xpath = "//input[@id='privatee']")
	public static WebElement privatee_radio_button;
	
	@FindBy(xpath = "(//input[@id='privatee'])[2]")
	public static WebElement privatee_radio_buttonn;

	@FindBy(xpath = "//input[@id='tasksubject']")
	public static WebElement tasksubject;
	
	@FindBy(xpath = "(//input[@id='tasksubject'])[2]")
	public static WebElement tasksubjectt;
	
	@FindBy(xpath = "(//label[text()='Date & Time'])[2]")
	public static WebElement description_content;
	
	@FindBy(xpath = "(//input[@aria-haspopup='dialog'])[1]")
	public static WebElement date;
	
	@FindBy(xpath = "((//input[@class='igx-date-picker__input-date igx-input-group__input ng-star-inserted']))[10]")
	public static WebElement date_Private;
	
	@FindBy(xpath = "(//input[@placeholder='Add Time'])[2]")
	public static WebElement time;
	
	@FindBy(xpath = "(//input[@aria-haspopup='dialog'])[2]")
	public static WebElement timeee;
	
	@FindBy(xpath = "((//input[@aria-haspopup='dialog']))[12]")
	public static WebElement timee;
			
	@FindBy(xpath = "(//span[@aria-label='hour'])[7]")
	public static WebElement time_add;
	
	@FindBy(xpath = "(//*[@name='timepicker']//igx-prefix[@class='g-star-inserted'])[2]")
	public static WebElement time_addd;
	
	@FindBy(xpath = "(//span[@aria-label='hour' and text()='03'])[2]")
	public static WebElement time_hours;
			
	@FindBy(xpath = "//textarea[@id='taskdescription']")
	public static WebElement taskdescription;
	
	@FindBy(xpath = "(//textarea[@id='taskdescription'])[2]")
	public static WebElement taskdescriptionn;
	
	@FindBy(xpath = "//div[@class='employee']")
	public static WebElement staf_select;
	
	@FindBy(xpath = "(//div[@class='employee'])[2]")
	public static WebElement staf_selectt;

	
	@FindBy(xpath = "//*[@name='createdBy']")
	public static WebElement createdBy;
	
	@FindBy(xpath = "//*[@value='save']")
	public static WebElement save_button;
	
	@FindBy(xpath = "(//*[@value='save' and @class='save greenbtn Newsavebtn Newsavebtn_Onchange'])[2]")
	public static WebElement save_buttonn;
	
	@FindBy(xpath = "(//*[@value='save' and @class='save greenbtn Newsavebtn Newsavebtn_Onchange'])")
	public static WebElement save_buttonnn;
	
	@FindBy(xpath = "//*[text()='Add Task']")
	public static WebElement add_Task_heading;
	
	@FindBy(xpath = "(//*[text()='Add Task'])[2]")
	public static WebElement add_Task_headingg;
	
	@FindBy(xpath = "//a[@class='mat-menu-trigger']")
	public static WebElement plusicon;

	@FindBy(xpath = "//input[@class='ag-input-field-input ag-text-field-input' and @aria-label='Description Filter Input']")
	public static WebElement description_search;
	
	@FindBy(xpath = "//input[@class='ag-input-field-input ag-text-field-input' and @aria-label='Staff Filter Input']")
	public static WebElement staf_search;
	
	@FindBy(xpath = "((//*[@col-id='Description' and @role='gridcell'])[1]//span)[1]")
	public static WebElement select_your_task;
	
	@FindBy(xpath = "//div[text()='Tasks']")
	public static WebElement tasks_Tab;
	
	@FindBy(xpath = "//button[text()=' Task']")
	public static WebElement task_pluse_btn;
	
	@FindBy(xpath="//input[@id='inputGlobalPasswordtask']")
  	public static WebElement searchbox;
	
	@FindBy(xpath="(//p[contains(text(), 'FirstnameTest')])[1]")
  	public static WebElement Addjob_inTask_page;
	
	@FindBy(xpath="((//p[contains(text(), 'FirstnameTest')]))[2]")
  	public static WebElement Addjob_inTask_pagee;

	
	@FindBy(xpath="(//span[@data-dismiss='modal']//i[@class='fas fa fa-times'])[7]")
  	public static WebElement close_btns;
	
	@FindBy(xpath="//div[@class='show-more ng-star-inserted']//button[text()='Show More']")
  	public static WebElement show_more_btn;
	
	@FindBy(xpath="(//span[@data-dismiss='modal']//i[@aria-hidden='true' and @class='fas fa fa-times'])[27]")
  	public static WebElement show_more_popup_close;
	
	@FindBy(xpath = "((//div[@class='igx-time-picker__body'])[3]//*[text()='03'])[1]")
	public static WebElement time_mm;
	
	
	
	
}
