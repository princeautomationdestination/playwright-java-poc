package com.princeautomation.utils;

import java.util.Properties;

public class ConfigReader {
    private static ConfigReader instance;
    private ConfigReader() {
        // Private constructor to prevent instantiation
    }

    public static ConfigReader getInstance() {
        if(instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    public Properties getPropertyInstance(){

        Properties properties = new Properties();
        try {
            properties.load(getClass().getClassLoader().getResourceAsStream("configuration.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return properties;
    }
    
}
