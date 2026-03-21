package com.ticketing.ticketing_api.dto;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VenueResponseDTO {
    private Long venueId;
    private String name;
    private String address;
    private String city;
    private Integer totalCapacity;
}