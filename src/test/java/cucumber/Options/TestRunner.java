package cucumber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/features",
glue= {"stepDefinitions"},
//uisng plugin option for reporting purpose - folder name should be intact -> jsonReports because we're using this for known dependency
plugin="json:target/jsonReports/cucumbe-report.json")
//,tags= "@DeletePlace")
public class TestRunner {
	
	

}
	