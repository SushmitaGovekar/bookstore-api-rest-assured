package org.demo;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {
    Properties prop;

    public PropertyReader(String filePath) {
        prop = new Properties();
        InputStream input = null;

        try {
            String filename = System.getProperty("user.dir") + filePath;
            FileInputStream fis = new FileInputStream(filePath);
            prop.load(fis);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public String getProperty(String key) {
        return prop.getProperty(key);
    }
}
