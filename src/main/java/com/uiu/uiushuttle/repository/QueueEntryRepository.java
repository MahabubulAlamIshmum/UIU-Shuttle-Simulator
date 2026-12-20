package com.uiu.uiushuttle.repository;

import com.uiu.uiushuttle.model.QueueEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QueueEntryRepository extends JpaRepository<QueueEntry, Long> {
    List<QueueEntry> findByRouteIdOrderByJoinedAtAsc(Long routeId);
    long countByRouteId(Long routeId);
}