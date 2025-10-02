package Learn.info.com;

import org.testng.annotations.*;

public class EXEC_FlowControl {

	// ===== Execution Flow (Fixed by TestNG) =====
	@BeforeSuite
	public void beforeSuite() {
		System.out.println(">>> @BeforeSuite - Setup DB & Reports");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println(">>> @AfterSuite - Close DB & Reports");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println(">>> @BeforeTest - Setup Environment (QA/Stage)");
	}

	@AfterTest
	public void afterTest() {
		System.out.println(">>> @AfterTest - Cleanup Environment");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println(">>> @BeforeClass - Launch Browser");
	}

	@AfterClass
	public void afterClass() {
		System.out.println(">>> @AfterClass - Close Browser");
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println(">>> @BeforeMethod - Login before each test");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println(">>> @AfterMethod - Logout after each test");
	}

	@Test
	public void normalTest() {
		System.out.println(">>Test normal method");
	}

	// ===== Execution Control (Applied at @Test Level) =====

	@Test(priority = 1)
	public void launchApp() {
		System.out.println(">>> @Test (priority=1) - Launch Application");
	}

	@Test(priority = 2, dependsOnMethods = { "launchApp" })
	public void login() {
		System.out.println(">>> @Test (priority=2, dependsOn=launchApp) - Login Successful");
	}

	@Test(priority = 3, dependsOnMethods = { "login" })
	public void bookRide() {
		System.out.println(">>> @Test (priority=3, dependsOn=login) - Ride booked");
	}

	@Test(enabled = false)
	public void skippedTest() {
		System.out.println(">>> This test will be skipped");

	}

}
