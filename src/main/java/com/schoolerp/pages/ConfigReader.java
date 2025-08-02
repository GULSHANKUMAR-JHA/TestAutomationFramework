package com.schoolerp.pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static Properties prop;
	private static Properties loc;

	public static void loadProperties() {
		try {
			// load conf.properties
			FileInputStream fis = new FileInputStream(
					"C:\\Eclipseworkspace\\TestAutomationFramework\\src\\test\\resources\\configfiles\\config.properties");
			prop = new Properties();
			prop.load(fis);
			System.out.println("Config file loaded successfully.");

			// load locators
			FileInputStream locfis = new FileInputStream(
					"C:\\Eclipseworkspace\\TestAutomationFramework\\src\\test\\resources\\configfiles\\locatore.properties");
			loc = new Properties();
			loc.load(locfis);
			System.out.println("Locator file loaded successfully");

		} catch (IOException e) {
			System.out.println("❌ Failed to load config file: " + e.getMessage());
		}
	}

	public static String get(String key) {
		if (prop == null) {
			loadProperties();
		}
		return prop != null ? prop.getProperty(key) : null;
	}

	public static String getLocator(String key) {
		if (loc == null) {
			loadProperties();
		}
		return loc != null ? loc.getProperty(key) : null;
	}
}
