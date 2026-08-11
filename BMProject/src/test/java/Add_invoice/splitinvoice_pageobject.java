package Add_invoice;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class splitinvoice_pageobject {
	
	@FindBy(xpath = "//*[@id='pricedet']/mat-tab-header/div[2]/div/div/div[2]/div")
	public static WebElement invoicepayment;
	
	
	@FindBy(xpath = "//*[@id='pricedet']/div/mat-tab-body[2]/div/div/div[2]/button[3]")
	public static WebElement plusinvoice;
	
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[1]/div/div/label[1]/p")
	public static WebElement fullinvoicebutton;
	
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[1]/div/div/label[2]/p")
	public static WebElement splitinvoicebutton;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[2]/div[3]/div[2]/div/table/tr[8]/td[1]/div/div/select")
	public static WebElement selectinvoicetype;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[2]/div[3]/div[2]/div/table/tr[8]/td[2]/b/span/input")
	public static WebElement enterinvoicetypeamount;
	
	@FindBy(xpath = "//*[normalize-space(text())='Total invoice amount']//following::td")
	public static WebElement totalinvoiceamountsplit;
	
	@FindBy(xpath = "//*[normalize-space(text())='Allocate payment']")
	public static WebElement allocatedamount;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']")
	public static WebElement invoicepage;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[3]//*[text()='Create']")
	public static WebElement createinvoice;
	
	@FindBy(xpath = "//*[@class='paymentDate']/div[1]/div[2]/igx-date-picker/igx-input-group/div[1]/div/input")
	public static WebElement paymentduedate;
	
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[3]/div[2]/button[2]")
	public static WebElement cancelinvoicepopup;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[2]/div[1]/div[2]/label[1]/span")
	public static WebElement quantityradiobutton;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[2]/div[1]/div[2]/label[2]/span")
	public static WebElement totalradiobutton;
	
//	@FindBy(xpath = "//*[@id='invoiceAdd']/div/div/div[2]/div[3]/div[2]/div/table/tr[4]/td[1]/div/div/select")
//	public static WebElement selecttotalinvoice;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div/div/div[2]/div[3]/div[2]/div/table/tr[4]/td[2]/b/input")
	public static WebElement enterinvoiceamount;
	
	@FindBy(xpath = "(//*[text()='Invoice No']/following::input[1])[1]")
	public static WebElement invoicenobox;
	
	@FindBy(xpath = "//*[@class='NewinvoiceTable']/table/tbody/tr/td[1]/p")
	public static WebElement invoicenumber;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div/div/div[1]/h5")
	public static WebElement invoicenumberpopup;
	
//	@FindBy(xpath = "//*[@id='wholesave']/../p")
//	public static WebElement invoicelockmsg;
//	
	
	
	@FindBy(xpath = "//*[@id='wholesave']")
	public static WebElement wholejobssave;
	
	@FindBy(xpath = "(//*[text()='Invoice No'])[1]//following::input[1]")
	public static WebElement InvoiceNoBox;
	
	@FindBy(xpath = "//*[@name='grosspricevalue']")
	public static WebElement grossprice;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[2]/div[3]/div[2]/div/table/tr[8]/td[2]")
	public static WebElement totalinvoiceamount;
	
	@FindBy(xpath = "//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[1]/p")
	public static WebElement invoicenumbertable;
	
	@FindBy(xpath = "//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[2]")
	public static WebElement invoicedatetable;
	
	@FindBy(xpath = "//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[3]")
	public static WebElement invoicetotalamounttable;
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[4])[1]")
	public static WebElement firstinvoicetablethreedot;
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[4])[4]")
	public static WebElement finalinvoicetablethreedot;
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[4])[1]/div/div/button[1]")
	public static WebElement invoicetableaddpayment;
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[4])[1]/div/div/button[3]")
	public static WebElement invoicedelete;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public static WebElement deleteinvoiceconfirm;
	
	
	@FindBy(xpath = "//*[normalize-space(text())='Invoice No']//following::input[1]")
	public static WebElement invoicenoheading;
	
	@FindBy(xpath = "//*[@class='NewinvoiceTable']/following::button[2]")
	public static WebElement Addpaymentbutton;
	
	
	@FindBy(xpath = "//*[@name='invoiceno']")
	public static WebElement invoicenopayment;
	
	@FindBy(xpath = "//*[@name='amountoutstanding']")
	public static WebElement paymentoutstanding;
	
	@FindBy(xpath = "//*[@name='paymenttype']")
	public static WebElement paymenttype;
	
	@FindBy(xpath = "//*[@name='paymentmethod']")
	public static WebElement paymentmethod;
	
	@FindBy(xpath = "//*[@name='amount']")
	public static WebElement paymentamount;
	
	@FindBy(xpath = "//*[@name='userid']")
	public static WebElement paymentuser;
	
	@FindBy(xpath = "//*[@id='paiddate']/igx-input-group/div[1]/div/input")
	public static WebElement paymentdate;
	
	@FindBy(xpath = "//*[@id='paiddate']/igx-input-group/div[1]/igx-prefix/igx-icon")
	public static WebElement dateicon;
	
	@FindBy(xpath = "//*[@name='decription']")
	public static WebElement notes;
	
	@FindBy(xpath = "(//*[@id='addpaymentModal']//following::button)[1]")
	public static WebElement savepayment;
	
	
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[1]/p)[2]")
	public static WebElement paymenttypetable;
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[2])[2]")
	public static WebElement paymentdatetable;
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[3])[2]")
	public static WebElement secondpaymentamounttable;
	
	
	
	@FindBy(xpath = "(//*[@id='addpaymentModal']//following::button)[3]")
	public static WebElement saveeditpayment;
	
	@FindBy(xpath = "//*[@class='NewinvoiceTable']/following::button[1]")
	public static WebElement showmore;

	@FindBy(xpath = "//*[@id='paymentlistmodal']/form/div[3]/div/button[2]")
	public static WebElement addpaymentinvoiceinfo;
	
	@FindBy(xpath = "//*[@id='invoiceAdd']/div[3]/div[1]/button[1]")
	public static WebElement addpaymentinvoiceinfosplit;
	
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[3])[3]")
	public static WebElement thirdpaymentamounttable;
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[3])[4]")
	public static WebElement forthpaymentamounttable;
	
	@FindBy(xpath = "//*[@id='pricedet']/mat-tab-header/div[2]/div/div/div[1]/div")
	public static WebElement pricedetails;
	
	@FindBy(xpath="//*[@id='pricedet']/div/mat-tab-body[1]/div/div/div/button")
	public static WebElement showmorepricedetails;
	
	@FindBy(xpath = "(//*[@name='totalpaid'])[1]")
	public static WebElement totalpaidbox;
	

	
	@FindBy(xpath = "//*[@id='creditlimit']")
	public static WebElement creditlimit;
	
	@FindBy(xpath = "//*[@id='creditbalance']")
	public static WebElement creditavailable;
	
	@FindBy(xpath = "(//*[@name='outstandingamount'])[1]")
	public static WebElement outstandingbox;
	
	
	@FindBy(xpath = "(//*[@class='NewinvoiceTable']/table[2]/tbody/tr/td[4])[4]/div/div/button[2]")
	public static WebElement finalpaymentdelete;
	

	@FindBy(xpath = "//*[@id='paymentdeletepopup']/div[3]/button[1]")
	public static WebElement deletepaymentconfirm;
	
	@FindBy(xpath = "//*[@class='NewinvoiceTable']/following::button[3]")
	public static WebElement invioceplus;
	
	@FindBy(xpath = "//*[@id='paymentlistmodal']/form/div[1]/span/i")
	public static WebElement invoicepaymentpopupclose;
}
