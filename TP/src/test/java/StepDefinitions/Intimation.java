package StepDefinitions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import BusinessReusablefunctions.ApplicationLogins;
import BusinessReusablefunctions.IntimationMethods;
import BusinessReusablefunctions.LegistifyAPIHelper;
import BusinessReusablefunctions.ReusableInteractions;
import Utils.ApiExecutor;
import Utils.ExcelReader;
import Utils.TestContextSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;

public class Intimation {
	
	public WebDriver driver;
	public ReusableInteractions methods;
	public ApplicationLogins login;
	public IntimationMethods intimation;
	Map<String, String> intimationData;
    TestContextSetup testContextSetup;
	
	public Intimation(TestContextSetup ctx)
	{
		this.driver=ctx.driver;
		this.methods =ctx.interaction;
		this.login=ctx.login;
		this.intimation=ctx.intimation;
		this.testContextSetup=ctx;
		
	}
	@Given("User logs into the application with username {string} and password {string}")
	public void crm_user_logs_into_the_application_with_username_and_password(String username, String pwd) throws InterruptedException {
	    
		login.loginToApplication(username, pwd);
	   
	}
	@When("Clicks on CRM tab")
	public void clicks_on_crm_tab() throws InterruptedException {
		Thread.sleep(5000);
		methods.clickOnMenutab("CRM");
	    
	}
	@When("Enters the intimation details")
	public void enters_the_intimation_details() throws InterruptedException {
		intimationData = ExcelReader.getDataFromSheet("Intimation", testContextSetup.getTestCaseId());
		intimation.fillCRMDetails(intimationData);
		
	}
	@Then("Submits and recieves the intimation number")
	public void submits_and_recieves_the_intimation_number() {
		intimation.getCRMIntimationNumber();
	}
	

	@Given("Legisitify Api is initialized")
	    public void appian_api_is_initialized() {
	        testContextSetup.apiBase.initializeApi();
	    }
	
	@When("Legistify cases are created in Appian via API")
	public void Legistify_cases_are_created_in_Appian_via_API()
	{

		Map<String, Object> requestData = new HashMap<>();
		//requestData.put("id", LegistifyAPIHelper.generateUniqueId());
        requestData.put("respondent", "Respondent_7");
        requestData.put("complainant", "complainant");
        requestData.put("date of Filing", "02 Sept, 2025");
        requestData.put("scrape_court", "Court Type 03");
        requestData.put("court_name", "Court_name1_test1");
        requestData.put("type_name", "MACT 3");
        requestData.put("cino", "cino_00118867569");
        Map<String, Object> courtData = new HashMap<>();
        courtData.put("state", "Jharkhand");
        requestData.put("court_data", courtData);
        requestData.put("stage", "Stage 3");
        requestData.put("case_status", "Case status 3");
        requestData.put("case_no", "EA/10/2026");
        requestData.put("city", "City_3");
        requestData.put("date_of_registration", "01 Sept 2025");
		testContextSetup.apiResponse =
		        ApiExecutor.executeApi(testContextSetup.apiBase.request,"POST","/feedNewCasesFromLegistify",LegistifyAPIHelper.prepareCreateClaimPayload(requestData));
		


		// Step 2: Read response as plain string
		    String responseBody =
		            testContextSetup.apiResponse.getBody().asString();

		    // Step 3: Print response for debugging
		    System.out.println("API Response: " + responseBody);

		    // Step 4: Validate response message
		    assertTrue(responseBody.contains("case(s) inserted successfully"));
		    assertEquals(200, testContextSetup.apiResponse.getStatusCode());


	}
	
	@Then("LO user logs into the application")
	public void LO_user_logs_into_the_application() throws InterruptedException
	{
		login.loginToApplication("LO_01", "Motor@123");
		methods.waitForVisibleText("//strong[text()='Welcome... ']", "Welcome...");
	}

	@Then("Navigates to Ecourt tab")
	public void Navigates_to_Ecourt_tab()
	{
		methods.clickOnMenutab("E-Court Vendor");
		methods.waitForVisibleText("//strong[text()='New Cases']", "New Cases");
	}
	
	@Then("Opens the case and approve it")
	public void Opens_the_case_and_approve_it() throws InterruptedException
	{
		driver.findElement(By.xpath("//div//span[text()='Case No']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div//input[@type='text']")).sendKeys("EA/10/2026");
		driver.findElement(By.xpath("//div//span[@class='MultipleDropdownWidget---list_item_text']")).click();
		driver.findElement(By.xpath("//tbody//tr//td//div//p//a[text()='EA/10/2026']")).click();
		
		
	}

}
