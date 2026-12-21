package BusinessReusablefunctions;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ExcelReader;
import Utils.ScreenshotUtil;
import Utils.TestContextSetup;

public class RegistrationFunctions {
	
	TestContextSetup test;
	WebDriver driver;
	//ApplicationLogins  login;
	public ReusableInteractions methods;
	public TestContextSetup context;
	public RegistrationFunctions(ReusableInteractions interaction, WebDriver driver, TestContextSetup context) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		this.methods = interaction;
		this.context=context;
	}
	
	//search policy and click on policy number
	public void searchPolicy(Map<String, String> registrationdata) throws InterruptedException
	{
		System.out.println(registrationdata);
		Thread.sleep(5000);
		methods.enterTextByPlaceholder(" -- Policy Number --", registrationdata.get("Policy Number"));
		methods.selectDateAndTime(registrationdata.get("Date Of Loss"), registrationdata.get("Time Of Loss"), "Date Of Accident");
		methods.clickOnButton("Search");
		methods.waitForinvisibilityofElement("//span//strong[text()='No Data']");	
		methods.safeClick(By.xpath("//tbody//tr//td//a"));
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//span//strong[text()='  Policy Information']", "  Policy Information");
		proceedwithPolicy();
	}
	
	public void selectPolicy()
	{
		driver.findElement(By.xpath("//tbody//tr//td//p//a")).click();
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//span//strong[text()='  Policy Information']", "  Policy Information");
	}
	public void proceedwithRegistration() throws InterruptedException
	{
		methods.clickOnButton("Proceed With Registration");
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//div//h4[contains(text(),'Are you sure')]", "Are you sure you want to Proceed with the details?");
		methods.clickOnButton("Yes");
		methods.waitForLoadBarToComplete();
	}
	public void proceedwithPolicy() throws InterruptedException
	{
		methods.clickOnButton("Register With Policy");
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//div//h4[contains(text(),'Are you sure')]", "Are you sure you want to register with policy?");
		methods.clickOnButton("Yes");
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//span//strong[contains(text(),'Claim Registration')]", "Claim Registration");
	}
	
	public void proceedwithoutPolicy() throws InterruptedException
	{
		methods.clickOnButton("Register Without Policy");
	}
	
	public void fillPolicyDetails(Map<String, String> registrationdata, String flag) throws InterruptedException
	{
		methods.waitForVisibleText("//span//strong[contains(text(),'Policy Information')]", "Policy Information");
		methods.enterTextByPlaceholder("--Insured First Name--", registrationdata.get("Insured First Name"));
		methods.enterTextByPlaceholder("--Insured Middle Name--", registrationdata.get("Insured Middle Name"));
		methods.enterTextByPlaceholder("--Insured Last Name--", registrationdata.get("Insured Last Name"));
		if(flag.equalsIgnoreCase("withPolicy"))
		{
			methods.clickOnButton("Save & Next");
		}
		else
		{
			
			methods.clickOnButton("Save & Next");
		}
		methods.waitForVisibleText("//span//strong[contains(text(),'Loss Details')]", "Loss Details");
	}
	
	public void fillLossDetails(Map<String, String> registrationdata, String type) throws InterruptedException
	{
		if(type.contains("Manual"))
		{
			methods.singleselectdropdown("Mode Of Inward", registrationdata.get("Mode Of Inward"));
		}
		methods.singleselectdropdown("Nature Of Loss", registrationdata.get("Nature Of Loss"));
		methods.singleselectdropdown("Cause Of Loss",registrationdata.get("Cause Of Loss"));
		methods.enterTextByPlaceholder("--Loss Location Address--", registrationdata.get("Loss Location Address"));
		methods.searchAndSelectValue("Pin",registrationdata.get("Pin"));
		methods.singleselectdropdown("Serving Off Code - Hub", registrationdata.get("Serving Off Code - Hub"));
		methods.singleselectdropdown("Serving Off Code - Location", registrationdata.get("Serving Off Code - Location"));
		//methods.singleselectdropdown("--Claim Category--",registrationdata.get("Claim Category"));
		methods.singleselectdropdown("Usage of the vehicle",registrationdata.get("Usage of the vehicle"));
		methods.enterTextByPlaceholder("--Claimed Amount--",registrationdata.get("Claimed Amount"));
		methods.enterTextByPlaceholder("--Brief description of Accident--", registrationdata.get("Brief description of Accident"));
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Case Details')]", "Case Details");
	}
	
	public void fillCaseDetails(Map<String, String> registrationdata, String type) throws InterruptedException
	{
		//Court Details
		methods.singleselectdropdown("Court Type", registrationdata.get("Court Type"));
		methods.searchAndSelectValue("Court Name", registrationdata.get("Court Name"));
		methods.enterTextByPlaceholder("--Case Title--", registrationdata.get("Case Title"));
		methods.enterTextByPlaceholder("--Case No--", generateUniqueNumber());
		methods.singleselectdropdown("Case Year",registrationdata.get("Case Year") );
		methods.singleselectdropdown("Parent Court Type",registrationdata.get("Parent Court Type"));
		methods.enterTextByPlaceholder("--CNR Number--", registrationdata.get("CNR Number Applicable?"));
		methods.addGridDetails("Respondents", "Respondents", registrationdata.get("Respondents count"));
		
		//Petition Details
		methods.singleselectdropdown("Petition Filed U/S",registrationdata.get("Petition Filed U/S"));
		methods.selectDate(registrationdata.get("Date of Petition"), "Date of Petition");
		methods.selectDate(registrationdata.get("Petition Filed Date"), "Petition Filed Date");
		methods.enterTextByPlaceholder("--Petitioner First Name--", registrationdata.get("Petitioner First Name"));
		methods.enterTextByPlaceholder("--Petitioner Last Name--", registrationdata.get("Petitioner Last Name"));
		methods.searchAndSelectValue("Petitioner Advocate Name", registrationdata.get("Petitioner Advocate Name"));
		methods.uploadDocument("Petition Document Details", "petitioncopy", "Petition Copy");
		
		//SummonDeatils
		if(type.contains("Manual"))
		{
			methods.singleselectdropdown("Summon Type",registrationdata.get("Summon Type"));
		}		
		methods.selectDate(registrationdata.get("Summon Date"), "Summon Date");
		methods.selectDate(registrationdata.get("Summon Received On"), "Summon Received On");
		methods.uploadDocument("Summon Document Details", "summoncopy", "Summon Copy");
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Claimant Details')]", "Claimant Details");
		
		
	}
	
	private String generateUniqueNumber() {
		// TODO Auto-generated method stub
		Random random = new Random();
        int number = 100000 + random.nextInt(900000);
        return String.valueOf(number);
	}

	public void fillClaimantDetails(Map<String, String> registrationdata, String type) throws InterruptedException
	{
		String claimtype = driver.findElement(By.xpath("//div[@class ='SectionLayout2---collapse_icon_wrapper']//following::span[contains(text(), 'Details')]")).getText();
		
		switch(claimtype)
		{
			case "Injured Details" :
				//Injured Details
				methods.enterTextByPlaceholder("--First Name Of Injured--", registrationdata.get("First Name Of Injured"));
				methods.enterTextByPlaceholder("--Last Name Of Injured--", registrationdata.get("Last Name Of Injured"));
				methods.enterTextByPlaceholder("--Age--", registrationdata.get("Age"));
				methods.singleselectdropdown("Gender",registrationdata.get("Gender"));
				methods.singleselectdropdown("Nature Of Injury",registrationdata.get("Nature Of Injury"));
				methods.singleselectdropdown("Details Of Injury (NOI)",registrationdata.get("Details Of Injury (NOI)"));
				methods.singleselectdropdown("Type Of Disability",registrationdata.get("Type Of Disability"));
				methods.singleselectdropdown("Type Of Loss of Limbs",registrationdata.get("Type Of Loss of Limbs"));
				methods.singleselectdropdown("Occupation",registrationdata.get("Occupation"));
				break;
			
			case "TPPD Details" :
				//TPPD details
				methods.singleselectdropdown("TPPD Detail",registrationdata.get("TPPD Detail"));
				methods.enterTextByPlaceholder("--TPPD Value--", registrationdata.get("TPPD Value"));
				methods.enterTextByPlaceholder("--TPPD Remarks--", registrationdata.get("TPPD remarks"));
				break;
			
			case "Deceased Details" :
				//Deceased Details
				methods.enterTextByPlaceholder("--First Name Of Deceased--", registrationdata.get("First Name Of Deceased"));
				methods.enterTextByPlaceholder("--Last Name Of Deceased--", registrationdata.get("Last Name Of Deceased"));
				methods.enterTextByPlaceholder("--Age--", registrationdata.get("Age"));
				methods.singleselectdropdown("Gender",registrationdata.get("Gender"));
				methods.singleselectdropdown("Reason For Death",registrationdata.get("Reason For Death"));
				methods.selectDate(registrationdata.get("Date Of Postmortem"), "Date Of Postmortem");
				break;
					
		}
		
		//Claimant Details
		methods.addGridDetails("Claimant", "Claimant Details", registrationdata.get("Number Of Dependants"));
		
		//FIR Details
		if(type.contains("Manual"))
		{
			methods.singleselectdropdown("Type Of Police Report",registrationdata.get("Type Of Police Report"));
		}	
		methods.enterTextByPlaceholder("--FIR NO--", registrationdata.get("FIR Number"));
		methods.selectDateAndTime(registrationdata.get("Date of FIR"), registrationdata.get("Time of FIR"), "Date Of FIR");
		methods.enterTextByPlaceholder("--First Name of the Accused Driver--", registrationdata.get("First Name of the accused driver as per FIR"));
		methods.enterTextByPlaceholder("--Last Name of the Accused Driver--", registrationdata.get("Last Name of the accused driver as per FIR"));
		methods.searchAndSelectValue("Police Station Pincode", registrationdata.get("Police Station Pincode"));
		methods.searchAndSelectValue("Police Station Name", registrationdata.get("Police Station Name"));
		methods.singleselectdropdown("FIR Against",registrationdata.get("FIR Against"));
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Third Party Details')]", "Third Party Details");
		
		
		
	}

	public void fillThirdPartyDetails(Map<String, String> registrationdata) throws InterruptedException
	{
		methods.singleselectdropdown("Affected Party",registrationdata.get("Affected Party"));
		if(registrationdata.get("Vehicle Details Available").contains("Yes"))
		{
			methods.addGridDetails("Third party Vehicle Details", "Third Party Vehicle Details", registrationdata.get("Vehicle Details Count"));
		}
		if (registrationdata.get("Third Party Policy Details Available").contains("Yes"))
		{
			methods.addGridDetails("Third Party policy Details ", "Third Party Policy Details ", registrationdata.get("Third Party Policy Details Count"));
		}
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'IV Driver Details')]", "IV Driver Details");
		
		
	}
	
	public void fillIVDriverDetails(Map<String, String> registrationdata) throws InterruptedException
	{
		if (registrationdata.get("Driver Details Available").contains("Yes"))
		{
			
		}
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Hospitalization Details')]", "Hospitalization Details");
	}
	
	public void fillHospitalDetails(Map<String, String> registrationdata) throws InterruptedException
	{
		if (registrationdata.get("Hospitalization Details Available").contains("Yes"))
		{
			methods.addGridDetails("Hospitalization Details", "Hospitalization Details", registrationdata.get("Hospital Count"));
		}
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Previous Claims')]", "Previous Claims");
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Connected Claims')]", "Connected Claims");
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Vital/Critical Information')]", "Vital/Critical Information");
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Claim Owner Details')]", "Claim Owner Details");
		
	}
	
	public void fillClaimOwnerDetails(Map<String, String> registrationdata) throws InterruptedException
	{
		methods.singleselectdropdown("Legal Officer",registrationdata.get("Legal Officer"));
		methods.singleselectdropdown("Zonal Head",registrationdata.get("Zonal Head"));
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Document Details')]", "Document Details");
		
		methods.clickOnButton("Save & Next");
		methods.waitForVisibleText("//span//strong[contains(text(),'Review Screen')]", "Review Screen");
	}
	
	public String ReviewScreen(Map<String, String> registrationdata) throws InterruptedException
	{
		methods.EnterTextInField("Remarks", registrationdata.get("Remarks"));
		methods.clickOnButton("Submit");
		methods.waitForPresenceOfElement("//div[@role='dialog']//div");
		String str = driver.findElement(By.xpath("//div[@role='dialog']//div//h4")).getText();
		String flag= "";
		if(str.contains("duplicate"))
		{
			methods.clickOnButton("Request ZH Approval");
			methods.waitForLoadBarToComplete();
			flag= "Duplicate";
			return flag;
		}
		else
		{
			flag ="Success";
			methods.clickOnButton("Yes");
			methods.waitForLoadBarToComplete();
			getClaimReferenceNumber();
			return flag;
		}
			
		
	}
	
	public void duplicateClaimApproval(String refNumber) throws InterruptedException {
		//login.loginToApplication(Constants.Constants.ZH01, Constants.Constants.ZH01pwd);
		methods.searchTask(refNumber);
		methods.waitForLoadBarToComplete();
		methods.openTask();
		methods.waitForLoadBarToComplete();
		methods.waitForVisibleText("//div//span//strong[contains(text(),'Review Duplicate Claim')]", "Review Duplicate Claim");
		methods.clickOnButton("Submit");
		methods.waitForPresenceOfElement("//div[@role='dialog']//div");
		methods.clickOnButton("Yes");
		Thread.sleep(5000);
		methods.waitForLoadBarToComplete();
		getClaimReferenceNumber();
		//login.signOut();
	}
	
	public String getClaimReferenceNumber()
	{
		String BancsReferencenumber, ClaimReferenceNumber;
		Wait<WebDriver> wait = new FluentWait<>(driver)
		        .withTimeout(Duration.ofMinutes(3))
		        .pollingEvery(Duration.ofSeconds(5))
		        .ignoring(NoSuchElementException.class)
		        .ignoring(StaleElementReferenceException.class);
		By xpath1 = By.xpath("//div//p//strong[text()='ONE MOMENT PLEASE']");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(xpath1));
		By claimReferenceNumber = By.xpath("//span[text()='Claim Reference Number']//following::span[@class ='SizedText---medium SizedText---predefined']//strong");
		WebElement claimRefElement = wait.until(ExpectedConditions.visibilityOfElementLocated(claimReferenceNumber));
		By xpath2 = By.xpath("//span//strong[contains(text(),'Register Claim Process')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(xpath2));
		//methods.waitForinvisibilityofElement("//div//p//strong[text()='ONE MOMENT PLEASE']");
		//methods.waitForVisibleText("//span//strong[contains(text(),'Register Claim Process')]", "Register Claim Process");
		BancsReferencenumber=driver.findElement(By.xpath("//span[text()='BANCS Reference Number']//following::span[@class ='SizedText---medium SizedText---predefined']//strong")).getText().split(":")[1].trim();
		ClaimReferenceNumber= claimRefElement.getText().split(":")[1].trim();
		ScreenshotUtil.captureAndAttach(driver,context.getScenario(),"Case got successfully registered");
		System.out.println(BancsReferencenumber);
		System.out.println(ClaimReferenceNumber);
		return ClaimReferenceNumber;
	}
	
	public String fillRegistrationdetail(Map<String, String> registrationdata, String flag, String type) throws InterruptedException
	{
		fillPolicyDetails(registrationdata,flag);
		fillLossDetails(registrationdata,type);
		fillCaseDetails(registrationdata, type);
		fillClaimantDetails(registrationdata, type);
		fillThirdPartyDetails(registrationdata);
		fillIVDriverDetails(registrationdata);
		fillHospitalDetails(registrationdata);
		fillClaimOwnerDetails(registrationdata);
		String result =ReviewScreen(registrationdata);
		return result;
	}

}
