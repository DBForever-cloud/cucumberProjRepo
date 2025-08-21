package RunnerClassPackage;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="D:\\workspaces\\CucumberPracSepByStepAutomationCourse\\CucumberPractiseProjStepByStepAutomationChannel\\src\\test\\resources\\Features\\Login.feature",
		glue= {"StepDefinitionPackage","HooksPackage"},
		monochrome=true,
		dryRun=false,
		tags= "@regression or @sanity",
		plugin= {"pretty"}
		
		)


public class LoginRunner extends AbstractTestNGCucumberTests{
	
	
}
