package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {

		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement firstName;

	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement lastName;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement emailtxt;

	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement telephonetxt;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement passwordtxt;

	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement confirmPasswordtxt;

	@FindBy(xpath = "//label[normalize-space()='Yes']")
	WebElement subscribe;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement privacyPolicy;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueButton;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement confirmMessage;

	public void setFirstName(String fname) {

		firstName.sendKeys(fname);
	}

	public void setLastName(String lname) {

		lastName.sendKeys(lname);
	}

	public void setEmail(String email) {

		emailtxt.sendKeys(email);
	}

	public void setTelephoneNumber(String telephone) {

		telephonetxt.sendKeys(telephone);
	}

	public void setPassword(String password) {

		passwordtxt.sendKeys(password);
	}

	public void setConfirmPassword(String confirmPassword) {

		confirmPasswordtxt.sendKeys(confirmPassword);
	}

	public void clickSubscribe() {

		subscribe.click();
	}

	public void clickPrivacyPolicy() {

		privacyPolicy.click();
	}

	public void clickContinueBtn() {

		continueButton.click();
	}

	public String confirmationMessage() {
		try {
			return (confirmMessage.getText());

		} catch (Exception e) {
			return (e.getMessage());
		}
	}

}
