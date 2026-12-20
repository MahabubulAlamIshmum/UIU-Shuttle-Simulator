package com.uiu.uiushuttle.controller;

import com.uiu.uiushuttle.exception.ResourceNotFoundException;
import com.uiu.uiushuttle.model.*;
import com.uiu.uiushuttle.repository.*;
import com.uiu.uiushuttle.websocket.UpdatesBroadcaster;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleRepository scheduleRepo;
    private final BusRepository busRepo;
    private final RouteRepository routeRepo;
    private final UpdatesBroadcaster broadcaster;

    public ScheduleController(ScheduleRepository scheduleRepo,
                              BusRepository busRepo,
                              RouteRepository routeRepo,
                              UpdatesBroadcaster broadcaster) {
        this.scheduleRepo = scheduleRepo;
        this.busRepo = busRepo;
        this.routeRepo = routeRepo;
        this.broadcaster = broadcaster;
    }

    @GetMapping
    public List<Schedule> all() { return scheduleRepo.findAll(); }

    @PostMapping
    public Schedule create(@RequestBody Map<String, Object> body) {
        Long busId = Long.valueOf(body.get("busId").toString());
        Long routeId = Long.valueOf(body.get("routeId").toString());
        LocalTime arrival = LocalTime.parse(body.get("arrivalTime").toString());
        LocalTime departure = LocalTime.parse(body.get("departureTime").toString());

        Bus bus = busRepo.findById(busId)
                .orElseThrow(() -> new ResourceNotFoundException("Bus not found: " + busId));
        Route route = routeRepo.findById(routeId)
                .orElseThrow(() -> new ResourceNotFoundException("Route not found: " + routeId));

        Schedule saved = scheduleRepo.save(new Schedule(bus, route, arrival, departure, ScheduleStatus.SCHEDULED));
        broadcaster.send("SCHEDULE_CREATED", Map.of(
                "id", saved.getId(),
                "busPlate", bus.getPlateNumber(),
                "routeName", route.getName(),
                "arrivalTime", arrival.toString(),
                "departureTime", departure.toString()
        ));
        return saved;
    }

    @PatchMapping("/{id}/status")
    public Schedule updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Schedule s = scheduleRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));

        ScheduleStatus newStatus = ScheduleStatus.valueOf(body.get("status").toUpperCase());
        s.setStatus(newStatus);
        Schedule saved = scheduleRepo.save(s);

        broadcaster.send("SCHEDULE_STATUS", Map.of(
                "id", saved.getId(),
                "status", saved.getStatus().toString()
        ));
        return saved;
    }
}