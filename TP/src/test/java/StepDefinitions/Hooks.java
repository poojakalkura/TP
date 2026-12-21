package StepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import Utils.AllureUtil;
import Utils.ScreenshotUtil;
import Utils.TestContextSetup;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.RestAssured;

public class Hooks {
	WebDriver driver;
	TestContextSetup context;
	
	public  Hooks(TestContextSetup context)
	{
		this.context=context;
		this.driver = context.getDriver();
	}
	
//	@AfterStep
	//@Attachment(value = "Page screenshot", type = "image/png")
//	public void takeScreenshot(Scenario scenario) throws IOException {
//	File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//	   byte[] filecontent = FileUtils.readFileToByteArray(screenshot) ;
//			 scenario.attach(filecontent, "image/png", "image"); 
//		byte[] screenshot = ScreenshotUtil.capture(driver);
//
//        // Existing Extent Screenshot
//        scenario.attach(
//                screenshot,
//                "image/png",
//                "Step Screenshot"
//        );
//			 
//			 AllureUtil.attachScreenshot(screenshot);
//	}
	
	@After
	public void tearDown(Scenario scenario)
	{
		if(scenario.isFailed()){

            byte[] screenshot = ScreenshotUtil.capture(driver);

            scenario.attach(
                    screenshot,
                    "image/png",
                    "Failure Screenshot"
            );

            AllureUtil.attachScreenshot(screenshot);

        }
		driver.quit();
	}
	
	@Before
	public void setup()
	{
		RestAssured.useRelaxedHTTPSValidation();
	}
	
	@Before
	public void beforeScenario(Scenario scenario) {
		context.setScenario(scenario);

	    String tcId = scenario.getSourceTagNames()
	                          .stream()
	                          .filter(tag -> tag.startsWith("@TC_"))
	                          .findFirst()
	                          .orElse("")
	                          .replace("@", "");

	    context.setTestCaseId(tcId);
	    System.out.println("Hooks file testcase id "+tcId);
	}

}
