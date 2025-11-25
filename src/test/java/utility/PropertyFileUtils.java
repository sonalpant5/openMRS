package utility;

import java.io.*;
import java.util.Properties;

public class PropertyFileUtils {

    private static String filePath = "src/test/resources/serviceData.properties";

    public static void writeProperty(String key, String value) {
        try {
            Properties props = new Properties();
            File file = new File(filePath);

            // load existing data
            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                props.load(fis);
                fis.close();
            }

            // add new key/value
            props.setProperty(key, value);

            FileOutputStream fos = new FileOutputStream(file);
            props.store(fos, null);
            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String readProperty(String key) {
        try {
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream(filePath);

            props.load(fis);
            fis.close();

            return props.getProperty(key);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void removeProperty(String key) {
        try {
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream(filePath);
            props.load(fis);
            fis.close();

            // remove the key
            props.remove(key);

            FileOutputStream fos = new FileOutputStream(filePath);
            props.store(fos, null);
            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
