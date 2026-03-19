package com.ticketing.ticketing_api.repository;

import com.ticketing.ticketing_api.model.Attendee;
import com.ticketing.ticketing_api.model.Booking;
import com.ticketing.ticketing_api.model.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByAttendeeAndTicketType(Attendee attendee, TicketType ticketType);
}
