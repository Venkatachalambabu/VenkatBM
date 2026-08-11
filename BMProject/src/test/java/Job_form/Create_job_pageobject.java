package Job_form;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Create_job_pageobject {

		@FindBy(xpath = "//*[@id='Dynamicform']/div[1]/div[1]/mat-form-field/div/div[1]/div/mat-select/div/div[1]")
		public static WebElement salutation;

		@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[3]")
		public static WebElement selectsalutation;
//		@FindBy(xpath = "(//*[@id='Dynamicform']/select)[2]")
//		public static WebElement country;
//		
		
		
		@FindBy(xpath = "(//*[@class='new_jobform']//input)[1]")
		public static WebElement heading;
		
		
		@FindBy(xpath = "(//*[@id='Dynamicform']/select)[1]")
		public static WebElement conacttype;
		
		
		@FindBy(xpath = "//*[@id='organisation_name']")
		public static WebElement organisation;
		
		@FindBy(xpath = "//*[@id='created_by']")
		public static WebElement createdby;
		
		@FindBy(xpath = "(//*[@id='Dynamicform']//input)[1]")
		public static WebElement companyname;
		

		@FindBy(xpath = "//*[@id='First Name']")
		public static WebElement firstname;
		
		@FindBy(xpath = "//*[@id='account_manager']")
		public static WebElement account_Manager;
		
//		@FindBy(xpath = "(//*[@id='Dynamicform']/input)[7]")
//		public static WebElement website;
//		

		@FindBy(xpath = "//*[@placeholder='Number']")
		public static WebElement number_job;
		
		
		
		
		
				@FindBy(xpath = "(//button[text()='Save & Assign'])[2]")
				public static WebElement Save_Assign;
				
				
		@FindBy(xpath = "//*[@id='Last Name']")
		public static WebElement lastname;
		

		@FindBy(xpath = "//*[@id='Dynamicform']//*[@placeholder='Phone']")
		public static WebElement phone;
		

		@FindBy(xpath = "//*[@id='Dynamicform']//*[@placeholder='Mobile']")
		public static WebElement mobile;
		

		@FindBy(xpath = "//*[@id='Dynamicform']//*[@placeholder='Email']")
		public static WebElement email;
		
		@FindBy(xpath = "//*[@id='Dynamicform']//*[@placeholder='Town / City']")
		public static WebElement city;
		
		@FindBy(xpath = "//*[@id='job_zipcodepostcode']")
		public static WebElement zipcode;
		
		@FindBy(xpath = "//*[@id='Dynamicform']/span/i")
		public static WebElement zipcodesearch;

		@FindBy(xpath = "(//*[@id='Dynamicform']//input[@type='checkbox'])[1]")
		public static WebElement checkbox5;
		
		@FindBy(xpath = "(//*[@id='Dynamicform']//input[@type='checkbox'])[2]")
		public static WebElement checkbox4;
		
		@FindBy(xpath = "(//*[@id='Dynamicform']//textarea)[1]")
		public static WebElement address1;
		
		@FindBy(xpath = "(//*[@id='Dynamicform']//textarea)[2]")
		public static WebElement address2;
		
//		@FindBy(xpath = "//*[@id='cont_contact']/div/div[2]/div[2]/div[3]/div[3]/div[1]/div[1]/div")
//		public static WebElement radiobutton2;

		
		@FindBy(xpath = "//div[text()='Customer Ref']//following::input[1]")
		public static WebElement customerref;
		
		
		
		
		@FindBy(xpath = "//div[text()='Status Notes']//following::input[1]")
		public static WebElement statusnotes;
		
		@FindBy(xpath = "//div[text()='Additional Ref']//following::input[1]")
		public static WebElement additionalref;
		
//		@FindBy(xpath = "(//*[@id='commonappointmentDynamicform']/input)[14]")
//		public static WebElement checkbox2;
//		
//		@FindBy(xpath = "(//*[@id='commonappointmentDynamicform']/input)[15	]")
//		public static WebElement singleline;
		
		
		
		@FindBy(xpath = "//*[@placeholder='Multiple Line']")
		public static WebElement multiline;
		
		@FindBy(xpath = "//*[@placeholder='Multiple Line']")
		public static WebElement singleline;
		
		@FindBy(xpath = "(//*[@id='yes'])[2]")
		public static WebElement radiobtn2yes;
		
		@FindBy(xpath = "(//*[@id='no'])[1]")
		public static WebElement radiobtn2no;
		
		
		@FindBy(xpath = "(//*[@id='ok'])[1]")
		public static WebElement radiobtn3ok;
		
		@FindBy(xpath = "(//*[@id='cancel'])[1]")
		public static WebElement radiobtn2cancel;
		
		@FindBy(xpath = "(//*[text()='State / County'])[1]/following::mat-select[1]/div/div[1]")
		public static WebElement selectstate;
		
		@FindBy(xpath = "//*[@id='Dynamicform']/div/input")
		public static WebElement state;
		
		@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[42]")
		public static WebElement stateselect;
		
		
		@FindBy(xpath = "(//*[@id='Dynamicform']//mat-form-field/div/div[1]/div/mat-select/div/div[1])[3]")
		public static WebElement source; 
		
		@FindBy(xpath = "//*[@class='cdk-overlay-container']/div/div/div/div/div/mat-option[3]")
		public static WebElement selectsource;
		
		@FindBy(xpath = "//*[@id='15']")
		public static WebElement field;
		
		
	}


