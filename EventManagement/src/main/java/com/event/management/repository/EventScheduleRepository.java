package com.event.management.repository;

import com.event.management.entity.EventSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventScheduleRepository extends JpaRepository<EventSchedule, UUID> {
}
