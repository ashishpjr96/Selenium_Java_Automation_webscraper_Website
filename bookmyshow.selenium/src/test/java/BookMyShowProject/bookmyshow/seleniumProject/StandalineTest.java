package BookMyShowProject.bookmyshow.seleniumProject;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import BookMyShowProject.bookmyshow.seleniumProject.PageObjects.FerrariPage;
import BookMyShowProject.bookmyshow.seleniumProject.PageObjects.HomePage;

public class StandalineTest {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String actual = "Test site with pagination links | Web Scraper Test Sites";
		String carName = "Ferrari 250 GT 1959";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5, 0));
		driver.get("https://webscraper.io/test-sites/pagination");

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
