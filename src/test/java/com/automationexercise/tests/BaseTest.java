package com.automationexercise.tests;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.drivers.UITest;
import com.automationexercise.drivers.WebDriverProvider;
import com.automationexercise.listeners.TestNGListeners;
import com.automationexercise.utils.dataReader.JsonReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import io.qameta.allure.testng.AllureTestNg;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;

@Listeners({AllureTestNg.class, TestNGListeners.class})
public class BaseTest implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;

    @BeforeSuite(alwaysRun = true)
    public void cleanAllureResults() {
        Path results = Paths.get(System.getProperty("user.dir"), "test-output", "allure-results");
        try {
            if (Files.exists(results)) {
                try (var stream = Files.walk(results)) {
                    stream
                            .sorted(Comparator.reverseOrder())
                            .map(Path::toFile)
                            .forEach(file -> {
                                if (!file.delete()) {
                                    System.err.println("[Allure] Failed to delete: " + file.getAbsolutePath());
                                }
                            });
                }
            }
            Files.createDirectories(results);
            System.out.println("[Allure] Cleared and recreated: " + results);
        } catch (IOException e) {
            System.err.println("[Allure] Failed to clear allure results: " + e.getMessage());
        }
    }

    @AfterSuite(alwaysRun = true)
    public void generateAllureReportIfPossible() {
        // Try to run the Allure CLI to generate the HTML report (non-fatal if CLI not installed)
        ProcessBuilder pb = new ProcessBuilder("allure", "generate", "test-output/allure-results", "-o", "test-output/target/allure-report", "--clean");
        pb.redirectErrorStream(true);
        try {
            Process p = pb.start();
            try (var in = new java.io.BufferedReader(new java.io.InputStreamReader(p.getInputStream()))) {
                String line;
                while ((line = in.readLine()) != null) {
                    System.out.println("[Allure] " + line);
                }
            }
            int rc = p.waitFor();
            if (rc == 0) {
                System.out.println("[Allure] Report generated at test-output/target/allure-report");
            } else {
                System.err.println("[Allure] Allure CLI returned non-zero exit code: " + rc);
            }
        } catch (IOException | InterruptedException e) {
            System.err.println("[Allure] Allure CLI not installed or failed: " + e.getMessage());
            // Do not fail tests if CLI isn't present; user can still generate via mvn or CLI manually.
        }
    }


    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}
