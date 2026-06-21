package com.pet.api.steps;

import com.pet.api.model.requests.RefreshTokenRequest;
import com.pet.api.model.response.AuthResponse;
import com.pet.api.model.response.ErrorResponse;
import io.qameta.allure.Step;

import static com.pet.api.spect.NoteListSpect.*;
import static io.restassured.RestAssured.given;

public class RefreshSteps {
    @Step("Ответ при успешном запросе")
    public AuthResponse successRefreshToken(RefreshTokenRequest refreshToken) {
        return given()
                .spec(noteListRequest())
                .body(refreshToken)
                .post("auth/refresh")
                .then().log().all()
                .spec(noteListResponse(200))
                .extract().body().as(AuthResponse.class);
    }

    @Step("Ответ при не успешном запросе")
    public ErrorResponse failRefreshToken(RefreshTokenRequest refreshToken, int code) {
        return given()
                .spec(noteListRequest())
                .body(refreshToken)
                .post("auth/refresh")
                .then().log().all()
                .spec(noteListResponse(code))
                .extract().body().as(ErrorResponse.class);
    }
}
