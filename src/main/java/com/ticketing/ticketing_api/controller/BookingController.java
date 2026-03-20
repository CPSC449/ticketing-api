package com.ticketing.ticketing_api.controller;

import com.ticketing.ticketing_api.dto.BookingRequestDTO;
import com.ticketing.ticketing_api.dto.BookingResponseDTO;
import com.ticketing.ticketing_api.service.AttendeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ticketing.ticketing_api.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;
    // POST /api/bookings
    // Book a ticket See business logic requirements
    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(@RequestBody BookingRequestDTO bookingRequest) {
        BookingResponseDTO newBooking = bookingService.bookTicket(bookingRequest);
        return ResponseEntity.status(201).body(newBooking);
    }

    // PUT api/bookings/{id}/cancel
    // Cancel a booking Restore ticket inventory
    @PutMapping("/{id}/cancel")
    public ResponseEntity<BookingResponseDTO> cancelBooking(@PathVariable Long id) {
        BookingResponseDTO updatedBooking = bookingService.cancelTicket(id);
        return ResponseEntity.status(200).body(updatedBooking);
    }
}
