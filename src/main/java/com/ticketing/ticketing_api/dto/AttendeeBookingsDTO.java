package com.ticketing.ticketing_api.dto;

import lombok.Data;

import java.util.List;

@Data
public class AttendeeBookingsDTO {
    private List<BookingResponseDTO> bookings;
}
