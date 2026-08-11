package Job_form;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Job_page_pageobject {

	
	
	

	@FindBy(xpath="(//div[@class='ag-pinned-left-header']//input[@type='checkbox'])[1]")
	public static WebElement checkbox;
	
	@FindBy(xpath="//div//button//i[@class='fas fa-ellipsis-h']")
	public static WebElement glothreedot;
	
	@FindBy(xpath="//*[text()='Copy']")
	public static WebElement copy_button;
	
	
	@FindBy(xpath="//*[text()='Paste']")
	public static WebElement paste_btn;
	
	
	@FindBy(xpath="(//*[@name='costpricevalue'])[1]")
	public static WebElement Totalcostprice;
	
	@FindBy(xpath="(//*[@name='costpriceoverride'])[1]/following::div[1]")
	public static WebElement totalcostpricetoggle;
	
	@FindBy(xpath="(//*[@id='drop_menu'])[1]")
	public static WebElement deliverycostbox;
	
	@FindBy(xpath="(//*[@name='deliverycostid'])[1]/div/div[2]")
	public static WebElement deliverycostarrowbtn;
	
	
	
	@FindBy(xpath="(//*[@name='listnetprice'])[1]")
	public static WebElement Listnetprice;
	

	
	
	@FindBy(xpath="(//*[@name='overridevalue'])[1]")
	public static WebElement overridetextbox;
	
	@FindBy(xpath="(//*[@name='netprice'])[1]")
	public static WebElement netprice;
	
	
	@FindBy(xpath="(//*[@name='vatvalue'])[1]")
	public static WebElement Gsttextbox;
	
	@FindBy(xpath="(//*[@id='round-off'])[2]")
	public static WebElement Gsttogglebtn;
	
	
	@FindBy(xpath="(//*[@name='grosspricevalue'])[1]")
	public static WebElement Grosspricetextbox;
	
	@FindBy(xpath="(//*[@id='round-off'])[3]")
	public static WebElement roundtogglebtn;

	
	@FindBy(xpath="(//*[@name='totalpaid'])[1]")
	public static WebElement totalpaidtextbox;
	
	@FindBy(xpath="(//*[@name='outstandingamount'])[1]")
	public static WebElement amountoutsatndingtextbox;
	
	@FindBy(xpath="//*[@id='pricedet']/div/mat-tab-body[1]/div/div/div/button")
	public static WebElement showmorebtn;
	

	@FindBy(xpath="(//*[@name='warrantyvalue'])[1]")
	public static WebElement warrantytextbox;
	
	@FindBy(xpath="(//*[@id='round-off'])[4]")
	public static WebElement warrantytogglebtn;
	
	@FindBy(xpath="//*[@id='dropdownMenuLink3']//following::div[1]/a[2]")
	public static WebElement grossoverride;
	
	@FindBy(xpath="//*[@id='dropdownMenuLink3']//following::div[1]/a[3]")
	public static WebElement netoverride;
	
	@FindBy(xpath="//*[@id='pricedet']//*[@id='dropdownMenuLink3']")
	public static WebElement overridedropdown;
	
	@FindBy(xpath="//*[@id='pricedet']//*[@id='dropdownMenuLink3']/following::div[1]/a[1]")
	public static WebElement overrideselection;
	
	@FindBy(xpath="//*[@id='dropdownMenuLink3']//following::div[1]/a[4]")
	public static WebElement discountoverridepercent;
	
	@FindBy(xpath="//*[@id='dropdownMenuLink3']//following::div[1]/a[5]")
	public static WebElement discountoverridefix;
	
}
