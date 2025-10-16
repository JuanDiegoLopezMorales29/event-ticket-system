package com.example.events.service;

import com.example.events.model.Event;
import com.example.events.repository.EventRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EventService {

    private final EventRepository repo;

    public EventService(EventRepository repo) {
        this.repo = repo;
    }

    public Flux<Event> findAll() { return repo.findAll(); }

    public Mono<Event> findById(Long id) { return repo.findById(id); }

    public Mono<Event> create(Event e) { return repo.save(e); }

    public Mono<Event> update(Long id, Event e) {
        return repo.findById(id)
                .flatMap(db -> repo.save(new Event(
                        db.id(),
                        e.name(),
                        e.description(),
                        e.dateTime(),
                        e.location(),
                        e.maxCapacity()
                )));
    }

    public Mono<Void> delete(Long id) { return repo.deleteById(id); }
}