package genericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get(futil.getDataFromPropertyFile("url"));
		
		// Wait for page to be ready before proceeding to login
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		try {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='username']")));
		} catch (Exception e) {
			System.out.println("Login page element not found. Current URL: " + driver.getCurrentUrl());
		}
	}

	@BeforeMethod
	public void login() throws IOException, InterruptedException {
		LoginPage lp = new LoginPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		try {
			// Wait for element to be clickable (not just visible)
			wait.until(ExpectedConditions.elementToBeClickable(lp.getInputTextField()));
			Thread.sleep(500); // Small delay for page stability
			lp.getInputTextField().sendKeys(futil.getDataFromPropertyFile("username"));
			wait.until(ExpectedConditions.elementToBeClickable(lp.getPasswordTextField()));
			lp.getPasswordTextField().sendKeys(futil.getDataFromPropertyFile("password"));
			wait.until(ExpectedConditions.elementToBeClickable(lp.getButtonLogin()));
			lp.getButtonLogin().click();
			Thread.sleep(1000); // Wait for login to complete
		} catch (Exception e) {
			System.out.println("Login failed: " + e.getMessage());
			System.out.println("Current URL: " + driver.getCurrentUrl());
			System.out.println("Page Title: " + driver.getTitle());
			throw e;
		}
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

