package ObejectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	//declaration
	@FindBy(xpath ="//img[@alt='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name ="accountname")
	private WebElement orgname;
	
	@FindBy(name="industry")
	private WebElement industrydrop;
	
	public WebElement getIndustrydrop() {
		return industrydrop;
	}

	@FindBy(id="phone")
	private WebElement phoneno;
	
	@FindBy(id="email1")
	private WebElement emailid;
	
	@FindBy(name="bill_street")
	private WebElement billaddress;
	
	@FindBy(name="ship_street")
	private WebElement shipaddress;
	
	@FindBy(id="bill_city")
	private WebElement billcity;
	
	@FindBy(name="ship_city")
	private WebElement shipcity;
	
	@FindBy(id="bill_state")
	private WebElement billstate;
	
	@FindBy(name="ship_state")
	private WebElement shipstate;
	
	@FindBy(name="bill_country")
	private WebElement billcountry;
	
	@FindBy(name="ship_country")
	private WebElement shipcountry;
	
	@FindBy(name="description")
	private WebElement desp;
	
	@FindBy(xpath="//input[@value='  Save  ']")
	private WebElement savebtn;
	
	@FindBy(xpath="//input[@value='  Cancel  ']")
	private WebElement cancelbtn;
	
	//initalization
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getPhoneno() {
		return phoneno;
	}

	public WebElement getEmailid() {
		return emailid;
	}

	public WebElement getBilladdress() {
		return billaddress;
	}

	public WebElement getShipaddress() {
		return shipaddress;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getShipcity() {
		return shipcity;
	}

	public WebElement getBillstate() {
		return billstate;
	}

	public WebElement getShipstate() {
		return shipstate;
	}

	public WebElement getBillcountry() {
		return billcountry;
	}

	public WebElement getShipcountry() {
		return shipcountry;
	}

	public WebElement getDesp() {
		return desp;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	

}
