package com.smartcity.ticketingservice.repo;

import com.smartcity.ticketingservice.model.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface TicketRepo extends MongoRepository<Ticket, String> {
    List<Ticket> findByUserIdAndStatus(String userId, String status);
}
