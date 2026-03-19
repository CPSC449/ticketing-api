package com.ticketing.ticketing_api.repository;

import com.ticketing.ticketing_api.model.Event;
import com.ticketing.ticketing_api.model.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByStatus(EventStatus status);
}
