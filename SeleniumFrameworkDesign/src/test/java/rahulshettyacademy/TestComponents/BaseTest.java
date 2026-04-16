package rahulshettyacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;

public class BaseTest {
	public WebDriver driver;

	public WebDriver initializeDriver() throws IOException
	{
		//properties class
		Properties prop = new Properties();
		//FileInputStream fil = new FileInputStream("C:\\Users\\anirb\\eclipse-workspace\\SeleniumFrameworkDesign\\src\\main\\java\\rahulshettyacademy\\resources\\GlobalData.properties");
		FileInputStream fil = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\rahulshettyacademy\\resources\\GlobalData.properties");
		
		prop.load(fil);
		String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
				if (browserName.equalsIgnoreCase("chrome"))
		{
					ChromeOptions option = new ChromeOptions();
					option.addArguments("headless");
					//driver = new ChromeDriver(option);
		WebDriverManager.chromedriver().setup();
		//driver = new ChromeDriver(option); To Run headless
		driver = new ChromeDriver();

		}
		else if (browserName.equalsIgnoreCase("edge"))
		{
			System.setProperty("webdriver.edge.driver", "C:\\Users\\anirb\\EdgeDriver\\msedgedriver.exe");
			driver = new EdgeDriver();
			
			
		}
		else
		{
			//Firefox
			System.setProperty("webdriver.gecko.driver", "C:\\Users\\anirb\\Firefox\\geckodriver.exe");
			driver = new FirefoxDriver();
		}
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
		}
	
	public String getScreenshot(String testcasename) throws IOException {
		
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 File Source = ts.getScreenshotAs(OutputType.FILE);
		 File fil = new File(System.getProperty("user.dir")+"//reports//"+ testcasename +".PNG");
		 FileUtils.copyFile(Source, fil);
		 return (System.getProperty("user.dir")+"//reports//"+ testcasename +".PNG");
		}
    
	public LandingPage launchApplication() throws IOException
	{
		WebDriver driver = initializeDriver();
		driver.get("https://rahulshettyacademy.com/client");
		
		LandingPage lndPage = new LandingPage(driver);
		return lndPage;
	}
	@AfterMethod(alwaysRun=true)
	public void closeBrowser()
	{
		driver.quit();
	}
	}

