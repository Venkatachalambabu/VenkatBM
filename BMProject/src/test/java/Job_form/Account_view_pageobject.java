package Job_form;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Account_view_pageobject {
	
	@FindBy(xpath="//*[@id='threeDotDropDown']")
	public static WebElement globalthreedot;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[2]")
	public static WebElement viewtag;
	
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[2]/div/button[1]")
	public static WebElement Account_Viewtag;
	
	
	@FindBy(xpath = "(//*[normalize-space(text())='Pricing'])[1]")
	public static WebElement pricingtag;
	
	@FindBy(xpath = "//*[@name='contactpricing']")
	public static WebElement vatratecheckbox;
	
	@FindBy(xpath = "//*[@id='vatrate']")
	public static WebElement VatRatetext;
	
	@FindBy(xpath = "//*[@id='defdeliverycost']")
	public static WebElement  deliverycost;
	
	@FindBy(xpath = "//*[@title='Pricing Group / Materials Discount']")
	public static WebElement pricegroupdiscounttag;
	
	@FindBy(xpath = "//*[normalize-space(text())='Add Discount']")
	public static WebElement adddiscountbtn;
	
	@FindBy(xpath = "//*[@id='pricetabledis']/div[1]/h5")
	public static WebElement pricegroupdiscountheading;
	
	@FindBy(xpath = "//*[@id='discount']")
	public static WebElement adddiscountpricegroup;
	
	@FindBy(xpath = "//*[@id='pricetabledis']/div[2]/div/div[5]/label/div")
	public static WebElement overridetoggle;
	
	@FindBy(xpath = "//*[@name='assignrole']/div/div/span")
	public static WebElement selectproduct;
	
	@FindBy(xpath = "//*[@name='searchProduct']")
	public static WebElement searchproduct;
	
	@FindBy(xpath = "//*[@role='option']")
	public static WebElement selectproductoption;
	
	@FindBy(xpath = "//*[@id='pricetabledis']/div[2]/div/div[9]/ng-multiselect-dropdown/div/div/span")
	public static WebElement selectpricegroup;
	
	@FindBy(xpath = "//*[@id='pricetabledis']//input[@placeholder='Search']")
	public static WebElement searchpricegroup;
	
	
	@FindBy(xpath = "(//*[@class='dropdown-list'])[2]/ul[1]/li[1]")
	public static WebElement selectpricegroupoption;
	
	@FindBy(xpath = "//*[@id='pricetabledis']/div[3]/button[1]")
	public static WebElement pricediscountsavebtn;
	
	@FindBy(xpath = "//*[@id='pricetabledis']/div[3]/button[2]")
	public static WebElement pricediscountcancelbtn;
	
	
	@FindBy(xpath = "(//*[@col-id='productname']/span/a)[1]")              
	public static WebElement productroller1;
	
	@FindBy(xpath = "//*[@id='priceUpdateModal']")
	public static WebElement pricewarningpopup;
	
	@FindBy(xpath = "//*[@id='priceUpdateModal']/div[3]/button[1]")
	public static WebElement pricewarningpopupupdatebtn;
	
	
	@FindBy(xpath = "//*[@id='sampleModal1']/following::mat-tab-header/div[2]/div/div/div[2]")
	public static WebElement productiontab;
	
	@FindBy(xpath = "//*[@id='adddiscountform']/div[1]/h5")
	public static WebElement optiondiscountheading;
	
	@FindBy(xpath = "//*[@id='heightchanges']//span[text()='Price table cost']/following::div[4]/input")
	public static WebElement pricetablecost;
	
	@FindBy(xpath = "//*[@class='copybtn']/preceding::button[2]")
	public static WebElement productsave2;
	
	@FindBy(xpath = "//*[@class='copybtn']/following::button[1]")
	public static WebElement productcancelbtn;
	
	@FindBy(xpath = "//*[@title='Option Discount']")
	public static WebElement optiondiscounttag;
	
//	@FindBy(xpath = "//*[normalize-space(text())='Add Option Discount']")
//	public static WebElement addoptiondiscountbtn;
	
	@FindBy(xpath = "//*[@id='common_discount']")
	public static WebElement adddiscountoption;
	
	@FindBy(xpath = "//*[@class='option_name']/div/div/div")
	public static WebElement optionname;
	
	@FindBy(xpath = "(//*[@aria-label='Option Name Filter Input'])[2]")
	public static WebElement optionsearch;
	
	@FindBy(xpath = "(//*[@col-id='Option Name'])[2]")
	public static WebElement optionselect;
	
	@FindBy(xpath = "//*[@id='adddiscountform']/div[2]/div/div[9]/ng-multiselect-dropdown/div/div[1]/span")
	public static WebElement selectproductoptiondiscount;
	
	@FindBy(xpath = "//*[@id='adddiscountform']/div[2]/div/div[9]//input[@placeholder='Search']")
	public static WebElement searchproductoptiondiscount;
	
	@FindBy(xpath = "//*[@id='adddiscountform']/div[2]/div/div[9]/ng-multiselect-dropdown/div/div[2]/ul[2]/li/div")
	public static WebElement selectproductoptiondiscountoption;
	
	@FindBy(xpath = "//*[@id='adddiscountform']/div[3]/button[1]")
	public static WebElement optiondiscountsavebtn;
	
	
	@FindBy(xpath = "//*[@title='Payment Info']")
	public static WebElement paymentinfotag;
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[1]/div/div/div[1]/span")
	public static WebElement invoiceowedvalue;
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[1]/div/div/div[2]/span")
	public static WebElement overdue;
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[2]/div[1]/div[2]/input")
	public static WebElement invoiceduedate;
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[2]/div[1]/div[2]/select")
	public static WebElement invoiceduedatecondition;
	
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[2]/div[3]/div[2]/textarea")
	public static WebElement invoiceduedatedescription;
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[3]/div[1]/div[2]/div/input")
	public static WebElement addcreditsbox;
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[3]/div[1]/div[2]/div/div/div/button[2]")
	public static WebElement addcreditplusbtn;
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[3]/div[1]/div[2]/div/div/div/button[1]")
	public static WebElement addcreditminusbtn;
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[3]/div[2]/div[2]/input")
	public static WebElement creditlimitvalue;	
	
	@FindBy(xpath = "//*[@id='v-pills-accountinfo']/app-accountinfo/div[1]/div[1]/div/div[3]/div[3]/div[2]/input")
	public static WebElement creditavailablevalue;
	
	
	@FindBy(xpath = "(//*[@col-id='paid_status'])[2]/div/span/span")
	public static WebElement paymentstatus1st;
	
	@FindBy(xpath = "(//*[@col-id='number'])[2]/div/span")
	public static WebElement invoicenumber1st;
	
	@FindBy(xpath = "(//*[@id='exampleModalCenterTitle'])[1]")
	public static WebElement batchpaymentheading;
	
	@FindBy(xpath = "//*[normalize-space(text())='Batch Payment']")
	public static WebElement batchpaymentbtn;
	
	@FindBy(xpath = "(//*[@id='bulkpayment_grid']//*[@type='checkbox'])[1]")
	public static WebElement batchpaymentcheckbox;
	
	@FindBy(xpath = "//*[@id='bulkpayment']/div/div/div[2]/div[2]/input")
	public static WebElement selectedjobamount;
	
	@FindBy(xpath = "//*[@id='bulkpayment']/div/div/div[2]/div[2]/button")
	public static WebElement batchpaymentapplybtn;
	
	
	@FindBy(xpath = "(//*[@id='exampleModalCenterTitle'])[2]")
	public static WebElement addpaymentheading;
	
	@FindBy(xpath = "//*[@name='surchargeamount']")
	public static WebElement paymentamount;
	
	@FindBy(xpath = "//*[@formcontrolname='invoiceNo']/div/div[1]/span/span")
	public static WebElement paymentfor;
	
	@FindBy(xpath = "//*[@formcontrolname='paymentType']/div/div[1]")
	public static WebElement paymenttype;
	
	
	@FindBy(xpath = "//*[@class='cdk-overlay-pane']/div/div/mat-option[2]")
	public static WebElement selectpaymenttype;
	
	@FindBy(xpath = "//*[@formcontrolname='paymentMethod']/div/div[1]")
	public static WebElement paymentmethod;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-pane']/div/div/mat-option[2]")
	public static WebElement selectpaymentmethod;
	
	@FindBy(xpath = "//*[@formcontrolname='notes']")
	public static WebElement notes;
	
	@FindBy(xpath = "//*[@id='addpayment']/div/div/div[3]/button[1]")
	public static WebElement savepaymentbtn;
	
	@FindBy(xpath = "(//*[@id='v-pills-accountinfo']//*[@name='right'])[1]/div[1]/div/div/span/app-action-btn/div/div/div/button")
	public static WebElement threedot;
	
	@FindBy(xpath = "(//*[@id='v-pills-accountinfo']//*[@name='right'])[1]/div[1]/div/div/span/app-action-btn/div/div/div/div")
	public static WebElement delete;
	
	@FindBy(xpath = "//*[@class='sucess del']/div/button[1]")
	public static WebElement deleteokaybtn;
	

}
