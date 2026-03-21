package com.ticketing.ticketing_api.controller;

import com.ticketing.ticketing_api.dto.AttendeeBookingsDTO;
import com.ticketing.ticketing_api.dto.AttendeeResponseDTO;

import com.ticketing.ticketing_api.model.Attendee;
import com.ticketing.ticketing_api.model.Venue;
import com.ticketing.ticketing_api.service.AttendeeService;
import com.ticketing.ticketing_api.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendees")
public class AttendeeController {

    @Autowired
    private AttendeeService attendeeService;

    @Autowired
    private BookingService bookingService;

    // POST /api/attendees
    // Register a new attendee Email must be unique
    @PostMapping
    public ResponseEntity<AttendeeResponseDTO> createAttendee(@RequestBody Attendee attendee) {
        AttendeeResponseDTO newAttendee = attendeeService.createAttendee(attendee);
        return ResponseEntity.status(201).body(newAttendee);
    }

    // GET api/attendees/{id}/bookings
    //Get all bookings for an attendee Include event title in response
    @GetMapping("/{id}/bookings")
    public ResponseEntity<AttendeeBookingsDTO> getBookingsByAttendee(@PathVariable("id") Long attendeeId) {
        AttendeeBookingsDTO attendeeBookingsDTO = bookingService.getConfirmedEventsForAttendee(attendeeId);
        return ResponseEntity.status(200).body(attendeeBookingsDTO);
    }
}
