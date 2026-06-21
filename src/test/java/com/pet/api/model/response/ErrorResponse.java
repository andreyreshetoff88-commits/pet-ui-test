package com.pet.api.model.response;

import java.util.List;

public record ErrorResponse(
        String code,
        String level,
        String message,
        List<ErrorDetail> details
) {
}
