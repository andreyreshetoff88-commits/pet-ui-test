package com.pet.ui.tests;

import com.pet.ui.pages.WebTablesPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Elements")
@Story("Web Form")
@Owner("a.reshetov")
public class WebTablesTest extends BaseTest {
    @Test
    @DisplayName("Успешное добавление записи в таблицу")
    public void successAddRecord() {
        WebTablesPage webTablesPage = new WebTablesPage();

        int oldCount = webTablesPage.countRows();

        webTablesPage.clickAddButton()
                .enterValueInInput("Вася", "firstName")
                .enterValueInInput("Пупкин", "lastName")
                .enterValueInInput("name@example.com", "userEmail")
                .enterValueInInput("36", "age")
                .enterValueInInput("1000", "salary")
                .enterValueInInput("Legal", "department")
                .clickSubmitButton();

        Assertions.assertFalse(webTablesPage.formAddIsNotValidate());
        Assertions.assertEquals(oldCount + 1, webTablesPage.countRows());
    }

    @Test
    @DisplayName("Не успешное добавление записи не заполнив все поля")
    public void noFillAllFieldsAddRecord() {
        WebTablesPage webTablesPage = new WebTablesPage();

        webTablesPage.clickAddButton()
                .enterValueInInput("Вася", "firstName")
                .enterValueInInput("Пупкин", "lastName")
                .enterValueInInput("name@example.com", "userEmail")
                .enterValueInInput("36", "age")
                .enterValueInInput("1000", "salary")
                .clickSubmitButton();

        Assertions.assertTrue(webTablesPage.formAddIsNotValidate());
    }

    @Test
    @DisplayName("Не успешное добавление записи указав не правильный email")
    public void invalidEmailAddRecord() {
        WebTablesPage webTablesPage = new WebTablesPage();

        webTablesPage.clickAddButton()
                .enterValueInInput("Вася", "firstName")
                .enterValueInInput("Пупкин", "lastName")
                .enterValueInInput("nameexample.com", "userEmail")
                .enterValueInInput("36", "age")
                .enterValueInInput("1000", "salary")
                .enterValueInInput("Legal", "department")
                .clickSubmitButton();

        Assertions.assertTrue(webTablesPage.formAddIsNotValidate());
    }

    @Test
    @DisplayName("Не успешное добавление записи указав не правильный возраст")
    public void invalidAgeAddRecord() {
        WebTablesPage webTablesPage = new WebTablesPage();

        webTablesPage.clickAddButton()
                .enterValueInInput("Вася", "firstName")
                .enterValueInInput("Пупкин", "lastName")
                .enterValueInInput("name@example.com", "userEmail")
                .enterValueInInput("thirty six", "age")
                .enterValueInInput("1000", "salary")
                .enterValueInInput("Legal", "department")
                .clickSubmitButton();

        Assertions.assertTrue(webTablesPage.formAddIsNotValidate());
    }

    @Test
    @DisplayName("Не успешное добавление записи указав не правильную зарплату")
    public void invalidSalaryAddRecord() {
        WebTablesPage webTablesPage = new WebTablesPage();

        webTablesPage.clickAddButton()
                .enterValueInInput("Вася", "firstName")
                .enterValueInInput("Пупкин", "lastName")
                .enterValueInInput("name@example.com", "userEmail")
                .enterValueInInput("36", "age")
                .enterValueInInput("one thousand", "salary")
                .enterValueInInput("Legal", "department")
                .clickSubmitButton();

        Assertions.assertTrue(webTablesPage.formAddIsNotValidate());
    }

    @Test
    @DisplayName("Успешное редактирование записи")
    public void successEditRecord() {
        WebTablesPage webTablesPage = new WebTablesPage();

        webTablesPage.clickEditRecordButton(3);

        webTablesPage.enterValueInInput("Вася", "firstName").clickSubmitButton();
        Assertions.assertFalse(webTablesPage.formAddIsNotValidate());

        Assertions.assertTrue(webTablesPage.checkRowText(2, "Вася"));
    }

    @Test
    @DisplayName("Успешное удаление записи")
    public void successDeleteRecord() {
        WebTablesPage webTablesPage = new WebTablesPage();

        int oldCount = webTablesPage.countRows();

        webTablesPage.clickDeleteRecordButton(3);

        Assertions.assertNotEquals(oldCount, webTablesPage.countRows());
    }

    @Test
    @DisplayName("Изменение колличества отображаемых записей")
    public void changeCountRecord() {
        WebTablesPage webTablesPage = new WebTablesPage();

        for (int i = 0; i <= 20; i++) {
            webTablesPage.clickAddButton()
                    .enterValueInInput("Вася", "firstName")
                    .enterValueInInput("Пупкин", "lastName")
                    .enterValueInInput("name@example.com", "userEmail")
                    .enterValueInInput("36", "age")
                    .enterValueInInput("1000", "salary")
                    .enterValueInInput("Legal", "department")
                    .clickSubmitButton();
        }

        Assertions.assertEquals(10, webTablesPage.countRows());

        webTablesPage.changeCountRows(20);

        Assertions.assertEquals(20, webTablesPage.countRows());
    }
}
