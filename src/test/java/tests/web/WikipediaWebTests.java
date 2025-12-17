package tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.web.WikipediaMainPage;
import utils.WebDriverFactory;

public class WikipediaWebTests {
    private WebDriver driver;
    private WikipediaMainPage mainPage;

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        mainPage = new WikipediaMainPage(driver);
    }

    @Test(description = "Проверка загрузки главной страницы Wikipedia")
    public void testMainPageLoads() {
        mainPage.open();
        Assert.assertTrue(mainPage.isLogoDisplayed(), "Логотип не отображается");
    }

    @Test(description = "Проверка поиска статьи по слову 'Selenium'")
    public void testSearchArticle() {
        mainPage.open();
        mainPage.searchFor("Selenium");

        // Проверяем, что мы на странице с результатами поиска
        String currentUrl = mainPage.getCurrentUrl();
        System.out.println("Current URL after search: " + currentUrl);

        // Вместо проверки URL, проверяем заголовок страницы
        String pageTitle = mainPage.getPageTitle();
        System.out.println("Page title: " + pageTitle);

        Assert.assertTrue(pageTitle.contains("Selenium"),
                "Заголовок страницы должен содержать 'Selenium'. Фактический заголовок: " + pageTitle);
    }

    @Test(description = "Переход на английскую версию Wikipedia")
    public void testSwitchToEnglish() {
        mainPage.open();
        mainPage.clickEnglishLink();
        String currentUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("en.wikipedia.org"),
                "Переход на английскую версию не выполнен. URL: " + currentUrl);
    }

    @Test(description = "Проверка ссылки 'Privacy policy' на английской версии")
    public void testPrivacyPolicyLink() {
        mainPage.open();
        mainPage.clickPrivacyPolicyLink();
        String currentUrl = mainPage.getCurrentUrl();
        System.out.println("Privacy policy URL: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("Privacy_policy") || currentUrl.contains("privacy"),
                "Ссылка на политику конфиденциальности не работает. URL: " + currentUrl);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}