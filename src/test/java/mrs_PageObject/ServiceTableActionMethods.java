package mrs_PageObject;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ServiceTableActionMethods {
	protected WebDriver driver;
	
	public ServiceTableActionMethods(WebDriver driver) {
		this.driver = driver;
		
		}

	/*
	 * This method will fetch all the service names from the table and store them in
	 * a HashMap with row number as key and service name as value It will also
	 * handle pagination if there are multiple pages in the table
	 */
	public HashSet<String> getServiceNamesfromTable() {
	    HashSet<String> serviceNames = new HashSet<>();
	    boolean nextBtnEnabled;

	    do {
	        // Wait for at least one row to appear on current page
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
	        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//tbody//tr/td[1]")));

	        // Now safely fetch all rows
	        List<WebElement> rows = driver.findElements(By.xpath("//tbody//tr/td[1]"));
	        for (WebElement row : rows) {
	            serviceNames.add(row.getText().trim());
	        }

	        // Check if Next button is enabled
	        WebElement nextBtn = driver.findElement(By.id("appointmentTypesTable_next"));
	        String classAttr = nextBtn.getDomAttribute("class");
	        nextBtnEnabled = !classAttr.contains("disabled");

	        if (nextBtnEnabled) {
	            nextBtn.click();
	            // Wait for new rows to appear before next iteration
	            wait.until(ExpectedConditions.stalenessOf(rows.get(0))); // optional for extra safety
	        }

	    } while (nextBtnEnabled);

	    return serviceNames;
	}
	
	/*
	 * This method will return the page number where the specified service name is
	 * found in the table. If not found, it returns 0. It handles pagination as
	 * well.
	 */
	public int pageNumberforEditService(String serviceName) {
	    int pageNumber = 1;
	    boolean nextBtnEnabled;

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // ✅ Reset to page 1 if "First" button exists
	    try {
	        WebElement firstBtn = driver.findElement(By.id("appointmentTypesTable_first"));
	        if (firstBtn.isDisplayed() && firstBtn.isEnabled()) {
	            firstBtn.click();
	            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//tbody//tr")));
	            pageNumber = 1;
	        }
	    } catch (NoSuchElementException e) {
	        System.out.println("No 'First' button found, starting from current page.");
	    }

	    do {
	        // ✅ Get fresh rows for current page
	        List<WebElement> rows = wait.until(
	            ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//tbody//tr")));
	        System.out.println("Rows size (page " + pageNumber + "): " + rows.size());

	        for (WebElement row : rows) {
	            List<WebElement> cells = row.findElements(By.tagName("td"));

	            for (WebElement cell : cells) {
	                String sName = cell.getText().trim();
	                System.out.println("Comparing cell: [" + sName + "] with search: [" + serviceName + "]");

	                // ✅ Normalize both values
	                if (sName.replace("\u00A0", " ").equalsIgnoreCase(serviceName.trim())) {
	                    System.out.println("✅ Service " + serviceName + " found on page " + pageNumber);
	                    return pageNumber;
	                }
	            }
	        }

	        // ✅ Pagination check
	        WebElement nextBtn = driver.findElement(By.id("appointmentTypesTable_next"));
	        String classAttr = nextBtn.getDomAttribute("class");
	        nextBtnEnabled = !classAttr.contains("disabled");

	        if (nextBtnEnabled) {
	            nextBtn.click();
	            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//tbody//tr")));
	            pageNumber++;
	        }

	    } while (nextBtnEnabled);

	    System.out.println("❌ Service name: " + serviceName + " not found in the table.");
	    return 0;
	}
}