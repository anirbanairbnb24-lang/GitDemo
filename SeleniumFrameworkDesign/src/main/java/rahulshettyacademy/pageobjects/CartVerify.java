package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CartVerify extends AbstractComponent{

	WebDriver driver;
	public CartVerify(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
	}

	@FindBy(xpath="//ul[@class='cartWrap ng-star-inserted']")
	List<WebElement> cartlist;
	@FindBy(css="li.totalRow > button.btn.btn-primary")
	WebElement nxtpage;
	
	By cartlst = By.xpath("//div[@class='cartSection']//h3");
	
	public boolean cart(String productname)
	{
		boolean match = cartlist.stream().anyMatch(cart-> cart.findElement(cartlst).getText().equalsIgnoreCase(productname));
		System.out.println(match);
		return match;
		
	}

	public CheckOutPage nextPage()
	{
		
		nxtpage.click();
		CheckOutPage chckpage = new CheckOutPage(driver);
		return chckpage;
	}
	
}
