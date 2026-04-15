package Runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "/Users/cex/Projects/BDD/src/test/resources/Features", glue = {"StepsDefinitions"},
monochrome = true,
plugin = {"pretty", "junit:target/JUnitReports/report.xml",
"json:target/JSONReports/report.xml",
"html:target/HtmlReports/index.html"},
        tags = "@LoginTest"
       // tags = "@smoketest"


)
public class TestRunner {
}
