package POM_Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TitleUrl {
	
	private WebDriver dr;
	
	@FindBy(id = "user-name")
	WebElement ur;
	
	@FindBy(id = "password")
	WebElement pass;
	
	@FindBy(id="login-button")
	WebElement btn;
	
	public TitleUrl(WebDriver dr) {
		this.dr = dr;
		PageFactory.initElements(dr,this);
	}
	
	public void userName(String username) {
		ur.sendKeys(username);
	}
	
	public void PassWord(String passWord) {
		pass.sendKeys(passWord);
	}
	
	public void Login() {
		btn.click();
	}
	
	public String getTitle() {
		return dr.getTitle();
	}
	
	public String getUrl() {
		return dr.getCurrentUrl();
	}
	
	
	
}
