package Login;

import java.io.IOException;

import java.time.Duration;

import javax.annotation.processing.SupportedOptions;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import genericUtility.BaseClass;
import genericUtility.excelUtility;
import genericUtility.fileUtility;
import genericUtility.listenerUtility;
import genericUtility.webdriverUtility;
import objectRepository.formPage;
import objectRepository.homePage;
@Listeners(listenerUtility.class)
public class user_passTest extends BaseClass {
	@Parameters("browser1")
	@Test
	public void loginNinza(@Optional("chrome") String browser1) throws EncryptedDocumentException, IOException {
	  
		homePage hp = new homePage(driver);
		hp.getEmployeeButton().click();
		
	}
	
}