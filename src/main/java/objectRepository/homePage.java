package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePage {
	@FindBy(xpath="*//li/a[text()='Employees']")
	private WebElement employeeButton;
	
	@FindBy(xpath="//button[span[text()='Add New Employee']]")
	private WebElement addEmloyeeButton;
	
	public homePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getEmployeeButton() {
		return employeeButton;
	}

	public WebElement getAddEmloyeeButton() {
		return addEmloyeeButton;
	}
	
	

}
