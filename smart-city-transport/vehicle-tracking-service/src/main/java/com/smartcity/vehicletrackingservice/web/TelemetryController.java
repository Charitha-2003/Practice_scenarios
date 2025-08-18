package com.smartcity.vehicletrackingservice.web;

import com.smartcity.vehicletrackingservice.dto.TelemetryDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class TelemetryController {
    private final KafkaTemplate<String, Object> kafka;

    public TelemetryController(KafkaTemplate<String, Object> kafka) {
        this.kafka = kafka;
    }

    @PostMapping("/telemetry")
    public ResponseEntity<?> ingest(@Validated @RequestBody TelemetryDTO t){
        kafka.send("vehicle.position.v1", t.vehicleId(), Map.of(
                "vehicleId", t.vehicleId(),
                "ts", t.ts(),
                "lat", t.lat(),
                "lon", t.lon(),
                "speed", t.speed(),
                "heading", t.heading()
        ));
        return ResponseEntity.accepted().build();
    }
}
