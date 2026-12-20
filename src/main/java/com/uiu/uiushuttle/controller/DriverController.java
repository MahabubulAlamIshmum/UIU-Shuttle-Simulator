package com.uiu.uiushuttle.controller;

import com.uiu.uiushuttle.model.Driver;
import com.uiu.uiushuttle.repository.DriverRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverRepository repo;
    public DriverController(DriverRepository repo) { this.repo = repo; }

    // Returns drivers sorted by points descending (leaderboard)
    @GetMapping
    public List<Driver> leaderboard() { return repo.findAllByOrderByPointsDesc(); }
}