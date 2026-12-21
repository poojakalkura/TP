package BusinessReusablefunctions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Utils.ScreenshotUtil;
import Utils.TestContextSetup;

public class InvestigationFunctions {
	public WebDriver driver;
	public ReusableInteractions methods;
	public TestContextSetup context;

	public InvestigationFunctions(ReusableInteractions interaction, WebDriver driver, TestContextSetup context) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		this.methods=interaction;
		this.context=context;
	}
	
	public void appointPrimaryInvestigator(String refNumber) throws InterruptedException
	{
		methods.searchTask(refNumber);
		methods.openTask();
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//div//strong[text()='Service Provider Appointment']", "Service Provider Appointment");
		methods.clickOnButton("Search and Select Service Provider");
		methods.waitForLoadBarToComplete();
		By xpathsearch = By.xpath("//input[contains(@placeholder ,'Search Investigator Masters')]");
		By searchbutton = By.xpath("//button//span[text()='Search']");
		methods.ScrollAndEnterText(xpathsearch, Constants.Constants.primaryInvestigator);
		methods.ScrollAndclick(searchbutton);
		Thread.sleep(3000);
		By row = By.xpath("//div[@title='Alternative Selection']//following::table//tbody//tr[.//p[normalize-space()='"+ Constants.Constants.primaryInvestigator +"']]//td[1]//input[@type='checkbox']");
		methods.ScrollAndclick(row);
		Thread.sleep(3000);
		By remarks = By.xpath("//div//textarea[@placeholder='-- Remarks --']");
		methods.ScrollAndEnterText(remarks, Constants.Constants.remarks);
		ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"Investigator Selected");
		methods.clickOnButton("select");
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//div//span//strong[text()='Primary Investigator Added Successfully']", "Primary Investigator Added Successfully");
		String investigatorName = driver.findElement(By.xpath("//div//table//tbody//tr//td[3]")).getText().trim();
		Assert.assertEquals(Constants.Constants.primaryInvestigator, investigatorName, "Appointment Successful");
		methods.clickOnButton("Submit");
		methods.waitForLoadBarToComplete();
		methods.waitForConfirmationScreen();
		ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"Investigator Appointment completed successfully");
				
	}

}
