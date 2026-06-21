package com.pet.api.steps;

import com.pet.api.model.response.ErrorResponse;
import com.pet.api.model.response.UserResponse;
import io.qameta.allure.Step;

import static com.pet.api.spect.NoteListSpect.noteListRequest;
import static com.pet.api.spect.NoteListSpect.noteListResponse;
import static io.restassured.RestAssured.given;

public class MeSteps {
    @Step("Данные пользователя успешно получены")
    public UserResponse successGetMe(String accessToken) {
        return given()
                .spec(noteListRequest())
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .get("auth/me")
                .then().log().all()
                .spec(noteListResponse(200))
                .extract().body().as(UserResponse.class);
    }

    @Step("Ошибка получения данных")
    public ErrorResponse failGetMe(String accessToken, int code) {
        return given()
                .spec(noteListRequest())
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .get("auth/me")
                .then().log().all()
                .spec(noteListResponse(code))
                .extract().body().as(ErrorResponse.class);
    }

    @Step("Успешное удаления пользователя")
    public String successDeleteMe(String accessToken) {
        return given()
                .spec(noteListRequest())
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .delete("auth/me")
                .then().log().all()
                .spec(noteListResponse(200))
                .extract().body().jsonPath().getString("message");
    }

    @Step("Ошибка удаления пользователя")
    public ErrorResponse failDeleteMe(String accessToken, int code) {
        return given()
                .spec(noteListRequest())
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .delete("auth/me")
                .then().log().all()
                .spec(noteListResponse(code))
                .extract().body().as(ErrorResponse.class);
    }
}
