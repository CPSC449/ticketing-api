package com.ticketing.ticketing_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {

    // POST /api/organizers Create a new organizer Return 201 Created
    @PostMapping
    public int createOrganizer() { return 0; }
}
