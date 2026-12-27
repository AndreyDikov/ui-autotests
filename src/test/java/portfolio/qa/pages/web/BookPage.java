package portfolio.qa.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import portfolio.qa.support.UiPage;

public final class BookPage extends UiPage {
    private static final By TITLE = By.cssSelector(".product_main h1");
    private static final By PRICE = By.cssSelector(".product_main .price_color");
    private static final By UPC = By.xpath("//th[normalize-space()='UPC']/following-sibling::td");
    private static final By CATEGORY = By.cssSelector(".breadcrumb li:nth-last-child(2) a");
    private static final By HOME = By.cssSelector(".breadcrumb li:first-child a");

    BookPage(WebDriver driver) {
        super(driver, "web.timeout");
        visible(TITLE);
    }

    public String title() { return visible(TITLE).getText(); }
    public String price() { return visible(PRICE).getText(); }
    public String upc() { return visible(UPC).getText(); }

    public CatalogPage openCategory() {
        click(CATEGORY);
        return new CatalogPage(driver);
    }

    public CatalogPage home() {
        click(HOME);
        return new CatalogPage(driver);
    }
}
