package ru.yandex.market.pages.components;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

public class CatalogMenu {

    // Кнопка "Каталог"
    private final SelenideElement catalogButton = $x("//button[.//span[text()='Каталог']]");

    // Кнопка выбора категории
    public ElementsCollection categories() {
        return $$("[data-auto='catalog-content'] > li > a");
    }

    // Название выбранной категории
    public SelenideElement rightPanelTitle(int index) {
        return $$("div[role='heading'][data-zone-name='block'] > a").get(index);
    }


    @Step("Развернуть каталог")
    public CatalogMenu open() {
        catalogButton.click();
        $("[data-auto='catalog-content']").shouldBe(visible);
        return this;
    }


    @Step("Закрыть попап авторизации, если он появился")
    public CatalogMenu closeAuthPopupIfAppears() {

        SelenideElement popup = $("[data-zone-name='authAgitationPopup']");

        if (popup.isDisplayed()) {
            popup.$("button[aria-label='Закрыть']").click();
            popup.should(com.codeborne.selenide.Condition.disappear);
        }
        return this;
    }

}
