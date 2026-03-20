package com.ticketing.ticketing_api.service;

import com.ticketing.ticketing_api.dto.BookingRequestDTO;
import com.ticketing.ticketing_api.dto.BookingResponseDTO;
import com.ticketing.ticketing_api.model.Attendee;
import com.ticketing.ticketing_api.model.Booking;
import com.ticketing.ticketing_api.model.PaymentStatus;
import com.ticketing.ticketing_api.model.TicketType;
import com.ticketing.ticketing_api.repository.AttendeeRepository;
import com.ticketing.ticketing_api.repository.BookingRepository;
import com.ticketing.ticketing_api.repository.TicketTypeRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
public class BookingService {

    @Autowired
    private AttendeeRepository attendeeRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TicketTypeRepository ticketTypeRepository;


    @Transactional
    public BookingResponseDTO bookTicket(BookingRequestDTO bookingRequestDTO) {

        TicketType ticketType = ticketTypeRepository.findById(bookingRequestDTO.getTicketTypeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Ticket type not found"
                )
        );

        if (ticketType.getQuantityAvailable() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Sorry, this ticket type is sold out."
            );

        }

        Attendee attendee = attendeeRepository.findById(bookingRequestDTO.getAttendeeId())
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Attendee not found"
                )
        );


        boolean alreadyBooked = bookingRepository
                .existsByAttendeeAndTicketType(attendee, ticketType);

        if (alreadyBooked) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "You have already booked this ticket type."
            );
        }

        ticketType.setQuantityAvailable(ticketType.getQuantityAvailable() - 1);

        Booking booking = new Booking();
        booking.setAttendee(attendee);
        booking.setTicketType(ticketType);
        booking.setPaymentStatus(PaymentStatus.PENDING);
        booking.setBookingReference("TEMP");
        booking = bookingRepository.save(booking);

        int year = LocalDateTime.now().getYear();
        String reference = String.format("TKT-%d-%05d", year, booking.getBookingId());
        booking.setBookingReference(reference);
        booking.setPaymentStatus(PaymentStatus.CONFIRMED);

        return getBookingResponseDTO(booking);
    }

    @Transactional
    public BookingResponseDTO cancelTicket(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Ticket type not found"
                    )
                );

        if (booking.getPaymentStatus() != PaymentStatus.CONFIRMED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only confirmed bookings can be cancelled"
            );
        }

        booking.setPaymentStatus(PaymentStatus.CANCELLED);
        booking = bookingRepository.save(booking);
        booking.getTicketType().setQuantityAvailable(booking.getTicketType().getQuantityAvailable() + 1);

        return getBookingResponseDTO(booking);
    }

    private static @NonNull BookingResponseDTO getBookingResponseDTO(Booking booking) {
        BookingResponseDTO bookingResponseDTO = new BookingResponseDTO();

        bookingResponseDTO.setReference(booking.getBookingReference());
        bookingResponseDTO.setBookingDate(booking.getBookingDate());
        bookingResponseDTO.setPaymentStatus(booking.getPaymentStatus());
        bookingResponseDTO.setAttendeeName(booking.getAttendee().getName());
        bookingResponseDTO.setEventTitle(booking.getTicketType().getEvent().getTitle());
        bookingResponseDTO.setTicketType(booking.getTicketType().getName());
        bookingResponseDTO.setPrice(booking.getTicketType().getPrice());
        return bookingResponseDTO;
    }

}
