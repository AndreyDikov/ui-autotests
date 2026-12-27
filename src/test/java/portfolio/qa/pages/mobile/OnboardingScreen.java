package portfolio.qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public final class OnboardingScreen extends WikiScreen {
    private static final By SKIP = id("fragment_onboarding_skip_button");
    private static final By NEXT = id("fragment_onboarding_forward_button");
    private static final By TITLE = id("primaryTextView");

    public OnboardingScreen(AndroidDriver driver) {
        super(driver);
        visible(SKIP);
    }

    public String title() {
        return visible(TITLE).getText();
    }

    public OnboardingScreen next() {
        String previous = title();
        click(NEXT);
        wait.until(d -> d.findElements(TITLE).stream()
                .noneMatch(element -> element.isDisplayed() && previous.equals(element.getText())));
        visible(TITLE);
        return this;
    }

    public LanguagesScreen editLanguages() {
        click(id("addLanguageButton"));
        return new LanguagesScreen(android);
    }

    public HomeScreen skip() {
        click(SKIP);
        return new HomeScreen(android);
    }
}
