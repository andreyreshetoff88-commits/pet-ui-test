package com.pet.api.model.response;

public record ErrorDetail(
        String field,
        String message
) {
}
