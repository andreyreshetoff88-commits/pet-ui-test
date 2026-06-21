package com.pet.api.spect;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static com.pet.config.Properties.PROP;

public class NoteListSpect {
    public static RequestSpecification noteListRequest() {
        return new RequestSpecBuilder()
                .setBaseUri(PROP.getNoteListUrl())
                .setContentType(ContentType.JSON)
                .build();
    }

    public static ResponseSpecification noteListResponse(int code) {
        return new ResponseSpecBuilder()
                .expectStatusCode(code).build();
    }
}
