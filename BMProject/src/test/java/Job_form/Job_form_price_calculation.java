package Job_form;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.aventstack.extentreports.Status;

public class Job_form_price_calculation extends Add_Job {

	private static final float PRICE_TOLERANCE = 0.01f;

	private static boolean arePricesEqual(float expected, float actual) {
		return Math.abs(expected - actual) <= PRICE_TOLERANCE;
	}

	public static void checkpriceindetails() throws IOException, InterruptedException {
		Thread.sleep(5000);
		PageFactory.initElements(driver, Job_page_pageobject.class);
		File f2 = new File("src//main//resources//Price_calcualtion//Orderitemprice.properties");
		FileInputStream fis2 = new FileInputStream(f2);
		Properties prop4 = new Properties();
		prop4.load(fis2);
		Actions actions = new Actions(driver);
		testcase = extents.createTest("Check the price details in job form after adding the order item ").assignCategory("Job Form Module");

		// Totals
		List<WebElement> costprices = driver.findElements(By.xpath("//*[@col-id='costprice']"));
		js.executeScript("arguments[0].scrollIntoView(true);", costprices.get(0));
		int size = costprices.size();
		WebElement totalcostpriceelement = driver
				.findElement(By.xpath("(//*[@col-id='costprice'])[" + size + "]/span/a"));
		WebElement totalnetpriceelement = driver
				.findElement(By.xpath("(//*[@col-id='netprice'])[" + size + "]/span/a"));
		WebElement totalGSTpriceelement = null;
		try {
			 totalGSTpriceelement = driver.findElement(By.xpath("(//*[@col-id='vat'])[" + size + "]/span/a"));
		} catch (Exception e) {

		}
		
		
		WebElement totalgrosspriceelement = driver
				.findElement(By.xpath("(//*[@col-id='grossprice'])[" + size + "]/span/a"));
	
		WebElement totalqty = driver
				.findElement(By.xpath("(//*[@col-id='qty'])[" + size + "]/span/a"));
	
		
		String totalcostprice = "";
		String totalnetprice = "";
		String totalgstprice = "";
		String totalgrossprice = "";
		String totalquantity="";

		totalcostprice = totalcostpriceelement.getText().substring(2);
		totalnetprice = totalnetpriceelement.getText().substring(2);
		try {
			totalgstprice = totalGSTpriceelement.getText();
		} catch (Exception e) {
			
		}
		
		
		
		try {
			totalgrossprice = totalgrosspriceelement.getText().substring(2);
			System.out.println("Total gross price: " + totalgrossprice);
		} catch (Exception e) {
			WebElement totalgrosspriceelement2 = driver
					.findElement(By.xpath("(//*[@col-id='grossprice'])[" + size + "]/span/a"));
		
			js.executeScript("arguments[0].scrollLeft = arguments[0].scrollWidth;", totalgrosspriceelement2);
			totalgrossprice = totalgrosspriceelement2.getText().substring(2);
		
					if (totalgrossprice != null && totalgrossprice.length() > 2) {
						totalgrossprice = totalgrossprice.substring(2);
					    // proceed
					} else {
					    // log warning or assert failure: price field was empty
					}
		}
		
		
		totalquantity= totalqty.getText();
		
		
		
		
		float netpricesum = 0;
		for (int i = 2; i <= size - 1; i++) {
			WebElement totalnetpricelist = driver.findElement(By.xpath("(//*[@col-id='netprice'])[" + i + "]/span/a"));
			String totalnetprice2 = totalnetpricelist.getText().substring(2);
			Float T1 = Float.parseFloat(totalnetprice2);

			netpricesum += T1;
		}
		float grosspricesum = 0;
		for (int i = 2; i <= size - 1; i++) {
			WebElement totalnetpricelist = driver.findElement(By.xpath("(//*[@col-id='grossprice'])[" + i + "]/span/a"));
			String totalnetprice2 = totalnetpricelist.getText().substring(2);
			Float T1 = Float.parseFloat(totalnetprice2);

			grosspricesum += T1;
		}
		
		float quantitysum = 0;
		for (int i = 2; i <= size - 1; i++) {
			WebElement quantitylist = driver.findElement(By.xpath("(//*[@col-id='qty'])[" + i + "]/span/a"));
			String quantity2 = quantitylist.getText();
			Float T1 = Float.parseFloat(quantity2);

			quantitysum += T1;
		}
		
		
		float totalQ = Float.parseFloat(totalquantity);

		if (Float.compare(totalQ, quantitysum) == 0) {
		    System.out.println("Total quantity correctly showing " + totalquantity + "---" + quantitysum);
		    testcase.log(Status.PASS, "Total quantity correctly showing in bottom " + totalquantity + "---" + quantitysum);
		} else {
		    System.err.println("Total quantity mismatch " + totalquantity + "---" + quantitysum);
		    testcase.log(Status.FAIL, "Total quantity mismatch " + totalquantity + "---" + quantitysum);
		}
		
		
		
		
		if (totalnetprice.equals(String.format("%.2f", netpricesum))) {
			System.out.println("Total netprice correctly showing" + totalnetprice + "---" + netpricesum);
			testcase.log(Status.PASS, "Total netprice correctly showing in bottom price " + totalnetprice + "---" + netpricesum);
		} else {
			System.err.println("Total netprice mismatch" + totalnetprice + "---" + netpricesum);
			testcase.log(Status.FAIL, "Total netprice mismatch" + totalnetprice + "---" + netpricesum);
		}
		
		if (totalgrossprice.equals(String.format("%.2f", grosspricesum))) {
			System.out.println("Total grossprice correctly showing" + totalgrossprice + "---" + grosspricesum);
			testcase.log(Status.PASS, "Total grossprice correctly showing in bottom price  " + totalgrossprice + "---" + (String.format("%.2f", netpricesum)));
		} else {
			System.err.println("Total grossprice mismatch" + totalgrossprice + "---" + grosspricesum);
			testcase.log(Status.FAIL, "Total grossprice mismatch" + totalgrossprice + "---" + grosspricesum);
		}
		
		
		
		
		
		
		
		
		
		wait.until(ExpectedConditions.visibilityOf(Job_page_pageobject.showmorebtn));
		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.showmorebtn)).click();

		Thread.sleep(2000);// Clear delivery cost if any

//		Job_page_pageobject.deliverycostbox.click();
//		Job_page_pageobject.deliverycostbox.clear();
//		Thread.sleep(2000);
//		Job_page_pageobject.deliverycostbox.click();
		// System.out.println("total cost price: " + totalcostprice);
		// System.out.println("total net price: " + totalnetprice);
		// System.out.println("total vat price: " + totalgstprice);
		// System.out.println("total gross price: " + totalgrossprice);
		// Compare with job totals
		
		Job_page_pageobject.overridedropdown.click();
		testcase.log(Status.INFO, "Clicked on override selection dropdown");
		wait.until(ExpectedConditions.visibilityOf(Job_page_pageobject.netoverride));

		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.overrideselection)).click();

		
	
		
		String totalcostpricejob = Job_page_pageobject.Totalcostprice.getAttribute("value");
		String listnetpricejob = Job_page_pageobject.Listnetprice.getAttribute("value");
		String totalgstpricejob = Job_page_pageobject.Gsttextbox.getAttribute("value");
		String totalgrosspricejob = Job_page_pageobject.Grosspricetextbox.getAttribute("value");
		String totalnetpricejob = Job_page_pageobject.netprice.getAttribute("value");
		
		


	float netpricejobfloat = Float.parseFloat(totalnetprice);
		String deliverycost = Job_page_pageobject.deliverycostbox.getAttribute("value");
		float deliverycostfloat = 0f;
		if (deliverycost != null && !deliverycost.isEmpty()) {
			deliverycostfloat = Float.parseFloat(deliverycost);
		} else {
			deliverycostfloat = 0f;
		}
		
		netpricejobfloat = netpricejobfloat + deliverycostfloat;
		netpricejobfloat = Math.round(netpricejobfloat * 100.0f) / 100.0f;
		
		totalnetprice = String.format("%.2f", netpricejobfloat);
		
		 System.out.println("total net price + delivery cost job: " + totalnetprice);
		
		

		// System.out.println("total cost price job: " + totalcostpricejob);
		// System.out.println("list net price job: " + listnetpricejob)
		System.out.println("total gst price job: $$$" + totalgstpricejob);

		if (totalcostprice.equals(totalcostpricejob) && totalnetprice.equals(listnetpricejob)) {
			 System.out.println("price value correctly match with total ant price details column" + totalcostprice+ "---" + totalcostpricejob + "---" + totalnetprice + "---" + listnetpricejob);
			testcase.log(Status.PASS, "Price value correctly match with total and price details column");

		} else {
			 System.err.println("price value mismatch with total and price details column"+ totalcostprice + "---"+ totalcostpricejob + "---" + totalnetprice + "---" + listnetpricejob);
			testcase.log(Status.FAIL, "Price value mismatch with total and price details column");
		}
		float sum = 0;
		for (int i = 2; i <= size - 1; i++) {
			WebElement totalcostpricelist = driver
					.findElement(By.xpath("(//*[@col-id='costprice'])[" + i + "]/span/a"));
			String totalcostprice2 = totalcostpricelist.getText().substring(2);
			Float T = Float.parseFloat(totalcostprice2);

			sum += T;
		}
		Float floattotalcostpricejob = Float.parseFloat(totalcostpricejob);
		Float floattotalcostpricecolounm = Float.parseFloat(totalcostprice);

		// System.out.println("Total costprice job float: " + floattotalcostpricejob);
		// System.out.println("Total costprice float: " + floattotalcostprice);
		if (arePricesEqual(sum, floattotalcostpricejob) && arePricesEqual(floattotalcostpricecolounm, sum)) {
			testcase.log(Status.PASS, "Total costprice correctly showing");
			// System.out.println("Total costprice correctly showing" + sum);
		} else {
			testcase.log(Status.FAIL, "Total costprice mismatch");
			// System.out.println("Total costprice mismatch" + sum);
		}

		
		
		


		float sum1 = 0;
		for (int i = 2; i <= size - 1; i++) {
			WebElement totalnetpricelist = driver.findElement(By.xpath("(//*[@col-id='netprice'])[" + i + "]/span/a"));
			String totalnetprice2 = totalnetpricelist.getText().substring(2);
			Float T1 = Float.parseFloat(totalnetprice2);

			sum1 += T1;
		}
		Float floatlistnetpricejob = Float.parseFloat(listnetpricejob);
		floatlistnetpricejob=floatlistnetpricejob-deliverycostfloat;
		floatlistnetpricejob = Math.round(floatlistnetpricejob * 100.0f) / 100.0f;
		
//		Float floattotalnetpricecolounm = Float.parseFloat(totalnetprice);

		System.out.println("Total netprice job float: " + floatlistnetpricejob);
		// System.out.println("Total netprice float: " + floattotalnetpricecolounm);
		if (arePricesEqual(floatlistnetpricejob, sum1)) {
			testcase.log(Status.PASS, "Total netprice correctly showing" + sum1 + "---" + floatlistnetpricejob);
			System.out.println("Total netprice correctly showing" + sum1 + "---" + floatlistnetpricejob);
		} else {
			testcase.log(Status.FAIL, "Total netprice mismatch");
			System.err.println("Total netprice mismatch" + sum1 + "---" + floatlistnetpricejob);
		}

		if (Job_page_pageobject.Gsttogglebtn.isEnabled()) {
			testcase.log(Status.PASS, "GST toggle enabled in job form");
		} else {
			// Job_page_pageobject.Gsttogglebtn.click();
			Thread.sleep(2000);
			testcase.log(Status.FAIL, "GST toggle not enabled in job form");

		}

		float jobformnetPriceValue = 0f;

		jobformnetPriceValue = Float.parseFloat(listnetpricejob);
		testcase.log(Status.INFO, "Parsed Net price: " + jobformnetPriceValue);

		float jobformGstprice = 0f;

		float jobformGstpercentValue = 0f;
		try {
			jobformGstpercentValue = Float.parseFloat(Job_page_pageobject.Gsttextbox.getAttribute("value"));
			testcase.log(Status.INFO, "Parsed GST percent: " + jobformGstpercentValue);
			System.out.println(jobformGstpercentValue + "gst percent job form");
		} catch (NumberFormatException e) {
			testcase.log(Status.WARNING,
					"Invalid GST percent: " + Job_page_pageobject.Gsttextbox.getAttribute("value"));
		}

		float jobformgrossPriceValue = Float.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"));
		testcase.log(Status.INFO, "Parsed Gross price: " + jobformgrossPriceValue);
		System.out.println(jobformgrossPriceValue + "gross price job form");

		String gststarting = prop4.getProperty("GSTpercentage").replace("%", "").trim();
		float gststartingValue = 0f;
		try {
			gststartingValue = Float.parseFloat(gststarting);
			testcase.log(Status.INFO, "Parsed GST percent: " + gststartingValue);
			System.out.println(gststartingValue + "gst percent job form");
		} catch (NumberFormatException e) {
			testcase.log(Status.WARNING, "Invalid GST percent: " + gststarting);
		}

		// float jobformGstpricecalc = ( prop4.getProperty("costpricestart")*
		// jobformnetPriceValue) / 100;
		// float jobformGstpricecalc = (gststartingValue * jobformnetPriceValue) / 100;
		//// jobformGstpricecalc = Math.round(jobformGstpricecalc * 100f) / 100f;
		// testcase.log(Status.INFO, "Calculated GST price: " + jobformGstpricecalc);
		// System.out.println(jobformGstpricecalc + "gst value calc job form*****");

		// Check gross price calculation
		String cleanedValue = totalgstpricejob.replaceAll("[^0-9.]", ""); // removes all non-numeric and non-dot characters
		float jobformGstpricecalc = Float.parseFloat(cleanedValue);

		float jobformgrossprice = jobformGstpricecalc + jobformnetPriceValue;
		jobformgrossprice = Math.round(jobformgrossprice * 100f) / 100f;

		
		System.out.println("%%%%Calculated Gross price: " + jobformgrossprice);
		System.out.println("%%%%%%%Net price from job form: " + jobformnetPriceValue);
		System.out.println(jobformgrossprice + "gross price calc job form*******");

		if (arePricesEqual(jobformgrossPriceValue, jobformgrossprice)) {
			testcase.log(Status.PASS, "Gross price" + jobformgrossprice + " correctly calculated in job form");
			System.out.println("Gross price" + jobformgrossprice + " correctly calculated in job form");
		} else {
			testcase.log(Status.FAIL, "Gross price" + jobformgrossprice + " not correctly calculated in job form");
			System.err.println("Gross price" + jobformgrossprice + " not correctly calculated in job form");

		}

		Job_page_pageobject.Gsttogglebtn.click();

		Thread.sleep(2000);

		Job_page_pageobject.Gsttextbox.click();
		Thread.sleep(2000);

		float nowjobformgrossPriceValue = Float.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"));
		float amountountstanding = Float.parseFloat(Job_page_pageobject.amountoutsatndingtextbox.getAttribute("value"));
		testcase.log(Status.INFO, "GST toggle disabled in job form");

		System.out.println(jobformgrossPriceValue + "gross price job form");
		if (arePricesEqual(nowjobformgrossPriceValue, jobformnetPriceValue)
				&& arePricesEqual(jobformnetPriceValue, amountountstanding)) {
			testcase.log(Status.PASS, "Gross price become equal to net price after disable the GST toggle in job form");
			System.out.println("Gross price become equal to net price after disable the GST toggle in job form"
					+ nowjobformgrossPriceValue + "---" + jobformnetPriceValue + "---" + amountountstanding);
		} else {
			testcase.log(Status.FAIL,
					"Gross price not become equal to net price after disable the GST toggle in job form");
			System.err.println("Gross price not become equal to net price after disable the GST toggle in job form"
					+ nowjobformgrossPriceValue + "---" + jobformnetPriceValue + "---" + amountountstanding);
		}

		Job_page_pageobject.Gsttogglebtn.click();

		Thread.sleep(2000);

		float afterjobformgrossPriceValue = Float
				.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"));
		float afteramountountstanding = Float
				.parseFloat(Job_page_pageobject.amountoutsatndingtextbox.getAttribute("value"));
		testcase.log(Status.INFO, "GST toggle disabled in job form");

		System.out.println(jobformgrossPriceValue + "gross price job form");
		if (arePricesEqual(afterjobformgrossPriceValue, jobformgrossprice)
				&& arePricesEqual(jobformgrossprice, afteramountountstanding)) {
			testcase.log(Status.PASS, "Gross price restore back after enable the GST toggle in job form");
			System.out.println("Gross price restore back after enable the GST toggle in job form"
					+ afterjobformgrossPriceValue + "---" + jobformgrossprice + "---" + afteramountountstanding);
		} else {
			testcase.log(Status.FAIL, "Gross price not restore back after enable the GST toggle in job form");
			System.err.println("Gross price not restore back after enable the GST toggle in job form"
					+ afterjobformgrossPriceValue + "---" + jobformgrossprice + "---" + afteramountountstanding);
		}

		// gross price override

		Job_page_pageobject.overridedropdown.click();
		testcase.log(Status.INFO, "Clicked on override selection dropdown");
		wait.until(ExpectedConditions.visibilityOf(Job_page_pageobject.grossoverride));
		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.grossoverride)).click();
		testcase.log(Status.INFO, "Selected gross override from the override selection dropdown and enter the value");
Thread.sleep(2000);
		String overrideValue = prop4.getProperty("grossoverridevalue");
		Job_page_pageobject.overridetextbox.clear();
		actions.moveToElement(Job_page_pageobject.overridetextbox).click().perform();

		for (char c : overrideValue.toCharArray()) {
			actions.sendKeys(String.valueOf(c)).perform();
			Thread.sleep(350); // delay 150ms between characters
		}

		Thread.sleep(4000);

		String grossoverridevalue = prop4.getProperty("grossoverridevalue");
		float grossoverridevaluefloat = Float.parseFloat(grossoverridevalue);
		float expectedgrosspriceafteroverride = Float
				.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"));

		if (arePricesEqual(expectedgrosspriceafteroverride, grossoverridevaluefloat)) {
			testcase.log(Status.PASS, "Gross price correctly override to the value entered"
					+ expectedgrosspriceafteroverride + "---" + grossoverridevaluefloat);
			System.out.println("Gross price correctly override to the value entered" + expectedgrosspriceafteroverride
					+ "---" + grossoverridevaluefloat);
		} else {
			testcase.log(Status.FAIL, "Gross price not correctly override to the value entered"
					+ expectedgrosspriceafteroverride + "---" + grossoverridevaluefloat);
			System.err.println("Gross price not correctly override to the value entered"
					+ expectedgrosspriceafteroverride + "---" + grossoverridevaluefloat);
		}

		float expectgstpriceafteroverride = 0f;
		expectgstpriceafteroverride = Float.parseFloat(Job_page_pageobject.Gsttextbox.getAttribute("value"));

		testcase.log(Status.INFO, "GST price after gross override: " + expectgstpriceafteroverride);
		System.out.println("GST price after gross override: " + expectgstpriceafteroverride);

		float expectednetpriceafteroverride = expectedgrosspriceafteroverride - expectgstpriceafteroverride;
		expectednetpriceafteroverride = Math.round(expectednetpriceafteroverride * 100.0f) / 100.0f;
		testcase.log(Status.INFO, "Calculated net price after gross override: " + expectednetpriceafteroverride);
		System.out.println("Calculated net price after gross override: " + expectednetpriceafteroverride);

		float netpricecalculationsaftergrossoverride = (grossoverridevaluefloat / (100 + gststartingValue)) * 100;
		netpricecalculationsaftergrossoverride = Math.round(netpricecalculationsaftergrossoverride * 100f) / 100f;
		testcase.log(Status.INFO, "Expected net price after gross override: " + netpricecalculationsaftergrossoverride);
		System.out.println("Expected net price after gross override: " + netpricecalculationsaftergrossoverride);

		if (arePricesEqual(expectednetpriceafteroverride, netpricecalculationsaftergrossoverride)) {
			testcase.log(Status.PASS, "Net price correctly calculated after gross override"
					+ expectednetpriceafteroverride + "---" + netpricecalculationsaftergrossoverride);
			System.out.println("Net price correctly calculated after gross override" + expectednetpriceafteroverride
					+ "---" + netpricecalculationsaftergrossoverride);
		} else {
			testcase.log(Status.FAIL, "Net price not correctly calculated after gross override"
					+ expectednetpriceafteroverride + "---" + netpricecalculationsaftergrossoverride);
			System.err.println("Net price not correctly calculated after gross override" + expectednetpriceafteroverride
					+ "---" + netpricecalculationsaftergrossoverride);
		}

		Job_page_pageobject.Gsttogglebtn.click();

		Thread.sleep(2000);

		testcase.log(Status.INFO, "GST toggle disabled after gross override in job form");

		float currentgrossPriceValuegstdisable = Float
				.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"));
		float currentnetPriceValuegstdisable = Float.parseFloat(Job_page_pageobject.netprice.getAttribute("value"));

		if (arePricesEqual(currentgrossPriceValuegstdisable, grossoverridevaluefloat)
				&& arePricesEqual(currentnetPriceValuegstdisable, grossoverridevaluefloat)) {
			testcase.log(Status.PASS,
					"Gross and Net price become equal after disable the GST toggle in job form after gross override");
			System.out.println(
					"Gross and Net price become equal after disable the GST toggle in job form after gross override"
							+ currentgrossPriceValuegstdisable + "---" + currentnetPriceValuegstdisable);
		} else {
			testcase.log(Status.FAIL,
					"Gross and Net price not become equal after disable the GST toggle in job form after gross override");
			System.err.println(
					"Gross and Net price not become equal after disable the GST toggle in job form after gross override"
							+ currentgrossPriceValuegstdisable + "---" + currentnetPriceValuegstdisable);

		}

		Job_page_pageobject.Gsttogglebtn.click();

		Thread.sleep(2000);

		testcase.log(Status.INFO, "GST toggle enabled after gross override in job form");

		float netpriceafteroverridegstenable = expectedgrosspriceafteroverride - expectgstpriceafteroverride;
		netpriceafteroverridegstenable = Math.round(netpriceafteroverridegstenable * 100.0f) / 100.0f;
		testcase.log(Status.INFO,
				"Calculated net price after gross override and gst disbale &enable: " + netpriceafteroverridegstenable);
		System.out.println(
				"Calculated net price after gross override and gst disbale &enable: " + netpriceafteroverridegstenable);

		if (arePricesEqual(netpriceafteroverridegstenable, expectednetpriceafteroverride)) {
			testcase.log(Status.PASS,
					"Net price restore back after enable the GST toggle in job form after gross override");
			System.out.println("Net price restore back after enable the GST toggle in job form after gross override"
					+ netpriceafteroverridegstenable + "---" + expectednetpriceafteroverride);
		} else {
			testcase.log(Status.FAIL,
					"Net price not restore back after enable the GST toggle in job form after gross override");
			System.err.println("Net price not restore back after enable the GST toggle in job form after gross override"
					+ netpriceafteroverridegstenable + "---" + expectednetpriceafteroverride);
		}

		// Net price override
		Job_page_pageobject.overridedropdown.click();
		testcase.log(Status.INFO, "Clicked on override selection dropdown");
		wait.until(ExpectedConditions.visibilityOf(Job_page_pageobject.netoverride));

		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.netoverride)).click();
		testcase.log(Status.INFO, "Selected net override from the override selection dropdown and enter the value");

		Thread.sleep(1000);
		String overrideValue2 = prop4.getProperty("netoverridevalue");
		Job_page_pageobject.overridetextbox.clear();
		actions.moveToElement(Job_page_pageobject.overridetextbox).click().perform();

		for (char c : overrideValue2.toCharArray()) {
			actions.sendKeys(String.valueOf(c)).perform();
			Thread.sleep(150); // delay 150ms between characters
		}

		testcase.log(Status.INFO, "Entered net override value");

		Thread.sleep(3000);

		String netoverridevalue = prop4.getProperty("netoverridevalue");
		float netoverridevaluefloat = Float.parseFloat(netoverridevalue);
		float expectednetpriceafternetoverride = Float.parseFloat(Job_page_pageobject.netprice.getAttribute("value"));

		if (arePricesEqual(expectednetpriceafternetoverride, netoverridevaluefloat)) {
			testcase.log(Status.PASS, "Net price correctly override to the value entered"
					+ expectednetpriceafternetoverride + "---" + netoverridevaluefloat);
			System.out.println("Net price correctly override to the value entered" + expectednetpriceafternetoverride
					+ "---" + netoverridevaluefloat);
		} else {
			testcase.log(Status.FAIL, "Net price not correctly override to the value entered"
					+ expectednetpriceafternetoverride + "---" + netoverridevaluefloat);
			System.err.println("Net price not correctly override to the value entered"
					+ expectednetpriceafternetoverride + "---" + netoverridevaluefloat);
		}

		float expectgstpriceafternetoverride = Float
				.parseFloat(Job_page_pageobject.Gsttextbox.getAttribute("value"));

		testcase.log(Status.INFO, "GST price after net override: " + expectgstpriceafternetoverride);

		System.out.println("GST price after net override: " + expectgstpriceafternetoverride);

		float calculatedgstafternetoverride = (netoverridevaluefloat * gststartingValue) / 100;
		calculatedgstafternetoverride = Math.round(calculatedgstafternetoverride * 100.0f) / 100.0f;

		if (arePricesEqual(expectgstpriceafternetoverride, calculatedgstafternetoverride)) {
			testcase.log(Status.PASS, "GST price correctly calculated after net override"
					+ expectgstpriceafternetoverride + "---" + calculatedgstafternetoverride);
			System.out.println("GST price correctly calculated after net override" + expectgstpriceafternetoverride
					+ "---" + calculatedgstafternetoverride);
		} else {
			testcase.log(Status.FAIL, "GST price not correctly calculated after net override"
					+ expectgstpriceafternetoverride + "---" + calculatedgstafternetoverride);
			System.err.println("GST price not correctly calculated after net override" + expectgstpriceafternetoverride
					+ "---" + calculatedgstafternetoverride);
		}

		// float actualgrosspriceafternetoverride
		// =Job_page_pageobject.Grosspricetextbox.getAttribute("value") != null
		// ?
		// Float.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"))
		// : 0f;

		float actualgrosspriceafternetoverride = Float
				.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"));

		System.out.println("Actual gross price after net override: ********" + actualgrosspriceafternetoverride);

		float expectedgrosspriceafternetoverride = netoverridevaluefloat + expectgstpriceafternetoverride;
		expectedgrosspriceafternetoverride = Math.round(expectedgrosspriceafternetoverride * 100.0f) / 100.0f;

		if (arePricesEqual(actualgrosspriceafternetoverride, expectedgrosspriceafternetoverride)) {
			testcase.log(Status.PASS, "Gross price correctly calculated after net override"
					+ actualgrosspriceafternetoverride + "---" + expectedgrosspriceafternetoverride);
			System.out.println("Gross price correctly calculated after net override" + actualgrosspriceafternetoverride
					+ "---" + expectedgrosspriceafternetoverride);
		} else {
			testcase.log(Status.FAIL, "Gross price not correctly calculated after net override"
					+ actualgrosspriceafternetoverride + "---" + expectedgrosspriceafternetoverride);
			System.err.println(
					"Gross price not correctly calculated after net override" + actualgrosspriceafternetoverride
							+ "---" + expectedgrosspriceafternetoverride);
		}

		// Discount % calculation
		Job_page_pageobject.overridedropdown.click();
		testcase.log(Status.INFO, "Clicked on override selection dropdown");
		wait.until(ExpectedConditions.visibilityOf(Job_page_pageobject.netoverride));

		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.discountoverridepercent)).click();
		testcase.log(Status.INFO, "Selected net override from the override selection dropdown and enter the value");

		Thread.sleep(3000);

		float beforegrosspricediscount = Float.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"));

		float beforenetpricediscount = Float.parseFloat(Job_page_pageobject.netprice.getAttribute("value"));

		float beforegstpricediscount = Float.parseFloat(Job_page_pageobject.Gsttextbox.getAttribute("value"));

		float beforeamountoutstandingdiscount = Float
				.parseFloat(Job_page_pageobject.amountoutsatndingtextbox.getAttribute("value"));

		System.out.println("before gross price discount" + beforegrosspricediscount);
		System.out.println("before net price discount" + beforenetpricediscount);
		System.out.println("before gst price discount" + beforegstpricediscount);
		System.out.println("before amount outstanding discount" + beforeamountoutstandingdiscount);

		// Job_page_pageobject.overridetextbox.clear();
		// Job_page_pageobject.overridetextbox.sendKeys(prop4.getProperty("discountpercentage"));

		String disoverrideValue2 = prop4.getProperty("discountpercentage");
		Job_page_pageobject.overridetextbox.clear();
		actions.moveToElement(Job_page_pageobject.overridetextbox).click().perform();

		for (char c : disoverrideValue2.toCharArray()) {
			actions.sendKeys(String.valueOf(c)).perform();
			Thread.sleep(250); // delay 150ms between characters
		}

		testcase.log(Status.INFO, "Entered discount % override value");

		Thread.sleep(4000);

		float aftergrosspricediscount = Float.parseFloat(Job_page_pageobject.Grosspricetextbox.getAttribute("value"));

		float afternetpricediscount = Float.parseFloat(Job_page_pageobject.netprice.getAttribute("value"));

		float aftergstpricediscount = Float.parseFloat(Job_page_pageobject.Gsttextbox.getAttribute("value"));

		float afteramountoutstandingdiscount = Float
				.parseFloat(Job_page_pageobject.amountoutsatndingtextbox.getAttribute("value"));

		System.out.println("after gross price discount" + aftergrosspricediscount);
		System.out.println("after net price discount" + afternetpricediscount);
		System.out.println("after gst price discount" + aftergstpricediscount);
		System.out.println("after amount outstanding discount" + afteramountoutstandingdiscount);

		
		
		float netpricewithoutdelevery = beforenetpricediscount - deliverycostfloat;
		
		System.out.println("net price without delivery cost:-->> " + netpricewithoutdelevery);
		
		float nn1 = netpricewithoutdelevery * (Float.parseFloat(prop4.getProperty("discountpercentage")) / 100);
		nn1 = Math.round(nn1 * 100.0f) / 100.0f;
		System.out.println("Discount amount calcualted:-->> " + nn1);
		float netpricediscountcalculation = beforenetpricediscount - nn1;
		netpricediscountcalculation = Math.round(netpricediscountcalculation * 100.0f) / 100.0f;
		
		
		
		

		if (arePricesEqual(afternetpricediscount, netpricediscountcalculation)) {
			testcase.log(Status.PASS, "Net price correctly calculated after discount %" + afternetpricediscount + "---"
					+ netpricediscountcalculation);
			System.out.println("Net price correctly calculated after discount %" + afternetpricediscount + "---"
					+ netpricediscountcalculation);

		} else {
			testcase.log(Status.FAIL,
					"Net price not correctly calculated after discount %" + afternetpricediscount + "---"
							+ netpricediscountcalculation);
			System.err.println("Net price not correctly calculated after discount %" + afternetpricediscount + "---"
					+ netpricediscountcalculation);

		}

		float Gstpricecalcdiscount = (afternetpricediscount * gststartingValue) / 100;
		Gstpricecalcdiscount = Math.round(Gstpricecalcdiscount * 100f) / 100f;
		testcase.log(Status.INFO, "Calculated GST price: " + Gstpricecalcdiscount);
		System.out.println(Gstpricecalcdiscount + "gst value calc job form*****");

		if (arePricesEqual(aftergstpricediscount, Gstpricecalcdiscount)) {
			testcase.log(Status.PASS, "GST price correctly calculated after discount %" + aftergstpricediscount + "---"
					+ Gstpricecalcdiscount);
			System.out.println("GST price correctly calculated after discount %" + aftergstpricediscount + "---"
					+ Gstpricecalcdiscount);
		} else {
			testcase.log(Status.FAIL,
					"GST price not correctly calculated after discount %" + aftergstpricediscount + "---"
							+ Gstpricecalcdiscount);
			System.err.println("GST price not correctly calculated after discount %" + aftergstpricediscount + "---"
					+ Gstpricecalcdiscount);

		}

		float grosspricecalculation = netpricediscountcalculation + Gstpricecalcdiscount;
		grosspricecalculation = Math.round(grosspricecalculation * 100f) / 100f;
		System.out.println("Gross price calculation after discount % ********" + grosspricecalculation);

		if (arePricesEqual(aftergrosspricediscount, grosspricecalculation)) {
			testcase.log(Status.PASS,
					"Gross price correctly calculated after discount % " + aftergrosspricediscount + "---"
							+ grosspricecalculation);
			System.out.println("Gross price correctly calculated after discount % " + aftergrosspricediscount + "---"
					+ grosspricecalculation);
		} else {
			testcase.log(Status.FAIL,
					"Gross price not correctly calculated after discount % " + aftergrosspricediscount + "---"
							+ grosspricecalculation);
			System.err
					.println("Gross price not correctly calculated after discount % " + aftergrosspricediscount + "---"
							+ grosspricecalculation);
		}

		//
		// float nn2 = beforegrosspricediscount *
		// (Float.parseFloat(prop4.getProperty("discountpercentage")) / 100);
		// float grosspricecalculation = beforegrosspricediscount - nn2;
		// grosspricecalculation = Math.round(grosspricecalculation * 100f) / 100f;

		if (arePricesEqual(aftergrosspricediscount, afteramountoutstandingdiscount)) {

			testcase.log(Status.PASS, "Amount outstanding correctly match with gross price after discount %"
					+ aftergrosspricediscount + "---" + afteramountoutstandingdiscount);
			System.out.println("Amount outstanding correctly match with gross price after discount %"
					+ aftergrosspricediscount + "---"
					+ afteramountoutstandingdiscount);
		} else {
			testcase.log(Status.FAIL, "Amount outstanding not correctly match with gross price after discount %"
					+ aftergrosspricediscount + "---" + afteramountoutstandingdiscount);
			System.err.println("Amount outstanding not correctly match with gross price after discount %"
					+ aftergrosspricediscount + "---"
					+ afteramountoutstandingdiscount);
		}

		Thread.sleep(2000);

		Job_page_pageobject.overridedropdown.click();
		testcase.log(Status.INFO, "Clicked on override selection dropdown");
		Job_page_pageobject.overrideselection.click();

		testcase.log(Status.INFO, "Clicked on override selection dropdown");
		Thread.sleep(2000);

		String totalgstpricejobnow = Job_page_pageobject.Gsttextbox.getAttribute("value");
		String totalgrosspricejobnow = Job_page_pageobject.Grosspricetextbox.getAttribute("value");
		String totalnetpricejobnow = Job_page_pageobject.netprice.getAttribute("value");

		if (totalgstpricejob.equals(totalgstpricejobnow) && totalgrosspricejob.equals(totalgrosspricejobnow)
				&& totalnetpricejob.equals(totalnetpricejobnow)) {

			testcase.log(Status.PASS, "All price values restored back after clearing the override selection");
		} else {
			testcase.log(Status.FAIL, "Price values not restored back after clearing the override selection");

		}
		
		Job_page_pageobject.roundtogglebtn.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Clicked on round toggle button to enable the round off for gross price");
		String totalgrosspriceafterround= Job_page_pageobject.Grosspricetextbox.getAttribute("value");
		
		BigDecimal bd = new BigDecimal(totalgrosspricejobnow);

	
		BigDecimal rounded = bd.setScale(0, RoundingMode.CEILING);

		
		String afterround = rounded.setScale(2).toPlainString();
		
		
		
		if(totalgrosspriceafterround.equals(afterround)) {
            testcase.log(Status.PASS, "Gross price correctly rounded after enable the round toggle"+ totalgrosspriceafterround + "---" + afterround);
            System.out.println("Gross price correctly rounded after enable the round toggle" + totalgrosspriceafterround + "---" + afterround);}
		        else {
					testcase.log(Status.FAIL, "Gross price not correctly rounded after enable the round toggle"+ totalgrosspriceafterround + "---" + afterround);
					System.err.println("Gross price not correctly rounded after enable the round toggle"
							+ totalgrosspriceafterround + "---" + afterround);
		        }
		
		
		Job_page_pageobject.roundtogglebtn.click();
		Thread.sleep(2000);
		testcase.log(Status.INFO, "Clicked on round toggle button to disable the round off for gross price");
		String totalgrosspriceafterround2= Job_page_pageobject.Grosspricetextbox.getAttribute("value");
		
		if (totalgrosspriceafterround2.equals(totalgrosspricejobnow)) {
			testcase.log(Status.PASS, "Gross price correctly restore back after disable the round toggle");
			System.out.println("Gross price correctly restore back after disable the round toggle"
					+ totalgrosspriceafterround2 + "---" + totalgrosspricejobnow);
		} else {
			testcase.log(Status.FAIL, "Gross price not correctly restore back after disable the round toggle");
			System.err.println("Gross price not correctly restore back after disable the round toggle"
					+ totalgrosspriceafterround2 + "---" + totalgrosspricejobnow);
		}
		
		

		wait.until(ExpectedConditions.visibilityOf(Job_page_pageobject.showmorebtn));
		wait.until(ExpectedConditions.elementToBeClickable(Job_page_pageobject.showmorebtn)).click();

	}

}
