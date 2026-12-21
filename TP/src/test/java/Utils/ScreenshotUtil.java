package Utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Scenario;


public class ScreenshotUtil {
	private ScreenshotUtil(){}

    public static byte[] capture(WebDriver driver){

       return ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
    }
    
    // Wait for valid data and then capture screenshot
	public static byte[] captureWhenDataAvailable(WebDriver driver, By locator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

		wait.until(driver1 -> {

			WebElement element = driver1.findElement(locator);

			return element.isDisplayed() && !element.getText().trim().isEmpty();
		});

		return capture(driver);
	}
	
	public static void captureAndAttach(WebDriver driver,Scenario scenario,String screenshotName) {

        byte[] screenshot = capture(driver);

        scenario.attach(
                screenshot,
                "image/png",
                screenshotName
        );

        AllureUtil.attachScreenshot(screenshot);
    }
	
	

}
