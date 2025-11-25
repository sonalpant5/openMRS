package mrs_PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppointmentSchedulingServices {
	
	protected WebDriver driver;
	
	public AppointmentSchedulingServices(WebDriver driver)
	{
		this.driver=driver;
//		String title=driver.getTitle().trim();
//		if (!title.contains("Home")) 
//		{
//			throw new IllegalStateException("This is not Home Page, It's an "+driver.getTitle()+" page.");
//		}
	}
	 public void waitForPageToLoad() {
	      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.titleContains("Home"));
	    }

	public void navigateToScedulingServices(String schedulingServices)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement appointmentLink = driver.findElement(By.xpath("//div[@id='apps']//a[normalize-space()='"+schedulingServices+"']"));
		wait.until(ExpectedConditions.visibilityOf(appointmentLink));
		appointmentLink.click();
	}
}
