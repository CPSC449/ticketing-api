package com.ticketing.ticketing_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    // POST /api/bookings
    // Book a ticket See business logic requirements
    @PostMapping
    public int createBooking() { return 0; }


    // PUT api/bookings/{id}/cancel
    // Cancel a booking Restore ticket inventory
    @PutMapping("/{id}/cancel")
    public int cancelBooking(@PathVariable Long id) { return 0; }
}
