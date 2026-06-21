package com.pet.api.model.response;

public record AuthResponse(
        String accessToken,
        String refreshToken
) {
}
