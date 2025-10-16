package com.example.attendees.repository;

import com.example.attendees.model.Attendee;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AttendeeRepository extends ReactiveCrudRepository<Attendee, Long> {
    Flux<Attendee> findByEventId(Long eventId);
    Mono<Long> countByEventId(Long eventId);
}