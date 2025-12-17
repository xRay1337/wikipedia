package tests.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;
import java.net.URL;

public class WikipediaVersionTest {

    @Test
    public void testCorrectActivity() throws Exception {
        System.out.println("🔍 Запускаем Wikipedia с правильной Activity...");

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setAppPackage("org.wikipedia.alpha")
                .setAppActivity("org.wikipedia.main.MainActivity")  // ← ПРАВИЛЬНОЕ ИМЯ
                .setDeviceName("Pixel_6_API_31")
                .setPlatformVersion("12.0")
                .setUdid("emulator-5554")
                .setNoReset(true)
                .setAutoGrantPermissions(true);

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);

        System.out.println("✅ Wikipedia запущена!");
        System.out.println("Текущая активность: " + driver.currentActivity());

        // Проверяем элементы интерфейса
        Thread.sleep(3000);

        driver.quit();
        System.out.println("✅ Тест завершен");
    }

    @Test
    public void testCurrentVersion() throws Exception {
        System.out.println("🔍 Запускаем Wikipedia без указания Activity...");

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setAppPackage("org.wikipedia.alpha")
                // УБРАЛ .setAppActivity - Appium сам найдет главную активность
                .setDeviceName("Pixel_6_API_31")
                .setPlatformVersion("12.0")
                .setUdid("emulator-5554")
                .setNoReset(true)
                .setAutoGrantPermissions(true);

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);

        System.out.println("✅ Wikipedia запущена!");
        System.out.println("Текущая активность: " + driver.currentActivity());

        Thread.sleep(3000); // Ждем загрузки

        driver.quit();
        System.out.println("✅ Тест завершен");
    }
}