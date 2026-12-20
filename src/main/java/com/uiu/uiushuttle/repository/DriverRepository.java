package com.uiu.uiushuttle.repository;

import com.uiu.uiushuttle.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    List<Driver> findAllByOrderByPointsDesc();
}