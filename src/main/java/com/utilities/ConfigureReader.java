package com.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigureReader {

    static Properties prop;

    public static void loadConfig() {

        try {

            prop = new Properties();

            FileInputStream fis = new FileInputStream(
            		System.getProperty("user.dir")
            		+"/src/test/resources/Properties/configure.properties");

            prop.load(fis);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {

        return prop.getProperty(key);
    }
}