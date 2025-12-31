package com.crm.VeCare.GenericLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumUtility {
	public void maximizebrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	public void navtoApp(WebDriver driver,String URL) {
		driver.get(URL);
	}
	public void mousehover(WebDriver driver,WebElement address) {
		Actions a =new Actions(driver);
		a.moveToElement(address).perform();
	}
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	public void selectByvisibleText(WebElement address, String text) {
		Select s=new Select(address);
		s.selectByVisibleText(text);
	}


}
