package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	
	WebDriver driver;
	//Constructor executes first in the class
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//PageFactory
	@FindBy(id="userEmail")
	WebElement userEmail;
	@FindBy(id="userPassword")
	WebElement passwordEle;

	//PageFactory
	@FindBy(id="login")
	WebElement submit;
	By invalidpass = By.xpath("//*[@id=\"toast-container\"]/div/div");
	@FindBy(xpath="//*[@id=\"toast-container\"]/div/div")
	WebElement inavlidmsg;
	public Product_List loginApplication(String Email, String password)
	{
		//Normal
		//WebElement passwordEle = driver.findElement(By.id("userPassword"));
		userEmail.sendKeys(Email);
		passwordEle.sendKeys(password);
		submit.click();
		Product_List prodlst = new Product_List(driver);
		return prodlst;
	}
	
	public String invalidloginApplication(String Email, String password)
	{
		//Normal
		//WebElement passwordEle = driver.findElement(By.id("userPassword"));
		userEmail.sendKeys(Email);
		passwordEle.sendKeys(password);
		submit.click();
		visibilityof(invalidpass);
		String msg = inavlidmsg.getText();
		return msg;

	}
	
	
}
