package BookMyShowProject.bookmyshow.seleniumProject.PageObjects;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import BookMyShowProject.bookmyshow.seleniumProject.AbstractComponents.AbstractComponents;

public class LearnPage extends AbstractComponents{

	WebDriver driver;
	
	public LearnPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
@FindBy(xpath="(//li[@class='nav-item dropdown'])[2]")
WebElement learnDropDown;

@FindBy(xpath = "//a[normalize-space()='Forum']")
WebElement forumSelection;

@FindBy(xpath="//span[normalize-space()='Sign Up']")
WebElement signupButton;

@FindBy(css=".login-title")
WebElement signupPageTitle;

@FindBy(id="new-account-email")
WebElement emailFieldbox;

@FindBy(name="username")
WebElement userNaam;

@FindBy(xpath="//input[@id='new-account-name']")
WebElement naam;

@FindBy(id="new-account-password")
WebElement password;

public void selectForum()
{
	
	Actions a = new Actions(driver);
	WebElement learnSelection=verifyWebElementVisiblity(learnDropDown);
	 a.moveToElement(learnSelection).build().perform();
	 forumSelection.click();
	// Switch driver focus to the newly opened Forum tab
	    Set<String> allWindows = driver.getWindowHandles();
	    
	    Iterator <String> it =allWindows.iterator();
	    String parentWindow=it.next();
	    String childWindow=it.next();
	    
	    driver.switchTo().window(childWindow);
	    


	}


public void signUp(String email,String userName,String Name,String Password)
{
	WebElement signupBuutton=verifyWebElementVisiblity(signupButton);
	signupBuutton.click();
	
	String actualTitle = verifyWebElementVisiblity(signupPageTitle).getText().trim();
    Assert.assertEquals(actualTitle, "Welcome!");
	emailFieldbox.sendKeys(email);
	userNaam.sendKeys(userName);
	naam.sendKeys(Name);
	password.sendKeys(Password);
	
}





	
}
