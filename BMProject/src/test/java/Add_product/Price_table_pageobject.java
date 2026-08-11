package Add_product;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Price_table_pageobject {

	@FindBy(xpath = "//*[@id='pricegroupModal']//*[@class='commoinpricedata']/div/button")
	public static WebElement widthplus;
	
	
	@FindBy(xpath = "//*[@id='pricegrouppricetypegrid']/div/div[1]/div[2]/app-pricingtypepricegroup/div[2]/div/div/div/div/button/i")
	public static WebElement widthplus1;

	@FindBy(xpath = "//*[@id='pricegroupModal']//*[@class='commoinpricedata']/button")
	public static WebElement dropplus;
	
	@FindBy(xpath = "//*[@id='pricegrouppricetypegrid']/div/div[1]/div[2]/app-pricingtypepricegroup/div[2]/div/div/div/button/i")
	public static WebElement dropplus1;
	
	
	@FindBy(xpath = "//*[@id='example']/button/i")
	public static WebElement pricearrow;
	
	@FindBy(xpath = "(//input[@name='supplierper'])[1]")
	public static WebElement supplierdiscount;
	
	
	@FindBy(xpath = "(//input[@name='markupname'])[1]")
	public static WebElement domesticmarkup;
	
	
	@FindBy(xpath = "(//select[@name='markupselect'])[1]")
	public static WebElement markupselect;

	
	
	//changed this path 
	@FindBy(xpath = "(//*[text()='Add Price Group']//following::button[normalize-space()='Save'])[1]")
	public static WebElement pricetabelsave;
	
	
	
	@FindBy(xpath = "//*[@id='pricegroupModal']/div/div/div[1]/span/i")
	public static WebElement pricetabelclose;
	
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public static WebElement saveokbtn;
	
	@FindBy(xpath = "//*[@id='pricegrouppricetypegrid']/div/div[1]/div[3]/button")
	public static WebElement savePriceTable;
	
	
	@FindBy(xpath = "//*[@id='optionPopupSave']")
	public static WebElement popUpSave;
	
	@FindBy(xpath = "//button[normalize-space()='Create New Recipe']")
	public static WebElement recipeButton;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public static WebElement okbtn;
	
	
	@FindBy(xpath = "//input[@id='receipename']")
	public static WebElement recipeName;
	
	@FindBy(xpath = "//*[@id='receipecreate']/div[3]/button")
	public static WebElement recipeDoneBtn;
	
	@FindBy(xpath = "//*[@col-id='fieldName']//a[normalize-space()='Unit Type']")
	public static WebElement unitType;
	
	@FindBy(xpath = "//li[@title='Fields and Values']//following::li[@title='Fields and Values Table View']")
	public static WebElement fieldsandvaluestable;
	
	@FindBy(xpath = "//*[@id='fieldModal']/div/div/form/div[3]/button[1]")
	public static WebElement unitTypeSave;
	
	
	
	
	
	
	
	
	
	
	

}
