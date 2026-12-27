package portfolio.qa.tests.web;

import java.util.HashSet;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import portfolio.qa.pages.web.CatalogPage;
import portfolio.qa.support.BrowserFactory;

import static org.testng.Assert.*;

public class CatalogTest {
    private WebDriver driver;
    private CatalogPage catalog;

    @BeforeMethod
    public void start() {
        driver = BrowserFactory.create();
        catalog = CatalogPage.open(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void stop() {
        if (driver != null) driver.quit();
    }

    @Test
    public void homeListsTwentyDistinctBooks() {
        assertEquals(catalog.heading(), "All products");
        assertEquals(catalog.total(), 1000);
        var titles = catalog.titles();
        assertEquals(titles.size(), 20);
        assertEquals(new HashSet<>(titles).size(), 20, "Duplicate titles on the first page");
        assertEquals(titles.get(0), "A Light in the Attic");
    }

    @DataProvider
    public Object[][] categories() {
        return new Object[][] {
            {"Travel", 11, "It's Only the Himalayas"},
            {"Mystery", 32, "Sharp Objects"}
        };
    }

    @Test(dataProvider = "categories")
    public void filtersBooksByCategory(String name, int total, String first) {
        var filtered = catalog.category(name);
        assertEquals(filtered.heading(), name);
        assertEquals(filtered.total(), total);
        var titles = filtered.titles();
        assertEquals(titles.size(), Math.min(total, 20));
        assertEquals(titles.get(0), first);
    }

    @Test
    public void nextAndPreviousRestoreTheOriginalOrder() {
        var original = catalog.titles();
        var second = catalog.next();
        assertEquals(second.pageNumber(), "Page 2 of 50");
        assertEquals(second.titles().size(), 20);
        assertTrue(java.util.Collections.disjoint(original, second.titles()), "Repeated books");
        var first = second.previous();
        assertEquals(first.pageNumber(), "Page 1 of 50");
        assertEquals(first.titles(), original);
    }

    @Test
    public void bookDetailsMatchTheCatalog() {
        String title = catalog.titles().get(0);
        String price = catalog.firstPrice();
        var book = catalog.openFirstBook();
        assertEquals(book.title(), title);
        assertEquals(book.price(), price);
        assertEquals(book.price(), "£51.77");
        assertEquals(book.upc(), "a897fe39b1053632");
    }

    @Test
    public void categoryBreadcrumbLeadsToPoetry() {
        var poetry = catalog.openFirstBook().openCategory();
        assertEquals(poetry.heading(), "Poetry");
        assertTrue(poetry.titles().contains("A Light in the Attic"));
    }

    @Test
    public void homeBreadcrumbRestoresFullCatalog() {
        var home = catalog.category("Travel").openFirstBook().home();
        assertEquals(home.heading(), "All products");
        assertEquals(home.total(), 1000);
        assertEquals(home.pageNumber(), "Page 1 of 50");
    }
}
