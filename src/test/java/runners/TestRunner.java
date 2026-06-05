package runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

@Suite
@IncludeEngines("cucumber")
// Point this to the folder containing your .feature files
@ConfigurationParameter(key = FEATURES_PROPERTY_NAME, value = "src/test/resources/features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepdefinitions,hooks")
//used to choose which feature to use and which to ignore
//@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@Login or @RegisterFeature or @InitiateSubscription")
//@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@InitiateSubscription")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty,html:target/cucumber-report.html")
public class TestRunner {
}



/*
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@LoginFeature or @RegisterFeature")
*/
