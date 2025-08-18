package com.smartcity.ticketingservice.web;

import com.smartcity.ticketingservice.model.Ticket;
import com.smartcity.ticketingservice.repo.TicketRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketRepo repo;
    private final KafkaTemplate<String, Object> kafka;

    public TicketController(TicketRepo repo, KafkaTemplate<String, Object> kafka) {
        this.repo = repo; this.kafka = kafka;
    }

    @PostMapping("/purchase")
    public ResponseEntity<Ticket> purchase(@RequestBody Map<String, Object> body){
        Ticket t = new Ticket();
        t.setUserId((String) body.get("userId"));
        t.setRouteId((String) body.get("routeId"));
        t.setFare(Double.parseDouble(body.get("fare").toString()));
        t.setCurrency((String) body.getOrDefault("currency", "INR"));
        t = repo.save(t);
        kafka.send("ticket.purchased.v1", t.getId(), Map.of(
                "ticketId", t.getId(), "userId", t.getUserId(),
                "routeId", t.getRouteId(), "fare", t.getFare(), "currency", t.getCurrency()
        ));
        return ResponseEntity.created(URI.create("/tickets/"+t.getId())).body(t);
    }

    @PostMapping("/{id}/validate")
    public ResponseEntity<?> validate(@PathVariable String id, @RequestHeader(value="Idempotency-Key", required=false) String idem, @RequestBody Map<String, Object> body){
        Ticket t = repo.findById(id).orElseThrow();
        if(!"purchased".equals(t.getStatus())) return ResponseEntity.ok(Map.of("status", t.getStatus()));
        t.setStatus("used");
        repo.save(t);
        kafka.send("ticket.validated.v1", id, Map.of(
                "ticketId", id,
                "vehicleId", body.get("vehicleId"),
                "stopId", body.get("stopId"),
                "ok", true
        ));
        return ResponseEntity.accepted().header("Location","/validations/"+id).build();
    }

    @GetMapping("/users/{userId}")
    public List<Ticket> userTickets(@PathVariable String userId, @RequestParam(required=false) String status){
        if(status==null) return repo.findAll().stream().filter(t -> userId.equals(t.getUserId())).toList();
        return repo.findByUserIdAndStatus(userId, status);
    }
}
