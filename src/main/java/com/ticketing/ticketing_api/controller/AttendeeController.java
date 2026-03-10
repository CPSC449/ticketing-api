package com.ticketing.ticketing_api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendees")
public class AttendeeController {

    // POST /api/attendees
    // Register a new attendee Email must be unique
    @PostMapping
    public int createAttendee() { return 0; }

    // GET api/attendees/{id}/bookings
    //Get all bookings for an attendee Include event title in response
    @GetMapping("/{id}/bookings")
    public int getBookingsByAttendee(@PathVariable Long id) { return 0; }
}
