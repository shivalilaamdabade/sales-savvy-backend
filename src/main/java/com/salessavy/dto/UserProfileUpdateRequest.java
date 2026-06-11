package com.salessavy.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserProfileUpdateRequest {
    private String name;
    private String email;
    private String currentPassword;
    private String newPassword;
}
