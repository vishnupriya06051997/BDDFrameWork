package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


    //cucumberOptions -----is a annotation that is used to provide
//    provide configuration options for running Cucumber tests. It allows you to specify various settings
// such as the location of feature files, step definitions, plugins, and other options that
// control the behavior of the Cucumber test execution.

    //glue ---is used to specify the package(s) where the step definition classes are located.
    // It tells Cucumber where to find the Java methods that implement the steps defined in the feature files.

    //monochrome ---is used to make the console output more readable by removing unnecessary characters and formatting




    @CucumberOptions(features = "src/test/resources/Features",
            glue = {"stepDefenitions","hooks"},
//            tags="@homepage or @sanity",
            plugin = {"pretty","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
            monochrome = true
    )
    public class runnerclass extends AbstractTestNGCucumberTests {
    }

