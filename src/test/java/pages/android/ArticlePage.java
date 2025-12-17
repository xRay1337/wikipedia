package pages.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ArticlePage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/view_article_header_title")
    private WebElement articleTitle;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/view_page_subtitle_text")
    private WebElement articleSubtitle;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/page_contents_container")
    private WebElement articleContent;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/view_page_header_image")
    private WebElement articleImage;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/page_toolbar_button_bookmark")
    private WebElement bookmarkButton;

    @AndroidFindBy(accessibility = "Navigate up")
    private WebElement backButton;

    public ArticlePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public String getArticleTitle() {
        wait.until(ExpectedConditions.visibilityOf(articleTitle));
        return articleTitle.getText();
    }

    public String getArticleSubtitle() {
        try {
            return articleSubtitle.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isArticleContentDisplayed() {
        try {
            return articleContent.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void scrollDown() {
        try {
            driver.executeScript("mobile: scrollGesture",
                    java.util.Map.of(
                            "left", 300, "top", 800,
                            "width", 200, "height", 400,
                            "direction", "down",
                            "percent", 1.0
                    )
            );
        } catch (Exception e) {
            // Альтернативная прокрутка
        }
    }

    public void clickBackButton() {
        try {
            backButton.click();
        } catch (Exception e) {
            driver.navigate().back();
        }
    }

    public void bookmarkArticle() {
        try {
            bookmarkButton.click();
        } catch (Exception e) {
            // Кнопка не найдена
        }
    }
}