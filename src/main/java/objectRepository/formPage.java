package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class formPage {
	@FindBy(xpath="//label[text()='Name*']/following-sibling::input")
	private WebElement nameTextField;
	
	@FindBy(xpath="//label[text()='Email*']/following-sibling::input")
	private WebElement emailTextField;
	
	@FindBy(xpath="//label[text()='Phone*']/following-sibling::input")
	private WebElement phoneTextField;
	
	@FindBy(xpath="//label[text()='Username*']/following-sibling::input")
	private WebElement usernameTextField;
	
	@FindBy(xpath="//label[text()='Designation*']/following-sibling::input")
	private WebElement DesignationTextField;
	
	@FindBy(xpath="//label[text()='Experience*']/following-sibling::input")
	private WebElement experienceTextField;
	
	 @FindBy(xpath="//label[contains(text(),'Project')]/following::select[1]")
	 private WebElement selectDropdownField;
	 
	 @FindBy(xpath="//input[@type='submit' and @value='Add']")
	 private WebElement submitButton;
	 
	 @FindBy(xpath="(//button[@type='button'])[4]")
	 private WebElement formButton;
	 
	 public formPage(WebDriver driver) {
     	PageFactory.initElements(driver, this);
	}

	 public WebElement getNameTextField() {
		 return nameTextField;
	 }

	 public WebElement getEmailTextField() {
		 return emailTextField;
	 }

	 public WebElement getPhoneTextField() {
		 return phoneTextField;
	 }

	 public WebElement getUsernameTextField() {
		 return usernameTextField;
	 }

	 public WebElement getDesignationTextField() {
		 return DesignationTextField;
	 }

	 public WebElement getExperienceTextField() {
		 return experienceTextField;
	 }

	 public WebElement getSelectDropdownField() {
		 return selectDropdownField;
	 }

	 public WebElement getSubmitButton() {
		 return submitButton;
	 }

	 public WebElement getFormButton() {
		 return formButton;
	 }
	 
	 
	 
	 
	 

  
    
}
