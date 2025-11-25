package mrs_TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import mrs_PageObject.AppointmentSchedulingServices;
import mrs_PageObject.Login_Page;
import mrs_PageObject.ManageServices;
import mrs_PageObject.ModifyServiceDataPage;
import mrs_library.FrameworkLibrary;
import utility.PropertyFileUtils;

/*
 * This test case will modify the existing service data
 *
 */
@Test
public class TestModifyServiceData extends FrameworkLibrary {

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

//		ServiceTableActionMethods sta = new ServiceTableActionMethods(driver);
//		sta.pageNumberforEditService("jjjjj");

		ModifyServiceDataPage msd = new ModifyServiceDataPage(driver);
		msd.waitForPageToLoad();
		PropertyFileUtils.readProperty("serviceName");
		boolean result = msd.editServiceDetails(PropertyFileUtils.readProperty("serviceName"),
				PropertyFileUtils.readProperty("duration"), PropertyFileUtils.readProperty("description"));
		Assert.assertTrue(result, "Modify Service Data Failed");

	}

}
