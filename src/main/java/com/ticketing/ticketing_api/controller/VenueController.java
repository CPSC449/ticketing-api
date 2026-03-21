package com.ticketing.ticketing_api.controller;

import com.ticketing.ticketing_api.dto.VenueResponseDTO;
import com.ticketing.ticketing_api.model.Venue;
import com.ticketing.ticketing_api.service.VenueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/venues")
public class VenueController {
    @Autowired
    private VenueService venueService;

    // POST /api/venues
    // Create a new venue Return 201 Created
    @PostMapping
    public ResponseEntity<VenueResponseDTO> createVenue(@RequestBody Venue venue) {
        VenueResponseDTO newVenue = venueService.createVenue(venue);
        return ResponseEntity.status(201).body(newVenue);

    }

}
