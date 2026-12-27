package portfolio.qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class SearchScreen extends WikiScreen {
    private static final By INPUT = id("search_src_text");
    private static final By CLEAR = id("search_close_btn");
    private static final By RESULT = id("page_list_item_title");

    SearchScreen(AndroidDriver driver) {
        super(driver);
        visible(INPUT);
    }

    public SearchScreen enter(String query) {
        visible(INPUT).sendKeys(query);
        wait.until(ExpectedConditions.textToBe(INPUT, query));
        return this;
    }

    public String query() {
        return visible(INPUT).getText();
    }

    public boolean clear() {
        click(CLEAR);
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(CLEAR))
                && visible(INPUT).isDisplayed();
    }

    public ArticleScreen openResult(String title) {
        var match = wait.until(d -> d.findElements(RESULT).stream()
                .filter(row -> title.equals(row.getText())).findFirst().orElse(null));
        match.click();
        return new ArticleScreen(android);
    }
}
