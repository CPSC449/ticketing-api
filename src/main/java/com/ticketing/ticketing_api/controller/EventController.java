package com.ticketing.ticketing_api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

    //POST /api/events
    // Create a new event Validate organizer + venue exist
    @PostMapping
    public int createEvent() { return 0; }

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
