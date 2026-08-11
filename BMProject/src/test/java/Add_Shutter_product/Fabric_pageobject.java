package Add_Shutter_product;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Fabric_pageobject {
	@FindBy(xpath = "//*[@id='materialFabric-modal']/div/div/div/h5")
	public static WebElement fabricheading;

	@FindBy(xpath = "//*[@placeholder='Shutter Type Name']")
	public static WebElement fabricname;
	
	
	@FindBy(xpath = "//*[@placeholder='Shutter Type Code']")
	public static WebElement fabriccode;
	
	
	@FindBy(xpath = "//*[@placeholder='Description']")
	public static WebElement description;
	
	
	@FindBy(xpath = "//*[@name='SelectPrices']")
	public static WebElement supplier;
	
	@FindBy(xpath = "//*[@class='cdk-overlay-pane']/div/div/div/mat-option[3]")
	public static WebElement selectsupplier;
	
	@FindBy(xpath = "//*[@id='materialColor-modal']/div/div/div/h5")
	public static WebElement colorheading;
	
	@FindBy(xpath = "//*[@id='materialFabric-modal']/div/div/form/div[1]/div[3]/div/button")
	public static WebElement addcolour;
	
	
	@FindBy(xpath = "//*[text()='Add Colour']")
	public static WebElement addcolour2;
	
	@FindBy(xpath = "//*[@placeholder='Color Name']")
	public static WebElement colourname;
	
	@FindBy(xpath = "//*[@placeholder='Color Code']")
	public static WebElement colourcode;
	
//	
//	@FindBy(xpath = "//*[@placeholder='Customer Notes']")
//	public static WebElement customernotes;
//	
	
	@FindBy(xpath = "//*[text()='Color has Price']/following::label[1]/div")
	public static WebElement colorhasprice;
	
	
	@FindBy(xpath = "(//*[@placeholder='Unit Cost'])[1]")
	public static WebElement shutterunitcost;
	
	@FindBy(xpath = "(//*[@placeholder='Unit Cost'])[2]")
	public static WebElement colourunitcost;
	
	
	@FindBy(xpath = "//*[text()='Color has Stock']/following::label[1]/div")
	public static WebElement colorhasstock;
	
	@FindBy(xpath = "//*[@id='materialidform']/div[2]/div/button")
	public static WebElement coloursavebtn;
	
	@FindBy(xpath = "//*[@id='materialidform']/div[2]/button")
	public static WebElement colourcancelbtn;
	
	@FindBy(xpath = "//*[@id='allpricegrid']/div/div[2]/div[2]/div[1]/div[1]/div[1]/div/div[2]/div[2]")
	public static WebElement selectcheckbox;
	
	
//	@FindBy(xpath = "//*[@id='materialFabric-modal']/div/div/form/div[2]/div/button[2]")
//	public static WebElement savelinkarrow;
	
	@FindBy(xpath = "//*[@id='materialFabric-modal']/div/div/form/div[2]/div/button")
	public static WebElement linkandsave;
	
	
	@FindBy(xpath = "//*[@id='materialFabric-modal']/div/div/form/div[2]/button")
	public static WebElement fabricclose;
	
	
	
//	@FindBy(xpath = "//*[@id='materialPriceGroup']/div/div/div[2]/div/div/div/div[2]/button")
//	public static WebElement priceggroupplusbtn;
//	
//	@FindBy(xpath = "//*[text()='Choose Supplier ']/following::mat-select[1]")
//	public static WebElement choosesupplier;
//	
//	@FindBy(xpath = "//*[@class='cdk-overlay-pane']/div/div/footer/button")
//	public static WebElement addsupplier;
//	
//	@FindBy(xpath = "//*[@id='linkPriceSupplierpopup']/div/div/div[3]/button[1]")
//	public static WebElement addnewsupplier;
//	
//	@FindBy(xpath = "//*[@placeholder='Supplier Name']")
//	public static WebElement suppliername;
//	
//	@FindBy(xpath = "//*[@id='customform']/div[2]/button[1]")
//	public static WebElement savesupplier;
//	
//	@FindBy(xpath = "(//*[@id='groupname'])[2]")
//	public static WebElement pricegroupname;
//	
//	@FindBy(xpath = "//*[@id='priceForm']/div[2]/button[1]")
//	public static WebElement pricegroupsave;
//	
//	@FindBy(xpath = "//*[text()='Select Pricing Group']/following::mat-select[1]/div/div[1]")
//	public static WebElement selectpricegroup;
//	
//	@FindBy(xpath = "//*[@id='materialPriceGroup']/div/div/div[3]/button[1]")
//	public static WebElement priceassignbtn;
	
	@FindBy(xpath = "//p[text()='Materials']")
	public static WebElement materials;
	
	@FindBy(xpath = "//*[text()='Fields and Values']")
	public static WebElement fieldandvaluetag;
	
	@FindBy(xpath = "//*[text()='Add New Material']")
	public static WebElement addnewmaterials;
	
	
	@FindBy(xpath = "//*[@id='myGrid']/div/div[2]/div[2]/div[3]/div[4]/div/div/div/div/div[2]/div[2]/div[1]/div[3]/div/div[1]/div[3]/span/i")
	public static WebElement threedot;
	
	
	@FindBy(xpath = "(//*[@aria-label='Shutter type Name Filter Input'])[1]")
	public static WebElement fabricsearch;
	
	
	@FindBy(xpath = "(//*[@class='filtergirditem'])[1]")
	public static WebElement threedotuseexits;
	
	@FindBy(xpath = "(//*[@class='filtergirditem'])[1]")
	public static WebElement threedotaddnew;
	
	@FindBy(xpath = "//*[text()=' Create Recipe']")
	public static WebElement threedotcreaterecipe;
	
	
	
	
	@FindBy(xpath = "//*[@id='existingOptions']/div/div/div[3]/button[1]")
	public static WebElement addnewfabric;
	
	
	@FindBy(xpath = "//*[@id='existingOptions']/div/div/div[3]/button[2]")
	public static WebElement linkfabric;
	
	
	@FindBy(xpath = "//*[@id='existingOptions']/div/div/div[1]/span/i")
	public static WebElement closelinkexist;
	
	@FindBy(xpath = "//*[@id='fieldModal']/div/div/form/div[3]/button[1]")
	public static WebElement savefabriceditfield;
	

}
