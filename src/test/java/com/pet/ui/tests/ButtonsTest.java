package com.pet.ui.tests;

import com.pet.ui.pages.ButtonsPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Elements")
@Story("Buttons")
@Owner("a.reshetov")
public class ButtonsTest extends BaseTest {
    @Test
    @DisplayName("Проверка сообщения после двойного нажатия кнопки")
    public void validDoubleClickButton() {
        ButtonsPage buttonsPage = new ButtonsPage().doubleClickButton();

        Assertions.assertTrue(buttonsPage.messageDoubleClickIsVisible());
        Assertions.assertEquals("You have done a double click", buttonsPage.getTextDoubleClickButtonMessage());
    }

    @Test
    @DisplayName("Проверка сообщения после нажати я правой кнопки")
    public void validRightClickButton() {
        ButtonsPage buttonsPage = new ButtonsPage().rightClickButton();

        Assertions.assertTrue(buttonsPage.messageRightClickIsVisible());
        Assertions.assertEquals("You have done a right click", buttonsPage.getTextRightClickButtonMessage());
    }

    @Test
    @DisplayName("Проверка сообщения после нажатия кнопки")
    public void validClickButton() {
        ButtonsPage buttonsPage = new ButtonsPage().clickButton();

        Assertions.assertTrue(buttonsPage.messageClickButtonIsVisible());
        Assertions.assertEquals("You have done a dynamic click", buttonsPage.getTextClickButtonMessage());
    }

    @Test
    @DisplayName("Проверить что сообщений нет если не нажимать кнопки")
    public void invalidDoubleClickButton() {
        ButtonsPage buttonsPage = new ButtonsPage();

        Assertions.assertFalse(buttonsPage.messageDoubleClickIsVisible());
        Assertions.assertFalse(buttonsPage.messageRightClickIsVisible());
        Assertions.assertFalse(buttonsPage.messageClickButtonIsVisible());
    }
}
