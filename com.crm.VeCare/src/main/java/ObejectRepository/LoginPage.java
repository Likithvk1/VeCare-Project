package ObejectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(name = "user_name")
	private WebElement untxb;
	
	@FindBy(name="user_password")
	private WebElement pwdtb;
	
	@FindBy(id ="submitButton")
	private WebElement lgbtn;
	
	

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUntxb() {
		return untxb;
	}
	public WebElement getPwdtb() {
		return pwdtb;
	}

	public WebElement getLgbtn() {
		return lgbtn;
	}
	//bussiness logic
	public void loginToVecare(WebDriver driver,String un,String pwd) {
		LoginPage lp=new LoginPage(driver);
		lp.getUntxb().sendKeys(un);
		lp.getPwdtb().sendKeys(pwd);
		lp.getLgbtn().click();
	}

}
