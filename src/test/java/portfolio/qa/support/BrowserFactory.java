package portfolio.qa.support;

import java.util.List;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public final class BrowserFactory {
    private BrowserFactory() {}

    public static WebDriver create() {
        var arguments = List.of("--headless=new", "--window-size=1440,1000",
                "--no-first-run", "--disable-background-networking");
        String path = System.getProperty("ui.web.driver");
        return switch (Config.get("web.browser")) {
            case "edge" -> {
                if (path != null) System.setProperty("webdriver.edge.driver", path);
                var options = new EdgeOptions();
                options.addArguments(arguments);
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                yield new EdgeDriver(options);
            }
            case "chrome" -> {
                if (path != null) System.setProperty("webdriver.chrome.driver", path);
                var options = new ChromeOptions();
                options.addArguments(arguments);
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                yield new ChromeDriver(options);
            }
            default -> throw new IllegalArgumentException("Choose edge or chrome");
        };
    }
}
