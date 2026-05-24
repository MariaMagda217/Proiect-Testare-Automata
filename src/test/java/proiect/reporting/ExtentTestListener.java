package proiect.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.TestListenerAdapter;
import proiect.utils.ScreenshotUtil;

import java.lang.reflect.Field;

/**
 * Listener TestNG care construieste raportul Extent:
 * creeaza un nod ExtentTest pentru fiecare metoda
 * copiaza in raport mesajele scrise prin Reporter.log(...)
 */
public class ExtentTestListener extends TestListenerAdapter {

    private final ExtentReports extent = ExtentManager.getInstance();
    private final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(
                result.getTestClass().getRealClass().getSimpleName() + " :: " + result.getMethod().getMethodName());
        currentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = currentTest.get();
        attachReporterLogs(result, test);
        test.pass("Test TRECUT");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = currentTest.get();
        attachReporterLogs(result, test);
        test.fail(result.getThrowable());

        WebDriver driver = findDriver(result);
        if (driver != null) {
            String name = result.getMethod().getMethodName() + "-" + System.currentTimeMillis();
            ScreenshotUtil.takeScreenshot(driver, name);
            String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            test.addScreenCaptureFromBase64String(base64, name);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = currentTest.get();
        if (test == null) {
            test = extent.createTest(result.getMethod().getMethodName());
            currentTest.set(test);
        }
        attachReporterLogs(result, test);
        test.skip(result.getThrowable() != null ? result.getThrowable() : new Throwable("Test SKIPPED"));
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

    private void attachReporterLogs(ITestResult result, ExtentTest test) {
        for (String log : Reporter.getOutput(result)) {
            test.log(Status.INFO, log);
        }
    }

    private WebDriver findDriver(ITestResult result) {
        Object instance = result.getInstance();
        if (instance == null) {
            return null;
        }
        Class<?> currentClass = instance.getClass();
        while (currentClass != null) {
            for (Field field : currentClass.getDeclaredFields()) {
                if (WebDriver.class.isAssignableFrom(field.getType())) {
                    try {
                        field.setAccessible(true);
                        return (WebDriver) field.get(instance);
                    } catch (IllegalAccessException ignored) {
                        return null;
                    }
                }
            }
            currentClass = currentClass.getSuperclass();
        }
        return null;
    }
}
