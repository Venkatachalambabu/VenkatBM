package Steps_Execution;

import java.awt.AWTException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Add_Product_tax.Add_product_tax_and_edit;
import Add_Shutter_product.New_Shutter_formsetup;
import Add_customer_scenario.Add_New_Account;
import Add_customer_scenario.Add_customer_info;
import Add_customer_scenario.Customer_info_comparison;
import Add_invoice.Add_full_invoice_test;
import Add_invoice.Zero_invoice;
import Add_product.Add_Fabric;

import Add_product.Add_Option_Multi;
import Add_product.Add_Option_Single;
import Add_product.Location_list_add;
import Add_product.New_Blindfabric_formsetup;
import Add_product.New_product_add_general_info;
import Add_product.Operation_workroom;
import Add_product.Price_tabel;
import Add_product_blind_slat.Add_product_pageobject;
import Add_product_blind_slat.New_Slat_formsetup;
import All_Jobs_Module.AllJobs;
import All_Jobs_Module.AllJobsViews;
import All_Jobs_Module.AllJobs_BulkUpdate;
import All_Jobs_Module.AllJobs_Filters;
import All_Jobs_Module.AllJobs_Reports;
import All_Jobs_Module.AllJobsViews;
import Appointment.Add_new_appointment_from_job;
import Appointment_Module.New_Appointment_Page;
import Appointment_Module.RetryAnalyzer;
import Appointment_Module.TestListener;
import Calendar_Module.Calendar_Appointment_Settings;
import Calendar_Module.Calendar_Methods;
import DashBoard_Module.Dashboard;
import DashBoard_Module.Sales_Dashboard;
import Initilaizer.ConfigReader;
import Initilaizer.DBConnectionManager;
import Initilaizer.ExecutionResultStore;
import Initilaizer.TokenManager;
import Initilaizer.ZohoUploader;
import Initilaizer.login_pageobject;
import Initilaizer.login_the_page;
import Job_form.Add_Job;
import Job_form.Job_form_price_calculation;
import Job_form.Job_module;

import Job_form.Ordering_page;
import Job_form.Ordering_page2_new;
import Job_form.Pricing_account_discount;
import OnlineOrderingPortal.Online_Ordering_Page;
import OnlineOrderingPortal.Online_Ordering_Settings;
import OnlineOrderingPortal.ThreeDotFunctionality;
import OnlineOrderingPortal.TradeUserValidation;
import OnlineOrderingPortal.TradeUser_ReportGeneration;
import OnlineOrderingPortal.AddProductOnline;
import OnlineOrderingPortal.Dashboard_AllJobs;
import OnlineOrderingPortal.Delete_Functionality;
import OnlineOrderingPortal.Online_Order;
import Properties_main.Blind_fabric_random;
import Properties_main.Contact_random;
import Properties_main.Productname_random;

import Rework_Scnarios.Rework;

import Setting_Modules.Customized_Modules;
import Setting_Modules.OrderFromMethods;
import Setting_Modules.Tax_creation;
import Task_module.Add_task;
import io.github.bonigarcia.wdm.WebDriverManager;
import Properties_main.TradePortal;

public class Executions extends TestListener {

	private boolean allTestsPassed = true;

	@Override
	public void onTestFailure(ITestResult result) {
		allTestsPassed = false;
		super.onTestFailure(result);
	}

	@BeforeTest

	public void open_the_browser(ITestContext context) throws IOException {
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		option.addArguments("--remote-allow-origins=*");
		// option.addArguments("--window-size=1920,1080");
		option.addArguments("--start-maximized");
		// option.addArguments("--headless=new"); // for Chrome 109+
		option.addArguments("--window-size=1920,1080");
//		option.addArguments("--force-device-scale-factor=0.9");
		option.addArguments("--disable-gpu");
		option.addArguments("--no-sandbox");
		option.addArguments("--disable-dev-shm-usage");
		// option.addArguments("--headless");
		// Chrome preferences to block Save Password, Autofill, Save Card popups
		HashMap<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("profile.default_content_setting_values.notifications", 2); // Block notifications
		chromePrefs.put("credentials_enable_service", false); // Disable password saving
		chromePrefs.put("profile.password_manager_enabled", false); // Disable password manager
		chromePrefs.put("profile.default_content_setting_values.autofill", 2); // Disable autofill
		chromePrefs.put("autofill.profile_enabled", false); // Disable autofill profiles
		chromePrefs.put("autofill.credit_card_enabled", false); // Disable credit card save prompts
		option.setExperimentalOption("prefs", chromePrefs);

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(option);

		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofMinutes(1));

		ConfigReader.loadConfig();

		String env = ConfigReader.get("environment").toUpperCase();
		String url = ConfigReader.get(env + "_URL");
		String companyname = ConfigReader.get(env + "_COMPANY");
		String username = ConfigReader.get(env + "_USERNAME");
		String productname = ConfigReader.get(env + "_PRODUCTNAME");
		String password = ConfigReader.get(env + "_PASSWORD");

		System.out.println("Running on Environment: " + env);
		System.out.println("Opening URL: " + url);

		driver.get(url);

		context.setAttribute("companyname", companyname);
		context.setAttribute("username", username);
		context.setAttribute("productname", productname);
		context.setAttribute("password", password);

		String suite = context.getSuite().getName(); // e.g., ContactsSuite
		String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM-dd"));

		String reportPath = suite + "/ExtentReport-" + ts + ".html";

		ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
		spark.config().setDocumentTitle("Automation Report");
		spark.config().setReportName(suite + " Results");
		spark.config().setTheme(Theme.DARK);
		spark.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss a");

		extents = new ExtentReports();
		extents.attachReporter(spark);

		extents.setSystemInfo("Environment", "QA");
		extents.setSystemInfo("Tester", "Santhosh");
		// optional meta info
		extents.setSystemInfo("OS", System.getProperty("os.name"));
		extents.setSystemInfo("OS Version", System.getProperty("os.version"));
		extents.setSystemInfo("Java Version", System.getProperty("java.version"));

		extents.setSystemInfo("Environment", "QA");
		extents.setSystemInfo("Tester", "Santhosh");
		// optional meta info
		extents.setSystemInfo("OS", System.getProperty("os.name"));
		extents.setSystemInfo("OS Version", System.getProperty("os.version"));
		extents.setSystemInfo("Java Version", System.getProperty("java.version"));
		extents.setSystemInfo("User", System.getProperty("user.name"));
	}

	@Test(priority = 1)
	public void the_login_credentials(ITestContext context) throws Exception {
		login_the_page.login_the_application(context);
		// login_the_page.check_the_DB_name(context);
//		 login_the_page.switchto();

	}

	@Test(priority = 2) // , retryAnalyzer = RetryAnalyzer.class

	public static void Add_Customer_info(ITestContext context) throws Exception {
		Contact_random.Contact_random_modify();
		login_the_page.Conatcts_layout_details(context);
		Add_New_Account.Open_Account_page();
		Add_New_Account.Add_new_account(context);
		Thread.sleep(2000);
		Add_New_Account.Click_view_account_button();
		Add_customer_info.Check_new_contacttype();
		Thread.sleep(2000);
		Add_customer_info.Add_New_Customer_info(context);
		Thread.sleep(2000);
		Customer_info_comparison.get_the_customer_info();
		Customer_info_comparison.Edit_contact_from_threedot();
		Add_New_Account.Edit_Account(context);
		Add_customer_info.Add_New_Customer_info_without_account();
		Add_customer_info.Global_delete_contact();
	}

	// @Test(priority = 3, retryAnalyzer = RetryAnalyzer.class)
	// public static void Add_job_from_Contact() throws Exception {
	//
	//
	//
	// Add_Job.open_the_Creat_job_page_from_contact_module();
	//
	// }

	@Test(priority = 3)

	public static void Online_Order_info(ITestContext context) throws Exception {

		login_the_page.Conatcts_layout_details(context);
		Online_Order.clickSettings();
		Online_Order.clickTradeUserSetup();

		boolean userExists = Online_Order.searchAndAddTradeUser();

		if (userExists) {

		//    Online_Ordering_Settings.runAllSettings();
			Online_Order.checkEnvAndLogout();
			Online_Order.verifyAndLoginTradeUser();
		} else {
			Online_Order.createNewTradeUser();
			Online_Order.selectAndAddCompany(context);
			Online_Order.addUserAndLoginDetails(context);
			Online_Order.checkEnvAndLogout();
			Online_Order.loginTradeUserPortal();
		}

		Online_Order.jobCreationTradeUserPortal();
//		Online_Order.addingEndCustomerAddress();
		
//		Online_Order.addNewAlternateAddress();
		
    	AddProductOnline.runAllActivities(context);
    	TradeUserValidation.paymentValidations(context);
//		TradeUser_ReportGeneration.reportGeneration();
		ThreeDotFunctionality.copypaste();
		ThreeDotFunctionality.checkEnvLogoutTradePortal(context);
		Dashboard_AllJobs.dashboardActivities(context);
		Delete_Functionality.deletefunc(context);

	}

	@Test(priority = 4) // ,retryAnalyzer = RetryAnalyzer.class
	public static void Add_new_product(ITestContext context) throws Exception {
		Thread.sleep(3000);
		Blind_fabric_random.Blindfabric_random_modify();
		New_product_add_general_info.open_setting();
		New_product_add_general_info.Create_new_BLind_fabric_product();
		New_Blindfabric_formsetup.numericXfield();
		New_Blindfabric_formsetup.numericYfield();
		New_Blindfabric_formsetup.Blind_fabric_material();
		New_Blindfabric_formsetup.multi_list_field();
		New_Blindfabric_formsetup.single_list_field();
//		New_Blindfabric_formsetup.text_field();
//		New_Blindfabric_formsetup.numeric();
//		New_Blindfabric_formsetup.locationlist();
//		Thread.sleep(2000);

//		Add_Option_Multi.add_new_option();
//		Add_Option_Multi.link_the_option();
//		Add_Option_Multi.save_the_options();
//		Add_Option_Multi.subfield();
//		Add_Option_Multi.threedotoptions();
		Add_Option_Single.add_new_option();
		Add_Option_Single.link_the_option();
		Add_Option_Single.save_the_options();
		Add_Option_Single.subfield();
		Add_Option_Single.threedotoptions();
		Add_Option_Single.addnewpricingtype();
		Add_Option_Single.addPriceBasedOnQuantity();

		
//		// Add_Option_Multi.Subfield_listadd();
		

//		Add_Fabric.Add_new_fabric_from_materials();
//		Add_Fabric.verify_and_link_the_fabric();
//		Add_Fabric.add_new_fabric();
//		Location_list_add.add_location_list();
//		Operation_workroom.Add_new_process();
//		New_product_add_general_info.Save_the_productname_for_Job(context);
//	    Price_tabel.Create_new_price_table();
//		Price_tabel.recipeSetup();
//		Price_tabel.clickUnitType();
		
	}

	@Test(priority = 5, retryAnalyzer = RetryAnalyzer.class) // ,retryAnalyzer = RetryAnalyzer.class

	public static void Add_new_slat_product(ITestContext context) throws InterruptedException, IOException {
		Thread.sleep(5000);
		Add_product_blind_slat.New_product_add_general_info.open_setting();
		Add_product_blind_slat.New_product_add_general_info.Create_new_slat_product();
		New_Slat_formsetup.numericXfield();
		New_Slat_formsetup.numericYfield();
		New_Slat_formsetup.price_group();
		New_Slat_formsetup.Blind_slat_material();
		New_Slat_formsetup.multi_list_field();
		New_Slat_formsetup.single_list_field();
		New_Slat_formsetup.text_field();
		New_Slat_formsetup.locationlist();
		New_Slat_formsetup.numeric();
		Thread.sleep(2000);
		Add_product_blind_slat.Add_Option_Single.add_new_option();
		Add_product_blind_slat.Add_Option_Single.link_the_option();
		Add_product_blind_slat.Add_Option_Single.save_the_options();
		Add_product_blind_slat.Add_Option_Single.subfield();
		Add_product_blind_slat.Add_Option_Single.threedotoptions();
		Add_product_blind_slat.Add_Option_Multi.add_new_option();
		Add_product_blind_slat.Add_Option_Multi.link_the_option();
		Add_product_blind_slat.Add_Option_Multi.save_the_options();
		Add_product_blind_slat.Add_Option_Multi.subfield();
		Add_product_blind_slat.Add_Option_Multi.threedotoptions();
		//// Add_product_blind_slat.Add_Option_Multi.Subfield_listadd();
		Add_product_blind_slat.Add_Fabric.verify_and_link_the_fabric();
		// Add_product_blind_slat.Add_Fabric.Add_new_fabric_from_materials();
		Add_product_blind_slat.Location_list_add.add_location_list();
		Add_product_blind_slat.Operation_workroom.Add_new_process();
		//// Add_product_blind_slat.Price_tabel.Create_new_price_table();

	}

	@Test(priority = 6, retryAnalyzer = RetryAnalyzer.class)

	public static void Add_new_shutter_product(ITestContext context) throws InterruptedException, IOException {

		Thread.sleep(5000);
		Productname_random.randomizeShutterName();
		Add_Shutter_product.New_product_add_general_info.open_setting();
		Add_Shutter_product.New_product_add_general_info.Create_new_shutter_product();
		Add_Shutter_product.New_Shutter_formsetup.numericXfield();
		Add_Shutter_product.New_Shutter_formsetup.numericYfield();
		Add_Shutter_product.New_Shutter_formsetup.shutter_material();
		Add_Shutter_product.New_Shutter_formsetup.multi_list_field();
		Add_Shutter_product.New_Shutter_formsetup.single_list_field();
		Add_Shutter_product.New_Shutter_formsetup.text_field();
		Add_Shutter_product.New_Shutter_formsetup.locationlist();
		Add_Shutter_product.New_Shutter_formsetup.numeric();
		Add_Shutter_product.Add_Option_Multi.add_new_option();
		Add_Shutter_product.Add_Option_Multi.link_the_option();
		Add_Shutter_product.Add_Option_Multi.save_the_options();
		Add_Shutter_product.Add_Option_Multi.subfield();
		Add_Shutter_product.Add_Option_Multi.threedotoptions();
		Add_Shutter_product.Add_Option_Single.add_new_option();
		Add_Shutter_product.Add_Option_Single.link_the_option();
		Add_Shutter_product.Add_Option_Single.save_the_options();
		Add_Shutter_product.Add_Option_Single.subfield();
		Add_Shutter_product.Add_Option_Single.threedotoptions();
		// Add_Shutter_product.Add_Option_Multi.Subfield_listadd(); //need to work
		Add_Shutter_product.Add_Fabric.add_new_fabric();
		Add_Shutter_product.Add_Fabric.Add_new_fabric_from_materials();
		Add_Shutter_product.Add_Fabric.verify_and_link_the_fabric();
		Add_Shutter_product.Location_list_add.add_location_list();
		Add_Shutter_product.Operation_workroom.Add_new_process();
	}

	@Test(priority = 7) // , retryAnalyzer = RetryAnalyzer.class
	public static void Job_Page(ITestContext context) throws Exception {
		login_the_page.Job_layout_details(context);
		login_the_page.Job_form(context);
		Add_Job.verifiled__Existing_contacts(context);
		Add_Job.All_Job_Page_Verification();

		Add_Job.New_Job_Added(context,"src//main//resources//Add_conatct2.properties");

		Add_Job.multi_contact(context);

	}

	@Test(priority = 8, retryAnalyzer = RetryAnalyzer.class)
	public static void Add_the_order_item(ITestContext context) throws Exception {
		Thread.sleep(6000);
		login_the_page.fetch_product_details(context);
		Ordering_page2_new.Blind_fabric(context);
		Ordering_page2_new.captureModalFieldsToProperties("src\\main\\resources\\Captured_CreateJob_Fields.properties");
		Ordering_page2_new.saveproductdetails();
		Ordering_page2_new.saveAndNextThenFillNewOrderItem(context);
		Ordering_page2_new.delete_order_item();
		Ordering_page2_new.change_duedate(); 
		Ordering_page2_new.Pricetable_price_check(context);
		Ordering_page2_new.Order_item_override_Functions();
		Job_module.description_column();
		Ordering_page2_new.copyOrderItem();
		Ordering_page2_new.threedotcopypaste();
		Ordering_page2_new.verifyExpandedProductDetailsFromProps();
		Ordering_page2_new.draganddrop();
		Pricing_account_discount.add_discount_for_pricinggroup();
		Zero_invoice.zero_invoice_creation();
	}
	
	
	
	
	@Test(priority = 8)
	public void runAllProducts(ITestContext context) throws Exception {
	   
	    login_the_page.Job_layout_details(context);
		login_the_page.Job_form(context);
//		Add_Job.New_Job_Added(context);
		 Ordering_page.runAllProducts(context);
	    
	}
	
	@Test(priority = 8)
	public static void Multi_quotation(ITestContext context) throws Exception {
		Job_module.Multi_quotation();
	}

	
	
	@Test(priority = 9)
	public static void Job_form_Price_calculation(ITestContext context) throws Exception {
		Job_form_price_calculation.checkpriceindetails();
		Job_module.verify_orderandjob_status_list(context);
		Job_module.job_status_orderstage();
		Job_module.job_date_validation();
		Job_module.Add_new_task();

	}

	@Test(priority = 10)
	public static void All_activites(ITestContext context) throws Exception {
		Job_module.All_activites(context);

	}

	@Test(priority = 11, retryAnalyzer = RetryAnalyzer.class)
	public static void Add_job_from_Contact() throws Exception {
		Add_Job.open_the_Creat_job_page_from_contact_module();

	}

	@Test(priority = 11)
	public static void Add_invoice() throws InterruptedException, IOException {

		Thread.sleep(4000);

		Add_full_invoice_test.create_full_invoice();
		Add_full_invoice_test.splitInvoiceCreation();
		;
	}

	@Test(priority = 12, retryAnalyzer = RetryAnalyzer.class)
	public static void View_dates_and_notes(ITestContext context) throws Exception {
		Job_module.Add_new_notes(context);
	}

	@Test(priority = 13)
	public static void Re_Work_integration() throws InterruptedException, AWTException, IOException {
		Thread.sleep(3000);
		Rework.rework_status();
	}
	
	@Test(priority = 14)
	public static void Sent_Quotation_Invoice() throws InterruptedException, Throwable, IOException {
		Thread.sleep(12000);
		OrderFromMethods.Send_Quotation();
		Thread.sleep(9000);
		OrderFromMethods.Send_invoice();
		Thread.sleep(9000);
		OrderFromMethods.Send_Order_Confirmation();
	}

	@Test(priority = 14)
	public static void Appoinment_Runner(ITestContext context) throws Throwable {
		Thread.sleep(3000);
		 New_Appointment_Page.getvalue_from_dataabse(context);
	     New_Appointment_Page.calendar();
		 New_Appointment_Page.dashboard_Plusicon();
		 New_Appointment_Page.New_Appointment_Form();
		 New_Appointment_Page.SelectAppointment();
		 New_Appointment_Page.pickWorkingDate();
		 New_Appointment_Page.Alert_Popup();
 // 	New_Appointment_Page.calendar();
		 Calendar_Methods.Date_calender();
		 New_Appointment_Page.Calendar_Appointment_Verification_Globle_Search();
	     New_Appointment_Page.Contact_Sequence_Verification();
    	 New_Appointment_Page.job_Sequence_Verification();
         New_Appointment_Page.Account_Sequence_Verification();
	 	 Calendar_Methods.account_Manager();
		 New_Appointment_Page.calendar();
		 New_Appointment_Page.Appointment_Verified_Calendar_Page();
		 Calendar_Appointment_Settings.Calendar_setting_visible_info();
		 Calendar_Methods.Date_calender_Next();
		 New_Appointment_Page.Appointment_Edit_Update();
      	 Calendar_Methods.Contacts_Add_Event_Appointment();
		// New_Appointment_Page.Appointment_Delet();
		// driver.navigate().to("https://blindmatrix.in/finaltesting/job/edit/14348?pivotId=14359");
		// Calendar_Methods.add_Appointment_Show_products_Section(); //Completed
	}

	
	@Test(priority = 15)
	public static void Calender_Setting_integration(ITestContext context) throws Throwable {
		Thread.sleep(3000);
		New_Appointment_Page.calendar();
		Calendar_Appointment_Settings.Calendar_views();
		New_Appointment_Page.Calendar_Appointment_dragAndDrop();
		Calendar_Appointment_Settings.Appointment_Multiselect_User_Setting_and_Verification();
		Calendar_Appointment_Settings.First_day_of_week_Setting();
		Calendar_Appointment_Settings.default_calendar_view();
		Calendar_Appointment_Settings.Work_weeksetting();
		Calendar_Appointment_Settings.Calendar_slot_display_Setting();
		Calendar_Appointment_Settings.Default_slot_view_verification();
		Calendar_Appointment_Settings.Default_appointment_duration();
		Calendar_Appointment_Settings.postcode_Condition_Added_Runer();
		Calendar_Appointment_Settings.Calendar_Highlight_Selection();
	}

	@
	Test(priority = 16)
	public static void Calendar_Scenarios(ITestContext context) throws Throwable, IOException, AWTException {
		Thread.sleep(3000);
		New_Appointment_Page.getvalue_from_dataabse(context);
		New_Appointment_Page.calendar();
		Calendar_Methods.private_Appointment();
		Calendar_Methods.Filter_by_Appointment();
		Calendar_Methods.Date_calender_Next();
		Calendar_Methods.Private_Appointment_Condition_Checking();
		Calendar_Methods.all_Day_Appointment();
		Calendar_Methods.Appointment_copy();
	        }

	@Test(priority = 17)
	public static void Repeat_Appointment_Section(ITestContext context) throws AWTException, IOException, Throwable {
		Thread.sleep(3000);
		New_Appointment_Page.getvalue_from_dataabse(context);
		New_Appointment_Page.calendar();
		Calendar_Methods.Repet_appopintment();
		Calendar_Methods.all_Day_Repeat_Appointment_and_Edit();
		Thread.sleep(3000);
		New_Appointment_Page.dashboard_Plusicon();
		Calendar_Methods.Repeat_appointment_Edit();
		Calendar_Methods.Date_calender_Next();
		New_Appointment_Page.Single_Event_Delect();
		Calendar_Methods.Repet_appopintment();
		Calendar_Methods.Single_RepeatAppointment_Edit();

		// Thread.sleep(5000);
		// Calendar_Appointment_Settings.Calendar_Notification_verification();
	}
	@Test(priority = 18)
	public void Dashboard_Scenarios(ITestContext context) throws Throwable, IOException, AWTException {
 	Thread.sleep(4000); 
	  	 Dashboard.Dashboard_Funtions();	
   //   Thread.sleep(4000); // 
    // / Dashboard.Delete_Dashlet2("Sales Dashboard");
//		driver.navigate().refresh();
//	Sales_Dashboard.Sales_View_Dashboard_Functions();
//	Sales_Dashboard.Accounting_View_Dashboard_Functions();
//	Sales_Dashboard.Manufacturing_View_Dashboard_Functions();
//	Sales_Dashboard.dashboardExpanded();
//	

	    }
	
	
	@Test(priority = 20)
	public static void Task(ITestContext context) throws Throwable {
//		login_the_page.Job_layout_details(context);		
//		login_the_page.Job_form(context);		
//	    Add_Job.New_Job_Added(context,"src/main/resources/SQL_Tables/TaskJobDetails.properties");
    	Thread.sleep(8000); 	     ///-----------	 Task 
         Add_task.pluse_Task();
     	Add_task.add_Task(true);	 
    	Add_task.verified_Task();
    	Add_task.task_user_defined_view();
    	Add_task.dropandDrag();
//    ///	Add_task.Task_delect();
     	Add_task.Update_task();
	    Add_task.private_Task();
	    Add_task.repeat_Task();
        Add_task. archived_Task();
        Thread.sleep(5000); 
       Add_task. bulk_Update();
	}
	

	@Test(priority = 17)
	public void Setting_modules() throws Throwable {
		Thread.sleep(12000);
		Customized_Modules.Customized_setting();
		Customized_Modules.layout_unlockMandatoryAllfiled();
		Customized_Modules.Layoutfiled_Settings();
	}

	@Test(priority = 18)

	public static void allJobs(ITestContext context) throws Throwable {
		login_the_page.Job_layout_details(context);
		login_the_page.Job_form(context);	
		Add_Job.New_Job_Added(context,"src//main//resources//Add_conatct2.properties");
		AllJobs.runAllActivities(context);
     	AllJobsViews.views(context);
        AllJobs_Filters.runAllFilters();
    	AllJobs_BulkUpdate.executeBulkUpdateWorkflow();
//     	AllJobs_Reports.runAllReports();
	}
	
	
	@Test(priority = 19)
	public void Standard_Tax_Creation() throws InterruptedException {
	    Tax_creation.standard_tax_full_flow();
	}

	@AfterTest
	public void Close_The_Browser(ITestContext context) throws Exception {
		DBConnectionManager.closeConnection();
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy h:mm a", Locale.ENGLISH);
		String formattedDateTime = now.format(formatter);
		testcase.log(Status.PASS, "End Time :" + formattedDateTime + "");
		if (extents != null) {
			extents.flush();
		}
	}
	
//	@AfterSuite
//	public void sendReportUsingExtentCounts(ITestContext context) {
//		try {
//			String suite = context.getSuite().getName();
//			File env = new File("src\\main\\resources\\SQL_Tables\\Application_setup.properties");
//			FileInputStream envfile = new FileInputStream(env);
//			Properties envprop = new Properties();
//			envprop.load(envfile);
//
//			String environment = envprop.getProperty("environment");
//			File suiteDir = new File(suite);
//			if (!suiteDir.exists() || !suiteDir.isDirectory()) {
//				System.out.println("❌ Suite directory not found: " + suiteDir.getAbsolutePath());
//				return;
//			}
//
//			// 🔍 Find latest ExtentReport HTML file
//			File[] htmlReports = suiteDir
//					.listFiles((d, name) -> name.startsWith("ExtentReport") && name.endsWith(".html"));
//
//
//			if (htmlReports == null || htmlReports.length == 0) {
//				System.out.println("❌ No HTML reports found in suite folder: " + suiteDir.getAbsolutePath());
//				return;
//			}
//
//
//			File latestReport = Arrays.stream(htmlReports)
//					.max(Comparator.comparingLong(File::lastModified))
//					.orElse(null);
//
//			if (latestReport == null) {
//				System.out.println("❌ Could not determine latest report file");
//				return;
//			}
//
//			String reportPath = latestReport.getAbsolutePath();
//			System.out.println("📁 Latest report detected: " + reportPath);
//
//			// ✅ Read HTML
//			String html = Files.readString(latestReport.toPath(), StandardCharsets.UTF_8);
//
//			// ✅ Convert HTML -> plain text (so regex can match)
//			String text = html
//					.replaceAll("(?is)<script[^>]*>.*?</script>", " ")
//					.replaceAll("(?is)<style[^>]*>.*?</style>", " ")
//					.replaceAll("(?is)<[^>]+>", " ")
//					.replace("&nbsp;", " ")
//					.replace("&amp;", "&")
//					.replace("&lt;", "<")
//		 			.replace("&gt;", ">")
//					.replace("&quot;", "\"")
//					.replace("&#39;", "'")
//					.replaceAll("\\s+", " ")
//					.trim();
//
//			// ✅ Inline extractInt
//			java.util.function.Function<String, Integer> extractInt = (regex) -> {
//				Pattern p = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
//				Matcher m = p.matcher(text);
//				return m.find() ? Integer.parseInt(m.group(1)) : 0;
//			};
//
//			// ✅ More flexible patterns (tests/test, events/event)
//			int testsPassed = extractInt.apply("(\\d+)\\s+tests?\\s+passed");
//			int testsFailed = extractInt.apply("(\\d+)\\s+tests?\\s+failed");
//			int testsSkipped = extractInt.apply("(\\d+)\\s+tests?\\s+skipped");
//
//			int eventsPassed = extractInt.apply("(\\d+)\\s+events?\\s+passed");
//			int eventsFailed = extractInt.apply("(\\d+)\\s+events?\\s+failed");
//			int eventsOthers = extractInt.apply("(\\d+)\\s+others");
//
//			int testsTotal = testsPassed + testsFailed + testsSkipped;
//			int eventsTotal = eventsPassed + eventsFailed + eventsOthers;
//
//			System.out.println("✅ Parsed from Extent HTML:");
//			System.out
//					.println("Tests: passed=" + testsPassed + ", failed=" + testsFailed + ", skipped=" + testsSkipped);
//			System.out.println(
//					"Events: passed=" + eventsPassed + ", failed=" + eventsFailed + ", others=" + eventsOthers);
//
//			String summary =
//					// "📘 Automation Test Execution Report - " + suite + "\n\n" +
//
//					"**🌍 Environment: " + environment + "**\n\n" +
//
//							"**🧪 Tests (Total: " + testsTotal + ")**\n" +
//							"✅ Passed: " + testsPassed + " | ❌ Failed: " + testsFailed + " | ⚠️ Skipped: "
//							+ testsSkipped + "\n\n" +
//
//							"**🧾 Log events (Total: " + eventsTotal + ")**\n" +
//							"✅ Passed: " + eventsPassed + " | ❌ Failed: " + eventsFailed + " | 📌 Others: "
//							+ eventsOthers;
//
//			int failedCount = context.getFailedTests().size();
//
//			if (failedCount > 0) {
//				System.out.println("❌ Tests failed (" + failedCount + ") — skipping Teams message.");
//				return; // ✅ DON'T send to Teams
//			}
//
//			// 🔑 Zoho token + upload
//			String accessToken = TokenManager.getAccessToken();
//			String zohoFolderId = "duird386b69f394c949459f7af791f37a8f10";
//			String existingFileId = "";
//
//			if (accessToken == null) {
//				System.out.println("❌ Token refresh failed; skipping upload");
//				return;
//			}
//
//			String zohoFileLink = ZohoUploader.uploadToZoho(reportPath, accessToken,
//					zohoFolderId, suite, existingFileId);
//
//			if (zohoFileLink == null) {
//				System.out.println("❌ Zoho upload failed; skipping Teams notification.");
//				return;
//			}
//
//			String teamsMessage = summary;
//			
//			login_the_page.sendReportToTeams(suite, zohoFileLink, teamsMessage);
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
}
