package ParampreetParmar.AbstractComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ParampreetParmar.CartPage;
import ParampreetParmar.OrdersPage;

public class AbstractComponent {

	WebDriver driver;
	
	@FindBy(css="[routerLink*='cart']")
	WebElement cartIcon;
	
	
	@FindBy(css="[routerLink*='myorders']")
	WebElement orderHeader;
	
	
	public AbstractComponent(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForElementToAppearEle(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(ele));		
	}
	
	public void waitForElementToDisappear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	public void goToCartPage() {
		cartIcon.click();
	}
	
	public OrdersPage goToOrdersPage() {
		orderHeader.click();
		OrdersPage orderPage = new OrdersPage(driver);
		return orderPage;
		
	}
}
