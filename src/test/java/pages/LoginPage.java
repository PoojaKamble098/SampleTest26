package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.TestBase;

public class LoginPage {
	
	@FindBy(id="user-name")
	WebElement uname;

	@FindBy(name="password")
	WebElement pwd;
	
	@FindBy(id="login-button")
	WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Action
	public void loginIntoApp(String strUser, String strPwd) {
		uname.sendKeys(strUser);
		pwd.sendKeys(strPwd);
		loginBtn.click();
	}

	public void closeApp() {
		TestBase.tearDown();
	}
}
