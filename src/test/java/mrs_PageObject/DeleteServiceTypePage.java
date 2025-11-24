package mrs_PageObject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeleteServiceTypePage {
	protected WebDriver driver;
	
	public DeleteServiceTypePage(WebDriver driver) {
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
	
	
	public void deleteService(String serviceName) throws InterruptedException {
		ServiceTableActionMethods wfs = new ServiceTableActionMethods(driver);
		System.out.println(wfs.getServiceNamesfromTable());
		int pagenum = 0;
		try {
			pagenum = wfs.pageNumberforEditService(serviceName);
			System.out.println("Pagenum: " + pagenum);
			
			if (!(pagenum == 0)) {
//				driver.findElement(By.xpath("//i[@id='appointmentschedulingui-delete-" + serviceName + "']")).click();
//				Alert alert = driver.switchTo().alert();
//				alert.accept();
				By deleteBtn = By.xpath("//td[text()='" + serviceName + "']/ancestor::tr//i[@title='Delete']");
				driver.findElement(deleteBtn).click();

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				WebElement popup = driver.findElement(By.xpath("//div[@class='simplemodal-wrap']"));
				wait.until(ExpectedConditions.visibilityOf(popup));
				
				System.out.println("Popup says: " + popup.getText());
				popup.findElement(By.xpath(".//button[@class='confirm right']")).click();
				wait.until(ExpectedConditions.invisibilityOf(popup));
				System.out.println("Service name: " + serviceName + " deleted successfully.");
			} else {
				System.out.println("Service name: " + serviceName + " not found in the table.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Error while deleting service: " + e.getMessage());
		}
	}
}
