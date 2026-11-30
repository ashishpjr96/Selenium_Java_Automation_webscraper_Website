package BookMyShowProject.bookmyshow.seleniumProject;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BookMyShowProject.bookmyshow.seleniumProject.PageObjects.FerrariPage;
import BookMyShowProject.bookmyshow.seleniumProject.PageObjects.HomePage;
import BookMyShowProject.bookmyshow.seleniumProject.PageObjects.LearnPage;
import BookMyShowProject.bookmyshow.seleniumProject.TestComponent.BaseTest;

public class SmokeTest extends BaseTest{

	
	@Test
	public void HomePageTest()
	{
		String actual = "Test site with pagination links | Web Scraper Test Sites";
		
		HomePage homePage = new HomePage(driver);
		homePage.verifyHomePageTitle();

		homePage.verifyHomePageWarningMessage(actual);

		homePage.solutionsTab();

		driver.navigate().back();
	}
	@Test 
	public void FerrariPageTest() {
		String carName = "Ferrari 250 GT 1959";
		FerrariPage ferrari = new FerrariPage(driver);
		driver.findElement(By.linkText("Ferrari")).click();

		driver.findElement(By.xpath("//a[normalize-space()='Ferrari 250 GT 1959']")).click(); // -->note
																								// //a[normalize-space()='Movies']
		ferrari.verifyCarName(carName);
		driver.navigate().back();
	}
	
	@Test
	public void LearnPAgeTest() {
		String email="test@gmail.com";
		String userName="Dhoni7";
		String Name ="IronMan;";
		String Password="DrDhooom@18122026";
		
		LearnPage learn=new LearnPage(driver);
		learn.selectForum();
		learn.signUp(email, userName, Name, Password);
		

		
	}
}
