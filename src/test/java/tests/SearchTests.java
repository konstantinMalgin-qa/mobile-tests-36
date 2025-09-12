package tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.SearchScreen;
import static io.qameta.allure.Allure.step;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTests extends TestBase {

    private final SearchScreen searchScreen = new SearchScreen();

    @Tag("android")
    @Test
    void successfulSearchTest() {
        step("Type search", () -> {
            searchScreen.clickOnSearchButton();
            searchScreen.enterTextInSearchField("Appium");
        });
        step("Verify content found", () -> {
            assertTrue(searchScreen.isResultFound());
        });
    }

    @Tag("android")
    @Test
    void successfulHomeWorkTest() {
        step("Type search", () -> {
            searchScreen.clickOnSearchButton();
            searchScreen.enterTextInSearchField("UI");
        });
        step("Verify content found", () -> {
            assertTrue(searchScreen.isResultFound());
        });
    }
}