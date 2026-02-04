package ParampreetParmar.Tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ParampreetParmar.CartPage;
import ParampreetParmar.ConfirmationPage;
import ParampreetParmar.LandingPage;
import ParampreetParmar.OrdersPage;
import ParampreetParmar.PlaceOrderPage;
import ParampreetParmar.ProductCatalogue;
import ParampreetParmar.TestComponents.BaseTest;

public class SubmitOrderTest extends BaseTest {
	//String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups= {"Purchase"})
	public void submitOrder(HashMap<String, String> input) throws IOException {
		//	public void submitOrder(String email, String password, String productName) throws IOException {


		LandingPage landingPage = launchApplication();

		landingPage.loginApplication(input.get("email"), input.get("password"));

		ProductCatalogue productCatalogue = new ProductCatalogue(driver);

		List<WebElement> products = productCatalogue.getProductList();

		productCatalogue.addProductToCart(input.get("productName"));



		productCatalogue.goToCartPage();

		CartPage cartPage = new CartPage(driver);
		Assert.assertTrue(cartPage.verifyProductDisplay(input.get("productName")));

		cartPage.goToCheckout();

		PlaceOrderPage placeOrderPage = new PlaceOrderPage(driver);
		placeOrderPage.selectCountry("United States");

		placeOrderPage.submit();

		ConfirmationPage confirmationPage = new ConfirmationPage(driver);


		Assert.assertTrue(confirmationPage.confirmMsg());
	}
	
	//Verify Zara Coat 3 is displaying in orders page
	@Test(dependsOnMethods = {"submitOrder"})
	public void OrderHistoryTest() throws IOException {
		String productName = "ZARA COAT 3";
		LandingPage landingPage = launchApplication();

		landingPage.loginApplication("Parmar.Parampreet@gmail.com", "Test123@");
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		OrdersPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));

	}

	
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		//data provider lets you run a test with mutliple data sets
		//return new Object[][]{{}, {}} 
		//object lets you ignore if data is a int string etc 
		//HashMap<String, String> map = new HashMap<String, String>();
		//map.put("email", "Parmar.Parampreet@gmail.com");
		//map.put("password", "Test123@");
		//map.put("productName", "ZARA COAT 3");
		
		//HashMap<String, String> map1 = new HashMap<String, String>();
		//map1.put("email", "Parmar.Parampreet@gmail.com");
		//map1.put("password", "Test123@");
		//map1.put("productName", "ADIDAS ORIGINAL");

		//		return new Object[][]{{"Parmar.Parampreet@gmail.com", "Test123@", "ZARA COAT 3"}, {"Parmar.Parampreet@gmail.com", "Test123@", "ADIDAS ORIGINAL"}} ;
		
		List<HashMap<String, String>> map = getJsonDataToMap(System.getProperty("user.dir")+
				"//src//test//java//ParampreetParmar//Data//PurchaseOrder.json");
		return new Object[][]{{map.get(0)}, {map.get(1)}} ;
		
	}
	
}
