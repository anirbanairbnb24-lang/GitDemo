package rahulshettyacademy;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;

public class Standalone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		LandingPage lndPage = new LandingPage(driver);
		driver.findElement(By.id("userEmail")).sendKeys("ani_d@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Webmail@1");
		driver.findElement(By.id("login")).click();
		List<WebElement> products = driver.findElements(
			    By.xpath("//div[@class='col-lg-4 col-md-6 col-sm-10 offset-md-0 offset-sm-1 mb-3 ng-star-inserted']//h5")
			);

			for(WebElement x: products)
			{
			    String Str1 = x.getText();
			    System.out.println(Str1);
			}

			WebElement prod = products.stream()
			        .filter(product -> product.getText().equals("ADIDAS ORIGINAL"))
			        .findFirst()
			        .orElse(null);

			System.out.println(prod);

			prod.findElement(
			        By.xpath("./ancestor::div[contains(@class,'col-lg-4')]//button[contains(.,'Add To Cart')]")
			).click();
			
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert'][contains(text(),'Product Added To Cart')]")));
			driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
			List<WebElement> carts = driver.findElements(By.xpath("//ul[@class='cartWrap ng-star-inserted']"));
			for(WebElement y : carts)
			{
				System.out.println(y.findElement(By.xpath("//div[@class='cartSection']//h3")).getText());
			}
			boolean match = carts.stream().anyMatch(cart-> cart.findElement(By.xpath("//div[@class='cartSection']//h3")).getText().equalsIgnoreCase("ADIDAS ORIGINAL"));
			System.out.println(match);
			Assert.assertTrue(match);
			driver.findElement(By.cssSelector("li.totalRow > button.btn.btn-primary")).click();
			driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("Ind");
			List<WebElement> country = driver.findElements(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted']"));
			for(WebElement c : country)
			{
				System.out.println(c.getText());
			}
		     WebElement c = country.stream().filter(coun -> coun.getText().equals("India")).findFirst().orElse(null);
		     c.click();
		     driver.findElement(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")).click();
		     String finalMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		     Assert.assertEquals(finalMessage, "THANKYOU FOR THE ORDER.");
		     driver.close();
		     
			}
	}


