package com.bankbot.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String testName) {

        File srcFile =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        String screenshotPath =
                System.getProperty("user.dir")
                        + "/screenshots/"
                        + testName
                        + ".png";

        File destinationFile =
                new File(screenshotPath);

        try {

            FileUtils.copyFile(
                    srcFile,
                    destinationFile
            );

        } catch (IOException e) {

            e.printStackTrace();
        }

        return screenshotPath;
    }
}