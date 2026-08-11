package Initilaizer;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
//import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Job_form.Ordering_page2_new;

//import Add_customer_scenario.Account_pageobject;
//import Steps_Execution.Executions;

//import Exits_Customer_page.Exits_customer_pageobject;

public class login_the_page {
	public static WebDriver driver;
	public static ExtentReports extents;
	public static ExtentSparkReporter htmlReporter;
	public static ExtentTest testcase;
	public static WebDriverWait wait;
	public static ExtentTest subSection; // subheading (section)

	public static Properties propertyfile() throws IOException {
		File f = new File("src//main//resources//Login_credentials.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop = new Properties();
		prop.load(fis);
		return prop;
	}

	protected static String formattedDateTime;

	public static String captureScreenshot(WebDriver driver, String screenshotName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		String path = System.getProperty("user.dir") + "/screenshots/" + screenshotName + ".png";
		File dest = new File(path);
		FileUtils.copyFile(src, dest);
		return path;

	}

//	public static void login_the_application(ITestContext context)
//			throws IOException, InterruptedException, SQLException, ClassNotFoundException {
//
//		PageFactory.initElements(driver, login_pageobject.class);
//
//		testcase = extents.createTest("Login the page with valid values");
//
//		testcase.log(Status.PASS, "URL :" + driver.getCurrentUrl() + "");
//
//		LocalDateTime now = LocalDateTime.now();
//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy h:mm a", Locale.ENGLISH);
//		formattedDateTime = now.format(formatter);
//		testcase.log(Status.PASS, "Start Time :" + formattedDateTime + "");
//
//		login_pageobject.companyname.sendKeys(propertyfile().getProperty("companynamelogin"));
//
//		testcase.log(Status.PASS, "Enter the company name");
//
//		login_pageobject.username.sendKeys(propertyfile().getProperty("usenamelogin"));
//
//		testcase.log(Status.PASS, "Enter the user name");
//
//		login_pageobject.password.sendKeys(propertyfile().getProperty("passwordlogin"));
//
//		login_pageobject.loginbutton.click();
//
//		testcase.log(Status.PASS, "Click the login Button");
//
//		// Capture screenshot after login
////		String screenshotPath = captureScreenshot(driver, "Login Successful");
////		testcase.pass("Login successful", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
//		testcase.log(Status.PASS, "Click the login Button");
//		captureToastAndScreenshot("Login_Successfully_Added");
//		Thread.sleep(3000);
//
//	}

	public static boolean captureToastAndScreenshot(String screenshotName) throws InterruptedException {

		String toastTitle = null;
		String toastMessage = null;
		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));

			Thread.sleep(1000);

			WebElement titleEl = shortWait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Success']")));
			toastTitle = titleEl.getText();

			try {
				toastMessage = driver.findElement(By.xpath("//*[text()='Success']/following-sibling::p[1]")).getText();
				System.out.println(toastMessage);
			} catch (Exception ignore) {
				toastMessage = "";
			}
			String screenshotPath = captureScreenshot(driver, screenshotName);
			testcase.pass(screenshotName, MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
			testcase.log(Status.PASS,
					"Toast message displayed : " + toastTitle + (toastMessage.isEmpty() ? "" : (" - " + toastMessage)));
			return true;
		} catch (Exception e) {
			testcase.log(Status.WARNING, screenshotName + " success toast not detected.");
			return false;
		}

	}

	public static Statement statement(ITestContext context) throws Exception {
		// Reuses the same single connection every time
		return DBConnectionManager.getConnection(context).createStatement();
	}

	public static void login_the_application(ITestContext context) throws Exception {
		PageFactory.initElements(driver, login_pageobject.class);
		testcase = extents.createTest("Login the page with valid values");
		testcase.log(Status.PASS, "URL :" + driver.getCurrentUrl() + "");
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy h:mm a", Locale.ENGLISH);
		formattedDateTime = now.format(formatter);
		testcase.log(Status.PASS, "Start Time :" + formattedDateTime + "");
		login_pageobject.companyname.sendKeys(context.getAttribute("companyname").toString());
		testcase.log(Status.PASS, "Enter the company name");
		login_pageobject.username.sendKeys(context.getAttribute("username").toString());
		testcase.log(Status.PASS, "Enter the user name");
		String env = ConfigReader.get("environment").toUpperCase();

//		switch (env) {
//		case "LIVE": 
		ResultSet rs2 = statement(context)

				.executeQuery("SELECT username, password FROM bm_users WHERE username = '"
						+ context.getAttribute("username").toString() + "'");
		String dppassword2 = "";
		if (rs2.next()) {
			String user = rs2.getString("username");
			dppassword2 = rs2.getString("password");
			System.out.println("Username: " + user);
			System.out.println("Password: " + dppassword2);
		} else {
			System.out.println("No user found with username 'admin'");
		}
		ResultSet rsuser = statement(context)
				.executeQuery("SELECT username, password " + "FROM bm_users " + "WHERE userid = 2 " + "AND active=0 ");
		while (rsuser.next()) {
			String username = rsuser.getString("username");
			String password = rsuser.getString("password");

			File fileuser = new File("src\\main\\resources\\userandpassword.properties");
			FileInputStream fs1 = new FileInputStream(fileuser);
			Properties propsuser = new Properties();
			propsuser.load(fs1);
			propsuser.setProperty("username", username);
			propsuser.setProperty("password", password);
			FileOutputStream fos1 = new FileOutputStream(fileuser);
			propsuser.store(fos1, propsuser.getProperty(""));
			fos1.close();
		}

		login_pageobject.password.sendKeys(dppassword2);

		// login_pageobject.password.sendKeys(propertyfile().getProperty("passwordlogin"));

		login_pageobject.loginbutton.click();

		testcase.log(Status.PASS, "Click the login Button");
		
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(login_pageobject.emailid));
		
		
		if (login_pageobject.getverificationcode.isEnabled()) {
			
			testcase.log(Status.FAIL, "Get verification code button is enabled, before mailid enter");
		} else {
			testcase.log(Status.PASS, "Get verification code button is not enabled, before enter mailid");
		}
		
		String mailid = "santhoshmano@";
		
		login_pageobject.emailid.sendKeys(mailid);
		testcase.log(Status.PASS, "Enter the mail id");
		Thread.sleep(1000);
		if (login_pageobject.getverificationcode.isEnabled()) {
			testcase.log(Status.PASS, "Get verification code button is enabled, after mailid enter");
		} else {
			testcase.log(Status.FAIL, "Get verification code button is not enabled, after mailid enter");
		}
		
		
		login_pageobject.getverificationcode.click();
		Thread.sleep(1000);
		testcase.log(Status.PASS, "Click the get verification code button");
		wait.until(ExpectedConditions.visibilityOf(login_pageobject.maillabel));
		String maillabel = login_pageobject.maillabel.getText();
		
		if(maillabel.equals(mailid+"blindmatrix.com")) {
			testcase.log(Status.PASS, "Mail label is displayed with correct mail id");
			System.out.println("Expected: "+mailid+"blindmatrix.com"+" Actual: "+maillabel);
		} else {
			testcase.log(Status.FAIL, "Mail label is not displayed with correct mail id"+"Expected: "+mailid+"blindmatrix.com"+" Actual: "+maillabel);
		}
		
		
		String verificationCode = "";
		
		ResultSet rsverification = statement(context).executeQuery("SELECT log_admin_otp_code FROM bm_user_logger_details ORDER BY logid DESC LIMIT 1;");
		
		while (rsverification.next()) {
			verificationCode = rsverification.getString("log_admin_otp_code");
			System.out.println("Verification Code: " + verificationCode);
		}
		testcase.log(Status.PASS, "Fetch the OTP from database");
		// Locate all OTP input boxes
		List<WebElement> otpBoxes = driver.findElements(
		    By.xpath("//input[contains(@class,'otp-input')]")
		);


		// Wait until boxes are loaded
		wait.until(ExpectedConditions.visibilityOfAllElements(otpBoxes));


		// Enter OTP digit by digit
		for (int i = 0; i < verificationCode.length(); i++) {
		    otpBoxes.get(i).sendKeys(String.valueOf(verificationCode.charAt(i)));
		}
		testcase.log(Status.PASS, "Enter the OTP in the input fields");
	
		testcase.log(Status.PASS, "OTP Entered", MediaEntityBuilder.createScreenCaptureFromPath(captureScreenshot(driver, "OTP_Entered")).build());
		login_pageobject.verifylogin.click();
		
		testcase.log(Status.PASS, "Click the verify & login button");

		String dateformat = "";

		ResultSet rsAppSetup = statement(context).executeQuery("SELECT as_dateFormat " + "FROM bm_applicationSetup");

		while (rsAppSetup.next()) {
			dateformat = rsAppSetup.getString("as_dateFormat");
		}

		File file = new File("src\\main\\resources\\SQL_Tables\\Application_setup.properties");

		Properties props = new Properties();

		props.setProperty("dateformat", dateformat);

		String url = driver.getCurrentUrl();
		if (url.contains("testingsource")) {
			props.setProperty("environment", "Testingsource");
		} else if (url.contains("finaltesting")) {
			props.setProperty("environment", "Finaltesting");
		} else if (url.contains("blindmatrix.software")) {
			props.setProperty("environment", "Live");
		} else {
			props.setProperty("environment", "Dev source");
		}

		OutputStream output = new FileOutputStream(file);
		props.store(output, "Auto-generated application setup details"); 

	}

	public static void fetch_product_details(ITestContext context) throws Exception {

		// Select product id and category from database and store in properties file

		String env = ConfigReader.get("environment").toUpperCase();
		String productname = null;
		switch (env) {
		case "LIVE":
			productname = context.getAttribute("productname").toString();
			break;

		case "TEST":

			productname = context.getAttribute("productname").toString();
			break;

		case "LOCAL":
			productname = context.getAttribute("productname").toString();
			break;

		default:
			throw new Exception("Invalid environment in config.properties");
		}

		ResultSet rs2 = statement(context).executeQuery(
				"SELECT pi_productid , pi_category , pi_productgroup , pi_costpricecomesfrom FROM bm_productInfo WHERE pi_productname = '"
						+ productname + "'");

		String productId = null;
		String productcategory = null;
		String productgroup = null;
		String costpricecomesfrom = null;

		if (rs2.next()) {
			productId = rs2.getString("pi_productid");
			productcategory = rs2.getString("pi_category");
			productgroup = rs2.getString("pi_productgroup");
			costpricecomesfrom = rs2.getString("pi_costpricecomesfrom");
			System.out.println(productname + " Product ID: " + productId);
			System.out.println(productname + " Product Category: " + productcategory);
			System.out.println(productname + " Product Group: " + productgroup);
		} else {
			System.out.println("No product found with name '" + productname + "'");
		}

		File file1 = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");

		Properties props1 = new Properties();
		props1.setProperty("productname", productname);
		props1.setProperty("productid", String.valueOf(productId));
		props1.setProperty("productcategory", String.valueOf(productcategory));
		props1.setProperty("productgroup", String.valueOf(productgroup));
		props1.setProperty("costpricecomesfrom", String.valueOf(costpricecomesfrom));

		OutputStream output1 = new FileOutputStream(file1);
		props1.store(output1, "Auto-generated productid and produt mapping");

		// Fetch field names and field ids from bm_fieldtypes table and store in
		// properties file

		File file2 = new File("src\\main\\resources\\SQL_Tables\\Field_type.properties");

		Properties props2 = new Properties();

		ResultSet rs3 = statement(context).executeQuery("SELECT ft_fieldname, ft_id FROM bm_fieldtypes;");

		while (rs3.next()) {
			String fieldName = rs3.getString("ft_fieldname");
			int fieldtype = rs3.getInt("ft_id");

			// Optional: Clean up field names (replace spaces with underscores)
			fieldName = fieldName.trim().replace(" ", "_");

			props2.setProperty(fieldName, String.valueOf(fieldtype));
		}

		// Save to file
		OutputStream output2 = new FileOutputStream(file2);
		props2.store(output2, "Auto-generated Field Name to Field ID mapping");

		// fetch available field name and their ids from bm_fields table and store in
		// properties file

		File file4 = new File("src\\main\\resources\\SQL_Tables\\Available_mainFields.properties");
		Properties props4 = new Properties();
		ResultSet rs4 = statement(context).executeQuery("SELECT fi_fieldName, fi_fieldType " + "FROM bm_fields "
				+ "WHERE fi_productId = " + productId + " " + "AND fi_showFieldOnJob = 1 " + "AND fi_status = 0 "
				+ "AND fi_isMainField = 0 " + "AND fi_fabricorcolor = 0 " + "ORDER BY fi_seq ASC" // <-- order by
																									// visible sequence
		);

		LinkedHashMap<String, String> fieldMap = new LinkedHashMap<>();

		while (rs4.next()) {
			String fieldName = rs4.getString("fi_fieldName");
			int fieldtype = rs4.getInt("fi_fieldType");

			fieldName = fieldName.trim().replace(" ", "_");
			fieldMap.put(fieldName, String.valueOf(fieldtype));
		}

		try (PrintWriter writer = new PrintWriter(new FileWriter(file4, false))) {
			// optional comment line (similar to Properties.store)
			writer.println("#main fields = Field Names (" + productname + ")");

			for (Map.Entry<String, String> entry : fieldMap.entrySet()) {
				writer.println(entry.getKey() + "=" + entry.getValue());
			}
		}

		// mandatory main fields
		File file5 = new File("src\\main\\resources\\SQL_Tables\\Main_field_mandatory.properties");
		Properties props5 = new Properties();
		ResultSet rs5 = statement(context).executeQuery("SELECT fi_fieldName, fi_fieldType " + "FROM bm_fields "
				+ "WHERE fi_productId = " + productId + " " + "AND fi_showFieldOnJob = 1 " + "AND fi_status = 0 "
				+ "AND fi_isMandatory= 1 " + "AND fi_isMainField = 0 " + "AND fi_fabricorcolor = 0");

		LinkedHashMap<String, String> fieldMap2 = new LinkedHashMap<>();
		while (rs5.next()) {
			String fieldName = rs5.getString("fi_fieldName");
			int fieldtype = rs5.getInt("fi_fieldType");

			// Optional: Clean up field names (replace spaces with underscores)
			fieldName = fieldName.trim().replace(" ", "_");
//	 			System.out.println(fieldId + "\t\t" + fieldName);
			fieldMap2.put(fieldName, String.valueOf(fieldtype));
		}

		// Save to file
//	 		OutputStream output4 = new FileOutputStream(file4);
//	 		props4.store(output4, "Auto-generated Available Field Name to Field ID mapping");
		try (OutputStream output5 = new FileOutputStream(file5, false)) {

			for (Map.Entry<String, String> entry : fieldMap2.entrySet()) {
				props5.setProperty(entry.getKey(), entry.getValue());
			}

			props5.store(output5, "Mandatory Field IDs = Field Names (" + productname + ")");
		}

		File fpinfo = new File("src\\main\\resources\\SQL_Tables\\Product_info.properties");
		FileInputStream fisprodcut = new FileInputStream(fpinfo);
		Properties propproductinfo = new Properties();
		propproductinfo.load(fisprodcut);

		String productgroupid = propproductinfo.getProperty("productgroup");

		if (productgroupid.equals("0")) {
			productgroupid = "1";
		}

		System.out.println("Product Group ID Afterr    : " + productgroupid);

		String priceGroup = "SELECT pgv_groupname " + "FROM bm_productgroupingview " + "WHERE pgv_id = "
				+ productgroupid;
		ResultSet rs6 = statement(context).executeQuery(priceGroup);
		String groupname = "";
		while (rs6.next()) {
			groupname = rs6.getString("pgv_groupname");
		}

		// Available product groupings
		File file6 = new File("src\\main\\resources\\SQL_Tables\\product_groupings.properties");

		Properties props6 = new Properties();

		props6.setProperty("groupname", groupname);

//		ResultSet rs6 = statement(context).executeQuery("SELECT pgv_seq,pgv_groupname FROM bm_productgroupingview;");
//
//		props6.setProperty("0", "Ungroup products");
//		props6.setProperty("1", "Ungroup products"); // keep 1 as ungroup if that's your requirement
//
//		while (rs6.next()) {
//			String groupname = rs6.getString("pgv_groupname");
//			int groupid = rs6.getInt("pgv_seq");
//
//			// Optional cleanup
//			if (groupname != null)
//				groupname = groupname.trim();
//
//			// ✅ If you want DB to overwrite (except 0/1), just write normally
//			if (groupid != 0 && groupid != 1) {
//				props6.setProperty(String.valueOf(groupid), groupname);
//			}
//		}

		// Save to file (use try-with-resources to close stream)
		try (OutputStream output6 = new FileOutputStream(file6, false)) {
			props6.store(output6, "product group name");
		}

		// Non_mandatory main fields
		File file7 = new File("src\\main\\resources\\SQL_Tables\\Non_mandatory_fileds.properties");
		Properties props7 = new Properties();
		ResultSet rs7 = statement(context).executeQuery("SELECT fi_fieldName, fi_fieldType " + "FROM bm_fields "
				+ "WHERE fi_productId = " + productId + " " + "AND fi_showFieldOnJob = 1 " + "AND fi_status = 0 "
				+ "AND fi_isMandatory= 0 " + "AND fi_isMainField = 0 " + "AND fi_fabricorcolor = 0");

		LinkedHashMap<String, String> fieldMap3 = new LinkedHashMap<>();
		while (rs7.next()) {
			String fieldName = rs7.getString("fi_fieldName");
			int fieldtype = rs7.getInt("fi_fieldType");

			// Optional: Clean up field names (replace spaces with underscores)
			fieldName = fieldName.trim().replace(" ", "_");
//	 			System.out.println(fieldId + "\t\t" + fieldName);
			fieldMap3.put(fieldName, String.valueOf(fieldtype));
		}

		// Save to file

		try (OutputStream output7 = new FileOutputStream(file7, false)) {

			for (Map.Entry<String, String> entry : fieldMap3.entrySet()) {
				props7.setProperty(entry.getKey(), entry.getValue());
			}

			props7.store(output7, "Mandatory Field IDs = Field Names (" + productname + ")");
		}

		// mandatory sub fields
		File file8 = new File("src\\main\\resources\\SQL_Tables\\mandatory_subfields.properties");
		Properties props8 = new Properties();
		ResultSet rs8 = statement(context).executeQuery("SELECT fi_fieldName, fi_fieldType " + "FROM bm_fields "
				+ "WHERE fi_productId = " + productId + " " + "AND fi_showFieldOnJob = 1 " + "AND fi_status = 0 "
				+ "AND fi_isMandatory= 1 " + "AND fi_isMainField = 1 " + "AND fi_fabricorcolor = 0");

		LinkedHashMap<String, String> fieldMap4 = new LinkedHashMap<>();
		while (rs8.next()) {
			String fieldName = rs8.getString("fi_fieldName");
			int fieldtype = rs8.getInt("fi_fieldType");

			// Optional: Clean up field names (replace spaces with underscores)
			fieldName = fieldName.trim().replace(" ", "_");
//			System.out.println(fieldId + "\t\t" + fieldName);
			fieldMap4.put(fieldName, String.valueOf(fieldtype));
		}

		// Save to file

		try (OutputStream output8 = new FileOutputStream(file8, false)) {

			for (Map.Entry<String, String> entry : fieldMap4.entrySet()) {
				props8.setProperty(entry.getKey(), entry.getValue());
			}

			props8.store(output8, "Mandatory Field IDs = Field Names (" + productname + ")");
		}

		// All sub fields
		File file9 = new File("src\\main\\resources\\SQL_Tables\\All_sub_fields.properties");
		Properties props9 = new Properties();
		ResultSet rs9 = statement(context).executeQuery("SELECT fi_fieldName, fi_fieldType " + "FROM bm_fields "
				+ "WHERE fi_productId = " + productId + " " + "AND fi_showFieldOnJob = 1 " + "AND fi_status = 0 "
				+ "AND fi_isMainField = 1 " + "AND fi_fabricorcolor = 0");

		LinkedHashMap<String, String> fieldMap5 = new LinkedHashMap<>();
		while (rs9.next()) {
			String fieldName = rs9.getString("fi_fieldName");
			int fieldtype = rs9.getInt("fi_fieldType");

			// Optional: Clean up field names (replace spaces with underscores)
			fieldName = fieldName.trim().replace(" ", "_");
//			System.out.println(fieldId + "\t\t" + fieldName);
			fieldMap5.put(fieldName, String.valueOf(fieldtype));
		}

		// Save to file

		try (OutputStream output9 = new FileOutputStream(file9, false)) {

			for (Map.Entry<String, String> entry : fieldMap5.entrySet()) {
				props9.setProperty(entry.getKey(), entry.getValue());
			}

			props9.store(output9, "Mandatory Field IDs = Field Names (" + productname + ")");
		}

		// Fabric and colour
		File file10 = new File("src\\main\\resources\\SQL_Tables\\fabric_and_colour.properties");
		Properties props10 = new Properties();
		ResultSet rs10 = statement(context).executeQuery(
				"SELECT fi_fieldName, fi_fieldType " + "FROM bm_fields " + "WHERE fi_productId = " + productId + " "
						+ "AND fi_showFieldOnJob = 1 " + "AND fi_status = 0 " + "AND fi_fabricorcolor IN(1,2)");

		while (rs10.next()) {
			String fieldName = rs10.getString("fi_fieldName");
			int fieldtype = rs10.getInt("fi_fieldType");

			// Replace spaces with underscores for valid keys
			fieldName = fieldName.trim().replace(" ", "_");

			props10.setProperty(fieldName, String.valueOf(fieldtype));
		}

		// Save to file
		try (OutputStream output = new FileOutputStream(file10, false)) { // 'false' overwrites file
			props10.store(output, "Fabric and colour fileds = Field Names (" + productname + ")");
		}

		// Pricegroup mapping: ppm_grouptypeid = ppm_mainsupplier
		File file11 = new File("src\\main\\resources\\SQL_Tables\\Pricegroup\\Pricegroup.properties");
		Properties props11 = new Properties();

		ResultSet rs11 = statement(context).executeQuery("SELECT DISTINCT ppm_grouptypeid, ppm_mainsupplier "
				+ "FROM bm_productpricemap " + "WHERE ppm_productid = " + productId + " " + // use if needed
				"AND ppm_status = 0 " + "AND ppm_mainsupplier IS NOT NULL");

		// keep insertion order
		LinkedHashMap<String, String> map11 = new LinkedHashMap<>();

		while (rs11.next()) {
			String groupTypeId = rs11.getString("ppm_grouptypeid");
			int mainSupplierId = rs11.getInt("ppm_mainsupplier");

			// key = group type, value = main supplier
			map11.put(groupTypeId, String.valueOf(mainSupplierId));
		}

		// save to properties file
		try (OutputStream out11 = new FileOutputStream(file11, false)) {

			for (Map.Entry<String, String> entry : map11.entrySet()) {
				props11.setProperty(entry.getKey(), entry.getValue());
			}

			props11.store(out11, "GroupTypeID = MainSupplierID (" + productname + ")");
		}

		// ---------- Step 1: load your existing Pricegroup property (GroupTypeID =
		// MainSupplierID) ----------
		Properties priceGroupProps = new Properties();
		try (FileInputStream in = new FileInputStream(
				"src\\main\\resources\\SQL_Tables\\Pricegroup\\Pricegroup.properties")) {
			priceGroupProps.load(in);
		}

		// collect distinct MainSupplierIDs (values from that file)
		Set<String> supplierIds = new LinkedHashSet<>();
		for (Object v : priceGroupProps.values()) {
			supplierIds.add(String.valueOf(v)); // e.g. "15", "19", "25", "12"
		}

		// map that will hold MainSupplierID = SupplierName
		LinkedHashMap<String, String> supplierMap = new LinkedHashMap<>();

		// supplierIds is a Set<String> containing "15", "19", "25", ...
		if (!supplierIds.isEmpty()) {

			// Build: "15,19,25,12"
			String inList = supplierIds.stream().map(String::trim).collect(java.util.stream.Collectors.joining(","));

//			System.out.println("IN LIST => " + inList); // optional: to debug the IN list

			String sql = "SELECT sup_id, sup_customoizedkeyvalue " + // <-- correct column name
					"FROM bm_supplier " + "WHERE sup_status = 0 " + "AND sup_id IN (" + inList + ")";

//			System.out.println("SQL => " + sql); // optional: to debug the final query

			ResultSet rs12 = statement(context).executeQuery(sql);

			// ---------- Step 3: build MainSupplierID = SupplierName map ----------
			while (rs12.next()) {
				int supId = rs12.getInt("sup_id");
				String json = rs12.getString("sup_customoizedkeyvalue");

				org.json.JSONObject obj = new org.json.JSONObject(json);
				String supplierName = obj.optString("436", "SUPP_" + supId);

				// use the supplierMap declared OUTSIDE the if
				supplierMap.put(String.valueOf(supId), supplierName);
			}
		}

		// ---------- Step 4: write new properties file ----------
		File supplierFile = new File("src\\main\\resources\\SQL_Tables\\Pricegroup\\Supplier.properties");

		Properties supplierProps = new Properties();
		for (Map.Entry<String, String> e : supplierMap.entrySet()) {
			supplierProps.setProperty(e.getKey(), e.getValue()); // MainSupplierID = SupplierName
		}

		try (OutputStream out = new FileOutputStream(supplierFile, false)) {
			supplierProps.store(out, "MainSupplierID = SupplierName (" + productname + ")");
		}

		// ---------- Step 1: load Pricegroup.properties (GroupTypeID = MainSupplierID)
		// ----------
		Properties priceGroupnameProps = new Properties();
		try (FileInputStream in = new FileInputStream(
				"src\\main\\resources\\SQL_Tables\\Pricegroup\\Pricegroup.properties")) {
			priceGroupnameProps.load(in);
		}

		// collect distinct GroupTypeIDs (KEYS from that file)
		Set<String> groupIds = new LinkedHashSet<>();
		for (Object k : priceGroupnameProps.keySet()) {
			groupIds.add(String.valueOf(k)); // e.g. "949", "959", "969"
		}

		// map that will hold GroupTypeID = GroupName
		LinkedHashMap<String, String> groupMap = new LinkedHashMap<>();

		if (!groupIds.isEmpty()) {

			// Build: "949,959,969"
			String inList = groupIds.stream().map(String::trim).collect(java.util.stream.Collectors.joining(","));

//			System.out.println("IN LIST (groups) => " + inList);

			String sql = "SELECT pgd_id, pgd_groupname " + "FROM bm_productgroupdetails " + "WHERE pgd_status = 0 "
					+ "AND pgd_id IN (" + inList + ")";

//			    System.out.println("SQL => " + sql);

			ResultSet rsprice = statement(context).executeQuery(sql);

			// ---------- Step 3: build GroupTypeID = GroupName map ----------
			while (rsprice.next()) {
				String pgdId = rsprice.getString("pgd_id");
				String grpName = rsprice.getString("pgd_groupname");

				groupMap.put(pgdId, grpName);
			}
		}

		// ---------- Step 4: write new properties file ----------
		File groupFile = new File("src\\main\\resources\\SQL_Tables\\Pricegroup\\PricegroupName.properties");

		Properties groupProps = new Properties();
		for (Map.Entry<String, String> e : groupMap.entrySet()) {
			groupProps.setProperty(e.getKey(), e.getValue()); // GroupTypeID = GroupName
		}

		try (OutputStream out = new FileOutputStream(groupFile, false)) {
			groupProps.store(out, "GroupTypeID = GroupName (" + productname + ")");
		}

		// --- load all props ---
		Properties priceGroupPropslist = new Properties();
		try (FileInputStream in = new FileInputStream(
				"src\\main\\resources\\SQL_Tables\\Pricegroup\\Pricegroup.properties")) {
			priceGroupPropslist.load(in);
		}

		Properties supplierPropslist = new Properties();
		try (FileInputStream in = new FileInputStream(
				"src\\main\\resources\\SQL_Tables\\Pricegroup\\Supplier.properties")) {
			supplierPropslist.load(in);
		}

		Properties groupNameProps = new Properties();
		try (FileInputStream in = new FileInputStream(
				"src\\main\\resources\\SQL_Tables\\Pricegroup\\PricegroupName.properties")) {
			groupNameProps.load(in);
		}

		// --- build groupName = supplierName mapping ---
		Properties groupToSupplierProps = new Properties();

		for (String groupId : priceGroupPropslist.stringPropertyNames()) {
			String supplierId = priceGroupPropslist.getProperty(groupId); // e.g. 25
			String supplierName = supplierPropslist.getProperty(supplierId); // e.g. "Network Blinds"
			String groupName = groupNameProps.getProperty(groupId); // e.g. "Range F_NBDRB"

			if (groupName != null && supplierName != null) {
//			        groupToSupplierProps.setProperty(supplierName, groupName);
				groupToSupplierProps.setProperty(groupName, supplierName);
			}
		}

		// --- save result ---
		File outFile = new File("src\\main\\resources\\SQL_Tables\\Pricegroup\\Pricegroup_Supplier.properties");

		try (OutputStream out = new FileOutputStream(outFile, false)) {
			groupToSupplierProps.store(out, "PriceGroupName = SupplierName (" + productname + ")");
		}

		// Capture screenshot after login
		String screenshotPath = captureScreenshot(driver, "Login Successful");
		testcase.pass("Login successful", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
		testcase.log(Status.PASS, "Click the login Button");

		Thread.sleep(3000);

	}

	public static void Conatcts_layout_details(ITestContext context) throws Exception {

		String Conatctid = "5";
		String accountid = "3";

		// conatcts layout details

		ResultSet rs1 = statement(context).executeQuery("SELECT ld_name, ld_id " + "FROM bm_layoutDetails "
				+ "WHERE ld_moduleid = " + Conatctid + " " + "AND ld_isactive = 1 " + "AND ld_defaulttemplate = 1 ");

		int contactlayoutid = 0;
		if (rs1.next()) {
			String layoutname = rs1.getString("ld_name");
			contactlayoutid = rs1.getInt("ld_id");

			System.out.println("Layout Name: " + layoutname);
			System.out.println("Layout ID: " + contactlayoutid);
		} else {
			System.out.println("No records found for given conditions.");
		}

		// custom fields in contact

		File file2 = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\Contact_custom_fields.properties");
		Properties props2 = new Properties();
		ResultSet rs2 = statement(context).executeQuery(
				"SELECT pfl_name, pfl_type, pfl_condition " + "FROM bm_predefinedlabels " + "WHERE pfl_moduleid = "
						+ Conatctid + " " + "AND pfl_pretemplateid = " + contactlayoutid + " " + "AND pfl_status = 0");

		LinkedHashMap<String, String> fieldMap2 = new LinkedHashMap<>();

//		while (rs2.next()) {
//			String fieldName = rs2.getString("pfl_name");
//			int fieldType = rs2.getInt("pfl_type");
//			int condition = rs2.getInt("pfl_condition");
//
//			// save: FieldName = text#4 → text + email condition
//			fieldMap2.put(fieldName.trim().replace(" ", "_"), fieldType + "#" + condition);
//		}
//
//		// Save to file
//
//		try (OutputStream output2 = new FileOutputStream(file2, false)) {
//
//			for (Map.Entry<String, String> entry : fieldMap2.entrySet()) {
//				props2.setProperty(entry.getKey(), entry.getValue());
//			}
//			props2.store(output2, "Custom fields in contacts layout");
//		}
//
//		
//		File finalFile = new File("src\\main\\resources\\SQL_Tables\\Add_Job\\Contact_All_Fields.properties");
//		Properties finalProps = new Properties();
//		
//		 ✅ PART 2 – Read custom JSON array from bm_layoutdetails
//			---------------------------------------------------------------------*/

		ResultSet rs3 = statement(context).executeQuery("SELECT ld_customoizedarray " + // check spelling in DB!
				"FROM bm_layoutDetails " + "WHERE ld_moduleid = " + Conatctid + " AND ld_isactive = 1");

		while (rs3.next()) {

			String jsonString = rs3.getString("ld_customoizedarray");
			if (jsonString == null || jsonString.trim().isEmpty()) {
				continue;
			}

			JSONArray blocks = new JSONArray(jsonString);

			for (int i = 0; i < blocks.length(); i++) {

				JSONObject block = blocks.getJSONObject(i);

				// These arrays repeat the same objects in many layouts
				String[] weekKeys = { "weeklist", "weeklist1", "weeklist2" };

				for (String weekKey : weekKeys) {

					JSONArray weeklist = block.optJSONArray(weekKey);
					if (weeklist == null)
						continue;

					for (int j = 0; j < weeklist.length(); j++) {

						JSONObject field = weeklist.getJSONObject(j);

						// ✅ Only custom fields
						String tagname = field.optString("tagname", "").trim();
						if (!(tagname.equals("others") || tagname.equals("usergenerated"))) {
							continue;
						}

						// ✅ Only ACTIVE custom fields (your JSON custom fields have status = 1)
						// status might be int or string; handle both

//						int status = 0;
//						try {
//							Object st = field.opt("status");
//							if (st != null)
//								status = Integer.parseInt(st.toString().trim());
//						} catch (Exception ignore) {
//						}
//						if (status != 1) {
//							continue;
//						}

						// Optional filter: desktop visible only (sometimes int, sometimes string)
						int visibilityDesktop = 1;
						try {
							Object vd = field.opt("visibility_desktop");
							if (vd != null)
								visibilityDesktop = Integer.parseInt(vd.toString().trim());
						} catch (Exception ignore) {
						}
						if (visibilityDesktop != 1) {
							continue;
						}

						// ✅ Field name
						String name = field.optString("name", "").trim();
						if (name.isEmpty())
							continue;

						// ✅ type (sometimes "2" as string)
						int type = 0;
						try {
							Object t = field.opt("type");
							if (t != null)
								type = Integer.parseInt(t.toString().trim());
						} catch (Exception ignore) {
						}

						// ✅ condition (sometimes "3" as string)
						int condition = 0;
						try {
							Object c = field.opt("condition");
							if (c != null)
								condition = Integer.parseInt(c.toString().trim());
						} catch (Exception ignore) {
						}

						// Key: replace spaces with underscore
//						String key = name.replaceAll("\\s+", "_");
						String key = name;

						// Value: ONLY type#condition
						String value = type + "#" + condition;

						// Avoid duplicates caused by weeklist/weeklist1/weeklist2
						if (!props2.containsKey(key)) {
//							System.out.println("Keeping field: " + key + " = " + value);
							props2.setProperty(key, value);
						}
					}
				}
			}
		}

		// Save to file
		try (FileOutputStream out = new FileOutputStream(file2, false)) {
			props2.store(out, "Custom contact fields: type#condition");
		}
//		System.out.println("✅ Field extraction completed. Saved to: " + file2.getAbsolutePath());

//		ResultSet rs5 = statement(context).executeQuery("SELECT ld_name, ld_id " + "FROM bm_layoutDetails "
//				+ "WHERE ld_moduleid = " + accountid + " " + "AND ld_isactive = 1 " + "AND ld_defaulttemplate = 1 ");
//
//		int accountlayoutid = 0;
//		if (rs5.next()) {
//			String layoutname = rs5.getString("ld_name");
//			accountlayoutid = rs5.getInt("ld_id");
//
//			System.out.println("Layout Name: " + layoutname);
//			System.out.println("Layout ID: " + accountlayoutid);
//		} else {
//			System.out.println("No records found for given conditions.");
//		}
//
//		// custom fields in contact
//		File file4 = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\Account_custom_fields.properties");
//		Properties props4 = new Properties();
//		ResultSet rs4 = statement(context).executeQuery(
//				"SELECT pfl_name, pfl_type, pfl_condition " + "FROM bm_predefinedlabels " + "WHERE pfl_moduleid = "
//						+ accountid + " " + "AND pfl_pretemplateid = " + accountlayoutid + " " + "AND pfl_status = 0");
//
//		LinkedHashMap<String, String> fieldMap4 = new LinkedHashMap<>();
//
//		while (rs4.next()) {
//			String fieldName = rs4.getString("pfl_name");
//			int fieldType = rs4.getInt("pfl_type");
//			int condition = rs4.getInt("pfl_condition");
//
//			// save: FieldName = text#4 → text + email condition
//			fieldMap4.put(fieldName.trim().replace(" ", "_"), fieldType + "#" + condition);
//		}
//
//		// Save to file
//
//		try (OutputStream output4 = new FileOutputStream(file4, false)) {
//
//			for (Map.Entry<String, String> entry : fieldMap4.entrySet()) {
//				props4.setProperty(entry.getKey(), entry.getValue());
//			}
//
//			props4.store(output4, "Custom fields in account layout");
//		}

		File file4 = new File("src\\main\\resources\\SQL_Tables\\Add_contact\\Account_custom_fields.properties");
		Properties props4 = new Properties();

		ResultSet rs5 = statement(context).executeQuery("SELECT ld_customoizedarray " + // check spelling in DB!
				"FROM bm_layoutDetails " + "WHERE ld_moduleid = " + accountid + " AND ld_isactive = 1");

		while (rs5.next()) {

			String jsonString = rs5.getString("ld_customoizedarray");
			if (jsonString == null || jsonString.trim().isEmpty()) {
				continue;
			}

			JSONArray blocks = new JSONArray(jsonString);

			for (int i = 0; i < blocks.length(); i++) {

				JSONObject block = blocks.getJSONObject(i);

				// These arrays repeat the same objects in many layouts
				String[] weekKeys = { "weeklist", "weeklist1", "weeklist2" };

				for (String weekKey : weekKeys) {

					JSONArray weeklist = block.optJSONArray(weekKey);
					if (weeklist == null)
						continue;

					for (int j = 0; j < weeklist.length(); j++) {

						JSONObject field = weeklist.getJSONObject(j);

						// ✅ Only custom fields
						String tagname = field.optString("tagname", "").trim();
						if (!(tagname.equals("others") || tagname.equals("usergenerated"))) {
							continue;
						}

						// ✅ Only ACTIVE custom fields (your JSON custom fields have status = 1)
						// status might be int or string; handle both
//						int status = 0;
//						try {
//							Object st = field.opt("status");
//							if (st != null)
//								status = Integer.parseInt(st.toString().trim());
//						} catch (Exception ignore) {
//						}
//						if (status != 1) {
//							continue;
//						}

						// Optional filter: desktop visible only (sometimes int, sometimes string)
						int visibilityDesktop = 1;
						try {
							Object vd = field.opt("visibility_desktop");
							if (vd != null)
								visibilityDesktop = Integer.parseInt(vd.toString().trim());
						} catch (Exception ignore) {
						}
						if (visibilityDesktop != 1) {
							continue;
						}

						// ✅ Field name
						String name = field.optString("name", "").trim();
						if (name.isEmpty())
							continue;

						// ✅ type (sometimes "2" as string)
						int type = 0;
						try {
							Object t = field.opt("type");
							if (t != null)
								type = Integer.parseInt(t.toString().trim());
						} catch (Exception ignore) {
						}

						// ✅ condition (sometimes "3" as string)
						int condition = 0;
						try {
							Object c = field.opt("condition");
							if (c != null)
								condition = Integer.parseInt(c.toString().trim());
						} catch (Exception ignore) {
						}

						// Key: replace spaces with underscore
//						String key = name.replaceAll("\\s+", "_");
						String key = name;

						// Value: ONLY type#condition
						String value = type + "#" + condition;

						// Avoid duplicates caused by weeklist/weeklist1/weeklist2
						if (!props4.containsKey(key)) {
//							System.out.println("Keeping field: " + key + " = " + value);
							props4.setProperty(key, value);
						}
					}
				}
			}
		}

		// Save to file
		try (FileOutputStream out = new FileOutputStream(file4, false)) {
			props4.store(out, "Custom contact fields: type#condition");
		}
//		System.out.println("✅ Field extraction completed. Saved to: " + file4.getAbsolutePath());

	}

	public static void Job_layout_details(ITestContext context) throws Exception {

		String Jobid = "4";

		// conatcts layout details

		ResultSet rs1 = statement(context).executeQuery("SELECT ld_name, ld_id " + "FROM bm_layoutDetails "
				+ "WHERE ld_moduleid = " + Jobid + " " + "AND ld_isactive = 1 " + "AND ld_defaulttemplate = 1 ");

		int joblayoutid = 0;
		if (rs1.next()) {
			String layoutname = rs1.getString("ld_name");
			joblayoutid = rs1.getInt("ld_id");

			System.out.println("Job Layout Name: " + layoutname);
			System.out.println("Layout ID: " + joblayoutid);
		} else {
			System.out.println("No records found for given conditions.");
		}

		// get costumized array

		// custom fields in contact

		File file2 = new File("src\\main\\resources\\SQL_Tables\\Add_Job\\Job_custom_fields.properties");
		Properties props2 = new Properties();
		ResultSet rs2 = statement(context).executeQuery(
				"SELECT pfl_name, pfl_type, pfl_condition " + "FROM bm_predefinedlabels " + "WHERE pfl_moduleid = "
						+ Jobid + " " + "AND pfl_pretemplateid = " + joblayoutid + " " + "AND pfl_status = 0 "

		);

		LinkedHashMap<String, String> fieldMap2 = new LinkedHashMap<>();

		while (rs2.next()) {
			String fieldName = rs2.getString("pfl_name");
			int fieldType = rs2.getInt("pfl_type");
			int condition = rs2.getInt("pfl_condition");

			// save: FieldName = text#4 → text + email condition
//			fieldMap2.put(fieldName.trim().replace(" ", "_"), fieldType + "#" + condition);
			fieldMap2.put(fieldName, fieldType + "#" + condition);

		}

		// Save to file

		try (OutputStream output2 = new FileOutputStream(file2, false)) {

			for (Map.Entry<String, String> entry : fieldMap2.entrySet()) {
				props2.setProperty(entry.getKey(), entry.getValue());
			}
			props2.store(output2, "Custom fields in job layout");
		}

		// ✅ FILE: Final property file that holds DB + JSON fields
		File finalFile = new File("src\\main\\resources\\SQL_Tables\\Add_Job\\Job_All_Fields.properties");
		Properties finalProps = new Properties();

		/*--------------------------------------------------------------------
		 ✅ PART 1 – Read predefined fields from DB (bm_predefinedlabels)
		//	 		---------------------------------------------------------------------*/
		// ResultSet rs22 = statement().executeQuery(
		// "SELECT pfl_name, pfl_type, pfl_condition FROM bm_predefinedlabels " +
		// "WHERE pfl_moduleid = " + Jobid +
		// " AND pfl_pretemplateid = " + joblayoutid +
		// " AND pfl_status = 0"
		// );
		//
		// while (rs22.next()) {
		// String fieldName = rs22.getString("pfl_name");
		// int fieldType = rs22.getInt("pfl_type");
		// int condition = rs22.getInt("pfl_condition");
		//
		// String key = fieldName.trim().replace(" ", "_");
		// String value = fieldType + "#" + condition + "#DB";
		//
		// finalProps.setProperty(key, value);
		// }

		/*--------------------------------------------------------------------
		 ✅ PART 2 – Read custom JSON array from bm_layoutdetails
		---------------------------------------------------------------------*/

		ResultSet rs3 = statement(context).executeQuery("SELECT ld_customoizedarray FROM bm_layoutDetails "
				+ "WHERE ld_moduleid = " + Jobid + " AND ld_isactive = 1 ");

		while (rs3.next()) {
			String jsonString = rs3.getString("ld_customoizedarray");

			if (jsonString != null && !jsonString.isEmpty()) {

				JSONArray blocks = new JSONArray(jsonString);

				for (int i = 0; i < blocks.length(); i++) {
					JSONObject block = blocks.getJSONObject(i);

					if (!block.has("weeklist"))
						continue;
					JSONArray weeklist = block.getJSONArray("weeklist");

					for (int j = 0; j < weeklist.length(); j++) {
						JSONObject field = weeklist.getJSONObject(j);

						// ✅ Filter only status = 1 (available fields)
						// ✅ Filter only custom fields (tagname == "others")
						String tagname = field.optString("tagname", "");
						if (!(tagname.equals("others") || tagname.equals("usergenerated")))
							continue; // skip inactive fields
						int visibility = field.optInt("visibility_reworkjob", -1);
						if (visibility != 0)
							continue;

						String name = field.optString("name", "");
						int type = field.optInt("type", 0);
						int condition = field.optInt("condition", 0);
						int mandatory = field.optInt("ismandatory", 0);

						// extract dropdown values
						StringBuilder options = new StringBuilder();
						if (field.has("optionsvalue") && !field.isNull("optionsvalue")) {
							JSONArray arr = field.getJSONArray("optionsvalue");
							for (int k = 0; k < arr.length(); k++) {
								JSONObject opt = arr.getJSONObject(k);
								options.append(opt.optString("label")).append(",");
							}
						}

						// Final format: type#condition#mandatory#options#JSON
//						String key = name.trim().replace(" ", "_");
						String key = name;
						String value = type + "#" + condition + "#" + mandatory + "#JSON";

						finalProps.setProperty(key, value);
					}
				}
			}
		}

		/*--------------------------------------------------------------------
		 ✅ PART 3 – Save everything in ONE properties file
		---------------------------------------------------------------------*/
		try (FileOutputStream out = new FileOutputStream(finalFile, false)) {
			finalProps.store(out, "All job fields (DB + JSON)");
		}

//		System.out.println("✅ Field extraction completed. Saved to: " + finalFile.getAbsolutePath());

	}

	public static void Job_form(ITestContext context) throws Exception {

		// Query
		ResultSet rs = statement(context).executeQuery("SELECT osl_id, osl_name, osl_default, osl_seqno "
				+ "FROM bm_orderstatuslist " + "WHERE osl_status = 0 " + "ORDER BY osl_seqno ASC");

		// Keep order in memory
		LinkedHashMap<String, String> statusMap = new LinkedHashMap<String, String>();
		String defaultStatusName = null;

		while (rs.next()) {
			int id = rs.getInt("osl_id");
			String name = rs.getString("osl_name");
			int isDefault = rs.getInt("osl_default");

			// store in order: key = status text, value = id (or reverse if you prefer)
			statusMap.put(name, String.valueOf(id));

			if (isDefault == 1) {
				defaultStatusName = name;
			}
		}

		// ---- use in code ----
//		System.out.println("All order statuses (in osl_seqno order):");
		for (Map.Entry<String, String> e : statusMap.entrySet()) {
			System.out.println(e.getKey() + " (id=" + e.getValue() + ")");
		}

//		System.out.println("Default order status text: " + defaultStatusName);

		// ---- (optional) save to properties file, preserving order ----
		File file = new File("src\\main\\resources\\SQL_Tables\\OrderStatus.properties");
		try (PrintWriter writer = new PrintWriter(new FileWriter(file, false))) {
			writer.println("#Order Status = ID (in osl_seqno order)");
			for (Map.Entry<String, String> e : statusMap.entrySet()) {
				writer.println(e.getKey() + "=" + e.getValue());
			}
			if (defaultStatusName != null) {
				writer.println();
				writer.println("#DefaultStatus=" + defaultStatusName);
			}
		}

		ResultSet rs2 = statement(context).executeQuery("SELECT js_id, js_name, js_menutype, js_default, js_seqno "
				+ "FROM bm_jobstatus " + "WHERE js_status = 0 " + "ORDER BY js_menutype ASC, js_seqno DESC");

		// keep order
		LinkedHashMap<String, String> jobStatusToMenuType = new LinkedHashMap<String, String>();
		String defaultJobStatus = null;

		while (rs2.next()) {
			int id2 = rs2.getInt("js_id");
			String name = rs2.getString("js_name").trim().replaceAll("\\s+", "_"); // e.g. "Lead", "Order"
			int menuType = rs2.getInt("js_menutype"); // 1 / 2 / 3 ...
			int isDefault = rs2.getInt("js_default"); // 1 = default

			// key = status text, value = "menuType|id" or just menutype if you like
			jobStatusToMenuType.put(name, String.valueOf(menuType));

			if (isDefault == 1) {
				defaultJobStatus = name;
			}
		}

		// quick console check
//		System.out.println("Job statuses (in js_seqno order):");
		for (Map.Entry<String, String> e : jobStatusToMenuType.entrySet()) {
			System.out.println(e.getKey() + " => menuType=" + e.getValue());
		}
//		System.out.println("Default job status = " + defaultJobStatus);

		File file2 = new File("src\\main\\resources\\SQL_Tables\\JobStatus.properties");
		try (PrintWriter writer = new PrintWriter(new FileWriter(file2, false))) {
			writer.println("#job Status = ID (in osl_seqno job)");
			for (Map.Entry<String, String> e : jobStatusToMenuType.entrySet()) {
				writer.println(e.getKey() + "=" + e.getValue());
			}
			if (defaultJobStatus != null) {
				writer.println();
				writer.println("#DefaultStatus=" + defaultJobStatus);
			}
		}

	}

	public static void switchto() throws InterruptedException {
		Thread.sleep(2000);
		driver.navigate().to("https://blindmatrix.in/testingsource/job/edit/1874?pivotId=1877");
		Thread.sleep(2000);

	}

	public static void check_the_DB_name(ITestContext context) throws IOException {

		PageFactory.initElements(driver, login_pageobject.class);
		wait.until(ExpectedConditions.visibilityOf(login_pageobject.Dbname));
		String Currentdbname = login_pageobject.Dbname.getText();

		try {
			Thread.sleep(2000);
			login_pageobject.closelicense.click();
			testcase.log(Status.INFO, "Closed license popup");
		} catch (Exception e) {
			testcase.log(Status.INFO, "License popup not found");

		}

		String expecteddbname = context.getAttribute("companyname").toString();

		if (Currentdbname.trim().equalsIgnoreCase(expecteddbname.trim()))
		// if(Currentdbname.equals(expecteddbname))
		{

			testcase.log(Status.PASS, "Expected dP opened: " + Currentdbname);
			String screenshotPath = captureScreenshot(driver, "Login Successfully " + Currentdbname);
			testcase.pass("Login successful", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

			File fileuser1 = new File("src\\main\\resources\\userandpassword.properties");
			FileInputStream fs = new FileInputStream(fileuser1);
			Properties propsuser1 = new Properties();
			propsuser1.load(fs);
			propsuser1.setProperty("DBName", Currentdbname);
			FileOutputStream fos1 = new FileOutputStream(fileuser1);
			propsuser1.store(fos1, propsuser1.getProperty(""));
			fos1.close();

		} else {

			System.out.println("wrong db");
			testcase.log(Status.FAIL, "wrong db" + Currentdbname);

		}
	}

	public static void Application_logout() throws InterruptedException {
		PageFactory.initElements(driver, login_pageobject.class);
		wait.until(ExpectedConditions.visibilityOf(login_pageobject.admin));
		login_pageobject.admin.click();
		wait.until(ExpectedConditions.visibilityOf(login_pageobject.logout));
		login_pageobject.logout.click();
		// Thread.sleep(1000);
	}

	public static void All_job() throws InterruptedException {
		PageFactory.initElements(driver, login_pageobject.class);
		login_pageobject.Alljob.click();
		// Thread.sleep(3000);

	}

	public static void sendReportToTeams(String suiteName, String reportUrl, String summary) {
		try {
			// ✅ Teams Webhook URL (keep this secure)
			String webhookUrl = "https://blindmatrixltd.webhook.office.com/webhookb2/6c98394b-ccab-4fbb-a4ba-411570d7d8e3@b79ffc10-d858-488c-bb7d-c655974b1bba/IncomingWebhook/e3dcbcea007f49b4bbef4f1fb89e28b0/e006dad3-6300-469f-9876-1fa71cad4e33/V2YYeRV1UkZnGm9KTz9DlBaaTW5R-2pk7QU7tqPfo2r9s1";

			// 🧹 Sanitize and escape quotes for JSON
			summary = summary.replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");

			// 💬 Build Teams Adaptive Card JSON
			String messageJson = "{" + "\"@type\": \"MessageCard\","
					+ "\"@context\": \"https://schema.org/extensions\"," + "\"themeColor\": \""
					+ (summary.contains("❌") ? "FF0000" : "00FF00") + "\"," + "\"summary\": \"Automation Test Report\","
					+ "\"title\": \"📘 Automation Test Execution Report - " + suiteName + "\"," + "\"text\": \""
					+ summary + "\\n\\n📄 <a href='" + reportUrl
					+ "'>Click here to open extent Report in Workdrive</a>\"" + "}";

			// 🔗 Send POST to Teams
			URL url = new URL(webhookUrl);
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Content-Type", "application/json");
			conn.setDoOutput(true);

			try (OutputStream os = conn.getOutputStream()) {
				os.write(messageJson.getBytes("UTF-8"));
			}

			int responseCode = conn.getResponseCode();
//			System.out.println("Teams Notification Response Code: " + responseCode);

			if (responseCode == 200) {
				System.out.println("✅ Teams Notification Sent Successfully!");
			} else {
				BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
				String line;
				System.out.println("❌ Teams Notification Failed! Response:");
				while ((line = br.readLine()) != null) {
					System.out.println(line);
				}
				br.close();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
