package Initilaizer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class login_pageobject {

	@FindBy (id =  "companyname")
	public static WebElement companyname;
	
	@FindBy (id = "username")
	public static WebElement username;
	
	@FindBy (id = "password")
	public static WebElement password;
	
	@FindBy(xpath = "(//*[@class='rightlogin']//following::button)[1]")
	public static WebElement loginbutton;
	
	@FindBy(xpath = "//*[@id='email']")
	public static WebElement emailid;
	
	@FindBy(xpath = "//*[@id='email']//following::button[1]")
	public static WebElement getverificationcode;
	
	@FindBy(xpath = "//*[@class='rightlogin']/div/div[1]/p[2]/span")
	public static WebElement maillabel;
	
	
	@FindBy(xpath = "//*[normalize-space(text())='Verify & login']")
	public static WebElement verifylogin;
	
	@FindBy(xpath = "(//*[@href='/testingsource/contacts'])[1]")
	public static WebElement contactbtn;
	
	@FindBy(xpath = "//*[text()='Leads/Customers ']")
	public static WebElement leadscustomers;
	
	@FindBy(xpath = "//*[@class='mb-0 mx-2']")
	public static WebElement admin;

	@FindBy(xpath = "//*[@class='cdk-overlay-pane']/div/div/button[4]")
	public static WebElement logout;
	

	@FindBy(xpath = "//*[@class='curcompanyname']")
	public static WebElement Dbname;
	
	@FindBy(xpath = "//*[@class='nav-head']/mat-toolbar-row/div/div[1]/div/a[3]")
	public static WebElement Alljob;
	
	@FindBy(xpath = "//*[@id='licensePoup']/div[1]/span/i")
	public static WebElement closelicense;

	
	
	
}
