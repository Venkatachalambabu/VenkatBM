package Setting_Modules;

import java.awt.Desktop.Action;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.Status;
import com.fasterxml.jackson.databind.node.BooleanNode;
import com.fasterxml.jackson.databind.node.ValueNode;

import Appointment_Module.New_Appointment_Page;
import Appointment_Module.New_Appointment_Page_Object;
import Appointment_Module.TestListener;
import Initilaizer.login_pageobject;
import Rework_Scnarios.Rework_Object;

public class Customized_Modules extends TestListener {

	static String ExistingLayout;

	static Actions action = new Actions(driver);

	static JavascriptExecutor js = (JavascriptExecutor) driver;

	static Set<String> names = new LinkedHashSet<>();

	public static void Customized_setting() throws InterruptedException {
		
		driver.navigate().to("https://blindmatrix.software/settings/customized-modules/4");
		Thread.sleep(7000);
		testcase = extents.createTest("Customized_setting");
		
//		driver.findElement(By.xpath("//*[text()=' Job default  ']")).click();
//		
//		Thread.sleep(7000);
//		
//		List<WebElement> text= driver.findElements(By.xpath("(//*[@id='formelement'])[2]//div[@class='cdk-drag ng-star-inserted']"));
//		
//		 Set<String> uniqueValues = new HashSet<>();
//		 
//		for(WebElement Each : text) {
//			Thread.sleep(4000);
//			String Valueeee= Each.getText().trim();
//		
//		// 	System.out.println("getText = "+Valueeee );
//			
//            if (!Valueeee.isEmpty()) {
//                uniqueValues.add(Valueeee);
//            }
//            
//		}
//		
//		 for (String val : uniqueValues) {
//	            System.out.println("Unique Value = " + val);
//	        }
//		
//	     driver.navigate().to("https://blindmatrix.software/job/add");
//		Thread.sleep(7000);
//		// input
//		
//	  
//  List <WebElement> TextboxFiled= driver.findElements(By.xpath("(//*[@class='company-innerwrapper ng-star-inserted'])[2]//input[@placeholder]"));
//  
//  Random random = new Random();
//  int num = random.nextInt(100);
//  
//  for(WebElement Eachtextbox:TextboxFiled) {
//	  
//	if(Eachtextbox.isEnabled()){
//      int Value =num+1;
//		Eachtextbox.sendKeys("Automation Testing"+Value);	
//	}  
//	num= num+1;
//  }
//  
//  List <WebElement> SelectFiled = driver.findElements(By.xpath("(//*[@class='company-innerwrapper ng-star-inserted'])[2]//select"));
//
//  for(WebElement eachselect:SelectFiled ) {
//	  if(eachselect.isSelected()) {
//		  System.out.println("@@@@@@@");
//		  Select Sc1= new Select(eachselect);
//		  Sc1.getFirstSelectedOption();
//	  }
//	  else {
//	     System.out.println("Alredy Values was Selected"); 
//	     Select Sc1= new Select(eachselect);
//		  Sc1.getFirstSelectedOption();
//	    
//	  }
//	  
//  }
  
  
  
	   
	   
		
		
		
		
		
//		PageFactory.initElements(driver, Customized_Modules_Objects.class);
//		Customized_Modules_Objects.Setting_icon.click();
//		testcase.log(Status.INFO, "Enter the Setting icon clicked ");
//		String targetUrl = "settings";
//		Set<String> allWindows = driver.getWindowHandles();
//		List<String> windowList = new ArrayList<>(allWindows);
//		for (String window : windowList) {
//			driver.switchTo().window(window);
//			String currentUrl = driver.getCurrentUrl();
//			if (currentUrl.contains(targetUrl)) {
//				System.out.println("Switched to window with URL: " + currentUrl);
//				testcase.log(Status.INFO, "Switched to window with URL:"  + currentUrl);
//				break;
//			}
//		}
//		testcase.log(Status.INFO, "Successfuly Switch to windows Setting Page" );
//		Customized_Modules_Objects.modules.click();
		
	}

	public static void Layoutsection() throws InterruptedException {
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
		ExistingLayout = "Automation Testing";
		Thread.sleep(7000);
		String layouyvalue = "";
		WebElement element = null;
		try {
			element = driver.findElement(
					By.xpath("//*[@ref='centerContainer']//span//a[contains(text(), 'Automation Testing')]"));
			layouyvalue = element.getText();

			System.out.println(layouyvalue + "  =  " + ExistingLayout);

		} catch (Exception e) {
			

		}
		Thread.sleep(3000);

		if (layouyvalue.trim().equalsIgnoreCase(ExistingLayout)) {
			System.out.println("Alredy Layout is there ");
			testcase.log(Status.PASS, "Alredy Layout is there "+layouyvalue );
			
			if(Customized_Modules_Objects.layout_defalt_switch_automation.isEnabled()) {
				System.out.println("It Alredy is enable");
				// Customized_Modules_Objects.layout_defalt_switch_automation.click();
			}else {
				Customized_Modules_Objects.layout_defalt_switch_automation.click();
			}
			testcase.log(Status.PASS, "Layout_defalt_switch Clicked" );
//			try {
//				Customized_Modules_Objects.layout_defalt_switch_automation.click();
//				testcase.log(Status.PASS, "Layout_defalt_switch Clicked" );
//			} catch (Exception e) {
//			}
			// try {
			Thread.sleep(7000);
			// action.moveToElement(element).click().build().perform();
			action.moveToElement(Customized_Modules_Objects.automationlayouttext).click().build().perform();
			// Customized_Modules_Objects.automationlayouttext.click();
			Thread.sleep(4000);
			getMandatoryField();
			System.out.println("SetValuee = " + names);
			testcase.log(Status.PASS, "Get Layout MandatoryFields"+ names);
			
			Thread.sleep(8000);
			List<WebElement> mandatoryField444 = driver.findElements(
					By.xpath("//*[contains(@style, 'border-left: 2px solid red')]//a[@id='dropdownMenuLink']"));
			mandatoryField444.get(mandatoryField444.size()-1).click();
			Thread.sleep(3000);
			Customized_Modules_Objects.Mandatory_field_lockicon.click();
			testcase.log(Status.PASS, " MandatoryFields Unlock Botton clicked");
			Thread.sleep(4000);
			List<WebElement> checkboxs = driver.findElements(By.xpath(
					" //div[@id='formelement']//*[contains(@style, 'border-left: 2px solid red')]//*[@class='dropdown-menu dropdown-menu-right show']//input[@class='ng-untouched ng-pristine ng-valid']"));
			System.out.println("checkboxs = " + checkboxs.size());
			for (int i = 0; i <= checkboxs.size() - 1; i++) {

				if (checkboxs.get(i).isSelected()) {
					System.out.println(i);
					testcase.log(Status.PASS, "Seclected Checkbox Count"+i);
					Thread.sleep(2000);
					checkboxs.get(i).click();
				} else {
					testcase.log(Status.PASS, "UnSeclected Checkbox Count"+i);
				}
			}
			Thread.sleep(4000);
			driver.findElement(By.xpath("//*[@class='modal-footer p-1']//button[@type='submit']")).click();
		} else {
			System.out.println("if not there created New Layout");
			testcase.log(Status.INFO, "Newly Created Layout ");
			Add_newLayout();
			try {
			
				if(Customized_Modules_Objects.layout_defalt_switch_automation.isEnabled()) {
					System.out.println("It Alredy is enable");
				//	Customized_Modules_Objects.layout_defalt_switch_automation.click();
				}else {
					Customized_Modules_Objects.layout_defalt_switch_automation.click();
				}
				testcase.log(Status.PASS, "Layout_defalt_switch Clicked" );
			} catch (Exception e) {
			}
		}

	}

	public static void Add_newLayout() throws InterruptedException {
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
	 	Thread.sleep(4000);
		Customized_Modules_Objects.layoutbutton.click();
		Thread.sleep(5000);
		Select sc = new Select(Customized_Modules_Objects.selectlayout);
		Thread.sleep(6000);
		try {
		sc.selectByVisibleText("Job default ");
		}catch (Exception e) {
			sc.selectByValue("1");
		}
		Customized_Modules_Objects.nextbutton.click();
		Thread.sleep(3000);
		Customized_Modules_Objects.layout_name.click();
		Customized_Modules_Objects.layout_name.sendKeys(ExistingLayout);
		Thread.sleep(3000);
		Customized_Modules_Objects.layout_save.click();
		testcase.log(Status.PASS, "Newly Created Layout");
	}

	static List<WebElement> mandatoryField;
	static String mandatoryFieldvalue;
	static int a;
	static List<WebElement> mandatoryFieldCount;

	public static void getMandatoryField() throws InterruptedException {
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
		mandatoryField = driver.findElements(
				By.xpath("(//*[contains(@style, 'border-left: 2px solid red')])//label[@class='ng-star-inserted']"));
		for (WebElement Each : mandatoryField) {
			mandatoryFieldvalue = Each.getText();
			names.add(mandatoryFieldvalue);
			mandatoryFieldCount = driver.findElements(
					By.xpath(" //*[contains(@style, 'border-left: 2px solid red')]//a[@id='dropdownMenuLink']"));
		}
		a = mandatoryFieldCount.size();
		System.out.println("mandatoryFieldCount =" + a);
		System.out.println(names);
	}

//	static List<WebElement> mandatoryField444;

	public static void unlockMandatory() throws InterruptedException {

		mandatoryFieldCount = driver.findElements(
				By.xpath(" //*[contains(@style, 'border-left: 2px solid red')]//a[@id='dropdownMenuLink']"));

		if (mandatoryFieldvalue.trim().equalsIgnoreCase("Last Name")) {

			System.out.println("It's not Unlock Skip This Filed");

		} else {
			js.executeScript("arguments[0].scrollIntoView(true);", mandatoryFieldCount);
			mandatoryFieldCount.get(mandatoryFieldCount.size()-1).click();

		}
	}

	public static void layout_unlockMandatoryAllfiled() throws InterruptedException {
		PageFactory.initElements(driver, Customized_Modules_Objects.class);

		for (int i = 0; i <= a; i++) {

			if (a == 1) {
				break;
			} else {
				Layoutsection();
			}
		}
		try {
			Thread.sleep(4000);
			Customized_Modules_Objects.Layout_cancel.click();
		} catch (Exception e) {
		}
	}

	public static void unlockMandatoryAllfiled() throws InterruptedException {
		List<WebElement> mandatoryField444 = driver.findElements(
				By.xpath("//*[contains(@style, 'border-left: 2px solid red')]//a[@id='dropdownMenuLink']"));
		mandatoryField444.get(mandatoryField444.size() - 1).click();
		Thread.sleep(3000);
		Customized_Modules_Objects.Mandatory_field_lockicon.click();
		Thread.sleep(3000);
		List<WebElement> checkboxs = driver.findElements(By.xpath(
				" //div[@id='formelement']//*[contains(@style, 'border-left: 2px solid red')]//*[@class='dropdown-menu dropdown-menu-right show']//input[@class='ng-untouched ng-pristine ng-valid']"));
		System.out.println("checkboxs = " + checkboxs.size());
		for (int i = 0; i <= checkboxs.size() - 1; i++) {

			if (checkboxs.get(i).isSelected()) {
				Thread.sleep(2000);
				checkboxs.get(i).click();
			} else {
				break;
			}
		}
		Thread.sleep(4000);

	}

	
	static String renamefiledds="";
	public static void Layoutfiled_Settings() throws InterruptedException {
		PageFactory.initElements(driver, Customized_Modules_Objects.class);
		Thread.sleep(3000);
		Customized_Modules_Objects.automationlayouttext.click();
		Thread.sleep(6000);
		Customized_Modules_Objects.add_new_section.click();
		testcase.log(Status.PASS, "Click add_new_section");
		Thread.sleep(3000);
		js.executeScript("arguments[0].scrollIntoView(true);", Customized_Modules_Objects.additional_filed_section);

		Customized_Modules_Objects.filed_edit.click();
		testcase.log(Status.PASS, "Click filed_edit");
		Thread.sleep(3000);

		Customized_Modules_Objects.renameaddfiled.clear();
		String nameoffiled = "Automation Testing";

		Customized_Modules_Objects.renameaddfiled.sendKeys(nameoffiled);
		
		testcase.log(Status.PASS, "Filed was Created RenameChanged");
		Thread.sleep(3000);
		Customized_Modules_Objects.Saveeebtn.click();
	
		
		String Addnewfiled2 = "";
	   List<String> filedswithnumber = new ArrayList<String>();
	   
	   List<String> filedswithounumber = new ArrayList<String>();
	   
	   
		try {

			WebElement mandatoryerror = driver
					.findElement(By.xpath("//span[@class='mandatory' and contains(text(), 'Form name')]"));
			if (mandatoryerror.isDisplayed()) {
				Random rand = new Random();
				int randomNumber = rand.nextInt(100);
				
				 renamefiledds="Testing" + randomNumber +"";
				
				System.out.println("renamefiledds====>"+renamefiledds);
				
				Customized_Modules_Objects.renameaddfiled.clear();
				Customized_Modules_Objects.renameaddfiled.sendKeys(renamefiledds);
				Customized_Modules_Objects.Saveeebtn.click();
				Thread.sleep(2000);
				js.executeScript("arguments[0].scrollIntoView(true);", Customized_Modules_Objects.Contact_Info);
			    action.doubleClick().build().perform();
				Thread.sleep(3000);
				List<WebElement> scroldown1=driver.findElements(By.xpath("//*[@class='applicationtitle']"));
				Thread.sleep(3000);
				//  js.executeScript("arguments[0].scrollIntoView(false);",scroldown1.size()-1);
				WebElement scrooldownn=scroldown1.get(scroldown1.size()-1);
				js.executeScript("arguments[0].scrollIntoView(true);",scrooldownn);
				Thread.sleep(3000);
				
			} }catch (Exception e) {
				Thread.sleep(3000);
				js.executeScript("arguments[0].scrollIntoView(true);", Customized_Modules_Objects.Contact_Info);
				action.doubleClick().build().perform();
				Thread.sleep(3000);
				List<WebElement> scroldown=driver.findElements(By.xpath("//*[@class='applicationtitle']"));
				Thread.sleep(3000);
				WebElement scrooldown=scroldown.get(scroldown.size()-1);
				js.executeScript("arguments[0].scrollIntoView(true);",scrooldown);
				Thread.sleep(2000);

			}
				Customized_Modules_Objects.new_fileds.click();
				WebElement SOURCE = driver.findElement(By.xpath("//*[text()=' Percentage ']"));
			// 	WebElement Drop = driver.findElement(By.xpath("//div[@id=\"week-5\"]"));
		     	List<WebElement> Drop1 = driver.findElements(By.xpath("//div[contains(@id, 'week-')]"));
		    	WebElement Drop=Drop1.get(Drop1.size()-1);
				action.clickAndHold(SOURCE).build().perform();
				Thread.sleep(2000);
				action.moveToElement(Drop).build().perform();
				action.moveToElement(Drop).pause(7000).release().build().perform();
				Thread.sleep(5000);
				testcase.log(Status.INFO, "First Filed Add in You Job Page Section 'Percentage'");
				WebElement SOURCE1 = driver.findElement(By.xpath("//*[text()=' Phone ']"));
				action.clickAndHold(SOURCE1).build().perform();
				Thread.sleep(2000);
				action.moveToElement(Drop).build().perform();
				action.moveToElement(Drop).pause(7000).release().build().perform();
				testcase.log(Status.INFO, "Second Filed Add in You Job Page Section 'Phone'");
				Thread.sleep(5000);
				WebElement SOURCE2 = driver.findElement(By.xpath("//*[text()=' Check Box ']"));
				action.clickAndHold(SOURCE2).build().perform();
				Thread.sleep(2000);
				action.moveToElement(Drop).build().perform();
				action.moveToElement(Drop).pause(7000).release().build().perform();
				Thread.sleep(5000);
				testcase.log(Status.INFO, "Second Filed Add in You Job Page Section 'Check Box'");
				List<WebElement> getname = driver
						.findElements(By.xpath("//div[@id='week-4']//label[@class='ng-star-inserted']"));
				Thread.sleep(3000);
				for (WebElement each : getname) {
					Thread.sleep(3000);
					Addnewfiled2 = each.getText();
					if (Addnewfiled2.matches(".*\\d.*")) {
						System.out.println("Valid (contains number): " + Addnewfiled2);
						testcase.log(Status.INFO, "You Added Filed Add in You Job Page Section"+ Addnewfiled2);
						filedswithnumber.add(Addnewfiled2);
					} else {
						System.out.println("Skipped (no number): " + Addnewfiled2);
						testcase.log(Status.INFO, "You Added Filed Add in You Job Page Section"+ Addnewfiled2);
						filedswithounumber.add(Addnewfiled2);
					}
				}
				System.out.println("valeeess--->" + filedswithnumber);
				
				testcase.log(Status.INFO, "You Added in Layout page in fields Name "+filedswithnumber);

				Thread.sleep(5000);

				driver.findElement(By.xpath("//*[@class=\"modal-footer p-1\"]//button[@type=\"submit\"]")).click();

			
		try {
			
			
			if(Customized_Modules_Objects.layout_defalt_switch_automation.isEnabled()) {
				System.out.println("It Alredy is enable");
			// 	Customized_Modules_Objects.layout_defalt_switch_automation.click();
			}else {
				Customized_Modules_Objects.layout_defalt_switch_automation.click();
			}
			
		}catch (Exception e) {
			// TODO: handle exception
		}

		Thread.sleep(12000);
		Customized_Modules_Objects.plusicon.click();
		testcase.log(Status.INFO, "Cliked plus icon ");
		Thread.sleep(3000);
		Customized_Modules_Objects.jobbutton.click();
		testcase.log(Status.INFO, "Cliked Job icon ");
		Thread.sleep(8000);
		try {
		
		String valueee = "//p[@class='tab-title bg_title' and text()='" + renamefiledds + "']";
		WebElement jobpagefiledverify = driver.findElement(By.xpath(valueee));

		if(jobpagefiledverify.isDisplayed()) {
			js.executeScript("arguments[0].scrollIntoView(true);", jobpagefiledverify);
		}else {

		}
		
		}catch (Exception e) {
			try {
		List<WebElement> scrollyoufiled=	driver.findElements(By.xpath("//*[@class='tab-title bg_title']"));
		js.executeScript("arguments[0].scrollIntoView(true);", scrollyoufiled.get(scrollyoufiled.size()-1));
		System.out.println(renamefiledds);
		for(int i=0;i<filedswithounumber.size()-1;i++) {
		WebElement jobpageverify11=	driver.findElement(By.xpath("//*[@class='form-group row justify-content-center mt-2 multiple_order']//*[text()='"+filedswithounumber.get(i)+"']"));
		if(jobpageverify11.isDisplayed()){
			js.executeScript("arguments[0].scrollIntoView(true);", jobpageverify11);
			System.out.println(filedswithounumber.get(i)+"Its Veriflied in JOB Page");
			testcase.log(Status.PASS, "Its Veriflied in JOB Page"+filedswithounumber.get(i));
	}
		}
		
		
		}catch (Exception e2) {
			System.out.println(renamefiledds);
			for(int i=0;i<filedswithnumber.size()-1;i++) {
			WebElement jobpageverify11=	driver.findElement(By.xpath("//*[@class=\"form-group row justify-content-center mt-2 multiple_order\"]//*[text()='"+filedswithnumber.get(i)+"']"));
			if(jobpageverify11.isDisplayed()){
				js.executeScript("arguments[0].scrollIntoView(true);", jobpageverify11);
				System.out.println(filedswithnumber.get(i)+"Its Veriflied in JOB Page");
				testcase.log(Status.PASS, "Its Veriflied in JOB Page"+filedswithnumber.get(i));
		}}
		
	}
		}	

	}

}
