package com.ticketing.ticketing_api.controller;

import com.ticketing.ticketing_api.dto.EventCreateDTO;
import com.ticketing.ticketing_api.dto.EventResponseDTO;
import com.ticketing.ticketing_api.dto.RevenueDTO;
import com.ticketing.ticketing_api.model.Event;
import com.ticketing.ticketing_api.service.EventService;
import com.ticketing.ticketing_api.service.OrganizerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    //POST /api/events
    // Create a new event Validate organizer + venue exist
    @PostMapping
    public ResponseEntity<EventResponseDTO> createEvent(
            @RequestBody EventCreateDTO dto) {
        EventResponseDTO response = eventService.createEvent(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    //GET /api/events
    // List all upcoming events Filter by status = UPCOMING
    @GetMapping
    public ResponseEntity<List<EventResponseDTO>> getUpcomingEvents() {
        List<EventResponseDTO> response = eventService.getUpcomingEvents();

        return ResponseEntity.ok(response);
    }

    // GET /api/events/{id} Get event details with ticket types
    //Include TicketType list in response
    @GetMapping("/{id}")
    public ResponseEntity<EventResponseDTO> getEvent(@PathVariable Long id) {
        EventResponseDTO response = eventService.getEventById(id);

        return ResponseEntity.ok(response);
    }
    // GET api/events/{id}/revenue
    //Get total revenue for an event Custom @Query required
    @GetMapping("/{id}/revenue")
    public ResponseEntity<RevenueDTO> getRevenue(@PathVariable Long id) {
        RevenueDTO response = eventService.getRevenue(id);

        return ResponseEntity.ok(response);
    }


}
