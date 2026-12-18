/**
 * Utility class for loading configuration properties.
 */
package com.example.financialsimulator.util;

import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try {
            PROPERTIES.load(FinancialMonteCarloRetirementSimulator.class.getClassLoader().getResourceAsStream("application.properties"));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties", e);
        }
    }

    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}
