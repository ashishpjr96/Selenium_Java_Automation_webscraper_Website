package BookMyShowProject.bookmyshow.seleniumProject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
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
	
	@Test (dataProvider ="getData",groups="LearnPage")
	public void LearnPAgeTest(HashMap<String,String> input) {
	
		
		LearnPage learn=new LearnPage(driver);
		learn.selectForum();
		learn.signUp(input.get("email"), input.get("userName"), input.get("Name"), input.get("Password"));
			
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		
		/*
		 * HashMap<String,String> map =new HashMap<>(); map.put("email",
		 * "test@gmail.com"); map.put("userName", "Dhoni7"); map.put("Name", "IronMan");
		 * map.put("Password", "7777777777");
		 * 
		 * 
		 * HashMap<String,String> map1 =new HashMap<>(); map.put("email",
		 * "test1@gmail.com"); map.put("userName", "Dr.Doom"); map.put("Name",
		 * "spiddy"); map.put("Password", "00000000000");
		 */
		
		List<HashMap<String, String>> data=getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\BookMyShowProject\\bookmyshow\\seleniumProject\\Data\\TestData.json");
	
		return new Object [] [] {{data.get(0)},{data.get(1)}} ;
			
	}
}
