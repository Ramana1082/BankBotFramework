package com.bankbot.listeners;

import com.aventstack.extentreports.Status;
import com.bankbot.base.DriverFactory;
import com.bankbot.utils.ExtentManager;
import com.bankbot.utils.ExtentTestManager;
import com.bankbot.utils.ScreenshotUtil;
import org.openqa.selenium.NoAlertPresentException;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTestManager.setTest(

                ExtentManager.getInstance()
                        .createTest(result.getName())
        );

        System.out.println(
                "STARTED: "
                        + result.getName()
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTestManager.getTest()
                .log(
                        Status.PASS,
                        "Test Passed"
                );

        System.out.println(
                "PASSED: "
                        + result.getName()
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(
                "FAILED: "
                        + result.getName()
        );

        try {

            DriverFactory.getDriver()
                    .switchTo()
                    .alert()
                    .accept();

        } catch (NoAlertPresentException e) {

            System.out.println(
                    "No alert present"
            );
        }

        String screenshotPath =
                ScreenshotUtil.captureScreenshot(
                        DriverFactory.getDriver(),
                        result.getName()
                );

        ExtentTestManager.getTest()
                .log(
                        Status.FAIL,
                        result.getThrowable()
                );

        try {

            ExtentTestManager.getTest()
                    .addScreenCaptureFromPath(
                            screenshotPath
                    );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTestManager.getTest()
                .log(
                        Status.SKIP,
                        "Test Skipped"
                );

        System.out.println(
                "SKIPPED: "
                        + result.getName()
        );
    }

    @Override
    public void onStart(ITestContext context) {

        System.out.println(
                "TEST EXECUTION STARTED"
        );
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentManager.getInstance().flush();

        System.out.println(
                "TEST EXECUTION FINISHED"
        );
    }
}