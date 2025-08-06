package com.casekaro.tests;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features") // Points to src/test/resources/features
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.casekaro.tests") 
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty,html:target/cucumber-reports/cucumber.html")
public class CucumberRunner {
    // This class will be empty. It just acts as a runner for Cucumber tests.
}