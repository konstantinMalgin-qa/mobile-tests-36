package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static io.appium.java_client.AppiumBy.accessibilityId;
import static io.appium.java_client.AppiumBy.id;

public class SearchScreen {

    private SelenideElement
            searchButtonLocator = $(accessibilityId("Search Wikipedia")),
            searchInputFieldLocator = $(id("org.wikipedia.alpha:id/search_src_text"));

    public SearchScreen clickOnSearchButton() {

        searchButtonLocator.shouldBe(visible).click();
        return this;
    }
    public SearchScreen enterTextInSearchField(String text) {
        searchInputFieldLocator.val(text);
        return this;
    }
    public boolean isResultFound() {
        return $$(id("org.wikipedia.alpha:id/page_list_item_title")).size() > 0;
    }
}