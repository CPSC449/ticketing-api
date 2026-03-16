package com.ticketing.ticketing_api.controller;

import com.ticketing.ticketing_api.model.Event;
import com.ticketing.ticketing_api.service.EventService;
import com.ticketing.ticketing_api.service.OrganizerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    //POST /api/events
    // Create a new event Validate organizer + venue exist
    @PostMapping
    public ResponseEntity<Event> createEvent(
            @RequestBody Event event,
            @RequestParam Long organizerId,
            @RequestParam Long venueId) {
        Event newEvent = eventService.createEvent(event, organizerId, venueId);
        return ResponseEntity.status(201).body(newEvent);
    }

    //GET /api/events
    // List all upcoming events Filter by status = UPCOMING
    @GetMapping
    public int getAllEvent() { return 0; }

    // GET /api/events/{id} Get event details with ticket types
    //Include TicketType list in response
    @GetMapping("/{id}")
    public int getEvent(@PathVariable Long id) { return 0; }

    // GET api/events/{id}/revenue
    //Get total revenue for an event Custom @Query required
    @GetMapping("/{id}/revenue")
    public int getRevenue(@PathVariable Long id) { return 0; }


}
