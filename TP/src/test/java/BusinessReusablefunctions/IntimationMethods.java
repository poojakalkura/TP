package BusinessReusablefunctions;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utils.ScreenshotUtil;
import Utils.TestContextSetup;

public class IntimationMethods {
	
	public WebDriver driver;
	public ReusableInteractions methods;
	public TestContextSetup context;
	public IntimationMethods(ReusableInteractions interaction, WebDriver driver, TestContextSetup context)
	{
		this.driver=driver;
		this.methods =interaction;
		this.context=context;
	}
	
	public void fillCRMDetails(Map<String, String> data) throws InterruptedException
	{
		Thread.sleep(5000);
		//Caller details
		methods.enterTextByPlaceholder("--First Name Of The Caller--", data.get("First Name Of The Caller"));
		methods.enterTextByPlaceholder("--Last Name Of The Caller--", data.get("Last Name Of The Caller"));
		methods.enterTextByPlaceholder("--Contact Number Of The Caller--", data.get("Contact Number Of The Caller"));
		methods.singleselectdropdown("Caller Relationship With Insured", data.get("Caller Relationship With Insured"));
		ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"CRM Caller Details");
		
		//Insured details
		methods.enterTextByPlaceholder("--First Name Of Insured--", data.get("First Name Of Insured"));
		methods.enterTextByPlaceholder("--Last Name Of Insured--", data.get("Last Name Of Insured"));
		methods.enterTextByPlaceholder("--Vehicle Number Of Insured--", data.get("Vehicle Number Of Insured"));
		ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"Insured Details");
		
		//Vehicle Details(TP)
		methods.enterTextByPlaceholder("--Vehicle Number Of TP--", data.get("Vehicle Number Of TP"));
		methods.enterTextByPlaceholder("--TP Vehicle - number of Injuries/Death in numbers--", data.get("TP Vehicle - number of Injuries/Death in numbers"));
		Thread.sleep(3000);
		methods.singleselectdropdown("TP Vehicle Type",data.get("TP Vehicle Type"));
		ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"vehicle Details");
		
		//Loss Detail
		methods.enterTextByPlaceholder("--Policy Number--", data.get("Policy Number"));
		methods.selectDateAndTime(data.get("Date of Accident"), data.get("Time Of Accident"),"Date And Time Of Accident");
		methods.enterTextByPlaceholder("--Brief Description of Accident--",data.get("Brief Description of Accident") );
		//Place of accident
		methods.searchAndSelectValue("Pincode",data.get("Pincode"));
		methods.enterTextByPlaceholder("--Address Line 1--", data.get("Address Line 1"));
		ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"Loss Details");
		
		//ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"CRM Details Before Submit");
		
		//Submit and confirmation message
		methods.clickOnButton("Submit");
		methods.waitForElementTobeClickable("//span[text()='Yes']");
		//methods.clickOnButton("Yes");
	}

	public String getCRMIntimationNumber()
	{
		methods.waitForVisibleText("//span//strong[text()='Successfully Submitted']", "Successfully Submitted");
		ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"CRM intimation confirmation screen");
		Constants.Constants.CRMNum= driver.findElement(By.xpath("//p[text()='Claim Reference Number: ']//strong")).getText();
		System.out.println("CRM ref number:" +Constants.Constants.CRMNum);
		return Constants.Constants.CRMNum;
	}
}
