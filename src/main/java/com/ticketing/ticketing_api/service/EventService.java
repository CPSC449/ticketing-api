package com.ticketing.ticketing_api.service;


import com.ticketing.ticketing_api.dto.EventCreateDTO;
import com.ticketing.ticketing_api.dto.EventResponseDTO;
import com.ticketing.ticketing_api.dto.TicketTypeDTO;
import com.ticketing.ticketing_api.model.Event;
import com.ticketing.ticketing_api.model.EventStatus;
import com.ticketing.ticketing_api.model.Organizer;
import com.ticketing.ticketing_api.model.Venue;
import com.ticketing.ticketing_api.repository.EventRepository;
import com.ticketing.ticketing_api.repository.OrganizerRepository;
import com.ticketing.ticketing_api.repository.VenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepo;

    @Autowired
    private OrganizerRepository organizerRepo;

    @Autowired
    private VenueRepository venueRepo;

    // Create an event
    @Transactional
    public EventResponseDTO createEvent(EventCreateDTO dto) {

        Organizer organizer = organizerRepo.findById(dto.getOrganizerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Organizer not found: " + dto.getOrganizerId()));

        Venue venue = venueRepo.findById(dto.getVenueId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Venue not found: " + dto.getVenueId()));

        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setEventDate(dto.getEventDate());
        event.setStatus(dto.getStatus());

        event.setOrganizer(organizer);
        event.setVenue(venue);

        Event savedEvent = eventRepo.save(event);

        return convertToDTO(savedEvent);
    }

    public List<EventResponseDTO> getUpcomingEvents() {

        List<Event> events = eventRepo.findByStatus(EventStatus.UPCOMING);

        return events.stream()
                .map(this::convertToDTO)
                .toList();
    }

    public EventResponseDTO getEventById(Long eventId) {
        Event event = eventRepo.findById(eventId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found: " + eventId));

        return convertToDTO(event);
    }

    private EventResponseDTO convertToDTO(Event event) {

        List<TicketTypeDTO> ticketDTOs = event.getTicketTypes()
                .stream()
                .map(ticket -> new TicketTypeDTO(
                        ticket.getTicketTypeId(),
                        ticket.getName(),
                        ticket.getPrice(),
                        ticket.getQuantityAvailable()
                ))
                .toList();

        return new EventResponseDTO(
                event.getEventId(),
                event.getTitle(),
                event.getDescription(),
                event.getEventDate(),
                event.getStatus().name(),
                event.getOrganizer().getName(),
                event.getVenue().getName(),
                ticketDTOs
        );
    }

}
