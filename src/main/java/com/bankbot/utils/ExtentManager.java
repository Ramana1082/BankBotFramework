package com.bankbot.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String reportPath =
                    System.getProperty("user.dir")
                            + "/reports/ExtentReport.html";

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config()
                    .setReportName(
                            "BankBot Automation Report"
                    );

            sparkReporter.config()
                    .setDocumentTitle(
                            "Execution Report"
                    );

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo(
                    "Framework",
                    "Selenium Java"
            );

            extent.setSystemInfo(
                    "Tester",
                    "Ramana"
            );
        }

        return extent;
    }
}