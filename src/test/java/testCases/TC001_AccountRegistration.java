package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistration extends BaseClass{

	@Test(groups= {"Sanity", "Master"})
	public void accountRegistration() {
		
		logger.info("*** Home page execution ***");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();

		AccountRegistrationPage acReg = new AccountRegistrationPage(driver);

		acReg.setFirstName(randomString().toUpperCase());
		acReg.setLastName(randomString().toLowerCase());
		acReg.setEmail(randomString() + "@gmail.com");
		acReg.setTelephoneNumber(randomNumber());

		String password = randomAlphaNumeric();
		acReg.setPassword(password);
		acReg.setConfirmPassword(password);
		acReg.clickPrivacyPolicy();
		acReg.clickSubscribe();
		acReg.clickContinueBtn();

		String confirmMessage = acReg.confirmationMessage();
		Assert.assertEquals(confirmMessage, "Your Account Has Been Created!");
		}
		catch(Exception e) {
			
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail();
		}
	}

}
