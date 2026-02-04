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

public class PlaceOrderPage extends AbstractComponent{

	WebDriver driver;
	
	@FindBy(xpath="//input[@placeholder= 'Select Country']")
	WebElement country;
	
	@FindBy(css=".action__submit")
	WebElement submitBtn;
	

	@FindBy(xpath="(//button[contains(@class, 'ta-item')])[1]")
	WebElement selectCountry;


	//constructor is the first method to execute, so need to initialize the driver and pagefactory
	public PlaceOrderPage(WebDriver driver) {
		//initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void selectCountry(String countryStr) {
		Actions a = new Actions(driver);
		a.sendKeys(country,countryStr).build().perform();
		waitForElementToAppear(By.cssSelector(".ta-results"));
		selectCountry.click();
	}
	
	
	public void submit() {
		submitBtn.click();
	}
	
	
	//public boolean confirmMsg() {

	//	String confirmMsg= driver.findElement(By.xpath("//h1[text()= ' Thankyou for the order. ']")).getText();
		
		
	//}
	
}
