package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import BusinessReusablefunctions.Advocate;
import BusinessReusablefunctions.InvestigationFunctions;
import BusinessReusablefunctions.ReusableInteractions;
import Utils.TestContextSetup;
import io.cucumber.java.en.Then;

public class AdvocateAppointment {
	
	public ReusableInteractions methods;
	public WebDriver driver;
	public TestContextSetup test;
	public Advocate advocate;
	public static String refNumber;
	
	public AdvocateAppointment(TestContextSetup ctx)
	{
		this.test=ctx;
		this.methods = ctx.interaction;
		this.driver = ctx.driver;
		this.advocate=ctx.advocate;
	}
	
	@Then("Complete the Advocate appointment task")
	public void Complete_the_Advocate_appointment_task() throws InterruptedException
	{
		refNumber = test.getClaimReference();
		advocate.advocateAppointment(refNumber);
		Actions a = new Actions(driver);
		
		 
				 
	}

}
