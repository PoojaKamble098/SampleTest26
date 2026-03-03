package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage {
	
	@FindBy(css="span.title") 
	WebElement title;
	@FindBy(id="cancel") 
	WebElement cancel;
	@FindBy(id="finish") 
	WebElement finish;
	
	public CheckoutOverviewPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void cancelAction() {
		cancel.click();
	}
	public void finishAction() {
		finish.click();
	
	}

}
