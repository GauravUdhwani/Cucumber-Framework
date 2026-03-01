package PAGEObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver ldriver;
	
	public LoginPage(WebDriver rDriver)
	{
		ldriver = rDriver;
		
		PageFactory.initElements(rDriver, this);
	}
	
	@FindBy(id = "Email")
	WebElement email;
	
	@FindBy(id = "Password")
	WebElement pwd;
	
	@FindBy(xpath = "//button[@class = 'button-1 login-button']")
	WebElement LoginBtn;
	
	@FindBy(linkText = "Logout")
	WebElement logout;
	
	public void enterEmail(String emailAdd)
	{
		email.clear();
		email.sendKeys(emailAdd);
	}
	
	public void enterPassword(String Pwd)
	{
		pwd.clear();
		pwd.sendKeys(Pwd);
	}
	
	public void clickonLoginbutton()
	{
		LoginBtn.click();
	}
	
	public void clickonLogoutbutton()
	{
		logout.click();
	}
	
	

}
