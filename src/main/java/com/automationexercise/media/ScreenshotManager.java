package com.automationexercise.media;

import com.automationexercise.utils.TimeManager;
import com.automationexercise.utils.logs.LogsManager;
import com.automationexercise.utils.report.AllureAttachmentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotManager {

    public static final String screenshotsPath = "test-output/screenshots/";

    public static void takeFullPageScreenShot(WebDriver driver , String screenshotName){
        try {
            File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            File screenshotFile = new File(screenshotsPath + screenshotName + "-" + TimeManager.getTimestamp() + ".png");
            FileUtils.copyFile(screenshot, screenshotFile);
            AllureAttachmentManager.attachScreenshot(screenshotName,screenshotFile.getAbsolutePath());
            LogsManager.info("Capturing Screenshot Succeeded");
        }
        catch (Exception e){
            LogsManager.error("Failed to Capture Screenshot " + e.getMessage());
        }
    }

    public static void takeElementScreenshot(WebDriver driver, By elementSelector) {
        try {
            String ariaName = driver.findElement(elementSelector).getAccessibleName();
            File screenshotSrc = driver.findElement(elementSelector).getScreenshotAs(OutputType.FILE);
            File screenshotFile = new File(screenshotsPath + ariaName + "-" + TimeManager.getTimestamp() + ".png");
            FileUtils.copyFile(screenshotSrc, screenshotFile);
            LogsManager.info("Capturing Screenshot Succeeded");

        }catch (Exception e) {
            LogsManager.error("Failed to Capture Element Screenshot" , e.getMessage());
        }
    }

}
