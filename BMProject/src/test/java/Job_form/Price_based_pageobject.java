package Job_form;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Price_based_pageobject {
	
	
	@FindBy(xpath = "//*[@id='accordionExample']/div[2]/div[2]/div/form/div/div[2]/label/div")
	public static WebElement over4ridebutton;
	
	@FindBy(xpath = "//*[@id='accordionExample']/div[2]/div[2]/div/form/div/div[3]/input[1]")
	public static WebElement costprice;
	
	@FindBy(xpath = "//*[@id='collapseTwo']/div/form/div/div[9]/input")
	public static WebElement netprice;
	
	@FindBy(xpath = "//*[@id='collapseTwo']/div/form/div/div[2]/input")
	public static WebElement netprice1;
	
	@FindBy(xpath = "//*[@id='collapseTwo']/div/form/div/div[11]/input")
	public static WebElement GSTprice;
	
	@FindBy(xpath = "//*[@id='collapseTwo']/div/form/div/div[4]/input")
	public static WebElement GSTprice1;
	
	@FindBy(xpath = "//*[@id='collapseTwo']/div/form/div/div[9]/div/label/div")
	public static WebElement orderGSTtoggle;
	
	 @FindBy(xpath = "//*[normalize-space(text())='Total gross price']//following::input[1]")
	public static WebElement toatlgrossprice;
	 
	 @FindBy(xpath = "//*[@id='collapseTwo']/div/form/div/div[6]/input")
	 public static WebElement totalgrossprice1;
	 
//	@FindBy(xpath = "//*[text()='Total gross price']/following::input[1]")
//	public static WebElement toatlgrosspricee;

	@FindBy(xpath = "(//*[@col-id='costprice'])[2]/span/a")
	public static WebElement rolleritem;
	
	@FindBy(xpath = "(//*[@col-id='netprice'])[2]/span/a")
	public static WebElement rollernet;
	
	
	@FindBy(xpath = "(//*[@col-id='vat'])[2]/span/a")
	public static WebElement rollerGST;
	
	@FindBy(xpath = "(//*[@col-id='grossprice'])[2]/span/a")
	public static WebElement rollergross;
	
	@FindBy(xpath = "//*[@name='costpricevalue']")
	public static WebElement totalcostpricejob;
	
	@FindBy(xpath = "//*[@name='deliverycostvalue']")
	public static WebElement deliverycotjob;
	
	@FindBy(xpath = "//*[@name='listnetprice']")
	public static WebElement listnetpricejob;

	@FindBy(xpath = "//*[@name='netprice']")
	public static WebElement netpricejob;
	
	@FindBy(xpath = "//*[@name='vatvalue']")
	public static WebElement GSTpricejob;
	
	@FindBy(xpath = "//*[@name='grosspricevalue']")
	public static WebElement grosspricejob;
	
	@FindBy(xpath = "(//*[@name='outstandingamount'])[1]")
	public static WebElement amtoutstandingjob;
	
	@FindBy(xpath = "//*[@id='grossprofit']")
	public static WebElement grossprofit;
	
	@FindBy(xpath = "//*[@id='pricedet']/div/mat-tab-body[1]/div/div/div/button")
	public static WebElement showmore;
	
	@FindBy(xpath = "//select[@id='vatpercent']")
	public static WebElement GSTPercentage;
	
	
	
	@FindBy(xpath = "//*[@id='dropdownMenuLink_orderform_one']")
	public static WebElement overridesectiondropdown;
	
	@FindBy(xpath = "//*[@id='dropdownMenuLink_orderform_one']//following::a[1]")
	public static WebElement overrideselection;
	
	@FindBy(xpath = "//*[@id='dropdownMenuLink_orderform_one']//following::a[2]")
	public static WebElement grossoverride;
	
	@FindBy(xpath = "//*[@id='dropdownMenuLink_orderform_one']//following::a[3]")
	public static WebElement netoverride;
	
	@FindBy(xpath = "//*[@id='dropdownMenuLink_orderform_one']//following::a[4]")
	public static WebElement discountpercent;
	
	@FindBy(xpath = "//*[@id='collapseTwo']/div/form/div/div[6]/input[1]")
	public static WebElement overidebox;
	
	@FindBy(xpath = "(//*[@col-id='overridenetprice'])[2]")
	public static WebElement overridenetprice1;
	
	
	@FindBy(xpath = "//*[@id='sampleModal1']/following::mat-tab-header/div[2]/div/div/div[2]")
	public static WebElement productiontab;
	
	@FindBy(xpath = "//*[@id='heightchanges']//span[text()='Price table cost']/following::div[4]/input")
	public static WebElement pricetablesellingprice;
	
	@FindBy(xpath = "//*[@id='heightchanges']//span[text()='Price table cost']/following::div[3]/input")
	public static WebElement pricetablecost;

	
}
