package com.ticketing.ticketing_api.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    // POST /api/venues
    // Create a new venue Return 201 Created
    @PostMapping
    public int createVenue() { return 0; }

}
