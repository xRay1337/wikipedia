package pages.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaMainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "searchInput")
    private WebElement searchInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(id = "js-link-box-en")
    private WebElement englishLink;

    @FindBy(css = ".central-featured-logo")
    private WebElement logo;

    // Для английской версии
    @FindBy(partialLinkText = "Privacy policy")
    private WebElement privacyPolicyLink;

    // Элемент после поиска
    @FindBy(id = "firstHeading")
    private WebElement searchResultHeading;

    public WikipediaMainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://www.wikipedia.org");
        wait.until(ExpectedConditions.visibilityOf(logo));
    }

    public void searchFor(String query) {
        wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        searchInput.clear();
        searchInput.sendKeys(query);
        searchButton.click();

        // Ждем загрузки результатов поиска
        wait.until(ExpectedConditions.visibilityOf(searchResultHeading));
    }

    public void clickEnglishLink() {
        englishLink.click();
        // Ждем загрузки английской версии
        wait.until(ExpectedConditions.urlContains("en.wikipedia.org"));
    }

    public boolean isLogoDisplayed() {
        try {
            return logo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickPrivacyPolicyLink() {
        // Сначала переходим на английскую версию
        clickEnglishLink();
        // Затем кликаем на ссылку Privacy policy
        wait.until(ExpectedConditions.elementToBeClickable(privacyPolicyLink));
        privacyPolicyLink.click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getSearchResultHeading() {
        return searchResultHeading.getText();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}