package com.pet.api.tests;

import com.pet.api.data.AuthData;
import com.pet.api.model.requests.RegisterUserRequest;
import com.pet.api.model.requests.VerifyCodeRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import com.pet.api.steps.MeSteps;
import com.pet.api.steps.RegisterSteps;
import com.pet.api.steps.SendVerificationSteps;
import com.pet.api.steps.VerifySteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.pet.config.Properties.PROP;

@Feature("Note List")
@Story("Тестирование верификации email")
@Owner("a.reshetov")
public class VerifyTest {
    private VerifySteps verifySteps;
    private RegisterSteps registerSteps;
    private SendVerificationSteps sendVerificationSteps;
    private MeSteps meSteps;

    @BeforeEach
    public void setUp() {
        verifySteps = new VerifySteps();
        registerSteps = new RegisterSteps();
        sendVerificationSteps = new SendVerificationSteps();
        meSteps = new MeSteps();
    }

    @Test
    @DisplayName("Успешная верификация")
    public void successVerifyTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        AuthResponse authResponse = registerSteps.successRegister(userRequest);

        sendVerificationSteps.successSendVerificationEmail(userRequest.getEmail());

        String response = verifySteps.successVerifyEmail(new VerifyCodeRequest(
                userRequest.getEmail(), PROP.getTestVerificationCode()
        ));

        Assertions.assertNotNull(response);
        Assertions.assertEquals("Email успешно подтверждён. Теперь вы можете войти в систему.", response);

        meSteps.successDeleteMe(authResponse.accessToken());
    }

    @Test
    @DisplayName("Неверный код подтверждения")
    public void invalidVerificationCodeTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        AuthResponse authResponse = registerSteps.successRegister(userRequest);

        sendVerificationSteps.successSendVerificationEmail(userRequest.getEmail());

        ErrorResponse response = verifySteps.failVerifyEmail(new VerifyCodeRequest(
                userRequest.getEmail(), "123455"
        ), 400);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("INVALID_VERIFICATION_CODE", response.code());
        Assertions.assertEquals("Invalid verification code for email: " + userRequest.getEmail(), response.message());

        meSteps.successDeleteMe(authResponse.accessToken());
    }

    @Test
    @DisplayName("Привышение колличество попыток")
    public void tooManyAttemptsTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();
        AuthResponse authResponse = registerSteps.successRegister(userRequest);

        sendVerificationSteps.successSendVerificationEmail(userRequest.getEmail());

        for (int i = 0; i < 5; i++) {
            verifySteps.failVerifyEmail(new VerifyCodeRequest(
                    userRequest.getEmail(), "123455"
            ), 400);
        }

        ErrorResponse response = verifySteps.failVerifyEmail(new VerifyCodeRequest(
                userRequest.getEmail(), "123455"
        ), 400);
        Assertions.assertNotNull(response);
        Assertions.assertEquals("INVALID_VERIFICATION_CODE", response.code());
        Assertions.assertEquals("Too many attempts for email: " + userRequest.getEmail(), response.message());

        meSteps.successDeleteMe(authResponse.accessToken());
    }

    @Test
    @DisplayName("Пользователь с таким email не найден")
    public void emailNotFoundTest() {
        RegisterUserRequest userRequest = AuthData.generateRegisterUserRequest();

        ErrorResponse response = verifySteps.failVerifyEmail(new VerifyCodeRequest(
                userRequest.getEmail(), "123455"
        ), 404);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("USER_NOT_FOUND", response.code());
    }
}
