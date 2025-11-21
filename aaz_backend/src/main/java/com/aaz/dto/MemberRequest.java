package com.aaz.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MemberRequest {
    @NotBlank
    private String displayName;
    
    private Long userId; // Optional, if adding a registered user by ID
    private String email; // Optional, if adding by email
}
