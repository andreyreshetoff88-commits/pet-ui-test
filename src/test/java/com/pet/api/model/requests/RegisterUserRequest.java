package com.pet.api.model.requests;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class RegisterUserRequest {
    private String displayName;
    private String phoneNumber;
    private String email;
    private String password;
}
