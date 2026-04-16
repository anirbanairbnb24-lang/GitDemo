package rahulshettyacademy;

import static org.testng.Assert.assertEquals;


import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;



import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.*;
import rahulshettyacademy.pageobjects.CartVerify;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.Product_List;

public class Invalid_login extends BaseTest {

	@Test
	public void submitOrder() throws IOException{
		// TODO Auto-generated method stub


		String Errormsg ="Incorrect email or password.";
		//driver.findElement(By.id("userEmail")).sendKeys("ani_d@gmail.com");
		//driver.findElement(By.id("userPassword")).sendKeys("Webmail@1");
		//driver.findElement(By.id("login")).click();
		LandingPage lndpage = launchApplication();
	    String msg = lndpage.invalidloginApplication("anid@gmail.com", "Webmail@1");
	    Assert.assertEquals(Errormsg, msg);

	
	    //driver.close();//it will close all the session of chrome.
			
			

	}
	
	@Test(retryAnalyzer = Retry.class)
	public void productvalidation() throws IOException
	{
		String prodName = "ADIDAS ORIGINAL1";
		String countryname = "Ind";

		
		//driver.findElement(By.id("userEmail")).sendKeys("ani_d@gmail.com");
		//driver.findElement(By.id("userPassword")).sendKeys("Webmail@1");
		//driver.findElement(By.id("login")).click();
		LandingPage lndpage = launchApplication();
		Product_List prodlst = lndpage.loginApplication("ani_d@gmail.com", "Webmail@1");
		
		prodlst.addToCart(prodName);
		CartVerify cverf = prodlst.cartPage();
		boolean match = cverf.cart(prodName);
		Assert.assertFalse(match);    
		
	}
		     
			
	}


