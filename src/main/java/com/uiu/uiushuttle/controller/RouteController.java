package com.uiu.uiushuttle.controller;

import com.uiu.uiushuttle.model.Route;
import com.uiu.uiushuttle.repository.RouteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private final RouteRepository repo;
    public RouteController(RouteRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Route> all() { return repo.findAll(); }
}