package com.automationexercise.utils.actions;

import com.automationexercise.utils.WaitManager;
import com.automationexercise.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;

public class ElementActions {
    private final WebDriver driver;
    private WaitManager waitManager;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    public ElementActions click(By locator){
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElementJS(locator);
                        if (!element.isDisplayed() || !element.isEnabled()) {
                            return false;
                        }
                        try {
                            element.click();
                        } catch (Exception clickEx) {
                            ((org.openqa.selenium.JavascriptExecutor) d).executeScript("arguments[0].click();", element);
                        }
                        LogsManager.info("Clicked on element: " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
        return this;
    }

    public ElementActions type(By locator, String text){
        waitManager.fluentWait().until(d ->
                {
                    try{
                        WebElement element = d.findElement(locator);
                        scrollToElementJS(locator);
                        element.clear();
                        element.sendKeys(text);
                        LogsManager.info("Typed text: " + text + "into element:" +locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }

        );
        return this;
    }

    public String getText(By locator){
        // wait until element is visible and has non-empty text
        return waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElementJS(locator);
                        if (!element.isDisplayed()) {
                            return null;
                        }
                        String msg = element.getText();
                        LogsManager.info("Retrieved text from element: " + locator + " - Text: " + msg);
                        return (msg != null && !msg.trim().isEmpty()) ? msg : null;
                    } catch (Exception e) {
                        return null;
                    }
                }
        );
    }

    public ElementActions scrollToElementJS(By locator){
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(""" 
                        arguments[0].scrollIntoView({behaviour:"auto" , block:"center" , inline:"center"});""", findElement(locator));
        return this;
    }

    public WebElement findElement(By locator){
        return driver.findElement(locator);
    }

    public ElementActions uploadFile(By locator , String filePath){
        String fileAbsolute = System.getProperty("user.dir") + File.separator + filePath;
        waitManager.fluentWait().until(d ->
                {
                    try{
                        WebElement element = d.findElement(locator);
                        scrollToElementJS(locator);
                        element.sendKeys(fileAbsolute);
                        LogsManager.info("Upload file: " + fileAbsolute + "to element: " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }

        );
        return this;
    }

    public ElementActions selectFromDropdown(By locator, String value) {
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElementJS(locator);
                        Select select = new Select(element);
                        select.selectByVisibleText(value);
                        LogsManager.info("Selected value '" + value + "' from dropdown: " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
        return this;
    }

    public ElementActions hover(By locator) {
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElementJS(locator);
                        new Actions(d).moveToElement(element).perform();
                        LogsManager.info("Hovered over element: " + locator);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                }
        );
        return this;
    }
}
