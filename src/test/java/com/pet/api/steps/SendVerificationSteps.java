package com.pet.api.steps;

import com.pet.api.model.response.ErrorResponse;
import io.qameta.allure.Step;

import java.util.Map;

import static com.pet.api.spect.NoteListSpect.*;
import static com.pet.config.Properties.PROP;
import static io.restassured.RestAssured.given;

public class SendVerificationSteps {
    @Step("Ответ при успешной отправке письма верификации")
    public Map<String, String> successSendVerificationEmail(String email) {
        return given()
                .spec(noteListRequest())
                .queryParam("email", email)
                .header("X-Test-Token", PROP.getTestApiToken())
                .when()
                .post("auth/send-verification")
                .then().log().all()
                .spec(noteListResponse(200))
                .extract().jsonPath().getMap("$");
    }

    @Step("Ответ при не успешной отправке письма верификации")
    public ErrorResponse failSendVerificationEmail(String email, int code) {
        return given()
                .spec(noteListRequest())
                .queryParam("email", email)
                .when()
                .post("auth/send-verification")
                .then().log().all()
                .spec(noteListResponse(code))
                .extract().as(ErrorResponse.class);
    }
}
