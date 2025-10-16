package com.example.events.controller;

import com.example.events.model.Event;
import com.example.events.service.EventService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Event> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Mono<Event> byId(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    public Mono<Event> create(@RequestBody Event e) { return service.create(e); }

    @PutMapping("/{id}")
    public Mono<Event> update(@PathVariable Long id, @RequestBody Event e) { return service.update(id, e); }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) { return service.delete(id); }
}