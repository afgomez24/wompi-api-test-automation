package co.com.wompi.qa.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "co.com.wompi.qa.stepdefinitions",
        plugin = {"pretty"}
)
public class WompiTestRunner {
}


