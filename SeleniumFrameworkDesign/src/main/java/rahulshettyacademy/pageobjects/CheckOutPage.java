package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent{
	

	WebDriver driver;


	public CheckOutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="input[placeholder='Select Country']")
	WebElement countryEle;
	
	@FindBy(xpath="//a[@class='btnn action__submit ng-star-inserted']")
	WebElement fnlchck;
	
	@FindBy(xpath="//button[@class='ta-item list-group-item ng-star-inserted']")
	List<WebElement> countrylist;
	
	@FindBy(css=".hero-primary")
	WebElement messageEle;
	
	
	public String countryList(String countryname)
	{
		countryEle.sendKeys(countryname);
		WebElement cntry = countrylist.stream().filter(coun -> coun.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
		cntry.click();
		fnlchck.click();
		String finalMessage = messageEle.getText();
		return finalMessage;
			}
	
	

     

}
