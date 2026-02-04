package ParampreetParmar;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ParampreetParmar.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{

	WebDriver driver;
	
	@FindBy(xpath="//p[@class= 'itemNumber']/following-sibling::h3")
	List<WebElement> cartItems;
	
	@FindBy(xpath="//button[text()= 'Checkout']")
	WebElement checkout; 

	//constructor is the first method to execute, so need to initialize the driver and pagefactory
	public CartPage(WebDriver driver) {
		//initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public boolean verifyProductDisplay(String productName) {
		return cartItems.stream().anyMatch(cartItem-> cartItem.getText().equalsIgnoreCase(productName));

	}
	public void goToCheckout() {
		checkout.click();
	}
}
