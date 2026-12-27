package portfolio.qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public final class HomeScreen extends WikiScreen {
    private static final By SEARCH = id("search_container");

    HomeScreen(AndroidDriver driver) {
        super(driver);
        visible(id("main_nav_tab_layout"));
    }

    public String searchPrompt() {
        return visible(text("Search Wikipedia")).getText();
    }

    public SearchScreen openSearch() {
        click(SEARCH);
        return new SearchScreen(android);
    }
}
