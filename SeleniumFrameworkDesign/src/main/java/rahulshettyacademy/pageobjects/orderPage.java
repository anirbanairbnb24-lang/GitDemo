package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class orderPage extends AbstractComponent{

	WebDriver driver;
	public orderPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver =  driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> tablerows;
	
	public boolean orderVerify(String productname)
	{
		boolean match = tablerows.stream().anyMatch(tblrow -> tblrow.getText().equalsIgnoreCase(productname));
		return match;
	}
	
	

}
