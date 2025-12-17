package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.AutomationName;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AppiumDriverFactory {

    public static AndroidDriver createDriver() throws MalformedURLException {
        System.out.println("🔧 Создаем AndroidDriver для Wikipedia...");

        // Настройки для эмулятора
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2)
                .setAppPackage("org.wikipedia.alpha")
                .setAppActivity("org.wikipedia.main.MainActivity")  // ← ПРАВИЛЬНОЕ ИМЯ
                .setDeviceName("Pixel_6_API_31")
                .setPlatformVersion("12.0")
                .setUdid("emulator-5554")
                .setNoReset(true)
                .setFullReset(false)
                .setNewCommandTimeout(Duration.ofSeconds(30))
                .setAutoGrantPermissions(true)
                .setAdbExecTimeout(Duration.ofSeconds(30));

        // URL для Appium Desktop
        URL appiumServerUrl = new URL("http://127.0.0.1:4723/wd/hub");
        System.out.println("🌐 Appium Server URL: " + appiumServerUrl);

        AndroidDriver driver = new AndroidDriver(appiumServerUrl, options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("✅ AndroidDriver создан успешно!");
        return driver;
    }
}