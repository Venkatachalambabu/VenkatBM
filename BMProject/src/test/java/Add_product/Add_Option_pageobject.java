package Add_product;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Add_Option_pageobject {
	
	@FindBy(xpath = "//*[@placeholder='Option Name']")
	public static WebElement optionname;
	
	@FindBy(xpath = "//*[@placeholder='Option Code']")
	public static WebElement optioncode;
	
	@FindBy(xpath = "//*[@placeholder='Description']")
	public static WebElement description;
	
	@FindBy(xpath = "//*[text()='Add Option']/following::mat-select")
	public static WebElement supplierdropdown;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-pane']/div/div/div/mat-option[3]")
	public static WebElement selectsupplier;
	
	@FindBy(xpath = "//*[text()='Option has Price']/following::label[1]/div")
	public static WebElement optionhasprice;
	
	@FindBy(xpath = "//*[@placeholder='Unit Cost']")
	public static WebElement unitcost;
	
	@FindBy(xpath = "//*[text()='Option has Stock']/following::label[1]/div")
	public static WebElement optionhasstock;
	
	@FindBy(xpath = "//*[@id='optionPopupSave']")
	public static WebElement optionsavebtn;
	
	@FindBy(xpath = "//*[@id='addoptionsform']/div[2]/button[2]")
	public static WebElement optioncancelbtn;
	
	@FindBy(xpath = "//*[@id='optionmyGrids']//*[@aria-label='Option Name Filter Input']")
	public static WebElement optionsearch;
	
	@FindBy(xpath = "//*[@id='optionmyGrids']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[1]/div/div/div/div[2]/input")
	public static WebElement optioncheckboxs;
	

	@FindBy(xpath = "(//ag-grid-angular[@id='myGrid'])[2]/div/div[2]/div[2]/div[3]/div[2]/div/div/div/div[1]")
	public static WebElement linkedoptionname;
	
	@FindBy(xpath = "//*[@id='listOptions']/div/div/div[3]/button[2]")
	public static WebElement optionlistcancelbtn;
	
	
	
	@FindBy(xpath = "(//*[@col-id='Option Name'])[3]/span/a")
	public static WebElement suboptionname;
	
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[1]/div[3]/div/div[1]/div[3]/span/i")
	public static WebElement threedot;
	
	@FindBy(xpath = "(//*[@class='filtergirditem ng-star-inserted'])[2]")
	public static WebElement threedotuseexits;
	
	@FindBy(xpath = "(//*[@class='filtergirditem ng-star-inserted'])[1]")
	public static WebElement threedotaddnew;
	
	@FindBy(xpath = "//*[text()=' Create Recipe']")
	public static WebElement threedotcreaterecipe;
	
	
	@FindBy(xpath = "//*[@id='field1']")
	public static WebElement subfeildthreedot;
	
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[6]/div/div[2]/div/app-fieldglobaldelete/div/div[1]/span")
	public static WebElement subfeildthreedotadd;
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[6]/div/div[2]/div/app-fieldglobaldelete/div/div[2]/span")
	public static WebElement subfeildthreedotexits;
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[1]/div[3]/div/div[1]/div[3]/span/i")
	public static WebElement sublistthreedot;
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[6]/div/div[2]/div/app-fieldchages/div/div[1]/span")
	public static WebElement sublistadd;
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[6]/div/div[2]/div/app-fieldchages/div/div[2]/span")
	public static WebElement sublistexits;
	
	@FindBy(xpath = "//input[@placeholder='Retail Markup']")
	public static WebElement retailmarkup;
	
	@FindBy(id = "selling_price comes from")
	public static WebElement optionHasPriceDropdown;
	
	@FindBy(xpath = "//input[@placeholder='Retail Selling Price']")
	public static WebElement retailSellingPrice;
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div/div[2]/div[1]/span/a")
	public static WebElement clickSecondDropdown;
	
	@FindBy(xpath = "//*[@id='addoptionsform']//following::mat-tab-body//div[contains(@class,'mat-tab-body-content')]")
	public static WebElement scroller;
	
	@FindBy(xpath = "//select[@id='pricing_type']")
	public static WebElement choosepricingtype;
	
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[1]/div[8]/div[2]/span/span[2]/span")
	public static WebElement multilist;
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[3]/div[2]/div/div/div[3]/div[1]/span/a")
	public static WebElement clickThirdDropdown;
	
	@FindBy(xpath = "//*[text()='Edit Price Table']")
	public static WebElement editpricetable;
	
}
