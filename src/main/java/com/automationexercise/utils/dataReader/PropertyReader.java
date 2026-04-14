package com.automationexercise.utils.dataReader;
import com.automationexercise.utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collection;
import java.util.Properties;

public class PropertyReader {

    private static volatile boolean loaded = false;

    public static synchronized void loadProperties() {
        if (loaded) return;
        try {
            Properties properties = new Properties();
            Collection<File> propertiesFiles;
            propertiesFiles = FileUtils.listFiles(new File("src/main/resources"), new String[]{"properties"}, true);
            propertiesFiles.forEach(file -> {
                try (FileInputStream fis = new FileInputStream(file)) {
                    properties.load(fis);
                } catch (Exception e) {
                    LogsManager.error("Error loading properties file:", file.getName(), e.getMessage());
                }
            });
            // Merge loaded properties into system properties so System.getProperty() can pick them up
            properties.forEach((k, v) -> System.setProperty(String.valueOf(k), String.valueOf(v)));
            loaded = true;
            LogsManager.info("Properties file(s) loaded successfully");
        } catch (Exception e) {
            LogsManager.error("Error loading properties file", e.getMessage());
        }
    }

    public static String getProperty(String key) {
        try {
            if (!loaded) loadProperties();
            return System.getProperty(key);
        } catch (Exception e) {
            LogsManager.error("Error getting property for key:", key, e.getMessage());
            return null;
        }
    }
}
