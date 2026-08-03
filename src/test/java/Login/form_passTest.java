package Login;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import genericUtility.BaseClass;
import genericUtility.dataprovider;
import genericUtility.excelUtility;
import genericUtility.webdriverUtility;
import objectRepository.formPage;
import objectRepository.homePage;

public class form_passTest extends BaseClass {
	@Test(dataProvider = "dataSender", dataProviderClass = dataprovider.class)
	public void form_page(String name, String email, String phone, String username, String designation, String experience) 
			throws EncryptedDocumentException, IOException, InterruptedException {
		homePage hp = new homePage(driver);
		hp.getEmployeeButton().click();
		hp.getAddEmloyeeButton().click();

		webdriverUtility wb=new webdriverUtility();
		excelUtility eu = new excelUtility();
		formPage fp = new formPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='Add Employee']")));

		fp.getNameTextField().sendKeys(name);
		fp.getEmailTextField().sendKeys(email);
		fp.getPhoneTextField().sendKeys(phone);
		fp.getUsernameTextField().sendKeys(username);
		fp.getDesignationTextField().sendKeys(designation);
		fp.getExperienceTextField().sendKeys(experience);

		WebElement dropdown = fp.getSelectDropdownField();
		wb.selectDropdown("Project1", dropdown);

		WebElement addBtn = fp.getSubmitButton();
		js.executeScript("arguments[0].click();", addBtn);
		
		Thread.sleep(1000);
		fp.getFormButton().click();
	}

}
