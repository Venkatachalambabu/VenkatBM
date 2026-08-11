package Add_Shutter_product;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;

public class Operation_workroom extends New_Shutter_formsetup{
	public static Properties prop4;
	
	
	
	public static void Add_new_process() throws InterruptedException, IOException {
		PageFactory.initElements(driver,Add_product_pageobject.class);
		File f=new File("src//main//resources//Operation_workroom.properties");
		FileInputStream fis=new FileInputStream(f);
		prop4=new Properties();
		prop4.load(fis);
		Thread.sleep(3000);
		Add_product_pageobject.operation.click();
		Thread.sleep(2000);
		Add_product_pageobject.addnewprocess.click();
		Thread.sleep(2000);
		Add_product_pageobject.processname.sendKeys(prop4.getProperty("processname"));
		
		
		String processnamestring =prop4.getProperty("processname").replaceAll("[^0-9]", ""); 
		int nameInt = Integer.parseInt(processnamestring);
		nameInt++;
		String nameplus = prop4.getProperty("processname").replaceAll("[0-9]", "") + String.format("%02d", nameInt); 
	
		prop4.setProperty("processname", nameplus);
		
		Thread.sleep(1000);
		
		
		Add_product_pageobject.processcode.sendKeys(prop4.getProperty("processcode"));
		
		
		String processcodestring =prop4.getProperty("processcode").replaceAll("[^0-9]", ""); 
		int codeInt = Integer.parseInt(processcodestring);
		codeInt++; 
		String codeplus = prop4.getProperty("processcode").replaceAll("[0-9]", "") + String.format("%02d", codeInt); 
	
		
		prop4.setProperty("processcode", codeplus);
		testcase.log(Status.INFO, "enter the fabric code");
		
		
		
		Add_product_pageobject.processload.sendKeys(prop4.getProperty("processload"));
		
		Add_product_pageobject.processhasetime.click();
		Thread.sleep(2000);
		Add_product_pageobject.costbasedon.click();
		Thread.sleep(1000);
		Add_product_pageobject.timeperproduct.click();
		Thread.sleep(1000);
		Add_product_pageobject.timetextbox.sendKeys(prop4.getProperty("time"));
		
		Add_product_pageobject.timeperiod.click();
		Thread.sleep(1000);
		Add_product_pageobject.selecttimeperiod.click();
//		
//		Add_product_pageobject.pricehasecost.click();
//		Thread.sleep(2000);
//		Add_product_pageobject.pricehasecost.click();
		Thread.sleep(2000);
		Add_product_pageobject.cost.sendKeys(prop4.getProperty("cost"));
		
		Add_product_pageobject.processsave.click();
		Thread.sleep(3000);
		FileOutputStream outputStreamc = new FileOutputStream(f);
		 prop4.store(outputStreamc, prop4.getProperty(""));
		 outputStreamc.close();
		Add_product_pageobject.fieldandvaluetag.click();
	
	}
}
