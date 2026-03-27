package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties uiProp;
    private static Properties apiProp;

    static {
        try {
            // 🔹 Load UI config
            uiProp = new Properties();
            InputStream uiInput = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (uiInput == null) {
                throw new RuntimeException("config.properties not found");
            }
            uiProp.load(uiInput);

            // 🔹 Load API config
            apiProp = new Properties();
            InputStream apiInput = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("api_config.properties");

            if (apiInput == null) {
                throw new RuntimeException("api_config.properties not found");
            }
            apiProp.load(apiInput);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ UI Config
    public static String getProperty(String key) {
        return uiProp.getProperty(key);
    }

    // ✅ API Config
    public static String getAPI(String key) {
        return apiProp.getProperty(key);
    }
}