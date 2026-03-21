package com.ticketing.ticketing_api.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrganizerResponseDTO {
    private Long organizerId;
    private String name;
    private String email;
    private String phone;
}