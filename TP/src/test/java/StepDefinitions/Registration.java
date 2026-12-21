package StepDefinitions;

import java.util.Map;  
import org.openqa.selenium.WebDriver;

import BusinessReusablefunctions.ApplicationLogins;
import BusinessReusablefunctions.IntimationMethods;
import BusinessReusablefunctions.RegistrationFunctions;
import BusinessReusablefunctions.ReusableInteractions;
import Utils.ExcelReader;
import Utils.TestContextSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Registration {
	public ReusableInteractions methods;
	public RegistrationFunctions register;
	TestContextSetup test;
	Map<String, String> Registrationdata;
	private WebDriver driver;
	public ApplicationLogins login;
	public IntimationMethods intimation;
	Map<String, String> intimationData;
	String RefNumber;
	public Registration(TestContextSetup ctx)
	{
		this.test=ctx;
		this.driver=ctx.driver;
		this.methods =ctx.interaction;
		this.login=ctx.login;
		this.intimation=ctx.intimation;
		this.register = ctx.registration;
	}
	
	@When ("Clicks on Register Claim tab")
	public void Clicks_on_Register_Claim_tab() throws InterruptedException
	{
		Thread.sleep(5000);
		//Allure.step("Click on Register Claim");
		methods.clickOnMenutab("REGISTER CLAIM");
		Thread.sleep(5000);
	}

	@Then ("Fills the Registration details for {string}")
	public void Fills_the_Registration_details(String type) throws InterruptedException 
	{
		Registrationdata = ExcelReader.getDataFromSheet("Registration", test.getTestCaseId());
		if(type.contains("Manual"))
		{
		register.searchPolicy(Registrationdata);
		}
		//register.proceedwithPolicy();
		register.fillRegistrationdetail(Registrationdata, "withPolicy", type);
		
	}
	
	@Then("Submits and recieves the Registration number")
	public void Submits_and_recieves_the_Registrationnumber()
	{
		RefNumber = register.getClaimReferenceNumber();
		test.setClaimReference(RefNumber);
	}
	
	@When ("CRM case is intimated")
	public void CRM_case_is_intimated() throws InterruptedException
	{
		login.loginToApplication(Constants.Constants.CRM01, Constants.Constants.CRM01pwd);
		Thread.sleep(5000);
		methods.clickOnMenutab("CRM");
		intimationData = ExcelReader.getDataFromSheet("Intimation", test.getTestCaseId());
		intimation.fillCRMDetails(intimationData);
		RefNumber=intimation.getCRMIntimationNumber();
		test.setClaimReference(RefNumber);
		System.out.println(RefNumber);
		login.signOut();
	}
	
	@Then("User opens the CRM Intimation task and proceed with registration")
	public void User_opens_the_CRM_Intimation_task_and_proceed_with_registration() throws InterruptedException
	{
		methods.searchTask(RefNumber);
		methods.openTask();
		register.proceedwithRegistration();
	}
	
	@When("Claim is registered for {string}")
	public void Claim_is_registered(String type) throws InterruptedException
	{
		login.loginToApplication(Constants.Constants.LegalExecutive01, Constants.Constants.LE01pwd);
		Thread.sleep(5000);
		methods.searchTask(RefNumber);
		methods.openTask();
		register.proceedwithRegistration();
		Registrationdata = ExcelReader.getDataFromSheet("Registration", test.getTestCaseId());
		if(type.contains("Manual"))
		{
		register.searchPolicy(Registrationdata);
		}
		//register.proceedwithPolicy();
		String result =register.fillRegistrationdetail(Registrationdata, "withPolicy", type);
		//register.getClaimReferenceNumber();
		login.signOut();
		if(result.contains("Duplicate"))
		{
			login.loginToApplication(Constants.Constants.ZH01, Constants.Constants.ZH01pwd);
			register.duplicateClaimApproval(RefNumber);
			login.signOut();
		}
	}
}
