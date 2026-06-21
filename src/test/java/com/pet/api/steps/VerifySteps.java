package com.pet.api.steps;

import com.pet.api.model.requests.VerifyCodeRequest;
import com.pet.api.model.response.ErrorResponse;
import io.qameta.allure.Step;

import static com.pet.api.spect.NoteListSpect.*;
import static io.restassured.RestAssured.given;

public class VerifySteps {
    @Step("Успешная верификация")
    public String successVerifyEmail(VerifyCodeRequest verifyCodeRequest) {
        return given()
                .spec(noteListRequest())
                .body(verifyCodeRequest)
                .post("auth/verify")
                .then().log().all()
                .spec(noteListResponse(200))
                .extract().body().jsonPath().getString("message");
    }

    @Step("Не успешная верификация")
    public ErrorResponse failVerifyEmail(VerifyCodeRequest verifyCodeRequest, int code) {
        return given()
                .spec(noteListRequest())
                .body(verifyCodeRequest)
                .post("auth/verify")
                .then().log().all()
                .spec(noteListResponse(code))
                .extract().body().as(ErrorResponse.class);
    }
}
