package mrs_PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.RandomDataUtils;

public class ModifyServiceDataPage {

	protected WebDriver driver;
	By serviceNameTxt = By.id("name-field");
	By durationTxt = By.id("duration-field");
	By descriptionTxt = By.id("description-field");
	By saveServiceBtn = By.id("save-button");


	public ModifyServiceDataPage(WebDriver driver) {
		this.driver = driver;
		if (!driver.getTitle().equals("OpenMRS Electronic Medical Record")) {
			throw new IllegalStateException(
					"This is not the OpenMRS Electronic Medical Record, It's an " + driver.getTitle() + " page");
		}
	}
	public void waitForPageToLoad() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains("OpenMRS Electronic Medical Record"));
	}

	public void editServiceDetails(String serviceName, String duration, String description) throws Exception {
		ServiceTableActionMethods wfs = new ServiceTableActionMethods(driver);
		
	//	System.out.println(wfs.getServiceNamesfromTable());
		int pagenum = wfs.pageNumberforEditService(serviceName);
		System.out.println("Pagenum: "+pagenum);

		try {
			if(!(pagenum == 0)) {
				driver.findElement(By.xpath("//i[@id='appointmentschedulingui-edit-"+serviceName+"']")).click();
				driver.findElement(serviceNameTxt).clear();
				driver.findElement(serviceNameTxt).sendKeys(RandomDataUtils.randomAlphabets(7).trim());
				
				driver.findElement(durationTxt).clear();
				driver.findElement(durationTxt).sendKeys(duration);
				driver.findElement(descriptionTxt).clear();
				driver.findElement(descriptionTxt).sendKeys(description);
				String newdata = driver.findElement(serviceNameTxt).getDomProperty("value");
				driver.findElement(saveServiceBtn).click();

				System.out.println("Service name: " + serviceName + " modified successfully to: " + newdata);

			} else {
				System.out.println("Service name: " + serviceName + " not found in the table.");
			}
		}
		catch (Exception e) {	
			e.printStackTrace();
			throw new Exception("Error while modifying service: " + e.getMessage());
		}
	}



}
