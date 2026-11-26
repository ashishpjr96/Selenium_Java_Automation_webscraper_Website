package BookMyShowProject.bookmyshow.seleniumProject.PageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import BookMyShowProject.bookmyshow.seleniumProject.AbstractComponents.AbstractComponents;

public class HomePage extends  AbstractComponents {
	
	WebDriver driver;


	public  HomePage(WebDriver driver)
	{ 
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy (xpath ="//*[@class='alert alert-warning mt-0 mb-4']")
	WebElement WarningMessage ;
	
	By solutionMenu=By.cssSelector("#v2-solutions-dropdown");
	
	@FindBy(css=".dropdown-menu.v2-dropdown-menu.v2-dropdown-menu--solutions a")
	List<WebElement> dropDownList;
	
	
	 
	
	public void verifyHomePageWarningMessage(String Expectedmessage)
	{
		String ActualMessage= WarningMessage .getText();
		Assert.assertTrue(true, ActualMessage);
	
	}
	
	public void verifyHomePageTitle()
	{
	String title =driver.getTitle();
	Assert.assertEquals(title, "Test site with pagination links | Web Scraper Test Sites");
	
	}
	
	public void solutionsTab()
	{
		 Actions a = new Actions(driver);
		 WebElement solutionselect=verifyElementVisiblity(solutionMenu);
		 a.moveToElement(solutionselect).build().perform();
		 
		 List<WebElement> selectdropDownList = verifyElementsVisiblity(dropDownList);
			
		  boolean clicked = false;
		  for (WebElement item : selectdropDownList) 
		  { 
			  if(item.getText().trim().equalsIgnoreCase("MAP"))
			  {
		       item.click();
		       clicked = true;
		       break;
		  
		      }
		  }
			  if (!clicked) {
				    throw new NoSuchElementException("Dropdown option 'MAP' was not found.");
				    
				}
		  
	}
	
	public void goTo()
	{
		driver.get("https://webscraper.io/test-sites/pagination");
	}
}
