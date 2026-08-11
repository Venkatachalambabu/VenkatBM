package Add_product_blind_slat;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Price_table_pageobject {

	@FindBy(xpath = "//*[@mattooltip='Add Column']/i")
	public static WebElement widthplus;
	
	@FindBy(xpath = "//*[@mattooltip='Add Row']/i")
	public static WebElement dropplus;
	

	

	
	@FindBy(xpath = "//*[@id='example']/button/i")
	public static WebElement pricearrow;
	
	@FindBy(xpath = "//*[@id='innerpricelist']/div/div[3]/div[1]/div[2]/input")
	public static WebElement supplierdiscount;
	
	
	@FindBy(xpath = "//*[@id='innerpricelist']/div/div[2]/div[1]/div[2]/div/span/input")
	public static WebElement domesticmarkup;
	
	
	@FindBy(xpath = "(//*[@name='markupselect'])[1]")
	public static WebElement markupselect;

	@FindBy(xpath = "//*[@id='pricegroupModal']/div/div/div[2]/app-price-table/div[1]/div/div/div[3]/mat-tab-group/div/mat-tab-body/div/div[2]/button")
	public static WebElement pricetabelsave;
	
	@FindBy(xpath = "//*[@id='pricegroupModal']/div/div/div[1]/span/i")
	public static WebElement pricetabelclose;
	
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public static WebElement saveokbtn;
	

}
