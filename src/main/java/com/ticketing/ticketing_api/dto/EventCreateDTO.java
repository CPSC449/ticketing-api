package com.ticketing.ticketing_api.dto;

import com.ticketing.ticketing_api.model.EventStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EventCreateDTO {
    private Long eventId;
    private String title;
    private String description;
    private LocalDateTime eventDate;
    private EventStatus status;

    private Long organizerId;
    private Long venueId;

    private List<TicketTypeDTO> ticketTypes;
}
