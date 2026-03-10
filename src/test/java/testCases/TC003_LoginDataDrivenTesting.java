package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDataDrivenTesting extends BaseClass {
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	public void verifyLoginDataDrivenTesting(String email, String password, String expected) {

		try {
			// HomePage
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();

			// Login page details
			LoginPage lp = new LoginPage(driver);
			lp.sendEmailText(email);
			lp.sendPasswordText(password);
			lp.clickLoginButton();

			// My Account validation
			MyAccountPage mAccPg = new MyAccountPage(driver);
			Boolean targetPage = mAccPg.isMyAccountPageExists();
//		Assert.assertTrue(page);

			if (expected.equalsIgnoreCase("Valid")) {

				if (targetPage == true) {

					mAccPg.clickLogoutBtn();
					Assert.assertTrue(true);

				} else {
					Assert.assertTrue(false);

				}
			}

			if (expected.equalsIgnoreCase("Invalid")) {

				if (targetPage == true) {

					mAccPg.clickLogoutBtn();
					Assert.assertTrue(false);

				} else {
					Assert.assertTrue(true);

				}

			}

		} catch (Exception e) {
			Assert.fail();
		}
	}

}