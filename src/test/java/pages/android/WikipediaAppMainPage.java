package pages.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikipediaAppMainPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/search_container")
    private WebElement searchContainer;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/search_src_text")
    private WebElement searchInput;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/search_results_list")
    private WebElement searchResultsList;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/page_list_item_title")
    private List<WebElement> searchResultTitles;

    @AndroidFindBy(id = "org.wikipedia.alpha:id/fragment_onboarding_skip_button")
    private WebElement skipButton;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='Explore']")
    private WebElement exploreTab;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='Saved']")
    private WebElement savedTab;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='Search']")
    private WebElement searchTab;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='Edits']")
    private WebElement editsTab;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='More']")
    private WebElement moreTab;

    public WikipediaAppMainPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void skipOnboarding() {
        try {
            if (skipButton.isDisplayed()) {
                skipButton.click();
            }
        } catch (Exception e) {
            // Онбординг не найден
        }
    }

    public void clickSearchContainer() {
        wait.until(ExpectedConditions.elementToBeClickable(searchContainer)).click();
    }

    public void searchFor(String query) {
        wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        searchInput.clear();
        searchInput.sendKeys(query);
    }

    public void clickFirstSearchResult() {
        wait.until(ExpectedConditions.elementToBeClickable(searchResultsList));
        if (!searchResultTitles.isEmpty()) {
            searchResultTitles.get(0).click();
        }
    }

    public String getFirstSearchResultTitle() {
        wait.until(ExpectedConditions.visibilityOf(searchResultsList));
        return searchResultTitles.isEmpty() ? "" : searchResultTitles.get(0).getText();
    }

    public boolean isSearchResultsDisplayed() {
        try {
            return searchResultsList.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void navigateToTab(String tabName) {
        switch (tabName.toLowerCase()) {
            case "explore":
                exploreTab.click();
                break;
            case "saved":
                savedTab.click();
                break;
            case "search":
                searchTab.click();
                break;
            case "edits":
                editsTab.click();
                break;
            case "more":
                moreTab.click();
                break;
        }
    }

    public String getCurrentActivity() {
        return driver.currentActivity();
    }
}