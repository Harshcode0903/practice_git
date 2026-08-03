package genericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import objectRepository.LoginPage;


public class BaseClass {
	public WebDriver driver=null;
	public javaUtility jutil = new javaUtility();
	public webdriverUtility wutil = new webdriverUtility();
	public fileUtility futil = new fileUtility();
	public excelUtility eutil = new excelUtility();


	@BeforeSuite
	public void reportConfiguration() {
		
	}

	@BeforeClass
	@Parameters("browser")
	public void openBrowser(@Optional("chrome") String browser) throws IOException  {
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		wutil.maximize(driver);
		wutil.implicitlyWait(driver);
		driver.get(futil.getDataFromPropertyFile("url"));
	}

	@BeforeMethod
	public void login() throws IOException, InterruptedException {
		LoginPage lp = new LoginPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(lp.getInputTextField()));
		lp.getInputTextField().sendKeys(futil.getDataFromPropertyFile("username"));
		lp.getPasswordTextField().sendKeys(futil.getDataFromPropertyFile("password"));
		lp.getButtonLogin().click();

	}

	@AfterMethod
	public void logout() throws InterruptedException  {
		LoginPage lp = new LoginPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(lp.getLogoutButton()));
		lp.getLogoutButton().click();  
	}

	@AfterClass
	public void closeBrowser() {
		driver.close();
	}

	@AfterSuite
	public void reportBackup() {
		
	}

}

