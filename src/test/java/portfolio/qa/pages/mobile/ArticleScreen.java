package portfolio.qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public final class ArticleScreen extends WikiScreen {
    ArticleScreen(AndroidDriver driver) {
        super(driver);
        visible(id("page_actions_tab_layout"));
    }

    public String heading() {
        var heading = By.xpath("//android.webkit.WebView//*[@resource-id='firstHeading' or @resource-id='section_heading_0']");
        return visible(heading).getText();
    }
}
