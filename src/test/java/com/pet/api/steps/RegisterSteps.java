package com.pet.api.steps;

import com.pet.api.model.requests.RegisterUserRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import io.qameta.allure.Step;

import static com.pet.api.spect.NoteListSpect.*;
import static io.restassured.RestAssured.given;

public class RegisterSteps {
    @Step("Ответ при успешной регистрации нового пользователя")
    public AuthResponse successRegister(RegisterUserRequest userRequest) {
        return given()
                .spec(noteListRequest())
                .body(userRequest)
                .when()
                .post("auth/register")
                .then().log().all()
                .spec(noteListResponse(201))
                .extract().as(AuthResponse.class);
    }

    @Step("Ответ при не успешной регистрации нового пользователя")
    public ErrorResponse failRegister(RegisterUserRequest userRequest, int code) {
        return given()
                .spec(noteListRequest())
                .body(userRequest)
                .when()
                .post("auth/register")
                .then().log().all()
                .spec(noteListResponse(code))
                .extract().as(ErrorResponse.class);
    }
}
