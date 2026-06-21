package com.pet.api.tests;

import com.pet.api.data.AuthData;
import com.pet.api.model.requests.LoginRequest;
import com.pet.api.model.requests.RegisterUserRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import com.pet.api.steps.LoginSteps;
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
@Story("Тестирование авторизации")
@Owner("a.reshetov")
public class LoginTest {
    private LoginSteps loginSteps;
    private RegisterSteps registerSteps;
    private MeSteps meSteps;

    @BeforeEach
    public void setUp() {
        loginSteps = new LoginSteps();
        registerSteps = new RegisterSteps();
        meSteps = new MeSteps();
    }

    @Test
    @DisplayName("Успешная авторизация")
    public void successLoginTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        registerSteps.successRegister(userRequest);

        AuthResponse response = loginSteps.successLogin(new LoginRequest(userRequest.getEmail(), userRequest.getPassword()));

        Assertions.assertNotNull(response);
        Assertions.assertNotNull(response.accessToken());
        Assertions.assertNotNull(response.refreshToken());

        meSteps.successDeleteMe(response.accessToken());
    }

    @Test
    @DisplayName("Авторизация незарегистрированного пользователя")
    public void failNotRegisteredLoginTest() {
        LoginRequest loginRequest = AuthData.generateLoginRequest();
        ErrorResponse response = loginSteps.failLogin(loginRequest, 401);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("UNAUTHORIZED", response.code());
        Assertions.assertEquals("Invalid email or password", response.message());
    }
}
