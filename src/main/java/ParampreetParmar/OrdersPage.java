package ParampreetParmar;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ParampreetParmar.AbstractComponents.AbstractComponent;

public class OrdersPage extends AbstractComponent{

	WebDriver driver;
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productNames;
	
	

	//constructor is the first method to execute, so need to initialize the driver and pagefactory
	public OrdersPage(WebDriver driver) {
		//initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public boolean verifyOrderDisplay(String productName) {
		return productNames.stream().anyMatch(cartItem-> cartItem.getText().equalsIgnoreCase(productName));

	}

	}

