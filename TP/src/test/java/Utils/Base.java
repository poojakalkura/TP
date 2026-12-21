package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {

	public WebDriver driver;
	public WebDriver WebDriverManager() throws IOException
	{
		/*
		 * Properties prop = new Properties(); FileInputStream fis = new
		 * FileInputStream(System.getProperty("user.dir")+
		 * "//src//test//resources//global.properties"); prop.load(fis);
		 */
		String browser = ConfigReader.getProperty("browser");
		String url =ConfigReader.getProperty("tpurl");
		if(driver==null)
		{	
			if(browser.equalsIgnoreCase("chrome"))
				driver = new ChromeDriver();
				
			driver.get(url);
			driver.manage().window().maximize();
		}
		
		return driver;
	}
}
