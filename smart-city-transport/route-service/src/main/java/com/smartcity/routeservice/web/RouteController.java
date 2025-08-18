package com.smartcity.routeservice.web;

import com.smartcity.routeservice.model.Route;
import com.smartcity.routeservice.repo.RouteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/routes")
public class RouteController {

    private final RouteRepository repo;
    public RouteController(RouteRepository repo){this.repo = repo;}

    @GetMapping
    public List<Route> list(@RequestParam Optional<Route.Mode> mode, @RequestParam Optional<Boolean> active){
        if(mode.isPresent() && active.isPresent()){
            return repo.findByModeAndActive(mode.get(), active.get());
        }
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Route get(@PathVariable UUID id){ return repo.findById(id).orElseThrow(); }
}
