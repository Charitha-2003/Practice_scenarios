package com.smartcity.notificationservice.web;

import com.smartcity.notificationservice.model.Subscription;
import com.smartcity.notificationservice.repo.SubscriptionRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {
    private final SubscriptionRepo repo;
    public SubscriptionController(SubscriptionRepo repo){this.repo = repo;}

    @PostMapping
    public Subscription create(@RequestBody Subscription s){ return repo.save(s); }

    @GetMapping("/mine")
    public List<Subscription> mine(@RequestParam String userId){ return repo.findAll().stream().filter(s->userId.equals(s.getUserId())).toList(); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id){ repo.deleteById(id); }
}
