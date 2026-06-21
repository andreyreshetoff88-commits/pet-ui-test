package com.pet.ui.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/**
 * Страница для работы с Web Tables
 */
public class WebTablesPage {
    private final ElementsCollection inputs = $$("input");
    private final ElementsCollection tr = $$("tbody tr");

    public WebTablesPage() {
        Selenide.open("/webtables");
        $("h1.text-center").shouldBe(visible).shouldHave(text("Web Tables"));
    }

    /**
     * Выбор отображаемого колличества строк в таблице
     *
     * @param count количемтво строк
     */
    @Step("Выбрать колличемтво отображаемых строк")
    public WebTablesPage changeCountRows(int count) {
        $("select.form-control").selectOptionByValue(String.valueOf(count));
        return this;
    }

    /**
     * Нажатие на кнопку добавления записи в таблицу
     */
    @Step("Нажать кнопку добавить запись")
    public WebTablesPage clickAddButton() {
        $("button#addNewRecordButton").click();
        $("div#registration-form-modal").shouldBe(visible).shouldHave(text("Registration Form"));
        return this;
    }

    /**
     * Нажатие на кнопку submit формы добавления записи
     */
    @Step("Нажать кнопку submit")
    public WebTablesPage clickSubmitButton() {
        $("button#submit").click();
        return this;
    }

    @Step("Проверить что форма не прошла валидацию")
    public boolean formAddIsNotValidate() {
        return $("form#userForm").is(cssClass("was-validated"));
    }

    /**
     * Ввод текста в элемент input
     *
     * @param value   текст для ввода
     * @param inputId id поля
     */
    @Step("Вводим \"{value}\" в поле \"{inputId}\"")
    public WebTablesPage enterValueInInput(String value, String inputId) {
        SelenideElement input = inputs.stream()
                .filter(el -> Objects.equals(el.getAttribute("id"), inputId))
                .findFirst().orElseThrow(() -> new AssertionError("Input not found"));
        input.setValue(value);
        return this;
    }

    /**
     * Вернуть колличество строк в таблице
     *
     * @return колличемтво строк
     */
    @Step("Вернуть колличество строк в таблице")
    public int countRows() {
        return tr.size();
    }

    /**
     * Редактировать запись
     *
     * @param row номер записи
     */
    @Step("Редактировать запись {row}")
    public WebTablesPage clickEditRecordButton(int row) {
        $("span#edit-record-" + row).click();
        $("div#registration-form-modal").shouldBe(visible).shouldHave(text("Registration Form"));
        return this;
    }

    /**
     * Удать запись
     *
     * @param row номер записи
     */
    @Step("Удалить запись {row}")
    public WebTablesPage clickDeleteRecordButton(int row) {
        $("span#delete-record-" + row).click();
        return this;
    }

    @Step("Проверить строку {row} что содержит {text}")
    public boolean checkRowText(int row, String text) {
        return tr.get(row).shouldBe(visible).$("td").getText().equals(text);
    }
}
