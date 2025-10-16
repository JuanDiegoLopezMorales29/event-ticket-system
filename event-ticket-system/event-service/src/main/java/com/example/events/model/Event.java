package com.example.events.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("eventos_fam_1016")
public record Event(
        @Id Long id,
        String name,
        String description,
        @Column("date_time") LocalDateTime dateTime,
        String location,
        @Column("max_capacity") Integer maxCapacity
) {}