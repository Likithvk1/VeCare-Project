package com.crm.VeCare.GenericLibrary;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import ObejectRepository.HomePage;
import ObejectRepository.LoginPage;

public class BaseClass {
   public static WebDriver driver;
   SeleniumUtility sutil=new SeleniumUtility();
   FileUtility f=new FileUtility();
   @BeforeSuite
   public void databaseconnection() {
	Reporter.log("Database Connected",true); 
 }
   
   @BeforeTest
   public void launchbrowser() throws IOException {
	   driver=new ChromeDriver();
	   sutil.maximizebrowser(driver);
	   sutil.implicitWait(driver);
	   
	   String URL=f.readDataFromProperty("url");
	   sutil.navtoApp(driver,URL);
	   Reporter.log("Browser Launched",true);
	   
   }
   @BeforeMethod
   public void loginToVecare() throws IOException {
	   String Un =f.readDataFromProperty("username");
	   String pwd=f.readDataFromProperty("password");
	   LoginPage lp=new LoginPage(driver);
	   lp.loginToVecare(driver,Un,pwd);
   }
   @AfterMethod
   public void logoutfromvecare() {
	   HomePage hp=new HomePage(driver);
	   hp.logout(driver);
	   Reporter.log("logged out successfully",true);
   }
   @AfterTest
   public void closeBrowser() {
	   sutil.closeBrowser(driver);
   }
   @AfterSuite
   public void disconnectdatabase() {
	   Reporter.log("database disconnected",true);
   }
}
