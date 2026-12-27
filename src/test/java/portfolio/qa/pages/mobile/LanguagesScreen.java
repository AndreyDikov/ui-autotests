package portfolio.qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public final class LanguagesScreen extends WikiScreen {
    private static final By LIST = id("wikipedia_languages_recycler");
    private static final By LANGUAGE = id("wiki_language_title");

    LanguagesScreen(AndroidDriver driver) {
        super(driver);
        visible(LIST);
    }

    public void addFrench() {
        click(text("Add language"));
        click(id("menu_search_language"));
        visible(By.className("android.widget.EditText")).sendKeys("French");
        click(id("localized_language_name"));
        visible(LIST);
    }

    public boolean containsFrench() {
        return wait.until(d -> d.findElements(LANGUAGE).stream()
                .anyMatch(item -> "Français".equals(item.getText())));
    }
}
