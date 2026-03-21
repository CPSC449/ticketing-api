package com.ticketing.ticketing_api.service;

import com.ticketing.ticketing_api.dto.AttendeeResponseDTO;
import com.ticketing.ticketing_api.model.Attendee;
import com.ticketing.ticketing_api.model.PaymentStatus;
import com.ticketing.ticketing_api.repository.AttendeeRepository;
import com.ticketing.ticketing_api.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AttendeeService {
    @Autowired
    private AttendeeRepository attendeeRepository;

    // Create attendee
    @Transactional
    public AttendeeResponseDTO createAttendee(Attendee attendee) {

        if (attendeeRepository.existsByEmail(attendee.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email already exists"
            );
        } else {
            attendeeRepository.save(attendee);
            return new AttendeeResponseDTO(
                    attendee.getAttendeeId(),
                    attendee.getName(),
                    attendee.getEmail()
            );
        }
    }

}
