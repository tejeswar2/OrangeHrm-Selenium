package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class LoginPage {

	private WebDriver d;
	
	private By usernameBox = By.xpath("//input[@placeholder='Username']");
	private By passBox = By.xpath("//input[@placeholder='Password']");
	private By LoginBtn = By.xpath("//button[normalize-space()='Login']");
	
	public LoginPage(WebDriver d) {
		this.d = d;
	}
	
	public void enterUsername(String username) {
		d.findElement(usernameBox).clear();
		d.findElement(usernameBox).sendKeys(username);
	}
	
	public void enterPass(String pass) {
		d.findElement(passBox).sendKeys(pass);
	} 
	
	public void loginClick() {
		d.findElement(LoginBtn).click();
	}
																															
	
	
}
