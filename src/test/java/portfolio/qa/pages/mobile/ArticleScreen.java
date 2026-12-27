package portfolio.qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public final class ArticleScreen extends WikiScreen {
    // The WebView exposes the visible article title as an accessibility heading.
    private static final By HEADING = By.xpath(
            "(//android.webkit.WebView//*[@heading='true' and @text!=''])[1]");

    ArticleScreen(AndroidDriver driver) {
        super(driver);
        visible(id("page_actions_tab_layout"));
    }

    public String heading() {
        return visible(HEADING).getText();
    }
}
