package Job_form;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Notes_pageobject {

	@FindBy(xpath = "//*[@id='notesshowmore']/div/mat-tab-body[1]/div/div[2]/div/div/button")
	public static WebElement Notestag;
	
	@FindBy(xpath="//*[@id='notesshowmore']//*[normalize-space(text())='Show more']//following::button[1]")
	public static WebElement notesplus;
	
	@FindBy(xpath="//*[normalize-space(text())='Add notes']")
	public static WebElement notesplus2;
	
	@FindBy(xpath="//*[@id='addnotemodalelemfocus']")
	public static WebElement notestype;

	@FindBy(xpath="//*[@id='line_item']")
	public static WebElement product;
	
	@FindBy(xpath="//*[@name='desc']")
	public static WebElement description;
	
	
	
	
	@FindBy(xpath="//*[@name='createdby']")
	public static WebElement createdby;
	
	
	@FindBy(xpath="//*[@id='calicon_input']")
	public static WebElement date;

	
	
	@FindBy(xpath="//*[@name='attachmnettext']")
	public static WebElement upload;
	
	
	@FindBy(xpath="//*[@class='upload_file']/div[1]/span[2]/i")
	public static WebElement uploadview;
	
	@FindBy(xpath="//*[@class='previe_attach upload_attach']/div[2]/div[2]/div[1]/img")
	public static WebElement imageview;
	
	@FindBy(xpath="//*[@class='previe_attach upload_attach']/div[2]/div[2]/div[1]/div/iframe")
	public static WebElement pdfview;
	
	@FindBy(xpath="//*[@class='previe_attach upload_attach']/div[2]/div[2]/span[2]")
	public static WebElement viewnxtslide;
	
	@FindBy(xpath="//*[@id='previewnotesmodal']/div/div/div[1]/button/span/i")
	public static WebElement editnotescloseview;
	
	@FindBy(xpath="//*[@id='previewnotesmodal']/div/div/div[2]/div[2]/div/img")
	public static WebElement editnoteimageview;
	
	@FindBy(xpath="//*[@class='previe_attach upload_attach']/div[1]/button/span/i")
	public static WebElement closeview;
	
	@FindBy(xpath="(//*[@id='addNotesModal']//following::button)[1]")
	public static WebElement save;
	
	
	
	
	@FindBy(xpath="//*[normalize-space(text())='Edit Notes']")
	public static WebElement editnotesheading;
	

	
}
