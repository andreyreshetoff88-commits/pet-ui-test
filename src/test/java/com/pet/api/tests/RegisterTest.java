package com.pet.api.tests;

import com.pet.api.data.AuthData;
import com.pet.api.model.requests.RegisterUserRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import com.pet.api.steps.MeSteps;
import com.pet.api.steps.RegisterSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Note List")
@Story("Тестирование регистрации")
@Owner("a.reshetov")
public class RegisterTest {
    private RegisterSteps registerSteps;
    private MeSteps meSteps;

    @BeforeEach
    public void setUp() {
        registerSteps = new RegisterSteps();
        meSteps = new MeSteps();
    }

    @Test
    @DisplayName("Успешная регистраци")
    public void successRegisterTest() {
        AuthResponse response = registerSteps.successRegister(AuthData.generateRegisterUserRequest());

        Assertions.assertNotNull(response);
        Assertions.assertNotNull(response.accessToken());
        Assertions.assertNotNull(response.refreshToken());

        meSteps.successDeleteMe(response.accessToken());
    }

    @Test
    @DisplayName("Регистрация с пустым именем")
    public void failRegisterDisplayNameIsBlankTest() {
        RegisterUserRequest registerUserRequest = AuthData.generateRegisterUserRequest();
        registerUserRequest.setDisplayName("");
        ErrorResponse errorResponse = registerSteps.failRegister(registerUserRequest, 400);

        Assertions.assertNotNull(errorResponse);
        Assertions.assertEquals("VALIDATION_FAILED", errorResponse.code());
        Assertions.assertEquals("Name is required", errorResponse.details().getFirst().message());
    }

    @Test
    @DisplayName("Рекистрация с невалидным email")
    public void failRegisterInvalidEmailTest() {
        RegisterUserRequest registerUserRequest = AuthData.generateRegisterUserRequest();
        registerUserRequest.setEmail("exampletest.ru");
        ErrorResponse errorResponse = registerSteps.failRegister(registerUserRequest, 400);

        Assertions.assertNotNull(errorResponse);
        Assertions.assertEquals("VALIDATION_FAILED", errorResponse.code());
        Assertions.assertEquals("Email should be valid", errorResponse.details().getFirst().message());
    }

    @Test
    @DisplayName("Регистрация с невалидным паролем")
    public void failRegisterInvalidPasswordTest() {
        RegisterUserRequest registerUserRequest = AuthData.generateRegisterUserRequest();
        registerUserRequest.setPassword("exampletest");
        ErrorResponse errorResponse = registerSteps.failRegister(registerUserRequest, 400);

        Assertions.assertNotNull(errorResponse);
        Assertions.assertEquals("VALIDATION_FAILED", errorResponse.code());
        Assertions.assertEquals(
                "Password must be at least 8 characters, contain uppercase, lowercase, digit and special character",
                errorResponse.details().getFirst().message()
        );
    }

    @Test
    @DisplayName("Пользователь с таким email уже зарегистрирован")
    public void failRegisterEmailAlreadyExistTest() {
        RegisterUserRequest registerUserRequest = AuthData.generateRegisterUserRequest();
        registerUserRequest.setEmail("andrey_reshetov_88@mail.ru");
        ErrorResponse errorResponse = registerSteps.failRegister(registerUserRequest, 409);

        Assertions.assertNotNull(errorResponse);
        Assertions.assertEquals("EMAIL_ALREADY_EXIST", errorResponse.code());
    }
}
