package ru.yandex.market.tests.ui;

import com.codeborne.selenide.ElementsCollection;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.market.annotations.UiTest;
import ru.yandex.market.pages.MainPage;
import ru.yandex.market.pages.components.CatalogMenu;
import ru.yandex.market.tests.BaseTest;


@UiTest
@Feature("Каталог")
@DisplayName("Каталог товаров")
class ProductCatalogTest extends BaseTest {

    @Test
    @DisplayName("При наведении на каждую категорию справа открывается её название")
    void checkAllCategoriesAndTitles() {
        new MainPage().open();
        CatalogMenu catalog = new CatalogMenu().open();

        // все категории из левого меню
        ElementsCollection categories = catalog.categories();

        int count = categories.size() - 3;

        for (int i = 0; i < count; i++) {

            catalog.closeAuthPopupIfAppears();

            String categoryName = categories.get(i).getText().trim();

            categories.get(i).hover();

            catalog.rightPanelTitle(i)
                    .shouldHave(com.codeborne.selenide.Condition.exactText(categoryName));
        }
    }
}
