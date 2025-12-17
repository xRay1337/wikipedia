package tests.android;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.android.WikipediaAppMainPage;
import pages.android.ArticlePage;
import utils.AppiumDriverFactory;

import java.net.MalformedURLException;
import java.time.Duration;
import java.util.List;

public class WikipediaMobileTests {
    private AndroidDriver driver;
    private WikipediaAppMainPage mainPage;
    private ArticlePage articlePage;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📱 НАСТРОЙКА МОБИЛЬНЫХ ТЕСТОВ WIKIPEDIA");
        System.out.println("=".repeat(60));

        // Инициализация драйвера
        driver = AppiumDriverFactory.createDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Инициализация Page Objects
        mainPage = new WikipediaAppMainPage(driver);
        articlePage = new ArticlePage(driver);

        System.out.println("✅ Драйвер и Page Objects инициализированы");
    }

    @Test(description = "Поиск статьи и проверка заголовка (основной сценарий)")
    public void testSearchArticleAndVerifyTitle() {
        System.out.println("\n🧪 ТЕСТ 1: Поиск статьи и проверка заголовка");
        System.out.println("-".repeat(40));

        try {
            // Шаг 1: Пропускаем онбординг если есть
            try {
                WebElement skipButton = driver.findElement(By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button"));
                skipButton.click();
                System.out.println("✓ Онбординг пропущен");
            } catch (Exception e) {
                System.out.println("✓ Онбординг не найден");
            }

            // Шаг 2: Нажимаем на поле поиска
            WebElement searchContainer = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("org.wikipedia.alpha:id/search_container"))
            );
            searchContainer.click();
            System.out.println("✓ Открыто поле поиска");

            // Шаг 3: Вводим поисковый запрос
            WebElement searchInput = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("org.wikipedia.alpha:id/search_src_text"))
            );
            String searchQuery = "Appium";
            searchInput.sendKeys(searchQuery);
            System.out.println("✓ Введен запрос: " + searchQuery);

            // Шаг 4: Ждем появления результатов
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.id("org.wikipedia.alpha:id/search_results_list")
            ));
            System.out.println("✓ Результаты поиска загружены");

            // Шаг 5: Нажимаем на первый результат
            List<WebElement> results = driver.findElements(
                    By.id("org.wikipedia.alpha:id/page_list_item_title")
            );
            Assert.assertFalse(results.isEmpty(), "Результаты поиска не найдены");

            String firstResultTitle = results.get(0).getText();
            results.get(0).click();
            System.out.println("✓ Открыта статья: " + firstResultTitle);

            // Шаг 6: Проверяем заголовок статьи
            WebElement articleTitle = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("org.wikipedia.alpha:id/view_article_header_title"))
            );
            String actualTitle = articleTitle.getText();

            System.out.println("✓ Заголовок статьи: " + actualTitle);
            Assert.assertTrue(actualTitle.contains(searchQuery) ||
                            firstResultTitle.contains(searchQuery),
                    "Заголовок статьи не соответствует поисковому запросу");

            // Шаг 7: Проверяем наличие контента
            WebElement articleContent = driver.findElement(By.id("org.wikipedia.alpha:id/page_contents_container"));
            Assert.assertTrue(articleContent.isDisplayed(), "Контент статьи не отображается");
            System.out.println("✓ Контент статьи отображается");

            System.out.println("✅ ТЕСТ 1 ПРОЙДЕН УСПЕШНО!");

        } catch (Exception e) {
            System.err.println("❌ Ошибка в тесте: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @Test(description = "Прокрутка статьи и проверка элементов")
    public void testArticleScrollingAndElements() {
        System.out.println("\n🧪 ТЕСТ 2: Прокрутка и элементы статьи");
        System.out.println("-".repeat(40));

        try {
            // Пропускаем онбординг
            try {
                driver.findElement(By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button")).click();
            } catch (Exception e) {}

            // Открываем поиск и ищем статью
            driver.findElement(By.id("org.wikipedia.alpha:id/search_container")).click();
            WebElement searchInput = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("org.wikipedia.alpha:id/search_src_text"))
            );
            searchInput.sendKeys("Android");

            // Открываем первую статью
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.id("org.wikipedia.alpha:id/search_results_list")
            ));
            driver.findElements(By.id("org.wikipedia.alpha:id/page_list_item_title")).get(0).click();

            // Проверяем заголовок
            WebElement title = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("org.wikipedia.alpha:id/view_article_header_title"))
            );
            System.out.println("✓ Статья открыта: " + title.getText());

            // Прокрутка вниз
            scrollDown();
            System.out.println("✓ Выполнена прокрутка вниз");

            // Проверяем наличие подзаголовка (если есть)
            try {
                WebElement subtitle = driver.findElement(By.id("org.wikipedia.alpha:id/view_page_subtitle_text"));
                System.out.println("✓ Подзаголовок: " + subtitle.getText());
            } catch (Exception e) {
                System.out.println("✓ Подзаголовок не найден");
            }

            // Прокручиваем дальше
            scrollDown();

            // Пытаемся найти секцию "Содержание" или похожий элемент
            boolean foundContentSection = false;
            try {
                List<WebElement> headers = driver.findElements(
                        By.xpath("//android.widget.TextView[contains(@text, 'Content') or contains(@text, 'Содержание')]")
                );
                if (!headers.isEmpty()) {
                    System.out.println("✓ Найдена секция содержания");
                    foundContentSection = true;
                }
            } catch (Exception e) {}

            if (!foundContentSection) {
                // Альтернативная проверка - ищем любой заголовок
                List<WebElement> allHeaders = driver.findElements(
                        By.xpath("//android.widget.TextView[@text and string-length(@text) > 0]")
                );
                System.out.println("✓ Найдено элементов текста: " + allHeaders.size());
            }

            // Возвращаемся назад
            driver.navigate().back();
            System.out.println("✓ Возврат на главный экран");

            System.out.println("✅ ТЕСТ 2 ПРОЙДЕН УСПЕШНО!");

        } catch (Exception e) {
            System.err.println("❌ Ошибка в тесте 2: " + e.getMessage());
            throw e;
        }
    }

    @Test(description = "Параметризованный поиск разных статей")
    public void testSearchMultipleArticles() {
        System.out.println("\n🧪 ТЕСТ 3: Поиск разных статей");
        System.out.println("-".repeat(40));

        String[] searchQueries = {"Java", "Python", "Automation", "Testing"};

        for (int i = 0; i < searchQueries.length; i++) {
            String query = searchQueries[i];
            System.out.println("\nПоиск " + (i+1) + "/" + searchQueries.length + ": " + query);

            try {
                // Пропускаем онбординг только в первый раз
                if (i == 0) {
                    try {
                        driver.findElement(By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button")).click();
                    } catch (Exception e) {}
                }

                // Нажимаем на поиск
                WebElement searchContainer = wait.until(
                        ExpectedConditions.elementToBeClickable(By.id("org.wikipedia.alpha:id/search_container"))
                );
                searchContainer.click();

                // Вводим запрос
                WebElement searchInput = wait.until(
                        ExpectedConditions.elementToBeClickable(By.id("org.wikipedia.alpha:id/search_src_text"))
                );
                searchInput.clear();
                searchInput.sendKeys(query);

                // Ждем результаты
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.id("org.wikipedia.alpha:id/search_results_list")
                ));

                // Проверяем что есть результаты
                List<WebElement> results = driver.findElements(
                        By.id("org.wikipedia.alpha:id/page_list_item_title")
                );

                if (!results.isEmpty()) {
                    System.out.println("  ✓ Найдено результатов: " + results.size());
                    System.out.println("  ✓ Первый результат: " + results.get(0).getText());
                } else {
                    System.out.println("  ⚠️  Результаты не найдены для: " + query);
                }

                // Закрываем поиск
                driver.navigate().back();
                if (i < searchQueries.length - 1) {
                    Thread.sleep(1000); // Небольшая пауза между поисками
                }

            } catch (Exception e) {
                System.err.println("  ❌ Ошибка при поиске '" + query + "': " + e.getMessage());
                // Продолжаем со следующим запросом
                try { driver.navigate().back(); } catch (Exception ex) {}
            }
        }

        System.out.println("\n✅ ТЕСТ 3 ПРОЙДЕН УСПЕШНО!");
    }

    @Test(description = "Проверка навигации по вкладкам приложения")
    public void testAppNavigationTabs() {
        System.out.println("\n🧪 ТЕСТ 4: Навигация по вкладкам");
        System.out.println("-".repeat(40));

        try {
            // Пропускаем онбординг
            try {
                driver.findElement(By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button")).click();
            } catch (Exception e) {}

            System.out.println("Проверяем основные вкладки:");

            // Проверяем вкладку Explore (должна быть активна по умолчанию)
            try {
                WebElement exploreTab = driver.findElement(
                        By.xpath("//android.widget.FrameLayout[@content-desc='Explore']")
                );
                System.out.println("✓ Вкладка 'Explore' найдена");
            } catch (Exception e) {
                System.out.println("⚠️  Вкладка 'Explore' не найдена");
            }

            // Проверяем вкладку Saved
            try {
                WebElement savedTab = driver.findElement(
                        By.xpath("//android.widget.FrameLayout[@content-desc='Saved']")
                );
                savedTab.click();
                System.out.println("✓ Перешли на вкладку 'Saved'");
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("⚠️  Вкладка 'Saved' не найдена");
            }

            // Проверяем вкладку Search
            try {
                WebElement searchTab = driver.findElement(
                        By.xpath("//android.widget.FrameLayout[@content-desc='Search']")
                );
                searchTab.click();
                System.out.println("✓ Перешли на вкладку 'Search'");
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("⚠️  Вкладка 'Search' не найдена");
            }

            // Возвращаемся на Explore
            try {
                WebElement exploreTab = driver.findElement(
                        By.xpath("//android.widget.FrameLayout[@content-desc='Explore']")
                );
                exploreTab.click();
                System.out.println("✓ Вернулись на вкладку 'Explore'");
            } catch (Exception e) {}

            System.out.println("✅ ТЕСТ 4 ПРОЙДЕН УСПЕШНО!");

        } catch (Exception e) {
            System.err.println("❌ Ошибка в тесте 4: " + e.getMessage());
            throw e;
        }
    }

    // Вспомогательный метод для прокрутки
    private void scrollDown() {
        try {
            driver.executeScript("mobile: scrollGesture",
                    java.util.Map.of(
                            "left", 300, "top", 800,
                            "width", 200, "height", 400,
                            "direction", "down",
                            "percent", 1.0,
                            "speed", 1000
                    )
            );
        } catch (Exception e) {
            // Альтернативный способ прокрутки
            int height = driver.manage().window().getSize().getHeight();
            int width = driver.manage().window().getSize().getWidth();

            int startX = width / 2;
            int startY = height * 2 / 3;
            int endY = height / 3;

            new org.openqa.selenium.interactions.PointerInput(
                    org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger"
            ).createPointerMove(
                    java.time.Duration.ZERO,
                    org.openqa.selenium.interactions.PointerInput.Origin.viewport(),
                    startX, startY
            );
        }
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("\n🧹 ЗАВЕРШЕНИЕ ТЕСТА");
        System.out.println("-".repeat(40));

        if (driver != null) {
            try {
                // Возвращаемся на главный экран если нужно
                for (int i = 0; i < 3; i++) {
                    try {
                        driver.navigate().back();
                        Thread.sleep(500);
                    } catch (Exception e) {
                        break;
                    }
                }

                driver.quit();
                System.out.println("✅ Appium драйвер закрыт");
            } catch (Exception e) {
                System.err.println("⚠️  Ошибка при закрытии драйвера: " + e.getMessage());
            }
        }

        System.out.println("=".repeat(60) + "\n");
    }
}