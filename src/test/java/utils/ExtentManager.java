package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extentReports;

    public static ExtentReports getReport() {
        if (extentReports == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/InternetBotReport.html";
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setReportName("InternetBot Automation Report");
            sparkReporter.config().setDocumentTitle("InternetBot Report");
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setEncoding("UTF-8");
            sparkReporter.config().setTimeStampFormat("dd-MMM-yyyy hh:mm:ss a");
            sparkReporter.config().setCss(".badge-primary{background-color:#00a8ff;} "
                    + ".test-wrapper{border-radius:10px;} "
                    + ".card-panel{border-radius:12px;} "
                    + ".brand-logo{font-weight:bold;} "
                    + ".report-name{color:#00d2d3;} "
                    + ".pass-bg{background:#10ac84!important;} "
                    + ".fail-bg{background:#ee5253!important;}");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Project", "InternetBot Automation Framework");
            extentReports.setSystemInfo("Browser", "Chrome Headless");
        }
        return extentReports;
    }
}
