package Job_form;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Order_page_pageobject {
	
	@FindBy(xpath = "//*[@id='wholesave']")
	public static WebElement jobssave;

	@FindBy(xpath = "//*[@id='dropdownMenuLink']")
	public static WebElement selectproduct;
	
	@FindBy(xpath = "//*[@title='Automation Group']")
	public static WebElement selectgroup;
	
	
	
	@FindBy(xpath = "//*[@aria-labelledby='dropdownMenuLink']/div[2]/a[1]")
	public static WebElement selectnewproduct;
	
	@FindBy(xpath = "(//*[@id='selectProductcustom'])[1]")
	public static WebElement searchfield;
	
	@FindBy(xpath = "//*[@id='mat-border']/mat-tab-group/mat-tab-header/div[2]/div/div/div[1]/div")
	public static WebElement heading;
	
	@FindBy(xpath = "(//*[text()='Unit Type']/following::select[1])[1]")
	public static WebElement unittype;
	
	@FindBy(xpath = "(//*[text()='Unit Type']/following::select[1])")
	public static WebElement unittypealt;
	
	
	
	@FindBy(xpath = "(//*[text()='Unit Type']/following::select[1])[2]")
	public static WebElement unittypealt2;
	
	
	@FindBy(xpath = "//*[text()='Width']/following::span[1]/span")
	public static WebElement widthunit;
	
	@FindBy(xpath = "//*[text()='Drop']/following::span[1]/span")
	public static WebElement dropunit;
	
	//*[text()='Blind fabrico395 Info']//following::label[text()='Quantity']//following::input[1]
	
	@FindBy(xpath = "(//*[text()='Quantity']/following::input[1])[2]")
	public static WebElement quantity;
	
	@FindBy(xpath = "//*[@id='productstatus']/div/div[1]/span")
	public static WebElement productstatus;
	
	
	@FindBy(xpath = "//*[@id='productstatus']/div/div[2]/ul[2]/li[1]/div")
	public static WebElement selectproductstatus;
	
	@FindBy(xpath = "(//*[@id='sampleModal1']//*[text()='Supplier']/following::select[1])[2]")
	public static WebElement supplier;
	
	@FindBy(xpath = "(//*[text()='Default List ']/following::input[1])")
	public static WebElement defaultlist;
	
//	@FindBy(xpath = "(//*[contains(text(),'Singlelist')])[1]/following::input[1]")
//	public static WebElement singlelist;
	
	@FindBy(xpath = "(//*[@class='suffix_downarrow'])[1]")
	public static WebElement singlelist;

	@FindBy(xpath = "(//*[contains(text(),'subfield')])[1]/following::input[1]")
	public static WebElement subfield;
	
	@FindBy(xpath = "(//*[text()='Multi Select List']/following::input[1])")
	public static WebElement multiselect;
	

	@FindBy(xpath = "(//*[normalize-space(text())='Multilist']/following::span[1])")
	public static WebElement multilist;
	
	@FindBy(xpath = "//*[@id='_easyui_textbox_input1']")
	public static WebElement multilistfilrd;

	@FindBy(xpath = "(//*[@field='optionname'])[1]")
	public static WebElement multilistcoloumn;
	
	
	@FindBy(xpath = "//*[text()='Unit Type']")              
	public static WebElement unittypetext;

	
	
	@FindBy(xpath = "(//table[@class='datagrid-btable' and not(ancestor::div[contains(@style,'display: none')])]//tr)[1]")
	public static WebElement selectoption1;
	
	
	@FindBy(xpath = "(//table[@class='datagrid-btable' and not(ancestor::div[contains(@style,'display: none')])]//tr)[1]//td[@field='optionname']")
	public static WebElement selectedoptionname;
	
	
	@FindBy(xpath = "(//table[@class='datagrid-btable' and not(ancestor::div[contains(@style,'display: none')])]//tr)[2]")
	public static WebElement selectoption2;
	
	@FindBy(xpath = "(//table[@class='datagrid-btable' and not(ancestor::div[contains(@style,'display: none')])]//tr)[2]//td[@field='optionname']")
	public static WebElement selectedoptionname2;
	
	
	@FindBy(xpath = "(//table[@class='datagrid-btable' and not(ancestor::div[contains(@style,'display: none')])]//tr)[1]//following::button")
	public static WebElement optioncancel;
	
	
	@FindBy(xpath = "//*[text()='Lining Name']//following::tr[1]")
	public static WebElement liningselectoption1;
//	
	@FindBy(xpath = "//a[@class='textbox-icon combo-arrow']")
	public static WebElement selectArrow;
	
	@FindBy(xpath = "(//div[@class=\"datagrid-body\"]//td[@field=\"optionname\"])[1]")
	public static WebElement selectoption11;
	
	
			@FindBy(xpath = "(//td[@field='optionname']//div//span[@mattooltip])")
			public static WebElement singlesectedoptions;
			
			

	
	@FindBy(xpath = "(//*[@id='sampleModal1']//*[text()='Width']//following::input[1])[2]")
	public static WebElement width;
	
	@FindBy(xpath = "(//*[text()='Exact Or Recess'])[1]//following::input[1]")
	public static WebElement recess;
	
	@FindBy(xpath = "//*[@id='sampleModal']//*[text()='Product Type']/following::select[1]")
	public static WebElement producttype;
	
	@FindBy(xpath = "//*[text()='Product Type']/following::select[1]")
	public static WebElement pricinggroup;

	@FindBy(xpath = "(//*[text()='Text Field ']/following::textarea[1])")
	public static WebElement Textfield;
	
	@FindBy(xpath = "(//*[text()='Location List'])[1]//following::input[1]")
	public static WebElement locationlist;
	
	@FindBy(xpath = "(//*[text()='Location List'])[1]//following::button[2]")
	public static WebElement locationlistselect1;
	
	@FindBy(xpath = "//*[text()='Room ']/following::input[1]")
	public static WebElement room;
	
	@FindBy(xpath = "//*[@id='exampleModalbk']/div/div/div/div[1]/ag-grid-angular/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[1]/div/div/div/div[2]")
	public static WebElement multiselect1;
	
	@FindBy(xpath = "//*[@id='exampleModalbk']/div/div/div/div[1]/ag-grid-angular/div/div[2]/div[2]/div[3]/div[2]/div/div/div[2]/div[1]/div/div/div/div[2]")
	public static WebElement multiselect2;
	


	@FindBy(xpath = "(((//table[@class='datagrid-btable' and not(ancestor::div[contains(@style,'display: none')])])[1]//parent::div)[1]//parent::div)[1]/div[1]/div/table/tbody/tr/td[1]/div")	
	public static WebElement holeselect;
	 	
	
	
			@FindBy(xpath = "(//tbody//tr//td//div[@class='datagrid-header-check'])[1]//input[@type='checkbox']")
			public static WebElement holeselectslat;
			
			
	@FindBy(xpath = "//*[@id='modalsave']")
	public static WebElement save;
	
	@FindBy(xpath = "//button[text()='Save & Close']")
	public static WebElement savee;
	
	@FindBy(xpath = "//*[@id='modalcancel']")
	public static WebElement cancel;
	

	@FindBy(xpath = "//div[@class='fullPanel']//button[text()='Ok']")
	public static WebElement MulitiselctOk;
	
	
	@FindBy(xpath = "(//*[@id='sampleModal1']//*[text()='Drop']//following::input[1])[2]")
	public static WebElement drop;
	
	@FindBy(xpath = "(//*[text()='Awnings Materials'])[1]//following::input[1]")
	public static WebElement awningmaterials;
	
	@FindBy(xpath = "(//*[text()='Materials'])[1]//following::input[1]")
	public static WebElement fabric;

	@FindBy(xpath = "(//div[@col-id='optionname'])[2]")
	public static WebElement fabricc;
	
	
	@FindBy(xpath = "(//*[text()='Blind slat materials'])[1]//following::input[1]")
	public static WebElement slatmaterials;
	
	@FindBy(xpath = "(//*[text()='Shutters'])[1]//following::input[1]")
	public static WebElement shuttermaterials;
	
	@FindBy(xpath = "//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid")
	public static WebElement colour;
	
	@FindBy(xpath = "//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid")
	public static WebElement colourfield;
	
	@FindBy(xpath = "//*[normalize-space(text())='Color']//following::div[1]/div[1]/div/app-combrogrid/div/span/input")
	public static WebElement colourfieldinput;

	@FindBy(xpath = "(//*[text()='Bracket Covers'])[1]//following::input[1]")
	public static WebElement bracketcovers;
	
	 	
	
	@FindBy(xpath = "(//*[text()='Location'])[2]//following::input[1]")
	public static WebElement location;
	
	

	@FindBy(xpath = "//*[@class='copybtn']/preceding::button[2]")
	public static WebElement productsave2;
	
	@FindBy(xpath = "//*[@class='copybtn']/preceding::button[1]")
	public static WebElement productcancel;
	
	@FindBy(xpath = "//*[@class='copybtn']/preceding::button[1]")             
	public static WebElement Savearrow;
	
	@FindBy(xpath = "//*[@class='copybtn']/preceding::div[1]")
	public static WebElement savenext;
	
	
	@FindBy(xpath = "(//*[text()='Control Side'])[1]//following::input[1]")                  //venetains
	public static WebElement controlside;
	
	

	@FindBy(xpath = "(//*[text()='Location'])[2]//following::input[1]")
	public static WebElement location2;
	
	

	@FindBy(xpath = "(//*[text()='Fabric N'])[1]//following::select[1]")
	public static WebElement fabricN;
	

	@FindBy(xpath = "//textarea [@type='text']")
	public static WebElement textfiled;
	

	@FindBy(xpath = "(//*[text()='Location Text'])[1]//following::input[1]")
	public static WebElement locationtext;
	
	@FindBy(xpath = "(//*[text()='Text Field '])[1]//following::textarea[1]")
	public static WebElement textfield;
	
	@FindBy(xpath = "(//*[text()='New Item'])[1]//following::input[1]")
	public static WebElement newitem;
	
	

	@FindBy(xpath = "((//div[@col-id='productname'])[2])//span//a[contains(text(), ' Blind fabrict')]")              

	public static WebElement productname;
	
	@FindBy(xpath = "(//*[text()='Extra'])[1]//following::input[1]")              //awnings
	public static WebElement extra;
	
	
	@FindBy(xpath = "(//*[text()='X Square Meterage'])[1]//following::input[1]")              //shutter
	public static WebElement xsqure;
	
	@FindBy(xpath = "(//*[text()='Y Square Meterage'])[1]//following::input[1]")              //shutter
	public static WebElement ysqure;
	
	@FindBy(xpath = "(//*[text()='Tilt Rods'])[1]//following::input[1]")              //shutter
	public static WebElement tiltrods;
	
	@FindBy(xpath = "(//*[text()='Shutter Types'])[1]//following::input[1]")              //shutter
	public static WebElement shuttertype;
	

	@FindBy(xpath = "(//*[text()='Pair Single'])[1]//following::select[1]")            //curtains
	public static WebElement pairsingle;
	
	
	@FindBy(xpath = "(//*[text()='Lining Colors'])[1]//following::input[1]")         
	public static WebElement liningcolors;
	
	
	@FindBy(xpath = "(//*[text()='Blackout Linings Colors'])[1]//following::input[1]")             
	public static WebElement blackoutline;
	
	
	@FindBy(xpath = "(//*[text()='Sub'])[1]//following::input[1]")              
	public static WebElement sub;
	
	

	@FindBy(xpath = "(//*[text()='Soft Furnishing Materials'])[1]//following::input[1]")              
	public static WebElement softfurnishing;
	
	
	@FindBy(xpath = "(//*[text()='Lining Type'])[1]//following::input[1]")         
	public static WebElement liningtype;
	
	
	
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[1]/div[1]/span/a")              
	public static WebElement Edit1;
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[2]/div/div/div[2]/div[1]/span/a")              
	public static WebElement Edit2;
	
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[1]/div[1]/app-moreoptionsrender/div/button/i")              
	public static WebElement option1;
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[2]/div[1]/app-moreoptionsrender/div/button/i")             
	public static WebElement option2;
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[3]/div[1]/app-moreoptionsrender/div/button/i")             
	public static WebElement option3;
	
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div/div[1]/app-jobmoreoptionrender/div/div/a[1]")              
	public static WebElement copy;
	
	
	@FindBy(xpath = "//a[text()=' Copy']")              
	public static WebElement copy2;
	
//	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[3]/div[1]/app-moreoptionsrender/div/div/a[1]")            
//	public static WebElement copy2;
//	
	@FindBy(xpath = "(//*[text()=' On Hold'])[2]")            
	public static WebElement hold2;
	
	@FindBy(xpath = "(//*[text()=' Unhold'])[1]")            
	public static WebElement unhold;
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[1]/div[1]/app-moreoptionsrender/div/div/a[3]")             
	public static WebElement delete;
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[3]/div[1]/app-moreoptionsrender/div/div/a[3]")             
	public static WebElement delete2;
	
	@FindBy(xpath = "//*[@id='deletecomomnotfication']/div/div/div/div/div/button[1]")             
	public static WebElement deleteok;
	
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[1]/div[2]/div/div/span")             
	public static WebElement pp1;
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[2]/div[2]/div/div/span")              
	public static WebElement pp3;
	
	
	@FindBy(xpath = "(//*[@col-id='productname']/span/a)[1]")              
	public static WebElement productroller1;
	
	@FindBy(xpath = "//*[text()=' Rollers -Blind Fabrics ']")              
	public static WebElement productroller2;
	
	
	@FindBy(xpath = "(//*[@col-id='costprice'])[2]")
	public static WebElement itemprice;
	
	@FindBy(xpath = "(//*[@col-id='costprice'])[3]")
	public static WebElement itemprice2;
	
	@FindBy(xpath = "(//*[@col-id='productname']/span/a)[2]")              
	public static WebElement productvenitian1;
	
	@FindBy(xpath = "//*[text()=' Venitians-Blind slats ']")              
	public static WebElement productvenitian2;
	
	@FindBy(xpath = "(//*[@col-id='productname']/span/a)[4]")              
	public static WebElement productshutter1;
	
	@FindBy(xpath = "//*[text()=' Shutters ']")              
	public static WebElement productshutter2;

	
	@FindBy(xpath = "(//*[@col-id='productname']/span/a)[3]")              
	public static WebElement productawnings1;
	
	@FindBy(xpath = "//*[text()=' Awnings ']")              
	public static WebElement productawnings2;

	
	@FindBy(xpath = "//*[text()='Update']")              
	public static WebElement waringcancel;
	
	@FindBy(xpath = "//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div/div[1]/app-jobmoreoptionrender/div/button/i")              
	public static WebElement threedot;
	
	@FindBy(xpath = "(//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div/div[1]/app-jobmoreoptionrender/div/button/i)[2]")
	public static WebElement threedot2;
	

	@FindBy(xpath="(//div[@class='ag-pinned-left-header']//input[@type='checkbox'])[1]")
	public static WebElement checkboxjobform;
	
	@FindBy(xpath="//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[1]/div[2]/div[1]/div/div/div/div[2]")
	public static WebElement secondcheckbox;
	
	
	@FindBy(xpath="//*[@id='threeDotDropDown']")
	public static WebElement globalthreedot;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/button[3]")
	public static WebElement globalcopy;

	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/button[4]")
	public static WebElement globalpaste;
	
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/button[2]")
	public static WebElement globalupdate;
	
	@FindBy(xpath="//*[@id='priceconfirmationpopup']")
	public static WebElement priceupdatepopup;
	
	@FindBy(xpath="//*[@id='priceconfirmationpopup']/div[3]/button[1]")
	public static WebElement priceupdatepopupok;
	
	@FindBy(xpath="//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public static WebElement Jobsavepopupokay;
	
	
	
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/button[5]")
	public static WebElement globaldelete;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[3]")
	public static WebElement Markas;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[3]/div/button[1]")
	public static WebElement markashold;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[3]/div/button[2]")
	public static WebElement markasunhold;
	
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[2]")
	public static WebElement view;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[2]/div/button[2]")
	public static WebElement alljobsview;
	
	@FindBy(xpath="//*[@id='threeDotDropDown']//following::div[1]/div[2]/div/button[1]")
	public static WebElement accountview;
	
	@FindBy(xpath = "//button[text()='Clear']")
	public static WebElement clearFilter;
	
	@FindBy(xpath = "//i[contains(@class,'fa-filter')]")
	public static WebElement filter;
	
	//*[@title='Ready']/parent::div
	
	@FindBy(xpath="//*[@title='Ready']/parent::div/span[2]")
	public static WebElement readytogglebtn;
	
	@FindBy(xpath="//*[@id='collapseOne']//*[@id='proddate']/igx-input-group/div[1]/div/input")
	public static WebElement productduedate;
	
	@FindBy(xpath="//*[@id='createdate']/igx-input-group/div[1]/div/input")
	public static WebElement createddateproduct;
	
	@FindBy(xpath="//*[@id='staticBackdrop']")
	public static WebElement duedatewarning;
	
	
	@FindBy(xpath="//*[@id='staticBackdrop']/div/div/div/button[1]")
	public static WebElement duedatewarningok;
	
	
	@FindBy(xpath="//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[1]/div[1]/div[2]")
	public static WebElement firstarrowcolumn;
	

	@FindBy(xpath="//*[@id='deletecomomnotfication']/div/div/div/div/button[1]")
	public static WebElement confirmdelete;
	

	

	
	@FindBy(xpath="//*[@id='collapseTwo']/div/form/div/div[2]/label/div")
	public static WebElement costoverride;
	
	@FindBy(xpath="//*[@id='collapseTwo']/div/form/div/div[3]/input[1]")
	public static WebElement costoverridebox;
	
	@FindBy(xpath="//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[1]/div[2]/div/div/span")
	public static WebElement seq1;

	@FindBy(xpath="//*[@id='jobproduct_grid']/div/div[2]/div[2]/div[3]/div[3]/div[2]/div[2]/div/div/span")
	public static WebElement seq2;
	
	@FindBy(xpath="//*[normalize-space(text())='Total Record']")
	public static WebElement totalrecord;
	
	@FindBy(xpath="//*[normalize-space(text())='Total Record']//following::label[1]")
	public static WebElement totalrecorecount;
	
	@FindBy(xpath="//*[normalize-space(text())='Edit Job']")
	public static WebElement editjobheading;
	
	@FindBy(xpath="(//*[@col-id='overridenetprice']/span/a)[1]")
	public static WebElement overridenetprice;
	
	@FindBy(xpath="(//*[@name='listnetprice'])[1]")
	public static WebElement Listnetprice;
	
	
	
}
