package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/feature/search.feature",glue={"org.step","hooks"})
public class TestRunner extends AbstractTestNGCucumberTests {
}
