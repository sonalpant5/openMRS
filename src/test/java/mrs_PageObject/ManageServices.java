package mrs_PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManageServices {
	protected WebDriver driver;
	public ManageServices(WebDriver driver)
	{
		this.driver=driver;
//		if(!driver.getTitle().equals("OpenMRS Electronic Medical Record"))
//		{
//			throw new IllegalStateException("This is not the OpenMRS Electronic Medical Record, It's an "+driver.getTitle()+" page");
//		}
	}
	
	 public void waitForPageToLoad() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.titleContains("OpenMRS Electronic Medical Record"));
	    }
	 
	public void navigateToManageServices(String manageService)
	{
		driver.findElement(By.xpath("//div[@id='apps']//a[normalize-space()='"+manageService+"']")).click();
	}

	

}
