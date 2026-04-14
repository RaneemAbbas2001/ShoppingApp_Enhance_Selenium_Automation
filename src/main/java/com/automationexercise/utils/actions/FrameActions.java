package com.automationexercise.utils.actions;

import com.automationexercise.utils.WaitManager;
import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FrameActions {
    private final WebDriver driver;
    private final WaitManager waitManager;

    public FrameActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    public void switchToFrameByIndex(int index){
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().frame(index);
                LogsManager.info("Switched to frame by index: " + index);
                return true;

            } catch (Exception e) {
                return false;
            }
        });
    }

    public void switchToFrameByNameOrID(String nameOrID){
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().frame(nameOrID);
                LogsManager.info("Switched to frame by name or ID: " + nameOrID);
                return true;

            } catch (Exception e) {
                return false;
            }
        });
    }

    public void switchToFrameByWebElement(By locator){
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().frame(d.findElement(locator));
                LogsManager.info("Switched to frame by WebElement: " + locator);
                return true;

            } catch (Exception e) {
                return false;
            }
        });
    }

    public void switchToDefaultContent(){
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().defaultContent();
                LogsManager.info("Switched to default content: ");
                return true;

            } catch (Exception e) {
                return false;
            }
        });
    }
}
