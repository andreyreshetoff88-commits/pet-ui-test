package com.pet.ui.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.util.Objects;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Станица для работы с Text Box
 */
public class TextBoxPage {
    private final ElementsCollection textInputs = $$("input");
    private final ElementsCollection textAreas = $$("textarea");
    private final ElementsCollection answerParagraph = $$("p");
    private final SelenideElement submitButton = $("button#submit");

    public TextBoxPage() {
        Selenide.open("/text-box");
        $("h1.text-center").shouldBe(visible).shouldHave(text("Text Box"));
    }

    /**
     * Ввод текста в элемент input
     *
     * @param inputId id элемента
     * @param text    текст для ввода в элемент
     */
    @Step("Вводим \"{text}\" в поле \"{inputId}\"")
    public TextBoxPage enterTextInInput(String inputId, String text) {
        SelenideElement input = textInputs.stream()
                .filter(el -> Objects.equals(el.getAttribute("id"), inputId))
                .findFirst().orElseThrow(() -> new AssertionError("Input not found"));
        input.setValue(text);
        return this;
    }

    /**
     * Ввод текста в элемент textarea
     *
     * @param textAreaId id элемента
     * @param text       текст для ввода в элемент
     */
    @Step("Вводим \"{text}\" в поле \"{textAreaId}\"")
    public TextBoxPage enterTextInTextArea(String textAreaId, String text) {
        SelenideElement textArea = textAreas.stream()
                .filter(el -> Objects.equals(el.getAttribute("id"), textAreaId))
                .findFirst().orElseThrow(() -> new AssertionError("Input not found"));
        textArea.setValue(text);
        return this;
    }

    /**
     * Нажатие на кнопку submit
     */
    @Step("Нажимаем на кнопку submit")
    public TextBoxPage submitButtonClick() {
        submitButton.scrollTo().click();
        return this;
    }

    /**
     * Проверка полей ответа
     *
     * @param answerParagraphId id поля
     */
    @Step("Проверяем что параграф отобразился")
    public String checkAnswerParagraph(String answerParagraphId) {
        SelenideElement paragraph = answerParagraph.stream()
                .filter(el -> Objects.equals(el.getAttribute("id"), answerParagraphId))
                .findFirst().orElseThrow(() -> new AssertionError("Input not found"));
        return paragraph.shouldBe(visible).getText();
    }
}
