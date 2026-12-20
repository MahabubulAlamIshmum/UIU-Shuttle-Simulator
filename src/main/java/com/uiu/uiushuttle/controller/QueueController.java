package com.uiu.uiushuttle.controller;

import com.uiu.uiushuttle.model.QueueEntry;
import com.uiu.uiushuttle.service.QueueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/queue")
public class QueueController {

    private final QueueService queueService;
    public QueueController(QueueService queueService) { this.queueService = queueService; }

    @GetMapping("/{routeId}")
    public List<QueueEntry> list(@PathVariable Long routeId) {
        return queueService.listQueue(routeId);
    }

    @GetMapping("/{routeId}/count")
    public Map<String, Object> count(@PathVariable Long routeId) {
        return Map.of("routeId", routeId, "count", queueService.count(routeId));
    }

    @PostMapping("/join")
    public QueueEntry join(@RequestBody Map<String, String> body) {
        return queueService.joinQueue(
                body.get("studentName"),
                body.get("studentId"),
                Long.valueOf(body.get("routeId"))
        );
    }

    @PostMapping("/board/{routeId}")
    public QueueEntry board(@PathVariable Long routeId) {
        return queueService.boardNext(routeId);
    }
}