package rahulshettyacademy;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshetty.data.dataReader;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartVerify;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.Product_List;
import rahulshettyacademy.pageobjects.orderPage;

public class Standalone2 extends BaseTest{

	@Test(dataProvider="getData",groups= {"Purchase"})
	//public void submitOrder(String email, String password, String productname) throws IOException{
	public void submitOrder(HashMap<String, String> input) throws IOException{
		// TODO Auto-generated method stub
		String prodName = "ADIDAS ORIGINAL";
		String countryname = "Ind";

		
		//driver.findElement(By.id("userEmail")).sendKeys("ani_d@gmail.com");
		//driver.findElement(By.id("userPassword")).sendKeys("Webmail@1");
		//driver.findElement(By.id("login")).click();
		LandingPage lndpage = launchApplication();
		System.out.println(input.get("email"));
		System.out.println(input.get("password"));
		System.out.println(input.get("product"));
		Product_List prodlst = lndpage.loginApplication(input.get("email"), input.get("password"));
		
		prodlst.addToCart(input.get("product"));
		CartVerify cverf = prodlst.cartPage();
		boolean match = cverf.cart(input.get("product"));
		Assert.assertTrue(match);    
		CheckOutPage chckpage = cverf.nextPage();
		String finalMessage = chckpage.countryList(countryname);
	    Assert.assertEquals(finalMessage, "THANKYOU FOR THE ORDER.");
	    
	    //driver.close();//it will close all the session of chrome.
			
			

	}
	@Test
	public void productValidation () throws  IOException{
		
		String prodName = "ZARA COAT 3";
		LandingPage lnd = launchApplication();
		Product_List prodlst = lnd.loginApplication("ani_d@gmail.com", "Webmail@1");
		
		Assert.assertEquals(prodlst.retrieveProduct(prodName).getText(), prodName);
		System.out.println(prodlst.retrieveProduct(prodName).getText());
		
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void orderValidation() throws IOException {
		
		String prodName = "ADIDAS ORIGINAL";
		LandingPage lnd = launchApplication();
		Product_List prodlst = lnd.loginApplication("ani_d@gmail.com", "Webmail@1");
		orderPage order = lnd.orderVerification();
		boolean match = order.orderVerify(prodName);
		Assert.assertTrue(match);
		
		
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		//return new Object [][] {{"ani_d@gmail.com","Webmail@1","ADIDAS ORIGINAL"},{"ani_d@gmail.com","Webmail@1","ZARA COAT 3"}};
		dataReader reader = new dataReader();
		List<HashMap<String, String >> data = reader.getjsondata();
		System.out.println(data);
		return new Object [] [] {{data.get(0)},{data.get(1)}};
		}
	
	
		     
			
	}


