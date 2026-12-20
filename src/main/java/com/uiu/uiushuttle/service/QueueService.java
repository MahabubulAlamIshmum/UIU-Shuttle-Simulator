package com.uiu.uiushuttle.service;

import com.uiu.uiushuttle.exception.QueueUnderflowException;
import com.uiu.uiushuttle.exception.ResourceNotFoundException;
import com.uiu.uiushuttle.model.QueueEntry;
import com.uiu.uiushuttle.model.Route;
import com.uiu.uiushuttle.repository.QueueEntryRepository;
import com.uiu.uiushuttle.repository.RouteRepository;
import com.uiu.uiushuttle.websocket.UpdatesBroadcaster;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

@Service
public class QueueService {

    private final QueueEntryRepository queueRepo;
    private final RouteRepository routeRepo;
    private final UpdatesBroadcaster broadcaster;

    public QueueService(QueueEntryRepository queueRepo,
                        RouteRepository routeRepo,
                        UpdatesBroadcaster broadcaster) {
        this.queueRepo = queueRepo;
        this.routeRepo = routeRepo;
        this.broadcaster = broadcaster;
    }

    // OOP: java.util.Queue (FIFO) used to represent student order
    public QueueEntry joinQueue(String studentName, String studentId, Long routeId) {
        Route route = routeRepo.findById(routeId)
                .orElseThrow(() -> new ResourceNotFoundException("Route not found: " + routeId));

        QueueEntry entry = queueRepo.save(new QueueEntry(studentName, studentId, route));
        broadcaster.send("QUEUE_JOIN", Map.of(
                "routeId", routeId,
                "studentName", studentName,
                "studentId", studentId,
                "count", queueRepo.countByRouteId(routeId)
        ));
        return entry;
    }

    public QueueEntry boardNext(Long routeId) {
        List<QueueEntry> entries = queueRepo.findByRouteIdOrderByJoinedAtAsc(routeId);
        if (entries.isEmpty()) {
            throw new QueueUnderflowException("Queue is empty for route " + routeId);
        }

        // Load into FIFO queue to honour the Queue data structure
        Queue<QueueEntry> fifo = new LinkedList<>(entries);
        QueueEntry head = fifo.poll();
        queueRepo.delete(head);

        broadcaster.send("QUEUE_BOARD", Map.of(
                "routeId", routeId,
                "boardedStudent", head.getStudentName(),
                "count", queueRepo.countByRouteId(routeId)
        ));
        return head;
    }

    public List<QueueEntry> listQueue(Long routeId) {
        return queueRepo.findByRouteIdOrderByJoinedAtAsc(routeId);
    }

    public long count(Long routeId) {
        return queueRepo.countByRouteId(routeId);
    }
}