package ParampreetParmar.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.sun.net.httpserver.Authenticator.Retry;

import ParampreetParmar.CartPage;
import ParampreetParmar.ConfirmationPage;
import ParampreetParmar.LandingPage;
import ParampreetParmar.PlaceOrderPage;
import ParampreetParmar.ProductCatalogue;
import ParampreetParmar.TestComponents.BaseTest;

public class ErrorValidations extends BaseTest {


	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer = ParampreetParmar.TestComponents.Retry.class)
	public void ProductErrorValidation() throws IOException {
		String productName = "ZARA COAT 3";
		String falseProductNameString = "ZARA COAT 3333";

		LandingPage landingPage = launchApplication();

		landingPage.loginApplication("Parmar.Parampreet@gmail.com", "Test123@");

		ProductCatalogue productCatalogue = new ProductCatalogue(driver);

		List<WebElement> products = productCatalogue.getProductList();

		productCatalogue.addProductToCart(productName);



		productCatalogue.goToCartPage();

		CartPage cartPage = new CartPage(driver);
		Assert.assertFalse(cartPage.verifyProductDisplay(falseProductNameString));

		
	}
	

	@Test
	public void LoginErrorValidation() throws IOException {

		
		LandingPage landingPage = launchApplication();

		landingPage.loginApplication("Parmar.Parampreet@gmail.com", "fakepassword");

		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		
		Assert.assertEquals(landingPage.getErrorMessage(), "Incorrect email or password.");
		
	}
}
