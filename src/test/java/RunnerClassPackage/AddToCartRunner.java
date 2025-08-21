package RunnerClassPackage;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="D:\\workspaces\\CucumberPracSepByStepAutomationCourse\\CucumberPractiseProjStepByStepAutomationChannel\\src\\test\\resources\\Features\\AddToCart.feature",
		glue={"StepDefinitionPackage","HooksPackage"},
		dryRun=false,
		monochrome=true,
		plugin= {"pretty","html: target/HtmlReports/htmlReports.html"}
		)

public class AddToCartRunner extends AbstractTestNGCucumberTests {

}
