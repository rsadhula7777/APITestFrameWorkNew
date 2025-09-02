package cucumber.Options;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/features",plugin="json:target/jsonReports/cucumber-report-json",glue={"stepdefs"},tags = "@AddPlace")
public class TestRunner {


}

