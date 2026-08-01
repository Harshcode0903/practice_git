package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(xpath="//input[@id='username']")
	private WebElement inputTextField;
	
	@FindBy(xpath="//input[@id='inputPassword']")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//button[text()='Sign in']")
	private WebElement ButtonLogin;
	
	@FindBy(xpath="//*[contains(@class, 'fa-right-from-bracket')]//*[local-name()='path']")
	private WebElement logoutButton;
	
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getInputTextField() {
		return inputTextField;
		
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getButtonLogin() {
		return ButtonLogin;
	}

	public WebElement getLogoutButton() {
		return logoutButton;
	}

	
	
	
	
	

}
