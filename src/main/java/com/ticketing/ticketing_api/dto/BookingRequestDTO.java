package com.ticketing.ticketing_api.dto;

import com.ticketing.ticketing_api.model.PaymentStatus;
import lombok.Data;

@Data
public class BookingRequestDTO {
    private Long attendeeId;
    private Long ticketTypeId;
}
