package com.example.attendees.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("asistentes_fam_1016")
public record Attendee(
        @Id Long id,
        @Column("event_id") Long eventId,
        @Column("full_name") String fullName,
        String email,
        String phone,
        String status,                    // REGISTERED | CHECKED_IN | CANCELLED
        @Column("registered_at") LocalDateTime registeredAt
) {}