package listeners;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import utils.ScreenshotUtil;

public class ExtentReportListener implements ITestListener {
    private static final ExtentReports REPORT = createReport();
    private static final Map<ITestResult, ExtentTest> TESTS = new ConcurrentHashMap<>();

    private static ExtentReports createReport() {
        try {
            Files.createDirectories(Paths.get("target", "extent-reports"));
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to create Extent Reports output directory", exception);
        }
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-reports/ExtentReport.html");
        spark.config().setDocumentTitle("SauceDemo Automation Results");
        spark.config().setReportName("SauceDemo Selenium Test Suite");
        ExtentReports reports = new ExtentReports();
        reports.attachReporter(spark);
        reports.setSystemInfo("Framework", "Selenium + TestNG");
        reports.setSystemInfo("Browser", "Chrome");
        return reports;
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        if (result.getParameters().length > 0) {
            testName += " - " + result.getParameters()[0];
        }
        ExtentTest test = REPORT.createTest(testName);
        if (result.getParameters().length > 0) {
            test.info("Test data: " + java.util.Arrays.toString(result.getParameters()));
        }
        TESTS.put(result, test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = testFor(result);
        test.pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = testFor(result);
        test.fail(result.getThrowable());
        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            BaseTest baseTest = (BaseTest) instance;
            String screenshot = baseTest.getFailureScreenshot();
            if (screenshot != null) {
                test.addScreenCaptureFromPath(screenshot);
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = testFor(result);
        if (result.getThrowable() == null) {
            test.skip("Test skipped");
        } else {
            test.skip(result.getThrowable());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        REPORT.flush();
    }

    private ExtentTest testFor(ITestResult result) {
        return TESTS.computeIfAbsent(result, key -> REPORT.createTest(key.getMethod().getMethodName()));
    }
}
