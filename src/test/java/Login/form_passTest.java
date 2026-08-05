package Login;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import genericUtility.BaseClass;
import genericUtility.dataprovider;
import genericUtility.listenerUtility;
import genericUtility.webdriverUtility;
import objectRepository.formPage;
import objectRepository.homePage;

@Listeners(listenerUtility.class)
public class form_passTest extends BaseClass {
	private static final long EXPLICIT_WAIT = 20;
	
	@Test(dataProvider = "dataSender", dataProviderClass = dataprovider.class)
	public void form_page(String name, String email, String phone, String username, String designation, String experience) 
			throws EncryptedDocumentException, IOException, InterruptedException {
		
		try {
			homePage hp = new homePage(driver);
			hp.getEmployeeButton().click();
			System.out.println("Employee button clicked");
			
			hp.getAddEmloyeeButton().click();
			System.out.println("Add Employee button clicked");

			webdriverUtility wb = new webdriverUtility();
			formPage fp = new formPage(driver);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			
			// Wait for Add Employee form to be visible
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='Add Employee']")));
			System.out.println("Add Employee form is visible");

			// Fill in employee details
			fp.getNameTextField().sendKeys(name);
			System.out.println("Name entered: " + name);
			
			fp.getEmailTextField().sendKeys(email);
			System.out.println("Email entered: " + email);
			
			fp.getPhoneTextField().sendKeys(phone);
			System.out.println("Phone entered: " + phone);
			
			fp.getUsernameTextField().sendKeys(username);
			System.out.println("Username entered: " + username);
			
			fp.getDesignationTextField().sendKeys(designation);
			System.out.println("Designation entered: " + designation);
			
			fp.getExperienceTextField().sendKeys(experience);
			System.out.println("Experience entered: " + experience);

			// Select project from dropdown
			WebElement dropdown = fp.getSelectDropdownField();
			wb.selectDropdown("Project1", dropdown);
			System.out.println("Dropdown selected: Project1");

			// Submit the form with retry logic
			WebElement addBtn = fp.getSubmitButton();
			wait.until(ExpectedConditions.elementToBeClickable(addBtn));
			System.out.println("Submit button is clickable");
			
			// Scroll to button to ensure it's in viewport
			js.executeScript("arguments[0].scrollIntoView(true);", addBtn);
			Thread.sleep(500);
			
			// Try regular click, if intercepted use JS click
			try {
				addBtn.click();
				System.out.println("Submit button clicked successfully");
			} catch (ElementClickInterceptedException e) {
				System.out.println("Element click intercepted, retrying with JavaScript click");
				js.executeScript("arguments[0].click();", addBtn);
				System.out.println("Submit button clicked via JavaScript");
			}
			
			// Wait for form submission to complete - button should become stale or disappear
			try {
				wait.until(ExpectedConditions.stalenessOf(addBtn));
				System.out.println("Form submission detected - button is stale");
			} catch (StaleElementReferenceException e) {
				System.out.println("Element already stale - form likely submitted");
			} catch (Exception e) {
				System.out.println("Waiting for form submission completion with alternative method");
				// Wait for success message or navigation
				Thread.sleep(2000);
			}
			
			// Navigate back to form
			fp.getFormButton().click();
			System.out.println("Form button clicked - navigating back");
			
		} catch (Exception e) {
			System.out.println("Test failed with exception: " + e.getClass().getSimpleName());
			System.out.println("Error message: " + e.getMessage());
			throw e;
		}
	}
}
