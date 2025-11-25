package mrs_PageObject;

import java.time.Duration;
import java.util.HashSet;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.PropertyFileUtils;

public class DeleteServiceTypePage {
	protected WebDriver driver;

	public DeleteServiceTypePage(WebDriver driver) {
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

	public String deleteService(String serviceName) throws Exception {
		ServiceTableActionMethods wfs = new ServiceTableActionMethods(driver);
		System.out.println(wfs.getServiceNamesfromTable());
		try {
			// Find the page number or verify service exists
			int pageNum = wfs.pageNumberforEditService(serviceName);
			if (pageNum == 0) {
				return "Service name: " + serviceName + " not found in the table.";
			}

			// Click delete button
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//td[normalize-space(text())='" + serviceName + "']/ancestor::tr//i[@title='Delete']")));
			deleteBtn.click();

			// Handle popup safely
			try {
				WebElement popup = wait.until(
						ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='simplemodal-wrap']")));
				WebElement confirmBtn = wait.until(ExpectedConditions
						.elementToBeClickable(popup.findElement(By.xpath(".//button[@class='confirm right']"))));
				confirmBtn.click();
				wait.until(ExpectedConditions.invisibilityOf(popup));
			} catch (StaleElementReferenceException e) {
				System.out.println("Popup became stale: " + e.getMessage());
			}
			// Handling Toast Notification
			WebElement toast = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.cssSelector("div[class*='toast'], div[class*='notification']")));
			System.out.println("Toast: " + toast.getText());
			wait.until(ExpectedConditions.invisibilityOf(toast));
			PropertyFileUtils.removeProperty("serviceName");
			PropertyFileUtils.removeProperty("duration");
			PropertyFileUtils.removeProperty("description");
			// Verify deletion in the table
			HashSet<String> serviceNames = wfs.getServiceNamesfromTable();
			if (!serviceNames.contains(serviceName)) {
				return "Service type deleted successfully";
			} else {
				return "Failed to delete service: still present in the table";
			}
		} catch (Exception e) {
			throw new Exception("Error while modifying service: " + e.getMessage());
		}
		
		
	}
}
