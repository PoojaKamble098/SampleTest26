package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	
	WebDriver driver;
	@FindAll ({ @FindBy(how = How.CSS,using="div.cart_item_lable")}) List<WebElement> items;
	@FindBy(id="checkout") WebElement checkoutBtn;
	@FindBy(css="span.title") WebElement checkoutTitle;
	@FindBy(id="first-name") WebElement firstName;
	@FindBy(id="last-name") WebElement lastName;
	@FindBy(id="postal-code") WebElement postalCode;
	@FindBy(id="cancel") WebElement cancel;
	@FindBy(id="continue") WebElement continue2;
	@FindBy(xpath="//button[@id= 'remove-sauce-labs-backpack']") WebElement remove;
	

	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void checkoutPage() {
		checkoutBtn.click();
	}
	public boolean isHeaderDisp() {
		return checkoutTitle.isDisplayed();
	}
	
	public boolean isItemAdded() {
		if(items.size() > 0) {
			return true;
		}
		else {
			return false;
		}
	}
		public void inputUserData(String fname, String lname, String post) {
			firstName.sendKeys(fname);
			lastName.sendKeys(lname);
			postalCode.sendKeys(post);
		}
		public void cancelAction() {
			cancel.click();
		}
		public void navigatetoCheckout() {
			if(isItemAdded()) {checkoutBtn.click();
		}
		}		
			public void continueCheckout()
			{
				continue2.click();
			}
			
			public void removeItem(String productName) {
		 
			//Find all cart items
				List<WebElement> cartItems = driver.findElements(By.xpath("//div[@class='cart_item']"));
				for (WebElement item : cartItems) {
					String name =item.findElement(By.className("inventory_item_name")).getText();
					
					if(name.equalsIgnoreCase(productName)) {
						WebElement removeButton = item.findElement(By.xpath("//button[contains(text(), 'Remove')]"));
						removeButton.click();
						System.out.println("Removed: "+productName);
						return;
					}
					
				}
				System.out.println("Item '" + productName + "' not found in cart. ");
			
}
}