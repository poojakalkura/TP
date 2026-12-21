package BusinessReusablefunctions;

import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ExcelReader;
import Utils.TestContextSetup;


public class ReusableInteractions {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public ReusableInteractions(WebDriver driver)
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	}
	
	public void enterTextByPlaceholder(String placeholdername, String inputText)
	{
		String xpath = "//input[@placeholder='"+placeholdername+"']";
		driver.findElement(By.xpath(xpath)).sendKeys(inputText);
	}
	
	public void EnterTextInField(String fieldname, String inputText)
	{
		By xpath = By.xpath("//div//label[text()='"+fieldname+"']//following::input[@type='text']");
		ScrollAndEnterText(xpath,inputText);
	}
	
	public void clickOnButton(String name) throws InterruptedException
	{
		By xpath =By.xpath("//div//input[@value='"+name+"'] | //button//span[text()= '"+name+"'] | //div[@role='dialog']//button//span[text()= '"+name+"']");
		//WebElement element = driver.findElement(xpath);
		ScrollAndclick(xpath);
		
	}
	
	public void clickOnMenutab(String tabName)
	{
		String xpath ="(//span[@data-text='"+tabName+"'])[2]";
		driver.findElement(By.xpath(xpath)).click();
		waitForLoadBarToComplete();
	}
	
	public void singleselectdropdown(String Dropdown, String Option) throws InterruptedException
	{
		/*
		 * By dropdownLocator
		 * =By.xpath("//strong[text()='"+Dropdown+"']/following::div[@role='combobox']")
		 * ; ScrollAndclick(dropdownLocator); By optionLocator
		 * =By.xpath("//li[@role='option']//div[contains(text(),'"+Option+"')]");
		 * wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));
		 * WebElement optionElement =driver.findElement(optionLocator);
		 * scrollToElement(optionElement);
		 * wait.until(ExpectedConditions.elementToBeClickable(optionElement));
		 * optionElement.click();
		 */
		// Open the dropdown
	    By dropdownLocator = By.xpath("//strong[text()='" + Dropdown + "']/following::div[@role='combobox'] | //div[contains(@class,'ContentLayout---record_action_modal')]//span[normalize-space()='"+Dropdown+"']/ancestor::div[contains(@class,'FieldLayout')]//div[@role='combobox']");
	    ScrollAndclick(dropdownLocator);

	    // Wait for dropdown list container to appear
	    By dropdownContainer = By.xpath("//ul[@role='listbox']");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownContainer));
	    WebElement containerElement = driver.findElement(dropdownContainer);

	    int maxScrollAttempts = 15;
	    int scrollAttempt = 0;
	    WebElement targetOption = null;

	    while (scrollAttempt < maxScrollAttempts) 
	    {
	    	//By xpath = By.xpath("//ul[@role='listbox']//li[@role='option'][normalize-space(.)='"+Option.trim()+"']");
	    	By xpath = By.xpath("//ul[@role='listbox']//li[@role='option']/div[normalize-space()='"+Option.trim()+"']");
	        List<WebElement> options = driver.findElements(xpath);
	        
	        if (!options.isEmpty() && options.get(0).isDisplayed()) {
	            targetOption = options.get(0);
	            break; // Found it — exit immediately, no more scrolling
	        }

	        // Only scrolls if option not found yet
	        ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollTop += 300;", containerElement
	        );
	        Thread.sleep(500);
	        scrollAttempt++;
	    }

	    if (targetOption == null) {
	        throw new NoSuchElementException("Option '" + Option + "' not found in dropdown '" + Dropdown + "'");
	    }

	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", targetOption);
	    Thread.sleep(300);
	    targetOption.click();
	}
	
	public void selectDateAndTime(String Date, String Time, String fieldname) throws InterruptedException
	{
		String datexpath = "//span[contains(text(), '"+fieldname+"')]/following::input[contains (@class, 'DatePickerWidget---text DatePickerWidget---align_start DatePickerWidget---input_width')]";
		driver.findElement(By.xpath(datexpath)).sendKeys(Date);
		String timexpath ="//span[contains(text(), '"+fieldname+"')]/following::input[@type='text' and contains (@class, 'TimeWidget---dropdown_value TimeWidget---inSideBySideItem')]";
		driver.findElement(By.xpath(timexpath)).sendKeys(Time);
		Thread.sleep(2000);
	}
	
	public void selectDate(String Date, String fieldname)
	{
		String datexpath= "//span//strong[contains(text(), '"+fieldname+"')]/following::div//input[contains(@class, 'DatePickerWidget')]";
		driver.findElement(By.xpath(datexpath)).sendKeys(Date);
	}
	
	public void searchAndSelectValue(String fieldname,String value) throws InterruptedException
	{
		 By search = By.xpath("//span//strong[text()='"+fieldname+"']//following::*[@data-owl-icon-name='search']");
		 ScrollAndclick(search);
		By xpathsearch = By.xpath("//input[contains(@placeholder ,'Search')]");
		waitForPresenceOfElement("//input[contains(@placeholder ,'Search')]");
		ScrollAndEnterText(xpathsearch,value);
		By searchbutton = By.xpath("//button//span[text()='Search']");
		ScrollAndclick(searchbutton);
		Thread.sleep(3000);
		By row = By.xpath("//span//strong[text()='"+fieldname+"']//following::div[contains(@class, 'PagingGridLayout')]//table//tbody//tr");
		ScrollAndclick(row);
		Thread.sleep(3000);
	}
	
	public void ScrollAndclick(By locator) throws InterruptedException 
	{
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		try 
		{
            scrollToElement(element);
            wait.until(ExpectedConditions.visibilityOf(element));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            waitForLoadBarToComplete();
		}
		catch(ElementClickInterceptedException e) 
		{
	        System.out.println("Click intercepted. Retrying after scroll...");
	     // Move element to center of screen
	        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});",element);
	        Thread.sleep(1000);

	        try {element.click();
	        waitForLoadBarToComplete();}
	        catch(ElementClickInterceptedException ex)
	        {

	            System.out.println("Normal click failed. Using JS click");

	            ((JavascriptExecutor)driver).executeScript("arguments[0].click();",element);
	        }
		}
	}
	
	public void ScrollAndEnterText(By locator,String value) 
	{
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        scrollToElement(element);
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(value);
        waitForLoadBarToComplete();
    }
	
	public void scrollToElement(WebElement element) 
	{

        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});",element);
    }

    private void scrollUp()
    {

        JavascriptExecutor js =(JavascriptExecutor)driver;
        js.executeScript( "window.scrollBy(0,-200)");
    }
	
	public void waitForVisibleText(String xpath, String text)
	{		
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath(xpath), text));
	}
	
	public void waitForinvisibilityofElement(String xpath)
	{
		By xpath1 = By.xpath(xpath);
		wait.until(ExpectedConditions.invisibilityOfElementLocated(xpath1));
	}
	
	public void waitForPresenceOfElement(String xpath)
	{
		By xpath1 = By.xpath(xpath);
		WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(xpath1));
	}
	
	public void waitForElementTobeClickable(String xpath)
	{
		WebElement element = wait.until( ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		element.click();

	}
	
	public void safeClick(By locator) {

	    WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	    // Scroll element into viewport
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",element);
	    try {

	        // Wait until Selenium considers it clickable
	        wait.until( ExpectedConditions.elementToBeClickable(locator));
	        element.click();

	    } 
	    catch (ElementClickInterceptedException e) {

	        System.out.println("Normal click intercepted. Trying JS click..." );
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();",element);
	    }
	}
	
	public void waitForLoadBarToComplete() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));

	    wait.until(
	        ExpectedConditions.invisibilityOfElementLocated(
	            By.xpath("//div[contains(@class,'loading')]")
	        )
	    );
	}
	
	public void uploadDocument(String fieldname, String documentname, String documenttype) throws InterruptedException
	{
		By xpath= By.xpath("//div//span[text()='"+fieldname+"']//following::button//span[text()='ADD ITEM']");
		ScrollAndclick(xpath);
		waitForVisibleText("//span[@class= 'SizedText---large SizedText---predefined']//strong[contains(text(),'Document Details')]","Document Details");
		singleselectdropdown("Document Type",documenttype);
		waitForLoadBarToComplete();
		String filePath = Paths.get("src/test/resources/uploadDocuments/"+documentname+".pdf").toAbsolutePath().toString();
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(filePath);
		waitForLoadBarToComplete();
		waitForinvisibilityofElement("//strong[contains(text(),'Document Details')]/ancestor::div[contains(@class,'HeaderContentFooterLayout---HCF_layout')]//div[contains(@class,'Button---disabled_btn_glass')]");
		waitForElementTobeClickable("//button//span[text()='Save']");
		Thread.sleep(4000);
	}

	public void addGridDetails(String sheetName, String gridLabel,String count) throws InterruptedException {
		System.out.print(count);
	    int rowcount = Integer.parseInt(count);
	    List<Map<String, String>> gridData = ExcelReader.getRowsFromSheet(sheetName, rowcount);
	    System.out.println(gridData);
	    for (int i = 1; i <= gridData.size(); i++) 
	    {
	        Map<String, String> rowData = gridData.get(i - 1); // fix: index should be i-1
	        System.out.println(rowData);
	        if (i > 1) {
	            addRowAndWait(gridLabel);
	        }
	        fillGridRow(i, gridLabel, rowData);
	    }
	}
	
	// Generic method to fill ANY grid row with ANY columns dynamically
	public void fillGridRow(int rowIndex, String gridLabel, Map<String, String> rowData) throws InterruptedException {
	    for (Map.Entry<String, String> entry : rowData.entrySet()) 
	    {
	        String columnName = entry.getKey();
	        System.out.println("Key "+columnName);
	        String value = entry.getValue();
	        System.out.println("Value "+value);
	        if(columnName.equalsIgnoreCase("Count"))
	        {
	            continue;
	        }
	        if (value != null && !value.trim().isEmpty()) 
	        {
	            fillGriddata(rowIndex, gridLabel, columnName, value);
	        }
	    }
	}
	
	public void addRowAndWait(String tablename) throws InterruptedException {
		By xpath = By.xpath("//div//span[normalize-space()='"+tablename+"']/ancestor::div[contains(@class,'FieldLayout')]/following::div[contains(@class,'EditableGridLayout')]//tbody/tr | //div//p//strong[normalize-space()='"+tablename+"']/ancestor::div[contains(@class,'FieldLayout')]/following::div[contains(@class,'EditableGridLayout')]//tbody/tr");
		List<WebElement> rowsBefore =driver.findElements(xpath);
		int beforeCount = rowsBefore.size();
		By addRow = By.xpath("//strong//a[contains(.,'Add Row')] | //a[contains(normalize-space(),'Add')]");
		ScrollAndclick(addRow);
		waitForLoadBarToComplete();
		//driver.findElement(addRow).click();
		//waitfornewrow
		//wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(driver ->driver.findElements(xpath).size() > beforeCount);
		List<WebElement> rowsAfter =driver.findElements(xpath);
		WebElement newRow = rowsAfter.get(rowsAfter.size() - 1);
	}
	
	public int getColumnIndex(String tablename, String headername)
	{
		By xpath = By.xpath("//div//span[normalize-space()='"+tablename+"']/ancestor::div[contains(@class,'FieldLayout')]/following::div[contains(@class,'EditableGridLayout')]//thead//th | //div//p//strong[normalize-space()='"+tablename+"']/ancestor::div[contains(@class,'FieldLayout')]/following::div[contains(@class,'EditableGridLayout')]//thead//th");
		List<WebElement> headers = driver.findElements(xpath);
		System.out.println(headers);
		System.out.println("Headers found : " + headers.size());
		for(int i=0; i<headers.size();i++)
		{
			String headerText = headers.get(i).getAttribute("abbr").replace("*", "").trim();
			System.out.println("Grid Header : " + headerText);
			if(headerText.isEmpty())
	        {
	            continue;
	        }
			if(headerText.equalsIgnoreCase(headername.trim()))
				// +1 because xpath td starts at 1
	            // +1 because first column is checkbox
	            return i + 1;

		}
         throw new RuntimeException("Header not found : " + headername);
	}
	
	public void fillGriddata(int rowindex, String tablename, String headername, String value) throws InterruptedException
	{
		int colIndex = getColumnIndex(tablename, headername);
		By xpath = By.xpath("(//div//p//strong[normalize-space()='"+tablename+"']/ancestor::div[contains(@class,'FieldLayout')]/following::div[contains(@class,'EditableGridLayout')]//tbody//tr)["+rowindex+"]//td["+colIndex+"] | (//div//span[normalize-space()='"+tablename+"']/ancestor::div[contains(@class,'FieldLayout')]/following::div[contains(@class,'EditableGridLayout')]//tbody//tr)["+rowindex+"]//td["+colIndex+"]" );
		WebElement cell = driver.findElement(xpath);
		scrollToElement(cell);

	    // TEXTBOX
	    List<WebElement> inputs = cell.findElements(By.tagName("input"));
	    if (!inputs.isEmpty()) {
	        inputs.get(0).clear();
	        ScrollAndEnterText(inputs.get(0), value);
	        System.out.println("Value after sendKeys: "
	                + inputs.get(0).getAttribute("value"));

	        Thread.sleep(5000);
			/*
			 * System.out.println("Value after 10 sec: " +
			 * inputs.get(0).getAttribute("value"));
			 */
	        return;
	    }

	    // TEXTAREA
	    List<WebElement> textareas = cell.findElements(By.tagName("textarea"));
	    if (!textareas.isEmpty()) {
	        textareas.get(0).clear();
	        ScrollAndEnterText(textareas.get(0), value);
	        System.out.println("Value after sendKeys: "
	                + textareas.get(0).getAttribute("value"));

	        Thread.sleep(5000);
	        return;
	    }

	    // DROPDOWN
	    List<WebElement> dropdowns = cell.findElements(By.xpath(".//div[contains(@class,'DropdownWidget---dropdown_value')]"));
	    if (!dropdowns.isEmpty()) {
	    	WebElement dropdown = dropdowns.get(0);
	        wait.until(ExpectedConditions.elementToBeClickable(dropdown));
	        ScrollAndclick(dropdown);

	        // Wait until Appian popup appears
	        By optionLocator = By.xpath(
	                "//ul[@role='listbox' and @aria-hidden='false']"
	                + "//li[@role='option']//div[normalize-space()='" + value + "']");

	        WebElement option = wait.until(
	                ExpectedConditions.elementToBeClickable(optionLocator));

	        ScrollAndclick(option);
	        return;
	    }
	    Thread.sleep(5000);
	    throw new RuntimeException("Unsupported field type");
	}
	
	public void ScrollAndclick(WebElement element) {
	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

	    wait.until(ExpectedConditions.elementToBeClickable(element));
	    element.click();
	}

	public void ScrollAndEnterText(WebElement element, String value) {
	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

	    wait.until(ExpectedConditions.visibilityOf(element));

	    element.clear();
	    element.sendKeys(value);
	}
	
	public void searchTask(String value) throws InterruptedException
	{
		Thread.sleep(2000);
		clickOnMenutab("MY INBOX");
		waitForLoadBarToComplete();	
		Thread.sleep(2000);
		waitForLoadBarToComplete();
		enterTextByPlaceholder("Search Active Tasks", value);
		clickOnButton("Search");
		waitForLoadBarToComplete();	
	}
	
	public void openTask()
	{
		driver.findElement(By.xpath("//tbody//tr//td//a")).click();
		waitForLoadBarToComplete();	
	}
	
	public void waitForConfirmationScreen()
	{
		Wait<WebDriver> wait = new FluentWait<>(driver)
		        .withTimeout(Duration.ofMinutes(3))
		        .pollingEvery(Duration.ofSeconds(5))
		        .ignoring(NoSuchElementException.class)
		        .ignoring(StaleElementReferenceException.class);
		By xpath1 = By.xpath("//div//p//strong[text()='ONE MOMENT PLEASE']");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(xpath1));
		By xpath2 = By.xpath("//strong[contains(text(),'successfull')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(xpath2));
	}
	
}

