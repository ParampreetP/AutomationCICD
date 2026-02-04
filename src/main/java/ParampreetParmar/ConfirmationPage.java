package ParampreetParmar;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import ParampreetParmar.AbstractComponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{

	WebDriver driver;
	
	@FindBy(xpath="//h1[text()= ' Thankyou for the order. ']")
	WebElement confirmationMessage;



	//constructor is the first method to execute, so need to initialize the driver and pagefactory
	public ConfirmationPage(WebDriver driver) {
		//initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	public boolean confirmMsg() {

		return confirmationMessage.getText().equalsIgnoreCase("THANKYOU FOR THE ORDER.");
		
	}
	
}
