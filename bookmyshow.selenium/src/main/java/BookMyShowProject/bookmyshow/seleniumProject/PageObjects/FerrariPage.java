package BookMyShowProject.bookmyshow.seleniumProject.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import BookMyShowProject.bookmyshow.seleniumProject.AbstractComponents.AbstractComponents;

public class FerrariPage extends  AbstractComponents{
	
	WebDriver driver ;
	
	 public FerrariPage(WebDriver driver)
	 { 
		 super(driver);
		 this.driver =driver;
		 PageFactory.initElements(driver, this);
		 
	 }
	
	
  @FindBy(css =".title")
   WebElement carName;

    public void verifyCarName(String expectedCarName)
   {
        String actualName= carName.getText();
        Assert.assertEquals(actualName, expectedCarName, "Car name did not match!");
    }
    
    
}