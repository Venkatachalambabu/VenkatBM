package Add_customer_scenario;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.ITestContext;

import com.aventstack.extentreports.Status;

import Initilaizer.ConfigReader;
import Initilaizer.login_the_page;

public class Customer_info_comparison extends Add_customer_info {
	public static List<String> contactinfo2 = new ArrayList<String>();
	public static List<String> contactinfoinput = new ArrayList<String>();

	public static void get_the_customer_info() throws InterruptedException, IOException {
		PageFactory.initElements(driver, Contact_comparison_info_pageobject.class);
		Thread.sleep(4000);
		testcase = extents.createTest("Get_the_customer_info and compare given details agains showing");

		File f = new File("src//main//resources//Add_conatct2.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop4 = new Properties();
		prop4.load(fis);

		try {
			Thread.sleep(2000);
			Contact_comparison_info_pageobject.Slectsalutation.click();
		} catch (Throwable e) {
			try {
				Contact_comparison_info_pageobject.selectlastname.click();
			} catch (Exception e2) {
//			PageFactory.initElements(driver,Add_Customer_pageobject.class);
//			Add_Customer_pageobject.address1.sendKeys(prop4.getProperty("address"));
//			String addressstring = prop4.getProperty("address").replaceAll("[^0-9]", "");
//			int addressInt = Integer.parseInt(addressstring);
//			addressInt++;
//			String addressplus = prop4.getProperty("address").replaceAll("[0-9]", "") + String.format("%02d", addressInt);
//			prop4.setProperty("address", addressplus);
//			Add_Customer_pageobject.savebtn.click();
//			Thread.sleep(4000);
//			Actions actions=new Actions(driver);
//			actions.moveToElement(Contact_comparison_info_pageobject.selectlastname).click(Contact_comparison_info_pageobject.selectlastname).build().perform();

			}

		}

		FileOutputStream outputStream2 = new FileOutputStream(f);
		prop4.store(outputStream2, prop4.getProperty(""));
		outputStream2.close();
		testcase.log(Status.INFO, "Select company to view the contact details");

		Thread.sleep(8000);
		contactinfo2.add(Contact_comparison_info_pageobject.selectedlayout.getText());
		contactinfo2.add(Contact_comparison_info_pageobject.companyname.getAttribute("value"));

		contactinfo2.add(Contact_comparison_info_pageobject.firstname.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.lastname.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.phone.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.mobile.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.email.getAttribute("value"));
//	contactinfo2.add(Contact_comparison_info_pageobject.role.getText());

		contactinfo2.add(Contact_comparison_info_pageobject.address1.getAttribute("value"));

		contactinfo2.add(Contact_comparison_info_pageobject.address2.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.city.getAttribute("value"));

		try {
			contactinfo2.add(Contact_comparison_info_pageobject.state.getAttribute("value").trim());

		} catch (Throwable e) {
			contactinfo2.add(Contact_comparison_info_pageobject.stateselect.getText().trim());
		}

		contactinfo2.add(Contact_comparison_info_pageobject.zipcode.getAttribute("value"));

		testcase.log(Status.INFO, "get the infomation" + contactinfo2);

//	String companynamestring = prop4.getProperty("companyname").replaceAll("[^0-9]", "");
//	int companynameInt = Integer.parseInt(companynamestring);
//	companynameInt--;
//	String companyname = prop4.getProperty("companyname").replaceAll("[0-9]", "") + String.format("%02d", companynameInt);

		String firstnamestring = prop4.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt--;
		String firstname = prop4.getProperty("firstname").replaceAll("[0-9]", "") + String.format("%02d", firstnameInt);

		String lastnamestring = prop4.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt--;
		String lastname = prop4.getProperty("lastname").replaceAll("[0-9]", "") + String.format("%02d", lastnameInt);

		contactinfoinput.add(propertyfile().getProperty("layout"));
		contactinfoinput.add(prop4.getProperty("companyname").substring(0, 1).toUpperCase()
				+ (prop4.getProperty("companyname").substring(1)));
		contactinfoinput.add(firstname.substring(0, 1).toUpperCase() + (firstname.substring(1)));
		contactinfoinput.add(lastname.substring(0, 1).toUpperCase() + (lastname.substring(1)));
		contactinfoinput.add(propertyfile().getProperty("phoneno"));
		contactinfoinput.add(propertyfile().getProperty("mobileno"));
		contactinfoinput.add(propertyfile().getProperty("email"));
//	contactinfoinput.add((propertyfile().getProperty("role").substring(0, 1).toUpperCase())+((propertyfile().getProperty("role").substring(1))));
		contactinfoinput.add(propertyfile().getProperty("address1zip"));
		contactinfoinput.add(propertyfile().getProperty("address2zip"));
		contactinfoinput.add(propertyfile().getProperty("cityzip"));
		contactinfoinput.add(propertyfile().getProperty("state").trim());
		contactinfoinput.add(propertyfile().getProperty("zipcode"));

		testcase.log(Status.INFO, "get the infomation from property file" + contactinfoinput);

		int x = contactinfoinput.size();
		for (int i = 0; i <= x - 1; i++) {
			if (contactinfoinput.get(i).equalsIgnoreCase(contactinfo2.get(i))) {

				testcase.log(Status.PASS, contactinfoinput.get(i) + "----" + contactinfo2.get(i));
			} else {

				testcase.log(Status.FAIL, "not matched" + contactinfoinput.get(i) + "----" + contactinfo2.get(i));
			}
		}
		Thread.sleep(2000);

		Contact_comparison_info_pageobject.closeeditconatct.click();

		testcase.log(Status.INFO, "navigate to back ");

	}

	// edit contact from three dot
	public static void Edit_contact_from_threedot() throws Exception {
		PageFactory.initElements(driver, Add_Customer_pageobject.class);

		testcase = extents.createTest("Edit contact from three dot");

		File f = new File("src//main//resources//Add_conatct2.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop4 = new Properties();
		prop4.load(fis);

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.Commonfirstcolumn));

		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.threedot));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.threedot)).click();
		testcase.log(Status.PASS, "click the three dot to view the contact");
		wait.until(ExpectedConditions.visibilityOf(Add_Customer_pageobject.threedoteditbtn));
		wait.until(ExpectedConditions.elementToBeClickable(Add_Customer_pageobject.threedoteditbtn)).click();

		testcase.log(Status.PASS, "click the edit contact button to edit the contact");

		Thread.sleep(8000);
		contactinfo2.add(Contact_comparison_info_pageobject.selectedlayout.getText());
		contactinfo2.add(Contact_comparison_info_pageobject.companyname.getAttribute("value"));

		contactinfo2.add(Contact_comparison_info_pageobject.firstname.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.lastname.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.phone.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.mobile.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.email.getAttribute("value"));
//			contactinfo2.add(Contact_comparison_info_pageobject.role.getText());

		contactinfo2.add(Contact_comparison_info_pageobject.address1.getAttribute("value"));

		contactinfo2.add(Contact_comparison_info_pageobject.address2.getAttribute("value"));
		contactinfo2.add(Contact_comparison_info_pageobject.city.getAttribute("value"));

		try {
			contactinfo2.add(Contact_comparison_info_pageobject.state.getAttribute("value").trim());

		} catch (Throwable e) {
			contactinfo2.add(Contact_comparison_info_pageobject.stateselect.getText().trim());
		}

		contactinfo2.add(Contact_comparison_info_pageobject.zipcode.getAttribute("value"));

		testcase.log(Status.INFO, "get the infomation" + contactinfo2);

//			String companynamestring = prop4.getProperty("companyname").replaceAll("[^0-9]", "");
//			int companynameInt = Integer.parseInt(companynamestring);
//			companynameInt--;
//			String companyname = prop4.getProperty("companyname").replaceAll("[0-9]", "") + String.format("%02d", companynameInt);

		String firstnamestring = prop4.getProperty("firstname").replaceAll("[^0-9]", "");
		int firstnameInt = Integer.parseInt(firstnamestring);
		firstnameInt--;
		String firstname = prop4.getProperty("firstname").replaceAll("[0-9]", "") + String.format("%02d", firstnameInt);

		String lastnamestring = prop4.getProperty("lastname").replaceAll("[^0-9]", "");
		int lastnameInt = Integer.parseInt(lastnamestring);
		lastnameInt--;
		String lastname = prop4.getProperty("lastname").replaceAll("[0-9]", "") + String.format("%02d", lastnameInt);

		contactinfoinput.add(propertyfile().getProperty("layout"));
		contactinfoinput.add(prop4.getProperty("companyname").substring(0, 1).toUpperCase()
				+ (prop4.getProperty("companyname").substring(1)));
		contactinfoinput.add(firstname.substring(0, 1).toUpperCase() + (firstname.substring(1)));
		contactinfoinput.add(lastname.substring(0, 1).toUpperCase() + (lastname.substring(1)));
		contactinfoinput.add(propertyfile().getProperty("phoneno"));
		contactinfoinput.add(propertyfile().getProperty("mobileno"));
		contactinfoinput.add(propertyfile().getProperty("email"));
//			contactinfoinput.add((propertyfile().getProperty("role").substring(0, 1).toUpperCase())+((propertyfile().getProperty("role").substring(1))));
		contactinfoinput.add(propertyfile().getProperty("address1zip"));
		contactinfoinput.add(propertyfile().getProperty("address2zip"));
		contactinfoinput.add(propertyfile().getProperty("cityzip"));
		contactinfoinput.add(propertyfile().getProperty("state").trim());
		contactinfoinput.add(propertyfile().getProperty("zipcode"));

		testcase.log(Status.INFO, "get the infomation from property file" + contactinfoinput);

		int x = contactinfoinput.size();
		for (int i = 0; i <= x - 1; i++) {
			if (contactinfoinput.get(i).equalsIgnoreCase(contactinfo2.get(i))) {

				testcase.log(Status.PASS, contactinfoinput.get(i) + "----" + contactinfo2.get(i));
			} else {

				testcase.log(Status.FAIL, "not matched" + contactinfoinput.get(i) + "----" + contactinfo2.get(i));
			}
		}
		Thread.sleep(2000);

		Contact_comparison_info_pageobject.closeeditconatct.click();

		testcase.log(Status.INFO, "navigate to back ");

	}

}
