# Smart City Public Transport – Microservices (Java 21 + Spring Boot 3)

Generated: 2025-08-18T03:51:19.393776

## Modules
- **gateway** (Spring Cloud Gateway, JWT validation, rate limiting)
- **eureka-server** (Service discovery)
- **config-server** (Spring Cloud Config Server)
- **route-service** (routes/stops/timetable + GTFS stub)
- **vehicle-tracking-service** (/telemetry ingest, ETA stub, Kafka producers)
- **ticketing-service** (purchase/validate/refund endpoints, MongoDB models)
- **user-service** (users & auth endpoints)
- **notification-service** (subscriptions, outbox, Kafka consumers)

## Build & Run (no Docker)
Prereqs: JDK 21, Gradle 8.x, Kafka, Postgres, MySQL, MongoDB, Zipkin (optional).

1. Start infra (example local ports in `application.yml`).
2. Run order:
   - `eureka-server`
   - `config-server`
   - `gateway`
   - microservices (route, vehicle-tracking, ticketing, user, notification)
3. Example:
   ```bash
   cd eureka-server && gradle bootRun
   ```

## Kafka Topics (create ahead of time)
- `vehicle.position.v1`
- `vehicle.delay-detected.v1`
- `route.timetable.updated.v1`
- `ticket.purchased.v1`
- `ticket.validated.v1`
- `weather.update.v1`
- `notification.broadcast.v1`
