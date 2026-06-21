package com.pet.api.steps;

import com.pet.api.model.requests.LoginRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import io.qameta.allure.Step;

import static com.pet.api.spect.NoteListSpect.*;
import static io.restassured.RestAssured.given;

public class LoginSteps {
    @Step("Ответ при успешной авторизации")
    public AuthResponse successLogin(LoginRequest loginRequest) {
        return given()
                .spec(noteListRequest())
                .body(loginRequest)
                .when()
                .post("auth/login")
                .then().log().all()
                .spec(noteListResponse(200))
                .extract().as(AuthResponse.class);
    }

    @Step("Ответ при не успешной авторизации")
    public ErrorResponse failLogin(LoginRequest loginRequest, int code) {
        return given()
                .spec(noteListRequest())
                .body(loginRequest)
                .when()
                .post("auth/login")
                .then().log().all()
                .spec(noteListResponse(code))
                .extract().as(ErrorResponse.class);
    }
}
