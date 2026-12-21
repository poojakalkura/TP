package BusinessReusablefunctions;

import org.openqa.selenium.WebDriver;

import Utils.TestContextSetup;

public class Advocate {
	public WebDriver driver;
	public ReusableInteractions methods;
	public TestContextSetup context;
	
	public Advocate(ReusableInteractions interaction, WebDriver driver, TestContextSetup context) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		this.methods=interaction;
		this.context=context;
	}

	public void advocateAppointment(String refNumber) throws InterruptedException
	{
		methods.searchTask(refNumber);
		methods.openTask();
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//div//strong[text()='Service Provider Appointment']", "Service Provider Appointment");
		methods.clickOnButton("Search and Select Service Provider");
		methods.waitForLoadBarToComplete();
	}

}
