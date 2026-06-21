package com.pet.api.tests;

import com.pet.api.data.AuthData;
import com.pet.api.model.requests.RegisterUserRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import com.pet.api.steps.MeSteps;
import com.pet.api.steps.RegisterSteps;
import com.pet.api.steps.SendVerificationSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

@Feature("Note List")
@Story("Тестирование отправки письма верификации")
@Owner("a.reshetov")
public class SendVerificationTest {
    private SendVerificationSteps sendVerificationSteps;
    private RegisterSteps registerSteps;
    private MeSteps meSteps;

    @BeforeEach
    public void setUp() {
        sendVerificationSteps = new SendVerificationSteps();
        registerSteps = new RegisterSteps();
        meSteps = new MeSteps();
    }

    @Test
    @DisplayName("Успешная отправка письма")
    public void successSendVerificationTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        AuthResponse authResponse = registerSteps.successRegister(userRequest);

        Map<String, String> response = sendVerificationSteps.successSendVerificationEmail(userRequest.getEmail());

        Assertions.assertNotNull(response);
        Assertions.assertEquals(
                "На ваш email отправлен код подтверждения. Код действителен 24 часа.",
                response.get("message")
        );

        meSteps.successDeleteMe(authResponse.accessToken());
    }

    @Test
    @DisplayName("Попытка отправки письма не зарегистрированному пользователю")
    public void failSendVerificationTest() {
        ErrorResponse response = sendVerificationSteps.failSendVerificationEmail("exampl@test.ru", 404);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("USER_NOT_FOUND", response.code());
    }
}
