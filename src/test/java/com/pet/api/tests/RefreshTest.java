package com.pet.api.tests;

import com.pet.api.data.AuthData;
import com.pet.api.model.requests.RefreshTokenRequest;
import com.pet.api.model.requests.RegisterUserRequest;
import com.pet.api.model.requests.VerifyCodeRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import com.pet.api.steps.*;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.pet.config.Properties.PROP;

@Feature("Note List")
@Story("Тестирование обновление токена")
@Owner("a.reshetov")
public class RefreshTest {
    private RefreshSteps refreshSteps;
    private RegisterSteps registerSteps;
    private SendVerificationSteps sendVerificationSteps;
    private VerifySteps verifySteps;
    private MeSteps meSteps;

    @BeforeEach
    public void setUp() {
        refreshSteps = new RefreshSteps();
        registerSteps = new RegisterSteps();
        sendVerificationSteps = new SendVerificationSteps();
        verifySteps = new VerifySteps();
        meSteps = new MeSteps();
    }

    @Test
    @DisplayName("Успешное обновление токена")
    public void successRefreshTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        AuthResponse authResponse = registerSteps.successRegister(userRequest);
        sendVerificationSteps.successSendVerificationEmail(userRequest.getEmail());
        verifySteps.successVerifyEmail(new VerifyCodeRequest(userRequest.getEmail(), PROP.getTestVerificationCode()));

        AuthResponse response = refreshSteps.successRefreshToken(new RefreshTokenRequest(authResponse.refreshToken()));

        Assertions.assertNotNull(response);
        Assertions.assertNotNull(response.accessToken());
        Assertions.assertNotNull(response.refreshToken());

        meSteps.successDeleteMe(response.accessToken());
    }

    @Test
    @DisplayName("Refresh token не валиден или отсутствует")
    public void invalidRefreshTokenTest() {
        ErrorResponse response = refreshSteps.failRefreshToken(new RefreshTokenRequest(""), 400);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("VALIDATION_FAILED", response.code());
    }

    @Test
    @DisplayName("Аккаунт не верефицирован")
    public void NotVerificationTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        AuthResponse authResponse = registerSteps.successRegister(userRequest);

        ErrorResponse response = refreshSteps.failRefreshToken(new RefreshTokenRequest(authResponse.refreshToken()), 403);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("ACCOUNT_NOT_VERIFIED", response.code());

        meSteps.successDeleteMe(authResponse.accessToken());
    }

    @Test
    @DisplayName("Refresh token не найден")
    public void refreshTokenNotFoundTest() {
        ErrorResponse response = refreshSteps.failRefreshToken(new RefreshTokenRequest("test_refresh_token"), 404);
        Assertions.assertNotNull(response);
        Assertions.assertEquals("USER_NOT_FOUND", response.code());
    }
}
