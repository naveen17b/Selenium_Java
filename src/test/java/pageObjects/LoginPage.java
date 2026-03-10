package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

public LoginPage(WebDriver driver) {
		
		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement EmailTxt;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement passwordTxt;

	@FindBy(xpath = "//input[@value='Login']")
	WebElement loginBtn;

	public void sendEmailText(String email) {

		EmailTxt.sendKeys(email);;
	}

	public void sendPasswordText(String password) {

		passwordTxt.sendKeys(password);
	}

	public void clickLoginButton() {

		loginBtn.click();
	}

}
