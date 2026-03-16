package com.ticketing.ticketing_api.dto;

import com.ticketing.ticketing_api.model.EventStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventDTO {
    private Long eventId;
    private String title;
    private String description;
    private LocalDateTime eventDate;
    private EventStatus status;

    private String organizerName;
    private String venueName;

}
