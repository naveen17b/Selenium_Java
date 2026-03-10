package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;


public class TC002_LoginTest extends BaseClass{
	
	@Test(groups= {"Sanity","Regression"})
	public void login() {

		logger.info("*****  Starting TC002_LoginTest Execution  *****");
		
		try {
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Login page details
		LoginPage lp = new LoginPage(driver);
		lp.sendEmailText(p.getProperty("email"));
		lp.sendPasswordText(p.getProperty("password"));
		lp.clickLoginButton();
		
		//My Account validation
		MyAccountPage mAccPg = new MyAccountPage(driver);
		Boolean page = mAccPg.isMyAccountPageExists();
		Assert.assertTrue(page);
		}
		catch(Exception e) {
			Assert.fail();
		}
		
	}

}
