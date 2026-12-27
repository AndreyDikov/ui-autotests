package portfolio.qa.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import portfolio.qa.support.Config;
import portfolio.qa.support.UiPage;

abstract class WikiScreen extends UiPage {
    protected final AndroidDriver android;

    WikiScreen(AndroidDriver driver) {
        super(driver, "mobile.timeout");
        android = driver;
    }

    protected static By id(String name) {
        return AppiumBy.id(Config.get("mobile.package") + ":id/" + name);
    }

    protected static By text(String value) {
        return AppiumBy.androidUIAutomator("new UiSelector().text(\"" + value + "\")");
    }
}
