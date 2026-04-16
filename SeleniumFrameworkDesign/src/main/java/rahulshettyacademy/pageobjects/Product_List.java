package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class Product_List extends AbstractComponent {

	WebDriver driver;
	public Product_List(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver =driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='col-lg-4 col-md-6 col-sm-10 offset-md-0 offset-sm-1 mb-3 ng-star-inserted']//h5")
	List<WebElement> prodList;
	

	
	By addCart = By.xpath("./ancestor::div[contains(@class,'col-lg-4')]//button[contains(.,'Add To Cart')]");
			
	

	
	
	
	public WebElement retrieveProduct (String productname)
	{
		WebElement prod = prodList.stream()
		        .filter(product -> product.getText().equals(productname))
		        .findFirst()
		        .orElse(null);
		return prod;
	}
	
	public void addToCart (String productname)
	{
		WebElement prod = retrieveProduct(productname);
		prod.findElement(addCart).click();
	}
	
	
	
	

	


}
