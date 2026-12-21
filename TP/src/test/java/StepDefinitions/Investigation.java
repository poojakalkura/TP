package StepDefinitions;

import org.openqa.selenium.WebDriver;

import BusinessReusablefunctions.InvestigationFunctions;
import BusinessReusablefunctions.ReusableInteractions;
import Utils.TestContextSetup;
import io.cucumber.java.en.Then;

public class Investigation {
	
	public ReusableInteractions methods;
	public WebDriver driver;
	public TestContextSetup test;
	public InvestigationFunctions investigation;
	public static String refNumber;
	
	public Investigation(TestContextSetup ctx)
	{
		this.test=ctx;
		this.methods = ctx.interaction;
		this.driver = ctx.driver;
		this.investigation=ctx.investigation;
	}

	@Then("Complete the Primary Investigator Appointment task")
	public void Complete_the_Primary_Investigator_Appointment_task() throws InterruptedException
	{
		refNumber = test.getClaimReference();
		investigation.appointPrimaryInvestigator(refNumber);
	}
}
