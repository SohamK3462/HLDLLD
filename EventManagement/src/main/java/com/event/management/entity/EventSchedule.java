package com.event.management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "event_schedules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventSchedule {

    @Id
    private UUID id;

    private UUID eventId;
    private LocalDate date;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
