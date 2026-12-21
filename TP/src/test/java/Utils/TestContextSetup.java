package Utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import BusinessReusablefunctions.Advocate;
import BusinessReusablefunctions.ApplicationLogins;
import BusinessReusablefunctions.IntimationMethods;
import BusinessReusablefunctions.InvestigationFunctions;
import BusinessReusablefunctions.RegistrationFunctions;
import BusinessReusablefunctions.ReusableInteractions;
import StepDefinitions.Hooks;
import io.cucumber.java.Scenario;
import io.restassured.response.Response;

public class TestContextSetup {
	
	public Base test;
	public  WebDriver driver;
	private Scenario scenario;

	public ReusableInteractions interaction;
	public ApplicationLogins login;
	public IntimationMethods intimation;
	public ApiBase apiBase;
    public Response apiResponse;
	public String createdClaimId;
	public RegistrationFunctions registration;
	private String testcaseID;
	public InvestigationFunctions investigation;
	String RefNumber;
	public Advocate advocate;

	public TestContextSetup() throws IOException
	{
		test= new Base();
		driver=test.WebDriverManager();
		interaction = new ReusableInteractions(driver);
		login= new ApplicationLogins(interaction,driver);
		intimation = new IntimationMethods(interaction,driver,this);	
		apiBase = new ApiBase();
		registration = new RegistrationFunctions(interaction,driver,this);
		investigation = new InvestigationFunctions(interaction,driver,this);
		advocate= new Advocate(interaction,driver,this);
		
	}
	public WebDriver getDriver()
	{
		return driver;
	}
	public void setTestCaseId(String tcId) {
		// TODO Auto-generated method stub
		testcaseID = tcId;
		System.out.println(testcaseID);
	}
	public String getTestCaseId() {
		// TODO Auto-generated method stub
		return testcaseID;
	}
	
	public String getClaimReference() {
        return RefNumber;
    }

    public void setClaimReference(String claimReference) {
        this.RefNumber = claimReference;
    }
    
    public void setScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    public Scenario getScenario() {
        return scenario;
    }

}
