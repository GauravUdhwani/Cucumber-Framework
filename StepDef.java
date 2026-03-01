package StepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PAGEObject.LoginPage;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;


public class StepDef {
	
	public WebDriver driver;
	public LoginPage loginpg;

	@Given("User launch Chrome browser")
	public void user_launch_chrome_browser() {
	WebDriverManager.chromedriver().setup();
	driver= new ChromeDriver();
	loginpg = new LoginPage(driver);
	}

	@When("User opens URL {string}")
	public void user_opens_url(String url) {
	    driver.get(url);
	}

	@When("User enters Email as {string} and Password as {string}")
	public void user_enters_email_as_and_password_as(String emailadd, String pwd) {
	    loginpg.enterEmail(emailadd);
	    loginpg.enterPassword(pwd);
	}

	@When("Click on Login")
	public void click_on_login() {
	    loginpg.clickonLoginbutton();
	}

	@Then("Page Title should be {string}")
	public void page_title_should_be(String expectedTitle) {
	   String actualTitle = driver.getTitle();
	   
	   if(actualTitle.equals(expectedTitle))
	   {
		   Assert.assertTrue(true);
	   }
	   
	   else
	   {
		   Assert.assertTrue(false);
	   }
	}

	@When("User click on Log out link")
	public void user_click_on_log_out_link() {
	    loginpg.clickonLogoutbutton();
	}

	@Then("close browser")
	public void close_browser() {
		driver.close();
		driver.quit();
	    
	}



}
