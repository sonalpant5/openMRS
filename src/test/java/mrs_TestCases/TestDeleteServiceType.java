package mrs_TestCases;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import mrs_PageObject.AddServicePage;
import mrs_PageObject.AppointmentSchedulingServices;
import mrs_PageObject.DeleteServiceTypePage;
import mrs_PageObject.Login_Page;
import mrs_PageObject.ManageServices;
import mrs_library.FrameworkLibrary;
import utility.PropertyFileUtils;
import utility.RandomDataUtils;

/*
 * This test case will delete the existing service type
 *
 */
@Test
public class TestDeleteServiceType extends FrameworkLibrary {
	
	public void validateModifyServiceData() throws Exception {
			
		Login_Page lp = new Login_Page(driver);
		lp.waitForPageToLoad();
		lp.loginValidUser(prop.getProperty("username"), prop.getProperty("password"), "Inpatient Ward");
		
		AppointmentSchedulingServices app = new AppointmentSchedulingServices(driver);
		app.waitForPageToLoad();
		app.navigateToScedulingServices("Appointment Scheduling");
	
		ManageServices msp = new ManageServices(driver);
		msp.waitForPageToLoad();
		msp.navigateToManageServices("Manage Service Types");
	
//		AddServicePage asp = new AddServicePage(driver);
//		asp.waitForPageToLoad();
//		String newServiceName = RandomDataUtils.randomAlphabets(7);
//		String duration = RandomDataUtils.randomNumbers(2);
//		asp.addNewService(newServiceName, duration, "Test Data");
		
		DeleteServiceTypePage dst = new DeleteServiceTypePage(driver);
		dst.waitForPageToLoad();
//		HashMap<String, String> serviceDetails = AddServicePage.serviceDetails;
//		System.out.println(serviceDetails.get("serviceName"));
//        dst.deleteService(serviceDetails.get("serviceName")); 
		
		String result = dst.deleteService(PropertyFileUtils.readProperty("serviceName"));
		Assert.assertEquals(result, "Service type deleted successfully", "Delete Service Type Failed");
		
       
    }
	

}
