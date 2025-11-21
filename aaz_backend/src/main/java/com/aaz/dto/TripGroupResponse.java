package com.aaz.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class TripGroupResponse {
    private Long id;
    private String tripCode;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private String baseCurrency;
    private String bulletin;
    private Long creatorId;
    private List<MemberResponse> members;
}
