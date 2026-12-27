package portfolio.qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class LanguagesScreen extends WikiScreen {
    private static final By LIST = id("wikipedia_languages_recycler");
    private static final By LANGUAGE_CODE = id("langCodeText");
    private static final By RESULT = id("localized_language_name");

    LanguagesScreen(AndroidDriver driver) {
        super(driver);
        visible(LIST);
    }

    public void addFrench() {
        click(text("Add language"));
        click(id("menu_search_language"));
        visible(By.className("android.widget.EditText")).sendKeys("French");
        // The picker shows the native name. The selected list uses the English name.
        wait.until(ExpectedConditions.textToBe(RESULT, "Français"));
        click(RESULT);
        visible(LIST);
        wait.until(ExpectedConditions.numberOfElementsToBe(LANGUAGE_CODE, 2));
    }

    public List<String> selectedCodes() {
        return wait.until(d -> {
            var codes = d.findElements(LANGUAGE_CODE).stream().map(item -> item.getText()).toList();
            return codes.isEmpty() ? null : codes;
        });
    }
}
