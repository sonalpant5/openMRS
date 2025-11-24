package mrs_TestCases;

import org.testng.annotations.Test;

import mrs_PageObject.AddServicePage;
import mrs_PageObject.AppointmentSchedulingServices;
import mrs_PageObject.Login_Page;
import mrs_PageObject.ManageServices;
import mrs_library.FrameworkLibrary;

public class TestAddNewService extends FrameworkLibrary {
	
	@Test
	public void validateAddNewService() throws InterruptedException
	{		
		Login_Page lp = new Login_Page(driver);
		lp.waitForPageToLoad();
		lp.loginValidUser(prop.getProperty("username"), prop.getProperty("password"), "Inpatient Ward");

		AppointmentSchedulingServices app = new AppointmentSchedulingServices(driver);
		app.waitForPageToLoad();
		app.navigateToScedulingServices("Appointment Scheduling");
			
		ManageServices msp = new ManageServices(driver);
		msp.waitForPageToLoad();
		msp.navigateToManageServices("Manage Service Types");
			
		AddServicePage asp = new AddServicePage(driver);
		asp.waitForPageToLoad();
		//msp.addNewService(RandomDataUtils.randomAlphabets(7), RandomDataUtils.randomNumbers(2), "Test Data");
		asp.addNewService("jjjjj","30", "Test Data");
	}

}
