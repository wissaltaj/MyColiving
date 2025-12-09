package com.mycoliving.communityservice.Service.Impl;

import com.mycoliving.communityservice.Domain.Entity.Event;
import com.mycoliving.communityservice.Repository.EventRepository;
import com.mycoliving.communityservice.Service.IEventService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EventServiceImpl implements IEventService {

    private final EventRepository eventRepository;

    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    @Override
    public Event updateEvent(Event event) {
        Event existing = eventRepository.findById(event.getId())
                .orElseThrow(() -> new EntityNotFoundException("Event not found: " + event.getId()));

        existing.setTitle(event.getTitle());
        existing.setDescription(event.getDescription());
        existing.setEventDate(event.getEventDate());
        existing.setLocation(event.getLocation());

        return eventRepository.save(existing);
    }

    @Override
    public void deleteEvent(Long id) {
        if (eventRepository.existsById(id)) {
            eventRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Event not found: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findByOrganizerId(Long organizerId) {
        return eventRepository.findByOrganizerId(organizerId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findUpcomingEvents(LocalDateTime fromDate) {
        return eventRepository.findByEventDateAfter(fromDate);
    }
}
