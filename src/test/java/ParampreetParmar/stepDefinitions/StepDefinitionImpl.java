package ParampreetParmar.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import ParampreetParmar.CartPage;
import ParampreetParmar.ConfirmationPage;
import ParampreetParmar.LandingPage;
import ParampreetParmar.PlaceOrderPage;
import ParampreetParmar.ProductCatalogue;
import ParampreetParmar.TestComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest{
    public LandingPage landingPage;
    public ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationPage;
	@Given("I landed on the ecommerce Page")
	public void I_landed_on_the_ecommerce_Page() throws IOException {
		//code
		landingPage= launchApplication();
	}
	
	
	@Given("^Logged in with the username (.+) and password (.+)$")
	public void logged_in_with_the_username_parmar_parampreet_gmail_com_and_password_pasword(String username, String password) {
	    // Write code here that turns the phrase above into concrete actions	
		landingPage.loginApplication(username, password);	
	}

	@When("^I add product (.+) from cart$")
	public void i_add_product_from_cart(String product) {
	    // Write code here that turns the phrase above into concrete actions
		productCatalogue = new ProductCatalogue(driver);

		List<WebElement> products = productCatalogue.getProductList();

		productCatalogue.addProductToCart(product);




	}

	@When("^Checkout (.+) and submit the order$")
	public void checkout_zarac_oat_and_submit_the_order(String product) {

		productCatalogue.goToCartPage();

		CartPage cartPage = new CartPage(driver);
		Assert.assertTrue(cartPage.verifyProductDisplay(product));

		cartPage.goToCheckout();

		PlaceOrderPage placeOrderPage = new PlaceOrderPage(driver);
		placeOrderPage.selectCountry("United States");

		placeOrderPage.submit();

		 confirmationPage = new ConfirmationPage(driver);
	}

	@Then("Verify {string} message is displayed on ConfirmationPage")
	public void verify_message_is_displayed_on_confirmation_page(String string) {
		Assert.assertTrue(confirmationPage.confirmMsg());
		driver.close();
	}
}
