/*
 * AbstractTestNGCucumberTests Allows running Cucumber scenarios as part of a TestNG suite (XML), 
 * integrating with TestNG's reporting, grouping, and parallel test execution features
 */

/*
 * "pretty" — prints readable, colored output of the Gherkin steps and their pass/fail status to the console as tests run.
 *html:target/cucumber-report.html" — generates an HTML report file at
 */


package RunnerFile;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



	@CucumberOptions(
	    features = "src/test/resources/features",
	    glue = "stepdefination",
	    monochrome = true, tags="@Build",  // @SmokeTest and @Sanitytest -run all tc who has both also @SmokeTest or @Sanitytest  will decide any 
	    plugin = {
	        "pretty", // report comes in color
	        "html:target/cucumber-report.html"
	    }
	)
	public class TestNGRunner extends AbstractTestNGCucumberTests {
         
		//to run parallel we call scenarion method of AbstractTestNGCucumberTests class
		@Override
	    @DataProvider(parallel = true)
	    public Object[][] scenarios() {
	        return super.scenarios();
	    }
		
	}

