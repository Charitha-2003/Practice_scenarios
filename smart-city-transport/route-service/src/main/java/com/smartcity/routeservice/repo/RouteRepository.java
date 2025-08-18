package com.smartcity.routeservice.repo;
import com.smartcity.routeservice.model.Route;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository extends JpaRepository<Route, UUID> {
    List<Route> findByModeAndActive(Route.Mode mode, boolean active);
}
