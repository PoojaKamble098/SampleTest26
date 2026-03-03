package stepDefs;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.TestBase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CheckoutCompletePage;
import pages.CheckoutOverviewPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductListPage;

public class PlaceOrderstepDef {
	WebDriver driver;
	LoginPage loginpage;
	ProductListPage listPage;
	CheckoutPage cartPage;
	CheckoutOverviewPage overviewPage;
	CheckoutCompletePage completePage;
	//Background: Login process
	public PlaceOrderstepDef() {
		
		driver = TestBase.getdriver();
		loginpage = new LoginPage(driver);
		TestBase.openUrl("https://www.saucedemo.com/");
		listPage = new ProductListPage(driver);
		cartPage = new CheckoutPage(driver);
		overviewPage = new CheckoutOverviewPage(driver);
		completePage = new CheckoutCompletePage(driver);
	}
	
	
	@Given("User is on loging page")
	public void user_is_on_login_page() {
		TestBase.openUrl("https://www.saucedemo.com/");
	    
	}
	
	@When("User enters {string} and {string}")
	public void user_enters_and(String strUser, String strPwd) {
		loginpage.loginIntoApp(strUser, strPwd);
	}
	
	@Then("User should be on Home page")
	public void user_should_be_on_home_page() {
		Assert.assertTrue(listPage.isHeaderDisp(),"Products-Header not displayed");}
	
	////Add on Item
	
	
	@When("User add item to cart")
	public void user_add_item_to_cart() {
		listPage.addITems("Sauce Labs Backpack" , "Sauce Labs Bike Light");
		listPage.cartPage();
	
	  }
	@Then("Item must be added")
	public void item_must_be_added() {
		Assert.assertTrue(listPage.isHeaderDisp(), "Products-Header not displayed");
		Assert.assertTrue(cartPage.isItemAdded());
		cartPage.checkoutPage();
	 }
	
//	Delete an Item
	

	@When("User delete an items")
	public void user_delete_an_items() {
  	 listPage.cartPage();
  	cartPage.removeItem("Sauce Labs Backpack");
	}
	
	@Then("Should delete item from cart")
	public void should_delete_item_from_cart() {
	
		Assert.assertTrue(cartPage.isItemAdded());
	}
	//Checkout Order

	
	@When("User do checkout")
	public void user_do_checkout() {
		listPage.cartPage();
		cartPage.navigatetoCheckout();
		    
	}
	@Then("Should navigate to Checkout page")
	public void should_navigate_to_checkout_page() {
		cartPage.inputUserData("Pooja" , "P" , "600111");
		cartPage.continueCheckout();
		overviewPage.finishAction();
		
		Assert.assertTrue(completePage.verifyTitle(),"Checkout: Complete!");
		Assert.assertTrue(completePage.verifyMsg(),"Thank you for your oderd!");
		completePage.backToHome();
		Assert.assertTrue(listPage.isHeaderDisp(),"Products");
		System.out.println("Success!!!");
	   
	}
	
}
