package Job_form;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class All_activities_pageobject {
	
	@FindBy(xpath = "//*[@id='notesshowmore']//mat-tab-header/div[2]/div/div/div[1]/div")
	public static WebElement allactivites;
	
	@FindBy(xpath = "//*[@id='notesshowmore']/div/mat-tab-body[1]/div/div[2]/div/button")
	public static WebElement showmore;
	
	@FindBy(xpath = "//*[@id='jobmodulesmodal']/div[1]/h5")
	public static WebElement allactiviteshead;
	
	@FindBy(xpath = "//*[@id='jobmodulesmodal']/div[2]/div/mat-tab-group/mat-tab-header/div[2]/div/div/div[2]/div")
	public static WebElement notestag;
	
	
	@FindBy(xpath = "//*[@id='jobmodulesmodal']/div[2]/div/mat-tab-group/mat-tab-header/div[2]/div/div/div[3]/div")
	public static WebElement smstag;
	
	@FindBy(xpath = "//*[@id='jobmodulesmodal']/div[2]/div/mat-tab-group/mat-tab-header/div[2]/div/div/div[6]/div")
	public static WebElement attachmentstag;
	
	
	@FindBy(xpath = "//*[@id='jobmodulesmodal']/div[2]/div/mat-tab-group/mat-tab-header/div[2]/div/div/div[1]/div")
	public static WebElement historytag;
	
	@FindBy(xpath = "//*[@id='jobmodulesmodal']/div[2]/div/div/button")
	public static WebElement addnotesbtn;
	
	@FindBy(xpath = "//*[normalize-space(text())='New SMS']")
	public static WebElement addsmsbtn;
	
	@FindBy(xpath = "//*[normalize-space(text())='Buy credits']")
	public static WebElement Buycredits;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")	
	public static WebElement infookaybtn;
	
	@FindBy(xpath = "//*[@id='newSmsComposePage']")
	public static WebElement customerdetails;
	
	@FindBy(xpath = "//*[text()='Use template']")
	public static WebElement usetemplete;
	
	@FindBy(xpath = "//*[@class='chattype']/textarea")
	public static WebElement enterbox;
	
	
	@FindBy(xpath = "(//*[@id='addSMSList']/div/div/div[2]/div/div/p)[1]")
	public static WebElement templete1;
	
	@FindBy(xpath = "(//*[@id='addSMSList']/div/div/div[3]/button)[1]")
	public static WebElement templete1cancel;
	
	@FindBy(xpath = "")
	public static WebElement templete1select;
	
	@FindBy(xpath = "//*[text()='Use template']//following::button[1]")
	public static WebElement sendbtn;
	
	
	@FindBy(xpath = "//*[@id='jobmodulesmodal']/div[1]/span/i")
	public static WebElement closebtnallactivities;
	
	
	@FindBy(xpath="//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[1]/div[1]/div[2]")
	public static WebElement firstarrowcolumn;
	
	@FindBy(xpath="(//*[@class='subsection_qr'])[1]/div[2]/div[1]/img")
	public static WebElement productimage;
	
	@FindBy(xpath="//*[@id='previewmodal']")
	public static WebElement imagepopupheading;
	
	@FindBy(xpath="//*[@id='previewmodal']/button/span/i")
	public static WebElement closeimagepopup;
	
	@FindBy(xpath="//*[@id='previewmodal']")
	public static WebElement imagepage;
	
	
	
	

}
