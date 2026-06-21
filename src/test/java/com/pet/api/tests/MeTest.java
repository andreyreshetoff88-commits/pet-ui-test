package com.pet.api.tests;

import com.pet.api.data.AuthData;
import com.pet.api.model.requests.RegisterUserRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import com.pet.api.model.response.UserResponse;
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
@Story("Тестирование работы с данными пользователя")
@Owner("a.reshetov")
public class MeTest {
    private MeSteps meSteps;
    private RegisterSteps registerSteps;

    @BeforeEach
    public void setUp() {
        meSteps = new MeSteps();
        registerSteps = new RegisterSteps();
    }

    @Test
    @DisplayName("Успешное получение данных пользователя")
    public void successGetMeTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        AuthResponse authResponse = registerSteps.successRegister(userRequest);

        UserResponse response = meSteps.successGetMe(authResponse.accessToken());

        Assertions.assertNotNull(response);
        Assertions.assertEquals(response.email(), userRequest.getEmail());

        meSteps.successDeleteMe(authResponse.accessToken());
    }

    @Test
    @DisplayName("Access token отсутствует или не валиден")
    public void accessTokenIsRequiredGetMeTest() {
        ErrorResponse response = meSteps.failGetMe("", 401);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("UNAUTHORIZED", response.code());
    }

    @Test
    @DisplayName("Успешное удаление данных пользователя")
    public void successDeleteMeTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        AuthResponse authResponse = registerSteps.successRegister(userRequest);

        String response = meSteps.successDeleteMe(authResponse.accessToken());
        Assertions.assertNotNull(response);
        Assertions.assertEquals("Пользователь успешно удален", response);
    }

    @Test
    @DisplayName("Access token отсутствует или не валиден")
    public void accessTokenIsRequiredDeleteMeTest() {
        ErrorResponse response = meSteps.failDeleteMe("", 401);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("UNAUTHORIZED", response.code());
    }
}
