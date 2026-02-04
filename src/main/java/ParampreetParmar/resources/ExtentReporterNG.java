package ParampreetParmar.resources;

import com.aventstack.extentreports.model.Report;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import net.bytebuddy.agent.builder.AgentBuilder.Identified.Extendable;

public class ExtentReporterNG {

	public static ExtentReports getReportObject() {
		
		String path	= System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		
		
		ExtentReports extentReporter =  new ExtentReports();
		extentReporter.attachReporter(reporter);
		extentReporter.setSystemInfo("Tester", "Parampreet");
		
	    //extentReporter.createTest(path);
	    return extentReporter;
	}
	
}
