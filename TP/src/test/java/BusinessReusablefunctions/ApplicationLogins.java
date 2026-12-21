package BusinessReusablefunctions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utils.TestContextSetup;

public class ApplicationLogins {
	public WebDriver driver;
	public ReusableInteractions methods;
	
	public ApplicationLogins(ReusableInteractions interaction, WebDriver driver) {
		this.driver=driver;
		this.methods =interaction;
	}
	
	public void loginToApplication(String Username, String Password) throws InterruptedException
	{
		methods.enterTextByPlaceholder("Username", Username);
		methods.enterTextByPlaceholder("Password",Password);
		Thread.sleep(5000);
		methods.clickOnButton("Sign In");
		methods.waitForLoadBarToComplete();
		//methods.waitForVisibleText("//strong[text()='Welcome... ']", "Welcome... ");
	}
	
	public void signOut()
	{
		driver.findElement(By.xpath("(//div//a[@aria-label='User options'])[2]")).click();
		driver.findElement(By.xpath("//div[contains(@class, 'Button_USER_PROFILE_LAYOUT')]//button//span[text()='Sign Out']")).click();
		methods.waitForLoadBarToComplete();
	}

}
