package rahulshettyacademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.CartVerify;
import rahulshettyacademy.pageobjects.orderPage;

public class AbstractComponent {
	
   WebDriver driver;
   public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
	   this.driver = driver;
	   PageFactory.initElements(driver, this);
	}
   
   @FindBy(xpath="//button[@routerlink='/dashboard/cart']")
   WebElement cartlink;
   
   @FindBy(xpath="//button[@routerlink='/dashboard/myorders']")
   WebElement orderLink;
   
   By cartvisibility = By.xpath("//div[@role='alert'][contains(text(),'Product Added To Cart')]");
   public CartVerify cartPage() {
	   visibilityof(cartvisibility);
	   cartlink.click();
	   CartVerify cverf = new	CartVerify(driver);
	   return cverf;
   }
   
   public orderPage orderVerification() {
	   orderLink.click();
	   orderPage order = new orderPage(driver);
	   return order;
   }

   public void	visibilityof (By findby)
   {
   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
   wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
}
}

