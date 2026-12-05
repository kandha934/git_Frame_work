package hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverFactory;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class Hooks {
ExtentReports extent=ExtentManager.getReport();
static ExtentTest test;

@Before
public void setup(Scenario scenario) {
	DriverFactory.initDriver();
	this.test=extent.createTest(scenario.getName());
}

@After
public void teardown(Scenario scenario) {
	if(scenario.isFailed()) {
		String path=ScreenshotUtil.captureScreensot(scenario.getName());
		test.fail("Scenario Failed").addScreenCaptureFromPath(path);
	}else {
		test.pass("Scenario Pass");
	}
	DriverFactory.quitDriver();
	extent.flush();
}
}
