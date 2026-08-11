package Task_module;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Add_task_pageobject {
	
	
	@FindBy(xpath = "//*[@id='tasksubject']")
	public static WebElement subject;
	
	@FindBy(xpath = "//*[@id='task_datepicker']/div/div/igx-date-picker/igx-input-group/div[1]/div/input")
	public static WebElement Date;
	
	@FindBy(xpath = "//*[@id='task_datepicker']//*[@title='Change Date']")
	public static WebElement Date_icon;
	
	@FindBy(xpath = "//*[@id='task_datepicker']/div/div/igx-time-picker/igx-input-group/div[1]/div/input")
	public static WebElement Time;
	
	@FindBy(xpath = "//*[@id='task_datepicker']/div/div/igx-time-picker/igx-input-group/div[1]/igx-prefix")
	public static WebElement time_icon;
	
	@FindBy(xpath = "//*[@id='addtaskform']/div[2]/div/div/div/div/div[2]/div[2]/div[2]/div/div[2]/div[2]/div/div[1]")
	public static WebElement Priority;
	
	@FindBy(xpath = "//*[@id='ddlelement']")
	public static WebElement Priorityvalue;
	
	@FindBy(xpath = "(//*[@id='checkboxes']/div/label[2])[1]")
	public static WebElement select_priority;
	
	@FindBy(xpath = "//*[@id='ddlelement1']")
	public static WebElement status_value;
	
	@FindBy(xpath = "//*[@id='addtaskform']/div[2]/div/div/div/div/div[2]/div[2]/div[3]/div/div[2]/div[2]/div/div[1]/div")
	public static WebElement status;
	
	@FindBy(xpath = "(//*[@id='checkboxes']/div/label[2])[2]")
	public static WebElement select_status;
	
	@FindBy(xpath = "//*[@id='addtaskform']/div[2]/div/div/div/div/div[2]/div[2]/div[4]/div/div[2]/div[2]/input")
	public static WebElement created_by;
	
	@FindBy(xpath = "//label[text()='Staff']//following::mat-select/div/div[1]")
	public static WebElement staff;
	
	@FindBy(xpath = "//label[text()='Staff']//following::mat-select/div/div[2]/div")
	public static WebElement staffarrow;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-container']/div[2]/div/div/div/mat-option[2]")
	public static WebElement select_staff;
	
	@FindBy(xpath = "//label[text()='Staff']//following::mat-select/div/div[1]/span/span")
	public static WebElement selectedstaff;
	
	@FindBy(xpath = "//*[@id='taskdescription']")
	public static WebElement description;
	
	@FindBy(xpath = "(//*[@id='addtaskform']/div[3]/div/input)[2]")
	public static WebElement save;
	
	

	
	
	
	
	
}
