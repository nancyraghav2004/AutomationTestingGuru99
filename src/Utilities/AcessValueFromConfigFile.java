package Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AcessValueFromConfigFile {
	
	public static Properties prop = new Properties();

    public static void loadfile() {
        try {
            FileInputStream file = new FileInputStream("C:\\Users\\nancy.raghav\\eclipse-workspace\\Capstone_Project\\src\\Resources\\config.properties");
            prop.load(file);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static String getValues(String key) {
        String value = prop.getProperty(key);
        return value;
    }

}
