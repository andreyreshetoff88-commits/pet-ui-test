package com.pet.ui.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Страница для работы с Buttons
 */
public class ButtonsPage {
    public ButtonsPage() {
        Selenide.open("/buttons");
        $("h1.text-center").shouldBe(visible).shouldHave(text("Buttons"));
    }

    @Step("Двойной клик по кнопке")
    public ButtonsPage doubleClickButton() {
        $("button#doubleClickBtn").shouldBe(visible).doubleClick();
        return this;
    }

    @Step("Клик правой кнопкой мыши по кнопке")
    public ButtonsPage rightClickButton() {
        $("button#rightClickBtn").shouldBe(visible).contextClick();
        return this;
    }

    @Step("Клик по кнопке")
    public ButtonsPage clickButton() {
        SelenideElement button = $$("button").stream()
                .filter(btn -> btn.getText().equals("Click Me")).findFirst().get();
        button.shouldBe(visible).click();
        return this;
    }

    @Step("Проверить, что сообщение о двойном нажатии видно")
    public boolean messageDoubleClickIsVisible() {
        return $("p#doubleClickMessage").is(visible);
    }

    @Step("Вернуть сообщения о двойном нажатии")
    public String getTextDoubleClickButtonMessage() {
        return $("p#doubleClickMessage").getText();
    }

    @Step("Проверить, что сообщение о нажатии правой кнопкой видно")
    public boolean messageRightClickIsVisible() {
        return $("p#rightClickMessage").is(visible);
    }

    @Step("Вернуть сообщение о нажатии правой кнопкой")
    public String getTextRightClickButtonMessage() {
        return $("p#rightClickMessage").getText();
    }

    @Step("Проверить, что сообшение о нажатии кнопки видно")
    public boolean messageClickButtonIsVisible() {
        return $("p#dynamicClickMessage").is(visible);
    }

    @Step("Вернуть сообщение о нажатии кнопки")
    public String getTextClickButtonMessage() {
        return $("p#dynamicClickMessage").getText();
    }
}
