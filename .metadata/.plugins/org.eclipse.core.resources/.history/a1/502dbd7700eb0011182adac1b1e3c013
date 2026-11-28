package BookMyShowProject.bookmyshow.seleniumProject;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BookMyShowProject.bookmyshow.seleniumProject.PageObjects.FerrariPage;
import BookMyShowProject.bookmyshow.seleniumProject.PageObjects.HomePage;
import BookMyShowProject.bookmyshow.seleniumProject.TestComponent.BaseTest;

public class SmokeTest extends BaseTest{

	
	@Test
	public void sampleTest()
	{
		String actual = "Test site with pagination links | Web Scraper Test Sites";
		String carName = "Ferrari 250 GT 1959";
		
		HomePage homePage = new HomePage(driver);
		homePage.verifyHomePageTitle();

		homePage.verifyHomePageWarningMessage(actual);

		homePage.solutionsTab();

		driver.navigate().back();

		FerrariPage ferrari = new FerrariPage(driver);
		driver.findElement(By.linkText("Ferrari")).click();

		driver.findElement(By.xpath("//a[normalize-space()='Ferrari 250 GT 1959']")).click(); // -->note
																								// //a[normalize-space()='Movies']
		ferrari.verifyCarName(carName);

		driver.navigate().back();
	}
}
