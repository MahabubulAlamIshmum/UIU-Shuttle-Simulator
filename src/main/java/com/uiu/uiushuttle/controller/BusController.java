package com.uiu.uiushuttle.controller;

import com.uiu.uiushuttle.model.Bus;
import com.uiu.uiushuttle.repository.BusRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    private final BusRepository repo;
    public BusController(BusRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Bus> all() { return repo.findAll(); }
}