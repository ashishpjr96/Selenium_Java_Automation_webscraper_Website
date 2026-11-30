package BookMyShowProject.bookmyshow.seleniumProject.TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import BookMyShowProject.bookmyshow.seleniumProject.PageObjects.HomePage;

public class BaseTest {
	
	
	public WebDriver driver;
	
	
	public WebDriver initializeBrowser() throws IOException {
	
		FileInputStream fis =new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\BookMyShowProject\\bookmyshow\\seleniumProject\\Resource\\Global.properties");
		Properties prop =new Properties();
		prop.load(fis);
		String browserName=prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			//
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5, 0));
		return driver;
		
	}
	
	@BeforeMethod(alwaysRun=true)
	public HomePage launchApplication() throws IOException
	{
		driver=initializeBrowser();
         HomePage homePage = new HomePage(driver);
         homePage.goTo();
		return homePage;
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		driver.close();
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String Filepath) throws IOException
	{
		String jsonContent=	FileUtils.readFileToString(new File(Filepath));
		
		ObjectMapper mapper =new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference <List<HashMap <String,String>>>(){
		
		});
		return data;
	}
	
	}



