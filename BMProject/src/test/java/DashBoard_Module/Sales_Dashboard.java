package DashBoard_Module;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.Status;

import Initilaizer.login_the_page;

public class Sales_Dashboard extends Dashboard {
	static String sales;
	public static void Sales_View_Dashboard_Functions() throws Throwable {
		 sales="sales";
	 	Created_Dashboard("Sales Dashboard");
	     String num=   getProperty(sales);
	   int increasenum=    Integer.parseInt(num);
	   increasenum++;
		CreateDashletSalesDashboard("Overall sales Monthly"+num+"", "overallsales", "monthly");
		CreateDashletSalesDashboard("Overall Sales Weekly"+increasenum+"", "overallsales", "weekly");
		CreateDashletSalesDashboard("Sales Month Wise"+num+"", "overallsales", "monthly");
		     /// -------  We can choose appointment installation on a weekly, monthly, or daily basis.
		CreateDashletSalesDashboard("No of installation - Current week"+num+"", "appointmenttype", "weekly"); 
		CreateDashletSalesDashboard("Product Sold by Qty - Monthly"+num+"", "productssoldwithqty", "monthly");
		CreateDashletSalesDashboard("Job Converted by Sales rep"+num+"", "jobscreatedbysalesrep","monthly");
		CreateDashletSalesDashboard("Appointments - Last 90 days", "appointmenttype", "monthly"); // need to wrrite  condition 	
	     ///	Created_Dashlet_Salse_Dashboard("Sales5", "jobcreatedby", "monthly"); // 📊
		 increaseSales(sales);
	      //  dashletCreated_Salse2("Appointments - Last 90 days", "appointmenttype", "monthly"); // need to wrrite  condition 		 
	      ///	 dashletCreated_Salse2("No of installation - Current month","appointmenttype", "monthly") ;
        //	/// 	 dashletCreated_Salse2("No of installation - Current Day", "appointmenttype", "daysbasedappointmenttype"); ----------------------
		//  	dashletCreated_Salse2("Overall sales Monthly2", "overallsales", "monthly");
		 Thread.sleep(5000);
		 WebElement saveeee= driver.findElement(By.xpath("//*[contains(@class,'dash_cancel')]//button[1]"));
		Thread.sleep(5000);
		saveeee.click();
	}
	
 public static Properties prop2 = new Properties();   
 static String Accounting;
	public static void Accounting_View_Dashboard_Functions() throws Throwable {
		 Accounting="Accounting";
	 	Created_Dashboard("Accounting Dashboard");
	     String num=   getProperty(Accounting);
	   int increasenum=    Integer.parseInt(num);
	   increasenum++;
	  	CreateDashletSalesDashboard("Revenue Yearly"+num+"", "revenue", "yearly");
		CreateDashletSalesDashboard("Revenue Monthly"+increasenum+"", "revenue", "monthly");
		System.out.println((++increasenum));
		CreateDashletSalesDashboard("Revenue Weekly"+(++increasenum)+"", "revenue", "weekly");
     	CreateDashletSalesDashboard("Total cost vs Reveune Monthly "+num+"", "totalcostvsrevenue", "monthly"); 
     	
	    CreateDashletSalesDashboard("Total cost vs Reveune Yearly"+increasenum+" "+"", "totalcostvsrevenue", "yearly"); 
	    CreateDashletSalesDashboard("Amount Received"+num+"", "amountreceived", "monthly"); 
	 	CreateDashletSalesDashboard("Amount Received"+increasenum+"", "amountreceived", "weekly");
      	 increaseSales(Accounting);
      	 
      	 
      	WebElement saveeee= driver.findElement(By.xpath("//*[contains(@class,'dash_cancel')]//button[1]"));
		Thread.sleep(5000);
		saveeee.click();
	}
	
	static String Manufacturing;
	public static void Manufacturing_View_Dashboard_Functions() throws Throwable {
		 Manufacturing="Manufacturing";
	 	Created_Dashboard("Manufacturing Dashboard");
	     String num=   getProperty(Manufacturing);
	   int increasenum=    Integer.parseInt(num);
	   increasenum++;
	   CreateDashletSalesDashboard("Work in Progress lastsixmonth"+num+"", "workinprogressorders", "monthly");
		CreateDashletSalesDashboard("Working in Progress"+num+"", "orderstatus", "weekly");
		CreateDashletSalesDashboard("products ordered from the supplier"+num+"", "jobstatus", "yearly");
////		-- // Order_Status_filter
	    CreateDashletSalesDashboard("products ordered from the supplier"+increasenum+"", "supplier", "monthly");
	 //    CreateDashletSalesDashboard("products ordered from the supplier"+increasenum+"", "supplier", "monthly"); work room process 
		CreateDashletSalesDashboard("Products scheduled to be manufactured"+num+"", "productname", ""); 
	 	 increaseSales(Manufacturing);
	 	 
	 	WebElement saveeee= driver.findElement(By.xpath("//*[contains(@class,'dash_cancel')]//button[1]"));
		Thread.sleep(5000);
		saveeee.click();
	}
	  
	    // ------------------------

    private static Properties prop = new Properties();
    private static String path = "src/main/resources/SQL_Tables/Dashboard.properties";

    static {
        try {
            FileInputStream fis = new FileInputStream(path);
            prop.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // GET PROPERTY
    public static String getProperty(String key) {
        return prop.getProperty(key);
    }

    // SET PROPERTY
    public static void setProperty(String key, String value) {
        try {
            prop.setProperty(key, value);

            FileOutputStream fos = new FileOutputStream(path);
            prop.store(fos, "Updated Property");
            fos.close();

            System.out.println("Property Updated Successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static // INCREASE SALES VALUE
    
    String updatevalue;
    public static void increaseSales( String value) {

        String number = getProperty(value);
        int increase = Integer.parseInt(number);
        increase++;
        updatevalue=  String.valueOf(increase);
        setProperty(value, updatevalue);

        System.out.println("Updated Sales: " + getProperty(value));
    }



	    
	    


	
	public static void CreateDashletSalesDashboard(String Dashletname, String dashletdataoption, String grouping)
			throws Throwable {

		// testcase = extents.createTest("<span style='color:#FFC0CB;'>Add the
		// "+Dashletname+"Sales-Related Dashlets</span>");

		testcase = extents.createTest("Add The " + Dashletname + " 📊  Dashlet");

		PageFactory.initElements(driver, Dashboard_Object.class);
		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Add_Dashlet_button));
		Thread.sleep(2000);
		
		wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Add_Dashlet_button));
		// Dashboard_Object.Add_Dashlet_button.click();

		action.moveToElement(Dashboard_Object.Add_Dashlet_button).click().build().perform();

		testcase.log(Status.INFO, "Click the 'Add Dashlet' button");

		// wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.add_Dashlet_Popup));
		Thread.sleep(6000);

		WebElement Exsitingaoption = driver.findElement(By.xpath("//select[@class='form-control']"));
		wait.until(ExpectedConditions.visibilityOf(Exsitingaoption));
		Select alloptions = new Select(Exsitingaoption);
		Thread.sleep(5000);
		List<WebElement> allvalue = alloptions.getOptions();
		String Findexistingvalue = null;
		for (WebElement Eachweb : allvalue) {
			// Thread.sleep(1000);
			String eachhhhh = Eachweb.getText();

			if (eachhhhh.equalsIgnoreCase(Dashletname)) {

				Findexistingvalue = eachhhhh;
				testcase.log(Status.SKIP,
						" A dashlet with the same name already exists. The existing dashlet has been selected ✅ " + Dashletname + "");
                   break;
				

			}
		}

		// Thread.sleep(2000);
		if (Findexistingvalue != null && !Findexistingvalue.isEmpty() && Findexistingvalue.equalsIgnoreCase(Dashletname)) {

			testcase.log(Status.PASS, "The Existing " + Dashletname + " dashlet is present.");
			testcase.log(Status.PASS, "Successfully selected the Existing" + Dashletname + " dashlet.");
			Exsitingaoption.click();
			Select alloptions2 = new Select(Exsitingaoption);
			alloptions2.selectByVisibleText(" " + Findexistingvalue + " ");
			// Thread.sleep(2000);
			
			wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.Next_button));
			wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.Next_button));
			Dashboard_Object.Next_button.click();

			testcase.log(Status.INFO, "Click the Next button.");

		// 	Thread.sleep(5000);

			WebElement Exstingheading2 = driver.findElement(By.xpath("//*[text()='Use Existing Dashlet']"));
			// Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(Exstingheading2));

			String Existingdashletname = Dashboard_Object.getdashletName.getAttribute("value");

			testcase.log(Status.PASS, ("EXISTING DASHLET NAME IS '" + Existingdashletname));

			Select getselectoption = new Select(Dashboard_Object.xAxisvalueFiled);
			WebElement firstOption = getselectoption.getFirstSelectedOption();
			String SectedValue = firstOption.getText();
		// 	System.out.println("Getdashletnameeeevalue text = " + SectedValue);
			testcase.log(Status.PASS, ("EXISTING FORMATTING OPTIONS '" + SectedValue));

			Select getselectoption1 = new Select(Dashboard_Object.group1);
			WebElement firstOption1 = getselectoption1.getFirstSelectedOption();
			String SectedValue1 = firstOption1.getText();

			testcase.log(Status.PASS, "EXISTING GROUPING OPTIONS '" + SectedValue1);
			
			// -------
			
			

			Select group = new Select(Dashboard_Object.grouping);
		
           WebElement 	groupSelect = group.getFirstSelectedOption();
           Thread.sleep(1000);
           
            String groupSelectvalue=     groupSelect.getText();
            
            
            if(groupSelectvalue.trim().equalsIgnoreCase(grouping)) {
			
			testcase.log(Status.INFO, "✅ Validation successful: Grouping field value is correct - " + grouping);

            }
				
			
			
			
        	
			// verified the Formating Option
			
			WebElement Aggregate_Fields = driver.findElement(By.xpath("//select[@name='xAxisvalue']"));

			Select xAxis = new Select(Aggregate_Fields);
			
			WebElement   formatingoptionsected=  xAxis.getFirstSelectedOption();
			Thread.sleep(1000);
			String 	formatingoptionsectedvalue = formatingoptionsected.getText();
			
		// 	System.out.println("formatingoptionsectedvalue ============>"+formatingoptionsectedvalue);
			
			if(formatingoptionsectedvalue.replaceAll("\\s+", "").trim().equalsIgnoreCase(dashletdataoption.replaceAll("\\s+", "").trim())) {
				
				testcase.log(Status.INFO, " ✅ Verified: The format option value matches the selected formatting value");

				
			}else {
				
				testcase.log(Status.INFO, " Verified: The format option value  Not matches 1 st Value " +formatingoptionsectedvalue +" 2nd Value "+dashletdataoption);
				
				
			// 	System.out.println(formatingoptionsectedvalue +"   not mached "+dashletdataoption.trim());
				
				
			}
			
			
			
			
// ***************************************Alredy  DAshlet is there After Apply Filter *******************************

			// Fiter Overall Sales Weekly

			
			String OverallSalesWeekly="Overall Sales Weekly";
			
			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(OverallSalesWeekly)) {

				
				Thread.sleep(2000);

				List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
				if (FiteralredyApply.size() == 0) {

					Organisation_Name_firstfiteroption();
					Job_Status_SecondFiter(2);

				} else {

					//   testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  FiteralredyApply.size());

				}

			}

			// Filter Overall Sales monthly
			
			String OverallSalesmonthly="Overall Sales monthly";
			

			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(OverallSalesmonthly)) {
				Thread.sleep(2000);
				List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
				if (FiteralredyApply.size() == 0) {

					Organisation_Name_firstfiteroption();
					Job_Status_SecondFiter(2);

				} else {

					//   testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  FiteralredyApply.size());

				}

			}

		
		
	   String 	SalesMonthWise="Sales Month Wise";

			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(SalesMonthWise) ){

				List<WebElement> SalesMonthWiseFiteralredyApply = driver
						.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (SalesMonthWiseFiteralredyApply.size() == 0) {

					OrderDate_Filter(1,"currentyear");
					Job_Status_SecondFiter(2);
					Order_Status_filter(3);
					Account_Type_Filter(4);

//						
//						Job_Status_SecondFiter(1);
//						OrderDate_Filter(2);
//						Account_Type_Filter(3);
//						Order_Status_filter(4);
//						
//						

				} else {
				// 	  testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  SalesMonthWiseFiteralredyApply.size());

				}
			}

			// No of installation Filter

			
			
			String installationstr = "No of installation - Current month";
			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(installationstr)) {

				List<WebElement> installation = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (installation.size() == 0) {

					Appointment_Type_Filter(1);

				} else {

			// 		  testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" "+ installation.size());

				}
			}

			// Product Sold by Qty - Monthly
	
			
			
			String ProductSold ="Product Sold by Qty - Monthly";

			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(ProductSold)) {

				List<WebElement> ProductSoldbyQty = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (ProductSoldbyQty.size() == 0) {

					OrderDate_Filter(1,"currentyear");
					
				} else {

				// 	  testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" "+ ProductSoldbyQty.size());

				}
			}

			// Job Converted by Sales rep
			
		String 	JobConverted="Job Converted by Sales rep";

			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(JobConverted) ){

				List<WebElement> JobConvertedbySales = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (JobConvertedbySales.size() == 0) {

					OrderDate_Filter(1,"currentyear");

				} else {

				//    testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" "+Sales.size());
				 //    testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " + JobConvertedbySales.size());

				}
			}

			// Sales
			
			
			String  Salesstr="Sales";

			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Salesstr)) {

				List<WebElement> Sales = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (Sales.size() == 0) {

					Job_Status_SecondFiter(1);

					
				} else {
            //      testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" "+Sales.size());

				

				}
			}

			
			
			//--------------------------------------------------  ACCOUNTING FILTER
			
		
			
			// Revenue Yearly  Filter
			
			String Revenue_Yearly="Total cost vs Reveune Monthly";
					

					if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Revenue_Yearly)) {
						Thread.sleep(2000);
						List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
						if (FiteralredyApply.size() == 0) {

							Job_Status_SecondFiter(1);

						} else {

							//   testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  FiteralredyApply.size());

						}

					}
			
					
					// 
					
					
         String Total_cost_Reveune_Yearly="Total cost vs Reveune Yearly";
					

					if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Total_cost_Reveune_Yearly)) {
					// 	Thread.sleep(2000);
						List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
						if (FiteralredyApply.size() == 0) {

							Job_Status_SecondFiter(1);
							OrderDate_Filter(2,"currentyear");

						} else {

							//   testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  FiteralredyApply.size());

						}

					}
			
//					
//			         String Total_Reveune_Yearly="products ordered from the supplier";
//								
//								if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Total_Reveune_Yearly)) {
//									Thread.sleep(4000);
//									List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
//									if (FiteralredyApply.size() == 0) {
//
//										OrderDate_Filter(1) ;
//
//									} else {
//
//										//   testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  FiteralredyApply.size());
//
//									}
//
//								}
						
				
			// ----------------------------------------------

			WebElement Exstingheading = driver.findElement(By.xpath("//*[text()='Use Existing Dashlet']"));
			action.moveToElement(Exstingheading).click().build().perform();
			wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.linkButton));

			Dashboard_Object.linkButton.click();
			testcase.log(Status.INFO, "Click the Link & Save  button.");
			testcase.log(Status.PASS, "successfully Save the dashlet in the dashboard view");

			testcase.log(Status.PASS, "Successfully added the dashlet ✅" + Dashletname);

		} else {
			testcase.log(Status.INFO, "❌ The " + Dashletname + " Dashlet is not present in the existing list.");

			testcase.log(Status.PASS, ("CREATED ✅ '" + Dashletname.toUpperCase() + "' DASHLET"));

			wait.until(ExpectedConditions.visibilityOf(	Dashboard_Object.Existing_view));
			wait.until(ExpectedConditions.elementToBeClickable(	Dashboard_Object.Existing_view));
			Thread.sleep(3000);
			try {
			Dashboard_Object.Existing_view.click();
			}catch (ElementClickInterceptedException e) {
				
			action.moveToElement(Dashboard_Object.Existing_view).click().build().perform();
			
			}
			testcase.log(Status.INFO, "Click the Existing View Option");
			
			
			Thread.sleep(2000);
			// 
			if ("Manufacturing".equalsIgnoreCase(Manufacturing) &&
				    Dashletname != null &&
				    Dashletname.contains("products ordered from the supplier") || Dashletname.contains("Products scheduled to be manufactured")) {
			
			wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.form_control));
			Select xAxisvalue = new Select(Dashboard_Object.form_control);
			action.moveToElement(Dashboard_Object.form_control).click().build().perform();
			xAxisvalue.selectByVisibleText(" List by Product ");
			testcase.log(Status.INFO, "Select the Default View Option");
			}else {
				Thread.sleep(2000);
				wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.form_control));
				wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.form_control));
				Select xAxisvalue = new Select(Dashboard_Object.form_control);
				action.moveToElement(Dashboard_Object.form_control).click().build().perform();
				xAxisvalue.selectByVisibleText(" Default View ");
		
				testcase.log(Status.INFO, "Select the Default View Option");
			}
			Thread.sleep(2000);

			Dashboard_Object.dashlet_add.click();
			
			Dashboard_Object.Next_button.click();
			
			testcase.log(Status.INFO, "Click the Next button");
			// Thread.sleep(5000);

			WebElement searchhh = driver.findElement(By.xpath("//*[@id='dashletForm']//input[@id='dashName']"));
			wait.until(ExpectedConditions.visibilityOf(searchhh));
			action.moveToElement(searchhh).build().perform();
	       	Thread.sleep(2000);
			searchhh.sendKeys(Dashletname);
			testcase.log(Status.INFO, "Creating a new dashlet ✅ "+Dashletname);

			Findexistingvalue =Dashletname;
			wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.aggregate_Fields));
			wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.aggregate_Fields));
			Thread.sleep(2000);
			Dashboard_Object.aggregate_Fields.click();
		

			try {

				WebElement Aggregate_Fields = driver.findElement(By.xpath("//select[@name='xAxisvalue']"));

				Select xAxis = new Select(Aggregate_Fields);

				xAxis.selectByValue(dashletdataoption); // Str2
				

			} catch (NoSuchElementException e) {

			//	System.out.println("That Status Is Not There So Change the Status");

				WebElement Aggregate_Fields = driver.findElement(By.xpath("//select[@name='xAxisvalue']"));
				Select xAxis = new Select(Aggregate_Fields);
				xAxis.selectByValue("overallsales"); // Str2

				testcase.log(Status.INFO, "Enter the formatting option");
				
	     		}
			
		
			
			
			testcase.log(Status.PASS,
					"selected successfully for X-Axis in formatting options =>  ✅ " + dashletdataoption + "");

			WebElement Heading = driver.findElement(By.xpath("//form[@id='dashletForm']//*[text()='Add Dashlet']"));

			action.moveToElement(Heading).click().build().perform();

			// Formatting options

		// 	Thread.sleep(2000);

			try {
				Select group = new Select(Dashboard_Object.grouping);
				group.selectByValue(grouping);
				testcase.log(Status.PASS, "GroupingField Selected Successfully ✅ " + grouping + "");

			} catch (Exception e) {

			}
			
			
	// verified the Formating Option
			
			WebElement Aggregate_Fields = driver.findElement(By.xpath("//select[@name='xAxisvalue']"));

			Select xAxis = new Select(Aggregate_Fields);
			
			WebElement   formatingoptionsected=  xAxis.getFirstSelectedOption();
			// Thread.sleep(2000);
			String 	formatingoptionsectedvalue = formatingoptionsected.getText();
			
		//	System.out.println("formatingoptionsectedvalue ============>"+formatingoptionsectedvalue);
			
			if(formatingoptionsectedvalue.replaceAll("\\s+", "").trim().equalsIgnoreCase(dashletdataoption.replaceAll("\\s+", "").trim())) {
				
				testcase.log(Status.INFO, " ✅ Verified: The format option value matches the selected formatting value");

				
			}else {
				
				testcase.log(Status.INFO, "❌ Verified: The format option value  Not matches 1 st Value " +formatingoptionsectedvalue +" 2nd Value "+dashletdataoption);
				
				
			// 	System.out.println(formatingoptionsectedvalue +"   not mached "+dashletdataoption.trim());
				
				
			}
			
			//  verified the  Grouping filed 
			
			
			
			
			Select group = new Select(Dashboard_Object.grouping);
		
			
           WebElement 	groupSelect = group.getFirstSelectedOption();
           Thread.sleep(1000);
           
            String groupSelectvalue=     groupSelect.getText();
            
            
            if(groupSelectvalue.trim().equalsIgnoreCase(grouping)) {
			
			testcase.log(Status.INFO, "✅ Validation successful: Grouping field value is correct - " + grouping);

            }
				
			

			// ******************************* Newly Added The FiLter Condition  ************************************************

			// Fiter Overall Sales Weekly
            
            
        	
    	// 	System.out.println("Dashletname "+Dashletname );
    		
    	// 	System.out.println("Findexistingvalue "+Findexistingvalue);
    		
    		
	       String OverallSalesWeekly="Overall Sales Weekly";
			
			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(OverallSalesWeekly.replaceAll("\\d", "").trim())) {

			// 	Thread.sleep(2000);

				List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
				if (FiteralredyApply.size() == 0) {

					Organisation_Name_firstfiteroption();
					Job_Status_SecondFiter(2);

				} else {

			// 		System.out.println("Overall Sales Weekly Fiter Count =>" + FiteralredyApply.size());

				}

			}

			// Filter Overall Sales monthly

	String OverallSalesmonthly="Overall Sales monthly";
			
			if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(OverallSalesmonthly.replaceAll("\\d", "").trim())) {
		// 		Thread.sleep(2000);
				List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
				if (FiteralredyApply.size() == 0) {

					Organisation_Name_firstfiteroption();
					Job_Status_SecondFiter(2);

				} else {

				// 	System.out.println("Filter Overall Sales monthly Fiter Count =>" + FiteralredyApply.size());

				}

			}

			// Sales Month Wise Filter

			
			
		//	System.out.println("Dashletname "+Dashletname );
			
			// System.out.println("Findexistingvalue "+Findexistingvalue);
			
			
			   String 	SalesMonthWise="Sales Month Wise";

					if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(SalesMonthWise.replaceAll("\\d", "").trim()) ){

				List<WebElement> SalesMonthWiseFiteralredyApply = driver
						.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (SalesMonthWiseFiteralredyApply.size() == 0) {

					OrderDate_Filter(1,"currentyear");
					Job_Status_SecondFiter(2);
					Order_Status_filter(3);
					Account_Type_Filter(4);

//						
//						Job_Status_SecondFiter(1);
//						OrderDate_Filter(2);
//						Account_Type_Filter(3);
//						Order_Status_filter(4);
//						
//						

				} else {
				// 	System.out.println("-----------> " + SalesMonthWiseFiteralredyApply.size());

				}
			}
					
			

			// No of installation Filter
					
					String installationstr = "No of installation - Current month";
					if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(installationstr.replaceAll("\\d", "").trim())) {

				List<WebElement> installation = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (installation.size() == 0) {

					Appointment_Type_Filter(1);

				} else {

				// 	System.out.println("-----------> " + installation.size());

				}
			}

			// Product Sold by Qty - Monthly
                 String ProductSold ="Product Sold by Qty - Monthly";

                 if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(ProductSold.replaceAll("\\d", "").trim())) {
				List<WebElement> ProductSoldbyQty = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (ProductSoldbyQty.size() == 0) {

					OrderDate_Filter(1,"currentyear");
			// 		System.out.println("-----------> " + ProductSoldbyQty.size());
				} else {

			// 		System.out.println("-----------> " + ProductSoldbyQty.size());

				}
			}

			// Job Converted by Sales rep

            String 	JobConverted="Job Converted by Sales rep";

           if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(JobConverted.replaceAll("\\d", "").trim()) ){

				List<WebElement> JobConvertedbySales = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (JobConvertedbySales.size() == 0) {

					OrderDate_Filter(1,"currentyear");

				// 	System.out.println("-----------> " + JobConvertedbySales.size());
				} else {

				// 	System.out.println("-----------> " + JobConvertedbySales.size());

				}
			}

			// Sales
           
           
       	String  Salesstr="Sales";

		if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Salesstr.replaceAll("\\d", "").trim())) {
				List<WebElement> Sales = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

				if (Sales.size() == 0) {

					Job_Status_SecondFiter(1);

				// 	System.out.println("-----------> " + Sales.size());
				} else {

				// 	System.out.println("-----------> " + Sales.size());

				}
			}
		
		
		//
		
		

		String WorkinProgress = "Work in Progress";
		
		if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(WorkinProgress)) {

			List<WebElement> WorkinProgressfiter = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

			if (WorkinProgressfiter.size() == 0) {

				Appointment_Type_Filter(1);

			} else {

		// 		  testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" "+ installation.size());

			}
		}
		
		
		
		
		
		
		
		
		//---------------- accunting fITER
		
		
		
		// Revenue Yearly  Filter
		
					String Revenue_Yearly="Total cost vs Reveune Monthly";
							

							if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Revenue_Yearly)) {
					// 			Thread.sleep(4000);
								List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
								if (FiteralredyApply.size() == 0) {

									Job_Status_SecondFiter(1);

								} else {

									//   testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  FiteralredyApply.size());

								}

							}
					
							
							// 
							
							
		            String Total_cost_Reveune_Yearly="Total cost vs Reveune Yearly";
							

							if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Total_cost_Reveune_Yearly)) {
							// 	Thread.sleep(4000);
								List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
								if (FiteralredyApply.size() == 0) {

									Job_Status_SecondFiter(1);
									OrderDate_Filter(2,"currentyear");
								} else {

									//   testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  FiteralredyApply.size());

								}

							}
					
					
			// 		-- 		Revenue Yearly
		
//	
//
//					         String Total_Reveune_Yearly="Total cost vs Reveune Yearly";
//										
//										if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Total_Reveune_Yearly)) {
//											Thread.sleep(4000);
//											List<WebElement> FiteralredyApply = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));
//											if (FiteralredyApply.size() == 0) {
//
//												OrderDate_Filter(1) ;
//
//											} else {
//
//												//   testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" " +  FiteralredyApply.size());
//
//											}
//
//										}
//								
							String WorkingProgress = "Working in Progress";
							
							if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(WorkingProgress)) {

								List<WebElement> WorkinProgressfiter = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

								if (WorkinProgressfiter.size() == 0) {

                                OrderDate_Filter(1,"lastthreemonth");

								} else {

							// 		  testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" "+ installation.size());

								}
							}
						
							
	                     String WorkingProgress2 = "Work in Progress lastsixmonth";
							
							if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(WorkingProgress2)) {

								List<WebElement> WorkinProgressfiter = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

								if (WorkinProgressfiter.size() == 0) {

                                OrderDate_Filter(1,"lastsixmonth");

								} else {

							// 		  testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" "+ installation.size());

								}
							}
							
							
							
							
				// 			
							
							
							
							
		                     String Products = "Products scheduled to be manufactured";
								
								if (Dashletname.replaceAll("\\d", "").trim().equalsIgnoreCase(Products)) {

									List<WebElement> WorkinProgressfiter = driver.findElements(By.xpath("//*[@aria-haspopup='listbox']"));

									if (WorkinProgressfiter.size() == 0) {

                                Productname_filter(1);

									} else {

								// 		  testcase.log(Status.INFO, "The filter condition has already been added."+Dashletname+" "+ installation.size());

									}
								}
							
							
							
							
							

			// ******************************* End New Filter *********************************************

		// 	Thread.sleep(6000);
			testcase.log(Status.PASS, "Select The Aggregate Fields & Formatting options");
			
			wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashletForm));
		// 	Thread.sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.dashletForm));
			Dashboard_Object.dashletForm.click();
			testcase.log(Status.PASS, "successfully Save the dashlet ✅ " + Dashletname + "in the dashboard view");

		}

		
		
		
		//    Checking Dashlet Heading
		
		
		// Thread.sleep(3000);
		
	List  < WebElement >Dashletlist=	driver.findElements(By.xpath("//*[@class='dashboard-grid-item ng-star-inserted']//div[@class='ng-star-inserted']"));

		for( WebElement  eachwebelemnt:Dashletlist ) {
		String getthename=	     eachwebelemnt.getText();
		if(getthename.equalsIgnoreCase(Dashletname)) {
			testcase.log(Status.PASS, "✅ Dashlet Name Verification Done Names Match");
		     break;
		}else {
			
		}
			
		}
		
		
		
		
		
		
		
		
	}

	

	public static void dashletCreated_Salse(String Dashletname, String dashletdataoption, String grouping)
			throws Throwable {
		PageFactory.initElements(driver, Dashboard_Object.class);
		Thread.sleep(5000);
		Dashboard_Object.Add_Dashlet_button.click();

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.add_Dashlet_Popup));
		Thread.sleep(2000);
		Dashboard_Object.Existing_view.click();

		Thread.sleep(4000);
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.form_control));
		Select xAxisvalue = new Select(Dashboard_Object.form_control);
		action.moveToElement(Dashboard_Object.form_control).click().build().perform();
		xAxisvalue.selectByVisibleText(" Default View ");

		Dashboard_Object.dashlet_add.click();

		Dashboard_Object.Next_button.click();

		// Thread.sleep(5000);

		WebElement searchhh = driver.findElement(By.xpath("//*[@id='dashletForm']//input[@id='dashName']"));
		wait.until(ExpectedConditions.visibilityOf(searchhh));
		action.moveToElement(searchhh).build().perform();
		Thread.sleep(4000);
		searchhh.sendKeys(Dashletname);

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.aggregate_Fields));
		Dashboard_Object.aggregate_Fields.click();
		Thread.sleep(2000);
		WebElement Aggregate_Fields = driver.findElement(By.xpath("//select[@name='xAxisvalue']"));

		Select xAxis = new Select(Aggregate_Fields);

		xAxis.selectByValue(dashletdataoption); // Str2

		WebElement Heading = driver.findElement(By.xpath("//form[@id='dashletForm']//*[text()='Add Dashlet']"));

		action.moveToElement(Heading).click().build().perform();

		// Formatting options

		Thread.sleep(2000);

		try {
			Select group = new Select(Dashboard_Object.grouping);
			group.selectByValue(grouping);

		} catch (Exception e) {

		}

		Thread.sleep(4000);
		testcase.log(Status.PASS, "Select The Aggregate Fields & Formatting options");

		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashletForm));

		Dashboard_Object.dashletForm.click();

		testcase.log(Status.PASS, "successfully Save the dashlet in the dashboard view");

	}

	public static void Created_Dashboard(String type) throws Throwable {

		testcase = extents.createTest("Created " + type + " Dashboard View");
		PageFactory.initElements(driver, Dashboard_Object.class);
		// testcase.log(Status.PASS, "Enter the company name");
		Thread.sleep(2000);
		WebElement Heading3 = driver.findElement(By.xpath("//label[text()='Dashboard Views :']"));
		action.moveToElement(Heading3).click().build().perform();
		Thread.sleep(2000);
		Dashboard_Object.dashboard_Views_section.click();
		ArrayList<String> dashboardlist = new ArrayList<String>();
		List<WebElement> Dashboardlist = driver.findElements(By.xpath("//span[@class='custom_selected']"));
		for (WebElement eachElement : Dashboardlist) {
			String getvalue = eachElement.getText();
			dashboardlist.add(getvalue);
		}

		testcase.log(Status.PASS, " Existing Dashboard View List =  " + dashboardlist);
		Dashboard_Object.add_dashboard.click();
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.create_Dashboard));
		boolean Ceaatpopup = Dashboard_Object.create_Dashboard.isDisplayed();
		if (Ceaatpopup) {
			testcase.log(Status.PASS, "Create Dashboard Popup is Came");
		}
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.dashboardName));
		name = "" + type + "";
		Dashboard_Object.dashboardName.click();
		Dashboard_Object.dashboardName.sendKeys(name);
		DashboardviewName = name;
		Dashboard_Object.createDashboard_Save.click();
		testcase.log(Status.PASS, " 📊 Create " + type + " Dashboard View =✅ " + DashboardviewName);
		testcase.log(Status.PASS, "Enter The create Dashboard Save Button ");
		String headingggg = Dashboard_Object.heading_verifaied.getAttribute("value").trim();
		if (name.equalsIgnoreCase(headingggg)) {
			testcase.log(Status.PASS, "Create Dashboard Heading And Presnted Heading also Same");
		}
		Thread.sleep(2000);
		try {
			Dashboard_Object.Add_Dashlet_button.click();
			testcase.log(Status.PASS, "Enter teh Add Dashlet Button");
		} catch (Exception NoSuchElementException) {
			Dashboard_Object.dashboardName.clear();
			int randomNumber = (int) (Math.random() * 30) + 1;
			Dashboard_Object.dashboardName.sendKeys(name + randomNumber);
			DashboardviewName = name + randomNumber;
			wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.createDashboard_Save));
			testcase.log(Status.PASS, "Create Dashboard View = ✅  " + DashboardviewName + " 📊 ");
			testcase.log(Status.PASS,
					"Dashboard view name already exists. Change to a new name" + DashboardviewName + " 📊 ");
			action.moveToElement(Dashboard_Object.createDashboard_Save).doubleClick().build().perform();
			testcase.log(Status.PASS, "Create Dashboard Heading And Presnted Heading also Same");
			testcase.log(Status.PASS, "Enter teh Add Dashlet Button");
		}

	}

	// <----------------------------------------------------------Conditions Methods ------------------------------------------------------------------------------>

	public static void Organisation_Name_firstfiteroption() throws Throwable {
		PageFactory.initElements(driver, Dashboard_Object.class);

		String value = "Organisation Name";
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//i[@class='fa fa-plus filterbox'])")).click();

		

		
		wait.until(ExpectedConditions.visibilityOf(Dashboard_Object.filte_list1));
		
		wait.until(ExpectedConditions.elementToBeClickable(Dashboard_Object.filte_list1));
		Dashboard_Object.filte_list1.click();

// //span[@class='mat-tooltip-trigger ng-star-inserted']/following::*[1]
		WebElement Job_status = driver.findElement(By.xpath(
				"//*[text()='" + value + "']"));
		wait.until(ExpectedConditions.visibilityOf(Job_status));

		js.executeScript("arguments[0].scrollIntoView(true);", Job_status);

		action.moveToElement(Job_status).click().build().perform();

		Thread.sleep(2000);

		// Dashboard_Object.Select2;

		WebElement selectfiter = driver.findElement(By.xpath("(//*[contains(@id,'filtercon')])"));

		firstselect = new Select(selectfiter);
		firstselect.selectByValue("is");

		driver.findElement(By.xpath("(//*[@name='modules'])")).click();

		// Dashboard_Object. Select3.click();
		Thread.sleep(2000);
		Dashboard_Object.select_All.click();

		// Dashboard_Object. filterconditionstxt.click();

		WebElement Heading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));

		action.moveToElement(Heading).click().build().perform();

		Thread.sleep(3000);
		action.moveToElement(Heading).click().build().perform();

		testcase.log(Status.PASS, "New filter condition added successfully " + value.toUpperCase());
	}

	public static void Job_Status_SecondFiter(int position) throws Throwable {

		PageFactory.initElements(driver, Dashboard_Object.class);

		// 2 nd Fiter

		WebElement Fiterheading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));

		js.executeScript("arguments[0].scrollIntoView(true);", Fiterheading);

		String value2 = "Job Status";

		driver.findElement(By.xpath("(//i[@class='fa fa-plus filterbox'])")).click();

		// Dashboard_Object.filte_list2.click();

		driver.findElement(By
				.xpath("(//*[@class='visual_box ng-star-inserted']//div[@aria-haspopup='listbox'])[" + position + "]"))
				.click();

		Thread.sleep(4000);

		WebElement Job_status2 = driver.findElement(By.xpath(
				"//span[@class='text-truncate d-block ng-star-inserted']/following::*[1]//*[text()='" + value2 + "']"));
		wait.until(ExpectedConditions.visibilityOf(Job_status2));

		js.executeScript("arguments[0].scrollIntoView(true);", Job_status2);

		action.moveToElement(Job_status2).click().build().perform();

		Thread.sleep(2000);

		WebElement selectfiter2 = driver.findElement(By.xpath("((//*[contains(@id,'filtercon')]))[" + position + "]"));

		Select select02 = new Select(selectfiter2);
		select02.selectByValue("is");
		try {
			driver.findElement(By.xpath("(//*[@name='modules'])[" + position + "]")).click();
		} catch (NoSuchElementException e) {

			int num = position - 1;

			driver.findElement(By.xpath("(//*[@name='modules'])[" + num + "]")).click();
		}

		Thread.sleep(2000);
		try {
			
			// (//*[@id='moduleSelectFilert-panel']//*[normalize-space(.)='Invoiced'])[1]    or /*[normalize-space(text())='Invoiced']
		WebElement invoice = driver.findElement(By.xpath("(//*[@id='moduleSelectFilert-panel']//*[normalize-space(.)='Invoiced'])[1]"));
		js.executeScript("arguments[0].scrollIntoView(true);", invoice);
		invoice.click();
		
		}catch (Exception e) {
			
		}
		Thread.sleep(2000);

		WebElement Completed = driver.findElement(By.xpath("(//*[@id='moduleSelectFilert-panel']//*[normalize-space(.)='Completed'])[1]"));

		js.executeScript("arguments[0].scrollIntoView(true);", Completed);
		Thread.sleep(3000);
		
		Completed.click();

		WebElement Heading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));

		js.executeScript("arguments[0].scrollIntoView(true);", Heading);

		action.moveToElement(Heading).click().build().perform();

		Thread.sleep(1000);

		action.moveToElement(Heading).click().build().perform();

	
		testcase.log(Status.PASS, "New filter condition added successfully " + value2.toUpperCase());
	}

	// static int position=1;

	public static void OrderDate_Filter(int position ,String duration) throws Throwable {
	

		PageFactory.initElements(driver, Dashboard_Object.class);

		WebElement Fiterheading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));

		js.executeScript("arguments[0].scrollIntoView(true);", Fiterheading);

		String orderDate = "Order Date";

		driver.findElement(By.xpath("(//i[@class='fa fa-plus filterbox'])")).click();

		// Dashboard_Object.filte_list1.click();

		WebElement option1st = driver.findElement(By.xpath("(//div[@aria-haspopup='listbox'])[" + position + "]"));

		wait.until(ExpectedConditions.visibilityOf(option1st));

		js.executeScript("arguments[0].scrollIntoView(true);", option1st);

		action.moveToElement(option1st).click().sendKeys(orderDate).build().perform();

		// option1st.click();

		Thread.sleep(4000);

		WebElement orderDatefind = driver.findElement(
				By.xpath("//span[@class='text-truncate d-block ng-star-inserted' and text()='" + orderDate + "']"));
		wait.until(ExpectedConditions.visibilityOf(orderDatefind));

		js.executeScript("arguments[0].scrollIntoView(true);", orderDatefind);

		action.moveToElement(orderDatefind).click().build().perform();

		Thread.sleep(2000);

		WebElement Select3 = driver.findElement(By.xpath("(//*[contains(@id,'filtercon')])[" + position + "]"));

		Select select3 = new Select(Select3);
		select3.selectByValue(duration);

		testcase.log(Status.PASS, "New filter condition added successfully " + orderDate.toUpperCase());
	}

	public static void Order_Status_filter(int position) throws InterruptedException {
		PageFactory.initElements(driver, Dashboard_Object.class);

		String OrderStatus = "Order Status";

		WebElement Fiterheading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));

		js.executeScript("arguments[0].scrollIntoView(true);", Fiterheading);

		driver.findElement(By.xpath("(//i[@class='fa fa-plus filterbox'])")).click();

		WebElement option3st = driver.findElement(By.xpath("(//div[@aria-haspopup='listbox'])[" + position + "]"));

		wait.until(ExpectedConditions.visibilityOf(option3st));

		js.executeScript("arguments[0].scrollIntoView(true);", option3st);

		action.moveToElement(option3st).click().sendKeys(OrderStatus).build().perform();

		Thread.sleep(4000);

		WebElement orderDatefind = driver.findElement(
				By.xpath("//span[@class='text-truncate d-block ng-star-inserted' and text()='" + OrderStatus + "']"));
		wait.until(ExpectedConditions.visibilityOf(orderDatefind));

		js.executeScript("arguments[0].scrollIntoView(true);", orderDatefind);

		action.moveToElement(orderDatefind).click().build().perform();

		Thread.sleep(2000);

		WebElement Select3 = driver.findElement(By.xpath("(//*[contains(@id,'filtercon')])[" + position + "]"));

		Select select3 = new Select(Select3);
		select3.selectByValue("is");

		Thread.sleep(1000);

		try {
			driver.findElement(By.xpath("(//*[@name='modules'])[" + position + "]")).click();
		} catch (NoSuchElementException e) {

			int num = position - 1;

			driver.findElement(By.xpath("(//*[@name='modules'])[" + num + "]")).click();
		}

		Thread.sleep(1000);
		Dashboard_Object.select_All.click();

		Thread.sleep(1000);
		WebElement Heading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Heading);

		action.moveToElement(Heading).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(Heading).click().build().perform();
		testcase.log(Status.PASS, "New filter condition added successfully " + OrderStatus.toUpperCase());

	}
	
	
	
	
	

	public static void Account_Type_Filter(int position) throws InterruptedException {
		PageFactory.initElements(driver, Dashboard_Object.class);

		String AccountType = "Account Type";

		WebElement Fiterheading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));

		js.executeScript("arguments[0].scrollIntoView(true);", Fiterheading);

		driver.findElement(By.xpath("(//i[@class='fa fa-plus filterbox'])")).click();

		WebElement option3st = driver.findElement(By.xpath("(//div[@aria-haspopup='listbox'])[" + position + "]"));

		wait.until(ExpectedConditions.visibilityOf(option3st));

		js.executeScript("arguments[0].scrollIntoView(true);", option3st);

		action.moveToElement(option3st).click().sendKeys(AccountType).build().perform();

		Thread.sleep(4000);

		WebElement orderDatefind = driver.findElement(
				By.xpath("//span[@class='text-truncate d-block ng-star-inserted' and text()='" + AccountType + "']"));
		wait.until(ExpectedConditions.visibilityOf(orderDatefind));

		js.executeScript("arguments[0].scrollIntoView(true);", orderDatefind);

		action.moveToElement(orderDatefind).click().build().perform();

		Thread.sleep(2000);

		WebElement Select3 = driver.findElement(By.xpath("(//*[contains(@id,'filtercon')])[" + position + "]"));

		Select select3 = new Select(Select3);
		select3.selectByValue("is");

		Thread.sleep(1000);

		try {
			driver.findElement(By.xpath("(//*[@name='modules'])[" + position + "]")).click();
		} catch (NoSuchElementException e) {

			int num = position - 1;

			driver.findElement(By.xpath("(//*[@name='modules'])[" + num + "]")).click();
		}

		Thread.sleep(1000);
		Dashboard_Object.select_All.click();

		Thread.sleep(1000);
		WebElement Heading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Heading);

		action.moveToElement(Heading).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(Heading).click().build().perform();
		
		testcase.log(Status.PASS, "New filter condition added successfully " + AccountType.toUpperCase());

	}

	public static void Appointment_Type_Filter(int position) throws InterruptedException {
		PageFactory.initElements(driver, Dashboard_Object.class);

		String Appointmenttype = "Appointment Type";

		WebElement Fiterheading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));

		js.executeScript("arguments[0].scrollIntoView(true);", Fiterheading);

		driver.findElement(By.xpath("(//i[@class='fa fa-plus filterbox'])")).click();

		WebElement option3st = driver.findElement(By.xpath("(//div[@aria-haspopup='listbox'])[" + position + "]"));

		wait.until(ExpectedConditions.visibilityOf(option3st));

		js.executeScript("arguments[0].scrollIntoView(true);", option3st);

		action.moveToElement(option3st).click().sendKeys(Appointmenttype).build().perform();

		Thread.sleep(4000);

		WebElement orderDatefind = driver.findElement(
				By.xpath("//span[@class='text-truncate d-block ng-star-inserted' and text()='" + Appointmenttype + "']"));
		wait.until(ExpectedConditions.visibilityOf(orderDatefind));

		js.executeScript("arguments[0].scrollIntoView(true);", orderDatefind);

		action.moveToElement(orderDatefind).click().build().perform();

		Thread.sleep(2000);

		WebElement Select3 = driver.findElement(By.xpath("(//*[contains(@id,'filtercon')])[" + position + "]"));

		Select select3 = new Select(Select3);
		select3.selectByValue("is");

		Thread.sleep(1000);

		try {
			driver.findElement(By.xpath("(//*[@name='modules'])[" + position + "]")).click();
		} catch (NoSuchElementException e) {

			int num = position - 1;

			driver.findElement(By.xpath("(//*[@name='modules'])[" + num + "]")).click();
		}

		try {

			WebElement Installation = driver.findElement(By.xpath("//*[normalize-space(text())='Installation']"));
			Installation.click();
		} catch (Exception e) {
			Dashboard_Object.select_All.click();
		}

		Thread.sleep(1000);
		WebElement Heading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Heading);

		action.moveToElement(Heading).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(Heading).click().build().perform();
		
		testcase.log(Status.PASS, "New filter condition added successfully " + Appointmenttype.toUpperCase());

	}
	
	
	
	
	public static void Productname_filter(int position) throws InterruptedException {
		PageFactory.initElements(driver, Dashboard_Object.class);

		String ProductName = "Product Name";

		WebElement Fiterheading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));

		js.executeScript("arguments[0].scrollIntoView(true);", Fiterheading);

		driver.findElement(By.xpath("(//i[@class='fa fa-plus filterbox'])")).click();

		WebElement option3st = driver.findElement(By.xpath("(//div[@aria-haspopup='listbox'])[" + position + "]"));

		wait.until(ExpectedConditions.visibilityOf(option3st));

		js.executeScript("arguments[0].scrollIntoView(true);", option3st);

		action.moveToElement(option3st).click().sendKeys(ProductName).build().perform();

		Thread.sleep(4000);

		WebElement ProductNamefind = driver.findElement(
				By.xpath("//span[@class='text-truncate d-block ng-star-inserted' and text()='" + ProductName + "']"));
		wait.until(ExpectedConditions.visibilityOf(ProductNamefind));

		js.executeScript("arguments[0].scrollIntoView(true);", ProductNamefind);

		action.moveToElement(ProductNamefind).click().build().perform();

		Thread.sleep(2000);

		WebElement Select3 = driver.findElement(By.xpath("(//*[contains(@id,'filtercon')])[" + position + "]"));

		Select select3 = new Select(Select3);
		select3.selectByValue("is");

		Thread.sleep(1000);

		try {
			driver.findElement(By.xpath("(//*[@name='modules'])[" + position + "]")).click();
		} catch (NoSuchElementException e) {

			int num = position - 1;

			driver.findElement(By.xpath("(//*[@name='modules'])[" + num + "]")).click();
		}

		Thread.sleep(1000);
	// 	Dashboard_Object.select_All.click();   
		
		
		 List <WebElement>  Specific_product=   driver.findElements(By.xpath("//*[@class='mat-pseudo-checkbox mat-option-pseudo-checkbox ng-star-inserted']"));
		
		 for (int i = 1; i < Specific_product.size(); i++) {

			    if (i == 5) {
			        break;   // stop after 4 elements
			    }
			    Thread.sleep(2000);
			    Specific_product.get(i).click();
			    Thread.sleep(2000);
			}
		

		Thread.sleep(1000);
		WebElement Heading = driver.findElement(By.xpath("//h5[normalize-space()='Filter conditions']"));
		js.executeScript("arguments[0].scrollIntoView(true);", Heading);

		action.moveToElement(Heading).click().build().perform();
		Thread.sleep(1000);
		action.moveToElement(Heading).click().build().perform();
		testcase.log(Status.PASS, "New filter condition added successfully " + ProductName.toUpperCase());

	}
	
	
	
	
	
	
	
	public  static void dashboardExpanded () throws Throwable {
		
		PageFactory.initElements(driver, Dashboard_Object.class);
	     Thread.sleep(5000);
		 List <WebElement>   alldashlets=        driver.findElements(By.xpath("//*[@class='dashboard-grid-item ng-star-inserted']//div[@class='ng-star-inserted']"));
		
		for (WebElement eachname:alldashlets) {
			Thread.sleep(2000);
			String name= eachname.getText();
			System.out.println("===>"+name);
			Thread.sleep(1000);
		}
		 
		// 
		  Thread.sleep(5000);
		 List <WebElement>   alldashlets2=  driver.findElements(By.xpath("(//*[contains(@id, 'SeriesCollection')])[1]/following::*[contains(@id, 'Series') and contains(@id, 'Point')]"));
		
		 System.out.println(alldashlets2.size());
		 Thread.sleep(2000);
		 action.moveToElement( alldashlets2.get(50)).click().build().perform();
		 
		 
		 
		  Thread.sleep(8000);
	boolean Presented=	 Dashboard_Object. getting_heading.isDisplayed();
		 
		 
		 
if(Presented) {
	
	action.moveToElement(Dashboard_Object. totalrecord).click().build().perform();
	
	Thread.sleep(3000);

// String Count2 =	Dashboard_Object.totalrecordCont.getAttribute("value");
String Count =	Dashboard_Object.totalrecordCont.getText();
System.out.println("Count "+Count);

}
		 
driver.findElement(By.xpath("(//span//i[@class='fas fa-times'])[4]")).click();
		
	}
	
	
	
	
	
	
	
	
	
	
	

}
