package proiect.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;

/// Raportul HTML in reports/ExtentReport-<timestamp>.html.
public class ExtentManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd--HH:mm:ss").format(new Date());
            String reportPath = Path.of("reports", "ExtentReport-" + timestamp + ".html").toString();

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setDocumentTitle("Practice Software Testing - Test Report");
            spark.config().setReportName("API + UI Automation Results");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "Practice Software Testing");
            extent.setSystemInfo("Framework", "Selenium + RestAssured + TestNG");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java", System.getProperty("java.version"));
        }
        return extent;
    }
}
