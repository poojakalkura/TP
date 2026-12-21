package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties properties;
private static final String PROPERTY_FILE_PATH =
            "src/test/resources/global.properties";

    // Static block executes once when class is loaded
    static {
        try {
            FileInputStream fis = new FileInputStream(PROPERTY_FILE_PATH);
            properties = new Properties();
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to load properties file: " + PROPERTY_FILE_PATH, e);
        }
    }

    /**
     * Returns the value associated with the given property key
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException(
                    "Property '" + key + "' not found in global properties file");
        }
        return value.trim();
    }


}
