package com.event.management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {
    @Id
    private UUID id;

    private UUID organizerId;
    private String title;
    private String description;
    private String category;

    private UUID venueId;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
