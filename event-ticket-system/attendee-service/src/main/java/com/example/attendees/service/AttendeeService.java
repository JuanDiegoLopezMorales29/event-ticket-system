package com.example.attendees.service;

import com.example.attendees.model.Attendee;
import com.example.attendees.repository.AttendeeRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class AttendeeService {

    private final AttendeeRepository repo;

    public AttendeeService(AttendeeRepository repo) {
        this.repo = repo;
    }

    public Flux<Attendee> findAll() { return repo.findAll(); }

    public Flux<Attendee> findByEvent(Long eventId) { return repo.findByEventId(eventId); }

    public Mono<Attendee> findById(Long id) { return repo.findById(id); }

    public Mono<Attendee> create(Attendee a) {
        // ensure registeredAt if null
        LocalDateTime ts = a.registeredAt() == null ? LocalDateTime.now() : a.registeredAt();
        String status = a.status() == null ? "REGISTERED" : a.status();
        Attendee toSave = new Attendee(null, a.eventId(), a.fullName(), a.email(), a.phone(), status, ts);
        return repo.save(toSave);
    }

    public Mono<Attendee> update(Long id, Attendee a) {
        return repo.findById(id).flatMap(db ->
                repo.save(new Attendee(
                        db.id(),
                        a.eventId(),
                        a.fullName(),
                        a.email(),
                        a.phone(),
                        a.status(),
                        a.registeredAt() == null ? db.registeredAt() : a.registeredAt()
                ))
        );
    }

    public Mono<Void> delete(Long id) { return repo.deleteById(id); }

    public Mono<Attendee> checkIn(Long id) {
        return repo.findById(id)
                .flatMap(db -> repo.save(new Attendee(
                        db.id(), db.eventId(), db.fullName(), db.email(), db.phone(), "CHECKED_IN", db.registeredAt()
                )));
    }

    public Mono<Attendee> cancel(Long id) {
        return repo.findById(id)
                .flatMap(db -> repo.save(new Attendee(
                        db.id(), db.eventId(), db.fullName(), db.email(), db.phone(), "CANCELLED", db.registeredAt()
                )));
    }
}