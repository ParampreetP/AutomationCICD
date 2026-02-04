package ParampreetParmar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ParampreetParmar.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{

	WebDriver driver;
	
	//constructor is the first method to execute, so need to initialize the driver and pagefactory
	public LandingPage(WebDriver driver) {
		//initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	//PageFactory
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	

	@FindBy(id="login")
	WebElement login;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessag;
	
	
	public void loginApplication(String email, String password) {
		
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		
		login.click();
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");

	}
	
	
	public String getErrorMessage() {
		waitForElementToAppearEle(errorMessag);
		return errorMessag.getText();
	}
}
