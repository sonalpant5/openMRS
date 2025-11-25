package mrs_PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.PropertyFileUtils;
import utility.RandomDataUtils;

public class ModifyServiceDataPage {

	protected WebDriver driver;
	By serviceNameTxt = By.id("name-field");
	By durationTxt = By.id("duration-field");
	By descriptionTxt = By.id("description-field");
	By saveServiceBtn = By.id("save-button");


	public ModifyServiceDataPage(WebDriver driver) {
		this.driver = driver;
//		if (!driver.getTitle().equals("OpenMRS Electronic Medical Record")) {
//			throw new IllegalStateException(
//					"This is not the OpenMRS Electronic Medical Record, It's an " + driver.getTitle() + " page");
//		}
	}
	public void waitForPageToLoad() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains("OpenMRS Electronic Medical Record"));
	}

	public boolean editServiceDetails(String serviceName, String duration, String description) throws Exception {
	    ServiceTableActionMethods wfs = new ServiceTableActionMethods(driver);
	    int pageNum = wfs.pageNumberforEditService(serviceName);
	    System.out.println("PageNum: " + pageNum);

	    try {
	        if (pageNum != 0) {
	            // Click edit icon for the service
	            driver.findElement(By.xpath("//i[@id='appointmentschedulingui-edit-" + serviceName + "']")).click();

	            // Update Service Name
	            String newServiceName = RandomDataUtils.randomAlphabets(7).trim();
	            driver.findElement(serviceNameTxt).clear();
	            driver.findElement(serviceNameTxt).sendKeys(newServiceName);

	            // Update Duration
	            driver.findElement(durationTxt).clear();
	            driver.findElement(durationTxt).sendKeys(duration);

	            // Update Description
	            driver.findElement(descriptionTxt).clear();
	            driver.findElement(descriptionTxt).sendKeys(description);

	            // Save the changes
	            driver.findElement(saveServiceBtn).click();

	            // Optional: wait for confirmation toast or table update
	            // e.g., WebDriverWait for toast: "Service updated successfully"

	            // Update properties AFTER saving successfully
	            PropertyFileUtils.writeProperty("serviceName", newServiceName);
	            PropertyFileUtils.writeProperty("duration", duration);
	            PropertyFileUtils.writeProperty("description", description);

	            System.out.println("Service edited successfully: " + newServiceName);
	            return true;

	        } else {
	            System.out.println("Service not found: " + serviceName);
	            return false;
	        }

	    } catch (Exception e) {
	    	
	        throw new Exception("Error while modifying service: " + e.getMessage());
	    }
	}
}
