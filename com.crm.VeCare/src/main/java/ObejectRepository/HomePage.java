package ObejectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.VeCare.GenericLibrary.SeleniumUtility;

public class HomePage {
	@FindBy(xpath ="//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminIcon;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;
	
	@FindBy(linkText = "Organizations")
	private WebElement orgelement;
	
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getOrgelement() {
		return orgelement;
	}


	public WebElement getAdminIcon() {
		return adminIcon;
	}

	public WebElement getSignoutlink() {
		return signoutlink;
	}
	
	//bussiness logic
	public void logout(WebDriver driver) {
		HomePage hp =new HomePage(driver);
		WebElement element=hp.getAdminIcon();
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.mousehover(driver, element);
		hp.getSignoutlink().click();
	}

}
