package genericUtility;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import objectRepository.LoginPage;


public class BaseClass {
	
	private static final long IMPLICIT_WAIT = 10;
	private static final long EXPLICIT_WAIT = 20;
	
	public WebDriver driver = null;
	public javaUtility jutil = new javaUtility();
	public webdriverUtility wutil = new webdriverUtility();
	public fileUtility futil = new fileUtility();
	public excelUtility eutil = new excelUtility();
	public static ExtentTest test;
	public static ExtentReports ereport;


	@BeforeSuite
	public void reportCnfig() {
		ExtentSparkReporter spark = new ExtentSparkReporter(
				"./HTML_reports/ExtentReport_" + jutil.getSystemTime() + ".html");
		ereport = new ExtentReports();
		ereport.attachReporter(spark);
	}

	@BeforeClass
	@Parameters("browser")
	public void openBrowser(@Optional("chrome") String browser) throws IOException {
		if (browser.equals("chrome")) {
			ChromeOptions chromeOptions = new ChromeOptions();
			chromeOptions.addArguments(
				"--disable-sync", "--disable-notifications",
				"--no-first-run","--guest");
			driver = new ChromeDriver(chromeOptions);
		} else if (browser.equals("firefox")) {
			FirefoxOptions firefoxOptions = new FirefoxOptions();
			firefoxOptions.addPreference("dom.webnotifications.enabled", false);
			driver = new FirefoxDriver(firefoxOptions);
		} else if (browser.equals("edge")) {
			EdgeOptions edgeOptions = new EdgeOptions();
			Map<String, Object> edgePrefs = new HashMap<>();
			edgePrefs.put("profile.default_content_setting_values.notifications", 2);
			edgeOptions.setExperimentalOption("prefs", edgePrefs);
			driver = new EdgeDriver(edgeOptions);
		} else {
			System.out.println("Invalid browser: " + browser + ". Defaulting to Chrome.");
			ChromeOptions chromeOptions = new ChromeOptions();
			chromeOptions.addArguments("--disable-sync", "--no-first-run","--disable-notification","--guest");
			driver = new ChromeDriver(chromeOptions);
		}
		
		if (driver != null) {
			wutil.maximize(driver);
			wutil.implicitlyWait(driver, IMPLICIT_WAIT);
			driver.get(futil.getDataFromPropertyFile("url"));
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
			try {
				wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='username']")));
				System.out.println("Browser opened and login page loaded successfully.");
			} catch (Exception e) {
				System.out.println("Login page element not found. Current URL: " + driver.getCurrentUrl());
				throw e;
			}
		} else {
			throw new RuntimeException("Failed to initialize WebDriver for browser: " + browser);
		}
	}

	@BeforeMethod
	public void login() throws IOException, InterruptedException {
		LoginPage lp = new LoginPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
			
			wait.until(ExpectedConditions.elementToBeClickable(lp.getInputTextField()));
			System.out.println("Username field is ready");
			
			lp.getInputTextField().sendKeys(futil.getDataFromPropertyFile("username"));
			System.out.println("Username entered");
			
			wait.until(ExpectedConditions.elementToBeClickable(lp.getPasswordTextField()));
			System.out.println("Password field is ready");
			
			lp.getPasswordTextField().sendKeys(futil.getDataFromPropertyFile("password"));
			System.out.println("Password entered");
			
			lp.getButtonLogin().click();
			System.out.println("Login button clicked");
			
		}
	

	@AfterMethod
	public void logout() throws InterruptedException {
			LoginPage lp = new LoginPage(driver);
			/*WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
			
			wait.until(ExpectedConditions.elementToBeClickable(lp.getLogoutButton()));
			Thread.sleep(2000); // Wait for 2 seconds to ensure the logout button is clickable
			lp.getLogoutButton().click();
			System.out.println("Logout successful.");
			*/
			WebElement element = lp.getLogoutButton();
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
			element.click();
			System.out.println("Logout successful.");
		
	}

	@AfterClass
	public void closeBrowser() {
		driver.close();
		System.out.println("Browser closed successfully.");
	}

	@AfterSuite
	public void reportBackup() {
		ereport.flush();
	}


}

