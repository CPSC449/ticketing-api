package com.ticketing.ticketing_api.service;


import com.ticketing.ticketing_api.model.Event;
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
    public Event createEvent(Event event, Long organizerId, Long venueId) {

        Organizer organizer = organizerRepo.findById(organizerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Organizer not found: " + organizerId));
        event.setOrganizer(organizer);

        Venue venue = venueRepo.findById(venueId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Venue not found: " + venueId));
        event.setVenue(venue);

        return eventRepo.save(event);
    }


}
