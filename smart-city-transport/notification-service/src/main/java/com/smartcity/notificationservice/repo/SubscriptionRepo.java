package com.smartcity.notificationservice.repo;

import com.smartcity.notificationservice.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SubscriptionRepo extends JpaRepository<Subscription, UUID> {}
