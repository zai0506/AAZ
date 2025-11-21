package com.aaz.dto;

import lombok.Data;

@Data
public class MemberResponse {
    private Long id;
    private Long userId;
    private String displayName;
    private Boolean isCreator;
}
