package com.pet.ui.tests;

import com.pet.ui.pages.TextBoxPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@Feature("Elements")
@Story("Text Box")
@Owner("a.reshetov")
public class TextBoxTest extends BaseTest {
    @Test
    @DisplayName("Не успешный вход")
    public void enterInvalidEmailInInputUserEmail() {
        TextBoxPage textBoxPage = new TextBoxPage()
                .enterTextInInput("userEmail", "userEmail")
                .submitButtonClick();

        Assertions.assertThrows(AssertionError.class, () ->
                textBoxPage.checkAnswerParagraph("email"));
    }

    @ParameterizedTest
    @CsvSource({
            "userName , Vasya Pupkin, name",
            "userEmail, email@exampe.com, email"
    })
    @DisplayName("Данные ввели в input")
    public void enterTextInInputAndCheckAnswerField(String inputId, String inputText, String expectedAnswerField) {
        TextBoxPage textBoxPage = new TextBoxPage()
                .enterTextInInput(inputId, inputText)
                .submitButtonClick();
        String text = textBoxPage.checkAnswerParagraph(expectedAnswerField);
        String newText = text.substring(text.indexOf(":") + 1);
        Assertions.assertEquals(newText, inputText);
    }

    @ParameterizedTest
    @CsvSource({
            "userName, name",
            "userEmail, email"
    })
    @DisplayName("Данные не ввели в input")
    public void enterTextInInputAndCheckAnswerFieldIsUnVisible(String inputId, String expectedAnswerField) {
        TextBoxPage textBoxPage = new TextBoxPage()
                .enterTextInInput(inputId, "")
                .submitButtonClick();
        Assertions.assertThrows(AssertionError.class, () -> textBoxPage.checkAnswerParagraph(expectedAnswerField));
    }

    @ParameterizedTest
    @CsvSource({
            "currentAddress, Planet Earth",
            "permanentAddress, Russian Federation"
    })
    @DisplayName("Данные ввели в textarea")
    public void enterTextInTextAreaAndCheckAnswerField(String testAreaId, String inputText) {
        TextBoxPage textBoxPage = new TextBoxPage()
                .enterTextInTextArea(testAreaId, inputText)
                .submitButtonClick();
        String text = textBoxPage.checkAnswerParagraph(testAreaId);
        String newText = text.substring(text.indexOf(":") + 1);
        Assertions.assertEquals(newText, inputText);
    }

    @ParameterizedTest
    @CsvSource({
            "currentAddress",
            "permanentAddress"
    })
    @DisplayName("Данные не ввели в textarea")
    public void enterTextInTextAreaAndCheckAnswerFieldIsUnVisible(String testAreaId) {
        TextBoxPage textBoxPage = new TextBoxPage()
                .enterTextInTextArea(testAreaId, "")
                .submitButtonClick();
        Assertions.assertThrows(AssertionError.class, () -> textBoxPage.checkAnswerParagraph(testAreaId));
    }
}
