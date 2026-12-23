package com.DriverFactory;


import java.net.URL;
import java.time.Duration;

import com.utilities.Configreader;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;


public class DriverFactory {

	public static AppiumDriver createDriver() {

		String platform = Configreader.getProperty("platformName");
		String serverURL = Configreader.getProperty("appiumServerUrl");

		try {
			URL url = new URL(serverURL);
			AppiumDriver driver;

			// Android
			if (platform.equalsIgnoreCase("Android")) {

				UiAutomator2Options options = new UiAutomator2Options();

				options.setDeviceName(Configreader.getProperty("deviceName"));
				options.setUdid(Configreader.getProperty("udid"));
				options.setAutomationName(Configreader.getProperty("automationName", "UiAutomator2"));

				String appPath = Configreader.getProperty("appPath", "");

				if (!appPath.isBlank()) {
					options.setApp(appPath);
				}

				options.setAppPackage(Configreader.getProperty("appPackage"));
				options.setAppActivity(Configreader.getProperty("appActivity"));
				options.setNoReset(Configreader.getBooleanProperty("noReset"));

				driver = new AndroidDriver(url, options);
			}

			// iOS
			else if (platform.equalsIgnoreCase("iOS")) {

				XCUITestOptions options = new XCUITestOptions();

				options.setDeviceName(Configreader.getProperty("deviceName"));
				options.setAutomationName("XCUITest");
				options.setNoReset(Configreader.getBooleanProperty("noReset"));

				String udid = Configreader.getProperty("udid", "");
				if (!udid.isBlank()) {
					options.setUdid(udid);
				}

				String appPath = Configreader.getProperty("appPath", "");
				if (!appPath.isBlank()) {
					options.setApp(appPath);
				}

				String bundleId = Configreader.getProperty("bundleId", "");
				if (!bundleId.isBlank()) {
					options.setBundleId(bundleId);
				}

				driver = new IOSDriver(url, options);
			}

			else {
				throw new IllegalArgumentException("Invalid platform: " + platform);
			}

			driver.manage().timeouts().implicitlyWait(Duration.ZERO);

			return driver;

		} catch (Exception e) {
			throw new RuntimeException("Appium driver initialization failed", e);
		}
	}
}
