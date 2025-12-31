package com.crm.Organization.Test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.VeCare.GenericLibrary.BaseClass;
import com.crm.VeCare.GenericLibrary.FileUtility;
import com.crm.VeCare.GenericLibrary.ListenerImplementation;
import com.crm.VeCare.GenericLibrary.SeleniumUtility;

import ObejectRepository.HomePage;
import ObejectRepository.OrganizationPage;
@Listeners(ListenerImplementation.class)
public class CreateOrganization extends BaseClass{
	@Test
	public void createorg() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.getOrgelement().click();
		OrganizationPage op=new OrganizationPage(driver);
		op.getPlusicon().click();
		FileUtility f=new FileUtility();
		String name = f.readFromExcelStringValue("testingdata", 1, 1);
		op.getOrgname().sendKeys(name);
		op.getPhoneno().sendKeys("9876543210");
		String email = f.readFromExcelStringValue("testingdata", 1, 1);
		op.getEmailid().sendKeys(email);
		WebElement address=op.getIndustrydrop();
		
		String type=f.readFromExcelStringValue("testingdata", 1,11);
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.selectByvisibleText(address,type);
		
		
	}
	
	

}
