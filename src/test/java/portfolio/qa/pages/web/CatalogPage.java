package portfolio.qa.pages.web;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import portfolio.qa.support.Config;
import portfolio.qa.support.UiPage;

public final class CatalogPage extends UiPage {
    private static final By HEADING = By.cssSelector(".page-header h1");
    private static final By BOOKS = By.cssSelector(".product_pod h3 a");
    private static final By TOTAL = By.cssSelector("form.form-horizontal strong:first-of-type");
    private static final By CURRENT = By.cssSelector(".pager .current");
    private static final By NEXT = By.cssSelector(".pager .next a");
    private static final By PREVIOUS = By.cssSelector(".pager .previous a");

    CatalogPage(WebDriver driver) {
        super(driver, "web.timeout");
        visible(HEADING);
    }

    public static CatalogPage open(WebDriver driver) {
        driver.get(Config.get("web.url"));
        return new CatalogPage(driver);
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public int total() {
        return Integer.parseInt(visible(TOTAL).getText());
    }

    public List<String> titles() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(BOOKS))
                .stream().map(link -> link.getDomAttribute("title")).toList();
    }

    public String pageNumber() {
        return visible(CURRENT).getText();
    }

    public CatalogPage category(String name) {
        return navigate(By.linkText(name));
    }

    public CatalogPage next() {
        return navigate(NEXT);
    }

    public CatalogPage previous() {
        return navigate(PREVIOUS);
    }

    private CatalogPage navigate(By link) {
        var oldHeading = visible(HEADING);
        click(link);
        wait.until(ExpectedConditions.stalenessOf(oldHeading));
        return new CatalogPage(driver);
    }

    public String firstPrice() {
        return visible(By.cssSelector(".product_pod .price_color")).getText();
    }

    public BookPage openFirstBook() {
        click(BOOKS);
        return new BookPage(driver);
    }
}
