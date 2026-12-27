package portfolio.qa.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import portfolio.qa.pages.mobile.OnboardingScreen;
import portfolio.qa.support.Config;

import static org.testng.Assert.*;

public class WikipediaTest {
    private AndroidDriver driver;
    private OnboardingScreen onboarding;

    @BeforeMethod
    public void launch() throws MalformedURLException {
        var options = new UiAutomator2Options()
                .setUdid(Config.get("mobile.udid"))
                .setDeviceName("Android")
                .setAppPackage(Config.get("mobile.package"))
                .setAppActivity(Config.get("mobile.activity"))
                .setAppWaitActivity("org.wikipedia.main.MainActivity,org.wikipedia.onboarding.InitialOnboardingActivity")
                .setAutoGrantPermissions(true)
                .setNoReset(false);
        driver = new AndroidDriver(URI.create(Config.get("mobile.server")).toURL(), options);
        onboarding = new OnboardingScreen(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void close(ITestResult test) throws Exception {
        if (driver == null) return;
        try {
            if (!test.isSuccess() && Boolean.getBoolean("ui.mobile.diagnostics")) {
                var dir = Files.createDirectories(Path.of("build", "diagnostics"));
                Files.writeString(dir.resolve(test.getName() + ".xml"), driver.getPageSource());
            }
        } finally {
            driver.quit();
            driver = null;
        }
    }

    @Test
    public void welcomeGuideDescribesExploreAndReadingLists() {
        assertTrue(onboarding.title().contains("The Free Encyclopedia"));
        assertEquals(onboarding.next().title(), "New ways to explore");
        assertEquals(onboarding.next().title(), "Reading lists with sync");
    }

    @Test
    public void skipOpensHomeWithSearch() {
        assertEquals(onboarding.skip().searchPrompt(), "Search Wikipedia");
    }

    @Test
    public void clearingQueryKeepsSearchOpen() {
        var search = onboarding.skip().openSearch().enter("Mars");
        assertEquals(search.query(), "Mars");
        assertTrue(search.clear(), "Search input should stay open after clearing");
        assertNotEquals(search.query(), "Mars");
    }

    @Test
    public void addsFrenchToWikipediaLanguages() {
        var languages = onboarding.editLanguages();
        assertEquals(languages.selectedCodes(), List.of("EN"));
        languages.addFrench();
        assertEquals(languages.selectedCodes(), List.of("EN", "FR"));
    }

    @Test
    public void opensMarsFromSearchResults() {
        var article = onboarding.skip().openSearch().enter("Mars").openResult("Mars");
        assertEquals(article.heading(), "Mars");
    }
}
