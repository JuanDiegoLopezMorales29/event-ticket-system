package com.example.attendees.controller;

import com.example.attendees.model.Attendee;
import com.example.attendees.repository.AttendeeRepository;
import com.example.attendees.service.AttendeeService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/attendees")
public class AttendeeController {

    private final AttendeeService service;
    private final AttendeeRepository repo;

    public AttendeeController(AttendeeService service, AttendeeRepository repo) {
        this.service = service;
        this.repo = repo;
    }

    @GetMapping
    public Flux<Attendee> all(@RequestParam(required = false) Long eventId) {
        return (eventId == null) ? service.findAll() : service.findByEvent(eventId);
    }

    @GetMapping("/{id}")
    public Mono<Attendee> byId(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public Mono<Attendee> create(@RequestBody Attendee a) { return service.create(a); }

    @PutMapping("/{id}")
    public Mono<Attendee> update(@PathVariable Long id, @RequestBody Attendee a) { return service.update(id, a); }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) { return service.delete(id); }

    @GetMapping("/count/{eventId}")
    public Mono<Long> countByEvent(@PathVariable Long eventId) { return repo.countByEventId(eventId); }

    @PostMapping("/{id}/checkin")
    public Mono<Attendee> checkIn(@PathVariable Long id) { return service.checkIn(id); }

    @PostMapping("/{id}/cancel")
    public Mono<Attendee> cancel(@PathVariable Long id) { return service.cancel(id); }
}