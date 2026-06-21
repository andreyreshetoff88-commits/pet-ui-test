package com.pet.api.data;

import com.github.javafaker.Faker;
import com.pet.api.model.requests.LoginRequest;
import com.pet.api.model.requests.RegisterUserRequest;

import java.util.UUID;

public class AuthData {
    public static final Faker faker = new Faker();

    public static RegisterUserRequest generateRegisterUserRequest() {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        String email = "test.user" + uniqueId + "@example.com";

        return RegisterUserRequest.builder()
                .displayName(faker.name().fullName())
                .email(email)
                .phoneNumber("+7999" + faker.number().digits(7))
                .password("1_TestPassword")
                .build();
    }

    public static LoginRequest generateLoginRequest() {
        return LoginRequest.builder()
                .email(faker.internet().emailAddress())
                .password("1_TestPassword")
                .build();
    }
}
