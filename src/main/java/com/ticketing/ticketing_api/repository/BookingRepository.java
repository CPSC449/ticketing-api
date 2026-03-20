package com.ticketing.ticketing_api.repository;

import com.ticketing.ticketing_api.model.Attendee;
import com.ticketing.ticketing_api.model.Booking;
import com.ticketing.ticketing_api.model.PaymentStatus;
import com.ticketing.ticketing_api.model.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByAttendeeAndTicketType(Attendee attendee, TicketType ticketType);

    @Query("""
            SELECT COALESCE(SUM(t.price), 0)
            FROM Booking b
            JOIN b.ticketType t
            WHERE t.event.eventId = :eventId
            AND b.paymentStatus = 'CONFIRMED'
    """)
    BigDecimal getTotalRevenueByEventId(@Param("eventId") Long eventId);

    List<Booking> findByAttendee_AttendeeId(Long attendeeId);

}
