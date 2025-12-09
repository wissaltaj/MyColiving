package com.mycoliving.communityservice.Service;

import com.mycoliving.communityservice.Domain.Entity.Event;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IEventService {
    Event createEvent(Event event);

    Optional<Event> findById(Long id);

    List<Event> findAll();

    Event updateEvent(Event event);

    void deleteEvent(Long id);

    List<Event> findByOrganizerId(Long organizerId);

    List<Event> findUpcomingEvents(LocalDateTime fromDate);
}
