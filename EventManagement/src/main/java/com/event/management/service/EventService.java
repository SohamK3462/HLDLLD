package com.event.management.service;

import com.event.management.entity.Event;
import com.event.management.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public Event createEvent(Event event) {
        event.setId(UUID.randomUUID());
        event.setCreatedAt(LocalDateTime.now());
        event.setUpdatedAt(LocalDateTime.now());
        return eventRepository.save(event);
    }

    public Event updateEvent(UUID id, Event updated) {
        Event event = eventRepository.findById(id).orElseThrow();
        event.setTitle(updated.getTitle());
        event.setDescription(updated.getDescription());
        event.setCategory(updated.getCategory());
        event.setVenueId(updated.getVenueId());
        event.setStartTime(updated.getStartTime());
        event.setEndTime(updated.getEndTime());
        event.setStatus(updated.getStatus());
        event.setUpdatedAt(LocalDateTime.now());
        return eventRepository.save(event);
    }

    public void deleteEvent(UUID id) {
        eventRepository.deleteById(id);
    }

//    public SeatMap uploadSeatMap(UUID eventId, SeatMap seatMap) {
//        seatMap.setEventId(eventId);
//        seatMap.setId(UUID.randomUUID().toString());
//        return seatMapRepository.save(seatMap);
//    }
}
