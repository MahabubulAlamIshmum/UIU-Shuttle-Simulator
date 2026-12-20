package com.uiu.uiushuttle.repository;

import com.uiu.uiushuttle.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
}