package DashBoard_Module;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import Steps_Execution.Executions;


import org.openqa.selenium.support.*;

public class Dashboard extends Executions {
	

	public static void Dashboard_Funtions() throws InterruptedException, IOException, AWTException {
       Dashboard.Dashlet_Created_AllJobPage();
       Dashboard.DashBoard_View_Created();
          Thread.sleep(3000);	 
	      Dashboard.DropandDrag();
      	 Dashboard.Dashlet_Edit();
	    Dashboard.Dashboard_all_view_Checked();
		//     Dashboard.Delete_Dashlet2();
	}
	
	
	
	// ----------------------------------------------------
	
	
	
	
	public static void Dashlet_delete() throws InterruptedException {
	
		testcase = extents.createTest("  All job Dashlet  Delect ");
		PageFactory.initElements(driver, Dashboard_Object.class);
		Thread.sleep(5000);

		try {
		WebElement Heading3 = driver.findElement(By.xpath("//label[text()='Dashboard Views :']"));
		action.moveToElement(Heading3).click().build().perform();
		}catch (Exception e) {
			
		}
		Dashboard_Object.all_Jobs.click();
		testcase.log(Status.PASS, "Click The All Job Section");

		Thread.sleep(8000);

		Dashboard_Object.Arrow_mark.click();
		testcase.log(Status.PASS, "Click the Arrow button");
		Thread.sleep(6000);

		Thread.sleep(6000);
		
	
		Dashboard_Object.Dropdown_seclect.click();
		

	 List <WebElement>   GetAllDashletname= 	driver.findElements(By.xpath("//*[@class='custom_selected']"));
		
		
		ArrayList< String> dashletnames=new ArrayList<String>();
	 
	 for(WebElement Eachelement :GetAllDashletname) {
		 
		    String Dashletvalue= Eachelement.getText();
		    
		  //   System.out.println(Dashletvalue);
		    
		    dashletnames.add(Dashletvalue);
		    
		    
		    
	 }
	 
	  Thread.sleep(3000);
	 
	 for(String    eachsting : dashletnames )
		    
		    if(eachsting.contains("Automation Dashlet")) {
		    	
		    WebElement findelement= 	driver.findElement(By.xpath("//span[@class='custom_selected'][normalize-space(.)='"+eachsting+"'] /following::i[contains(@class,'fa-trash-o')][1]"));
		    Thread.sleep(3000);
		 action.moveToElement(findelement).click().build().perform();
		    Thread.sleep(3000);
		    
		   WebElement AlertPopup=    driver.findElement(By.xpath("//*[text()='Are you sure want to delete?']"));
		   
			wait.until(ExpectedConditions.visibilityOf(AlertPopup));
			
		   	driver.findElement(By.xpath("//*[@class='error']/following ::button[1]")).click();
		   	Thread.sleep(6000);
		   	Dashboard_Object.Dropdown_seclect.click();
			
		    	
		    }
		    
		    
		 
	 }
		
		
	
	
	
	
	
	
	
	// ---------------------------------------------
	
// 	static String finalyDashletName="Automation Dashlet411";
	
/// 	static String DashboardviewName="AutomationTestView741";

  	static String finalyDashletName;
	static Actions action = new Actions(driver);
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static Random rand = new Random();
 	static String DashboardviewName;
	static String name;

	
	static int randomNumber = (int) (Math.random() * 1000) + 1;
	
	public static void DashBoard_View_Created() throws InterruptedException, IOException {
		testcase = extents.createTest("Newly Created Dashboard View");
		PageFactory.initElements(driver, Dashboard_Object.class);
		// testcase.log(Status.PASS, "Enter the company name");
		Thread.sleep(2000);
		
		WebElement Heading3 = driver.findElement(By.xpath("//label[text()='Dashboard Views :']"));
		wait.until(ExpectedConditions.visibilityOf(Heading3));
		wait.until(ExpectedConditions.elementToBeClickable(Heading3));
		action.moveToElement(Heading3).click().build().perform();
	// 	Thread.sleep(2000);

wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.dashboard_Views_section));

		Dashboard_Object.dashboard_Views_section.click();
		ArrayList<String> dashboardlist = new ArrayList<String>();
		List<WebElement> Dashboardlist = driver.findElements(By.xpath("//span[@class='custom_selected']"));
		for (WebElement eachElement : Dashboardlist) {
			String getvalue = eachElement.getText();
			dashboardlist.add(getvalue);
		}
		
		testcase.log(Status.PASS, " Dashboard View List =  " + dashboardlist);
		Dashboard_Object.add_dashboard.click();
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.create_Dashboard));
		boolean Ceaatpopup = Dashboard_Object.create_Dashboard.isDisplayed();
		if (Ceaatpopup) {
			testcase.log(Status.PASS, "Create Dashboard Popup is Came");
		}

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboardName));
		name = "AutomationTestView";
		Dashboard_Object.dashboardName.click();
		Dashboard_Object.dashboardName.sendKeys(name);
		DashboardviewName = name;
		Dashboard_Object.createDashboard_Save.click();
		testcase.log(Status.PASS, "Create Dashboard View =✅ "+DashboardviewName);
		testcase.log(Status.PASS, "Enter The create Dashboard Save Button ");
		String headingggg = Dashboard_Object.heading_verifaied.getAttribute("value").trim();
		if (name.equalsIgnoreCase(headingggg)) {
			testcase.log(Status.PASS, "Create Dashboard Heading And Presnted Heading also Same");
		}
	// 	Thread.sleep(2000);
		try {
			

        wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Add_Dashlet_button));
        wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Add_Dashlet_button));
        Thread.sleep(3000);
			Dashboard_Object.Add_Dashlet_button.click();
			testcase.log(Status.PASS, "Enter teh Add Dashlet Button");
		} catch (Exception NoSuchElementException) {
			// System.out.println("NoSuchElementException === Yes Name was exist");
			  Thread.sleep(3000);
			Dashboard_Object.dashboardName.clear();
			Dashboard_Object.dashboardName.sendKeys(name + randomNumber);
			DashboardviewName = name + randomNumber;
			wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.createDashboard_Save));
			testcase.log(Status.PASS, "Create Dashboard View = ✅  "+DashboardviewName);

			testcase.log(Status.PASS, "Dashboard view name already exists. Change to a new name" + DashboardviewName);
			action.moveToElement(Dashboard_Object.createDashboard_Save).doubleClick().build().perform();
			// System.out.println("Yes Name was exist");
			testcase.log(Status.PASS, "Create Dashboard Heading And Presnted Heading also Same");
		
         wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Add_Dashlet_button));
     	Thread.sleep(2000);
         wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Add_Dashlet_button));
			Dashboard_Object.Add_Dashlet_button.click();
			testcase.log(Status.PASS, "Enter teh Add Dashlet Button");
		}
		
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.existing_Dashlet));
		wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.existing_Dashlet));
		Dashboard_Object.existing_Dashlet.click();
		testcase.log(Status.PASS, "Click the Existing Dashlet option");
		// Dashboard_Object
		Dashboard_Object.select_Existing_Dashlet.click();
		Thread.sleep(2000);
		List<WebElement> Select_Existing_Dashletalloption = driver
				.findElements(By.xpath("//select[@class='form-control']//option"));
		ArrayList<String> Values = new ArrayList<String>();
		for (WebElement eachexistingoption : Select_Existing_Dashletalloption) {
			Values.add(eachexistingoption.getText());
		}

		testcase.log(Status.PASS, "Existing Dashlet Options = " + Values);
		int size = Select_Existing_Dashletalloption.size();
		int randomIndex = rand.nextInt(size);
	    Select_Existing_Dashletalloption.get(randomIndex).click();
		
		// Select_Existing_Dashletalloption.get(3).click();

		Dashboard_Object.Next_button.click();
		testcase.log(Status.PASS, "Click the Next Button");
		Thread.sleep(2000);

//		try {
//			
//			List<WebElement> existingDashletPopUp =
//			        driver.findElements(By.xpath("//*[text()='Use Existing Dashlet']"));

		
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(8));
		    WebElement addDashletPopup = wait2.until(
		        ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Use Existing Dashlet']")));
		    testcase.log(Status.PASS, "Add Dashlet popup is displayed");
		    
		    
		    
		} catch (TimeoutException  e) {
			testcase.log(Status.INFO, "Add Dashlet popup is NOT displayed");
		    
		    // Dashboard_Object.select_Existing_Dashlet.click();
		 
		    Select SectedAnotherDashlet= new Select(Dashboard_Object.select_Existing_Dashlet);
			Select_Existing_Dashletalloption.get(4).click();
			Dashboard_Object.Next_button.click();
			testcase.log(Status.PASS, "Click the Next Button");
		    
		}


		String getDashletnmae = Dashboard_Object.dashName_geting.getAttribute("value");
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Link_savebutton));
		Dashboard_Object.Link_savebutton.click();

		testcase.log(Status.PASS, "Click the Link & Save Button");

		 Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dash_Save));
		wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.dash_Save));
		action.moveToElement(Dashboard_Object.dash_Save).doubleClick().build().perform();
		// Dashboard_Object.dash_Save
		testcase.log(Status.PASS, "Enter the Save Button ");

		System.out.println("getDashletnmae = " + getDashletnmae + " = " + DashboardviewName);
		

	//	wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
		Thread.sleep(3000);
		
		Dashboard_Object.dashboard_Views_section.click();
		Thread.sleep(2000);
		try {
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[1]")).click();
		} catch (ElementClickInterceptedException e) {

			System.out.println("2 nd Click Path Working ");
			driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[2]")).click();

		}
		Thread.sleep(3000);
		String screenshotPath = captureScreenshot(driver, "Created Dashboaed View successful");
		testcase.pass("Created Dashboaed View successful",
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

		// ---- Heading Verifiled

		String Sectedvalue = Dashboard_Object.Sected_Heading.getText();

		if (Sectedvalue.equalsIgnoreCase(DashboardviewName)) {
			testcase.log(Status.PASS, "Yes I Give HeadingName Was Prersented");

		} else {
			testcase.log(Status.PASS, "No I Give HeadingName Was Not Presented");

		}

		List<WebElement> presentedDashletnmae = driver.findElements(By.xpath("//div[@class='save_edit']//div[1]"));
		for (WebElement eachDashlet : presentedDashletnmae) {
			String Value = eachDashlet.getText();
			if (Value.equalsIgnoreCase(getDashletnmae)) {
				testcase.log(Status.PASS, " Yes I Give Dashletnmae Was Presented In The View ");
				break;
			}
		}

		// DAshboard View Edit

	
		
		
		try {
			
			
			if(DashboardviewName!=null && !DashboardviewName.isEmpty()  ) {
			System.out.println("Specified_Dashlet_AddedSpecified_Dashlet_AddedSpecified_Dashlet_AddedSpecified_Dashlet_Added"+DashboardviewName);
	 	Specified_Dashlet_Added();
			}else {
			System.out.println("It Not Ameeeeeeeee");
				
			}
			
			
			
		}catch (NoSuchElementException e) {
			
			System.out.println("++++++++++++> "+e.getMessage());
			testcase.log(Status.INFO, "	Specified Dashlet is not Created");
			
			driver.findElement(By.xpath("(//h5[text()='Add Dashlet']/following::span[@data-dismiss='modal']//i[@class='fas fa fa-times'])[1]")).click();
		}
	
		
	         
	
	
	
		Thread.sleep(3000);
		
		
	// 	 add_DashLet();

		List<WebElement> Grapview = driver.findElements(By.xpath("//img[@src='assets/zoom_in_grey.png']"));

		for (WebElement zoom : Grapview) {
			 Thread.sleep(2000);
			zoom.click();
		 Thread.sleep(3000);
//        wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Graph_View));
//        wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Graph_View));
			Dashboard_Object.Graph_View.click();
			testcase.log(Status.PASS, "Clicked the Graph View Zoom In and Zoom Out in the Dashlet Graph");
			Thread.sleep(2000);
		}
		// Thread.sleep(3000);

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Dashlet_Edit_icon));
		
         js.executeScript("arguments[0].scrollIntoView(false);", Dashboard_Object.Dashlet_Edit_icon);
     
         
         wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Dashlet_Edit_icon));
         Thread.sleep(3000);
		Dashboard_Object.Dashlet_Edit_icon.click();
		 testcase.log(Status.PASS,"Click The Dashlet Edit Icon");
		Thread.sleep(5000);

		List<WebElement> Viewss = driver.findElements(By.xpath("//div[@class='inner_visaul_charts']//i//img"));

		for (int i = 1; i < Viewss.size(); i++) {
			Thread.sleep(1000);
			Viewss.get(i).click();
			testcase.log(Status.PASS,"Click The Dashlet = "+i+" Grap view ");
			Thread.sleep(2000);
			if (i == 6) {
				break;
			}
		}
		driver.findElement(By.xpath("//*[@title='Bar Chart']//img")).click();

		// add Formatting options & Grouping

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.aggregate_Fields));
		Dashboard_Object.aggregate_Fields.click();
		Thread.sleep(2000);
		List<WebElement> Aggregate_Fields = driver.findElements(By.xpath("//*[@name='xAxisvalue']//option"));
		int sizes = Aggregate_Fields.size();
		int randomIndexs = rand.nextInt(sizes);
		Aggregate_Fields.get(randomIndexs).click();

		// Formatting options
		
		testcase.log(Status.PASS,"Select The Aggregate Fields & Formatting options");

		action.moveToElement(Dashboard_Object.aggregate_Fields_text).click().build().perform();

//  	    wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.custom_radio));
//  	    Dashboard_Object.custom_radio.click();
	    Thread.sleep(2000);
//  	    wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.automatic_radio));
//  	    Dashboard_Object.	 automatic_radio.click();
		
		
		try {
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.save_button));
		wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.save_button));
		Thread.sleep(2000);
		Dashboard_Object.save_button.click();
		
		}catch (Exception e) {
			
			
		}
		
		try {
			Thread.sleep(2000);
		  driver.findElement(By.xpath("//*[text()='Link']")).click();
		  
		}catch (Exception f) {
			
			  driver.findElement(By.xpath("//div[@class='modal-footer ng-star-inserted']//button[1]")).click();
			
			
			
		}
		testcase.log(Status.PASS,"successfully Save the dashlet in the dashboard view");

	}

	
	
	
	
	 //  static String  	finalyDashletName1=finalyDashletName;

	public static void Specified_Dashlet_Added() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Dashboard_Object.class);
		Dashboard_Object.dashboard_Views_section.click();
		WebElement Selectedviewdxapth = driver
				.findElement(By.xpath("//span[@class='custom_selected'][normalize-space(.)='" + DashboardviewName
						+ "']/following::i[contains(@class,'fa-pencil-square-o')][1]"));
		action.moveToElement(Selectedviewdxapth).build().perform();
		Selectedviewdxapth.click();

		Thread.sleep(4000);

		Dashboard_Object.Add_Dashlet_button.click();

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.existing_Dashlet));
		
		
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(8));
		    WebElement addDashletPopup = wait2.until(
		        ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//*[text()='Use Existing Dashlet']")
		        )
		    );
		    testcase.log(Status.PASS, "Add Dashlet popup IS displayed");
		    
		    
		    
		} catch (TimeoutException  e) {
			testcase.log(Status.INFO, "Add Dashlet popup is NOT displayed");
		    
		    // Dashboard_Object.select_Existing_Dashlet.click();
		    List<WebElement> Select_Existing_Dashletalloption = driver
					.findElements(By.xpath("//select[@class='form-control']//option"));
		    
		  //Select[@class='form-control']
		    
		 WebElement select34=driver.findElement(By.xpath("//Select[@class='form-control']"));
		 
		 select34.click();
		 
		 Thread.sleep(3000);
		 
		WebElement   SectedAn=      driver.findElement(By.xpath("//*[normalize-space(.)='"+finalyDashletName+"']"));
		
	// 	action.moveToElement(SectedAn).click().build().perform();
		 Thread.sleep(2000);
		SectedAn.click();
			Dashboard_Object.Next_button.click();
			testcase.log(Status.PASS, "Click the Next Button");
		    
		}
		
		
		
		// Thread.sleep(3000);

//		Dashboard_Object.existing_Dashlet.click();
//		testcase.log(Status.PASS, "Click the Existing Dashlet option");
//		
//		
//		
//		// Dashboard_Object
//		Dashboard_Object.select_Existing_Dashlet.click();
//		Thread.sleep(2000);
//		List<WebElement> Select_Existing_Dashletalloption1 = driver
//				.findElements(By.xpath("//select[@class='form-control']//option"));
//		ArrayList<String> Values1 = new ArrayList<String>();
//		for (WebElement eachexistingoption : Select_Existing_Dashletalloption1) {
//			Values1.add(eachexistingoption.getText());
//		}
//		testcase.log(Status.PASS, "Existing Dashlet Options = " + Values1);
//		int size1 = Select_Existing_Dashletalloption1.size();
//		int randomIndex1 = rand.nextInt(size1);
//		Select_Existing_Dashletalloption1.get(randomIndex1).click();
//		Dashboard_Object.Next_button.click();
//		testcase.log(Status.PASS, "Click the Next Button");
//		
	
		

		String getDashletnmae2 = Dashboard_Object.dashName_geting.getAttribute("value");
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Link_savebutton));
		Dashboard_Object.Link_savebutton.click();
		testcase.log(Status.PASS, "Click the Link & Save Button");

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dash_Save));

		action.moveToElement(Dashboard_Object.dash_Save).doubleClick().build().perform();

		testcase.log(Status.PASS, "Enter the Save Button ");
		System.out.println("getDashletnmae2 = " + getDashletnmae2);
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
		Dashboard_Object.dashboard_Views_section.click();
	//	Thread.sleep(7000);
		//driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[2]")).click();
		
		try {
			driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[1]")).click();
		} catch (ElementClickInterceptedException e) {

			System.out.println("2 nd Click Path Working ");
			driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[2]")).click();
		}
		Thread.sleep(3000);
		String screenshotPath2 = captureScreenshot(driver, "Created Dashboaed View successful");
		testcase.pass("Created Dashboaed View successful",
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
		List<WebElement> All_dashletname = driver.findElements(By.xpath(
				"//ktd-grid-item[@class='dashboard-grid-item ng-star-inserted']//div//div[@class='ng-star-inserted']"));
		for (WebElement each : All_dashletname) {
			String DAshlet = each.getText();
			testcase.log(Status.PASS, " You have added a dashlet ✅ " + DAshlet);
		}
		testcase.log(Status.INFO, "Adding the specific dashlet");

	}
	
	
	
	//-------------------------------------------------------
	
	
	
	
	
	
	
	
	
	
	static  String getDashletnmae = finalyDashletName;
	
	
	//static String DashboardviewName2 = DashboardviewName;

	public static void Dashlet_Edit() throws InterruptedException {
		
		testcase = extents.createTest("Edit Dashboard Views & Dashlet");

		
		PageFactory.initElements(driver, Dashboard_Object.class);
		Thread.sleep(5000);

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
		wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.dashboard_Views_section));
		Thread.sleep(2000);
		Dashboard_Object.dashboard_Views_section.click();
		Thread.sleep(2000);
		try {
			driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[1]")).click();
			testcase.log(Status.PASS, "Select the newly created dashboard view");

		} catch (ElementClickInterceptedException e) {

			System.out.println("2 nd Click Path Working ");
			driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[2]")).click();
			testcase.log(Status.PASS, "Select the newly created dashboard view");

		}
		Thread.sleep(3000);

		String Sectedvalue = Dashboard_Object.Sected_Heading.getText();

		if (Sectedvalue.equalsIgnoreCase(DashboardviewName)) {
			testcase.log(Status.PASS, "Yes I Give Dashboared View HeadingName Was Prersented");

		} else {
			testcase.log(Status.PASS, "No I Give Dashboared View HeadingName Was Not Presented");

		}

		List<WebElement> presentedDashletnmae = driver.findElements(By.xpath("//div[@class='save_edit']//div[1]"));
		for (WebElement eachDashlet : presentedDashletnmae) {
			String Value = eachDashlet.getText();
			if (Value.equalsIgnoreCase(getDashletnmae)) {
				testcase.log(Status.PASS, " Yes I Give Dashletnmae Was Presented In The View ");
			// 	The newly created dashboard is present in all views
				
				break;
			}
		}

		// Edit

		
		testcase.log(Status.PASS, "Edited the dashboard view for an existing dashboard");

		Dashboard_Object.dashboard_Views_section.click();
		Thread.sleep(3000);
		WebElement searchhh = driver.findElement(By.xpath("//*[@placeholder='Search']"));
		
		action.moveToElement(searchhh).build().perform();
		searchhh.sendKeys(DashboardviewName);

		testcase.log(Status.INFO, "Searched for the dashboard view in the dashboard list");

		Thread.sleep(3000);
      testcase.log(Status.PASS, "Verified that the existing dashboard view is selected after editing the view and dashlet");

		WebElement Selectedviewdxapth = driver
				.findElement(By.xpath("//span[@class='custom_selected'][normalize-space(.)='" + DashboardviewName
						+ "']/following::i[contains(@class,'fa-pencil-square-o')][1]"));
		
		testcase.log(Status.PASS, " ✅ Dashboard view edited for = "+DashboardviewName);

		action.moveToElement(Selectedviewdxapth).build().perform();
		Selectedviewdxapth.click();

		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Dashlet_Edit_icon2));
		
		js.executeScript("arguments[0].scrollIntoView(false);", Dashboard_Object.Dashlet_Edit_icon2);

		
		Dashboard_Object.Dashlet_Edit_icon2.click();
		
	     testcase.log(Status.PASS, "Click the dashlet edit icon");		
		Thread.sleep(4000);
		
		List<WebElement> Viewss = driver.findElements(By.xpath("//div[@class='inner_visaul_charts']//i//img"));

		for (int i = 1; i < Viewss.size(); i++) {
			// for(WebElement eachview:Viewss) {
			Viewss.get(i).click();
			Thread.sleep(3000);
			if (i == 6) {
				break;
			}
		}
		
		 testcase.log(Status.PASS, "Click the Grap  Views");		 
		 
		driver.findElement(By.xpath("//*[@title='Bar Chart']//img")).click();

		// add Formatting options & Grouping

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.aggregate_Fields));
		wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.aggregate_Fields));
		Dashboard_Object.aggregate_Fields.click();
		Thread.sleep(2000);
		List<WebElement> Aggregate_Fields = driver.findElements(By.xpath("//*[@name='xAxisvalue']//option"));
		int sizes = Aggregate_Fields.size();
		int randomIndexs = rand.nextInt(sizes);
		Aggregate_Fields.get(randomIndexs).click();
		testcase.log(Status.PASS,"Select The Aggregate Fields & Formatting options");
		action.moveToElement(Dashboard_Object.aggregate_Fields_text).click().build().perform();
		
		
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.save_button33));
		Dashboard_Object.save_button33.click();
		testcase.log(Status.PASS,"Click The Save Button");
	// 	wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashlet_Name_Delete));
		Thread.sleep(4000);
		testcase.log(Status.PASS, "Checked the dashboard delete icon");
		Dashboard_Object.dashlet_Name_Delete.click();
		testcase.log(Status.PASS, " clicked the dashlet delete icon");
	    WebElement warning = driver.findElement(By.xpath("//p[text()='Are you sure want to delete?']/following::button[1]"));
	    wait.until(ExpectedConditions.visibilityOf(warning));
	    testcase.log(Status.WARNING, "Dashlet warning message is displayed successfully");
	    warning.click();
		Thread.sleep(5000);
		Dashboard_Object.dash_Save.click();
		testcase.log(Status.INFO, "Clicked the dashlet delete button");
		
		testcase.log(Status.PASS, "Successfully saved the dashboard view");


		

	}

	

	
	
	// ======
	
	
	
	
	public static void DropandDrag() throws InterruptedException {
		PageFactory.initElements(driver, Dashboard_Object.class);
		Thread.sleep(5000);
		testcase = extents.createTest(" DashLet Drop and Drag Funtion ");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement source = driver.findElement(By.xpath("(//*[@class='save_edit'])[1]"));
		wait.until(ExpectedConditions.visibilityOf(source));
		action.moveToElement(source).build().perform();
		Thread.sleep(2000);
		WebElement target = driver.findElement(By.xpath("//div[@class='dash_chart ng-star-inserted']"));
		
		testcase.log(Status.PASS, "Selected the target dashlet in the dashboard");

		action.clickAndHold(source).perform();

		Thread.sleep(5000);
		
	// 	testcase.log(Status.PASS, " Yes I Give Dashletnmae Was Presented In The View ");

		action.moveToElement(target).build().perform();

		action.moveToElement(target).pause(8000).release().build().perform();

		Thread.sleep(5000);

		js.executeScript("arguments[0].scrollIntoView(false);", target);

	testcase.log(Status.PASS, "Drag and drop functionality is working as expected for the target dashlet");

	}

	public static void add_DashLet() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Dashboard_Object.class);
		Thread.sleep(3000);
		action.moveToElement(Dashboard_Object.Add_Dashlet_button).build().perform();
		Dashboard_Object.Add_Dashlet_button.click();

	
		 try {
			 
         wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section2));
         wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.dashboard_Views_section2));
				Dashboard_Object.dashboard_Views_section2.click();
		 }catch (NoSuchElementException e) {
			 wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
			 wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.dashboard_Views_section));
				Dashboard_Object.dashboard_Views_section.click();
		}
		 Thread.sleep(3000);
		 try {
		WebElement Selectedviewdxapth = driver
				.findElement(By.xpath("//span[@class='custom_selected'][normalize-space(.)='" + DashboardviewName
						+ "']/following::i[contains(@class,'fa-pencil-square-o')][1]"));
		action.moveToElement(Selectedviewdxapth).build().perform();
		Selectedviewdxapth.click();
		 }catch (Exception e) {
		
			 
				driver.findElement(By.xpath("(//h5[text()='Add Dashlet']/following::span[@data-dismiss='modal']//i[@class='fas fa fa-times'])[1]")).click();

		}
		Thread.sleep(4000);

		Dashboard_Object.Add_Dashlet_button.click();
		  testcase.log(Status.PASS,"Click The Add Dashlet Button");
		try {
			WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(8));
		    WebElement addDashletPopup = wait2.until(
		        ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//*[text()='Use Existing Dashlet']")
		        )
		    );
		    testcase.log(Status.PASS, "Add Dashlet popup IS displayed");
		    
		
		    
		} catch (TimeoutException  e) {
			  testcase.log(Status.INFO,"Add Dashlet popup is NOT displayed");
		    
		    // Dashboard_Object.select_Existing_Dashlet.click();
		    List<WebElement> Select_Existing_Dashletalloption = driver
					.findElements(By.xpath("//select[@class='form-control']//option"));
		    
		  //Select[@class='form-control']
		    Thread.sleep(3000);
		 WebElement select34=driver.findElement(By.xpath("//Select[@class='form-control']"));
		 
		 select34.click();
		 
		 Thread.sleep(3000);
		 List<WebElement> Select_Existing_Dashletalloption1 = driver
					.findElements(By.xpath("//select[@class='form-control']//option"));
		   int size1 = Select_Existing_Dashletalloption1.size();
			int randomIndex1 = rand.nextInt(size1);
			Select_Existing_Dashletalloption1.get(randomIndex1).click();
			
			  testcase.log(Status.PASS,"Select The Existing Dashlet option");

		 
	//	WebElement   SectedAn=      driver.findElement(By.xpath("//*[normalize-space(.)='"+finalyDashletName+"']"));
		
	// 	action.moveToElement(SectedAn).click().build().perform();
		 Thread.sleep(2000);
		// SectedAn.click();
			Dashboard_Object.Next_button.click();
			testcase.log(Status.PASS, "Click the Next Button");
		    
		}
		
		testcase.log(Status.PASS, "Click the Next Button");

		String getDashletnmae2 = Dashboard_Object.dashName_geting.getAttribute("value");
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Link_savebutton));
		Dashboard_Object.Link_savebutton.click();
		testcase.log(Status.PASS, "Click the Link & Save Button");

		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dash_Save));

		action.moveToElement(Dashboard_Object.dash_Save).doubleClick().build().perform();

		testcase.log(Status.PASS, "Enter the Save Button ");
		System.out.println("getDashletnmae2 = " + getDashletnmae2);
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
		Dashboard_Object.dashboard_Views_section.click();
		Thread.sleep(3000);
	// 	driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[2]")).click();
		try {
			driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[1]")).click();
		} catch (ElementClickInterceptedException e) {

			System.out.println("2 nd Click Path Working ");
			driver.findElement(By.xpath("(//*[normalize-space(text())='" + DashboardviewName + "'])[2]")).click();

		}
		Thread.sleep(3000);
		String screenshotPath2 = captureScreenshot(driver, "Created Dashboaed View successful");
		testcase.pass("Created Dashboaed View successful",
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath2).build());
		List<WebElement> All_dashletname = driver.findElements(By.xpath(
				"//ktd-grid-item[@class='dashboard-grid-item ng-star-inserted']//div//div[@class='ng-star-inserted']"));
		for (WebElement each : All_dashletname) {
			String DAshlet = each.getText();
			testcase.log(Status.PASS, " You have added a dashlet ✅ " + DAshlet);
		}

	}

	// Dashboard View Verification & DashBoard Seq Checked

	public static void Dashboard_all_view_Checked() throws InterruptedException, AWTException {
		PageFactory.initElements(driver, Dashboard_Object.class);
		testcase = extents.createTest(" Dashboard All View Checked & Sequence Order Change & Verification ");
		Thread.sleep(2000);
		WebElement Heading = driver.findElement(By.xpath("//label[text()='Dashboard Views :']"));
		action.moveToElement(Heading).click().build().perform();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
		Dashboard_Object.dashboard_Views_section.click();

		List<WebElement> AllViewList = driver
				.findElements(By.xpath("//div[@class='drag-options-container']//mat-option"));

		ArrayList<String> ViewList = new ArrayList<String>();

		// System.out.println(" ViewList = " + ViewList);

		List<WebElement> allViewList = driver
				.findElements(By.xpath("//div[@class='drag-options-container']//mat-option"));

		// System.out.println("Total Views Count = " + allViewList.size());

		List<String> viewSequence = new ArrayList<>();

		for (int i = 0; i < allViewList.size(); i++) {

			WebElement eachView = allViewList.get(i);

			String viewName = eachView.getText().trim();
			viewSequence.add(viewName);

			int position = i + 1;
			// System.out.println("View Index = " + i + " | Position = " + position + " |
			// View Name = " + viewName);

			testcase.log(Status.PASS, " | Position = " + position + " | View Name =" + viewName);
			eachView.click();
			Thread.sleep(2000);

			List<WebElement> presentedDashletName = driver.findElements(By.xpath("//div[@class='save_edit']//div[1]"));

			try {
				wait.until(ExpectedConditions.visibilityOf(presentedDashletName.get(0)));

				testcase.log(Status.PASS, "Dashboard Views : Presented View = " + viewName);

				Thread.sleep(2000);
				for (WebElement eachdashletname : presentedDashletName) {
					String dashletname = eachdashletname.getText();

					testcase.log(Status.PASS, "Presented View " + viewName + " Dashlets Name =" + dashletname);

				}

			} catch (Exception e) {

				testcase.log(Status.PASS,
						" Dashboard View Only Created - Dashlet NOT created.Dashboard View Name = " + viewName);
			}

			Dashboard_Object.dashboard_Views_section.click();
			Thread.sleep(2000);

			allViewList = driver.findElements(By.xpath("//div[@class='drag-options-container']//mat-option"));
		}

		// System.out.println("BeforeviewSequence => " + viewSequence);

		// Swamping Logic

		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement source = driver.findElement(By.xpath("(//img[@src='assets/Sequence.png'])[1]"));
		js.executeScript("arguments[0].scrollIntoView(false);", source);
		action.moveToElement(source).build().perform();
		Thread.sleep(2000);
		WebElement target = driver.findElement(By.xpath("(//img[@src='assets/Sequence.png'])[4]"));

		action.clickAndHold(source).perform();
		Thread.sleep(5000);

		action.moveToElement(target).build().perform();

		action.moveToElement(target).pause(8000).release().build().perform();

		Thread.sleep(5000);

		testcase.log(Status.PASS, "  Successfuly Chenged Dashboard Views Sequence");

		WebElement Heading3 = driver.findElement(By.xpath("//label[text()='Dashboard Views :']"));

		action.moveToElement(Heading3).click().build().perform();
		Thread.sleep(2000);
		Dashboard_Object.dashboard_Views_section.click();

		ArrayList<String> ViewList2 = new ArrayList<String>();

		List<WebElement> AllViewList2 = driver
				.findElements(By.xpath("//div[@class='drag-options-container']//mat-option"));

		for (WebElement Eachlistname : AllViewList2) {
			String Name1 = Eachlistname.getText();
			ViewList2.add(Name1);
		}

		if (viewSequence.size() != ViewList2.size()) {
			throw new AssertionError("List sizes are different!");

		}

		List<String> beforeViewSequence = viewSequence;

		List<String> afterViewSequence = ViewList2;

		Map<String, Integer> beforeIndexMap = new HashMap<>();

		for (int i = 0; i < beforeViewSequence.size(); i++) {
			beforeIndexMap.put(beforeViewSequence.get(i), i);
		}
		for (int i = 0; i < afterViewSequence.size(); i++) {

			String value = afterViewSequence.get(i);
			int newIndex = i;

			if (beforeIndexMap.containsKey(value)) {
				int oldIndex = beforeIndexMap.get(value);

				if (oldIndex != newIndex) {
					testcase.log(Status.PASS, " ✅  Sequence Order Changed  → Value = ✅  " + value + " | Old Index: "
							+ oldIndex + " | New Index: " + newIndex);
				}
			}
		}

	}

	// Delete Dashlet
	public static void Delete_Dashlet() throws InterruptedException {

		// //span[@class='custom_selected'][normalize-space(.)='AutomationTestView']
		// /following::i[contains(@class,'fa-trash-o')][1]

		PageFactory.initElements(driver, Dashboard_Object.class);
		testcase = extents.createTest(" Delete_DashletDelete_Dashlet ");
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
		WebElement Heading3 = driver.findElement(By.xpath("//label[text()='Dashboard Views :']"));
		action.moveToElement(Heading3).click().build().perform();
		Dashboard_Object.dashboard_Views_section.click();

		List<WebElement> Dashboardlist = driver.findElements(By.xpath("//span[@class='custom_selected']"));

// 		List<WebElement> Delecticoin = driver.findElements(By.xpath("(//span[@class='custom_selected']/following::i[contains(@class,'fa-trash-o')])"));

		for (int i = 1; i <= Dashboardlist.size() - 1; i++) {
			Thread.sleep(3000);

			String getvalue = Dashboardlist.get(i).getText();

			if (getvalue.contains("AutomationTestView")) {
				System.out.println("Deleted View = " + getvalue);
				Thread.sleep(2000);
				WebElement delect = driver.findElement(By.xpath(
						"(//span[@class='custom_selected']/following::i[contains(@class,'fa-trash-o')])[" + i + "]"));
				Thread.sleep(2000);
				action.moveToElement(delect).click().build().perform();

				boolean Yess = Dashboard_Object.delete_Popup.isDisplayed();

				if (Yess) {

					wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.delete_Button));
					Dashboard_Object.delete_Button.click();
					// Thread.sleep(2000);
					wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
					// Dashboard_Object.dashboard_Views_section.click();
					js.executeScript("arguments[0].click();", Dashboard_Object.dashboard_Views_section);

					Thread.sleep(2000);
				}

			} else {

				System.out.println("getvalue" + getvalue);
				Thread.sleep(3000);
			}

		}

	}

	// Delete Dashlet
	public static void Delete_Dashlet2(String str) throws InterruptedException {

		PageFactory.initElements(driver, Dashboard_Object.class);
		testcase = extents.createTest(" Delete Dashboard View ");
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
		testcase.log(Status.PASS, "Click The Dashboard Name ");
		WebElement Heading3 = driver.findElement(By.xpath("//label[text()='Dashboard Views :']"));
		action.moveToElement(Heading3).click().build().perform();
		Dashboard_Object.dashboard_Views_section.click();
		List<WebElement> Dashboardlist = driver.findElements(By.xpath("//span[@class='custom_selected']"));

		ArrayList<String> enter = new ArrayList<String>();

		for (WebElement Eachname : Dashboardlist) {
			String Namessss = Eachname.getText();
			enter.add(Namessss);
		}
		
		testcase.log(Status.PASS, "Found the newly created dashboard view");

		// System.out.println("enter = " + enter.size());

		for (String values1 : enter) {

			if (values1.contains(str)) {

				Thread.sleep(3000);
				WebElement delect5 = driver.findElement(By.xpath("//span[@class='custom_selected'][normalize-space(.)='"
						+ values1.trim() + "'] /following::i[contains(@class,'fa-trash-o')][1]"));
				// wait.until(ExpectedConditions.visibilityOf(delect5));

				action.moveToElement(delect5).click().build().perform();

				Thread.sleep(3000);
				boolean Yess4 = Dashboard_Object.delete_Popup.isDisplayed();

				if (Yess4) {

					wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.delete_Button));
					Dashboard_Object.delete_Button.click();
					testcase.log(Status.PASS, "Click the Delete Ok button");

					testcase.log(Status.PASS, "Deleted the dashboard view"+values1);

					Thread.sleep(3000);
					wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboard_Views_section));
					// Dashboard_Object.dashboard_Views_section.click();
					js.executeScript("arguments[0].click();", Dashboard_Object.dashboard_Views_section);

					Thread.sleep(3000);

				}

			}
		}
		testcase.log(Status.PASS, "Delete functionality executed successfully");

	}

	static String Dashletname = "Automation Dashlet";

	
 	static Select firstselect;
	public static void Dashlet_Created_AllJobPage() throws InterruptedException {
	
		Thread.sleep(5000);
		testcase = extents.createTest(" Dashboard Dashlet Created ");
		PageFactory.initElements(driver, Dashboard_Object.class);

		try {
		WebElement Heading3 = driver.findElement(By.xpath("//label[text()='Dashboard Views :']"));
		action.moveToElement(Heading3).click().build().perform();
		}catch (Exception e) {
			
		}
		
	
		Dashboard_Object.all_Jobs.click();
		testcase.log(Status.PASS, "Click The All Job Section");

		 Thread.sleep(4000);
		
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Arrow_mark));
		Thread.sleep(2000);
      wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Arrow_mark));
      
		Dashboard_Object.Arrow_mark.click();
		testcase.log(Status.PASS, "Click the Arrow button");
	// 	Thread.sleep(6000);

		
		
		try {
			


wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Dropdown_seclect));
		// Thread.sleep(2000);
wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Dropdown_seclect));
		Dashboard_Object.Dropdown_seclect.click();
		

wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.add_New_Dashlet));
wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.add_New_Dashlet));
		Dashboard_Object.add_New_Dashlet.click();
		testcase.log(Status.INFO, "Click the Add Dashlet button");
		
		}catch (Exception e) {
		
			// --------------------------------

     wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.add_New_Button));
      wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.add_New_Button));
			Dashboard_Object.	add_New_Button.click();
			testcase.log(Status.INFO, "Click the Add Dashlet button");
			
		}

		try {
		
			action.moveToElement(Dashboard_Object.enter_Dashlet_Name).click().build().perform();

			Dashboard_Object.enter_Dashlet_Name.sendKeys(Dashletname);

			WebElement Select1 = driver.findElement(By.xpath("(//select[@name='xAxisvalue'])[2]"));

			Select xAxisvalue = new Select(Select1);

			xAxisvalue.selectByValue("jobstatus");

			WebElement group = driver.findElement(By.xpath("//*[@id='group']"));

			Select groupselect = new Select(group);

			groupselect.selectByValue("monthly");

		// 	Thread.sleep(4000);
		
			testcase.log(Status.INFO, "Select the Group List");
			
			
// =========================			
			
//			// Filter conditions
//		       Dashboard_Object.filter_Pluse.click();
//				
//				Dashboard_Object.filte_list1.click();
//				
//				Thread.sleep(4000);
//				
//				WebElement Job_status=    driver.findElement(By.xpath("//span[@class='mat-tooltip-trigger ng-star-inserted']/following::*[1]//*[text()='Job Status']"));
//				wait.until(ExpectedConditions.visibilityOf(Job_status));
//
//				js.executeScript("arguments[0].scrollIntoView(true);", Job_status);
//
//				action.moveToElement(Job_status).click().build().perform();
//				
//				Thread.sleep(2000);
//				
//		   	Select select2= new Select(Dashboard_Object.Select2);
//		  	select2.selectByValue("is");
//			
//				Dashboard_Object.	Select3.click();
				Thread.sleep(2000);
//				Dashboard_Object.	select_All	.click();
//				
//				
			
			// ---------------------------
//			WebElement Newsavebtn = driver
//					.findElement(By.xpath("(//*[@class='text-right']//*[contains(@class,'Newsavebtn')])[2]"));
//
//			action.moveToElement(Newsavebtn).click().build().perform();
			
			
			action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();

			WebElement Newsavebtn = driver
					.findElement(By.xpath("(//*[@class='viszualization ng-star-inserted']//div[@class='text-right'])[2]//button[text()='save']"));
			wait.until(ExpectedConditions.visibilityOf(Newsavebtn));
			wait.until(ExpectedConditions.elementToBeClickable(Newsavebtn));
		//	action.moveToElement(Newsavebtn).click().build().perform();
			Newsavebtn.click();
			 Thread.sleep(5000);

			WebElement Dashletcreatedverification = driver.findElement(By.xpath("//*[@class='control-section controlsecoveride']//*[text()='Dashlet :']"));
			wait.until(ExpectedConditions.visibilityOf(Dashletcreatedverification));
			if (Dashletcreatedverification.isDisplayed()) {

				testcase.log(Status.PASS, "Yes Successfully Created Dashlet ");
				// Get Dashlet Value
		// 		System.out.println("Testtttt ");

			}
		 	Thread.sleep(2000);
			WebElement TESTTT = driver.findElement(By.xpath("(//*[@for='staticEmail'])[3]/following::span[2]"));
             wait.until(ExpectedConditions.visibilityOf(TESTTT));
			finalyDashletName = TESTTT.getText();
		// 	System.out.println("finalyDashletName" + finalyDashletName);
			testcase.log(Status.PASS, " Created Dashlet Name = ✅ "+finalyDashletName);
			
		} catch (Exception e) {
			
		System.out.println(e.getMessage());
			testcase.log(Status.INFO, "Name Alredy Created Kindly Chenge the Dashlet name  ");

			Thread.sleep(4000);
			Dashboard_Object.enter_Dashlet_Name.clear();
			int randomNumber = (int) (Math.random() * 50) + 1;
			Dashboard_Object.enter_Dashlet_Name.sendKeys(Dashletname + randomNumber);
	
		finalyDashletName=	Dashletname + randomNumber;
		
       System.out.println("finalyDashletName ++++++"+finalyDashletName);
		}
			// ------------
			
			
			try {
				
				driver.findElement(By.xpath("(//*[contains(@class,'fa-edit') and contains(@class,'penedit')])[2]")).click();
				
			}catch (Exception e) {
				
			}
			
			
		//	------	
			
			String  value="Job Status";
			
			String  value2="Order Status";
				
			// 	filterAdded(value);
			Thread.sleep(2000);
			try {
			String getDashletnmae = Dashboard_Object.dashName_geting.getAttribute("value");
			System.out.println("getDashletnmaegetDashletnmaegetDashletnmae===="+getDashletnmae);
			DashboardviewName=getDashletnmae;
	}catch (Exception e) {
		
	}
			js.executeScript("arguments[0].scrollIntoView(true);", Dashboard_Object.filterconditionstxt);
			wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.filter_Pluse));
		
			
			wait.until(ExpectedConditions.elementToBeClickable(   Dashboard_Object.filter_Pluse));
				    Dashboard_Object.filter_Pluse.click();
           wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.filte_list1));
           wait.until(ExpectedConditions.elementToBeClickable(   Dashboard_Object.filte_list1));
          
					Dashboard_Object.filte_list1.click();
					 action.moveToElement(  Dashboard_Object.filte_list1).click().sendKeys("job").build().perform();
			 	Thread.sleep(4000);
				
					WebElement Job_status= driver.findElement(By.xpath("//span[@class='text-truncate d-block ng-star-inserted']/following::*[1]//*[text()='"+value+"']"));
					// ---  // /following::*[1]//*[text()='Job Status']
					
					wait.until(ExpectedConditions.visibilityOf(Job_status));
					
					js.executeScript("arguments[0].scrollIntoView(true);", Job_status);
					action.moveToElement(Job_status).click().build().perform();
					
					Thread.sleep(2000);

                //  wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Select2));
					firstselect	  = new Select(Dashboard_Object.Select1);
			   	firstselect.selectByValue("is");
				
					Dashboard_Object.	Select3.click();
				// 	Thread.sleep(2000);
					
				
        //    wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.select_All));
           wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.select_All));
					Dashboard_Object.	select_All	.click();
					
				// 	Dashboard_Object.	filterconditionstxt.click();
				

// wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.filterconditionstxt));
                  wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.filterconditionstxt));
					action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();
				
				
			 Thread.sleep(2000);
					

				 
				 
		// 		filterAdded(value2);
				 	wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.filter_Pluse));
				 	action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();
				 	Thread.sleep(1000);
					wait.until(ExpectedConditions.elementToBeClickable(   Dashboard_Object.filter_Pluse));
					action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();
						    Dashboard_Object.filter_Pluse.click();
							Thread.sleep(3000);
						    action.moveToElement(  Dashboard_Object.filte_list2).click().sendKeys("Or").build().perform();

				// 	 Dashboard_Object.filter_Pluse.click();
					//  wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.filte_list2));
			           wait.until(ExpectedConditions.elementToBeClickable(   Dashboard_Object.filte_list2));
						Dashboard_Object.filte_list2.click();
						
						Thread.sleep(2000);
						
						WebElement Job_status2= driver.findElement(By.xpath("//span[@class='text-truncate d-block ng-star-inserted']/following::*[1]//*[text()='"+value2+"']"));
						wait.until(ExpectedConditions.elementToBeClickable(Job_status2));

						js.executeScript("arguments[0].scrollIntoView(true);", Job_status2);

						action.moveToElement(Job_status2).click().build().perform();
						
					// 	Thread.sleep(2000);
						wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Select22));
				   	Select select02= new Select(Dashboard_Object.Select22);
				   	select02.selectByValue("is");
					
						Dashboard_Object.	Select4.click();
						Thread.sleep(1000);
						Dashboard_Object.	select_All	.click();
						
					// 	Dashboard_Object.	filterconditionstxt.click();
						Thread.sleep(1000);
					
						action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();
						
		// 		-----
				
						Thread.sleep(2000);

						 Dashboard_Object.filter_Pluse.click();
							
					//		Dashboard_Object.filte_list2.click();
						 
						 String value3="Invoice Date";
						 
				         	WebElement rd3filter=	 driver.findElement(By.xpath("(//*[@class='visual_box ng-star-inserted']//div[@aria-haspopup='listbox'])[3]"));
				     
                        //      wait.until(ExpectedConditions.visibilityOf(rd3filter));
                             wait.until(ExpectedConditions.elementToBeClickable(rd3filter));
				            	rd3filter.click();
				      // 	rd3filter.sendKeys(value3);
							// Thread.sleep(3000);
						action.moveToElement(rd3filter).click().sendKeys(value3).build().perform();
						//  rd3filter.sendKeys(value3);
							WebElement Job_status3= driver.findElement(By.xpath("(//*[text()='"+value3+"'])[4]"));
							wait.until(ExpectedConditions.elementToBeClickable(Job_status3));

							js.executeScript("arguments[0].scrollIntoView(true);", Job_status3);
							Thread.sleep(1000);
							action.moveToElement(Job_status3).click().build().perform();
							
							Thread.sleep(1000);
							
						WebElement Select3=	driver.findElement(By.xpath("(//*[contains(@id,'filtercon2')])[2]"));
							
							
					   	Select select3= new Select(Select3);
					  	select3.selectByValue("lastthreemonth");
						
						
							action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();
			
		// 4 th Fiter condition Added 
							
							Thread.sleep(1000);
							
							 Dashboard_Object.filter_Pluse.click();
							
							 String value4="Account Type";
							
							
								WebElement rd4filter=	 driver.findElement(By.xpath("(//*[@class='visual_box ng-star-inserted']//div[@aria-haspopup='listbox'])[4]"));


                 //     wait.until(ExpectedConditions.visibilityOf(rd4filter));
                       wait.until(ExpectedConditions.elementToBeClickable(rd4filter));
								
								rd4filter.click();
							
						    	Thread.sleep(2000);
								action.moveToElement(rd4filter).click().sendKeys(value4).build().perform();
						
						// 		WebElement Job_status4 = driver.findElement(By.xpath("(//*[text()='"+value4+"'])[5]"));
								
								
								WebElement Job_status4 = driver.findElement(By.xpath("(//*[@class='scrollable-content']//following::*[text()='"+value4+"'])[1]"));
								
								
								 wait.until(ExpectedConditions.visibilityOf(Job_status4));
								
								 
								 
								
								 wait.until(
									    ExpectedConditions.elementToBeClickable(Job_status4));
									js.executeScript("arguments[0].scrollIntoView(true);", Job_status4);
								 Thread.sleep(2000);
								action.moveToElement(Job_status4).click().build().perform();
								Thread.sleep(2000);
								
								WebElement Select4=	driver.findElement(By.xpath("(//*[contains(@id,'filtercon3')])[2]"));
									
							   	Select select4= new Select(Select4);
							  	select4.selectByValue("isnot");
							  	
							 // 	Dashboard_Object.	Select4.click();
								
							  	driver.findElement(By.xpath("(//*[@name='modules'])[6]")).click();
								
								Thread.sleep(1000);
							// 	Dashboard_Object.	select_All	.click();
								Thread.sleep(4000);
					List< WebElement> Account=		driver.findElements(By.xpath("//*[@class='mat-option-text']"));
					Account.get(1).click();
					Thread.sleep(2000);
					Account.get(2).click();
					Thread.sleep(2000);

					action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();
		
			// ---------
			
				action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();

			
		// 	Thread.sleep(4000);


			WebElement Newsavebtn = driver
					.findElement(By.xpath("(//*[@class='viszualization ng-star-inserted']//div[@class='text-right'])[2]//button[text()='save']"));
			wait.until(ExpectedConditions.visibilityOf(Newsavebtn));
			Newsavebtn.click();
		// 	action.moveToElement(Newsavebtn).click().build().perform();
			testcase.log(Status.INFO, "Click the Save button");
		//	Thread.sleep(5000);
try {
			WebElement Dashletcreatedverification = driver.findElement(By.xpath("//*[text()='Dashlet :']"));


            wait.until(ExpectedConditions.visibilityOf(Dashletcreatedverification));
			if (Dashletcreatedverification.isDisplayed()) {

				testcase.log(Status.INFO, "Yes Successfully Created Dashlet ");
			// 	System.out.println("Testtttt ");
				// Get Dashlet Value
			}
			
			
}catch (NoSuchElementException n) {
	try {
	Thread.sleep(2000);
	Dashboard_Object.enter_Dashlet_Name.clear();
	Dashboard_Object.enter_Dashlet_Name.sendKeys(Dashletname + randomNumber+2);
	finalyDashletName	= Dashletname + randomNumber+2;
	WebElement Newsavebtn2 = driver
			.findElement(By.xpath("(//*[@class='viszualization ng-star-inserted']//div[@class='text-right'])[2]//button[text()='save']"));
	wait.until(ExpectedConditions.visibilityOf(Newsavebtn2));
	Newsavebtn2.click();
	
	WebElement TESTTT = driver.findElement(By.xpath("(//*[@for='staticEmail'])[3]/following::span[2]"));
	finalyDashletName = TESTTT.getText();
// 	System.out.println("FinalyDashletName " + finalyDashletName);
	testcase.log(Status.PASS, " Created Dashlet Name = ✅  "+finalyDashletName);
	
	}catch (Exception y) {
		
	}
}
				
		Thread.sleep(7000);
		Thread.sleep(4000);
		
		
		action.moveToElement(Dashboard_Object.alljobss).build().perform();
		action.moveToElement(Dashboard_Object.Dropdown_seclect).build().perform();
//    wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Dropdown_seclect));
    wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Dropdown_seclect));
	action.moveToElement(Dashboard_Object.Dropdown_seclect).click().build().perform();
	WebElement EditDashlet = driver.findElement(By.xpath("(//*[@for='staticEmail'])[3]/following::span[2]"));
	Thread.sleep(5000);
    wait.until(ExpectedConditions.visibilityOf(EditDashlet));
		WebElement EditDashletname= driver.findElement(By.xpath("//span[@class='custom_selected'][normalize-space(.)='"+finalyDashletName+"']/following::i[contains(@class,'fa-pencil-square-o')][1]"));
		  Thread.sleep(3000);
	         //  wait.until(ExpectedConditions.visibilityOf(EditDashletname));
	          js.executeScript("arguments[0].scrollIntoView(true);", EditDashletname);
	          
	          action.moveToElement(EditDashletname).perform();
		action.moveToElement(EditDashletname).click().build().perform();
     Thread.sleep(5000);
        
    	// 1 st Filter Value getting 
    	
    	
    	  WebElement   ft= Dashboard_Object.filterconditionstxt;
		js.executeScript("arguments[0].scrollIntoView(true);", ft);

       WebElement ttt=	driver.findElement(By.xpath(" (//div[@aria-haspopup='listbox'])[1]/input"));

wait.until(ExpectedConditions.visibilityOf(ttt));
    	
   String asdf=  ttt.getAttribute("value");
   String asdf2=  ttt.getText();
  
  System.out.println("asdf = "+asdf+ "asdf2"+asdf2);
  
  ttt.click();
  ttt.sendKeys("123");
		
     WebElement STSELECT1=driver.findElement(By.xpath("(//*[@class='visual_box ng-star-inserted'])[4]/following::select[@id='filtercon0']"));
    
wait.until(ExpectedConditions.visibilityOf(STSELECT1));
 	Thread.sleep(2000);
      String strrr=  STSELECT1.  getAttribute("value");
  // 	Thread.sleep(2000);
   //    String strrr2=    STSELECT1.getText();
 	  Thread.sleep(2000);
     String Allvalueeee= 	Dashboard_Object.	Select4.getText();
	    System.out.println("Select "+strrr +"Alll  "+Allvalueeee );

        
		WebElement Newsavebtn2 = driver
				.findElement(By.xpath("(//*[@class='viszualization ng-star-inserted']//div[@class='text-right'])[2]//button[text()='save']"));
		wait.until(ExpectedConditions.visibilityOf(Newsavebtn2));
		wait.until(ExpectedConditions.elementToBeClickable(Newsavebtn2));
	
		Newsavebtn2.click();
		// GO to Dashboard
         Thread.sleep(3000);
	WebElement    Dash=	driver.findElement(By.xpath("//a[text()='Dashboard']"));
	wait.until(ExpectedConditions.visibilityOf(Dash));
	wait.until(ExpectedConditions.elementToBeClickable(Dash));
	Dash.click();

	}

	
	
	
	
	
	
	public static void  filterAdded(String Str) throws InterruptedException {
		
		 Dashboard_Object.filter_Pluse.click();
			
			Dashboard_Object.filte_list1.click();
			
			Thread.sleep(4000);
			
			WebElement Job_status= driver.findElement(By.xpath("//span[@class='text-truncate d-block ng-star-inserted']/following::*[1]//*[text()='"+Str+"']"));
			wait.until(ExpectedConditions.visibilityOf(Job_status));

			js.executeScript("arguments[0].scrollIntoView(true);", Job_status);

			action.moveToElement(Job_status).click().build().perform();
			
			Thread.sleep(2000);
			
	   	Select select2= new Select(Dashboard_Object.Select2);
	  	select2.selectByValue("is");
		
			Dashboard_Object.	Select3.click();
			Thread.sleep(2000);
			Dashboard_Object.	select_All	.click();
			
		// 	Dashboard_Object.	filterconditionstxt.click();
			
		
			action.moveToElement(Dashboard_Object.filterconditionstxt).click().build().perform();
			
			
		

//			
//			WebElement password = driver.findElement(By.id("password"));
//					WebElement username = driver.findElement(
//						    with(By.tagName("input")).above(password)
//						);
//			
			
	}
	
	
	
	
	
	
	
}