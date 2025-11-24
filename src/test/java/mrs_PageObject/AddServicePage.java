package mrs_PageObject;

import java.time.Duration;
import java.util.HashSet;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.RandomDataUtils;

public class AddServicePage {

	protected WebDriver driver;
	

	
	protected By addNewServiceBtn = By.xpath("//div//button[normalize-space()='New service type']");
	protected By serviceNameTxt = By.id("name-field");
	protected By durationTxt = By.id("duration-field");
	protected By descriptionTxt = By.id("description-field");
	protected By saveServiceBtn = By.id("save-button");
	
	
	public AddServicePage(WebDriver driver)
	{
		this.driver=driver;
		if(!driver.getTitle().equals("OpenMRS Electronic Medical Record"))
		{
			throw new IllegalStateException("This is not the OpenMRS Electronic Medical Record, It's an "+driver.getTitle()+" page");
		}
	}
	 public void waitForPageToLoad() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.titleContains("OpenMRS Electronic Medical Record"));
	    }
	
	/*
	 * This method will add new service if it is not already present in the table
	 */
	public void addNewService(String newServiceName, String duration, String description) throws InterruptedException {
		
		driver.findElement(addNewServiceBtn).click();
		driver.findElement(serviceNameTxt).clear();
		driver.findElement(serviceNameTxt).sendKeys(newServiceName.trim());		
		driver.findElement(durationTxt).sendKeys(duration);
		driver.findElement(descriptionTxt).sendKeys(description);
		driver.findElement(saveServiceBtn).click();	
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
		try {
			 WebElement duplicateMsg = wait.until(ExpectedConditions.presenceOfElementLocated(
			            By.xpath("//form[@id='appointmentTypeForm']//span[normalize-space()='Name is duplicated']")));
		
		if (duplicateMsg.isDisplayed()) {
			
			 System.out.println("Duplicate service name detected. Retrying with random suffix...");
	            newServiceName = RandomDataUtils.randomAlphabets(7); 
	            driver.findElement(serviceNameTxt).clear();
	            driver.findElement(serviceNameTxt).sendKeys(newServiceName.trim());
	            driver.findElement(saveServiceBtn).click();
		}
		}catch(TimeoutException  e)
		{
			
		}
		
		
		
		ServiceTableActionMethods sta = new ServiceTableActionMethods(driver);
		HashSet<String> servicenames = sta.getServiceNamesfromTable();
		
		 boolean found = servicenames.contains(newServiceName);

		    if (found) {
		        System.out.println(" New Service Added Successfully: " +newServiceName);
		    } else {
		        System.out.println(newServiceName+ " service not added.");
		    }
		

		
		
	}
	
	
	
	
}
