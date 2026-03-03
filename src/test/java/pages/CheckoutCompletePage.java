package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage {
	
	@FindBy(css="span.title")
	WebElement title;
	
	@FindBy(xpath="//div//h2[@class=\"complete-header\"]")
	WebElement successMsg;
	
	@FindBy(id="back-to-products")
	WebElement backToHome;
	
	public CheckoutCompletePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public boolean verifyTitle() {
		return title.isDisplayed();
	}
	public boolean verifyMsg() {
		return successMsg.isDisplayed();
	}
	public void backToHome() {
		backToHome.click();
	}
		
	}

