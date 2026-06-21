package com.pet.api.model.response;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String displayName,
        String email,
        String phoneNumber,
        boolean verified
) {
}
