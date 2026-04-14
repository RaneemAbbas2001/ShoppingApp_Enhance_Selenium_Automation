package com.automationexercise.drivers;
import com.automationexercise.utils.actions.AlertsActions;
import com.automationexercise.utils.actions.BrowserActions;
import com.automationexercise.utils.actions.ElementActions;
import com.automationexercise.utils.actions.FrameActions;
import com.automationexercise.utils.dataReader.PropertyReader;
import com.automationexercise.utils.logs.LogsManager;
import com.automationexercise.validations.Validation;
import com.automationexercise.validations.Verification;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;


public class GUIDriver {

    private final String browser = PropertyReader.getProperty("browserType");
    private  ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public GUIDriver() {

        LogsManager.info("Initializing GUIDriver with browser: " + browser);
        String browserValue = browser;
        if (browserValue == null || browserValue.isBlank()) {
            LogsManager.warn("Property 'browserType' is not set. Defaulting to CHROME.");
            browserValue = "CHROME";
        }

        Browser browserType;
        try {
            browserType = Browser.valueOf(browserValue.toUpperCase());
        } catch (IllegalArgumentException e) {
            LogsManager.warn("Unsupported browser '" + browserValue + "'. Defaulting to CHROME.");
            browserType = Browser.CHROME;
        }

        LogsManager.info("Starting driver for browser: " + browserType);
        AbstractDriver abstractDriver = browserType.getDriverFactory();
        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());
        driverThreadLocal.set(driver);
    }

    public WebDriver get(){
        return driverThreadLocal.get();
    }

    public ElementActions element() {
        return new ElementActions(get());
    }

    public BrowserActions browser() {
        return new BrowserActions(get());
    }

    public FrameActions frame() {
        return new FrameActions(get());
    }

    public AlertsActions alert() {
        return new AlertsActions(get());
    }

    //soft assertions
    public Validation validation() {
        return new Validation(get());
    }

    // hard assertions
    public Verification verification() {
        return new Verification(get());
    }

    public void quitDriver(){
        WebDriver wd = driverThreadLocal.get();
        if (wd != null) {
            wd.quit();
            driverThreadLocal.remove();
        } else {
            LogsManager.warn("Attempted to quit driver but no driver was initialized for this thread.");
        }
    }

}
